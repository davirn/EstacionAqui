INSERT INTO users (id, name, email, password, role, email_verified)
VALUES (
    '00000000-0000-0000-0000-000000000001',
    'Administrador',
    'admin@estacionaqui.com',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    'ADMIN', TRUE
) ON CONFLICT (email) DO NOTHING;

INSERT INTO users (id, name, email, password, role, email_verified)
VALUES (
    '00000000-0000-0000-0000-000000000002',
    'Operador Exemplo',
    'operador@estacionaqui.com',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    'OPERATOR', TRUE
) ON CONFLICT (email) DO NOTHING;

INSERT INTO parking_lots (id, name, address, city, state, latitude, longitude,
    price_per_hour, open_time, close_time, total_spots, status, owner_id)
VALUES (
    '10000000-0000-0000-0000-000000000001',
    'Estacionamento Centro',
    'Rua das Flores, 100 - Centro',
    'Sao Paulo', 'SP', -23.5505, -46.6333,
    8.00, '06:00', '22:00', 50, 'ACTIVE',
    '00000000-0000-0000-0000-000000000002'
) ON CONFLICT DO NOTHING;
