
    import java.util.Scanner;
    import java.util.ArrayList;

    public class Main {
        public static void main(String[] args) { // Sistema que vai rodar tudo!

// Responsável por receber dados digitados pelo usuário
            Scanner s = new Scanner(System.in);


           /* System.out.print("Digite seu Nome: ");// Solicita o dado
                String name = s.nextLine(); // Armazenando o dado

            System.out.print("Digite sua idade: ");// Solicita o dado
                int idade = s.nextInt();//Armazenando o dado

            System.out.println("Nome: " + name); // Printa na tela

            System.out.println("Idade: " + idade);// Printa na tela*/


// Lista que armazenará os nomes cadastrados
            ArrayList<String>nomes=new ArrayList<>();


            System.out.println("Bem-vindo ao sistema de cadastro!");

// Loop responsável pelo cadastro de 3 usuários
            for (int quantidade = 0 ; quantidade < 3 ; quantidade++) {
                System.out.print("Digite seu Nome: ");// Solicita o dado

// Recebe o nome atual e adiciona na lista
                String name = s.nextLine(); // Armazena o nome digitado pelo usuário
                nomes.add(name);// Adiciona o nome na lista de cadastros
                System.out.println("Bem-vindo, " + name );

            }
            /*for ( int i = 0 ; i < nomes.size(); i++){// Percorre a lista para exibir todos os nomes cadastrados

                System.out.print(nomes.get(i));//


            } */
            s.close();

        }

    }
// Fluxo do sistema:
// 1 - Criar lista
// 2 - Cadastrar nomes
// 3 - Exibir informações