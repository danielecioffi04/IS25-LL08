# Software Engineering Project - 2024-2025

![alt text](Deliverables/banner.jpg)

Digitalization of the game [Galaxy Trucker](https://www.craniocreations.it/prodotto/galaxy-trucker).

## Documentation

### UML
UML diagrams can be found below:

- [Simplified UML](Deliverables/UML/Simplified UML.png)
- [Complete UML](Deliverables/UML/Complete UML.png)

### JavaDoc

JavaDoc documentation can be found here - [JavaDoc](Deliverables/JavaDOC/index.html)

### Network documentation

More on the networking functioning here - [Network documentation](Deliverables/Network/network.md)

### File Structure
```
GalaxyTrucker/
│── .idea/   
│── .mvn/                     
│── Deliverables/                    
│── src/
│   ├── main/
│   │   ├── java/it/polimi/galaxytrucker/
│   │   │   ├── Controller/   # Gestione delle fasi (Controller)
│   │   │   ├── GUI/          # Interfaccia grafica JavaFX (View)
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

| Feature               | Status |
|-----------------------|--------|
| __UML__               | ✅      |
| __JavaDOC__           | ✅      |
| __Complete rules__    | ✅      |
| __Test Flight rules__ | ✅      |
| __Network__           | ✅      |
| __TUI__               | ❌      |
| __GUI__               | ✅      |

## Usage

To independently create an application jar, execute the following command in the project root:

```
mvn clean package
java -jar target/GalaxyTrucker-1.0-SNAPSHOT.jar
```


## CLI and GUI interfaces

![alt text](Deliverables/GUI/MainMenu.png)

![alt text](Deliverables/GUI/ShipBuilding.png)

![alt text](Deliverables/GUI/FixErrors.png)

![alt text](Deliverables/GUI/MidGame.png)


## Group members

- [__Daniele Cioffi__](https://github.com/danielecioffi04)
- [__Chiara Stilla__](https://github.com/ChiaraStilla)
- [__Luca Komisarjevsky__](https://github.com/LucaKomi)
