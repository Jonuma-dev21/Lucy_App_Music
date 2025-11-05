# Cas d’utilisation : Créer un compte

## Acteur principal
**Internaute**

## Acteurs secondaires
- Système d’authentification (serveur)
- Base de données des utilisateurs
- Interface utilisateur de l’application Lucy

---

## Objectif
L’internaute souhaite créer un compte personnel afin d’accéder à des fonctionnalités avancées (création de playlists, favoris, historique d’écoute, etc.).

---

## Préconditions
- L’internaute a ouvert l’application Lucy.  
- L’internaute n’est pas encore connecté ni inscrit.  
- Le système d’inscription est disponible.

---

## Postconditions
- Un nouveau compte utilisateur est enregistré dans la base de données.  
- L’internaute est authentifié et redirigé vers son espace personnel.

---

## Scénario nominal
1. L’internaute sélectionne l’option **“Créer un compte”** sur l’écran d’accueil.  
2. L’application affiche un formulaire d’inscription (nom, e-mail, mot de passe, confirmation).  
3. L’internaute saisit ses informations.  
4. Le système vérifie la validité des données (mot de passe conforme, e-mail valide, etc.).  
5. Le système vérifie que l’adresse e-mail n’existe pas déjà dans la base.  
6. Le système crée un nouveau compte et enregistre les informations.  
7. Un message de confirmation s’affiche : “Votre compte a été créé avec succès.”  
8. L’internaute est automatiquement connecté et redirigé vers la page d’accueil de son compte.

---

## Scénarios alternatifs

### 4a. Données invalides
1. Le système détecte des erreurs dans le formulaire (champs manquants, mot de passe trop court, etc.).  
2. L’application affiche des messages d’erreur précisant les champs à corriger.  
3. L’internaute corrige les informations et recommence.

### 5a. E-mail déjà utilisé
1. Le système détecte qu’un compte existe déjà avec cette adresse e-mail.  
2. L’application affiche un message : “Un compte existe déjà avec cette adresse. Veuillez vous connecter ou réinitialiser votre mot de passe.”  
3. L’internaute choisit soit de se connecter, soit de créer un compte avec un autre e-mail.

### 6a. Erreur serveur
1. Le système d’authentification est temporairement indisponible.  
2. Le système affiche un message : “Erreur technique, veuillez réessayer plus tard.”  
3. Le cas d’utilisation se termine en échec.

---

## Exigences supplémentaires
- Le mot de passe doit contenir au moins **8 caractères**, une **majuscule**, un **chiffre** et un **symbole**.  
- L’adresse e-mail doit être **unique**.  
- Un e-mail de **vérification** doit être envoyé après l’inscription.  
- Le compte doit être activé uniquement après la validation du lien de confirmation.  
- Le processus d’inscription doit être **sécurisé en HTTPS**.

