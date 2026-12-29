CREATE TABLE livro (
    id INT AUTO_INCREMENT PRIMARY KEY,
    autor VARCHAR(100) NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    ano_publicacao INT,
    ISBN VARCHAR(20)
);
