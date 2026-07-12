
    import java.util.Scanner;
    public class Main {
        public static void main(String[] args) { // Sistema que vai rodar tudo!


            Scanner s = new Scanner(System.in);// Instancia um objeto Scanner e o associa à variável s.


            System.out.print("Digite seu Nome: ");// Solicita o dado
                String name = s.nextLine(); // Armazenando o dado

            System.out.print("Digite sua idade: ");// Solicita o dado
                int idade = s.nextInt();//Armazenando o dado

            System.out.println("Nome: " + name); // Printa na tela

            System.out.println("Idade: " + idade);// Printa na tela

            System.out.print("Bem vindo ao mundo, " + name + "!!");

            s.close();
        }

    }
