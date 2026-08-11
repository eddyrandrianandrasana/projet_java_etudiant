package ui;

import dao.EtudiantDAO;
import model.Etudiant;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class EtudiantFrame extends JPanel {

    // ==========================================
    // COULEURS
    // ==========================================

    private final Color BLUE = new Color(37, 99, 235);
    private final Color GREEN = new Color(22, 163, 74);
    private final Color RED = new Color(220, 38, 38);
    private final Color BACKGROUND = new Color(248, 250, 252);

    // ==========================================
    // COMPOSANTS
    // ==========================================

    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField rechercheField;

    private JButton modifierButton;
    private JButton supprimerButton;

    private final EtudiantDAO dao = new EtudiantDAO();

    // ==========================================
    // CONSTRUCTEUR
    // ==========================================

    public EtudiantFrame() {

        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        initUI();

        chargerEtudiants();
    }

    // ==========================================
    // INTERFACE
    // ==========================================

    private void initUI() {

        // ======================================
        // HEADER
        // ======================================

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(BACKGROUND);
        header.setBorder(
                BorderFactory.createEmptyBorder(
                        25, 30, 15, 30
                )
        );

        JLabel titre = new JLabel(
                "Gestion des étudiants"
        );

        titre.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        titre.setForeground(Color.BLACK);

        header.add(
                titre,
                BorderLayout.WEST
        );

        JButton ajouterButton =
                createButton(
                        "+ Ajouter étudiant",
                        BLUE
                );

        ajouterButton.addActionListener(
                e -> ouvrirAjoutModal()
        );

        header.add(
                ajouterButton,
                BorderLayout.EAST
        );

        add(
                header,
                BorderLayout.NORTH
        );

        // ======================================
        // TABLEAU
        // ======================================

        String[] colonnes = {
                "ID",
                "Matricule",
                "Nom",
                "Prénom",
                "Date naissance",
                "Sexe",
                "Email",
                "Téléphone",
                "Adresse"
        };

        tableModel =
                new DefaultTableModel(
                        colonnes,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };

        table =
                new JTable(tableModel);

        table.setRowHeight(40);

        table.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        table.getTableHeader().setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        table.getTableHeader().setBackground(
                Color.WHITE
        );

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(
                        0, 30, 0, 30
                )
        );

        add(
                scrollPane,
                BorderLayout.CENTER
        );

        // ======================================
        // BAS
        // ======================================

        JPanel bottom =
                new JPanel(
                        new BorderLayout()
                );

        bottom.setBackground(
                new Color(248, 250, 252)
        );

        bottom.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 30, 20, 30
                )
        );

        // Recherche

        JPanel recherchePanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                8,
                                0
                        )
                );

        recherchePanel.setOpaque(false);

        JLabel rechercheLabel =
                new JLabel("Recherche :");

        rechercheField =
                new JTextField(20);

        JButton rechercherButton =
                createButton(
                        "Rechercher",
                        Color.WHITE
                );

        rechercherButton.setForeground(
                Color.BLACK
        );

        JButton actualiserButton =
                createButton(
                        "Actualiser",
                        Color.WHITE
                );

        actualiserButton.setForeground(
                Color.BLACK
        );

        recherchePanel.add(
                rechercheLabel
        );

        recherchePanel.add(
                rechercheField
        );

        recherchePanel.add(
                rechercherButton
        );

        recherchePanel.add(
                actualiserButton
        );

        bottom.add(
                recherchePanel,
                BorderLayout.WEST
        );

        // ======================================
        // MODIFIER / SUPPRIMER
        // ======================================

        JPanel actions =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                0
                        )
                );

        actions.setOpaque(false);

        modifierButton =
                createButton(
                        "Modifier",
                        GREEN
                );

        supprimerButton =
                createButton(
                        "Supprimer",
                        RED
                );

        modifierButton.addActionListener(
                e -> modifierEtudiant()
        );

        supprimerButton.addActionListener(
                e -> supprimerEtudiant()
        );

        actions.add(
                modifierButton
        );

        actions.add(
                supprimerButton
        );

        bottom.add(
                actions,
                BorderLayout.EAST
        );

        add(
                bottom,
                BorderLayout.SOUTH
        );

        // ======================================
        // RECHERCHE
        // ======================================

        rechercherButton.addActionListener(
                e -> rechercher()
        );

        actualiserButton.addActionListener(
                e -> chargerEtudiants()
        );
    }

    // ==========================================
    // CHARGER ETUDIANTS
    // ==========================================

    public void chargerEtudiants() {

        tableModel.setRowCount(0);

        List<Etudiant> liste =
                dao.getAll();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd/MM/yyyy"
                );

        for (Etudiant e : liste) {

            String date = "";

            if (e.getDateNaissance() != null) {

                date =
                        e.getDateNaissance()
                                .format(formatter);
            }

            tableModel.addRow(
                    new Object[]{
                            e.getId(),
                            e.getMatricule(),
                            e.getNom(),
                            e.getPrenom(),
                            date,
                            e.getSexe(),
                            e.getEmail(),
                            e.getTelephone(),
                            e.getAdresse()
                    }
            );
        }
    }

    // ==========================================
    // AJOUTER
    // ==========================================

    private void ouvrirAjoutModal() {

        JDialog dialog =
                new JDialog(
                        SwingUtilities.getWindowAncestor(this),
                        "Ajouter un étudiant",
                        Dialog.ModalityType.APPLICATION_MODAL
                );

        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(this);

        JPanel panel =
                creerFormulaire(
                        dialog,
                        null
                );

        dialog.setContentPane(panel);

        dialog.setVisible(true);
    }

    // ==========================================
    // MODIFIER
    // ==========================================

    private void modifierEtudiant() {

        int ligne =
                table.getSelectedRow();

        // Aucun étudiant sélectionné

        if (ligne == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Veuillez sélectionner un étudiant.",
                    "Modification",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // ======================================
        // RECUPERATION ID
        // ======================================

        int id =
                Integer.parseInt(
                        tableModel
                                .getValueAt(
                                        ligne,
                                        0
                                )
                                .toString()
                );

        // ======================================
        // RECUPERATION DONNEES
        // ======================================

        String matricule =
                tableModel
                        .getValueAt(ligne, 1)
                        .toString();

        String nom =
                tableModel
                        .getValueAt(ligne, 2)
                        .toString();

        String prenom =
                tableModel
                        .getValueAt(ligne, 3)
                        .toString();

        String date =
                tableModel
                        .getValueAt(ligne, 4)
                        .toString();

        String sexe =
                tableModel
                        .getValueAt(ligne, 5)
                        .toString();

        String email =
                tableModel
                        .getValueAt(ligne, 6)
                        .toString();

        String telephone =
                tableModel
                        .getValueAt(ligne, 7)
                        .toString();

        String adresse =
                tableModel
                        .getValueAt(ligne, 8)
                        .toString();

        // ======================================
        // CREATION ETUDIANT
        // ======================================

        Etudiant e = new Etudiant();

        e.setId(id);
        e.setMatricule(matricule);
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setSexe(sexe);
        e.setEmail(email);
        e.setTelephone(telephone);
        e.setAdresse(adresse);

        try {

            if (!date.isEmpty()) {

                DateTimeFormatter formatter =
                        DateTimeFormatter.ofPattern(
                                "dd/MM/yyyy"
                        );

                e.setDateNaissance(
                        LocalDate.parse(
                                date,
                                formatter
                        )
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Date de naissance invalide.",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // ======================================
        // OUVRIR MODALE
        // ======================================

        JDialog dialog =
                new JDialog(
                        SwingUtilities.getWindowAncestor(this),
                        "Modifier l'étudiant",
                        Dialog.ModalityType.APPLICATION_MODAL
                );

        dialog.setSize(500, 600);

        dialog.setLocationRelativeTo(this);

        JPanel panel =
                creerFormulaire(
                        dialog,
                        e
                );

        dialog.setContentPane(panel);

        dialog.setVisible(true);
    }

    // ==========================================
    // FORMULAIRE MODAL
    // ==========================================

    private JPanel creerFormulaire(
            JDialog dialog,
            Etudiant etudiant) {

        JPanel principal =
                new JPanel(
                        new BorderLayout()
                );

        principal.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 25, 20, 25
                )
        );

        // ======================================
        // TITRE
        // ======================================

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
                        22
                )
        );

        principal.add(
                titre,
                BorderLayout.NORTH
        );

        // ======================================
        // FORMULAIRE
        // ======================================

        JPanel form =
                new JPanel(
                        new GridLayout(
                                9,
                                2,
                                10,
                                10
                        )
                );

        JTextField matricule =
                new JTextField();

        JTextField nom =
                new JTextField();

        JTextField prenom =
                new JTextField();

        JTextField date =
                new JTextField();

        JComboBox<String> sexe =
                new JComboBox<>(
                        new String[]{
                                "Homme",
                                "Femme"
                        }
                );

        JTextField email =
                new JTextField();

        JTextField telephone =
                new JTextField();

        JTextField adresse =
                new JTextField();

        // ======================================
        // REMPLIR SI MODIFICATION
        // ======================================

        if (etudiant != null) {

            matricule.setText(
                    etudiant.getMatricule()
            );

            nom.setText(
                    etudiant.getNom()
            );

            prenom.setText(
                    etudiant.getPrenom()
            );

            if (etudiant.getDateNaissance() != null) {

                DateTimeFormatter formatter =
                        DateTimeFormatter.ofPattern(
                                "dd/MM/yyyy"
                        );

                date.setText(
                        etudiant
                                .getDateNaissance()
                                .format(formatter)
                );
            }

            sexe.setSelectedItem(
                    etudiant.getSexe()
            );

            email.setText(
                    etudiant.getEmail()
            );

            telephone.setText(
                    etudiant.getTelephone()
            );

            adresse.setText(
                    etudiant.getAdresse()
            );
        }

        form.add(
                new JLabel("Matricule")
        );

        form.add(matricule);

        form.add(
                new JLabel("Nom")
        );

        form.add(nom);

        form.add(
                new JLabel("Prénom")
        );

        form.add(prenom);

        form.add(
                new JLabel("Date naissance")
        );

        form.add(date);

        form.add(
                new JLabel("Sexe")
        );

        form.add(sexe);

        form.add(
                new JLabel("Email")
        );

        form.add(email);

        form.add(
                new JLabel("Téléphone")
        );

        form.add(telephone);

        form.add(
                new JLabel("Adresse")
        );

        form.add(adresse);

        // dernière ligne vide
        form.add(new JLabel());
        form.add(new JLabel());

        principal.add(
                form,
                BorderLayout.CENTER
        );

        // ======================================
        // BOUTONS
        // ======================================

        JPanel boutons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        JButton annuler =
                createButton(
                        "Annuler",
                        Color.WHITE
                );

        annuler.setForeground(
                Color.BLACK
        );

        JButton enregistrer =
                createButton(
                        etudiant == null
                                ? "Ajouter"
                                : "Enregistrer",
                        BLUE
                );

        annuler.addActionListener(
                e -> dialog.dispose()
        );

        enregistrer.addActionListener(
                e -> {

                    try {

                        if (matricule.getText().trim().isEmpty()
                                || nom.getText().trim().isEmpty()
                                || prenom.getText().trim().isEmpty()
                                || date.getText().trim().isEmpty()) {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Veuillez remplir les champs obligatoires.",
                                    "Erreur",
                                    JOptionPane.WARNING_MESSAGE
                            );

                            return;
                        }

                        DateTimeFormatter formatter =
                                DateTimeFormatter.ofPattern(
                                        "dd/MM/yyyy"
                                );

                        LocalDate dateNaissance =
                                LocalDate.parse(
                                        date.getText().trim(),
                                        formatter
                                );

                        Etudiant nouveau =
                                new Etudiant();

                        if (etudiant != null) {
                            nouveau.setId(
                                    etudiant.getId()
                            );
                        }

                        nouveau.setMatricule(
                                matricule.getText().trim()
                        );

                        nouveau.setNom(
                                nom.getText().trim()
                        );

                        nouveau.setPrenom(
                                prenom.getText().trim()
                        );

                        nouveau.setDateNaissance(
                                dateNaissance
                        );

                        nouveau.setSexe(
                                sexe.getSelectedItem()
                                        .toString()
                        );

                        nouveau.setEmail(
                                email.getText().trim()
                        );

                        nouveau.setTelephone(
                                telephone.getText().trim()
                        );

                        nouveau.setAdresse(
                                adresse.getText().trim()
                        );

                        boolean resultat;

                        // ==================================
                        // MODIFICATION
                        // ==================================

                        if (etudiant != null) {

                            resultat =
                                    dao.modifier(
                                            nouveau
                                    );

                            if (resultat) {

                                JOptionPane.showMessageDialog(
                                        dialog,
                                        "Étudiant modifié avec succès.",
                                        "Succès",
                                        JOptionPane.INFORMATION_MESSAGE
                                );

                            }

                        }

                        // ==================================
                        // AJOUT
                        // ==================================

                        else {

                            resultat =
                                    dao.ajouter(
                                            nouveau
                                    );

                            if (resultat) {

                                JOptionPane.showMessageDialog(
                                        dialog,
                                        "Étudiant ajouté avec succès.",
                                        "Succès",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                            }
                        }

                        if (resultat) {

                            dialog.dispose();

                            chargerEtudiants();

                        } else {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Opération impossible.",
                                    "Erreur",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }

                    } catch (DateTimeParseException ex) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Format de date incorrect.\n"
                                + "Utilisez : jj/MM/aaaa",
                                "Erreur",
                                JOptionPane.ERROR_MESSAGE
                        );

                    } catch (Exception ex) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Erreur : "
                                + ex.getMessage(),
                                "Erreur",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
        );

        boutons.add(annuler);
        boutons.add(enregistrer);

        principal.add(
                boutons,
                BorderLayout.SOUTH
        );

        return principal;
    }

    // ==========================================
    // SUPPRIMER
    // ==========================================

    private void supprimerEtudiant() {

        int ligne =
                table.getSelectedRow();

        if (ligne == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Veuillez sélectionner un étudiant.",
                    "Suppression",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int id =
                Integer.parseInt(
                        tableModel
                                .getValueAt(ligne, 0)
                                .toString()
                );

        int confirmation =
                JOptionPane.showConfirmDialog(
                        this,
                        "Voulez-vous vraiment supprimer cet étudiant ?",
                        "Confirmation",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

        if (confirmation ==
                JOptionPane.YES_OPTION) {

            if (dao.supprimer(id)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Étudiant supprimé avec succès."
                );

                chargerEtudiants();
            }
        }
    }

    // ==========================================
    // RECHERCHE
    // ==========================================

    private void rechercher() {

        String recherche =
                rechercheField
                        .getText()
                        .trim()
                        .toLowerCase();

        if (recherche.isEmpty()) {

            chargerEtudiants();

            return;
        }

        for (int i =
                tableModel.getRowCount() - 1;
             i >= 0;
             i--) {

            boolean trouve = false;

            for (int j = 0;
                 j < tableModel.getColumnCount();
                 j++) {

                Object valeur =
                        tableModel.getValueAt(
                                i,
                                j
                        );

                if (valeur != null &&
                        valeur.toString()
                                .toLowerCase()
                                .contains(recherche)) {

                    trouve = true;
                    break;
                }
            }

            if (!trouve) {

                tableModel.removeRow(i);
            }
        }
    }

    // ==========================================
    // BOUTON
    // ==========================================

    private JButton createButton(
            String texte,
            Color couleur) {

        JButton button =
                new JButton(texte);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setBackground(
                couleur
        );

        button.setForeground(
                Color.WHITE
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        button.setPreferredSize(
                new Dimension(
                        150,
                        40
                )
        );

        return button;
    }
}