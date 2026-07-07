# TP3 - Spark SQL

## Réalisé par

**Amal Chebri**

Master IIBDCC  
ENSET Mohammedia  
Année universitaire : 2025-2026

---

# Objectif

Ce TP a pour objectif de découvrir Apache Spark SQL en utilisant Java et Maven afin d'effectuer des opérations d'analyse sur un fichier CSV contenant des données de locations.

---

# Technologies utilisées

- Java 17
- Apache Spark SQL
- Maven
- IntelliJ IDEA
- OpenJDK
- CSV

---

# Structure du projet

```
TP3_Spark_SQL
│
├── pom.xml
├── rentals.csv
├── README.md
└── src
    └── main
        └── java
            └── ma
                └── enset
                    └── SparkSQLApp.java
```

---

# Fonctionnalités

L'application réalise les traitements suivants :

- Lecture du fichier CSV
- Affichage du schéma des données
- Affichage des premières lignes
- Comptage du nombre total de locations
- Calcul du prix moyen
- Calcul de la durée moyenne
- Nombre de locations par genre
- Top 5 des locations les plus chères
- Nombre de départs par station

---

# Compilation

```bash
mvn clean compile
```

---

# Exécution

Sous Windows :

```powershell
$env:MAVEN_OPTS="--add-opens=java.base/sun.nio.ch=ALL-UNNAMED"
mvn exec:java "-Dexec.mainClass=ma.enset.SparkSQLApp"
```

---

# Résultats obtenus

Le programme affiche :

- Le schéma des données
- Les dix premières lignes
- Le nombre total des locations
- Le prix moyen
- La durée moyenne
- Les statistiques par genre
- Les stations les plus utilisées

---

# Auteur

Amal Chebri

Master IIBDCC

ENSET Mohammedia
