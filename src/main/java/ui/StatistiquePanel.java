package ui;

import config.DatabaseConnection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StatistiquePanel extends JPanel {

    private final Color BACKGROUND =
            new Color(248, 250, 252);

    private final Color BLUE =
            new Color(37, 99, 235);

    private final Color GREEN =
            new Color(22, 163, 74);

    private final Color PURPLE =
            new Color(124, 58, 237);

    private final Color ORANGE =
            new Color(234, 88, 12);

    private JLabel totalLabel;
    private JLabel hommeLabel;
    private JLabel femmeLabel;

    public StatistiquePanel() {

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

        JPanel content =
                new JPanel(
                        new BorderLayout()
                );

        content.setBackground(
                BACKGROUND
        );

        content.setBorder(
                new EmptyBorder(
                        30,
                        30,
                        30,
                        30
                )
        );

        JLabel titre =
                new JLabel(
                        "Statistiques"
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

        content.add(
                titre,
                BorderLayout.NORTH
        );

        JPanel cards =
                new JPanel(
                        new GridLayout(
                                2,
                                2,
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

        totalLabel =
                createValueLabel();

        hommeLabel =
                createValueLabel();

        femmeLabel =
                createValueLabel();

        cards.add(
                createCard(
                        "Nombre total",
                        totalLabel,
                        BLUE
                )
        );

        cards.add(
                createCard(
                        "Hommes",
                        hommeLabel,
                        GREEN
                )
        );

        cards.add(
                createCard(
                        "Femmes",
                        femmeLabel,
                        PURPLE
                )
        );

        cards.add(
                createCard(
                        "Base de données",
                        createDatabaseLabel(),
                        ORANGE
                )
        );

        content.add(
                cards,
                BorderLayout.CENTER
        );

        add(content);
    }

    private JLabel createDatabaseLabel() {

        JLabel label =
                new JLabel(
                        "MySQL"
                );

        label.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        label.setForeground(
                ORANGE
        );

        return label;
    }

    private JLabel createValueLabel() {

        JLabel label =
                new JLabel(
                        "0"
                );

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
                new JLabel(
                        titre
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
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

    public void chargerStatistiques() {

        String sql =
                "SELECT " +
                "COUNT(*) AS total, " +
                "SUM(CASE WHEN sexe='Homme' THEN 1 ELSE 0 END) AS hommes, " +
                "SUM(CASE WHEN sexe='Femme' THEN 1 ELSE 0 END) AS femmes " +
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

                totalLabel.setText(
                        String.valueOf(
                                rs.getInt("total")
                        )
                );

                hommeLabel.setText(
                        String.valueOf(
                                rs.getInt("hommes")
                        )
                );

                femmeLabel.setText(
                        String.valueOf(
                                rs.getInt("femmes")
                        )
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            totalLabel.setText("0");
            hommeLabel.setText("0");
            femmeLabel.setText("0");
        }
    }
}