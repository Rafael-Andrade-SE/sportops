CREATE TABLE athlete (
                         id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
                         name VARCHAR(100) NOT NULL,
                         email VARCHAR(150) NOT NULL UNIQUE,
                         phone VARCHAR(20),
                         birth_date DATE NOT NULL,
                         position VARCHAR(50) NOT NULL,
                         shirt_number INTEGER,
                         active BOOLEAN NOT NULL DEFAULT TRUE,
                         created_at TIMESTAMP NOT NULL DEFAULT NOW(),
                         updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);