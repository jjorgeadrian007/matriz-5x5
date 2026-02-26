/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriz5x5;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class Matriz5x5 {

    public static void main(String[] args) {
        Scanner ing = new Scanner(System.in);
        int[][] matriz = new int[5][5];
        
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("INGRESE EL VALOR PARA: [" + i + "][" + j + "]: ");
                matriz[i][j] = ing.nextInt();
            }
        }
        System.out.println("LA MATRIZ INGRESADA ES:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        ing.close();
    }
    
}
