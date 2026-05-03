package entities;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Reserva {
    private int numeroHotel;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public static DateTimeFormatter sdf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Reserva() {
    }

    public Reserva(int numeroHotel, LocalDate checkIn, LocalDate checkOut) {
        validarData(checkIn,checkOut);
        this.numeroHotel = numeroHotel;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public long duracao() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }
    public void validarData(LocalDate checkIn , LocalDate checkOut){
        LocalDate now = LocalDate.now();
        if (checkIn.isBefore(now) || checkOut.isBefore(now)){
            throw new IllegalArgumentException("O checkIn deve ser realizado em datas futuras");
        }
        if (checkOut.isBefore(checkIn)){
            throw new IllegalArgumentException("O checkOut deve ser realizado em data posterior ao checkIn");
        }
    }
    public void atualizarReserva(LocalDate checkIn, LocalDate checkOut){
        validarData(checkIn,checkOut);
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }
    public int getNumeroHotel() {
        return numeroHotel;
    }

    public void setNumeroHotel(int numeroHotel) {
        this.numeroHotel = numeroHotel;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Reserva{");
        sb.append("numeroHotel=").append(numeroHotel);
        sb.append(", checkIn=").append(checkIn.format(sdf));
        sb.append(", checkOut=").append(checkOut.format(sdf));
        sb.append(" duração=").append(duracao());
        sb.append('}');
        return sb.toString();
    }
}
