package ies.leonardo.intranet_segismundo.controller;

import ies.leonardo.intranet_segismundo.App;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.util.HashMap;

public class LoginController {
    private static final String USUARIO_VALIDO = "admin";
    private static final String CLAVE_VALIDA = "1234";

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label txtResult;

    @FXML
    private TextField txtUser;
   
    @FXML
    void doLogin(ActionEvent event) {
        String usuario = txtUser.getText();
        String password = txtPassword.getText();
        String result = "";
        if (USUARIO_VALIDO.equals(usuario) && CLAVE_VALIDA.equals(password)){
            result = "Success";
        }
        else{
            result = "Fail";
        }
        txtResult.setText(result);
    }
}
