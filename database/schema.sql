-- ============================================
-- Pokémon Battle Simulator - Script de criação
-- ============================================

CREATE DATABASE IF NOT EXISTS pokemon_simulator;
USE pokemon_simulator;

CREATE TABLE treinador (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    data_cadastro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- tipo restrito ao enum único (sem dual-type), reforçado também na aplicação
CREATE TABLE pokemon (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo ENUM('FOGO', 'AGUA', 'ELETRICO', 'PLANTA') NOT NULL,
    hp INT NOT NULL,
    ataque INT NOT NULL,
    defesa INT NOT NULL
);

CREATE TABLE time (
    id INT AUTO_INCREMENT PRIMARY KEY,
    treinador_id INT NOT NULL,
    nome_time VARCHAR(100) NOT NULL,
    FOREIGN KEY (treinador_id) REFERENCES treinador(id)
);

-- "ordem" define a posição do Pokémon no time (qual entra primeiro em batalha)
CREATE TABLE time_pokemon (
    time_id INT NOT NULL,
    pokemon_id INT NOT NULL,
    ordem INT NOT NULL DEFAULT 1,
    PRIMARY KEY (time_id, pokemon_id),
    FOREIGN KEY (time_id) REFERENCES time(id),
    FOREIGN KEY (pokemon_id) REFERENCES pokemon(id)
);

CREATE TABLE batalha (
    id INT AUTO_INCREMENT PRIMARY KEY,
    treinador1_id INT NOT NULL,
    treinador2_id INT NOT NULL,
    vencedor_id INT NOT NULL,
    data_batalha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (treinador1_id) REFERENCES treinador(id),
    FOREIGN KEY (treinador2_id) REFERENCES treinador(id),
    FOREIGN KEY (vencedor_id) REFERENCES treinador(id)
);

-- ============================================
-- Dados de exemplo (seed)
-- ============================================

INSERT INTO pokemon (nome, tipo, hp, ataque, defesa) VALUES
('Pyraflare', 'FOGO', 100, 55, 30),
('Aquafin', 'AGUA', 110, 50, 35),
('Voltzap', 'ELETRICO', 90, 60, 25),
('Leafkin', 'PLANTA', 105, 48, 32);
