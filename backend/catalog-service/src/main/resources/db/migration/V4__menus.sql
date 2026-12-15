CREATE TABLE menus (
                        id            NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        store_id      NUMBER ,
                        name          VARCHAR2(150) NOT NULL,
                        description   VARCHAR2(1000),
                        active        BOOLEAN NOT NULL DEFAULT TRUE,
                        created_at    TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
                        updated_at    TIMESTAMP,
                        CONSTRAINT fk_stores_menus FOREIGN KEY (store_id) REFERENCES stores(id)
);