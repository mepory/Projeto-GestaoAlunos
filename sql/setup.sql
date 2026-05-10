
CREATE TABLE IF NOT EXISTS alunos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    curso VARCHAR(50)
);


INSERT INTO alunos (nome, email, curso) 
VALUES ('Exemplo Teste', 'teste@email.com', 'Ciência da Computação'); [cite: 8]