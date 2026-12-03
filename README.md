# Formula1



# 🏎️ Sistema de Gerenciamento de Fórmula 1
Sistema desenvolvido em **Java** com integração ao **MySQL**, para gerenciamento de equipes, pilotos, campeonatos e Grandes Prêmios da Fórmula 1.

O projeto aplica conceitos fundamentais da Programação Orientada a Objetos (POO), como encapsulamento, herança, associação entre classes, tratamento de exceções e persistência de dados utilizando JDBC.

### Classe `Equipe` 🏁

Representa uma equipe da Fórmula 1.
**Atributos:**
- `nome` (`String`)
- `paisOrigem` (`String`)
- `chefeEquipe` (`String`)
- `pilotos` (`List<Piloto>`)
**Principais métodos:**
- `adicionarPiloto(Piloto piloto)` – adiciona um piloto à equipe, respeitando o limite de dois pilotos e verificando vínculos existentes.
- `calcularPontosEquipe()` – retorna a soma dos pontos dos pilotos da equipe.
- `getPilotos()` – retorna a lista de pilotos vinculados.

### Classe `Piloto` 🏎️

Representa um piloto da Fórmula 1.
**Atributos:**
- `nome` (`String`)
- `numeroCarro` (`int`)
- `nacionalidade` (`String`)
- `equipe` (`Equipe`)
- `pontosTemporada` (`int`)
**Principais métodos:**
- `adicionarPontos(int pontos)` – adiciona pontos à pontuação do piloto, impedindo valores negativos.
- `definirEquipe(Equipe equipe)` – estabelece o vínculo com a equipe.
- `exibirFicha()` – apresenta as informações do piloto.

### Classe `PilotoCampeao` 🏆
Especialização da classe `Piloto`, utilizando o conceito de **herança**.

Possui os seguintes atributos adicionais:
- `titulosMundiais` (`int`)
- `anoPrimeiroTitulo` (`int`)

**Principais métodos:**
- `exibirTitulo()` – apresenta o histórico de títulos mundiais.
- `comemorarComChampagne()` – simula a comemoração de um título.

### Classe `Campeonato` 🏆

Responsável por organizar os pilotos, equipes e Grandes Prêmios de uma temporada.

**Atributos:**
- `nome` (`String`)
- `ano` (`int`)
- `listaPilotos` (`List<Piloto>`)
- `listaEquipes` (`List<Equipe>`)
- `listaPremios` (`List<GrandePremio>`)

**Principais métodos:**
- `cadastrarPiloto(Piloto piloto)` – adiciona um piloto ao campeonato, verificando duplicidade e número do carro.
- `cadastrarEquipe(Equipe equipe)` – registra uma equipe.
- `adicionarPremio(GrandePremio premio)` – adiciona um Grande Prêmio.
- `buscarPilotoPorNumero(int numero)` – localiza um piloto pelo número do carro.
- `calcularClassificacaoPilotos()` – organiza os pilotos pela pontuação.
- `calcularClassificacaoEquipes()` – organiza as equipes pela pontuação.
- `determinarCampeao()` – identifica o piloto com maior pontuação.
- `determinarEquipeCampea()` – identifica a equipe com maior pontuação.
- `exibirClassificacaoPilotos()` – apresenta o ranking de pilotos.
- `exibirClassificacaoEquipes()` – apresenta o ranking de equipes.

### Classe `GrandePremio` 🏁

Representa uma etapa da competição.

**Atributos:**
- `nome` (`String`)
- `circuito` (`String`)
- `data` (`String`)
- `gridLargada` (`List<Piloto>`)
- `resultadoCorrida` (`List<Piloto>`)
- `pontosDistribuidos` (`boolean`)

**Principais métodos:**
- `definirGrid(List<Piloto> grid)` – define a ordem de largada.
- `registrarResultado(List<Piloto> resultado)` – registra a classificação final da corrida.
- `distribuirPontos()` – distribui os pontos conforme a posição dos pilotos.
- `exibirResultado()` – apresenta o resultado da corrida.

### Classes de persistência — Repositories 💾

Responsáveis por realizar a comunicação entre a aplicação Java e o banco de dados MySQL.

**`EquipeRepository`**
- `cadastrar(Equipe equipe)`
- `listar()`
- `buscarIdPorNome(String nome)`

**`PilotoRepository`**
- `cadastrar(Piloto piloto, int equipeId)`
- `listar()`

**`CampeonatoRepository`**
- `cadastrar(Campeonato campeonato)`
- `listar()`
- `buscarId(String nome, int ano)`

**`GrandePremioRepository`**
- `cadastrar(GrandePremio premio, int campeonatoId)`
- `listar()`

### Classe `Conexao`

Responsável por estabelecer a conexão com o banco de dados MySQL utilizando JDBC.

### Pacote `exceptions` 

- `EquipeCheiaException` – unchecked
- `PilotoJaVinculadoException` – unchecked
- `CadastroDuplicadoException` –  unchecked
- `CorridaInvalidaException` –  unchecked

