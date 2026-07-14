import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanAdaptativo {

    public static Resultado comprimir(String texto) {
        Map<Character, Integer> frequencias = new LinkedHashMap<>();
        StringBuilder bitsProduzidos = new StringBuilder();

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);

            No raizAtual = construirArvoreComNYT(frequencias);
            Map<Character, String> codigosAtuais = new LinkedHashMap<>();
            String codigoNYT = gerarCodigos(raizAtual, "", codigosAtuais);

            if (frequencias.containsKey(caractere)) {
                bitsProduzidos.append(codigosAtuais.get(caractere));
            } else {
                bitsProduzidos.append(codigoNYT);
                bitsProduzidos.append(converterParaBinario8Bits(caractere));
            }

            atualizarFrequencia(frequencias, caractere);
        }

        String textoReconstruido = descomprimir(bitsProduzidos.toString());
        int tamanhoArvore = calcularTamanhoArvore(frequencias);

        return new Resultado(bitsProduzidos.toString(),
                bitsProduzidos.length(),
                tamanhoArvore,
                textoReconstruido);
    }

    public static String descomprimir(String bits) {
        Map<Character, Integer> frequencias = new LinkedHashMap<>();
        StringBuilder textoReconstruido = new StringBuilder();

        int posicao = 0;

        while (posicao < bits.length()) {
            No raizAtual = construirArvoreComNYT(frequencias);
            Caminho caminho = percorrerAteFolha(raizAtual, bits, posicao);

            posicao = caminho.novaPosicao;

            char caractere;

            if (caminho.no.ehNYT) {
                if (posicao + 8 > bits.length()) {
                    break;
                }

                String codigoAscii = bits.substring(posicao, posicao + 8);
                caractere = (char) Integer.parseInt(codigoAscii, 2);
                posicao += 8;
            } else {
                caractere = caminho.no.caractere;
            }

            textoReconstruido.append(caractere);
            atualizarFrequencia(frequencias, caractere);
        }

        return textoReconstruido.toString();
    }

    private static void atualizarFrequencia(Map<Character, Integer> frequencias, char caractere) {
        if (!frequencias.containsKey(caractere)) {
            frequencias.put(caractere, 1);
        } else {
            frequencias.put(caractere, frequencias.get(caractere) + 1);
        }
    }

    private static No construirArvoreComNYT(Map<Character, Integer> frequencias) {
        PriorityQueue<No> fila = new PriorityQueue<>();
        int ordem = 0;

        No nyt = new No('\0', 0, true, ordem);
        ordem++;
        fila.add(nyt);

        for (Map.Entry<Character, Integer> entrada : frequencias.entrySet()) {
            fila.add(new No(entrada.getKey(), entrada.getValue(), false, ordem));
            ordem++;
        }

        while (fila.size() > 1) {
            No primeiro = fila.poll();
            No segundo = fila.poll();

            No pai = new No('\0',
                    primeiro.frequencia + segundo.frequencia,
                    false,
                    ordem);
            ordem++;

            pai.esquerda = primeiro;
            pai.direita = segundo;

            fila.add(pai);
        }

        return fila.poll();
    }

    private static String gerarCodigos(No no, String codigoAtual, Map<Character, String> codigos) {
        if (no == null) {
            return "";
        }

        if (no.ehFolha()) {
            if (no.ehNYT) {
                return codigoAtual;
            }

            String codigoFinal = codigoAtual.length() == 0 ? "0" : codigoAtual;
            codigos.put(no.caractere, codigoFinal);
            return "";
        }

        String codigoNYTEsquerda = gerarCodigos(no.esquerda, codigoAtual + "0", codigos);
        String codigoNYTDireita = gerarCodigos(no.direita, codigoAtual + "1", codigos);

        if (!codigoNYTEsquerda.equals("")) {
            return codigoNYTEsquerda;
        }

        return codigoNYTDireita;
    }

    private static Caminho percorrerAteFolha(No raiz, String bits, int posicaoInicial) {
        No atual = raiz;
        int posicao = posicaoInicial;

        if (atual.ehFolha()) {
            return new Caminho(atual, posicao);
        }

        while (!atual.ehFolha() && posicao < bits.length()) {
            char bit = bits.charAt(posicao);
            posicao++;

            if (bit == '0') {
                atual = atual.esquerda;
            } else {
                atual = atual.direita;
            }
        }

        return new Caminho(atual, posicao);
    }

    private static String converterParaBinario8Bits(char caractere) {
        String binario = Integer.toBinaryString(caractere);

        while (binario.length() < 8) {
            binario = "0" + binario;
        }

        if (binario.length() > 8) {
            binario = binario.substring(binario.length() - 8);
        }

        return binario;
    }

    private static int calcularTamanhoArvore(Map<Character, Integer> frequencias) {
        int quantidadeFolhas = frequencias.size() + 1;

        if (quantidadeFolhas == 1) {
            return 1;
        }

        return (2 * quantidadeFolhas) - 1;
    }

    private static class No implements Comparable<No> {
        private char caractere;
        private int frequencia;
        private boolean ehNYT;
        private int ordem;
        private No esquerda;
        private No direita;

        public No(char caractere, int frequencia, boolean ehNYT, int ordem) {
            this.caractere = caractere;
            this.frequencia = frequencia;
            this.ehNYT = ehNYT;
            this.ordem = ordem;
        }

        public boolean ehFolha() {
            return esquerda == null && direita == null;
        }

        @Override
        public int compareTo(No outro) {
            if (this.frequencia != outro.frequencia) {
                return this.frequencia - outro.frequencia;
            }

            if (this.ehNYT && !outro.ehNYT) {
                return -1;
            }

            if (!this.ehNYT && outro.ehNYT) {
                return 1;
            }

            return this.ordem - outro.ordem;
        }
    }

    private static class Caminho {
        private No no;
        private int novaPosicao;

        public Caminho(No no, int novaPosicao) {
            this.no = no;
            this.novaPosicao = novaPosicao;
        }
    }

    public static class Resultado {
        private String bitsProduzidos;
        private int quantidadeBits;
        private int tamanhoArvore;
        private String textoReconstruido;

        public Resultado(String bitsProduzidos,
                         int quantidadeBits,
                         int tamanhoArvore,
                         String textoReconstruido) {
            this.bitsProduzidos = bitsProduzidos;
            this.quantidadeBits = quantidadeBits;
            this.tamanhoArvore = tamanhoArvore;
            this.textoReconstruido = textoReconstruido;
        }

        public String getBitsProduzidos() {
            return bitsProduzidos;
        }

        public int getQuantidadeBits() {
            return quantidadeBits;
        }

        public int getTamanhoArvore() {
            return tamanhoArvore;
        }

        public String getTextoReconstruido() {
            return textoReconstruido;
        }
    }
}