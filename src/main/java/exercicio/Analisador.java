package exercicio;

import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Analisador {
    static void main(String[] args) {
        analisador("src/main/java/exercicio/texto.txt");
    }

    public static void analisador(String path){
        int palavras  = contadorRegex(lerTexto(path), wordRegex());
        int caracteres = contadorRegex(lerTexto(path), charRegex());
        int linhas = contadorRegex(lerTexto(path), linesRegex());
        int numeros = contadorRegex(lerTexto(path), numsRegex());
        int espacos = contadorRegex(lerTexto(path), spaceRegex());

        System.out.println("==============TEXTO ANALISADO==============");
        System.out.println("Palavras: " + palavras);
        System.out.println("Caracteres: " + caracteres);
        System.out.println("Linhas: " + (linhas + 1));
        System.out.println("numeros: " + numeros);
        System.out.println("espaços: " + espacos);
        System.out.println("===========================================");
    }

    //Lê o texto e o transforma em uma String, deve ser usado como parâmetro para o contadorRegex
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

    public static int contadorRegex(String texto, String regex) {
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

    public static String numsRegex(){
        String regex = "[+-]?\\d+([.,]\\d+)?"; // captura numeros inteiros e com ponto(.) ou virgula(,)
        return regex;
    }

    public static String spaceRegex(){
        String regex = "\\s+";
        return regex;
    }


}
