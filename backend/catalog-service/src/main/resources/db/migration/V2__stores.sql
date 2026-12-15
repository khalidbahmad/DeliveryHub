CREATE TABLE stores (
                        id            NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        owner_user_id NUMBER ,
                        category_id   NUMBER,
                        name          VARCHAR2(150) NOT NULL,
                        description   VARCHAR2(1000),
                        phone         VARCHARE2(20),
                        street        VARCHAR2(255),
                        city          VARCHAR2(100),
                        latitude      NUMBER(9,6) NOT NULL,
                        logo_url      VARCHARE2(500) NOT NULL,
                        active        BOOLEAN NOT NULL DEFAULT TRUE,
                        created_at    TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
                        updated_at    TIMESTAMP,
                        CONSTRAINT fk_user_stores FOREIGN KEY (owner_user_id) REFERENCES user(id)
                        CONSTRAINT fk_category_sores FOREIGN KEY (category_id) REFERENCES categories(id)
);