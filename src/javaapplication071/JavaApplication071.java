/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication071;

import view.LoginFrom;

/**
 *
 * @author ABI-PRATAMA
 */
public class JavaApplication071 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      java.awt.EventQueue.invokeLater(() -> {
            new LoginFrom().setVisible(true);
        });
    }
    
}
