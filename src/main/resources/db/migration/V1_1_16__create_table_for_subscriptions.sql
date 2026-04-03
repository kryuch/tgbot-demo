CREATE TABLE IF NOT EXISTS public.user_subscription (
    user_id int REFERENCES public.users(id),
    technology_id int REFERENCES public.technologies(id),
    actual boolean DEFAULT false,
    id SERIAL PRIMARY KEY,
    UNIQUE (user_id, technology_id),
    created_at TIMESTAMP WITHOUT TIME ZONE default NOW()
);

