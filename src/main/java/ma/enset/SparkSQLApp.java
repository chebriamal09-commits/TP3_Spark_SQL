package ma.enset;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

public class SparkSQLApp {

    public static void main(String[] args) {

        SparkSession spark = SparkSession.builder()
                .appName("Spark SQL TP3")
                .master("local[*]")
                .getOrCreate();

        Dataset<Row> df = spark.read()
                .option("header", true)
                .option("inferSchema", true)
                .csv("rentals.csv");

        System.out.println("===== Schéma =====");
        df.printSchema();

        System.out.println("===== Les 10 premières lignes =====");
        df.show(10);

        System.out.println("===== Nombre total de locations =====");
        System.out.println(df.count());

        df.createOrReplaceTempView("rentals");

        System.out.println("===== Prix moyen =====");
        spark.sql(
                "SELECT AVG(price) AS prix_moyen FROM rentals"
        ).show();

        System.out.println("===== Nombre de locations par genre =====");
        spark.sql(
                "SELECT gender, COUNT(*) AS total FROM rentals GROUP BY gender"
        ).show();

        System.out.println("===== Durée moyenne =====");
        spark.sql(
                "SELECT AVG(duration_minutes) AS duree_moyenne FROM rentals"
        ).show();

        System.out.println("===== Top 5 locations les plus chères =====");
        spark.sql(
                "SELECT rental_id,user_id,price FROM rentals ORDER BY price DESC LIMIT 5"
        ).show();

        System.out.println("===== Nombre de départs par station =====");
        spark.sql(
                "SELECT start_station, COUNT(*) AS total FROM rentals GROUP BY start_station ORDER BY total DESC"
        ).show();

        spark.stop();
    }
}