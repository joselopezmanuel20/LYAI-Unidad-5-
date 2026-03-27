package com.memesystems.analizadorsintetico;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import java.awt.*;

public class Controller {
    @FXML
    private TextField txtCadena;

    @FXML
    private TextArea txtResultado;

    @FXML
    private Label lblEstado;

    @FXML
    public void onAnalizar(ActionEvent event) {

        String entrada = txtCadena.getText();

        if (entrada.isEmpty()) {
            txtResultado.setText("Ingrese cadenas separadas por coma");
            return;
        }

        String[] cadenas = entrada.split(",");

        String tabla = generarTabla(cadenas);

        txtResultado.setText(tabla);
    }
    private boolean validarCadena(String cadena){


        if (cadena.length() % 2 != 0) {
            return false;
        }

        int mitad = cadena.length() / 2;

        for (int i = 0; i < mitad; i++) {
            if (cadena.charAt(i) != 'a') {
                return false;
            }
        }

        for (int i = mitad; i < cadena.length(); i++) {
            if (cadena.charAt(i) != 'b') {
                return false;
            }
        }

        return true;
    }
    private String generarTabla(String[] cadenas) {

        String tabla = "";
        tabla += "+-----------+------------------------------+\n";
        tabla += "| Cadena    | Resultado                    |\n";
        tabla += "+-----------+------------------------------+\n";

        for(String c : cadenas){

            String resultado;

            if(validarCadena(c)){
                resultado = "Válida";
            }else{
                resultado = "Error sintáctico";
            }

            tabla += String.format("| %-9s | %-28s |\n", c, resultado);
        }

        tabla += "+-----------+------------------------------+\n";

        return tabla;
    }
}