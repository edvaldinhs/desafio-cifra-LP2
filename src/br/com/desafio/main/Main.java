package br.com.desafio.main;

import br.com.desafio.util.CriptografiaException;
import br.com.desafio.util.LeitorArquivo;
import br.com.desafio.model.Deco;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {
    	String arquivo1 = "codigo.txt";
        String arquivo2 = "mensagem_especial.txt";
        
        String metodo = "",chave = "", dados = "";
        
        LeitorArquivo leitor =new LeitorArquivo();
        try {
        	System.out.println("codigo.txt");
            String conteudo = leitor.ler(arquivo1);

            // esse é o do codigo.txt
            String[] linhas = conteudo.split("\n");
            for (String l :linhas) {
                if (l.startsWith("METHOD:")) {
                    metodo = l.substring(7).trim();
                } else if (l.startsWith("KEY:")) {
                    chave = l.substring(4).trim();
                } else if (l.startsWith("DATA:")) {
                    dados = l.substring(5).trim();
                }
            }
            
            if (metodo.isEmpty() || chave.isEmpty() || dados.isEmpty()) {
                throw new CriptografiaException("Arquivo incompleto.");
            }

            if ("SHIFT".equalsIgnoreCase(metodo)) {
                Deco decodificador = new Deco(chave);
                String mensagemOriginal = decodificador.traduzir(dados);
                String mensagemDecifrada = decodificador.decodificar(dados);

                System.out.println("Método: " + metodo);
                System.out.println("Chave: " + chave);
                System.out.println("Mensagem orignal: " + mensagemOriginal);
                System.out.println("Mensagem decifrada: " + mensagemDecifrada);
            } else {
                throw new CriptografiaException("Método de criptografia não suportado: " + metodo);
            }
            
////////////////////////////////////////////////////////////////////////////////////////////////////////////

            System.out.println("");
            System.out.println("mensagem_especial.txt");
            
            String conteudo2 = leitor.ler(arquivo2);
            
            // mensagem_especial.txt
            String[] linhas2 = conteudo2.split("\n");
            for (String l :linhas2) {
                if (l.startsWith("METHOD:")) {
                    metodo = l.substring(7).trim();
                } else if (l.startsWith("KEY:")) {
                    chave = l.substring(4).trim();
                } else if (l.startsWith("DATA:")) {
                    dados = l.substring(5).trim();
                }
            }

            if (metodo.isEmpty() || chave.isEmpty() || dados.isEmpty()) {
                throw new CriptografiaException("Arquivo incompleto.");
            }

            if ("SHIFT".equalsIgnoreCase(metodo)) {
                Deco decodificador = new Deco(chave);
                String mensagemOriginal = decodificador.traduzir(dados);
                String mensagemDecifrada = decodificador.decodificar(dados);

                System.out.println("Método: " + metodo);
                System.out.println("Chave: " + chave);
                System.out.println("Mensagem orignal: " + mensagemOriginal);
                System.out.println("Mensagem decifrada: " + mensagemDecifrada);
            } else {
                throw new CriptografiaException("Método de criptogrfia não suportado: " + metodo);
            }

        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        } catch (CriptografiaException e) {
            System.err.println("Erro na decodificação: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado no sistema: " + e.getMessage());
        }
    }
}