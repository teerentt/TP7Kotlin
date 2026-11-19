# TP7 Kotlin — Gestion des étudiants

Application Android en Kotlin permettant de consulter, ajouter, modifier et
supprimer des étudiants. Les données affichées sont conservées localement avec
Room et observées avec LiveData.

## Fonctionnalités

- Navigation entre les écrans d'accueil, d'ajout, de liste et de détail.
- Ajout d'un étudiant avec son identifiant, son adresse e-mail et sa classe.
- Modification de la classe et de l'adresse e-mail, et suppression d'un étudiant.
- Persistance locale avec Room, Repository et ViewModel.
- Client Retrofit/OkHttp et interface d'API pour récupérer des étudiants.
  La récupération réseau n'est pas encore déclenchée par les écrans et ne
  synchronise pas la base locale.

## Ouvrir et exécuter

1. Cloner ce dépôt et ouvrir le dossier dans Android Studio.
2. Utiliser un JDK compatible avec Android Gradle Plugin 9.1 (JDK 17 minimum)
   et installer Android SDK 36.
3. Laisser Android Studio configurer le SDK dans `local.properties`, puis
   synchroniser le projet avec Gradle.
4. Lancer le module `app` sur un appareil ou émulateur Android 7.0 (API 24)
   ou plus récent.

Depuis PowerShell, avec Java et le SDK Android configurés :

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
```

L'APK de débogage est généré dans `app/build/outputs/apk/debug/`.
Les tests instrumentés nécessitent un appareil ou un émulateur :

```powershell
.\gradlew.bat connectedDebugAndroidTest
```

## Organisation

- `app/src/main/java/com/isetr/tp5app/data/` : entité, DAO, base Room,
  repository et client API.
- `app/src/main/java/com/isetr/tp5app/viewModel/` : état partagé des écrans
  et opérations sur les étudiants.
- `app/src/main/java/com/isetr/tp5app/ui/` : fragments et adaptateur de liste.
- `app/src/main/res/` : mises en page, navigation et ressources Android.

L'URL du service distant est définie dans `data/api/RetrofitInstance.kt`.
Le projet conserve son nom Android d'origine `tp5App` et son identifiant
`com.isetr.tp5app`.

## Historique

Ce dépôt conserve les commits du projet d'origine, depuis le squelette Android
jusqu'à l'intégration Room, Retrofit et des opérations CRUD.
