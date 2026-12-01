CREATE TABLE users (
    id            BIGINT PRIMARY KEY,
    email         VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    role          VARCHAR(20)  NOT NULL
);

CREATE TABLE classrooms (
    id       BIGINT PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    owner_id BIGINT NOT NULL REFERENCES users (id)
);

CREATE TABLE classroom_teachers (
    classroom_id BIGINT NOT NULL REFERENCES classrooms (id),
    teacher_id   BIGINT NOT NULL REFERENCES users (id),
    PRIMARY KEY (classroom_id, teacher_id)
);

CREATE TABLE students (
    id             BIGINT PRIMARY KEY,
    classroom_id   BIGINT NOT NULL REFERENCES classrooms (id),
    name           VARCHAR(100) NOT NULL,
    birth_date     DATE NOT NULL,
    guardian_email VARCHAR(255) NOT NULL,
    reading_level  INT NOT NULL,
    notes          VARCHAR(2000)
);

CREATE TABLE reports (
    id         BIGINT PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students (id),
    term       VARCHAR(20) NOT NULL,
    summary    VARCHAR(2000) NOT NULL
);
