import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcao;
        do {
            mostrarMenu();
            opcao = lerOpcao(input);

            switch (opcao) {
                case 1:
                    executarRLE(input);
                    break;
                case 2:
                    executarShannonFano(input);
                    break;
                case 3:
                    executarHuffman(input);
                    break;
                case 4:
                    Bonus.executar();
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }

        } while (opcao != 0);

        input.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n========================================");
        System.out.println(" ATIVIDADE - COMPRESSAO SEM PERDAS");
        System.out.println("========================================");
        System.out.println("1 - Run-Length Encoding (RLE)");
        System.out.println("2 - Shannon-Fano");
        System.out.println("3 - Huffman");
        System.out.println("4 - Comparacao bonus");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }

    private static int lerOpcao(Scanner input) {
        int opcao = input.nextInt();
        input.nextLine();
        return opcao;
    }

    private static String lerTexto(Scanner input) {
        System.out.print("Digite o texto: ");
        return input.nextLine();
    }

    private static void executarRLE(Scanner input) {
        String texto = lerTexto(input);
        String textoComprimido = RLE.comprimir(texto);
        String textoDescomprimido = RLE.descomprimir(textoComprimido);

        System.out.println("\n===== RUN-LENGTH ENCODING (RLE) =====");
        System.out.println("Texto original: " + texto);
        System.out.println("Tamanho original: " + texto.length() + " caracteres");
        System.out.println("Texto comprimido: " + textoComprimido);
        System.out.println("Tamanho comprimido: " + textoComprimido.length() + " simbolos");
        System.out.println("Texto descomprimido: " + textoDescomprimido);
    }

    private static void executarShannonFano(Scanner input) {
        String texto = lerTexto(input);
        ShannonFano.Resultado resultado = ShannonFano.comprimir(texto);
        System.out.println("\n===== SHANNON-FANO =====");
        System.out.println("Texto original: " + texto);
        System.out.println("Tamanho original: " + texto.length() + " caracteres");

        imprimirFrequencias(resultado.getFrequencias());
        imprimirCodigos(resultado.getCodigos());

        System.out.println("Texto codificado: " + resultado.getTextoCodificado());
        System.out.println("Tamanho codificado: " + resultado.getTextoCodificado().length() + " bits");
    }

    private static void executarHuffman(Scanner input) {
        String texto = lerTexto(input);
        Huffman.Resultado resultado = Huffman.comprimir(texto);

        System.out.println("\n===== HUFFMAN =====");
        System.out.println("Texto original: " + texto);
        System.out.println("Tamanho original: " + texto.length() + " caracteres");

        imprimirFrequencias(resultado.getFrequencias());

        System.out.println("Arvore de Huffman:");
        System.out.println(resultado.getArvoreTextual());

        imprimirCodigos(resultado.getCodigos());

        System.out.println("Texto codificado: " + resultado.getTextoCodificado());
        System.out.println("Tamanho codificado: " + resultado.getTextoCodificado().length() + " bits");
    }

    private static void imprimirFrequencias(Map<Character, Integer> frequencias) {
        System.out.println("Frequencias:");

        for (Map.Entry<Character, Integer> entrada : frequencias.entrySet()) {
            System.out.println("'" + entrada.getKey() + "': " + entrada.getValue());
        }
    }

    private static void imprimirCodigos(Map<Character, String> codigos) {
        System.out.println("Codigos:");

        for (Map.Entry<Character, String> entrada : codigos.entrySet()) {
            System.out.println("'" + entrada.getKey() + "': " + entrada.getValue());
        }
    }
}