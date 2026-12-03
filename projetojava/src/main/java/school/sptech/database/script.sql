
CREATE DATABASE IF NOT EXISTS formula1;

USE formula1;


CREATE TABLE equipe (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        nome VARCHAR(100) NOT NULL UNIQUE,
                        pais_origem VARCHAR(60) NOT NULL,
                        chefe_equipe VARCHAR(100) NOT NULL
);

CREATE TABLE piloto (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                     nome VARCHAR(100) NOT NULL,
                        numero_carro INT NOT NULL UNIQUE,
                      nacionalidade VARCHAR(60) NOT NULL,
                        pontos_temporada INT DEFAULT 0,
                        equipe_id INT NOT NULL,

                        CONSTRAINT fk_piloto_equipe
                            FOREIGN KEY (equipe_id)
                                REFERENCES equipe(id));


CREATE TABLE campeonato (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            nome VARCHAR(100) NOT NULL,
                            ano INT NOT NULL,

                            CONSTRAINT uk_campeonato
                                UNIQUE (nome, ano)
);


CREATE TABLE grande_premio (
                               id INT AUTO_INCREMENT PRIMARY KEY,
                               nome VARCHAR(100) NOT NULL,
                               circuito VARCHAR(100) NOT NULL,
                               data DATE NOT NULL,
                               campeonato_id INT NOT NULL,

                               CONSTRAINT fk_gp_campeonato
                                   FOREIGN KEY (campeonato_id)
                                       REFERENCES campeonato(id)
);


SHOW TABLES;
