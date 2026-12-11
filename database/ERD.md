# Entity Relationship Description

- CATEGORIES (1) to PRODUCTS (many)
- SALES (1) to SALE_ITEMS (many)
- PRODUCTS (1) to SALE_ITEMS (many)
- SALES (1) to PAYMENTS (1)

Primary keys: category_id, product_id, sale_id, sale_item_id and payment_id. Foreign keys connect products to categories, sale_items to sales and products, and payments to sales. The sale_items table stores unit_price at the time of purchase to preserve historical prices.
