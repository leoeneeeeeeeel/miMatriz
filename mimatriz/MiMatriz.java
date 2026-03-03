/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mimatriz;

import java.util.Scanner; 
/**
 *
 * @author sebas
 */
public class MiMatriz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        int filas=5;
        int columnas=5; 
        int [][] matriz= new int [filas][columnas];
        //ingreso de datos
        System.out.print("ingreso de los valores de la matriz");
        for (int i=0;i<filas;i ++) {
            for (int j=0;j<columnas;j ++) {
                System.out.print("Elementos["+ i +"]["+ j +"];"
                );
                    matriz[i][j]=sc.nextInt();
            }
        }
        //mostrar como tabla
        System.out.println("\nMatriz en forma de tabla:");
        for (int i=0;i< filas;i++){
            for (int j=0;j< columnas;j++){
                System.out.print(matriz[i][j]+"\t");
            }
            System.out.println();
        }
    }
    
}
