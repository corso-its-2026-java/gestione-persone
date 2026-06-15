CREATE TABLE persona (
     id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
     nome VARCHAR(255),
     cognome VARCHAR(255),
     eta VARCHAR(255),
     email VARCHAR(255),
     indirizzo VARCHAR(255)
);