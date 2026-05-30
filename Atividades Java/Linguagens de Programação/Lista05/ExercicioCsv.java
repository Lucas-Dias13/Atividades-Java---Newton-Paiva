import java.util.Scanner;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;

public class ExercicioCsv {
    static Scanner ler = new Scanner(System.in);
    static final String ARQUIVO = "pessoas.csv";

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\nEscolha entre as opções:");
            System.out.println("1: Adicionar pessoa.");
            System.out.println("2: Buscar uma pessoa.");
            System.out.println("3: Mostrar todos os dados armazenados.");
            System.out.println("0: Sair.");
            System.out.println("Digite o número da opção que deseja:");
            while (!ler.hasNextInt()) {
                System.out.println("Opção inválida! Escolha novamente.");
                ler.nextLine();
            }
            opcao = ler.nextInt();
            ler.nextLine();
            switch(opcao) {
                case 1:
                    adcionarPessoa();
                    break;
                case 2:
                    buscarPessoa();
                    break;
                case 3:
                    exibirPessoas();
                    break;
                case 0:
                    System.out.println("Saindo do arquivo.");
                    break;
                default:
                    System.out.println("Opção inválida! Escolha novamente.");
            }
        } while(opcao != 0);
    }

    public static void adcionarPessoa() {
        String nome, telefone, email;
        try(FileWriter fw = new FileWriter(ARQUIVO, true);
            BufferedWriter bw = new BufferedWriter(fw)) {
            System.out.print("Nome: ");
            nome = ler.nextLine();
            System.out.print("Telefone: ");
            telefone = ler.nextLine();
            System.out.print("Email: ");
            email = ler.nextLine();
            bw.write(nome + "-" + telefone + "-" + email);
            bw.newLine();
            System.out.println("Pessoa adicionada!");
        } catch(IOException e) {
            System.out.println("Erro! Não foi possivel fazer a adição ao arquivo.");
        }
    }

    public static void buscarPessoa() {
        String buscar;
        boolean nomeCerto = false;
        System.out.print("\nDigite o nome da pessoa que deseja buscar:");
        buscar = ler.nextLine().trim().toLowerCase();
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String informacao;
            while((informacao = br.readLine()) != null) {
                String dados[] = informacao.split("-");
                if(dados.length == 3 && dados[0].trim().toLowerCase().equals(buscar)) {
                    System.out.println("\nInformações da pessoa:");
                    System.out.println("Nome: " + dados[0]);
                    System.out.println("Telefone: " + dados[1]);
                    System.out.println("Email: " + dados[2]);
                    nomeCerto = true;
                    break;
                }
            }
            if(!nomeCerto) {
                System.out.println("\nA pessoa que você tentou buscar, não foi encontrada!");
            }
        } catch(FileNotFoundException e) {
            System.out.println("Arquivo não encontrado! Adcione uma pessoa primeiro.");
        } catch(IOException e) {
            System.out.println("Erro! Não foi possivel ler o arquivo.");
        }
    }

    public static void exibirPessoas() {
        System.out.println("\nLista de todas as pessoas:");
        try(BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String informacao;
            boolean vazio = true;
            while((informacao = br.readLine()) != null) {
                String dados[] = informacao.split("-");
                if(dados.length == 3) {
                    System.out.println("Nome: " + dados[0] + " | Telefone: " + dados[1] + " | Email: " + dados[2]);
                    vazio = false;
                }
            }
            if(vazio) {
                System.out.println("Não há nenhum registro no arquivo.");
            }
        } catch(FileNotFoundException e) {
            System.out.println("Arquivo não encontrado! Adcione uma pessoa primeiro.");
        } catch(IOException e) {
            System.out.println("Erro! Não foi possivel ler o arquivo.");
        }
    }
}