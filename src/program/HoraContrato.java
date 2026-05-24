package program;

import java.time.LocalDate;

public class HoraContrato {
    private LocalDate data;
    private double valorPorHora;
    private Integer hora;

    public HoraContrato(LocalDate data, double valorPorHora, Integer hora) {
        this.data = data;
        this.valorPorHora = valorPorHora;
        this.hora = hora;
    }

    public LocalDate getData() {
        return data;
    }

    public double getValorPorHora() {
        return valorPorHora;
    }

    public int getHora() {
        return hora;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setValorPorHora(double valorPorHora) {
        this.valorPorHora = valorPorHora;
    }

    public void setHora(Integer hora) {
        this.hora = hora;
    }

    public double valorTotal(){
        return valorPorHora * hora;
    }

    @Override
    public String toString() {
        return  "Data do contrato: " + data +
                "\n Valor por hora: " + valorPorHora +
                "\n Horas de duração: " + hora;
    }
}
