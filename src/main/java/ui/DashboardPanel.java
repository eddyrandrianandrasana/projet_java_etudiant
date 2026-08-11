package ui;

import config.DatabaseConnection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardPanel extends JPanel {

    private final Color BACKGROUND =
            new Color(248, 250, 252);

    private final Color BLUE =
            new Color(37, 99, 235);

    private final Color GREEN =
            new Color(22, 163, 74);

    private final Color PURPLE =
            new Color(124, 58, 237);

    private JLabel totalEtudiants;
    private JLabel hommes;
    private JLabel femmes;

    public DashboardPanel() {

        setLayout(
                new BorderLayout()
        );

        setBackground(
                BACKGROUND
        );

        initUI();

        chargerStatistiques();
    }

    private void initUI() {

        JPanel main =
                new JPanel(
                        new BorderLayout()
                );

        main.setBackground(
                BACKGROUND
        );

        main.setBorder(
                new EmptyBorder(
                        30,
                        30,
                        30,
                        30
                )
        );

        JLabel titre =
                new JLabel(
                        "Dashboard"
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

        main.add(
                titre,
                BorderLayout.NORTH
        );

        JPanel cards =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                20,
                                20
                        )
                );

        cards.setBackground(
                BACKGROUND
        );

        cards.setBorder(
                new EmptyBorder(
                        30,
                        0,
                        0,
                        0
                )
        );

        totalEtudiants =
                createValueLabel();

        hommes =
                createValueLabel();

        femmes =
                createValueLabel();

        cards.add(
                createCard(
                        "Total étudiants",
                        totalEtudiants,
                        BLUE
                )
        );

        cards.add(
                createCard(
                        "Hommes",
                        hommes,
                        GREEN
                )
        );

        cards.add(
                createCard(
                        "Femmes",
                        femmes,
                        PURPLE
                )
        );

        main.add(
                cards,
                BorderLayout.CENTER
        );

        add(main);
    }

    private JPanel createCard(
            String titre,
            JLabel valeur,
            Color couleur) {

        JPanel card =
                new JPanel(
                        new BorderLayout()
                );

        card.setBackground(
                Color.WHITE
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        226,
                                        232,
                                        240
                                )
                        ),
                        new EmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );

        JLabel title =
                new JLabel(titre);

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        title.setForeground(
                new Color(
                        71,
                        85,
                        105
                )
        );

        valeur.setForeground(
                couleur
        );

        card.add(
                title,
                BorderLayout.NORTH
        );

        card.add(
                valeur,
                BorderLayout.CENTER
        );

        return card;
    }

    private JLabel createValueLabel() {

        JLabel label =
                new JLabel("0");

        label.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        40
                )
        );

        return label;
    }

    // =========================================================
    // STATISTIQUES
    // =========================================================

    public void chargerStatistiques() {

        String sql =
                "SELECT " +
                "COUNT(*) AS total, " +
                "SUM(CASE WHEN sexe = 'Homme' THEN 1 ELSE 0 END) AS hommes, " +
                "SUM(CASE WHEN sexe = 'Femme' THEN 1 ELSE 0 END) AS femmes " +
                "FROM etudiants";

        try (
                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            if (rs.next()) {

                totalEtudiants.setText(
                        String.valueOf(
                                rs.getInt("total")
                        )
                );

                hommes.setText(
                        String.valueOf(
                                rs.getInt("hommes")
                        )
                );

                femmes.setText(
                        String.valueOf(
                                rs.getInt("femmes")
                        )
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            totalEtudiants.setText("0");
            hommes.setText("0");
            femmes.setText("0");
        }
    }
}