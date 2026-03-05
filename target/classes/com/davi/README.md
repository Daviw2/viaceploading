# ViaCEP Loading

Projeto Java utilizando Maven que consulta endereços através da API ViaCEP.

## Tecnologias utilizadas

- Java
- Maven
- Gson
- API ViaCEP

## Funcionamento

O programa solicita ao usuário um CEP, faz a consulta na API ViaCEP e exibe o endereço correspondente.

A consulta é realizada em uma **thread separada**, enquanto a thread principal exibe uma **animação de carregamento** no terminal até que a busca seja concluída.

## Exemplo de execução

Informe o CEP (somente números): 01001000

Buscando CEP 01001000...

Logradouro: Praça da Sé  
Bairro: Sé  
Cidade: São Paulo - SP