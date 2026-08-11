package ui;

import ui.components.Sidebar;

import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame
        implements Sidebar.SidebarListener {

    private JPanel contentPanel;

    private CardLayout cardLayout;

    private DashboardPanel dashboardPanel;

    private EtudiantPanel etudiantPanel;

    private StatistiquePanel statistiquePanel;

    // =========================================================
    // CONSTRUCTEUR
    // =========================================================

    public MenuFrame() {

        setTitle(
                "Gestion des étudiants"
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setSize(
                1450,
                850
        );

        setMinimumSize(
                new Dimension(
                        1100,
                        650
                )
        );

        setLocationRelativeTo(null);

        initUI();
    }

    // =========================================================
    // INTERFACE
    // =========================================================

    private void initUI() {

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout()
                );

        // =====================================================
        // SIDEBAR
        // =====================================================

        Sidebar sidebar =
                new Sidebar(this);

        mainPanel.add(
                sidebar,
                BorderLayout.WEST
        );

        // =====================================================
        // CARD LAYOUT
        // =====================================================

        cardLayout =
                new CardLayout();

        contentPanel =
                new JPanel(
                        cardLayout
                );

        contentPanel.setBackground(
                new Color(
                        248,
                        250,
                        252
                )
        );

        // =====================================================
        // PANELS
        // =====================================================

        dashboardPanel =
                new DashboardPanel();

        etudiantPanel =
                new EtudiantPanel();

        statistiquePanel =
                new StatistiquePanel();

        // =====================================================
        // AJOUT DES PANELS
        // =====================================================

        contentPanel.add(
                dashboardPanel,
                "DASHBOARD"
        );

        contentPanel.add(
                etudiantPanel,
                "ETUDIANTS"
        );

        contentPanel.add(
                statistiquePanel,
                "STATISTIQUES"
        );

        mainPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );

        setContentPane(
                mainPanel
        );

        // =====================================================
        // DASHBOARD PAR DEFAUT
        // =====================================================

        cardLayout.show(
                contentPanel,
                "DASHBOARD"
        );
    }

    // =========================================================
    // DASHBOARD
    // =========================================================

    @Override
    public void dashboardClicked() {

        dashboardPanel.chargerStatistiques();

        cardLayout.show(
                contentPanel,
                "DASHBOARD"
        );
    }

    // =========================================================
    // ETUDIANTS
    // =========================================================

    @Override
    public void etudiantsClicked() {

        etudiantPanel.chargerEtudiants();

        cardLayout.show(
                contentPanel,
                "ETUDIANTS"
        );
    }

    // =========================================================
    // STATISTIQUES
    // =========================================================

    @Override
    public void statistiquesClicked() {

        statistiquePanel.chargerStatistiques();

        cardLayout.show(
                contentPanel,
                "STATISTIQUES"
        );
    }

    // =========================================================
    // QUITTER
    // =========================================================

    @Override
    public void quitterClicked() {

        int choix =
                JOptionPane.showConfirmDialog(
                        this,
                        "Voulez-vous vraiment quitter ?",
                        "Quitter",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                choix ==
                        JOptionPane.YES_OPTION
        ) {

            dispose();

            System.exit(0);
        }
    }
}