-- CRIAÇÃO DO BANCO E TABELAS
CREATE DATABASE IF NOT EXISTS db_show_tracker;
USE db_show_tracker;

CREATE TABLE IF NOT EXISTS generos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS artistas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    id_genero BIGINT NOT NULL,
    pais VARCHAR(100),
    descricao TEXT,
    FOREIGN KEY (id_genero) REFERENCES generos(id)
);

CREATE TABLE IF NOT EXISTS locais (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    endereco VARCHAR(255),
    cidade VARCHAR(100) NOT NULL,
    estado VARCHAR(100) NOT NULL,
    capacidade INT
);

CREATE TABLE IF NOT EXISTS shows (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    data DATE NOT NULL,
    descricao TEXT,
    status ENUM('FUI', 'QUERO_IR', 'CANCELADO', 'PLANEJADO') NOT NULL,
    id_artista BIGINT NOT NULL,
    id_local BIGINT NOT NULL,
    preco_ingresso DECIMAL(10, 2),
    avaliacao INT,
    observacoes TEXT,
    FOREIGN KEY (id_artista) REFERENCES artistas(id),
    FOREIGN KEY (id_local) REFERENCES locais(id)
);

CREATE TABLE IF NOT EXISTS faixas_setlist (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_show BIGINT NOT NULL,
    nome_faixa VARCHAR(255) NOT NULL,
    ordem_faixa INT,
    FOREIGN KEY (id_show) REFERENCES shows(id)
);

-- (Em seguida você pode manter as inserções que já criou)
-- INSERÇÃO DE DADOS
INSERT INTO generos (nome) VALUES
('K-Pop'), ('Nu Metal'), ('Metal Alternativo'), ('Metalcore'), ('Rock Alternativo');

INSERT INTO artistas (nome, id_genero, pais, descricao) VALUES
('ATEEZ', 1, 'Coreia do Sul', 'Grupo de K-Pop conhecido por suas performances energéticas.'),
('Slipknot', 2, 'Estados Unidos', 'Banda de nu metal mascarada.'),
('Bad Omens', 3, 'Estados Unidos', 'Banda de metalcore com influências eletrônicas.'),
('Bring Me The Horizon', 4, 'Reino Unido', 'Banda que evoluiu do metalcore para o rock alternativo.'),
('System of a Down', 3, 'Estados Unidos', 'Banda de metal alternativo com influências armênias.'),
('Linkin Park', 2, 'Estados Unidos', 'Banda de nu metal/rock alternativo que retornou com nova vocalista Emily.');

INSERT INTO locais (nome, endereco, cidade, estado, capacidade) VALUES
('Estádio do Morumbi', 'Praça Roberto Gomes Pedrosa, 1', 'São Paulo', 'SP', 70000),
('Allianz Parque', 'Av. Francisco Matarazzo, 1705', 'São Paulo', 'SP', 43000),
('Autódromo de Interlagos', 'Av. Senador Teotônio Vilela, 261', 'São Paulo', 'SP', 60000),
('Pedreira Paulo Leminski', 'R. João Gava, 970', 'Curitiba', 'PR', 25000);

INSERT INTO shows (titulo, data, descricao, status, id_artista, id_local, preco_ingresso, avaliacao, observacoes) VALUES
('ATEEZ WORLD TOUR - SP', '2023-08-26', 'Primeira experiência em show grande de K-Pop, no Allianz.', 'FUI', 1, 2, 450.00, 5, 'Energia surreal, muito bom!'),
('Knotfest Brasil 2024', '2024-10-21', 'Festival com Slipknot e Bad Omens, experiência incrível no rock.', 'FUI', 2, 2, 700.00, 5, 'Slipknot e Bad Omens foram demais!'),
('Bring Me The Horizon', '2024-11-30', 'Minha banda favorita no dia do meu aniversário, surreal! Foi no Allianz Parque.', 'FUI', 4, 2, 380.00, 5, 'O melhor show da minha vida!'),
('System of a Down - WAKE UP', '2025-05-14', 'Experiência maluca, surreal, insana, abismal, incrível com minha mãe!', 'FUI', 5, 3, 600.00, 5, 'Valores e emoções indescritíveis, show épico!'),
('ATEEZ - Tour 2026', '2026-03-15', 'Quero ir novamente com minha irmã!', 'QUERO_IR', 1, 2, 500.00, NULL, 'Economizando para os ingressos e a viagem com a mana.'),
('Linkin Park - Nova Turnê', '2025-11-04', 'Show da nova fase do Linkin Park em Curitiba, com a Emily!', 'QUERO_IR', 6, 4, 400.00, NULL, 'Mal posso esperar para ver a nova vocalista ao vivo!');

INSERT INTO faixas_setlist (id_show, nome_faixa, ordem_faixa) VALUES
(1, 'Guerilla', 1), (1, 'Wonderland', 2), (1, 'HALAZIA', 3),
(2, 'Duality', 1), (2, 'Psychosocial', 2), (2, 'Wait and Bleed', 3),
(3, 'DArkSide', 1), (3, 'Sleepwalking', 2), (3, 'AmEN!', 3), (3, 'Throne', 4),
(4, 'B.Y.O.B.', 1), (4, 'Chop Suey!', 2), (4, 'Toxicity', 3), (4, 'Sugar', 4);