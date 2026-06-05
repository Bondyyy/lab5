package vn.edu.uit.lab5.view;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import vn.edu.uit.lab5.util.MessageUtil;

public class LoginRegisterView extends JFrame {
    private final JTextField txtUsername = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);
    private final JPasswordField txtConfirm = new JPasswordField(18);
    private final JButton btnSignIn = new JButton("Sign in");
    private final JButton btnSignUp = new JButton("Sign up");
    private final JButton btnCancel = new JButton("Cancel");

    public LoginRegisterView() {
        setTitle("Sign in & Sign up form");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(420, 260);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(20, 24, 12, 24));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addRow(form, gbc, 0, "Username", txtUsername);
        addRow(form, gbc, 1, "Password", txtPassword);
        addRow(form, gbc, 2, "Confirm", txtConfirm);

        JPanel buttons = new JPanel();
        buttons.add(btnSignIn);
        buttons.add(btnSignUp);
        buttons.add(btnCancel);

        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    private void addRow(JPanel form, GridBagConstraints gbc, int row, String label, java.awt.Component input) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        form.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        form.add(input, gbc);
    }

    public String getUsername() {
        return txtUsername.getText().trim();
    }

    public String getPassword() {
        return new String(txtPassword.getPassword()).trim();
    }

    public String getConfirmPassword() {
        return new String(txtConfirm.getPassword()).trim();
    }

    public void clearForm() {
        txtUsername.setText("");
        txtPassword.setText("");
        txtConfirm.setText("");
        txtUsername.requestFocusInWindow();
    }

    public void showMessage(String message) {
        MessageUtil.showInfo(this, message);
    }

    public void showError(String message) {
        MessageUtil.showError(this, message);
    }

    public void addSignInListener(ActionListener listener) {
        btnSignIn.addActionListener(listener);
    }

    public void addSignUpListener(ActionListener listener) {
        btnSignUp.addActionListener(listener);
    }

    public void addCancelListener(ActionListener listener) {
        btnCancel.addActionListener(listener);
    }
}
