INSERT INTO administrators (user_name, first_name, last_name, email, password)
VALUES ('admin', 'admin', 'admin', 'admin@uyp-pms.ca', 'admin')
ON CONFLICT (user_name) DO NOTHING;
