# Software Engineering Project - 2024-2025

![alt text](Derivelables/banner.jpg)

Digitalization of the game [Galaxy Trucker](https://www.craniocreations.it/prodotto/galaxy-trucker).

## Documentation

### UML
WIP
### JavaDoc
WIP

### File Structure
```
GalaxyTrucker/
│── .idea/   
│── .mvn/                     
│── JavaDOC/                    
│── src/
│   ├── main/
│   │   ├── java/it/polimi/galaxytrucker/
│   │   │   ├── Controller/   # Gestione delle fasi (Controller)
│   │   │   ├── GUI/          # Interfaccia grafica JavaFX (View)
│   │   │   ├── CLI/          # Interfaccia grafica a linea di comando (View)
│   │   │   ├── Model/        # Logica di funzionamento del gioco (Model)
│   │   │   ├── Network/      # Comunicazione Client-Server
│   │   │   ├── Utils/        # Utilities varie
│   │   │   ├── module-info.java
│── resources/
│   ├── css/
│   ├── fxml/
│   ├── Images/
│   ├── JSON/
│── .gitignore                
│── mvnw                      
│── mvnw.cmd                  
│── pom.xml                   
│── README.md                 

```

### Tools

| Lib/Plugin   | Description           |
|--------------|-----------------------|
| __Maven__    | Build automation tool |
| __JavaFx__   | Java GUI Framework    |
| __JUnit__    | Testing Framework     |

## Features

| Feature                | Status |
|------------------------|--------|
| __UML__                | 🕠      |
| __JavaDOC__            | 🕠      |
| __Complete rules__     | ✅      |
| __Test Flight rules__  | ✅      |
| __Network__            | ✅      |
| __CLI__                | 🕟      |
| __GUI__                | 🕟      |

## Usage

To independently create an application jar, execute the following command in the project root:

```
mvn clean package
mvn javafx:run
```


## CLI and GUI interfaces

![alt text](Derivelables/GUI/MainMenu.png)

![alt text](Derivelables/GUI/ShipBuilding.png)

![alt text](Derivelables/GUI/FixErrors.png)


## Group members

- [__Daniele Cioffi__](https://github.com/danielecioffi04)
- [__Chiara Stilla__](https://github.com/ChiaraStilla)
- [__Luca Komisarjevsky__](https://github.com/LucaKomi)
