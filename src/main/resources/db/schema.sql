CREATE TABLE IF NOT EXISTS holidays (
                                        id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                        date DATE NOT NULL,
                                        description VARCHAR(255)
);
INSERT INTO holidays (date, description) VALUES
                                             ('2025-01-01', 'New Year'),
                                             ('2025-12-25', 'Christmas'),
                                             ('2025-07-04', 'Independence Day');


CREATE TABLE IF NOT EXISTS business_hours (
                                              id SERIAL PRIMARY KEY,
                                              day_of_week INT NOT NULL,
                                              start_time TIME NOT NULL,
                                              end_time TIME NOT NULL,
                                              timezone VARCHAR(50) NOT NULL
);

-- Insert 8 AM to 5 PM EST for weekdays
INSERT INTO business_hours (day_of_week, start_time, end_time, timezone) VALUES
                                                                             (1, '08:00:00', '17:00:00', 'America/New_York'),
                                                                             (2, '08:00:00', '17:00:00', 'America/New_York'),
                                                                             (3, '08:00:00', '17:00:00', 'America/New_York'),
                                                                             (4, '08:00:00', '17:00:00', 'America/New_York'),
                                                                             (5, '08:00:00', '17:00:00', 'America/New_York');