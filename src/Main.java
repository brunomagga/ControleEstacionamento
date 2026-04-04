import java.util.Scanner;

// Nome: Bruno Martin Magalhaes    RA: 10752758
// Nome: Pedro Pizane Stach Ferreira    RA: 1075

public class Main {
    public static void main(String[] args) {
        int vagasDisponiveis = 10;
        double[] valorTotalArrecadado = new double[10];
        Scanner sc = new Scanner(System.in);
        String[] placas = new String[vagasDisponiveis];
        String[] tiposVeiculos = new String[vagasDisponiveis];
        int[] horasEntrada = new int[vagasDisponiveis];
        boolean[] vagaOcupada = new boolean[vagasDisponiveis];
        int[] tempoPermanencia = new int[vagasDisponiveis];
        int [] saidasTotais = new int[1];

        for (int i = 0; i < vagasDisponiveis; i++) {
            placas[i] = "LIVRES";
            tiposVeiculos[i] = "";
            horasEntrada[i] = 0;
            vagaOcupada[i] = false;
        }

        double[] tarifaBase = new double[3];
        double[] tarifaHora = new double[3];

        int opc;

        do {

            System.out.println("=== SISTEMA DE CONTROLE DE ESTACIONAMENTO ===\n" +
                    "1. Cadastrar Tarifas\n" +
                    "2. Registrar Entrada de Veiculo\n" +
                    "3. Registrar Saída de Veiculo\n" +
                    "4. Gerar Relatório diário\n" +
                    "5. Gerar Relatório por Tipo de Veiculo\n" +
                    "6. Sair");
            System.out.println("Qual opção você deseja");
            opc = sc.nextInt();

            switch (opc) {
                case 1:
                    cadastrarTarifas(sc, tarifaBase, tarifaHora);
                    break;
                case 2:
                    registarVeiculo(sc, placas, tiposVeiculos, horasEntrada, vagaOcupada);
                    break;
                case 3:
                    registrarSaida(sc, horasEntrada, placas, tiposVeiculos, vagaOcupada, tarifaBase, tarifaHora, valorTotalArrecadado, tempoPermanencia, saidasTotais);
                    break;
                case 4:
                    relatorioDiario(placas, vagaOcupada, horasEntrada, tarifaBase, tarifaHora, valorTotalArrecadado, tempoPermanencia, saidasTotais);

            }
        } while (opc != 6);


    }

    public static void cadastrarTarifas(Scanner sc, double[] tarifaBase, double[] tarifaHora) {

        System.out.println("== CADASTRAR TARIFA ==");
        String[] tipos = {"Carro pequeno", "Carro grande", "Moto"};

        for (int i = 0; i < tipos.length; i++) {
            System.out.println("Tipo: " + tipos[i]);

            System.out.print("Valor para as primeiras 3 horas: ");
            tarifaBase[i] = sc.nextDouble();

            sc.nextLine();

            System.out.print("Valor da hora adicional: ");
            tarifaHora[i] = sc.nextDouble();
        }

        System.out.println("Tarifas cadastradas com sucesso!");
    }

    public static void registarVeiculo(Scanner sc, String[] placas, String[] tipoVeiculo, int[] horasEntrada, boolean[] vagaOcupada) {
        System.out.println("== Registrar Veiculo ==");

        System.out.println("Digite a placa do seu veiculo");
        sc.nextLine().toUpperCase();
        String placa = sc.nextLine().trim();

        if (placa.isEmpty()) {
            System.out.println("placa inválida");
            return;
        }

        int tipoOpc = 0;
        boolean valido = false;

        while (!valido) {
            System.out.println("Tipos disponíveis: 1 - Carro pequeno, 2 - Carro grande, 3 - Moto");
            System.out.println("Agora escolha o numero do seu veiculo");

            if (sc.hasNextInt()) {
                tipoOpc = sc.nextInt();
                sc.nextLine();

                if (tipoOpc >= 1 && tipoOpc <= 3) {
                    valido = true;
                } else {
                    System.out.println("Opção inválida! Digite 1, 2 ou 3.");
                }
            } else {
                System.out.println("Entrada inválida! Digite um número.");
                sc.nextLine();
            }
        }

        String tipo = "";
        switch (tipoOpc) {
            case 1:
                tipo = "Carro pequeno";
                break;
            case 2:
                tipo = "Carro grande";
                break;
            case 3:
                tipo = "Moto";
                break;
            default:
                System.out.println("Opção invalida");
                return;
        }

        System.out.println("Digite a hora da entrada(0-23)");
        int horaEntrada = sc.nextInt();
        if (horaEntrada > 23 || horaEntrada < 0) {
            System.out.println("Digite uma hora valida");
            return;
        }

        for (int i = 0; i < placas.length; i++) {
            if (!vagaOcupada[i]) {
                placas[i] = placa;
                tipoVeiculo[i] = tipo;
                horasEntrada[i] = horaEntrada;
                vagaOcupada[i] = true;
                System.out.println("Veiculo registrado na vaga: " + (i + 1));
                return;
            }
        }

    }

    public static void registrarSaida(Scanner sc, int[] horasEntrada, String[] placas, String[] tiposVeiculos,
                                      boolean[] vagaOcupada, double[] tarifaBase, double[] tarifaHora, double[] valorTotalArrecadado, int[] tempoPermanencia, int[] saidasTotais) {

        System.out.println("== REGISTRAR SAIDA ==");

        sc.nextLine();
        System.out.println("Qual a placa do seu veiculo");
        String placaDigitada = sc.nextLine().trim().toUpperCase();

        int indice = -1;
        for (int i = 0; i < placas.length; i++) {
            if (placas[i].equalsIgnoreCase(placaDigitada) && vagaOcupada[i]) {
                indice = i;
                break;
            }
        }
        if (indice == -1) {
            System.out.println("Veículo não encontrado ou já saiu!");
            return;
        }

        System.out.println("Qual o horario de saida(0-23)");
        int horaSaida = sc.nextInt();

        if (horaSaida >= horasEntrada[indice]) {
            tempoPermanencia[indice] = horaSaida - horasEntrada[indice];
            
            System.out.println("Tempo que você ficou " + tempoPermanencia[indice] + " horas");
        } else {
            System.out.println("Hora de saída inválida! Deve ser maior ou igual à hora de entrada.");
            return;
        }

        double valor;
        int tipo = 0;
        switch (tiposVeiculos[indice]) {
            case "Carro pequeno":
                tipo = 0;
                break;
            case "Carro grande":
                tipo = 1;
                break;
            case "Moto":
                tipo = 2;
                break;
        }

        if (tempoPermanencia[indice] <= 3) {
            valor = tarifaBase[tipo];
        } else {
            valor = tarifaBase[tipo] + (tempoPermanencia[indice] - 3) * tarifaHora[tipo];
        }

        System.out.println("Opções de pagamento: 1-Cartão, 2-Pix(5% de desconto), 3- Dinheiro");
        System.out.println("Qual seria a opção?");
        int opcPagamento = sc.nextInt();

        double desconto = 0;
        double valorFinal = 0;
        if (opcPagamento == 1) {
            System.out.println("O total ficou " + valor);
            valorTotalArrecadado[0] += valor;
        } else if (opcPagamento == 2) {
            desconto = valor * 0.05;
            valorFinal = valor - desconto;
            System.out.println("O total com o desconto ficou " + valorFinal);
            valorTotalArrecadado[0] += valorFinal;
        } else {
            System.out.println("Seu total ficou " + valor);
            valorTotalArrecadado[0] += valor;
        }

        //int saidas = 0;
        //for (boolean veiculoSaindo : vagaOcupada){
          //  if (veiculoSaindo == true){
            //    saidasTotais[0]++;

        System.out.println("\n===== RESUMO DA SAÍDA =====");
        System.out.println("Placa: " + placas[indice]);
        System.out.println("Tipo do veículo: " + tiposVeiculos[indice]);
        System.out.println("Tempo de permanência: " + tempoPermanencia[indice] + " horas");
        System.out.println("Valor original: R$ " + valor);

        if (opcPagamento == 2) {
            System.out.println("Desconto aplicado: R$ " + desconto);
            System.out.println("Valor final pago: R$ " + valorFinal);
        } else {
            System.out.println("Desconto aplicado: R$ 0,00");
            System.out.println("Valor final pago: R$ " + valor);
        }
        System.out.println("============================\n");
        
        saidasTotais[0]++;

    }

    public static void relatorioDiario(String[] placas, boolean[] vagaOcupada, int[] horasEntrada, double[] tarifaBase, double[] tarifaHora, double[] valorTotalArrecadado, int[] tempoPermanencia, int[] saidasTotais) {
        int totalVeiculos = 0; 
        for (int i = 0; i < vagaOcupada.length; i++){
            if (vagaOcupada[i]){
                totalVeiculos++;
            }
        }

        int mediaPermanencia = 0;
        int contagem = 0;
        for(int tempo : tempoPermanencia){
            if (tempo > 0) {
                mediaPermanencia += tempo;
                contagem++;
            }
        }
        
        double resultado = 0;
        String resultado2 = "";
        if (tempoPermanencia.length > 0) {
            resultado = (double) mediaPermanencia / contagem;
        } else {
            resultado2 = "Sem veículos registrados";
        }

        System.out.println("\n===== RELATÓRIO DIÁRIO =====");
        System.out.println("Total de veículos que entraram: " + totalVeiculos); //done
        System.out.println("Total de veículos que saíram: " + saidasTotais[0]); //pendente
        System.out.printf("Tempo médio de permanência dos veículos: %.2f horas%n", (tempoPermanencia.length > 0 ? resultado : resultado2));
        System.out.println("Valor total arrecadado: R$ " + valorTotalArrecadado[0]); //done
}
}