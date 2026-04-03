-- Insert default admin user
-- Password: admin123 (bcrypt hashed)
INSERT OR IGNORE INTO users (username, password, role)
VALUES (
    'admin',
    '$2a$12$KbQiQXr8pYy1y7V8F7nT8eYx1uZr6J5yP7lZkXWz8X1p8F2Z3Q5eK',
    'ADMIN'
);

-- Sample patient
INSERT INTO patients (name, age, encryptedData)
VALUES ('John Doe', 30, 'ENCRYPTED_SAMPLE');

-- Sample appointment
INSERT INTO appointments (patientId, date, time)
VALUES (1, '2026-04-10', '10:00');

-- Sample medical record
INSERT INTO medical_records (patientId, diagnosis, treatment, createdAt)
VALUES (1, 'Flu', 'Rest and medication', '2026-04-01 10:00:00');