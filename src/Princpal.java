import com.creditos.empresa.Compra;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;


public class Princpal {
    public static void main(String[] args) {
         double monto = 0;
         double limite;
         boolean verdad = true;
        Scanner teclado = new Scanner(System.in);
        ArrayList<Compra> lista = new ArrayList<>();


        System.out.println("Selecione el limite de la tarjeta");
        limite = teclado.nextDouble();
        teclado.nextLine();

        while(verdad){
            int option;
            System.out.println("""
                    *****ELije una opcion******
                    1-Realizar compra
                    2-mostrar compras
                    3-mostrar saldo tarjeta
                    7 salir
                    """);
            option = teclado.nextInt();
             teclado.nextLine();

             switch (option){
                 case 1:
                     System.out.println("Selecione descripcipon de la compra");
                     String producto = teclado.next();

                     System.out.println("Selecione el valor de la compra");
                     monto = teclado.nextDouble();
                     teclado.nextLine();

                     if(monto > limite){
                         System.out.println("Saldo Insuficiente");
                     }else {
                         System.out.println("Compra realizada");
                         limite = limite - monto;
                     }

                     Compra comprando = new Compra(producto,monto);
                     lista.add(comprando);
                     break;

                 case 2:
                     Collections.sort(lista, Comparator.comparingDouble(Compra::getMonto).reversed());
                     System.out.println("***Compras Realizadas***");
                     for (Compra item: lista){
                         System.out.println(item);
                     }
                     break;

                 case 3:
                     System.out.println("Saldo disponible: "+ limite);
                     break;

                 case 7:

                     System.out.println("Gracias por elegirnos hasta pronto...");
                     verdad = false;


             }


        }
        teclado.close();
    }
}