public class RLE {
    public static String comprimir(String texto) {
        if (texto == null || texto.length() == 0) {
            return "";
        }

        StringBuilder resultado = new StringBuilder();
        char cAtual = texto.charAt(0);
        int contador = 1;

        for (int i = 1; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (c == cAtual) {
                contador++;
            } else {
                resultado.append(contador);
                resultado.append(cAtual);

                cAtual = c;
                contador = 1;
            }
        }
        resultado.append(contador);
        resultado.append(cAtual);
        return resultado.toString();
    }

    public static String descomprimir(String textoComprimido) {
        if (textoComprimido == null || textoComprimido.length() == 0) {
            return "";
        }

        StringBuilder resultado = new StringBuilder();
        StringBuilder numero = new StringBuilder();
        for (int i = 0; i < textoComprimido.length(); i++) {
            char c = textoComprimido.charAt(i);

            if (Character.isDigit(c)) {
                numero.append(c);
            } else {
                int quantidade = Integer.parseInt(numero.toString());

                for (int j = 0; j < quantidade; j++) {
                    resultado.append(c);
                }

                numero.setLength(0);
            }
        }
        return resultado.toString();
    }
}