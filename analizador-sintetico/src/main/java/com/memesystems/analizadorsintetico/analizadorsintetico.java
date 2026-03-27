package com.memesystems.analizadorsintetico;

import java.util.Stack;

public class analizadorsintetico {

    public static String analizar(String cadena) {

        cadena = cadena + "$";

        Stack<String> pila = new Stack<>();
        pila.push("$");
        pila.push("S");

        int i = 0;
        String resultado = "";

        while(!pila.isEmpty()) {

            String cima = pila.peek();
            char simbolo = cadena.charAt(i);

            resultado += "Pila: " + pila.toString() +
                    " Entrada: " + cadena.substring(i) + "\n";

            if(cima.equals("$") && simbolo == '$') {
                resultado += "Cadena aceptada";
                return resultado;
            }

            if(Character.isLowerCase(cima.charAt(0))) {

                if(cima.charAt(0) == simbolo) {
                    pila.pop();
                    i++;
                } else {
                    return resultado + "Error sintáctico";
                }

            } else {

                pila.pop();

                switch(cima) {

                    case "S":
                        if(simbolo == 'a') {
                            pila.push("B");
                            pila.push("a");
                        } else {
                            return resultado + "Error sintáctico";
                        }
                        break;

                    case "B":
                        if(simbolo == 'b') {
                            pila.push("C");
                            pila.push("b");
                        } else {
                            return resultado + "Error sintáctico";
                        }
                        break;

                    case "C":
                        if(simbolo == 'c') {
                            pila.push("c");
                        } else {
                            return resultado + "Error sintáctico";
                        }
                        break;

                    default:
                        return resultado + "Error sintáctico";
                }

            }
        }

        return resultado;
    }
}