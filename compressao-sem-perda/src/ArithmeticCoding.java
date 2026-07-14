import java.util.LinkedHashMap;
import java.util.Map;

public class ArithmeticCoding {

    public static Resultado comprimir(String texto) {
        Map<Character, Integer> frequencias = calcularFrequencias(texto);
        Map<Character, Intervalo> intervalos = construirIntervalos(frequencias, texto.length());

        double baixo = 0.0;
        double alto = 1.0;

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            Intervalo intervalo = intervalos.get(caractere);

            double tamanhoIntervalo = alto - baixo;

            double novoBaixo = baixo + tamanhoIntervalo * intervalo.baixo;
            double novoAlto = baixo + tamanhoIntervalo * intervalo.alto;

            baixo = novoBaixo;
            alto = novoAlto;
        }

        double valorFinal = (baixo + alto) / 2.0;
        int tamanhoEstimadoBits = estimarBits(alto - baixo);

        String textoReconstruido = descomprimir(valorFinal, texto.length(), intervalos);

        return new Resultado(frequencias, intervalos, baixo, alto, valorFinal,
                tamanhoEstimadoBits, textoReconstruido);
    }

    public static String descomprimir(double valor, int tamanhoTexto,
                                      Map<Character, Intervalo> intervalos) {
        StringBuilder resultado = new StringBuilder();

        double valorAtual = valor;

        for (int i = 0; i < tamanhoTexto; i++) {
            for (Map.Entry<Character, Intervalo> entrada : intervalos.entrySet()) {
                char caractere = entrada.getKey();
                Intervalo intervalo = entrada.getValue();

                if (valorAtual >= intervalo.baixo && valorAtual < intervalo.alto) {
                    resultado.append(caractere);

                    double tamanhoIntervalo = intervalo.alto - intervalo.baixo;
                    valorAtual = (valorAtual - intervalo.baixo) / tamanhoIntervalo;

                    break;
                }
            }
        }

        return resultado.toString();
    }

    private static Map<Character, Integer> calcularFrequencias(String texto) {
        Map<Character, Integer> frequencias = new LinkedHashMap<>();

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);

            if (!frequencias.containsKey(caractere)) {
                frequencias.put(caractere, 1);
            } else {
                frequencias.put(caractere, frequencias.get(caractere) + 1);
            }
        }

        return frequencias;
    }

    private static Map<Character, Intervalo> construirIntervalos(Map<Character, Integer> frequencias,
                                                                 int tamanhoTexto) {
        Map<Character, Intervalo> intervalos = new LinkedHashMap<>();

        if (tamanhoTexto == 0) {
            return intervalos;
        }

        double acumulado = 0.0;

        for (Map.Entry<Character, Integer> entrada : frequencias.entrySet()) {
            double probabilidade = (double) entrada.getValue() / tamanhoTexto;

            double baixo = acumulado;
            double alto = acumulado + probabilidade;

            intervalos.put(entrada.getKey(), new Intervalo(baixo, alto));

            acumulado = alto;
        }

        return intervalos;
    }

    private static int estimarBits(double tamanhoIntervalo) {
        if (tamanhoIntervalo <= 0) {
            return 0;
        }

        return (int) Math.ceil(-Math.log(tamanhoIntervalo) / Math.log(2));
    }

    public static class Intervalo {
        private double baixo;
        private double alto;

        public Intervalo(double baixo, double alto) {
            this.baixo = baixo;
            this.alto = alto;
        }

        public double getBaixo() {
            return baixo;
        }

        public double getAlto() {
            return alto;
        }

        @Override
        public String toString() {
            return "[" + baixo + ", " + alto + ")";
        }
    }

    public static class Resultado {
        private Map<Character, Integer> frequencias;
        private Map<Character, Intervalo> intervalos;
        private double intervaloBaixo;
        private double intervaloAlto;
        private double valorFinal;
        private int tamanhoEstimadoBits;
        private String textoReconstruido;

        public Resultado(Map<Character, Integer> frequencias,
                         Map<Character, Intervalo> intervalos,
                         double intervaloBaixo,
                         double intervaloAlto,
                         double valorFinal,
                         int tamanhoEstimadoBits,
                         String textoReconstruido) {
            this.frequencias = frequencias;
            this.intervalos = intervalos;
            this.intervaloBaixo = intervaloBaixo;
            this.intervaloAlto = intervaloAlto;
            this.valorFinal = valorFinal;
            this.tamanhoEstimadoBits = tamanhoEstimadoBits;
            this.textoReconstruido = textoReconstruido;
        }

        public Map<Character, Integer> getFrequencias() {
            return frequencias;
        }

        public Map<Character, Intervalo> getIntervalos() {
            return intervalos;
        }

        public double getIntervaloBaixo() {
            return intervaloBaixo;
        }

        public double getIntervaloAlto() {
            return intervaloAlto;
        }

        public double getValorFinal() {
            return valorFinal;
        }

        public int getTamanhoEstimadoBits() {
            return tamanhoEstimadoBits;
        }

        public String getTextoReconstruido() {
            return textoReconstruido;
        }
    }
}