import java.util.ArrayList;
import java.util.Scanner;

public class ClinicaPetMain {

    static ArrayList<Animal> animais = new ArrayList<>();
    static ArrayList<Pessoa> pessoas = new ArrayList<>();
    static ArrayList<Consulta> consultas = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- Sistema Clínica Pet ---");
            System.out.println("1 - Cadastrar Animal");
            System.out.println("2 - Listar Animais");
            System.out.println("3 - Remover Animal");
            System.out.println("4 - Cadastrar Pessoa (Dono/Veterinário)");
            System.out.println("5 - Listar Pessoas");
            System.out.println("6 - Cadastrar Consulta");
            System.out.println("7 - Listar Consultas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do animal: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt(); sc.nextLine();

                    System.out.print("1-Cachorro | 2-Gato: ");
                    int tipo = sc.nextInt(); sc.nextLine();

                    Animal a = (tipo == 1)
                            ? new Cachorro(nome, idade)
                            : new Gato(nome, idade);

                    animais.add(a);
                    break;

                case 2:
                    animais.forEach(System.out::println);
                    break;

                case 3:
                    animais.forEach(System.out::println);
                    System.out.print("Índice para remover: ");
                    int idx = sc.nextInt();
                    if (idx >= 0 && idx < animais.size()) animais.remove(idx);
                    break;

                case 4:
                    System.out.print("Nome: ");
                    String np = sc.nextLine();
                    System.out.print("Telefone: ");
                    String tel = sc.nextLine();
                    System.out.print("Tipo (dono/veterinario): ");
                    String tp = sc.nextLine();

                    pessoas.add(new Pessoa(np, tel, tp));
                    break;

                case 5:
                    pessoas.forEach(System.out::println);
                    break;

                case 6:
                    System.out.println("Selecione Veterinário:");
                    for (int i = 0; i < pessoas.size(); i++) {
                        if (pessoas.get(i).getTipo().equals("veterinario"))
                            System.out.println(i + " - " + pessoas.get(i));
                    }
                    int vet = sc.nextInt(); sc.nextLine();

                    System.out.println("Selecione Animal:");
                    for (int i = 0; i < animais.size(); i++) {
                        System.out.println(i + " - " + animais.get(i));
                    }
                    int ani = sc.nextInt(); sc.nextLine();

                    System.out.print("Data da consulta: ");
                    String data = sc.nextLine();

                    consultas.add(new Consulta(data, pessoas.get(vet), animais.get(ani)));
                    break;

                case 7:
                    consultas.forEach(System.out::println);
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}
