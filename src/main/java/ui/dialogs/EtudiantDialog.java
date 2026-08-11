package ui.dialogs;

import dao.EtudiantDAO;
import model.Etudiant;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class EtudiantDialog extends JDialog {

    private JTextField matriculeField;
    private JTextField nomField;
    private JTextField prenomField;
    private JTextField dateField;
    private JComboBox<String> sexeCombo;
    private JTextField emailField;
    private JTextField telephoneField;
    private JTextField adresseField;

    private final EtudiantDAO dao =
            new EtudiantDAO();

    private final Etudiant etudiant;

    private boolean saved = false;

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern(
                    "yyyy-MM-dd"
            );

    // =========================================================
    // AJOUT
    // =========================================================

    public EtudiantDialog(
            Window parent) {

        super(
                parent,
                "Ajouter un étudiant",
                ModalityType.APPLICATION_MODAL
        );

        this.etudiant = null;

        initUI();

        setSize(
                520,
                500
        );

        setLocationRelativeTo(parent);
    }

    // =========================================================
    // MODIFICATION
    // =========================================================

    public EtudiantDialog(
            Window parent,
            Etudiant etudiant) {

        super(
                parent,
                "Modifier l'étudiant",
                ModalityType.APPLICATION_MODAL
        );

        this.etudiant = etudiant;

        initUI();

        remplir();

        setSize(
                520,
                500
        );

        setLocationRelativeTo(parent);
    }

    // =========================================================
    // INTERFACE
    // =========================================================

    private void initUI() {

        JPanel main =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        main.setBorder(
                new EmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        // =====================================================
        // TITRE
        // =====================================================

        JLabel titre =
                new JLabel(
                        etudiant == null
                                ? "Ajouter un étudiant"
                                : "Modifier l'étudiant"
                );

        titre.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        titre.setForeground(
                new Color(
                        15,
                        23,
                        42
                )
        );

        main.add(
                titre,
                BorderLayout.NORTH
        );

        // =====================================================
        // FORMULAIRE
        // =====================================================

        JPanel form =
                new JPanel(
                        new GridLayout(
                                8,
                                2,
                                10,
                                12
                        )
                );

        matriculeField =
                new JTextField();

        nomField =
                new JTextField();

        prenomField =
                new JTextField();

        dateField =
                new JTextField();

        sexeCombo =
                new JComboBox<>(
                        new String[]{
                                "Homme",
                                "Femme"
                        }
                );

        emailField =
                new JTextField();

        telephoneField =
                new JTextField();

        adresseField =
                new JTextField();

        form.add(
                new JLabel("Matricule :")
        );

        form.add(
                matriculeField
        );

        form.add(
                new JLabel("Nom :")
        );

        form.add(
                nomField
        );

        form.add(
                new JLabel("Prénom :")
        );

        form.add(
                prenomField
        );

        form.add(
                new JLabel("Date naissance :")
        );

        form.add(
                dateField
        );

        form.add(
                new JLabel("Sexe :")
        );

        form.add(
                sexeCombo
        );

        form.add(
                new JLabel("Email :")
        );

        form.add(
                emailField
        );

        form.add(
                new JLabel("Téléphone :")
        );

        form.add(
                telephoneField
        );

        form.add(
                new JLabel("Adresse :")
        );

        form.add(
                adresseField
        );

        main.add(
                form,
                BorderLayout.CENTER
        );

        // =====================================================
        // BOUTONS
        // =====================================================

        JPanel buttons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        JButton annuler =
                new JButton("Annuler");

        JButton enregistrer =
                new JButton(
                        etudiant == null
                                ? "Ajouter"
                                : "Enregistrer"
                );

        styleButton(
                enregistrer,
                new Color(
                        37,
                        99,
                        235
                ),
                Color.WHITE
        );

        styleButton(
                annuler,
                Color.WHITE,
                Color.BLACK
        );

        buttons.add(annuler);
        buttons.add(enregistrer);

        main.add(
                buttons,
                BorderLayout.SOUTH
        );

        annuler.addActionListener(
                e -> dispose()
        );

        enregistrer.addActionListener(
                e -> enregistrer()
        );

        add(main);
    }

    // =========================================================
    // REMPLIR FORMULAIRE
    // =========================================================

    private void remplir() {

        if (etudiant == null) {
            return;
        }

        matriculeField.setText(
                safe(etudiant.getMatricule())
        );

        nomField.setText(
                safe(etudiant.getNom())
        );

        prenomField.setText(
                safe(etudiant.getPrenom())
        );

        if (etudiant.getDateNaissance() != null) {

            dateField.setText(
                    etudiant
                            .getDateNaissance()
                            .format(formatter)
            );
        }

        if (etudiant.getSexe() != null) {

            sexeCombo.setSelectedItem(
                    etudiant.getSexe()
            );
        }

        emailField.setText(
                safe(etudiant.getEmail())
        );

        telephoneField.setText(
                safe(etudiant.getTelephone())
        );

        adresseField.setText(
                safe(etudiant.getAdresse())
        );
    }

    // =========================================================
    // ENREGISTRER
    // =========================================================

    private void enregistrer() {

        String matricule =
                matriculeField
                        .getText()
                        .trim();

        String nom =
                nomField
                        .getText()
                        .trim();

        String prenom =
                prenomField
                        .getText()
                        .trim();

        // =====================================================
        // VALIDATION
        // =====================================================

        if (
                matricule.isEmpty()
                        ||
                nom.isEmpty()
                        ||
                prenom.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Matricule, nom et prénom sont obligatoires.",
                    "Attention",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // =====================================================
        // DATE
        // =====================================================

        LocalDate date =
                null;

        String dateText =
                dateField
                        .getText()
                        .trim();

        if (!dateText.isEmpty()) {

            try {

                date =
                        LocalDate.parse(
                                dateText,
                                formatter
                        );

            } catch (DateTimeParseException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Date incorrecte.\n\n"
                                + "Format attendu : yyyy-MM-dd\n"
                                + "Exemple : 2005-08-20",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }
        }

        String sexe =
                String.valueOf(
                        sexeCombo.getSelectedItem()
                );

        String email =
                emailField
                        .getText()
                        .trim();

        String telephone =
                telephoneField
                        .getText()
                        .trim();

        String adresse =
                adresseField
                        .getText()
                        .trim();

        // =====================================================
        // MODIFICATION
        // =====================================================

        if (etudiant != null) {

            etudiant.setMatricule(
                    matricule
            );

            etudiant.setNom(
                    nom
            );

            etudiant.setPrenom(
                    prenom
            );

            etudiant.setDateNaissance(
                    date
            );

            etudiant.setSexe(
                    sexe
            );

            etudiant.setEmail(
                    email
            );

            etudiant.setTelephone(
                    telephone
            );

            etudiant.setAdresse(
                    adresse
            );

            if (dao.modifier(etudiant)) {

                saved = true;

                JOptionPane.showMessageDialog(
                        this,
                        "Étudiant modifié avec succès.",
                        "Succès",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "La modification a échoué.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        }

        // =====================================================
        // AJOUT
        // =====================================================

        else {

            Etudiant nouveau =
                    new Etudiant();

            nouveau.setMatricule(
                    matricule
            );

            nouveau.setNom(
                    nom
            );

            nouveau.setPrenom(
                    prenom
            );

            nouveau.setDateNaissance(
                    date
            );

            nouveau.setSexe(
                    sexe
            );

            nouveau.setEmail(
                    email
            );

            nouveau.setTelephone(
                    telephone
            );

            nouveau.setAdresse(
                    adresse
            );

            if (dao.ajouter(nouveau)) {

                saved = true;

                JOptionPane.showMessageDialog(
                        this,
                        "Étudiant ajouté avec succès.",
                        "Succès",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Impossible d'ajouter l'étudiant.\n"
                                + "Vérifiez que le matricule n'existe pas déjà.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // =========================================================
    // UTILITAIRE
    // =========================================================

    private String safe(String value) {

        return value == null
                ? ""
                : value;
    }

    // =========================================================
    // STYLE
    // =========================================================

    private void styleButton(
            JButton button,
            Color background,
            Color foreground) {

        button.setBackground(
                background
        );

        button.setForeground(
                foreground
        );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setFocusPainted(
                false
        );

        button.setBorderPainted(
                false
        );

        button.setOpaque(
                true
        );

        button.setPreferredSize(
                new Dimension(
                        120,
                        40
                )
        );
    }

    public boolean isSaved() {

        return saved;
    }
}