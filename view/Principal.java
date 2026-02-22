package view;

import javax.swing.*;
import controller.*;

public class Principal{
    public static void main(String args[]){
        RecursividadeController rc = new RecursividadeController();

        int n1 = Integer.parseInt(JOptionPane.showInputDialog("Insira o primeiro numero: "));
        int n2 = Integer.parseInt(JOptionPane.showInputDialog("Insira o segundo numero: "));

        int resultado = rc.somaRecursiva(n1,n2);
        System.out.println("Resultado: "+resultado);
    }
}