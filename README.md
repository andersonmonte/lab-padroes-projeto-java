# Padrões de Projetos em Java 

Este projeto foi desenvolvido para exercitar a aplicação de padrões de projetos em Java.

Para o exercício proposto, foram escolhidos os três padrões abaixo:
- Singleton
- Builder
- Strategy

---

## Aplicação dos Padrões de Projeto

Cada padrão de projeto foi aplicado da seguinte forma:

### Singleton

- **Criação**: classe `BaseColaboradores`, aonde é criada uma pequena lista para simular uma base de colaboradores e seus dados funcionais.
- **Utilização**: classe `FolhaService`, que recupera a instância singleton para acessar a lista de colaboradores.

### Builder

- **Criação**: classe `Colaborador`, aonde os atributos opcionais possuem os seus próprios métodos "Builder".
- **Utilização**: classe `BaseColaboradores`, cuja lista de colaboradores possui objetos construídos com os métodos "Builder".

### Strategy

- **Criação**: interface `Remuneracao` e classes `RemuneracaoDev` e `RemuneracaoTechLead`, que possuem as estratégias de cálculos de remunerações.
- **Utilização**: classe `FolhaService`, que recupera a estratégia de cálculo a ser aplicada, a depender do cargo do colaborador.