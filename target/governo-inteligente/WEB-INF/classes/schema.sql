-- services
CREATE TABLE IF NOT EXISTS services (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  description TEXT
);

INSERT INTO services (name, description) VALUES
('Emissão de RG','Solicite a emissão da 1ª ou 2ª via da carteira de identidade'),
('Agendamento de Passaporte','Agende sua ida ao posto para emitir ou renovar seu passaporte'),
('IPTU Online','Consulta e pagamento do IPTU');

-- appointments
CREATE TABLE IF NOT EXISTS appointments (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  cpf VARCHAR(20) NOT NULL,
  email VARCHAR(255),
  phone VARCHAR(50),
  service_name VARCHAR(255),
  date DATE,
  time TIME
);

-- contacts
CREATE TABLE IF NOT EXISTS contacts (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255),
  subject VARCHAR(255),
  message CLOB,
  created_at TIMESTAMP
);

-- expenses
CREATE TABLE IF NOT EXISTS expenses (
  id INT AUTO_INCREMENT PRIMARY KEY,
  date DATE,
  category VARCHAR(100),
  description VARCHAR(400),
  value DOUBLE
);

INSERT INTO expenses (date, category, description, value) VALUES
('2025-09-01','Saúde','Compra de equipamentos hospitalares',15000000),
('2025-09-05','Educação','Reforma de escolas municipais',8500000),
('2025-09-10','Infraestrutura','Pavimentação de vias urbanas',22300000),
('2025-09-12','Segurança','Aquisição de viaturas',4200000);
