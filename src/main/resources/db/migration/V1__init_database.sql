CREATE TABLE IF NOT EXISTS users (

    id INT PRIMARY KEY, 
    firstname VARCHAR(255),
    lastname VARCHAR(255),
    email VARCHAR(255),
    password VARCHAR(255),
    phone_number VARCHAR(255),
    roles Text[]
);

CREATE SEQUENCE IF NOT EXISTS  users_seq START WITH 1 INCREMENT BY 1;

ALTER TABLE users ALTER COLUMN id SET DEFAULT nextval('users_seq');