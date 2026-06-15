import React, { useState } from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import Login from './components/Login'; 
import FlightList from './components/FlightList'; 
import PaymentPage from './components/PaymentPage'; 
import FlightDetails from './components/FlightDetails';
import MyBookingsPage from './components/MyBookingsPage';
import ChatBot from './components/ChatBot'; // <-- 1. ייבוא הצ'אטבוט החדש!

interface UserDTO {
  id: number;
  username: string;
  firstName: string;
  lastName: string;
  role: 'USER' | 'ADMIN';
}

function App() {
  const [user, setUser] = useState<UserDTO | null>(null);

  const handleLoginSuccess = (loggedInUser: UserDTO) => {
    setUser(loggedInUser);
  };

  return (
    <Router>
      <div style={{ fontFamily: 'Arial', direction: 'rtl', textAlign: 'center', padding: '20px' }}>
        
        {!user ? (
          <Login onLoginSuccess={handleLoginSuccess} />
        ) : (
          
          <div>
            <h2>מערכת ניהול טיסות ✈️</h2>
            <h3>שלום, {user.firstName} {user.lastName}!</h3>
            
            <nav style={{ 
              margin: '20px auto', 
              padding: '10px', 
              backgroundColor: '#f8f9fa', 
              borderRadius: '5px', 
              maxWidth: '900px', 
              display: 'flex', 
              justifyContent: 'center', 
              gap: '20px' 
            }}>
              <Link to="/" style={{ textDecoration: 'none', color: '#007bff', fontWeight: 'bold' }}>✈️ לוח טיסות</Link>
              <Link to="/my-bookings" style={{ textDecoration: 'none', color: '#00adb5', fontWeight: 'bold' }}>🧳 הטיסות שלי</Link>
            </nav>
            
            <hr style={{ maxWidth: '900px', margin: '20px auto' }} />

            <div style={{ 
              backgroundColor: '#ffffff', 
              padding: '20px', 
              margin: '25px auto', 
              maxWidth: '900px', 
              borderRadius: '5px'
            }}>
              <Routes>
                <Route path="/" element={<FlightList />} />
                <Route path="/flights/:id" element={<FlightDetails />} />                
                <Route path="/checkout/:id" element={<PaymentPage />} />
                <Route path="/my-bookings" element={<MyBookingsPage />} />
              </Routes>
            </div>

            <button 
              onClick={() => setUser(null)} 
              style={{ marginTop: '25px', padding: '10px 20px', backgroundColor: '#dc3545', color: 'white', border: 'none', borderRadius: '4px', cursor: 'pointer', fontWeight: 'bold' }}
            >
              התנתק מהמערכת 🚪
            </button>

            <ChatBot />

          </div>
        )}

      </div>
    </Router>
  );
}

export default App;