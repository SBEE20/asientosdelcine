/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cine;
import java.util.Scanner;
public class Cine {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int asientos[][]= new int[3][4];
    System.out.print("ingrese fila del 0 al 2: ");
    int f = sc.nextInt();
    System.out.print("Ingrese la columna del 0 al 3; ");
    int c= sc.nextInt();
    asientos[f][c]=1;
    System.out.println("Estado de la Sala");
    for(int i=0; i<3;i++){
    for(int j= 0;j<4; j++){
    System.out.print(asientos[i][j]+" ");
    }
    System.out.println();
    }
    sc.close();
    
    }
}
