ALTER TABLE public.settings ADD UNIQUE (code);

INSERT into public.settings (code, value) VALUES ('tg_user', '') ON CONFLICT DO NOTHING;