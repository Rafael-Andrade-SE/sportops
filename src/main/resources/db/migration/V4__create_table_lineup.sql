CREATE TABLE lineup (
                        id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
                        title VARCHAR(100) NOT NULL,
                        match_date TIMESTAMP NOT NULL,
                        opponent VARCHAR(100),
                        location VARCHAR(150),
                        active BOOLEAN NOT NULL DEFAULT TRUE,
                        created_at TIMESTAMP NOT NULL DEFAULT NOW(),
                        updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE lineup_athlete (
                                lineup_id UUID NOT NULL REFERENCES lineup(id),
                                athlete_id UUID NOT NULL REFERENCES athlete(id),
                                position VARCHAR(50),
                                PRIMARY KEY (lineup_id, athlete_id)
);