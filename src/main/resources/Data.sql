-- Esse arquivo foi usado somente com a intenção de testar as queries feitas no JPA
-- No restante do trabalho não existe uso de SQL
INSERT INTO categoria (nome) VALUES 
('Ação'),
('Comédia'),
('Drama'),
('Ficção Científica'),
('Documentário');

INSERT INTO video (titulo, duracao, categoria_id) VALUES
('Missão Impossível', 120, 1),
('Missão no Espaço', 95, 4),
('Uma Missão de Risco', 110, 1),
('Comédia da Vida', 85, 2),
('Drama Familiar', 130, 3),
('O Documentário Importante', 100, 5),
('Missão Secreta', 105, 1),
('Ficção Científica Avançada', 115, 4),
('Comédia Romântica', 90, 2),
('Drama Histórico', 140, 3);


INSERT INTO perfil (nome) VALUES 
('Emely Carol),
('Gustavo dos Anjos'),
('Murilo Silveira');

INSERT INTO avaliacao (perfil_id, video_id, nota, comentario) VALUES
(1, 1, 5, 'Excelente filme!'),
(1, 2, 4, 'Muito bom'),
(2, 1, 3, 'Regular'),
(2, 3, 5, 'Adorei'),
(3, 1, 4, 'Recomendo'),
(3, 4, 2, 'Não gostei');


INSERT INTO visualizacao (perfil_id, video_id, tempo_assistido) VALUES
(1, 1, 120),
(1, 2, 95),
(1, 3, 110),
(2, 1, 120),
(2, 3, 110),
(3, 1, 120),
(3, 4, 85),
(3, 5, 130),
(1, 1, 120),
(2, 1, 120);