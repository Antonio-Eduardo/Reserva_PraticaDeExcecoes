import entities.ConsoleExcecoes;
import entities.Reserva;

import java.time.LocalDate;
import java.util.Scanner;

public class program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reserva reserva1 = null;
        ConsoleExcecoes leitor = new ConsoleExcecoes();

        try {
            int resposta = leitor.lerInteiros(sc, "Desejar realizar uma reserva ? (1-SIM|2-NAO)\n");
            switch (resposta) {
                case 1:
                    int nmr = leitor.lerInteiros(sc, "Digite o numero do quarto: ");
                    LocalDate checkIn = leitor.lerData(sc, "Digite a data de CheckIn: ");
                    LocalDate checkOut = leitor.lerData(sc, "Digite a data de CheckOut: ");
                    reserva1 = new Reserva(nmr, checkIn, checkOut);
                    break;
                case 2:
                    break;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de reserva: " + e.getMessage());
        }
        leitor.imprimir(reserva1);
        try {
            if (reserva1 != null) {
                System.out.println("Atualize sua reserva");
                LocalDate newCheckIn = leitor.lerData(sc, "Insira o novo CheckIn");
                LocalDate newCheckOut = leitor.lerData(sc, "Insira o novo CheckOut");
                reserva1.validarData(newCheckIn, newCheckOut);
                System.out.println(reserva1);
            }
        }catch (IllegalArgumentException e){
            System.out.println("Erro na atualização da reserva: " + e.getMessage());
        }

    }
}
