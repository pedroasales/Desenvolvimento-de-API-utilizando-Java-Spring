-- Script de criação do banco de dados PostgreSQL
-- Execute como superusuário (postgres)

CREATE DATABASE petshop;

-- Conecte-se ao banco petshop antes de rodar a aplicação.
-- As tabelas serão criadas automaticamente pelo Hibernate (ddl-auto=update).
--
-- Tabelas geradas:
--   categoria   - categorias de produtos
--   produto     - produtos do pet shop
--   cliente     - clientes cadastrados
--   pedido      - pedidos realizados
--   item_pedido - itens de cada pedido (relacionamento pedido <-> produto)

-- Dados de exemplo (opcional — descomente após a primeira execução da API)

-- INSERT INTO categoria (nome) VALUES ('Ração'), ('Brinquedos'), ('Higiene');
-- INSERT INTO produto (nome, descricao, preco, estoque, categoria_id)
-- VALUES ('Ração Premium 10kg', 'Ração para cães adultos', 89.90, 50, 1);
-- INSERT INTO cliente (nome, email, telefone, cpf)
-- VALUES ('Maria Silva', 'maria@email.com', '11999998888', '12345678901');
