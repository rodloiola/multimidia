import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ShannonFano {
    public static Resultado comprimir(String texto) {
        Map<Character, Integer> frequencias = calcularFrequencias(texto);
        List<Simbolo> simbolos = criarListaOrdenada(frequencias);
        Map<Character, String> codigos = new LinkedHashMap<>();

        if (simbolos.size() == 1) {
            codigos.put(simbolos.get(0).c, "0");
        } else if (simbolos.size() > 1) {
            gerarCodigos(simbolos, 0, simbolos.size() - 1, codigos);
        }

        String textoCodificado = codificarTexto(texto, codigos);

        return new Resultado(frequencias, codigos, textoCodificado);
    }

    private static Map<Character, Integer> calcularFrequencias(String texto) {
        Map<Character, Integer> frequencias = new LinkedHashMap<>();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (!frequencias.containsKey(c)) {
                frequencias.put(c, 1);
            } else {
                frequencias.put(c, frequencias.get(c) + 1);
            }
        }

        return frequencias;
    }

    private static List<Simbolo> criarListaOrdenada(Map<Character, Integer> frequencias) {
        List<Simbolo> simbolos = new ArrayList<>();
        for (Map.Entry<Character, Integer> entrada : frequencias.entrySet()) {
            simbolos.add(new Simbolo(entrada.getKey(), entrada.getValue()));
        }

        Collections.sort(simbolos, new Comparator<Simbolo>() {
            @Override
            public int compare(Simbolo s1, Simbolo s2) {
                if (s1.frequencia != s2.frequencia) {
                    return s2.frequencia - s1.frequencia;
                }

                return Character.compare(s1.c, s2.c);
            }
        });
        return simbolos;
    }

    private static void gerarCodigos(List<Simbolo> simbolos, int inicio, int fim, Map<Character, String> codigos) {
        if (inicio >= fim) {
            return;
        }

        int pontoDivisao = encontrarPontoDivisao(simbolos, inicio, fim);

        for (int i = inicio; i <= pontoDivisao; i++) {
            adicionarBit(codigos, simbolos.get(i).c, "0");
        }
        for (int i = pontoDivisao + 1; i <= fim; i++) {
            adicionarBit(codigos, simbolos.get(i).c, "1");
        }

        gerarCodigos(simbolos, inicio, pontoDivisao, codigos);
        gerarCodigos(simbolos, pontoDivisao + 1, fim, codigos);
    }

    private static int encontrarPontoDivisao(List<Simbolo> simbolos, int inicio, int fim) {
        int somaTotal = 0;
        for (int i = inicio; i <= fim; i++) {
            somaTotal += simbolos.get(i).frequencia;
        }

        int somaEsquerda = 0;
        int melhorIndice = inicio;
        int menorDiferenca = Integer.MAX_VALUE;

        for (int i = inicio; i < fim; i++) {
            somaEsquerda += simbolos.get(i).frequencia;

            int somaDireita = somaTotal - somaEsquerda;
            int diferenca = Math.abs(somaEsquerda - somaDireita);

            if (diferenca < menorDiferenca) {
                menorDiferenca = diferenca;
                melhorIndice = i;
            }
        }
        return melhorIndice;
    }

    private static void adicionarBit(Map<Character, String> codigos, char c, String bit) {
        if (!codigos.containsKey(c)) {
            codigos.put(c, bit);
        } else {
            codigos.put(c, codigos.get(c) + bit);
        }
    }

    private static String codificarTexto(String texto, Map<Character, String> codigos) {
        StringBuilder textoCodificado = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            textoCodificado.append(codigos.get(texto.charAt(i)));
        }
        return textoCodificado.toString();
    }

    private static class Simbolo {
        private char c;
        private int frequencia;

        public Simbolo(char c, int frequencia) {
            this.c = c;
            this.frequencia = frequencia;
        }
    }

    public static class Resultado {
        private Map<Character, Integer> frequencias;
        private Map<Character, String> codigos;
        private String textoCodificado;

        public Resultado(Map<Character, Integer> frequencias, Map<Character, String> codigos, String textoCodificado) {
            this.frequencias = frequencias;
            this.codigos = codigos;
            this.textoCodificado = textoCodificado;
        }

        public Map<Character, Integer> getFrequencias() {
            return frequencias;
        }

        public Map<Character, String> getCodigos() {
            return codigos;
        }

        public String getTextoCodificado() {
            return textoCodificado;
        }
    }
}