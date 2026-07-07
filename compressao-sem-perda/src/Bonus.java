public class Bonus {

    public static void executar() {
        String texto1 = "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA";
        String texto2 = "BANANABANANABANANABANANA";
        String texto3 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        System.out.println("\n========================================");
        System.out.println(" COMPARACAO DOS ALGORITMOS");
        System.out.println("========================================");

        System.out.println("\nTextos usados na comparacao:");
        System.out.println("Texto 1: " + texto1);
        System.out.println("Texto 2: " + texto2);
        System.out.println("Texto 3: " + texto3);

        System.out.println();

        System.out.printf("%-10s %-15s %-18s %-22s %-12s %-50s%n",
                "Texto", "Algoritmo", "Original", "Comprimido", "Taxa", "Observacao");

        System.out.println("-------------------------------------------------------------------------------------------------------------------------------");

        compararRLE("Texto 1", texto1, "Melhor caso: longa sequencia repetida");
        compararShannonFano("Texto 1", texto1, "Um unico simbolo recebe codigo minimo");
        compararHuffman("Texto 1", texto1, "Um unico simbolo recebe codigo minimo");

        compararRLE("Texto 2", texto2, "Nao ha letras iguais seguidas; RLE aumenta");
        compararShannonFano("Texto 2", texto2, "Poucos simbolos repetidos favorecem");
        compararHuffman("Texto 2", texto2, "Poucos simbolos repetidos favorecem");

        compararRLE("Texto 3", texto3, "Pior caso: nenhum simbolo se repete em sequencia");
        compararShannonFano("Texto 3", texto3, "Frequencias iguais limitam o ganho");
        compararHuffman("Texto 3", texto3, "Frequencias iguais limitam o ganho");
    }

    private static void compararRLE(String nomeTexto, String texto, String observacao) {
        String textoComprimido = RLE.comprimir(texto);

        int tamanhoOriginal = texto.length();
        int tamanhoComprimido = textoComprimido.length();

        double taxa = calcularTaxa(tamanhoOriginal, tamanhoComprimido);

        System.out.printf("%-10s %-15s %-18s %-22s %-12.3f %-50s%n",
                nomeTexto,
                "RLE",
                tamanhoOriginal + " chars",
                tamanhoComprimido + " simbolos",
                taxa,
                observacao);
    }

    private static void compararShannonFano(String nomeTexto, String texto, String observacao) {
        ShannonFano.Resultado resultado = ShannonFano.comprimir(texto);

        int tamanhoOriginalBits = texto.length() * 8;
        int tamanhoComprimidoBits = resultado.getTextoCodificado().length();

        double taxa = calcularTaxa(tamanhoOriginalBits, tamanhoComprimidoBits);

        System.out.printf("%-10s %-15s %-18s %-22s %-12.3f %-50s%n",
                nomeTexto,
                "Shannon-Fano",
                tamanhoOriginalBits + " bits",
                tamanhoComprimidoBits + " bits",
                taxa,
                observacao);
    }

    private static void compararHuffman(String nomeTexto, String texto, String observacao) {
        Huffman.Resultado resultado = Huffman.comprimir(texto);

        int tamanhoOriginalBits = texto.length() * 8;
        int tamanhoComprimidoBits = resultado.getTextoCodificado().length();

        double taxa = calcularTaxa(tamanhoOriginalBits, tamanhoComprimidoBits);

        System.out.printf("%-10s %-15s %-18s %-22s %-12.3f %-50s%n",
                nomeTexto,
                "Huffman",
                tamanhoOriginalBits + " bits",
                tamanhoComprimidoBits + " bits",
                taxa,
                observacao);
    }

    private static double calcularTaxa(int tamanhoOriginal, int tamanhoComprimido) {
        if (tamanhoComprimido == 0) {
            return 0;
        }

        return (double) tamanhoOriginal / tamanhoComprimido;
    }
}