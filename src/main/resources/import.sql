-- ============================================================
-- Seed Data for store_catalog database
-- Auto-loaded by Hibernate when database.generation=drop-and-create
-- ============================================================

-- Categories
INSERT INTO categories (id, name, description, icon, active, created_at)
VALUES (nextval('categories_SEQ'), 'Electronics',    'Gadgets, phones, laptops and accessories',  'laptop',      true, NOW());
INSERT INTO categories (id, name, description, icon, active, created_at)
VALUES (nextval('categories_SEQ'), 'Clothing',       'Men, women and kids fashion wear',          'shirt',       true, NOW());
INSERT INTO categories (id, name, description, icon, active, created_at)
VALUES (nextval('categories_SEQ'), 'Food & Drinks',  'Fresh groceries and beverages',             'coffee',      true, NOW());
INSERT INTO categories (id, name, description, icon, active, created_at)
VALUES (nextval('categories_SEQ'), 'Books',          'Novels, textbooks, and learning materials', 'book-open',   true, NOW());
INSERT INTO categories (id, name, description, icon, active, created_at)
VALUES (nextval('categories_SEQ'), 'Sports',         'Sporting goods and fitness equipment',      'activity',    true, NOW());
INSERT INTO categories (id, name, description, icon, active, created_at)
VALUES (nextval('categories_SEQ'), 'Home & Garden',  'Furniture, decor, and garden tools',        'home',        true, NOW());

-- Products
INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'iPhone 15 Pro',
        'Apple iPhone 15 Pro with A17 Pro chip, titanium design, and pro camera system.',
        17999000.00, 25, 'Electronics',
        'https://images.unsplash.com/photo-1696446702183-cbd23a61abec?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Samsung Galaxy S24 Ultra',
        'Samsung flagship with 200MP camera, S-Pen included, and AI features.',
        16499000.00, 18, 'Electronics',
        'https://images.unsplash.com/photo-1707413400948-28ab309dc96d?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'MacBook Air M3',
        '15-inch MacBook Air with Apple M3 chip, 8GB RAM, 256GB SSD.',
        21999000.00, 12, 'Electronics',
        'https://images.unsplash.com/photo-1611186871525-9b4c7ef0e0e1?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Sony WH-1000XM5',
        'Industry-leading noise-canceling wireless headphones with 30-hour battery life.',
        4999000.00, 40, 'Electronics',
        'https://images.unsplash.com/photo-1615526675159-e248c3021d3f?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Nike Air Max 270',
        'Men running shoes with Max Air unit for all-day comfort.',
        1850000.00, 60, 'Clothing',
        'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Adidas Ultraboost 23',
        'Premium running shoes with BOOST midsole technology.',
        2299000.00, 45, 'Clothing',
        'https://images.unsplash.com/photo-1587563871167-1ee9c731aefb?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Levi''s 501 Original Jeans',
        'Classic straight-fit denim jeans. Timeless style for every occasion.',
        899000.00, 80, 'Clothing',
        'https://images.unsplash.com/photo-1542272604-787c3835535d?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Arabica Coffee Beans 500g',
        'Premium single-origin Arabica coffee beans from Aceh, Indonesia. Medium roast.',
        125000.00, 200, 'Food & Drinks',
        'https://images.unsplash.com/photo-1447933601403-0c6688de566e?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Organic Green Tea 100g',
        'Premium Japanese Matcha grade A green tea powder.',
        89000.00, 150, 'Food & Drinks',
        'https://images.unsplash.com/photo-1627435601361-ec25f5b1d0e5?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Atomic Habits - James Clear',
        'An Easy & Proven Way to Build Good Habits & Break Bad Ones. Bestseller.',
        185000.00, 100, 'Books',
        'https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'The Psychology of Money',
        'Timeless lessons on wealth, greed, and happiness by Morgan Housel.',
        165000.00, 75, 'Books',
        'https://images.unsplash.com/photo-1559526324-593bc073d938?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Yoga Mat Premium 6mm',
        'Non-slip extra-thick yoga mat with alignment lines. Eco-friendly TPE material.',
        320000.00, 55, 'Sports',
        'https://images.unsplash.com/photo-1601925228966-7bb94b47d16f?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Adjustable Dumbbell Set 2-24kg',
        'Space-saving adjustable dumbbells, 15 weight settings from 2 to 24kg.',
        1750000.00, 20, 'Sports',
        'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Minimalist Desk Lamp LED',
        'Touch-control LED desk lamp with 3 color modes and USB charging port.',
        299000.00, 90, 'Home & Garden',
        'https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=400',
        true, NOW(), NOW());

INSERT INTO products (id, name, description, price, stock, category, image_url, active, created_at, updated_at)
VALUES (nextval('products_SEQ'), 'Succulent Plant Set (6pcs)',
        'Assorted low-maintenance succulent plants in ceramic pots. Perfect for home decor.',
        175000.00, 4, 'Home & Garden',
        'https://images.unsplash.com/photo-1459156212016-c812468e2115?w=400',
        true, NOW(), NOW());
