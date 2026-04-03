CREATE TABLE IF NOT EXISTS public.settings
(
    id  SERIAL PRIMARY KEY,
    code VARCHAR(255),
    value  VARCHAR(255)
);

ALTER TABLE users ALTER COLUMN telegram_id TYPE int8;
