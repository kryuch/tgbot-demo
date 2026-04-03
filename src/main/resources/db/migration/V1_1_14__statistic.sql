CREATE TABLE IF NOT EXISTS public.logs
(
    id  SERIAL PRIMARY KEY,
    user_id int REFERENCES public.users(id),
    command VARCHAR(64),
    created_at TIMESTAMP WITHOUT TIME ZONE default NOW(),
    parameters VARCHAR(255)
    );
