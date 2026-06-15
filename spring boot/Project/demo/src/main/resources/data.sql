INSERT INTO flight (flight_number, airline, departure_from, destination, departure_time, price, available_seats) 
VALUES ('LY315', 'El Al', 'Tel Aviv', 'London', '2026-07-15 10:00:00', 450.0, 120);

INSERT INTO flight (flight_number, airline, departure_from, destination, departure_time, price, available_seats) 
VALUES ('UA901', 'United', 'Tel Aviv', 'New York', '2026-08-20 23:30:00', 850.0, 45);


-- טיסות לאירופה במחירים נוחים
INSERT INTO flight (flight_number, airline, departure_from, destination, departure_time, price, available_seats) 
VALUES ('FR202', 'Ryanair', 'Tel Aviv', 'Rome', '2026-07-20 14:15:00', 120.0, 50);

INSERT INTO flight (flight_number, airline, departure_from, destination, departure_time, price, available_seats) 
VALUES ('EZ885', 'EasyJet', 'Tel Aviv', 'Amsterdam', '2026-07-22 06:00:00', 180.0, 30);

-- טיסות ארוכות טווח
INSERT INTO flight (flight_number, airline, departure_from, destination, departure_time, price, available_seats) 
VALUES ('AF101', 'Air France', 'Tel Aviv', 'Paris', '2026-07-25 09:45:00', 350.0, 80);

INSERT INTO flight (flight_number, airline, departure_from, destination, departure_time, price, available_seats) 
VALUES ('EK777', 'Emirates', 'Tel Aviv', 'Dubai', '2026-08-05 18:20:00', 420.0, 25);

-- טיסה פנימית או קרובה
INSERT INTO flight (flight_number, airline, departure_from, destination, departure_time, price, available_seats) 
VALUES ('CY123', 'CyprusAir', 'Tel Aviv', 'Larnaca', '2026-07-18 07:30:00', 95.0, 60);

-- טיסות ארוכות טווח
INSERT INTO flight (flight_number, airline, departure_from, destination, departure_time, price, available_seats) 
VALUES ('AF101', 'Air France', 'Tel Aviv', 'Paris', '2026-08-14 10:45:00', 750.0, 120);



INSERT INTO users (username, password, first_name, last_name, role) 
VALUES ('israel123', 'password123', 'ישראל', 'ישראלי', 'USER');

-- מנהל מערכת (Admin)
INSERT INTO users (username, password, first_name, last_name, role) 
VALUES ('admin_shir', 'secureAdmin1', 'שיראל', 'המנהלת', 'ADMIN');

-- משתמש נוסף
INSERT INTO users (username, password, first_name, last_name, role) 
VALUES ('tamar_fly', 'tamar123', 'תמר', 'כהן', 'USER');