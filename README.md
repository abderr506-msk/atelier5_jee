# Atelier 5 — Gestion des absences

Application web Spring Boot MVC pour gérer les étudiants et leurs absences dans une école maternelle. L’interface est réalisée avec Thymeleaf et les données sont stockées dans PostgreSQL.




## Lancer le projet

1. Démarrer Docker Desktop.
2. Ouvrir un terminal dans le dossier qui contient `compose.yaml`.
3. Exécuter :

   ```bash
   docker compose up --build -d
   ```

4. Attendre que Spring Boot termine son démarrage, puis ouvrir [http://localhost:8080](http://localhost:8080).

Si le port `8080` est déjà utilisé, lancer le projet sur le port `8081` depuis PowerShell :

```powershell
$env:APP_PORT = "8081"
docker compose up -d
```

Ouvrir ensuite [http://127.0.0.1:8081/login](http://127.0.0.1:8081/login).

## Comptes de démonstration

| Identifiant | Mot de passe | Rôle | Droits |
| --- | --- | --- | --- |
| `admin` | `admin123` | `ADMIN` | Consulter, ajouter, modifier et supprimer les étudiants et les absences. |
| `prof` | `prof123` | `ENSEIGNANT` | Consulter les étudiants, puis consulter, ajouter et modifier les absences. |

Les deux comptes utilisent la même page de connexion. Pour tester le parcours complet, ajouter d’abord un étudiant, puis enregistrer une absence. Pour supprimer un étudiant, il faut d’abord supprimer ses absences.
## captures d'écran des interfaces de l'application
# espace admin :
- peut faire toutes les transactions
![page d'accueil](docs/img.png)
![page d'accueil](docs/img_1.png)
![page d'accueil](docs/img_2.png)
![page d'accueil](docs/img_3.png)
# espace prof :
- ne peut pas supprimer
![page d'accueil](docs/img_4.png)
![page d'accueil](docs/img_5.png)

## Diagramme de classes

```mermaid
classDiagram
    class Etudiant {
        Long id
        String nom
        String prenom
        String classe
    }

    class Absence {
        Long id
        LocalDate date
        String motif
    }

    Etudiant "1" <-- "0..*" Absence : etudiant
```

Chaque absence est liée à un étudiant. Un étudiant peut avoir zéro, une ou plusieurs absences.

## Étapes de l’atelier

| Étape | Réalisation |
| --- | --- |
| 1. Diagramme de classes | Modélisation des étudiants et de leurs absences. |
| 2. Entités JPA | Classes `Etudiant` et `Absence`, avec une relation `@ManyToOne`. |
| 3. Repositories | Accès aux données avec Spring Data JPA et `JpaRepository`. |
| 4. Services | Interfaces et implémentations avec injection des repositories par constructeur. |
| 5. Contrôleurs MVC | Gestion des listes, des formulaires et des actions avec Spring Web. |
| 6. Sécurité | Connexion par formulaire avec Spring Security et gestion des rôles `ADMIN` et `ENSEIGNANT`. |
| 7. Interfaces CRUD | Écrans Thymeleaf pour la gestion des étudiants et des absences. |

## Arrêter le projet

```bash
docker compose down
```

Les données restent dans le volume PostgreSQL `postgres-data`.

## Auteur

**Abderrahmane Maski**

- mon principale compte github: [GitHub](https://github.com/abdo-maski04)
- mon compte linkedIn: [LinkedIn](https://www.linkedin.com/in/abderrahmane-maski-4a46262b9/)