import java.util.Scanner;

public class Uni4Exe27 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o horário de chegada (HHMM): ");
        int chegada = sc.nextInt();

        System.out.print("Digite o horário de saída (HHMM): ");
        int saida = sc.nextInt();

        // Validação se o horário é válido
        if (!horarioValido(chegada) || !horarioValido(saida) || saida <= chegada) {
            System.out.println("Horários inválidos!");
            return;
        }

        int minutosChegada = converterParaMinutos(chegada);
        int minutosSaida = converterParaMinutos(saida);

        int tempoTotal = minutosSaida - minutosChegada;

        int horas = tempoTotal / 60;
        int minutos = tempoTotal % 60;

        // Regra de arredondamento
        if (minutos >= 30) {
            horas++;
        }

        if (horas == 0) {
            horas = 1;
        }

        double preco = 0;

        // percorre hora por hora
        for (int i = 1; i <= horas; i++) {
            switch (i) {
                // 1ª e 2ª hora contém mesmo valor, por isso o case 2 está dentro do case 1
                case 1:
                case 2:
                    preco += 5.0;
                    break;
                // 3ª e 4ª hora contém mesmo valor, por isso o case 4 está dentro do case 3
                case 3:
                case 4:
                    preco += 7.5;
                    break;
                default:
                    preco += 10.0;
                    break;
            }
        }

        System.out.println("Tempo estacionado: " + horas + " hora(s)");
        System.out.printf("Preço a pagar: R$ %.2f\n", preco);

        sc.close();
    }

    // Converte HHMM para minutos
    public static int converterParaMinutos(int horario) {
        int horas = horario / 100;
        int minutos = horario % 100;
        return horas * 60 + minutos;
    }

    // Valida formato HHMM
    public static boolean horarioValido(int horario) {
        int horas = horario / 100;
        int minutos = horario % 100;
        return (horas >= 0 && horas < 24) && (minutos >= 0 && minutos < 60);
    }
}