DROP TABLE IF EXISTS users, messages, thread, reaction, suivre;

CREATE TABLE thread(
    tno INT,
    nomthread TEXT,
    description TEXT,
    datecreation DATE,
    uno INT,
    priver BOOLEAN,
    keyThread CHAR(16),

    CONSTRAINT PK_thread PRIMARY KEY (tno)
);

CREATE TABLE users(
    uno INT,
    nom VARCHAR(30),
    prenom VARCHAR(20),
    mail TEXT,
    datenaiss DATE,
    pseudo VARCHAR(20),
    mdp VARCHAR(32),

    CONSTRAINT PK_users PRIMARY KEY (uno) 
);

CREATE TABLE messages(
    mno INT,
    uno INT,
    tno INT,
    contenue VARCHAR(1000),
    datecreation TIMESTAMP,
    datefin TIMESTAMP,
    image TEXT,

    CONSTRAINT PK_messages PRIMARY KEY (mno),
    CONSTRAINT FK_messages_users FOREIGN KEY (uno) REFERENCES users(uno),
    CONSTRAINT FK_messages_thread FOREIGN KEY (tno) REFERENCES thread(tno)
);

CREATE TABLE reaction(
    uno INT,
    mno INT,

    CONSTRAINT PK_reaction PRIMARY KEY (uno, mno),
    CONSTRAINT FK_reaction_users FOREIGN KEY (uno) REFERENCES users(uno),
    CONSTRAINT FK_reaction_messages FOREIGN KEY (mno) REFERENCES messages(mno)
);

CREATE TABLE suivre(
    uno INT,
    tno INT,

    CONSTRAINT PK_suivre PRIMARY KEY (uno, tno),
    CONSTRAINT FK_suivre_users FOREIGN KEY (uno) REFERENCES users(uno),
    CONSTRAINT FK_suivre_thread FOREIGN KEY (tno) REFERENCES thread(tno)
);
