package calcularIdade;
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class CalcularIdade {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("--- Calculadora de Idade ---");
        System.out.print("Digite o dia de nascimento (DD): ");
        int dia = teclado.nextInt();
        
        System.out.print("Digite o mês de nascimento (MM): ");
        int mes = teclado.nextInt();
        
        System.out.print("Digite o ano de nascimento (AAAA): ");
        int ano = teclado.nextInt();

        exibirIdade(dia, mes, ano);

        teclado.close();
    }

    public static void exibirIdade(int dia, int mes, int ano) {
        LocalDate dataNascimento = LocalDate.of(ano, mes, dia);        
        LocalDate dataHoje = LocalDate.now();
      
        if (dataNascimento.isAfter(dataHoje)) {
            System.out.println("Erro: A data de nascimento não pode ser no futuro!");
        } else {
            Period periodo = Period.between(dataNascimento, dataHoje);
            System.out.printf("Você tem %d anos, %d meses e %d dias.%n", 
                periodo.getYears(), periodo.getMonths(), periodo.getDays());
        }
    }
}
