package program;

import entities.enums.TrabalhadorNivel;

import java.util.ArrayList;
import java.util.List;

public class Trabalhadores {

    private String nome;
    private TrabalhadorNivel nivel;
    private double salarioBase;
    private Departamento departamento;
    private List<HoraContrato> contratos;

    public Trabalhadores(String nome, TrabalhadorNivel nivel, double salarioBase, Departamento departamento, List<HoraContrato> contratos) {
        this.nome = nome;
        this.nivel = nivel;
        this.salarioBase = salarioBase;
        this.departamento = departamento;
        this.contratos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public TrabalhadorNivel getNivel() {
        return nivel;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNivel(TrabalhadorNivel nivel) {
        this.nivel = nivel;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public void adicionarContrato(HoraContrato contrato) {
        contratos.add(contrato);
    }

    public void removerContrato(HoraContrato contrato) {
        contratos.remove(contrato);
    }

    public double renda(int mes,int ano) {
        double soma = salarioBase;
        for (HoraContrato c : contratos) {
            if (c.getData().getYear() == ano && c.getData().getMonthValue() == mes) {
                soma += c.valorTotal();
            }
        }
        return soma;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "\n Nivel: " + nivel +
                "\n SalarioBase: " + salarioBase +
                "\n Departamento: " + departamento +
                "\n Contratos: " + contratos;
    }
}











