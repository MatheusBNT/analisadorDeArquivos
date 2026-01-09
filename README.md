# Analisador de Arquivos

Sistema que recebe um arquivo e retorna uma analise de linhas, caracteres e palavras

## Como utilizar: 

Passe o path do arquivo que quer analisar em:

    public class Analisador{
        static void main(String[] args) {
            analisador( path aqui );
        }
    ...

depois disso seu texto será análisado 100% com base nos parâmetros já estabelecidos no código

## Como adicionar mais paramêtros de analise?

para adicionar você deve criar uma variavel dentro do método "analisador" e também imprimi-la para conseguir ver o resultado

    public static void analisador(String path){
        -> sua variável <-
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
        ->  System.out.println("Sua variavel" + variavel) <-
        System.out.println("===========================================");
    }

Além disso você também deve criar um método que retorne uma String que será o regex que você passará para o método "contadorRegex"
    
    public static String seuRegex(){
        String regex = "->  regex aqui  <-";
        return regex;
    }

    public static void analisador(String path){
       -> sua variável = contadorRegex (lerTexto(path), seuRegex()); <-
        int palavras  = contadorRegex(lerTexto(path), wordRegex());
        int caracteres = contadorRegex(lerTexto(path), charRegex());
        int linhas = contadorRegex(lerTexto(path), linesRegex());
        int numeros = contadorRegex(lerTexto(path), numsRegex());
        int espacos = contadorRegex(lerTexto(path), spaceRegex());

