# DESIGN ARCHITETTURALE

**Scaloons: Heroes** è stato implementato scegliendo di adottare il pattern **Functional MVC**, ossia una variante del pattern *Model, View, Controller* costruita con principi di
programmazione funzionale. L'obiettivo principale è quello di separare l'intera logica di gioco dall'interfaccia grafica, utilizzando funzioni pure e facilmente testabili. In questo modo, si arriva ad ottenere un'architettura il più possibile modulare e flessibile.

Nel dettaglio, rispetto ad un'architettura MVC object-oriented tradizionale, l'idea di fondo rimane sempre la stessa. L'applicazione viene separata in tre ruoli:

* Model: dati, regole e logica di dominio
* Controller: coordinamento tra input, model e view
* View: presentazione e interfaccia

I vantaggi concreti, invece, riguardano:

* **Stato e mutabilità:** la variante del pattern predilige dati immutabili e funzioni pure dove possibile
* **Gestione dello stato:** il *Controller* è l'unico componente autorizzato a mantenere il riferimento allo stato corrente aggiornato
* **Composizione al posto dell'ereditarietà:** controller e trasformazioni dei dati tendono a essere moduli/funzioni composte, più facili da testare in isolamento

L'impiego del pattern MVC ha permesso di incapsulare perfettamente gli aspetti del Model, eseguendo una partita
senza il coinvolgimento necessario di View e Controller.

## Macro-componenti del sistema

La figura seguente mostra i macro-componenti del sistema e le relative dipendenze a livello architetturale.

![Class Diagram dell'architettura Functional MVC](img/arch-classDiagram.png)
*Figura 1 – Diagramma delle classi a livello architetturale.*

Di seguito sono riassunte le responsabilità di ciascun componente:

* **Controller (`«trait»`):** espone un unico punto d'ingresso per le azioni dell'utente (`onEvent(event: GameEvent)`).
* **GameController:** è l'implementazione del trait Controller. GameController delega al *Model* il calcolo della transizione tramite
  il comando `update`, aggiorna lo stato corrente e chiede alla View di ridisegnarsi.
* **View (`«trait»`):** astrae il livello di presentazione. Possiede l'operazione `render(state: GameState)` che permette il rendering della vista allo scatto di ogni evento.
* **Game (`«trait»`):** rappresenta l'interfaccia del motore di gioco puro. È colui che si occupa di coordinare la gestione del gioco nella sua interezza e logica,
* le regole di combattimento, la gestione dello shop e dei potenziamenti e le transizioni di turno. L'aggiornamento delle statistiche di gioco avviene tramite il comando
`update(state: GameState, event: GameEvent): GameState`, richiamato all'arrivo di un evento o all'esecuzione di un'azione.
* **GameState:** rappresenta una "fotografia" dell'intera partita, si occupa di mostrare l'ondata corrente, l'attuale stato di gioco, le statistiche sul party delle scimmie, i Bloon rimanenti e
  i loro parametri. Conserva anche il dettaglio su Energia Bananica, Banane, inventario ed eventuali buff attivi. Il suo aggiornamento avviene grazie al Game.
   

## Ciclo di vita della partita

Rimanendo ad alto livello dell'intera applicazione, è stato elaborato un diagramma delle attività che descrivesse il flusso di esecuzione completo di una partita, a partire dal
caricamento dell'Ondata 1 fino al raggiungimento della schermata di vittoria o sconfitta. Un aspetto progettuale su cui si è deciso di porre l'attenzione è la corretta coordinazione
tra Bloon e scimmie. 

![Activity Diagram del ciclo di partita](img/arch-activityDiagram.png)
*Figura 3.2 – Flusso dinamico dei turni, della fase dei Bloon e della transizione allo Shop.*

### Flusso di gestione di un evento

Il diagramma di sequenza seguente illustra ciò che accade quando, tramite l'uso di un'interfaccia GUI, il giocatore compie un'azione in combattimento.
Il diagramma permette osservare il corretto meccanismo che lega Model, View e Controller.

![Sequence Diagram gestione GameEvent](img/arch-sequenceDiagram.png)
*Figura 3.3 – Sequence Diagram relativo alla gestione di un `GameEvent`.*

## Organizzazione dei package

Per favorire la separazione delle responsabilità e preparare il terreno al design di dettaglio (Capitolo 4), il gruppo ha proposto di dividere il codice nei seguenti package:

| Package | Contenuto principale |
| :--- | :--- |
| `model` | Entità immutabili, *spec*/template del DSL interno, stato di gioco (`GameState`), eventi e servizi funzionali puri (combattimento, progressione, shop). |
| `controller` | Interfaccia `Controller`, implementazione `GameController` e coordinamento del ciclo `onEvent -> update -> render`. |
| `view` | Interfaccia `View` e implementazione concreta dell'interfaccia grafica. |
