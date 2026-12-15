CREATE TABLE menu_procucts (
                    menu_id         NUMBER ,
                    products_id     NUMBER,
                    CONSTRAINT fk_menu_menu_P FOREIGN KEY (menu_id) REFERENCES menus(id)
                    CONSTRAINT fk_products_menu_P FOREIGN KEY (products_id) REFERENCES products(id)
);