# Corrections apportées — Hydration Tracker

Exercice : faire fonctionner le projet en local dans Android Studio et documenter chaque correction.

## Environnement de test

- OS :
- Version Android Studio :
- JDK utilisé :
- Version Gradle réellement utilisée (voir `File > Project Structure`) :
- SDK / API testée :

## Erreur n°1

**Message d'erreur (copier tel quel depuis Android Studio) :**

```
(ERROR: AAPT: error: resource style/Theme.Material3.DayNight.NoActionBar. error: failed linking references.)
```

**Cause probable :**
Dépendance com.google.android.material:material absente du projet.
**Correction appliquée :**
Ajout de implementation("com.google.android.material:material:1.12.0") dans le bloc dependencies.
**Fichier(s) modifié(s) :**
app/build.gradle.kts
---

## Erreur n°2

**Message d'erreur :**

```
(Unresolved reference: collectAsStateWithLifecycle)
```

**Cause probable :**
Deux causes cumulées : dépendance androidx.lifecycle:lifecycle-runtime-compose manquante, puis une espace parasite dans l'import (androidx.lifecycle. compose au lieu de androidx.lifecycle.compose) dans MainActivity.kt.
**Correction appliquée :**
Ajout de implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.2") dans build.gradle.kts, puis suppression de l'espace en trop dans l'import de MainActivity.kt.
**Fichier(s) modifié(s) :**
app/build.gradle.kts et MainActivity.kt
---

## Erreur n°3

**Message d'erreur (copier tel quel depuis Android Studio) :**

```
(Error running 'app' — Pixel 7 is already running. If that is not the case, delete C:\Users\user\.android\avd\Pixel_7.avd\*.lock and try again.)
```

**Cause probable :**
Processus émulateur resté bloqué après une fermeture non propre d'une précédente exécution.
**Correction appliquée :**
Clic sur "Terminate" dans la fenêtre de dialogue d'Android Studio, puis relance de l'application.
**Fichier(s) modifié(s) :**
Aucun — problème d'environnement, pas de code source concerné.
---

## Résultat final

- [x ] Le projet se synchronise sans erreur
- [x ] L'application se lance sur émulateur/appareil
- [x ] Le bouton « + 250 ml » met à jour le cercle de progression
- [ x] Le bouton « Reset » remet le compteur à 0
- [x ] APK généré (`Build > Build Bundle(s)/APK(s) > Build APK(s)`)

## Lien du dépôt GitHub

(à compléter une fois publié)



