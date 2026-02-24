CREATE TABLE cars (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    brand TEXT NOT NULL,
    model TEXT NOT NULL,
    owner TEXT NOT NULL
);
