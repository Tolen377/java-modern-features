package com.tolen.var;

import java.util.List;

public class Permissions {
    /*Donde si utilizar var*/

   /* Uno de los usos mas recomendados es con Streams
    largos
    */

    /*Variables locales con inicializacion*/
    public static void main(String[] args) {
        var number = "7776025496";
        var age = 26;
        var name = "";

    }

    /*Dentro de metodos*/
    public int sum(int a, int b) {
        var result = a + b;  // int
        return result;
    }

    /*En for-each*/
    public void example3(int a, int b) {
        var names = List.of("Ana", "Luis", "Carlos");

        for (var name : names) {
            System.out.println(name);
        }
    }
}
