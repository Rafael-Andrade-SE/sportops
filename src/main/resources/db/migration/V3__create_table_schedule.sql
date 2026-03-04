CREATE TABLE schedule (
                          id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
                          title VARCHAR(100) NOT NULL,
                          description TEXT,
                          event_type VARCHAR(30) NOT NULL,
                          event_date TIMESTAMP NOT NULL,
                          location VARCHAR(150),
                          active BOOLEAN NOT NULL DEFAULT TRUE,
                          created_at TIMESTAMP NOT NULL DEFAULT NOW(),
                          updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);