# Énergie mécanique : application Android

Pr Hicham MESBAH — 1re année Bac, physique.

L'application contient deux simulations, qui fonctionnent sans Internet :
- **Le voyage de l'énergie** (`app/src/main/assets/voyage.html`) : 5 scènes 3D ;
- **Cours interactif complet** (`app/src/main/assets/cours.html`).

Le menu d'accueil est `app/src/main/assets/index.html`.

## Ouvrir et lancer

1. Décompresser le dossier `EnergieMecanique`.
2. Android Studio > **File > Open** > choisir le dossier `EnergieMecanique`.
3. Attendre la fin de la synchronisation Gradle (connexion Internet nécessaire la première fois).
4. Brancher un téléphone (mode développeur + débogage USB) ou lancer un émulateur, puis cliquer sur **Run ▶**.

## Créer l'APK à partager avec les élèves

**Build > Build App Bundle(s) / APK(s) > Build APK(s)**.
L'APK se trouve dans `app/build/outputs/apk/debug/app-debug.apk`. On peut l'envoyer par WhatsApp ;
les élèves doivent autoriser « l'installation d'applications inconnues ».

Pour une version signée (Play Store) : **Build > Generate Signed App Bundle / APK**.

## Modifier les simulations

Remplacer simplement les fichiers HTML du dossier `assets`, puis relancer.

Configuration : Android 8.0 minimum (API 26), compileSdk 35, Gradle 8.9, Android Gradle Plugin 8.7.3, Java 17.
