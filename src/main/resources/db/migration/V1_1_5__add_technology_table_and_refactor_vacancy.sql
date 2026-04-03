CREATE TABLE IF NOT EXISTS technologies (
                              id SERIAL PRIMARY KEY,
                              active_count INTEGER,
                              name VARCHAR(255),
                              reserve_count INTEGER
);

ALTER TABLE vacancy ADD COLUMN technology_id BIGINT;

ALTER TABLE vacancy ADD CONSTRAINT fk_technology_id
    FOREIGN KEY (technology_id) REFERENCES technologies(id);