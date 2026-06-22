import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá! Como posso te ajudar?");
        System.out.println("1 - Fazer Login!");
        System.out.println("2 - Criar usuário!");
        System.out.print("Escolha uma opçao: ");

        String opcao = scanner.nextLine();

        String usuarioCadastrado = null;
        String senhaCadastrada = null;

        if (opcao.equals("1" )) {
            System.out.print("Digite seu CPF: ");
            String usuarioDigitado = scanner.nextLine();

            System.out.print("Digite sua senha: ");
            String senhaDigitada = scanner.nextLine();

            if (usuarioCadastrado == null || senhaCadastrada == null) {
                System.out.println( "CPF ou Senha incorretos!");   

            }else{
                System.out.println("Acesso liberado!");
            }
          

        } else if (opcao.equals("2")){
            System.out.print("Digite seu nome completo: ");
            String nome = scanner.nextLine();

            System.out.print("Digite seu CPF: ");
            usuarioCadastrado = scanner.nextLine();

            System.out.print("Digite sua data de nascimento: ");
            String nascimento = scanner.nextLine();

            System.out.print("Digite seu Gmail: ");
            String gmail = scanner.nextLine();

            System.out.print("(Mínimo de oito dígitos! Varie entre letras maiusculas, minusculas, numeros e simbolos) Crie sua senha: ");
            senhaCadastrada = scanner.nextLine();

        } else{
            System.out.println("Comando nao reconhecido!");
        }


    }
    
}
