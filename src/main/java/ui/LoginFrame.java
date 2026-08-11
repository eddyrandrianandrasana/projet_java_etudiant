package ui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Gestion des étudiants - Connexion");

        setSize(450, 300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        JPanel panel = new JPanel(
                new GridBagLayout()
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel(
                "GESTION DES ÉTUDIANTS"
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        panel.add(title, gbc);

        gbc.gridwidth = 1;

        // Username
        gbc.gridx = 0;
        gbc.gridy = 1;

        panel.add(
                new JLabel("Nom utilisateur :"),
                gbc
        );

        usernameField = new JTextField(15);

        gbc.gridx = 1;

        panel.add(usernameField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;

        panel.add(
                new JLabel("Mot de passe :"),
                gbc
        );

        passwordField = new JPasswordField(15);

        gbc.gridx = 1;

        panel.add(passwordField, gbc);

        // Bouton
        JButton loginButton =
                new JButton("Se connecter");

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;

        panel.add(loginButton, gbc);

        loginButton.addActionListener(
                e -> connexion()
        );

        add(panel);
    }

    private void connexion() {

        String username =
                usernameField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                );

        // Identifiants de démonstration
        if (username.equals("admin")
                && password.equals("admin")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Connexion réussie !"
            );

            dispose();

            MenuFrame menu =
                    new MenuFrame();

            menu.setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Nom utilisateur ou mot de passe incorrect.",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}