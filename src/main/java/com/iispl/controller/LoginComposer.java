package com.iispl.controller;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.*;

public class LoginComposer extends SelectorComposer<Window> {

    @Wire
    private Textbox loginEmail, loginPassword;

    @Listen("onClick = #loginBtn")
    public void doLogin() {
        String email = loginEmail.getValue();
        String password = loginPassword.getValue();

        if (email.isEmpty() || password.isEmpty()) {
            Messagebox.show("Please fill in both email and password.", "Validation Error", Messagebox.OK, Messagebox.EXCLAMATION);
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            Messagebox.show("Please enter a valid email address.", "Validation Error", Messagebox.OK, Messagebox.EXCLAMATION);
            return;
        }

        // Fake login success (in real app, validate against DB)
        Messagebox.show("Login successful!", "Success", Messagebox.OK, Messagebox.INFORMATION);
    }

    @Listen("onClick = #signupBtn")
    public void goToSignup() {
        Executions.sendRedirect("SignUp.zul");
    }
}
