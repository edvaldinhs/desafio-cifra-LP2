package br.com.desafio.model;

import br.com.desafio.util.CriptografiaBase;
import br.com.desafio.util.CriptografiaException;

public class Deco extends CriptografiaBase implements Decodificador {

    public Deco(String chave) {
        super(chave);
    }

    @Override
    public String aplicar(String texto) throws CriptografiaException {
        return decodificar(texto);
    }

    @Override
    public String decodificar(String texto) throws CriptografiaException {
        if (texto == null || texto.isEmpty()) {
            throw new CriptografiaException("Os dados para decodificação estão vazios.");
        }

        try {
            int shift = Integer.parseInt(this.chave);
            StringBuilder mensagemDecifrada = new StringBuilder();
            String[] blocos = texto.split("-");

            for (String bloco : blocos) {
                int codigoAscii = Integer.parseInt(bloco.trim());
                
                int valorOriginal = (codigoAscii - shift + 256) % 256;
                
                mensagemDecifrada.append((char) valorOriginal);
            }

            return mensagemDecifrada.toString();

        } catch (NumberFormatException e) {
            throw new CriptografiaException("Erro ao converter os dados.", e);
        }
    }
    
    public String traduzir(String texto) throws CriptografiaException {
        if (texto == null || texto.isEmpty()) {
            throw new CriptografiaException("Dados não podem ser nulos");
        }

        try {
            String[] partes = texto.split("-");
            StringBuilder sb = new StringBuilder();

            for (String p : partes) {
                int valorOriginal = Integer.parseInt(p);
                int valorDecodificado = valorOriginal;
                sb.append((char) valorDecodificado);
            }

            return sb.toString();
        } catch (NumberFormatException e) {
            throw new CriptografiaException("Erro ao converter os dados ou a chave para decodificação.", e);
        }
    }
}