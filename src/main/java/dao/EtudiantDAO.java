package dao;

import config.DatabaseConnection;
import model.Etudiant;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {

    // =========================================================
    // AJOUTER
    // =========================================================

    public boolean ajouter(Etudiant e) {

        String sql =
                "INSERT INTO etudiants " +
                "(matricule, nom, prenom, date_naissance, sexe, email, telephone, adresse) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, e.getMatricule());
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());

            setDateOrNull(
                    ps,
                    4,
                    e.getDateNaissance()
            );

            ps.setString(5, e.getSexe());
            ps.setString(6, e.getEmail());
            ps.setString(7, e.getTelephone());
            ps.setString(8, e.getAdresse());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {

            ex.printStackTrace();

            return false;
        }
    }

    // =========================================================
    // MODIFIER
    // =========================================================

    public boolean modifier(Etudiant e) {

        String sql =
                "UPDATE etudiants SET " +
                "matricule = ?, " +
                "nom = ?, " +
                "prenom = ?, " +
                "date_naissance = ?, " +
                "sexe = ?, " +
                "email = ?, " +
                "telephone = ?, " +
                "adresse = ? " +
                "WHERE id = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, e.getMatricule());
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());

            setDateOrNull(
                    ps,
                    4,
                    e.getDateNaissance()
            );

            ps.setString(5, e.getSexe());
            ps.setString(6, e.getEmail());
            ps.setString(7, e.getTelephone());
            ps.setString(8, e.getAdresse());
            ps.setInt(9, e.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {

            ex.printStackTrace();

            return false;
        }
    }

    // =========================================================
    // SUPPRIMER
    // =========================================================

    public boolean supprimer(int id) {

        String sql =
                "DELETE FROM etudiants WHERE id = ?";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {

            ex.printStackTrace();

            return false;
        }
    }

    // =========================================================
    // RECUPERER TOUS
    // =========================================================

    public List<Etudiant> getAll() {

        List<Etudiant> liste =
                new ArrayList<>();

        String sql =
                "SELECT id, matricule, nom, prenom, " +
                "date_naissance, sexe, email, telephone, adresse " +
                "FROM etudiants " +
                "ORDER BY id DESC";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                liste.add(
                        convertirResultat(rs)
                );
            }

        } catch (SQLException ex) {

            ex.printStackTrace();
        }

        return liste;
    }

    // =========================================================
    // RECHERCHER
    // =========================================================

    public List<Etudiant> rechercher(
            String recherche) {

        List<Etudiant> liste =
                new ArrayList<>();

        String sql =
                "SELECT id, matricule, nom, prenom, " +
                "date_naissance, sexe, email, telephone, adresse " +
                "FROM etudiants " +
                "WHERE matricule LIKE ? " +
                "OR nom LIKE ? " +
                "OR prenom LIKE ? " +
                "OR email LIKE ? " +
                "OR telephone LIKE ? " +
                "OR adresse LIKE ? " +
                "ORDER BY id DESC";

        try (
                Connection con =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            String value =
                    "%" + recherche.trim() + "%";

            for (int i = 1; i <= 6; i++) {
                ps.setString(i, value);
            }

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                while (rs.next()) {

                    liste.add(
                            convertirResultat(rs)
                    );
                }
            }

        } catch (SQLException ex) {

            ex.printStackTrace();
        }

        return liste;
    }

    // =========================================================
    // CONVERSION RESULTSET -> ETUDIANT
    // =========================================================

    private Etudiant convertirResultat(
            ResultSet rs)
            throws SQLException {

        Etudiant e =
                new Etudiant();

        e.setId(
                rs.getInt("id")
        );

        e.setMatricule(
                rs.getString("matricule")
        );

        e.setNom(
                rs.getString("nom")
        );

        e.setPrenom(
                rs.getString("prenom")
        );

        Date date =
                rs.getDate("date_naissance");

        if (date != null) {

            e.setDateNaissance(
                    date.toLocalDate()
            );
        }

        e.setSexe(
                rs.getString("sexe")
        );

        e.setEmail(
                rs.getString("email")
        );

        e.setTelephone(
                rs.getString("telephone")
        );

        e.setAdresse(
                rs.getString("adresse")
        );

        return e;
    }

    // =========================================================
    // DATE
    // =========================================================

    private void setDateOrNull(
            PreparedStatement ps,
            int index,
            java.time.LocalDate date)
            throws SQLException {

        if (date == null) {

            ps.setNull(
                    index,
                    Types.DATE
            );

        } else {

            ps.setDate(
                    index,
                    Date.valueOf(date)
            );
        }
    }
}