import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String NOME_ARQUIVO = "dados.txt";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        //criarArquivo();
        escreverDados();

    }

    private static void criarArquivo() {
        File arquivo = new File(NOME_ARQUIVO);
        try {
            if (arquivo.createNewFile()) {
                System.out.println("Arquivo '" + NOME_ARQUIVO + "' criado com sucesso.");
            } else {
                System.out.println("Arquivo '" + NOME_ARQUIVO + "' já existe.");
            }
        } catch (IOException e) {
            System.err.println("Erro ao criar o arquivo: " + e.getMessage());
        }
    }

    private static void escreverDados() {
        try (FileWriter escritor = new FileWriter(NOME_ARQUIVO, true); // 'true' para adicionar ao final (append)
             BufferedWriter bufferEscrita = new BufferedWriter(escritor)) {

            System.out.print("Digite o dado a ser inserido (ou 'sair' para terminar): ");
            String linha;
            while (true) {
                linha = scanner.nextLine();
                if (linha.equalsIgnoreCase("sair")) {
                    break;
                }
                bufferEscrita.write(linha);
                bufferEscrita.newLine(); // Adiciona uma nova linha após cada dado
                System.out.print("Digite o próximo dado (ou 'sair' para terminar): ");
            }

            System.out.println("Dados gravados com sucesso.");

        } catch (IOException e) {
            System.err.println("Erro ao escrever no arquivo: " + e.getMessage());
        }
    }

    private static void lerDados() {
        try (FileReader leitor = new FileReader(NOME_ARQUIVO);
             BufferedReader bufferLeitura = new BufferedReader(leitor)) {
            String linha;
            System.out.println("\n--- Conteudo do arquivo ---");
            while ((linha = bufferLeitura.readLine()) != null) {
                System.out.println(linha);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Arquivo não encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo" + e.getMessage());
        }

    }

    private static void atualizarDados(){
        try (FileReaderleitor = new FileReader(NOME_ARQUIVO);
        BufferedReader bufferLeitura = new BufferedReader(leitor)){
            List<String> linhas = new ArrayList<String>();
            String linha;
            while((linha = bufferLeitura.readLine())!= null){
                linha.add(linha);
            }
            System.out.println("\n--- Conteudo do arquivo ---");
            System.out.println
                    ((i+1)+":"+linhas.get(i));

        }catch (FileNotFoundException e){
            System.err.println("Arquivo não encontrado: " + );
        }
    }
}