
package school.sptech;
import java.util.List;
import school.sptech.repository.EquipeRepository;
import school.sptech.repository.PilotoRepository;
import school.sptech.repository.GrandePremioRepository;
import school.sptech.repository.CampeonatoRepository;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        testarMetodosExtras();

        Scanner scanner = new Scanner(System.in);
        EquipeRepository equipeRepository = new EquipeRepository();

        PilotoRepository pilotoRepository = new PilotoRepository();

        GrandePremioRepository gpRepository = new GrandePremioRepository();

        CampeonatoRepository campeonatoRepository = new CampeonatoRepository();

        int opcao = -1;
        while (opcao != 0) {

            System.out.println("       FORMULA 1 - CADASTROS");
            System.out.println("================================");
            System.out.println("1 - Cadastrar equipe");
            System.out.println("2 - Cadastrar piloto");
            System.out.println("3 - Cadastrar campeonato");
            System.out.println("4 - Cadastrar Grande Premio");
            System.out.println("5 - Listar equipes");
            System.out.println("6 - Listar pilotos");
            System.out.println("7 - Listar campeonatos");
            System.out.println("8 - Listar Grandes Premios");
            System.out.println("0 - Sair");
            System.out.println("================================");

            System.out.print("Escolha uma opcao: ");

            opcao = lerInteiro(scanner);

            try {
                switch (opcao) {
                    case 1: cadastrarEquipe(scanner, equipeRepository);
                        break;
                    case 2:
                        cadastrarPiloto(scanner, equipeRepository, pilotoRepository);
                        break;

                    case 3:
                        cadastrarCampeonato(scanner, campeonatoRepository);
                        break;
                    case 4: cadastrarGrandePremio(scanner, gpRepository, campeonatoRepository);
                        break;

                    case 5:
                        listarEquipes(equipeRepository);
                        break;

                    case 6:
                        listarPilotos(pilotoRepository);
                        break;
                    case 7:
                        listarCampeonatos(campeonatoRepository);
                        break;
                    case 8:
                        listarGrandesPremios(gpRepository);
                        break;
                    case 0:
                        System.out.println("Encerrando o sistema. Ate logo!");
                        break;
                    default: System.out.println("Opcao invalida. Tente novamente.");}
            } catch (RuntimeException e) {

                System.out.println("\nErro: " + e.getMessage());}}
        scanner.close();}

    // CADASTRAR EQUIPE

    public static void cadastrarEquipe(Scanner scanner, EquipeRepository repository) {

        System.out.println("\n=== CADASTRAR EQUIPE ===");
        System.out.print("Nome da equipe: ");
        String nome = scanner.nextLine();
        System.out.print("Pais de origem: ");
        String pais = scanner.nextLine();
        System.out.print("Chefe da equipe: ");
        String chefe = scanner.nextLine();
        Equipe equipe = new Equipe(nome, pais, chefe);
        repository.cadastrar(equipe);
        System.out.println("Equipe cadastrada com sucesso!");
    }

    // CADASTRAR PILOTO

    public static void cadastrarPiloto(Scanner scanner, EquipeRepository equipeRepository, PilotoRepository pilotoRepository) {

        System.out.println("\n=== CADASTRAR PILOTO ===");
        System.out.print("Nome do piloto: ");
        String nome = scanner.nextLine();
        System.out.print("Numero do carro: ");
        int numero = lerInteiro(scanner);
        System.out.print("Nacionalidade: ");
        String nacionalidade = scanner.nextLine();
        System.out.print("Nome da equipe: ");
        String nomeEquipe = scanner.nextLine();

        int idEquipe =
                equipeRepository.buscarIdPorNome(nomeEquipe);

        Piloto piloto = new Piloto(nome, numero, nacionalidade);

        pilotoRepository.cadastrar(piloto, idEquipe);
        System.out.println("Piloto cadastrado com sucesso!");}
    // CADASTRAR CAMPEONATO

    public static void cadastrarCampeonato(Scanner scanner, CampeonatoRepository repository) {

        System.out.println("\n=== CADASTRAR CAMPEONATO ===");
        System.out.print("Nome do campeonato: ");
        String nome = scanner.nextLine();
        System.out.print("Ano da temporada: ");
        int ano = lerInteiro(scanner);

        Campeonato campeonato = new Campeonato(nome, ano);

        repository.cadastrar(campeonato);

        System.out.println("Campeonato cadastrado com sucesso!");}

    // CADASTRAR GRANDE PREMIO

    public static void cadastrarGrandePremio(Scanner scanner, GrandePremioRepository gpRepository, CampeonatoRepository campeonatoRepository) {

        System.out.println("\n=== CADASTRAR GRANDE PREMIO ===");

        System.out.print("Nome do Grande Premio: ");
        String nome = scanner.nextLine();
        System.out.print("Nome do circuito: ");
        String circuito = scanner.nextLine();
        System.out.print("Data (dd/MM/yyyy): ");
        String data = scanner.nextLine();
        System.out.print("Nome do campeonato: ");
        String nomeCampeonato = scanner.nextLine();
        System.out.print("Ano do campeonato: ");
        int ano = lerInteiro(scanner);
        int idCampeonato = campeonatoRepository.buscarId(nomeCampeonato, ano);

        GrandePremio gp = new GrandePremio(nome, circuito, data);

        gpRepository.cadastrar(gp, idCampeonato);
        System.out.println("Grande Premio cadastrado com sucesso!");}

    // LISTAR EQUIPES

    public static void listarEquipes(EquipeRepository repository) {
        System.out.println("\n=== EQUIPES CADASTRADAS ===");
        for (Equipe equipe : repository.listar()) {
            System.out.println("------------------------");
            System.out.println("Nome: " + equipe.getNome());
            System.out.println("Pais: " + equipe.getPaisOrigem());
            System.out.println("Chefe: " + equipe.getChefeEquipe());}}

    // LISTAR PILOTOS

    public static void listarPilotos(
            PilotoRepository repository) {

        System.out.println("\n=== PILOTOS CADASTRADOS ===");

        for (Piloto piloto : repository.listar()) {

            System.out.println("------------------------");
            System.out.println("Nome: " + piloto.getNome());
            System.out.println("Numero: " + piloto.getNumeroCarro());
            System.out.println("Nacionalidade: " + piloto.getNacionalidade());
            System.out.println("Equipe: " + piloto.getEquipe().getNome());
            System.out.println("Pontos: " + piloto.getPontosTemporada());}}
    // LISTAR CAMPEONATOS

    public static void listarCampeonatos(
            CampeonatoRepository repository) {

        System.out.println("\n=== CAMPEONATOS CADASTRADOS ===");

        for (Campeonato campeonato : repository.listar()) {

            System.out.println("------------------------");
            System.out.println("Nome: " + campeonato.getNome());
            System.out.println("Ano: " + campeonato.getAno());}}

    // LISTAR GRANDES PREMIOS

    public static void listarGrandesPremios(
            GrandePremioRepository repository) {

        System.out.println("\n=== GRANDES PREMIOS CADASTRADOS ===");

        for (GrandePremio gp : repository.listar()) {

            System.out.println("------------------------");
            System.out.println("Nome: " + gp.getNome());
            System.out.println("Circuito: " + gp.getCircuito());
            System.out.println("Data: " + gp.getData());}}

    // LER NUMEROS

    public static int lerInteiro(Scanner scanner) {

        while (true) {

            try {
                int numero = Integer.parseInt(scanner.nextLine());
                return numero;
            } catch (NumberFormatException e) {
                System.out.print("Digite um numero valido: ");}}
    }


    public static void testarMetodosExtras() {

        System.out.println("\n================================");
        System.out.println(" SIMULAÇÃO DE FORMULA1");
        System.out.println("================================");

        Equipe ferrari = new Equipe(
                "Ferrari",
                "Italia",
                "Fred Vasseur");

        Equipe mclaren = new Equipe(
                "McLaren",
                "Reino Unido",
                "Andrea Stella");

        Piloto piloto1 = new Piloto("Charles Leclerc", 16, "Monaco");
        Piloto piloto2 = new Piloto("Lewis Hamilton", 44, "Reino Unido");

        Piloto piloto3 = new Piloto("Lando Norris", 4, "Reino Unido");
        Piloto piloto4 = new Piloto("Oscar Piastri", 81, "Australia");

        ferrari.adicionarPiloto(piloto1);
        ferrari.adicionarPiloto(piloto2);
        mclaren.adicionarPiloto(piloto3);
        mclaren.adicionarPiloto(piloto4);
        System.out.println(ferrari);
        System.out.println(mclaren);
        System.out.println("Pilotos Ferrari: " + ferrari.getPilotos().size());
        System.out.println("Pilotos McLaren: " + mclaren.getPilotos().size());


        piloto1.adicionarPontos(100);
        piloto2.adicionarPontos(80);
        piloto3.adicionarPontos(60);
        piloto4.adicionarPontos(40);

        System.out.println("\n--- ver pontos ---");

        piloto1.exibirFicha();
        piloto3.exibirFicha();
        Campeonato campeonato = new Campeonato(
                "Formula 1",
                2026);



        campeonato.cadastrarEquipe(ferrari);
        campeonato.cadastrarEquipe(mclaren);

        campeonato.cadastrarPiloto(piloto1);
        campeonato.cadastrarPiloto(piloto2);
        campeonato.cadastrarPiloto(piloto3);
        campeonato.cadastrarPiloto(piloto4);


        // classificação

        System.out.println("\n--- CLASSIFICACAO DE PILOTOS ---");
        campeonato.exibirClassificacaoPilotos();
        System.out.println("\n--- CLASSIFICACAO DE EQUIPES ---");

        campeonato.exibirClassificacaoEquipes();


        System.out.println("\n--- CAMPEAO ---");
        Piloto campeao = campeonato.determinarCampeao();
        if (campeao != null) {
            System.out.println("Campeao: " + campeao.getNome());}

        Equipe equipeCampea = campeonato.determinarEquipeCampea();

        if (equipeCampea != null) {
            System.out.println("Equipe campea: " + equipeCampea.getNome());}

        GrandePremio gp = new GrandePremio(
                "GP de Sao Paulo",
                "Interlagos",
                "08/11/2026");

        // Definindo grid de largada

        java.util.List<Piloto> grid =
                java.util.List.of(
                        piloto1,
                        piloto2,
                        piloto3,
                        piloto4
                );

        gp.definirGrid(grid);

        System.out.println("\n--- GRID DE LARGADA ---");

        for (Piloto piloto : gp.getGridLargada()) {
            System.out.println(piloto);
        }

        // 13. TESTANDO REGISTRAR RESULTADO

        java.util.List<Piloto> resultado =
                java.util.List.of(
                        piloto3,
                        piloto1,
                        piloto4,
                        piloto2
                );

        gp.registrarResultado(resultado);

        System.out.println("\n--- RESULTADO DA CORRIDA ---");
        gp.exibirResultado();

        gp.distribuirPontos();
        System.out.println("\n--- PONTOS APOS A CORRIDA ---");

        for (Piloto piloto : resultado) {piloto.exibirFicha();}

        campeonato.adicionarPremio(gp);

        System.out.println("\n--- PREMIOS DO CAMPEONATO ---");

        System.out.println("Total de premios: " + campeonato.getListaPremios().size());

        System.out.println("\n--- ver piloto campeao ---");
        PilotoCampeao pilotoCampeao = new PilotoCampeao(
                "Michael Schumacher",
                7,
                "Alemanha",
                7,
                1994
        );

        pilotoCampeao.exibirFicha();
        pilotoCampeao.exibirTitulo();
        pilotoCampeao.comemorarComChampagne();

}}
