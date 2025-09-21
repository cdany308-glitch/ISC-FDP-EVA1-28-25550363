/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_28_moneda;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA1_28_MONEDA {

    
    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int usuario;
        System.out.println("elige aguila o sello (1/0):");
        usuario =captu.nextInt();
        System.out.println(Math.random());
        if(Math.random()<0.5)
        System.out.println("aguila");
        else 
            System.out.println("sello");
        
        
        
    }
    
}
