# DawanLocationsMap (AGP 8.3.0)

Projet Android **Java** conforme à l'énoncé (page 1-2) fileciteturn0file0 :
- Appel REST `https://dawan.org/public/location/` via **Retrofit**
- Stockage **SQLite** via **Room** (mode hors-ligne)
- Affichage sur **Google Maps** (épingles)
- Clic sur une épingle => affiche l'adresse complète dans un **fragment** de détails
- Tests **Espresso** (smoke test)

## Pré-requis
1. Android Studio (Hedgehog ou plus récent).
2. Ajouter une clé Google Maps dans `AndroidManifest.xml` :
   `android:value="YOUR_API_KEY_HERE"`.

## Lancement
- Ouvrir le dossier `DawanLocationsMap` dans Android Studio
- Sync Gradle
- Run sur un émulateur/device

## Architecture (couches)
- `data/remote` : Retrofit + DTO
- `data/local` : Room (SQLite)
- `data/repository` : implémentation Repository + mappers
- `domain` : modèles / repository interface / use case
- `presentation` : Activity/Fragments/ViewModel

## Remarque tests Maps
Le test Espresso fourni vérifie surtout que l'app démarre et affiche les conteneurs.
Les tests de clic sur marker GoogleMap peuvent être instables selon l'émulateur/clé API.
