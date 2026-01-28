package com.tolen.var;

public class Restrictions {
    /*
     * `var` requiere inicialización inmediata.
     * El compilador debe poder inferir el tipo en el mismo statement;
     * no puede declararse sin valor inicial.
     */
    /*
    public int subtract(int a, int b) {
        var result;      // No permitido: no hay tipo inferible
        result = a - b;
        return result;
    }
    */

    /*
     * `var` NO puede usarse como atributo de clase.
     * Solo está permitido para variables locales dentro de métodos,
     * constructores o bloques.
     */
    // var name = "Arturo"; // No permitido

    /*
     * `var` NO puede usarse como parámetro de métodos.
     * El tipo debe ser explícito para la firma del método.
     */
    /*
    public int sum(var a, var b) { // No permitido
        return a + b;
    }
    */

    /*
     * `var` tampoco puede usarse como parámetro de constructor.
     * La firma del constructor debe declarar tipos explícitos.
     */
    /*
    public Restrictions(var name) { // No permitido
    }
    */
}