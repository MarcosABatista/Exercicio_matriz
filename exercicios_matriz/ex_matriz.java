package exercicios_matriz;
import java.util.Scanner;

public class ex_matriz {
    public static void main(String[] args){
        //matriz();
        //usuarioMatriz();
        //media();
        par();
    }

    public static void matriz(){
        int[][] numeros = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        for(int i = 0; i < numeros.length; i ++){
            for(int j = 0; j < numeros.length; j ++){
                System.out.print(numeros[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static void usuarioMatriz(){
        Scanner entrada = new Scanner(System.in);
        int[][] numeros = new int[2][2];

        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                System.out.print("Digite um numero: ");
                numeros[i][j] = entrada.nextInt();
            }
        }

        for(int i = 0; i < numeros.length; i++){
            for(int j = 0; j < numeros.length; j++){
                System.out.print("|" + numeros[i][j]);
            }
            System.out.println("|");
        }
        entrada.close();
    }

    public static void media(){
        Scanner entrada = new Scanner(System.in);
        int[][] numeros = new int[2][3];
        double media = 0;

        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 3; j++){
                System.out.print("Digite um numero: ");
                numeros[i][j] = entrada.nextInt();
            }
        }

        int cont = 0;
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 3; j++){
                media += numeros[i][j];
                cont ++;
            }            
        }
        media = media/cont;
        System.out.print("A media dos numeros da matriz é: " + media);
        entrada.close();
    }

    public static void par(){
        int[][] numeros = {
            {16,2,3},
            {4,58,6},
            {77,8,92}
        };
        int cont = 0;

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(numeros[i][j] % 2 == 0){
                    cont ++;
                }
            }
        }

        System.out.println("Na matriz temos um total de " + cont + " numeros pares!");
    }
}
