
CREATE TABLE IF NOT EXISTS public.state
(
    id  SERIAL PRIMARY KEY,
    value VARCHAR(255)
);


CREATE TABLE IF NOT EXISTS public.users
(
    id  SERIAL PRIMARY KEY,
    organisation VARCHAR(255),
    email VARCHAR(64),
    telegram_id int,
    username VARCHAR(255),
    firstname VARCHAR(255),
    lastname VARCHAR(255),
    state_id int REFERENCES public.state(id)
);


CREATE TABLE IF NOT EXISTS public.feedback
(
    id  SERIAL PRIMARY KEY,
    text text,
    user_id int REFERENCES public.users(id)
);

CREATE TABLE IF NOT EXISTS public.news
(
    id  SERIAL PRIMARY KEY,
    text text
);

CREATE TABLE IF NOT EXISTS public.user_news
(
    user_id int REFERENCES public.users(id),
    news_id int REFERENCES public.news(id)
);

CREATE TABLE IF NOT EXISTS public.vacancy
(
    id  SERIAL PRIMARY KEY,
    title VARCHAR(255),
    text text,
    technology VARCHAR(255),
    actual boolean
);


CREATE TABLE IF NOT EXISTS public.tags
(
    id  SERIAL PRIMARY KEY,
    tag VARCHAR(255)
);


CREATE TABLE IF NOT EXISTS public.responce
(
    id  SERIAL PRIMARY KEY,
    user_id int REFERENCES public.users(id) ,
    vacancy_id int REFERENCES public.vacancy(id),
    rate int,
    cv_url VARCHAR(255)
);
