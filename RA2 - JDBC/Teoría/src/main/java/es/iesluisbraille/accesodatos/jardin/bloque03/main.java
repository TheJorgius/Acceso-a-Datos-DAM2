package es.iesluisbraille.accesodatos.jardin.bloque03;

import java.sql.*;

public class main {
    public static void main(String[] args){
        String url= "jdbc:sqlite:botanico.sqlite";
        try (Connection conexion = DriverManager.getConnection(url)){
            System.out.println("Consulta 1: Árboles con más de 20 años.");
            String query1 = "SELECT id,nombre,especie,edad FROM arbol WHERE edad >= 20 LIMIT 10;";
            Statement sentencia = conexion.createStatement();
            ResultSet resultados = sentencia.executeQuery(query1);

            ResultSetMetaData metadata = resultados.getMetaData();


            System.out.printf("\t%s\t|\t%s\t\t|\t%s\t|\t%s|\n",
                    metadata.getColumnLabel(1),
                    metadata.getColumnLabel(2),
                    metadata.getColumnLabel(3),
                    metadata.getColumnLabel(4)
            );

            while(resultados.next()){
                System.out.printf("|\t%d\t|\t%s\t|\t%s\t|\t%d\t|",
                        resultados.getInt("id"),
                        resultados.getString("nombre"),
                        resultados.getString("especie"),
                        resultados.getInt("edad"));

                System.out.println();

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
