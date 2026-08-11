package ui;

import dao.EtudiantDAO;
import model.Etudiant;
import ui.dialogs.EtudiantDialog;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class EtudiantPanel extends JPanel {

    private final Color BACKGROUND =
            new Color(248, 250, 252);

    private final Color BLUE =
            new Color(37, 99, 235);

    private final Color GREEN =
            new Color(22, 163, 74);

    private final Color RED =
            new Color(220, 38, 38);

    private JTable table;

    private DefaultTableModel model;

    private JTextField rechercheField;

    private JButton modifierButton;

    private JButton supprimerButton;

    private final EtudiantDAO dao =
            new EtudiantDAO();

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern(
                    "dd/MM/yyyy"
            );

    // =========================================================
    // CONSTRUCTEUR
    // =========================================================

    public EtudiantPanel() {

        setLayout(
                new BorderLayout()
        );

        setBackground(
                BACKGROUND
        );

        initUI();

        chargerEtudiants();
    }

    // =========================================================
    // INTERFACE
    // =========================================================

    private void initUI() {

        // =====================================================
        // HEADER
        // =====================================================

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                BACKGROUND
        );

        header.setBorder(
                new EmptyBorder(
                        25,
                        30,
                        15,
                        30
                )
        );

        JLabel titre =
                new JLabel(
                        "Gestion des étudiants"
                );

        titre.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        titre.setForeground(
                new Color(
                        15,
                        23,
                        42
                )
        );

        header.add(
                titre,
                BorderLayout.WEST
        );

        JButton ajouter =
                new JButton(
                        "+ Ajouter étudiant"
                );

        stylePrimaryButton(
                ajouter
        );

        ajouter.addActionListener(
                e -> ouvrirModalAjout()
        );

        header.add(
                ajouter,
                BorderLayout.EAST
        );

        add(
                header,
                BorderLayout.NORTH
        );

        // =====================================================
        // TABLE
        // =====================================================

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

        model =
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
                new JTable(model);

        table.setRowHeight(
                38
        );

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

        table.getTableHeader()
                .setBackground(
                        Color.WHITE
                );

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        table.setSelectionBackground(
                new Color(
                        219,
                        234,
                        254
                )
        );

        table.setSelectionForeground(
                Color.BLACK
        );

        // =====================================================
        // LARGEUR COLONNES
        // =====================================================

        table.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(50);

        table.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(100);

        table.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(120);

        table.getColumnModel()
                .getColumn(3)
                .setPreferredWidth(120);

        table.getColumnModel()
                .getColumn(4)
                .setPreferredWidth(110);

        table.getColumnModel()
                .getColumn(5)
                .setPreferredWidth(80);

        table.getColumnModel()
                .getColumn(6)
                .setPreferredWidth(180);

        table.getColumnModel()
                .getColumn(7)
                .setPreferredWidth(120);

        table.getColumnModel()
                .getColumn(8)
                .setPreferredWidth(180);

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        30,
                        0,
                        30
                )
        );

        add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =====================================================
        // BOTTOM
        // =====================================================

        JPanel bottom =
                new JPanel(
                        new BorderLayout()
                );

        bottom.setBackground(
                Color.WHITE
        );

        bottom.setBorder(
                new EmptyBorder(
                        10,
                        30,
                        10,
                        30
                )
        );

        // =====================================================
        // RECHERCHE
        // =====================================================

        JPanel recherchePanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                8,
                                5
                        )
                );

        recherchePanel.setBackground(
                Color.WHITE
        );

        JLabel rechercheLabel =
                new JLabel(
                        "Recherche :"
                );

        rechercheField =
                new JTextField(
                        20
                );

        JButton rechercher =
                new JButton(
                        "Rechercher"
                );

        JButton actualiser =
                new JButton(
                        "Actualiser"
                );

        recherchePanel.add(
                rechercheLabel
        );

        recherchePanel.add(
                rechercheField
        );

        recherchePanel.add(
                rechercher
        );

        recherchePanel.add(
                actualiser
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        JPanel actions =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                5
                        )
                );

        actions.setBackground(
                Color.WHITE
        );

        modifierButton =
                new JButton(
                        "Modifier"
                );

        supprimerButton =
                new JButton(
                        "Supprimer"
                );

        styleSuccessButton(
                modifierButton
        );

        styleDangerButton(
                supprimerButton
        );

        modifierButton.setEnabled(
                false
        );

        supprimerButton.setEnabled(
                false
        );

        actions.add(
                modifierButton
        );

        actions.add(
                supprimerButton
        );

        bottom.add(
                recherchePanel,
                BorderLayout.WEST
        );

        bottom.add(
                actions,
                BorderLayout.EAST
        );

        add(
                bottom,
                BorderLayout.SOUTH
        );

        // =====================================================
        // SELECTION
        // =====================================================

        table.getSelectionModel()
                .addListSelectionListener(
                        e -> {

                            boolean selected =
                                    table.getSelectedRow()
                                            != -1;

                            modifierButton
                                    .setEnabled(
                                            selected
                                    );

                            supprimerButton
                                    .setEnabled(
                                            selected
                                    );
                        }
                );

        // =====================================================
        // ACTIONS
        // =====================================================

        rechercher.addActionListener(
                e -> rechercherEtudiant()
        );

        actualiser.addActionListener(
                e -> {

                    rechercheField.setText("");

                    chargerEtudiants();
                }
        );

        rechercheField.addActionListener(
                e -> rechercherEtudiant()
        );

        modifierButton.addActionListener(
                e -> ouvrirModalModification()
        );

        supprimerButton.addActionListener(
                e -> supprimerEtudiant()
        );
    }

    // =========================================================
    // CHARGER
    // =========================================================

    public void chargerEtudiants() {

        model.setRowCount(0);

        List<Etudiant> liste =
                dao.getAll();

        for (Etudiant e : liste) {

            String date = "";

            if (e.getDateNaissance() != null) {

                date =
                        e.getDateNaissance()
                                .format(formatter);
            }

            model.addRow(
                    new Object[]{

                            e.getId(),

                            safe(
                                    e.getMatricule()
                            ),

                            safe(
                                    e.getNom()
                            ),

                            safe(
                                    e.getPrenom()
                            ),

                            date,

                            safe(
                                    e.getSexe()
                            ),

                            safe(
                                    e.getEmail()
                            ),

                            safe(
                                    e.getTelephone()
                            ),

                            safe(
                                    e.getAdresse()
                            )
                    }
            );
        }

        modifierButton.setEnabled(false);
        supprimerButton.setEnabled(false);
    }

    // =========================================================
    // AJOUT
    // =========================================================

    private void ouvrirModalAjout() {

        Window parent =
                SwingUtilities.getWindowAncestor(
                        this
                );

        EtudiantDialog dialog =
                new EtudiantDialog(
                        parent
                );

        dialog.setVisible(true);

        if (dialog.isSaved()) {

            chargerEtudiants();
        }
    }

    // =========================================================
    // MODIFICATION
    // =========================================================

    private void ouvrirModalModification() {

        int row =
                table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Veuillez sélectionner un étudiant.",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        int modelRow =
                table.convertRowIndexToModel(
                        row
                );

        int id =
                Integer.parseInt(
                        model.getValueAt(
                                modelRow,
                                0
                        ).toString()
                );

        Etudiant etudiant =
                trouverEtudiantParId(id);

        if (etudiant == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Étudiant introuvable.",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        Window parent =
                SwingUtilities.getWindowAncestor(
                        this
                );

        EtudiantDialog dialog =
                new EtudiantDialog(
                        parent,
                        etudiant
                );

        dialog.setVisible(true);

        if (dialog.isSaved()) {

            chargerEtudiants();
        }
    }

    // =========================================================
    // TROUVER PAR ID
    // =========================================================

    private Etudiant trouverEtudiantParId(
            int id) {

        List<Etudiant> liste =
                dao.getAll();

        for (Etudiant e : liste) {

            if (e.getId() == id) {

                return e;
            }
        }

        return null;
    }

    // =========================================================
    // SUPPRIMER
    // =========================================================

    private void supprimerEtudiant() {

        int row =
                table.getSelectedRow();

        if (row == -1) {
            return;
        }

        int modelRow =
                table.convertRowIndexToModel(
                        row
                );

        int id =
                Integer.parseInt(
                        model.getValueAt(
                                modelRow,
                                0
                        ).toString()
                );

        String nom =
                String.valueOf(
                        model.getValueAt(
                                modelRow,
                                2
                        )
                );

        int confirmation =
                JOptionPane.showConfirmDialog(
                        this,
                        "Voulez-vous supprimer l'étudiant "
                                + nom
                                + " ?",
                        "Confirmation",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

        if (
                confirmation !=
                        JOptionPane.YES_OPTION
        ) {
            return;
        }

        if (dao.supprimer(id)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Étudiant supprimé avec succès.",
                    "Succès",
                    JOptionPane.INFORMATION_MESSAGE
            );

            chargerEtudiants();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Impossible de supprimer l'étudiant.",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // RECHERCHE
    // =========================================================

    private void rechercherEtudiant() {

        String recherche =
                rechercheField
                        .getText()
                        .trim();

        if (recherche.isEmpty()) {

            chargerEtudiants();

            return;
        }

        model.setRowCount(0);

        List<Etudiant> liste =
                dao.rechercher(
                        recherche
                );

        for (Etudiant e : liste) {

            String date = "";

            if (e.getDateNaissance() != null) {

                date =
                        e.getDateNaissance()
                                .format(formatter);
            }

            model.addRow(
                    new Object[]{

                            e.getId(),
                            safe(e.getMatricule()),
                            safe(e.getNom()),
                            safe(e.getPrenom()),
                            date,
                            safe(e.getSexe()),
                            safe(e.getEmail()),
                            safe(e.getTelephone()),
                            safe(e.getAdresse())
                    }
            );
        }
    }

    // =========================================================
    // STYLES
    // =========================================================

    private void stylePrimaryButton(
            JButton button) {

        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setPreferredSize(
                new Dimension(
                        180,
                        42
                )
        );
    }

    private void styleSuccessButton(
            JButton button) {

        button.setBackground(GREEN);
        button.setForeground(Color.WHITE);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
    }

    private void styleDangerButton(
            JButton button) {

        button.setBackground(RED);
        button.setForeground(Color.WHITE);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
    }

    private String safe(String value) {

        return value == null
                ? ""
                : value;
    }
}