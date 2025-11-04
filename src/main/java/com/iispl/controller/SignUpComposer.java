package com.iispl.controller;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Window;

public class SignUpComposer extends SelectorComposer<Window> {

	@Wire
    private Textbox signupName;

    @Wire
    private Textbox signupEmail;

    @Wire
    private Textbox signupPassword;

    @Override
    public void doAfterCompose(Window comp) throws Exception {
        super.doAfterCompose(comp);
    }

    @Listen("onClick = #submitBtn")
    public void submitSignup() {
        String name = signupName.getValue();
        String email = signupEmail.getValue();
        String password = signupPassword.getValue();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Messagebox.show("Please fill  all fields.", "Error", Messagebox.OK, Messagebox.EXCLAMATION);
            return;
        }

        // Simulate saving user data (could be replaced by actual DB logic)
        System.out.println("User Registered: " + name + " (" + email + ")");

        Messagebox.show("Signup successful! Redirecting to login page...", "Success", Messagebox.OK, Messagebox.INFORMATION);

        // Redirect to login page (assuming login.zul exists)
        Executions.sendRedirect("Login.zul");
    }

    @Listen("onClick = #resetBtn")
    public void resetForm() {
        signupName.setValue("");
        signupEmail.setValue("");
        signupPassword.setValue("");
    }
    
}
