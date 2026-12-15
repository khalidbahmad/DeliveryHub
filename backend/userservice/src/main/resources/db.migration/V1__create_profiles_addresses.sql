CREATE TABLE profiles (
                       id            NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       phone         VARCHAR2(20),
                       avatar_url    VARCHAR2(500),
                       birth_date    DATE,
                       user_id       NUMBER NOT NULL UNIQUE,
                       created_at    TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
                       updated_at    TIMESTAMP,
                       CONSTRAINT fk_user_profile FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE addresses (
                        id            NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        label         VARCHAR2(50),
                        street        VARCHAR2(255) NOT NULL,
                        city          VARCHAR2(100) NOT NULL,
                        postal_code   VARCHAR2(20),
                        latitude      NUMBER(9,6) NOT NULL,
                        longitude     NUMBER(9,6) NOT NULL,
                        is_default    BOOLEAN DEFAULT FALSE,
                        user_id       NUMBER NOT NULL,
                        created_at    TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
                        updated_at    TIMESTAMP,
                        CONSTRAINT fk_user_addresses FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE INDEX idx_address_user ON addresses(user_id);