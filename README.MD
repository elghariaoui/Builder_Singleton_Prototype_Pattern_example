# Démonstration des Design Patterns : Singleton, Builder, Prototype

Ce projet est une collection d'exemples pratiques illustrant plusieurs design patterns fondamentaux en Java. Chaque pattern est implémenté dans un contexte de gestion de comptes bancaires pour en faciliter la compréhension.

## 1. Singleton Pattern

Le pattern Singleton garantit qu'une classe n'a qu'une seule instance et fournit un point d'accès global à cette instance. C'est idéal pour gérer des ressources partagées comme des connexions à une base de données, des services de logging ou, dans notre cas, un *repository*.

### Implémentation

Notre implémentation se trouve dans la classe `AccountRepositoryImpl`.

-   Le constructeur est privé pour empêcher l'instanciation directe depuis l'extérieur.
-   Une instance statique unique est créée et conservée au sein de la classe.
-   Une méthode statique publique `getInstance()` est le **seul moyen** d'obtenir l'instance du repository.

### Démonstration (`Main3.java`)

On récupère toujours la même instance du repository, peu importe où on l'appelle dans l'application, garantissant un état partagé et cohérent. Le fichier `Main3.java` démontre également la robustesse du Singleton dans un environnement multi-thread, où plusieurs threads accèdent et modifient la même instance du repository de manière concurrente.


## 2. Builder Pattern

Le pattern Builder est utilisé pour construire un objet complexe étape par étape. Il permet de produire différentes représentations d'un objet en utilisant le même processus de construction. C'est une excellente alternative aux constructeurs avec de nombreux paramètres ("telescoping constructors").

### Implémentation

Le pattern est implémenté dans la classe `BankAccount` avec sa classe interne statique `AccountBuilder`.

-   La classe `BankAccount` possède une méthode statique `builder()` qui retourne une nouvelle instance de `AccountBuilder`.
-   `AccountBuilder` possède des méthodes fluides (qui retournent `this`) pour définir chaque attribut de manière lisible.
-   La méthode `build()` finalise la construction et retourne l'objet `BankAccount` complet et valide.

**Exemple de code :**

De plus, la classe `BankDirector` peut servir de façade pour simplifier davantage la création, en masquant l'initialisation du builder.

### Démonstration (`Main.java`)

- Exemple de création d'un compte avec le pattern Builder
- Exemple de création d'un compte avec le constucteur BankAaccount 

## 3. Prototype Pattern

Le pattern Prototype permet de créer de nouveaux objets en copiant un objet existant, appelé "prototype". C'est particulièrement utile lorsque la création d'un objet est coûteuse en termes de temps ou de ressources.

### Implémentation : Copie Profonde (Deep Copy)

Une attention particulière a été portée à l'implémentation du clonage. Il s'agit d'une **copie profonde (Deep Copy)**, ce qui est crucial pour éviter les effets de bord.

-   Les classes `BankAccount` et `Customer` implémentent l'interface `Cloneable`.
-   La méthode `clone()` de `BankAccount` ne se contente pas de copier les champs de types primitifs. Elle appelle également explicitement la méthode `clone()` sur son objet `Customer` mutable.

**Code clé dans `BankAccount.java` :**
Cette implémentation garantit que le `Customer` du compte cloné est une nouvelle instance en mémoire.


### Démonstration (`Main4.java`)

Le fichier `Main4.java` prouve l'efficacité de cette copie profonde.

1.  Un `bankAccount1` est créé avec un client "Soufiane".
2.  `bankAccount3` est créé en clonant `bankAccount1`.
3.  Le nom du client dans `bankAccount1` est ensuite modifié pour "Diego".

**Résultat :** La modification du client dans `bankAccount1` n'affecte **pas** le client dans `bankAccount3`, car ils sont des objets distincts en mémoire.

**Extrait de la sortie de `Main4.java` :**


`account1 : BankAccount{accountId=1, balance=5000.0, currency='USD', type=SAVING_ACCOUNT, status=CREATED, customer=Customer{id=1, name='Diego', email='diego@gmail.com'}} memory address: 1096979270`

`account3 : BankAccount{accountId=1, balance=5000.0, currency='USD', type=SAVING_ACCOUNT, status=CREATED, customer=Customer{id=1, name='Soufiane', email='soufiane@gmail.com'}} memory address: 1198108795`
