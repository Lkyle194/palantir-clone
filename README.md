# Palantir Clone 🌍

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.22-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android](https://img.shields.io/badge/Android-15-3DDC84?style=flat-square&logo=android&logoColor=white)](https://developer.android.com/)
[![API](https://img.shields.io/badge/Min%20SDK-26-00E5FF?style=flat-square)](https://developer.android.com/studio)
[![License](https://img.shields.io/badge/Licence-MIT-448AFF?style=flat-square)](LICENSE)

> **Une application Android pour explorer le monde à travers des flux vidéo en direct — directement depuis un globe 3D interactif.**

![Globe 3D avec marqueurs de caméras](docs/globe-preview.png)

---

## 📖 À propos

**Palantir Clone** est une application Android qui offre une expérience immersive de découverte de caméras en direct à travers le monde. Inspirée par l'esthétique sombre et futuriste de Palantir Technologies, elle combine :

- Un **globe 3D interactif** dessiné entièrement en Canvas (sans OpenGL) avec des continents stylisés, une rotation fluide, et un zoom multi-tactile
- Une **liste filtrée** des caméras regroupées par pays, avec recherche en direct et filtres par ville
- Une **lecture de flux YouTube** intégrée dans l'application, avec repli vers le navigateur externe

Chaque caméra affiche son nom, sa localisation, ses coordonnées GPS, sa catégorie (Ville, Plage, Nature, Monument) et une description — le tout dans une interface sombre aux accents cyan.

---

## ✨ Fonctionnalités actuelles

### 🗺️ Globe 3D interactif

- **Globe rotatif** avec animation automatique (reprise après 3s d'inactivité)
- **Drag & rotate** : faites glisser pour faire pivoter le globe sur tous les axes
- **Pinch to zoom** : pincez pour zoomer de 0.5× à 4×
- **Continents stylisés** : polygones simplifiés avec atténuation basée sur la profondeur 3D
- **Grille latitude/longitude** avec rendu en 3D (lignes cachées derrière le globe)
- **Atmosphère lumineuse** : halo extérieur dégradé pour un effet visuel soigné
- **Marqueurs de caméras** :
  - Code couleur par catégorie (cyan → Ville, vert → Nature, orange → Plage, bleu → Monument)
  - Effet de profondeur (les marqueurs côté visible s'estompent vers l'horizon)
  - Sélection avec pulsation animée et surbrillance rouge
  - Tap pour sélectionner et ouvrir le flux vidéo
- **Étiquette du site** affichée sous le globe lors de la sélection
- **Réinitialisation** complète de la vue (position, zoom, sélection)

### 🔍 Vue Liste

- **Regroupement par pays** avec en-têtes affichant le nom du pays et le nombre de caméras
- **Filtres par pays** via chips défilants (sélection unique)
- **Sous-filtres par ville** apparaissant après la sélection d'un pays
- **Recherche en direct** avec debounce de 300 ms
- **Recherche multi-champs** : nom, ville, pays, catégorie, description
- **État vide** élégant lorsque aucun résultat ne correspond
- **Cartes Material Design** avec pastille LIVE, badge de catégorie, et description

### ▶️ Lecture de flux vidéo

- **WebView YouTube** avec JavaScript activé, stockage local, et lecture automatique sans geste utilisateur
- **Tentative d'ouverture dans l'application YouTube** (plus fiable) avec repli automatique
- **Plein écran** supporté via WebChromeClient
- **Gestion d'erreur** : affichage d'un message d'erreur avec bouton "Ouvrir dans le navigateur"
- **Timeout** de 10 secondes avec gestion de l'échec de chargement
- **Barre d'information** de la caméra : nom, localisation, description, badge LIVE, coordonnées GPS

### 🎨 Design & Thème

- **Thème sombre** profond inspiré de Palantir (bleu nuit/cyan)
- **Palette cohérente** : bg_primary `#0a0a0f`, bg_secondary `#12121a`, accent_cyan `#00e5ff`
- **Animations fluides** : rotation du globe, pulsation des marqueurs, transitions Material
- **Optimisé ProGuard** pour la version release
- **Icônes générées** par script Python aux 5 densités Android
- **Barre de navigation inférieure** Material avec deux modes : Globe et Liste

---

## 🏗️ Architecture

```
palantir-clone/
├── app/
│   ├── build.gradle.kts          # Dépendances, SDK, build config
│   ├── proguard-rules.pro        # Règles ProGuard
│   └── src/main/
│       ├── AndroidManifest.xml   # Permissions, activités
│       ├── java/com/palantir/clone/
│       │   ├── MainActivity.kt           # Activité principale, navigation
│       │   ├── StreamPlayerActivity.kt   # Lecteur YouTube intégré
│       │   ├── GroupedCameraAdapter.kt   # RecyclerView adaptateur groupé
│       │   ├── data/
│       │   │   ├── CameraRepository.kt   # Données statiques + requêtes
│       │   │   └── model/
│       │   │       └── CameraStream.kt   # Modèle de données (Parcelable)
│       │   ├── ui/fragments/
│       │   │   ├── GlobeFragment.kt      # Fragment du globe 3D
│       │   │   └── ListFragment.kt       # Fragment liste filtrée
│       │   └── view/
│       │       └── GlobeView.kt          # Vue Canvas 3D personnalisée
│       └── res/
│           ├── drawable/          # Boutons, badges, icônes
│           ├── layout/            # XML : activity, fragments, items
│           ├── menu/              # Menu de navigation inférieure
│           ├── mipmap-*/          # Icônes de lanceur (5 densités)
│           ├── values/            # Couleurs, chaînes, thème
│           └── xml/               # Règles de sauvegarde, sécurité réseau
├── build.gradle.kts              # Plugins racine
├── settings.gradle.kts           # Configuration du projet
├── gradle/
│   ├── libs.versions.toml        # Catalogue de versions
│   └── wrapper/
├── gradlew                       # Wrapper Gradle
├── create_icons.py               # Générateur d'icônes PNG
└── .gitignore
```

### Stack technique

| Couche | Technologie |
|--------|-------------|
| **Langage** | Kotlin 1.9.22 |
| **UI** | View system + ViewBinding |
| **Navigation** | Fragments + BottomNavigationView |
| **Globe 3D** | Canvas personnalisé (custom view) |
| **Liste** | RecyclerView + ListAdapter + DiffUtil |
| **Thème** | Material 3 Dark NoActionBar |
| **Flux vidéo** | WebView + YouTube embed |
| **Build** | Gradle 8.6 + AGP + Kotlin Android |
| **SDK min** | API 26 (Android 8.0) |
| **SDK cible** | API 36 (Android 15) |

### Données

Actuellement, **27 caméras** sont intégrées en dur dans `CameraRepository`, réparties dans 15 pays :

| Pays | Villes |
|------|--------|
| 🇦🇺 Australie | Sydney |
| 🇧🇷 Brésil | Rio de Janeiro |
| 🇨🇦 Canada | Toronto |
| 🇨🇿 République Tchèque | Prague |
| 🇩🇪 Allemagne | Berlin |
| 🇪🇬 Égypte | Le Caire |
| 🇪🇸 Espagne | Barcelone |
| 🇫🇷 France | Paris |
| 🇬🇷 Grèce | Athènes |
| 🇮🇹 Italie | Rome, Venise |
| 🇯🇵 Japon | Tokyo, Osaka, Kyoto, Fuji |
| 🇵🇸 Émirats Arabes Unis | Dubaï |
| 🇸🇬 Singapour | Singapour |
| 🇹🇷 Turquie | Istanbul |
| 🇺🇸 États-Unis | New York, Los Angeles, Las Vegas, San Francisco, Miami |
| 🇬🇧 Royaume-Uni | Londres |

Catégories : `City`, `Beach`, `Nature`, `Landmark`

---

## 🚀 Instructions de build

### Prérequis

- **Android Studio** Koala (2023.1.1) ou plus récent
- **JDK 17+**
- **Android SDK** 36 (compileSdk), minSdk 26
- **Gradle 8.6** (inclus dans le wrapper)

### Étapes

```bash
# 1. Cloner le dépôt
git clone https://github.com/Lkyle194/palantir-clone.git
cd palantir-clone

# 2. Build debug
./gradlew assembleDebug

# 3. Build release (avec minification ProGuard)
./gradlew assembleRelease

# 4. Installer sur l'appareil / émulateur
./gradlew installDebug
```

L'APK signé se trouve dans `app/build/outputs/apk/debug/` ou `app/build/outputs/apk/release/`.

### Build sans Android Studio

```bash
# Vérifier que JAVA_HOME pointe vers JDK 17
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
export ANDROID_HOME=~/Android/Sdk

# Builder
./gradlew assembleDebug
```

---

## 📱 Utilisation

1. **Lancez l'application** — le globe 3D apparaît avec les marqueurs de caméras
2. **Explorez le globe** — faites glisser pour tourner, pincez pour zoomer
3. **Cherchez un lieu** — utilisez la barre de recherche en haut du globe
4. **Filtrez par pays** — appuyez sur l'icône de filtre pour choisir un pays
5. **Basculez en mode Liste** — appuyez sur l'icône Liste dans la barre inférieure
6. **Affinez dans la liste** — utilisez les chips de pays et villes, ou la recherche
7. **Regardez un flux** — appuyez sur un marqueur ou une carte pour lancer la vidéo

---

## 🎯 Progression vers l'objectif final

### ✅ Terminé

| Fonctionnalité | Statut |
|----------------|--------|
| Globe 3D interactif avec rotation et zoom | ✅ Complété |
| Rendu des continents (polygones 3D simplifiés) | ✅ Complété |
| Marqueurs de caméras avec code couleur par catégorie | ✅ Complété |
| Détection de tap sur les marqueurs | ✅ Complété |
| Navigation Globe/Liste | ✅ Complété |
| Liste des caméras filtrée (pays, ville, recherche) | ✅ Complété |
| Lecteur YouTube intégré (WebView) | ✅ Complété |
| Thème sombre Palantir | ✅ Complété |
| Icônes générées par script Python | ✅ Complété |
| ProGuard pour release | ✅ Complété |
| Dépôt GitHub public | ✅ Complété |
| Recherche API de caméras (Windy.com) | ✅ Complété |

### 🔄 En cours / Partiel

| Fonctionnalité | Statut |
|----------------|--------|
| Contours précis des continents | ⚠️ Simplifiés (≈15 polygones) |
| Mini-cartes / vraies photos des caméras | ⚠️ Images statiques Unsplash |
| Gestion des erreurs vidéo | ⚠️ De base (timeout 10s + redirection navigateur) |
| Tests unitaires | ⚠️ Aucun pour l'instant |

### ❌ À faire

| Fonctionnalité | Priorité |
|----------------|----------|
| Intégration Windy.com Webcams API V3 pour données réelles | 🔴 Haute |
| Flux YouTube réels (actuellement ID unique de test) | 🔴 Haute |
| Base de données locale (ROOM) pour favoris | 🟡 Moyenne |
| Cache hors-ligne | 🟡 Moyenne |
| Notifications de disponibilité des caméras | 🟡 Moyenne |
| Recherche plein texte avec suggestions | 🟡 Moyenne |
| Animations d'entrée pour les fragments | 🟢 Basse |
| Accès direct aux coordonnées GPS via carte externe | 🟢 Basse |
| Support tablette / paysage | 🟢 Basse |
| Accessibilité (TalkBack) | 🟢 Basse |
| Icône de lanceur professionnelle | 🟢 Basse |
| CI/CD (GitHub Actions) | 🟢 Basse |
| Page de paramètres (qualité vidéo, unités) | 🟢 Basse |

---

## 💡 Pistes d'amélioration

### 🔌 Intégration API réelle
Suite aux recherches effectuées (tâche `t_ab7905ff`), l'API **Windy.com Webcams V3** est la candidate principale avec son plan gratuit généreux. Actuellement, toutes les données sont codées en dur — l'étape suivante logique est de remplacer `CameraRepository` par un client HTTP qui interroge l'API et met en cache les résultats.

### 🌐 Amélioration du globe
- **Textures satellites réelles** : utiliser des tuiles de la Terre (type Mapbox ou OpenStreetMap) projetées sur la sphère via Canvas/Bitmap
- **Rendu GPU** : remplacer Canvas par OpenGL (GLSurfaceView) pour des performances bien supérieures avec des milliers de marqueurs
- **Ombre portée** des marqueurs sur la surface du globe
- **Couches météo** : superposition des températures, nuages, vents

### 📊 Expérience utilisateur
- **Recherche géographique** : taper une ville et voir le globe s'y déplacer automatiquement
- **Itinéraire de voyage** : sélectionner plusieurs caméras favorites et naviguer entre elles
- **Partage** : lien direct vers une caméra spécifique
- **Widget d'écran d'accueil** : caméra favorite en direct
- **Mode nuit / luminosité automatique**

### 🧪 Qualité et maintenance
- **Tests unitaires** pour les filtres, la recherche, et la logique métier (JUnit + MockK)
- **Tests d'interface** (Espresso) pour le globe, la liste, et la navigation
- **CI/CD** : GitHub Actions pour build + lint + tests à chaque PR
- **Documentation technique** : schémas d'architecture, diagrammes de séquence

### 🔮 Vision long terme
- **Application multi-plateforme** (Kotlin Multiplatform) pour iOS
- **Intégration de caméras utilisateur** : permettre aux utilisateurs d'ajouter leurs propres flux
- **Communauté** : système de signalement de caméras hors-ligne, votes, commentaires
- **Mode immersif** : support Cardboard/VR pour une expérience globe à 360°

---

## 🧰 Développement

### Générer les icônes

```bash
python3 create_icons.py
```

### Ressources et références

- [Windy.com Webcams API V3](https://api.windy.com/webcams/docs) — API de caméras en direct
- [Material Design 3](https://m3.material.io/) — Thème et composants
- [MaterialColorUtility](https://m3.material.io/styles/color/system) — Palette de couleurs
- [YouTube IFrame Player API](https://developers.google.com/youtube/iframe_api_reference) — Embeds YouTube

### Projets similaires

| Projet | Description |
|--------|-------------|
| [EarthCam](https://www.earthcam.com/) | Réseau de webcams mondial |
| [Windy.com](https://www.windy.com) | Cartes météo + webcams |
| [Webcam Galore](https://www.webcamgalore.com/) | Annuaire de webcams |

---

## 👥 Contribution

Les contributions sont les bienvenues ! Ce projet a été conçu pour servir de base d'apprentissage et de démonstration. N'hésitez pas à :

- **Ouvrir une *issue*** pour signaler un bug ou suggérer une amélioration
- **Soumettre une *pull request*** avec une nouvelle fonctionnalité
- **Étudier le code** du `GlobeView.kt` (exemple de rendu 3D Canvas avancé)
- **Explorer l'architecture** pour comprendre la structure d'une app Android moderne

---

## 📄 Licence

Ce projet est distribué sous licence MIT. Voir le fichier `LICENSE` pour plus d'informations.

---

<p align="center">
  <i>Explorer le monde, une caméra à la fois.</i><br>
  <b>Palantir Clone</b> — par <a href="https://github.com/Lkyle194">Lkyle194</a>
</p>
