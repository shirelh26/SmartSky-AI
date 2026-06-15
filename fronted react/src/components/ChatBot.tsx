import React, { useState, useEffect, useRef } from 'react';
import './ChatBot.css';

interface Message {
    text: string;
    sender: 'user' | 'bot';
}

function ChatBot() {
    const [isOpen, setIsOpen] = useState(false);
    const [messages, setMessages] = useState<Message[]>([
        { text: "שלום וברוכים הבאים! אני העוזר הדיגיטלי של האתר. במה אוכל לעזור לך בנושא טיסות היום?", sender: 'bot' }
    ]);
    const [input, setInput] = useState('');
    const [isLoading, setIsLoading] = useState(false);
    
    const messagesEndRef = useRef<HTMLDivElement>(null);

    // מזהה המשתמש מנוהל כעת כ-State דינמי
    const [sessionId, setSessionId] = useState<string>('guest_user');

    // 1. בכל פעם שהצ'אט נפתח, אנחנו בודקים אקטיבית מי המשתמש שמחובר ב-localStorage
    useEffect(() => {
        if (isOpen) {
            const fetchUser = () => {
                const user = localStorage.getItem('userId') || localStorage.getItem('username') || localStorage.getItem('user');
                let newUser = 'guest_user';
                
                if (user) {
                    // אם שמרתן את המשתמש כאובייקט JSON, נחלץ מתוכו שדה מזהה
                    if (user.startsWith('{')) {
                        try {
                            const parsed = JSON.parse(user);
                            newUser = parsed.id || parsed.username || parsed.email || 'authenticated_user';
                        } catch(e) { 
                            newUser = 'authenticated_user'; 
                        }
                    } else {
                        newUser = user; // אם שמרתן פשוט מחרוזת (כמו שם המשתמש)
                    }
                }
                setSessionId(newUser);
            };
            fetchUser();
        }
    }, [isOpen]); 

    // 2. טעינת היסטוריה מהשרת (או מהגיבוי) בכל פעם שחלון הצ'אט נפתח או שהמשתמש מתחלף
    useEffect(() => {
        const fetchChatHistory = async () => {
            try {
                const response = await fetch(`http://localhost:5000/api/history?sessionId=${sessionId}`);
                if (response.ok) {
                    const data = await response.json();
                    if (data.history && data.history.length > 1) {
                        const formattedMessages = data.history
                            .filter((msg: any) => msg.role !== 'system' && msg.content)
                            .map((msg: any) => ({
                                text: msg.content,
                                sender: msg.role === 'user' ? 'user' : 'bot'
                            }));
                        
                        if (formattedMessages.length > 0) {
                            setMessages(formattedMessages);
                            localStorage.setItem(`chat_history_${sessionId}`, JSON.stringify(formattedMessages));
                            return;
                        }
                    }
                }
            } catch (err) {
                console.log("Python server history unavailable");
            }

            // גיבוי מקומי בדפדפן עבור המשתמש הספציפי הזה
            const localSaved = localStorage.getItem(`chat_history_${sessionId}`);
            if (localSaved) {
                setMessages(JSON.parse(localSaved));
            } else {
                // אם אין היסטוריה קודמת למשתמש הזה, ננקה את המסך להודעת הפתיחה
                setMessages([
                    { text: "שלום וברוכים הבאים! אני העוזר הדיגיטלי של האתר. במה אוכל לעזור לך בנושא טיסות היום?", sender: 'bot' }
                ]);
            }
        };

        fetchChatHistory();
    }, [sessionId]);

    // 3. שמירת הודעות חדשות בגיבוי המקומי וגלילה אוטומטית למטה
    useEffect(() => {
        if (messages.length > 1) {
            localStorage.setItem(`chat_history_${sessionId}`, JSON.stringify(messages));
        }
        messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' });
    }, [messages, sessionId]);

    const sendMessage = async () => {
        if (!input.trim() || isLoading) return;

        const userMsg = input;
        setMessages(prev => [...prev, { text: userMsg, sender: 'user' }]);
        setInput('');
        setIsLoading(true);

        try {
            const response = await fetch('http://localhost:5000/api/chat', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ message: userMsg, sessionId: sessionId }), 
            });

            if (!response.ok) throw new Error();

            const data = await response.json();
            setMessages(prev => [...prev, { text: data.response, sender: 'bot' }]);
        } catch (err) {
            setMessages(prev => [...prev, { text: "מצטער, חלה שגיאה בחיבור לשרת ה-AI.", sender: 'bot' }]);
        } finally {
             setIsLoading(false);
        }
    };

    return (
        <div className="chatbot-wrapper">
            {/* כפתור הבועה הצף */}
            {!isOpen && (
                <button className="chat-badge-btn" onClick={() => setIsOpen(true)}>
                    <span className="chat-icon">💬</span>
                    <span className="chat-badge-text">צ'אט חכם</span>
                </button>
            )}

            {/* חלון הצ'אט הפתוח */}
            {isOpen && (
                <div className="chat-popup-window">
                    <div className="chat-popup-header">
                        <div className="bot-info">
                            <span className="bot-avatar">🤖</span>
                            <div>
                                <h4>עוזר טיסות דיגיטלי</h4>
                                <span className="status-online">זמין כעת</span>
                            </div>
                        </div>
                        <button className="close-chat-btn" onClick={() => setIsOpen(false)}>✕</button>
                    </div>

                    <div className="chat-popup-messages">
                        {messages.map((m, i) => (
                            <div key={i} className={`msg-row ${m.sender}-row`}>
                                <div className={`msg-bubble ${m.sender}-bubble`}>
                                    {m.text}
                                </div>
                            </div>
                        ))}
                        {isLoading && (
                            <div className="msg-row bot-row">
                                <div className="msg-bubble bot-bubble loading-bubble">
                                    <span className="dot">.</span><span className="dot">.</span><span className="dot">.</span>
                                </div>
                            </div>
                        )}
                        <div ref={messagesEndRef} />
                    </div>

                    <div className="chat-popup-input-area">
                        <input 
                            type="text"
                            placeholder="הקלידו שאלה כאן..."
                            value={input}
                            onChange={(e) => setInput(e.target.value)}
                            onKeyDown={(e) => e.key === 'Enter' && sendMessage()}
                            disabled={isLoading}
                        />
                        <button className="send-chat-btn" onClick={sendMessage} disabled={isLoading}>
                            ✈️
                        </button>
                    </div>
                </div>
            )}
        </div>
    );
}

export default ChatBot;