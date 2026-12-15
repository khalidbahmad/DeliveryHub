CREATE TABLE products (
                        id            NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        name          VARCHAR2(150) NOT NULL,
                        description   VARCHAR2(1000),
                        price         NUMBER(10,6) NOT NULL CHECK price>=0,
                        image_url     VARCHARE2(500),
                        availale       BOOLEAN NOT NULL DEFAULT TRUE,
                        created_at    TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
                        updated_at    TIMESTAMP,
);