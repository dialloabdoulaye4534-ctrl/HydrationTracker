  # Hydration Tracker

Application Android de suivi d'hydratation — Jetpack Compose, Material 3 (thème sombre, accents turquoise).

## Spécifications d'origine

- Écran principal avec cercle de progression pour un objectif de 2 L
- Bouton « + » pour ajouter 250 ml
- Bouton de reset
- Thème sombre Material 3, accents turquoise
- Gestion de l'état via un `ViewModel`

## Structure

```
app/src/main/java/com/pigier/hydratationtracker/
├── MainActivity.kt          # Écran + Canvas du cercle de progression
├── HydrationViewModel.kt    # État (StateFlow) + logique addWater()/reset()
└── ui/theme/
    ├── Color.kt
    ├── Theme.kt
    └── Type.kt
```

## Ouverture dans Android Studio

1. `File > Open` → sélectionner le dossier `HydrationTracker`.
2. Laisser Android Studio synchroniser Gradle (il utilisera la version 8.7 déclarée dans `gradle/wrapper/gradle-wrapper.properties`).
3. Vérifier le JDK du projet : `File > Project Structure > SDK Location` — JDK 17 recommandé (cohérent avec `sourceCompatibility`/`targetCompatibility` dans `app/build.gradle.kts`).
4. Lancer sur un émulateur ou un appareil (API 24 minimum).

## Points à vérifier toi-même (je n'ai pas d'Android Studio ici)

Je n'ai pas pu compiler ce projet dans un environnement Android réel — je n'ai accès ni au SDK Android, ni à un émulateur, ni à Android Studio. Le code est cohérent et les versions (AGP 8.4.0 / Kotlin 1.9.24 / Compose BOM 2024.06.00 / Gradle 8.7) sont mutuellement compatibles au moment de la rédaction, mais seule une synchronisation réelle confirmera qu'il n'y a pas d'erreur. Points classiques à surveiller, vu ton historique (JDK/Gradle sur Greeting Card) :

- Version du JDK utilisée par Android Studio (Gradle JDK) ≠ 17 → erreurs de compilation.
- SDK 34 non installé → passer par le SDK Manager.
- Cache Gradle corrompu → `File > Invalidate Caches / Restart`.

Documente précisément dans `CORRECTIONS.md` chaque erreur rencontrée et le correctif appliqué — c'est ce qui est demandé dans l'exercice.
