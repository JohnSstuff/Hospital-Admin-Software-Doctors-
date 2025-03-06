--author js2377
--Database for Patient details that the doctor may need to access
CREATE TABLE patients(
    pId CHAR(4),
    firstName VARCHAR(300),
    lastName VARCHAR(300),
    gender CHAR(1) CHECK (gender IN('M','F','O')),
    area VARCHAR (200),
    PRIMARY KEY(pId)
);