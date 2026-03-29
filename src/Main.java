

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int inputNumber;
        int contador = 0;
        Map<String, Double> alunos = new HashMap<>();

        do {

            Scanner input = new Scanner(System.in);
            System.out.println("""
                    Menu
                    
                    1- Cadastrar Alunos
                    2- Listar Alunos
                    3- Ver Média da Turma
                    0- Sair
                    """);

            inputNumber = input.nextInt();


            switch (inputNumber) {
                case 1:
                    do {

                        System.out.println("Digite seu nome: ");
                        String nome = input.next();
                        System.out.println("Digite a nota ");
                        Double nota = input.nextDouble();

                        alunos.put(nome, nota);
                        contador++;
                    } while (contador < 5);
                    break;
                case 2:
                    if (contador == 0) {
                        System.out.println("Nenhum aluno cadastrado");
                    } else {
                        System.out.println(alunos);
                    }
                    break;
                case 3:
                    if(contador == 0) {
                        System.out.println("Sem dados para calcular media");

                    }else{
                        double soma = alunos.values()
                                .stream()
                                .mapToDouble(Double::doubleValue)
                                .sum();
                        double media = soma / contador;
                        System.out.println("Media da turma: "+ media);
                    }
                    break;
                    case 0:
                        System.exit(0);
                default:
                    System.out.println("Opcao Invalida");
            }


        } while (true);
    }
}
