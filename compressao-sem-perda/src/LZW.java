import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LZW {

    public static Resultado comprimir(String texto) {
        Map<String, Integer> dicionario = new LinkedHashMap<>();

        for (int i = 0; i < 256; i++) {
            dicionario.put(String.valueOf((char) i), i);
        }

        String sequenciaAtual = "";
        List<Integer> codigos = new ArrayList<>();
        int proximoCodigo = 256;

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            String novaSequencia = sequenciaAtual + caractere;

            if (dicionario.containsKey(novaSequencia)) {
                sequenciaAtual = novaSequencia;
            } else {
                codigos.add(dicionario.get(sequenciaAtual));
                dicionario.put(novaSequencia, proximoCodigo);
                proximoCodigo++;
                sequenciaAtual = String.valueOf(caractere);
            }
        }

        if (!sequenciaAtual.equals("")) {
            codigos.add(dicionario.get(sequenciaAtual));
        }

        String textoReconstruido = descomprimir(codigos);

        return new Resultado(codigos, dicionario.size(), textoReconstruido);
    }

    public static String descomprimir(List<Integer> codigos) {
        if (codigos == null || codigos.isEmpty()) {
            return "";
        }

        Map<Integer, String> dicionario = new HashMap<>();

        for (int i = 0; i < 256; i++) {
            dicionario.put(i, String.valueOf((char) i));
        }

        int proximoCodigo = 256;

        String sequenciaAnterior = dicionario.get(codigos.get(0));
        StringBuilder textoReconstruido = new StringBuilder(sequenciaAnterior);

        for (int i = 1; i < codigos.size(); i++) {
            int codigoAtual = codigos.get(i);
            String entrada;

            if (dicionario.containsKey(codigoAtual)) {
                entrada = dicionario.get(codigoAtual);
            } else {
                entrada = sequenciaAnterior + sequenciaAnterior.charAt(0);
            }

            textoReconstruido.append(entrada);

            String novaEntrada = sequenciaAnterior + entrada.charAt(0);
            dicionario.put(proximoCodigo, novaEntrada);
            proximoCodigo++;

            sequenciaAnterior = entrada;
        }

        return textoReconstruido.toString();
    }

    public static class Resultado {
        private List<Integer> codigos;
        private int tamanhoDicionarioFinal;
        private String textoReconstruido;

        public Resultado(List<Integer> codigos, int tamanhoDicionarioFinal, String textoReconstruido) {
            this.codigos = codigos;
            this.tamanhoDicionarioFinal = tamanhoDicionarioFinal;
            this.textoReconstruido = textoReconstruido;
        }

        public List<Integer> getCodigos() {
            return codigos;
        }

        public int getTamanhoDicionarioFinal() {
            return tamanhoDicionarioFinal;
        }

        public String getTextoReconstruido() {
            return textoReconstruido;
        }
    }
}