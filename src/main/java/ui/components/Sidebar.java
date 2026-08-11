package ui.components;

import javax.swing.*;
import java.awt.*;

public class Sidebar extends JPanel {

    // =========================================================
    // LISTENER
    // =========================================================

    public interface SidebarListener {

        void dashboardClicked();

        void etudiantsClicked();

        void statistiquesClicked();

        void quitterClicked();
    }

    private final SidebarListener listener;

    // =========================================================
    // COULEURS
    // =========================================================

    private final Color SIDEBAR_COLOR =
            new Color(15, 23, 42);

    private final Color BUTTON_COLOR =
            new Color(15, 23, 42);

    private final Color ACTIVE_COLOR =
            new Color(37, 99, 235);

    private final Color QUIT_COLOR =
            new Color(220, 38, 38);

    // =========================================================
    // BOUTONS
    // =========================================================

    private JButton dashboardButton;
    private JButton etudiantsButton;
    private JButton statistiquesButton;

    // =========================================================
    // CONSTRUCTEUR
    // =========================================================

    public Sidebar(
            SidebarListener listener) {

        this.listener = listener;

        setPreferredSize(
                new Dimension(
                        230,
                        0
                )
        );

        setLayout(
                new BorderLayout()
        );

        setBackground(
                SIDEBAR_COLOR
        );

        init();
    }

    // =========================================================
    // INITIALISATION
    // =========================================================

    private void init() {

        // =====================================================
        // HEADER
        // =====================================================

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                SIDEBAR_COLOR
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        25,
                        10,
                        25,
                        10
                )
        );

        JLabel logo =
                new JLabel(
                        "ETUDIANT",
                        SwingConstants.CENTER
                );

        logo.setForeground(
                Color.WHITE
        );

        logo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        header.add(
                logo,
                BorderLayout.CENTER
        );

        add(
                header,
                BorderLayout.NORTH
        );

        // =====================================================
        // MENU
        // =====================================================

        JPanel menu =
                new JPanel();

        menu.setLayout(
                new BoxLayout(
                        menu,
                        BoxLayout.Y_AXIS
                )
        );

        menu.setBackground(
                SIDEBAR_COLOR
        );

        menu.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        5,
                        10,
                        5
                )
        );

        // =====================================================
        // DASHBOARD
        // =====================================================

        dashboardButton =
                createButton(
                        "Dashboard"
                );

        dashboardButton.setBackground(
                ACTIVE_COLOR
        );

        dashboardButton.addActionListener(
                e -> {

                    setActiveButton(
                            dashboardButton
                    );

                    if (listener != null) {

                        listener.dashboardClicked();
                    }
                }
        );

        // =====================================================
        // ETUDIANTS
        // =====================================================

        etudiantsButton =
                createButton(
                        "Etudiants"
                );

        etudiantsButton.addActionListener(
                e -> {

                    setActiveButton(
                            etudiantsButton
                    );

                    if (listener != null) {

                        listener.etudiantsClicked();
                    }
                }
        );

        // =====================================================
        // STATISTIQUES
        // =====================================================

        statistiquesButton =
                createButton(
                        "Statistiques"
                );

        statistiquesButton.addActionListener(
                e -> {

                    setActiveButton(
                            statistiquesButton
                    );

                    if (listener != null) {

                        listener.statistiquesClicked();
                    }
                }
        );

        menu.add(
                dashboardButton
        );

        menu.add(
                Box.createVerticalStrut(5)
        );

        menu.add(
                etudiantsButton
        );

        menu.add(
                Box.createVerticalStrut(5)
        );

        menu.add(
                statistiquesButton
        );

        add(
                menu,
                BorderLayout.CENTER
        );

        // =====================================================
        // QUITTER
        // =====================================================

        JButton quitter =
                createButton(
                        "Quitter"
                );

        quitter.setBackground(
                QUIT_COLOR
        );

        quitter.addActionListener(
                e -> {

                    if (listener != null) {

                        listener.quitterClicked();
                    }
                }
        );

        JPanel bottom =
                new JPanel(
                        new BorderLayout()
                );

        bottom.setBackground(
                SIDEBAR_COLOR
        );

        bottom.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        10,
                        20,
                        10
                )
        );

        bottom.add(
                quitter,
                BorderLayout.CENTER
        );

        add(
                bottom,
                BorderLayout.SOUTH
        );
    }

    // =========================================================
    // CREER BOUTON
    // =========================================================

    private JButton createButton(
            String text) {

        JButton button =
                new JButton(
                        text
                );

        button.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        55
                )
        );

        button.setPreferredSize(
                new Dimension(
                        220,
                        55
                )
        );

        button.setMinimumSize(
                new Dimension(
                        220,
                        55
                )
        );

        button.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        button.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        button.setForeground(
                Color.WHITE
        );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        button.setBackground(
                BUTTON_COLOR
        );

        button.setOpaque(true);

        button.setContentAreaFilled(true);

        button.setBorderPainted(false);

        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        20,
                        10,
                        10
                )
        );

        return button;
    }

    // =========================================================
    // BOUTON ACTIF
    // =========================================================

    private void setActiveButton(
            JButton activeButton) {

        dashboardButton.setBackground(
                BUTTON_COLOR
        );

        etudiantsButton.setBackground(
                BUTTON_COLOR
        );

        statistiquesButton.setBackground(
                BUTTON_COLOR
        );

        activeButton.setBackground(
                ACTIVE_COLOR
        );

        dashboardButton.setForeground(
                Color.WHITE
        );

        etudiantsButton.setForeground(
                Color.WHITE
        );

        statistiquesButton.setForeground(
                Color.WHITE
        );
    }
}