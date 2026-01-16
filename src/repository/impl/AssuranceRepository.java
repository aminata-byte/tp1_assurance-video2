package repository.impl;

import entity.Assurance;
import repository.Database;
import repository.InterfaceAssurance;
import repository.InterfaceCrud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//vu qu'on a un interface on implements on est
// obliger d'implementer l'ensemble des methodes qu'on a creer sur interfaceassurance
public class AssuranceRepository implements InterfaceCrud<Assurance> {


    //=====================pour avoir acces a la connection
    private Connection connection;
    //===constructeur=========================
    public AssuranceRepository(){
        this.connection=new Database().getConnection();
    }
    //=========fin=================================



    //========================get all=======================================================
    @Override
    public List<Assurance> getAll() {
        List<Assurance> assurances=new ArrayList<>();
        String sql="SELECT * FROM assurance";
        try {
            PreparedStatement pstmt= this.connection.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()){
                assurances.add(castAsuarance(rs));

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        //pour les requete preparer

        return assurances;
    }
    //============================fin=================================================




    //======================== insertion =======================================
    @Override
    public void insert(Assurance assurance) {

        //========= requête SQL d'insertion =========================
        String sql = "INSERT INTO assurance(\"numeroContrat\", \"nomClient\", \"montantCotisation\") VALUES (?, ?, ?)";

        try {
            //========= préparation de la requête ===================
            PreparedStatement statement = this.connection.prepareStatement(sql);

            //========= récupération colonne par colonne =============
            statement.setString(1, assurance.getNumeroContrat());
            statement.setString(2, assurance.getNomClient());
            statement.setDouble(3, assurance.getMontantCotisation());

            //========= exécution de la requête ======================
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
//======================== fin insertion ===================================






    //=============================supression================================================
    @Override
    public void delete(int id) {
        // Suppression d'une ligne par son ID
        String sql = "DELETE FROM assurance WHERE id = ?";
        try {
            PreparedStatement statement = this.connection.prepareStatement(sql);
            statement.setInt(1, id); // Passage du paramètre ID
            statement.executeUpdate();
            System.out.println("Suppression réussie de l'ID : " + id);
        } catch (SQLException e) {
            throw new RuntimeException(e); // Gestion d'erreur SQL
        }
    }
    //===========================================fin===================================






//=================================recuperation par id====================================
@Override
public Assurance get(int id) { // 1. Changez void en Assurance
    String sql = "SELECT * FROM assurance WHERE id = ?";
    try {
        PreparedStatement statement = this.connection.prepareStatement(sql);
        statement.setInt(1, id);
        ResultSet rs = statement.executeQuery();

        if (rs.next()) {
            // 2. Utilisez return pour renvoyer l'objet à votre Main
            return castAsuarance(rs);
        }
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
    // 3. Retournez null si l'ID n'existe pas en base
    return null;
}
    //====================================fin=============================================





    //===================================mettre a jour==================================
    @Override
    public void update(Assurance assurance) {
        // Correction des noms de colonnes selon votre pgAdmin
        String sql = "UPDATE assurance SET \"nomClient\" = ?, \"montantCotisation\" = ? WHERE id = ?";
        try {
            PreparedStatement statement = this.connection.prepareStatement(sql);
            statement.setString(1, assurance.getNomClient());
            statement.setDouble(2, assurance.getMontantCotisation());
            statement.setInt(3, assurance.getId());

            statement.executeUpdate();
            System.out.println("Mise à jour réussie pour l'ID : " + assurance.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    //================================fin================================



    //=== fonction pour eviter la repetition du code
    private Assurance castAsuarance(ResultSet rs) throws SQLException {
        return new Assurance(
                rs.getInt("id"),
                rs.getString("numeroContrat"),
                rs.getString("nomClient"),
                rs.getDouble("montantCotisation")
        );
    }

}
