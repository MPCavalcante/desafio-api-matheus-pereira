# Desafio API

Projeto de automação de testes de API utilizando Java + Rest Assured

# Tecnologias utilizadas

java 21
Maven
JUnit 5
Rest Assured
Lombok
Jackson
Allure Report
GitHub Actions
GitHub Pages

# Executar testes

mvn clean test

# Gerar relatório Allure

mvn allure:report ou mvn allure:serve

# Endpoints testados

GET /breeds/list/all
GET /breed/{breed}/images
GET /breeds/image/random

# Cenários automatizados

Listar todas as raças com sucesso
Validar status code 200
Validar status sucesso
Validar retorno de raças conhecidas

# Imagens por raça

Buscar imagens da raça hound
Validar status code 200
Validar lista de imagens
Validar URLs retornadas

# Imagem aleatória

Buscar imagem aleatória
Validar status code 200
Validar URL retornada

# Cenário negativo

Buscar raça inexistente
Validar retorno de erro
