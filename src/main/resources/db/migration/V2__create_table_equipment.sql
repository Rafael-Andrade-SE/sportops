CREATE TABLE equipment (
                           id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
                           name VARCHAR(100) NOT NULL,
                           category VARCHAR(50) NOT NULL,
                           quantity INTEGER NOT NULL DEFAULT 0,
                           size VARCHAR(20),
                           condition VARCHAR(20) NOT NULL DEFAULT 'NEW',
                           active BOOLEAN NOT NULL DEFAULT TRUE,
                           created_at TIMESTAMP NOT NULL DEFAULT NOW(),
                           updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);