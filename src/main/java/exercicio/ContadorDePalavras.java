package exercicio;

import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ContadorDePalavras {
    static void main(String[] args) {
        int palavras  = contarRegex(lerTexto("src/main/java/exercicio/texto.txt"), wordRegex());
        int caracteres = contarRegex(lerTexto("src/main/java/exercicio/texto.txt"), charRegex());
        int linhas = contarRegex(lerTexto("src/main/java/exercicio/texto.txt"), linesRegex());

        System.out.println("Palavras: " + palavras);
        System.out.println("Caracteres: " + caracteres);
        System.out.println("Linhas: " + (linhas + 1));
    }

    public static String lerTexto(String path) {
        File file = new File (path);
        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            return br.readAllAsString();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return "";
    }

    public static int contarRegex(String texto, String regex) {
        int contador = 0;
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(texto);
                while(matcher.find()){
                    contador++;
                }
            return contador;
    }


    public static String charRegex(){
        String regex = "\\S";
        return regex;
    }

    public static String wordRegex(){
        String regex = "\\b\\w+\\b";
        return regex;
    }

    public static String linesRegex(){
        String regex =  "\\n";
        return regex;
    }


}
