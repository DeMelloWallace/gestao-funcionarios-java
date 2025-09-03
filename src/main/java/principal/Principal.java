/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author walla
 */

import funcionario.Funcionario;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Principal {
    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat numberFormat = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5 ), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2023, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        
    for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getNome().equals("João")) {
                funcionarios.remove(i);
                break;
            }
        }

        System.out.println("\n--- Lista de Funcionários ---");
        for (Funcionario f : funcionarios) {
            System.out.println(
                f.getNome() + " | " +
                f.getDataNascimento().format(formatter) + " | " +
                numberFormat.format(f.getSalario()) + " | " +
                f.getFuncao()
            );
        }

        for (Funcionario f : funcionarios) {
            BigDecimal novoSalario = f.getSalario().multiply(new BigDecimal("1.1"));
            f.setSalario(novoSalario);
        }

        Map<String, List<Funcionario>> mapa = new HashMap<>();
        for (Funcionario f : funcionarios) {
            if (!mapa.containsKey(f.getFuncao())) {
                mapa.put(f.getFuncao(), new ArrayList<>());
            }
            mapa.get(f.getFuncao()).add(f);
        }

        System.out.println("\n--- Funcionários por Função ---");
        for (String funcao : mapa.keySet()) {
            System.out.println(funcao + ":");
            for (Funcionario f : mapa.get(funcao)) {
                System.out.println("   - " + f.getNome());
            }
        }

        System.out.println("\n--- Aniversariantes Outubro e Dezembro ---");
        for (Funcionario f : funcionarios) {
            int mes = f.getDataNascimento().getMonthValue();
            if (mes == 10 || mes == 12) {
                System.out.println(f.getNome() + " - " + f.getDataNascimento().format(formatter));
            }
        }

        Funcionario maisVelho = funcionarios.get(0);
        for (Funcionario f : funcionarios) {
            if (f.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
                maisVelho = f;
            }
        }
        int idade = LocalDate.now().getYear() - maisVelho.getDataNascimento().getYear();
        System.out.println("\nMais velho: " + maisVelho.getNome() + " - " + idade + " anos");

        funcionarios.sort(new Comparator<Funcionario>() {
            public int compare(Funcionario f1, Funcionario f2) {
                return f1.getNome().compareTo(f2.getNome());
            }
        });
        System.out.println("\n--- Funcionários em Ordem Alfabética ---");
        for (Funcionario f : funcionarios) {
            System.out.println(f.getNome());
        }

        BigDecimal soma = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            soma = soma.add(f.getSalario());
        }
        System.out.println("\nTotal de salários: " + numberFormat.format(soma));

        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("\n--- Salários Mínimos por Funcionário ---");
        for (Funcionario f : funcionarios) {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP);
            System.out.println(f.getNome() + " - " + qtd + " salários mínimos");
        }  
        
    }
}
