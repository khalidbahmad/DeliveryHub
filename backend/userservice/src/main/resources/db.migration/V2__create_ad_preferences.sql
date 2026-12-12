CREATE TABLE adPreferences (
                    id                  NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                    user_id             NUMBER NOT NULL UNIQUE,
                    ads_enabled         BOOLEAN DEFAULT TRUE,
                    accepted_categories VARCHAR2(500),
                    updated_at          TIMESTAMP,
                    CONSTRAINT fk_user_profile FOREIGN KEY (user_id) REFERENCES users(id)
);



