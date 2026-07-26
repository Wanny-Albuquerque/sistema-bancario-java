import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String nome = "";
        String cpf = "";
        String nascimento = "";
        String email = "";
        String senha = "";

        boolean usuarioCadastrado = false;

        while (true) {

            System.out.println("\n==============================");
            System.out.println("      SISTEMA BANCARIO");
            System.out.println("==============================");
            System.out.println("1 - Fazer Login");
            System.out.println("2 - Criar Usuário");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opçao: ");

            String opcao = scanner.nextLine();

            switch (opcao) {

                case "1":

                    if (!usuarioCadastrado) {
                        System.out.println("\nNenhum usuário foi cadastrado.");
                        break;
                    }

                    System.out.print("CPF: ");
                    String cpfDigitado = scanner.nextLine();

                    System.out.print("Senha: ");
                    String senhaDigitada = scanner.nextLine();

                    if (cpfDigitado.equals(cpf) && senhaDigitada.equals(senha)) {

                        System.out.println("\nLogin realizado com sucesso!");
                        System.out.println("Bem-vindo(a), " + nome + "!");

                    } else {

                        System.out.println("CPF ou senha incorretos.");

                    }

                    break;

                case "2":

                    while (true) {

                        System.out.print("Nome completo: ");
                        nome = scanner.nextLine();

                        if (!nome.contains(" ")) {
                            System.out.println("Digite nome e sobrenome.");
                            continue;
                        }

                        boolean possuiNumero = false;

                        for (char c : nome.toCharArray()) {

                            if (Character.isDigit(c)) {
                                possuiNumero = true;
                                break;
                            }

                        }

                        if (possuiNumero) {

                            System.out.println("O nome não pode conter números.");

                        } else {

                            break;

                        }

                    }

                    while (true) {

                        System.out.print("CPF (11 números): ");
                        cpf = scanner.nextLine();

                        if (cpf.matches("\\d{11}")) {
                            break;
                        }

                        System.out.println("CPF inválido.");

                    }

                    while (true) {

                        System.out.print("Data de nascimento (dd/MM/yyyy ou ddMMyyyy): ");
                        nascimento = scanner.nextLine();

                        if (nascimento.matches("\\d{8}") ||
                                nascimento.matches("\\d{2}/\\d{2}/\\d{4}")) {

                            break;

                        }

                        System.out.println("Data inválida.");

                    }

                    while (true) {

                        System.out.print("E-mail: ");
                        email = scanner.nextLine();

                        if (email.contains("@") && email.contains(".")) {
                            break;
                        }

                        System.out.println("E-mail inválido.");

                    }

                    while (true) {

                        System.out.println("\nA senha deve conter:");
                        System.out.println("- mínimo 8 caracteres");
                        System.out.println("- letra maiúscula");
                        System.out.println("- letra minúscula");
                        System.out.println("- número");
                        System.out.println("- símbolo");

                        System.out.print("Senha: ");
                        senha = scanner.nextLine();

                        boolean maiuscula = false;
                        boolean minuscula = false;
                        boolean numero = false;
                        boolean simbolo = false;

                        for (char c : senha.toCharArray()) {

                            if (Character.isUpperCase(c))
                                maiuscula = true;

                            else if (Character.isLowerCase(c))
                                minuscula = true;

                            else if (Character.isDigit(c))
                                numero = true;

                            else
                                simbolo = true;

                        }

                        if (senha.length() >= 8 &&
                                maiuscula &&
                                minuscula &&
                                numero &&
                                simbolo) {

                            break;

                        }

                        System.out.println("Senha inválida.");

                    }

                    usuarioCadastrado = true;

                    System.out.println("\nUsuário cadastrado com sucesso!");

                    break;

                case "3":

                    System.out.println("Sistema encerrado.");
                    scanner.close();
                    return;

                default:

                    System.out.println("Opção inválida.");

            }

        }

    }

}