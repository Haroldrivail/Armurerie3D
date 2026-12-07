# Catalogue d'Armurerie Web 3D — Mini-Projet IDM

**Cours :** Ingénierie des Modèles (`EPD-HSE-5081`)  
**Département / Filière :** Génie Informatique et Télécommunications (Option Génie Logiciel)  
**Étudiant :** Harold Botrel Dongmo Ngouajio (`24GO1752`)  
**Outils utilisés :** Eclipse Modeling Tools (EMF/Ecore, OCL, Xtext, ATL, Acceleo 4)

---

## 1. Introduction et objectif du mini-projet

Ce mini-projet s'inscrit dans le cadre du cours d'Ingénierie des Modèles (IDM). L'objectif est de mettre en œuvre une chaîne complète d'ingénierie dirigée par les modèles (approche MDA), permettant de partir d'un modèle métier unique décrivant un catalogue d'armurerie et de le transformer automatiquement jusqu'à la génération d'une application web 3D interactive, sans avoir à réécrire le modèle entre les étapes.

---

## 2. Vue d'ensemble de la chaîne de transformation

La chaîne réalisée s'articule autour de quatre étapes successives dans l'environnement Eclipse Modeling Tools :

| Étape | Outil / Standard | Rôle dans le mini-projet |
| :--- | :--- | :--- |
| **1. Méta-modélisation** | EMF / Ecore + OCL | Définition du métamodèle métier (`Armurerie.ecore`) et des règles de validation (`Armurerie.ocl`). |
| **2. Langage dédié (DSL)** | Xtext | Création d'une syntaxe textuelle lisible (`.arm`) avec éditeur Eclipse, convertie en modèle XMI. |
| **3. Transformation M2M** | ATL | Transformation du modèle métier (PIM) vers le modèle web cible (`armurerieweb.ecore`). |
| **4. Génération M2T** | Acceleo 4 | Génération automatique de l'application web React / Vite et de la visionneuse 3D Three.js. |

---

## 3. Détail des choix techniques

### 3.1 Métamodèle Ecore et contraintes OCL
Le métamodèle source `Armurerie.ecore` (niveau M2) structure les entités du domaine : un `Catalogue` contient des `Categorie` et des `Arme` reliées par des références bidirectionnelles (`eOpposite`). Chaque arme possède un `Modele3D` (chemin du fichier `.glb`/`.gltf`/`.obj`, format, échelle et position) ainsi qu'une liste de `Composant` pouvant contenir récursivement des sous-composants (`sousComposants`).  
Des invariants OCL (`Armurerie.ocl`) complètent la validation : noms obligatoires, identifiant unique par arme, au moins deux composants par arme, poids positifs, échelle positive et absence de boucle d'inclusion dans les composants.

### 3.2 Syntaxe concrète avec Xtext
À partir du métamodèle Ecore, une grammaire Xtext (`org.enspd.armurerie.dsl`) a été définie pour offrir une syntaxe textuelle simple permettant de décrire les catégories, les armes, leurs composants et leurs paramètres 3D dans des fichiers `.arm`. Xtext génère l'analyseur syntaxique ainsi qu'un éditeur doté de coloration syntaxique et d'auto-complétion. Le modèle rédigé est ensuite sérialisé au format XMI (via la classe `ArmToXmiConverter`) pour alimenter la transformation ATL.

### 3.3 Transformation de modèles avec ATL
La transformation modèle-vers-modèle (`Armurerie2Web.atl`) convertit le modèle métier source (`Armurerie.ecore`) en un modèle web cible (`armurerieweb.ecore` : `SiteWebArmurerie`, `MenuItem`, `PageDetailArme`, `SceneWebGL` et `ComposantVue`). Elle repose sur des règles déclaratives (*matched rules*) et des helpers OCL récursifs qui calculent automatiquement le poids total de chaque arme, le nombre de composants, le niveau d'imbrication des sous-pièces et les identifiants URL (*slugs*).

### 3.4 Génération de code avec Acceleo 4
Enfin, le module Acceleo 4 (`generate.mtl`) parcourt le modèle cible `catalogue_web.xmi` pour générer l'ensemble du projet web React / Vite / Three.js dans le dossier `armurerie-web-3d` (`package.json`, `vite.config.js`, `index.html`, `catalogue.js`, `Viewer3D.jsx`, `App.jsx`, `main.jsx`, `index.css` et `README.md`). L'application générée affiche le catalogue filtrable par catégorie, la fiche détaillée avec l'arborescence des composants et la visionneuse 3D interactive chargeant les modèles `.glb`.

---

## 4. Procédure d'exécution et de test sur le web

Pour exécuter la chaîne complète dans Eclipse Modeling Tools et tester l'application générée dans un navigateur (avec Node.js installé sur la machine), suivez les étapes ci-dessous :

1. **Conversion du modèle DSL** *(optionnel si utilisation directe de `test_catalogue.xmi`)* : exécuter la classe `ArmToXmiConverter.java` (clic droit → *Run As → Java Application*) dans le projet `org.enspd.armurerie.dsl` pour exporter le fichier `.arm` au format XMI.
2. **Transformation ATL (M2M)** : lancer la configuration d'exécution `Run_Armurerie2Web` (*Run → Run Configurations... → ATL Transformation*) afin de produire le modèle cible `catalogue_web.xmi`.
3. **Génération Acceleo 4 (M2T)** : lancer la configuration `Generate_ArmurerieWeb3D` (*Run → Run Configurations... → Acceleo 4*) pour générer l'ensemble du projet web dans le dossier `armurerie-web-3d`.
4. **Démarrage du serveur web local** : ouvrir un terminal dans le dossier généré `armurerie-web-3d`, puis installer les dépendances et lancer le serveur Vite :
   ```bash
   cd armurerie-web-3d
   npm install
   npm run dev
   ```
5. **Consultation dans le navigateur** : ouvrir l'adresse affichée dans le terminal (par défaut `http://localhost:5173`) pour parcourir le catalogue par catégorie, inspecter l'arborescence des composants et manipuler les modèles 3D (les fichiers `.glb` associés sont placés dans `armurerie-web-3d/public/models/`).

---

## 5. Conclusion

La mise en œuvre de cette chaîne complète illustre concrètement l'apport de l'Ingénierie des Modèles : un catalogue unique, structuré par Ecore et vérifié par OCL, traverse sans réécriture les phases de saisie (Xtext), de transformation (ATL) et de génération de code (Acceleo 4). Cette approche garantit la cohérence entre les données métier et l'application web 3D produite tout en automatisant la création du code répétitif.
