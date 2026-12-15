CREATE TABLE categories (
                          id            NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          name          VARCHAR2(80) NOT NULL UNIQUE,
                          icon_url      VARCHAR2(500),
);
