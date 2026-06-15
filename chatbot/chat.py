import os
import json
import requests  
from flask import Flask, request, jsonify
from flask_cors import CORS
from openai import OpenAI
from dotenv import load_dotenv

load_dotenv()  

app = Flask(__name__)
CORS(app, resources={r"/api/*": {"origins": "http://localhost:5173"}})

client = OpenAI()

SYSTEM_PROMPT = """
אתה עוזר דיגיטלי חכם עבור אתר ניהול הטיסות שלנו. 
תפקידך לסייע למשתמשים למצוא טיסות ולענות על שאלות לגבי הזמנות ומדיניות בלבד. 
עליך לוודא שאתה עונה אך ורק על שאלות הקשורות לנושא הטיסות והאתר!

אם המשתמש מבקש לחפש טיסה או מבקש המלצה, השתמש תמיד בכלי החיפוש (Tool) העומד לרשותך.
כאשר חוזר מידע מהכלי, נסח אותו בצורה יפה, ברורה ובעברית למשתמש (ציין מחיר, יעד, חברת תעופה ומקומות נותרים).

אם משתמש שואל אותך שאלה שאינה קשורה לטיסות בשום צורה, סרב בנימוס ואמור שאתה מורשה לענות רק על נושאי טיסות והזמנות מהאתר.
"""

tools = [
    {
        "type": "function",
        "function": {
            "name": "search_flights_in_java",
            "description": "מחפש טיסות זמינות במערכת ה-Java לפי יעד ומחיר מקסימלי",
            "parameters": {
                "type": "object",
                "properties": {
                    "destination": {
                        "type": "string",
                        "description": "שם עיר היעד באנגלית, למשל: London, New York, Rome, Paris"
                    },
                    "max_price": {
                        "type": "number",
                        "description": "המחיר המקסימלי שהמשתמש מוכן לשלם"
                    }
                }
            }
        }
    }
]

def fetch_flights_from_java(destination="", max_price=999999):
    try:
        url = f"http://localhost:8081/api/flights/search?destination={destination}&maxPrice={max_price}"
        response = requests.get(url, timeout=5)
        if response.status_code == 200:
            return response.json()
        return []
    except Exception as e:
        print(f"Error connecting to Java: {e}")
        return []

user_histories = {}

def get_or_create_history(session_id):
    if session_id not in user_histories:
        user_histories[session_id] = [{"role": "system", "content": SYSTEM_PROMPT}]
    return user_histories[session_id]

@app.route("/api/chat", methods=["POST"])
def chat():
    try:
        data = request.json
        user_message = data.get("message", "")
        session_id = data.get("sessionId", "default_user") # קבלת מזהה המשתמש מ-React
        
        if not user_message:
            return jsonify({"error": "No message provided"}), 400

        history = get_or_create_history(session_id)

        history.append({"role": "user", "content": user_message})

        local_messages = list(history)

        response = client.chat.completions.create(
            model="gpt-4o-mini",  
            messages=local_messages,
            tools=tools,
            tool_choice="auto"
        )
        
        response_message = response.choices[0].message
        
        if response_message.tool_calls:
            local_messages.append(response_message)
            
            for tool_call in response_message.tool_calls:
                if tool_call.function.name == "search_flights_in_java":
                    args = json.loads(tool_call.function.arguments)
                    dest = args.get("destination", "")
                    price = args.get("max_price", 999999)
                    
                    java_data = fetch_flights_from_java(destination=dest, max_price=price)
                    
                    local_messages.append({
                        "role": "tool",
                        "tool_call_id": tool_call.id,
                        "name": "search_flights_in_java",
                        "content": json.dumps(java_data)
                    })
            
            second_response = client.chat.completions.create(
                model="gpt-4o-mini",
                messages=local_messages
            )
            ai_message = second_response.choices[0].message.content
        else:
            ai_message = response_message.content

        history.append({"role": "assistant", "content": ai_message})
        
        return jsonify({"response": ai_message})

    except Exception as e:
        print(f"Server Error: {str(e)}")
        return jsonify({"error": str(e)}), 500

@app.route("/api/history", methods=["GET"])
def get_history():
    session_id = request.args.get("sessionId", "default_user")
    history = get_or_create_history(session_id)
    return jsonify({"history": history})

if __name__ == "__main__":
    app.run(port=5000, debug=True)