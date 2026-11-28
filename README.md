# SmartBudget — Application de Gestion de Budget Personnel

## Présentation
**SmartBudget** est une application mobile Android native développée en **Kotlin** et **Jetpack Compose**. Elle s'adresse aux particuliers et étudiants souhaitant gérer et suivre facilement leur budget mensuel. L'application intègre une gestion complète de l'authentification locale, un tableau de bord avec un design fixe et une liste de dépenses défilante, une répartition automatique selon la règle financière **50/30/20** avec barres de progression, ainsi qu'un **support multilingue (Français, Anglais, Arabe avec mode RTL)**.

## Environnement Technique
- **IDE** : Android Studio (Koala / Jellyfish / Ladybug ou supérieur)
- **Runtime / JDK** : Java 11 (ou supérieur)
- **SDK Cible** : Android 36 (minSdk : 25)
- **Framework UI** : Jetpack Compose avec Material 3
- **Navigation** : Jetpack Navigation 3 (`androidx.navigation3`)
- **Persistance** : SharedPreferences (Stockage local sécurisé et persistant pour les utilisateurs, le budget et les dépenses)

## Installation
1. Extraire l'archive ZIP du projet `SmartBudget2`.
2. Ouvrir **Android Studio**.
3. Sélectionner **File > Open** et choisir le dossier racine du projet (`SmartBudget2`).
4. Attendre la synchronisation Gradle (Gradle Sync) pour télécharger automatiquement les dépendances requises.

## Lancement
- **Via Android Studio** : Cliquer sur le bouton **Run ▶** après avoir sélectionné un émulateur Android (API 25 ou supérieur) ou un appareil physique.
- **Via la ligne de commande (Gradle)** :
  ```bash
  ./gradlew app:assembleDebug
  ```

## Fonctionnalités Clés
1. **Authentification Locale** : Inscription avec validation des champs, vérification d'unicité des e-mails, connexion et déconnexion sécurisées.
2. **Tableau de Bord Fixe & Liste Défilante** : En-tête, résumé et règle 50/30/20 fixes en haut, avec zone de dépenses défilante indépendante.
3. **Règle 50/30/20 Dynamique** : Enveloppes *Needs* (50%), *Wants* (30%) et *Savings* (20%) avec barres de progression (`LinearProgressIndicator`) en temps réel.
4. **Gestion des Dépenses** : Ajout avec menu déroulant de catégories, vérification du budget global et alertes de dépassement d'enveloppe pour les recommandations futures.
5. **Support Multilingue (FR, EN, AR + RTL)** : Changement de langue instantané depuis le menu latéral (Sidebar) avec persistance et adaptation complète de la direction d'affichage.

## Jeu de Test (4 Fonctions & 2 Cas Négatifs)
1. **Action 1 (Saisie du budget)** : Saisir le budget initial (ex: `1000` DT) après connexion.
2. **Action 2 (Tableau de bord)** : Visualiser le solde et les enveloppes 50/30/20.
3. **Action 3 (Ajout d'une dépense)** : Saisir un titre, un montant et une catégorie.
4. **Action 4 (Gestion / Liste)** : Consulter et supprimer des dépenses depuis la liste dédiée ou le tableau de bord.
5. **Cas Négatif n° 1 (T5)** : Saisie d'un montant invalide ou champs d'inscription vides (bloqué par les validateurs).
6. **Cas Négatif n° 2 (T6)** : Tentative d'inscription avec un e-mail déjà existant (détection de doublon).

## Limites & Robustesse
- **Fonctionnement Hors-Ligne (Offline First)** : 100% autonome sans aucune dépendance Cloud ou Firebase.
- **Persistance** : Conservation totale des données et des préférences de langue après fermeture ou redémarrage.
