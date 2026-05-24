package application;

import entities.enums.TrabalhadorNivel;
import program.Departamento;
import program.HoraContrato;
import program.Trabalhadores;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("MM/yyyy");
        List<HoraContrato> contratos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        String nome, nivel;
        double salarioBase, horaContrato;
        int duracao;
        LocalDate data;

        System.out.println("Digite o nome do departamento: ");
        Departamento departamento = new Departamento(sc.nextLine());
        System.out.println();

        System.out.println("Digite dados do trabalhador: ");
        System.out.println("Nome: ");
        nome = sc.nextLine();
        System.out.println("Nivel: ");
        nivel = sc.nextLine();
        System.out.println("Salário base: ");
        salarioBase = sc.nextDouble();
        sc.nextLine();
        Trabalhadores trabalhadores = new Trabalhadores(nome, TrabalhadorNivel.valueOf(nivel), salarioBase, departamento, contratos);

        System.out.println();
        System.out.println("Quantos contratos para este trabalhador? ");
        int quantidadeContratos = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < quantidadeContratos; i++) {

            System.out.printf("Digite os dados do %dº contrato:%n", i + 1);

            System.out.println("Data no formato (DD/MM/YYYY): ");
            data = LocalDate.parse(sc.nextLine(), fmt);

            System.out.println("Valor por hora: ");
            horaContrato = Double.parseDouble(sc.nextLine());

            System.out.println("Duração por hora: ");
            duracao = Integer.parseInt(sc.nextLine());
            System.out.println();

            HoraContrato contrato = new HoraContrato(data, horaContrato, duracao);
            trabalhadores.adicionarContrato(contrato);
        }

        System.out.println("Digite o mês e o ano para calcular a renda (MM/YYYY): ");
        YearMonth dataContrato = YearMonth.parse(sc.nextLine(), fmt2);

        System.out.println();
        System.out.printf(" Nome: %s%n Departamento: %s%n Renda para %s: %.2f",nome,departamento,dataContrato,trabalhadores.renda(dataContrato.getMonthValue(),dataContrato.getYear()));




    }
}








