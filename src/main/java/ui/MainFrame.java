package ui;

import ui.components.Sidebar;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame
        implements Sidebar.SidebarListener {

    private JPanel contentPanel;

    private DashboardPanel dashboardPanel;

    private EtudiantPanel etudiantPanel;

    public MainFrame() {

        setTitle(
                "Gestion des étudiants"
        );

        setSize(
                1200,
                700
        );

        setMinimumSize(
                new Dimension(
                        1000,
                        600
                )
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        init();
    }

    private void init() {

        setLayout(
                new BorderLayout()
        );

        // =========================
        // SIDEBAR FIXE
        // =========================

        Sidebar sidebar =
                new Sidebar(this);

        add(
                sidebar,
                BorderLayout.WEST
        );

        // =========================
        // CONTENU
        // =========================

        contentPanel =
                new JPanel(
                        new BorderLayout()
                );

        add(
                contentPanel,
                BorderLayout.CENTER
        );

        // =========================
        // PANELS
        // =========================

        dashboardPanel =
                new DashboardPanel();

        etudiantPanel =
                new EtudiantPanel(
                );

        afficherDashboard();
    }

    // =========================
    // DASHBOARD
    // =========================

    private void afficherDashboard() {

        contentPanel.removeAll();

        contentPanel.add(
                dashboardPanel,
                BorderLayout.CENTER
        );

        contentPanel.revalidate();

        contentPanel.repaint();

        dashboardPanel.chargerStatistiques();
    }

    // =========================
    // ETUDIANTS
    // =========================

    private void afficherEtudiants() {

        contentPanel.removeAll();

        contentPanel.add(
                etudiantPanel,
                BorderLayout.CENTER
        );

        contentPanel.revalidate();

        contentPanel.repaint();

    }

    // =========================
    // STATISTIQUES
    // =========================

    private void afficherStatistiques() {

        contentPanel.removeAll();

        contentPanel.add(
                new StatistiquePanel(),
                BorderLayout.CENTER
        );

        contentPanel.revalidate();

        contentPanel.repaint();
    }

    // =========================
    // DASHBOARD UPDATE
    // =========================

    public void actualiserDashboard() {

        dashboardPanel.chargerStatistiques();
    }

    // =========================
    // SIDEBAR
    // =========================

    @Override
    public void dashboardClicked() {

        afficherDashboard();
    }

    @Override
    public void etudiantsClicked() {

        afficherEtudiants();
    }

    @Override
    public void statistiquesClicked() {

        afficherStatistiques();
    }

    @Override
    public void quitterClicked() {

        int choix =
                JOptionPane.showConfirmDialog(
                        this,
                        "Voulez-vous quitter l'application ?",
                        "Quitter",
                        JOptionPane.YES_NO_OPTION
                );

        if (choix ==
                JOptionPane.YES_OPTION) {

            System.exit(0);
        }
    }
}