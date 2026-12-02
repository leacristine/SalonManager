CREATE DATABASE salon;

USE salon;

CREATE TABLE cliente (

    id INT AUTO_INCREMENT PRIMARY KEY,

    nome VARCHAR(100) NOT NULL,

    telefone VARCHAR(20),

    email VARCHAR(100),

    observacao VARCHAR(255)

);

CREATE TABLE profissional (

    id INT AUTO_INCREMENT PRIMARY KEY,

    nome VARCHAR(100) NOT NULL,

    telefone VARCHAR(20),

    email VARCHAR(100),

    especialidade VARCHAR(100) NOT NULL

);

CREATE TABLE servico (

    id INT AUTO_INCREMENT PRIMARY KEY,

    descricao VARCHAR(100) NOT NULL,

    valor DECIMAL(10,2) NOT NULL

);

CREATE TABLE agendamento (

    id INT AUTO_INCREMENT PRIMARY KEY,

    cliente_id INT NOT NULL,

    profissional_id INT NOT NULL,

    data_hora DATETIME NOT NULL,

    status VARCHAR(30) NOT NULL,

    CONSTRAINT fk_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES cliente(id),

    CONSTRAINT fk_profissional
        FOREIGN KEY (profissional_id)
        REFERENCES profissional(id)

);

CREATE TABLE item_agendamento (

    id INT AUTO_INCREMENT PRIMARY KEY,

    agendamento_id INT NOT NULL,

    servico_id INT NOT NULL,

    quantidade INT NOT NULL,

    CONSTRAINT fk_agendamento
        FOREIGN KEY (agendamento_id)
        REFERENCES agendamento(id),

    CONSTRAINT fk_servico
        FOREIGN KEY (servico_id)
        REFERENCES servico(id)

);