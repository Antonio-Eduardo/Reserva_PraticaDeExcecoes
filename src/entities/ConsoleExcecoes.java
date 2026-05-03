package entities;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

import static entities.Reserva.sdf;

public class ConsoleExcecoes {

    public ConsoleExcecoes() {
    }

    public int lerInteiros(Scanner sc, String texto) {
        while (true) {
            try {
                System.out.print(texto);
                int valor = sc.nextInt();
                sc.nextLine();
                return valor;

            } catch (InputMismatchException e) {
                System.out.print("Valor invalido");
                sc.nextLine();
            }
        }
    }

    public LocalDate lerData(Scanner sc, String texto) {
        while (true) {
            try {
                System.out.println(texto);
                String dataTexto = sc.nextLine();
                LocalDate dataParse = LocalDate.parse(dataTexto, sdf);
                return dataParse;

            } catch (DateTimeParseException e) {
                System.out.println("Data invalida");
            }
        }
    }

    public void imprimir(Reserva x) {
        try {
            System.out.println(x);
        } catch (NullPointerException e) {
            System.out.println("Reserva não registrada");
            return;
        }

    }
}
