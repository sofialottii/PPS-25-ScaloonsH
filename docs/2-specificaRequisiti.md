# REQUISITI

## 1. Requisiti di business

- Implementazione in Scala di un gioco RPG RogueLike, ispirato a videogioco Bloons TD-6.
- L’obiettivo è creare un gioco strutturato su ondate a difficoltà crescente, in cui ogni decisione (ordine di azione, gestione Energia Bananica, acquisti nello shop) ha impatto sulla sopravvivenza del party.
- È necessario consentire l’avvio e lo svolgimento completo di una partita tramite interfaccia grafica minimale chiara.

## 2. Modello di dominio

Il giocatore guida un party di scimmie (inizialmente composto dalla sola Scimmia a Freccette) contro un numero prestabilito
(es. 10) di ondate crescenti di Bloon. Ogni partita è indipendente: potenziamenti, valuta e oggetti non persistono tra una run e la successiva.
* Struttura del turno: ogni turno si divide in due fasi sequenziali: prima agiscono tutte le scimmie attive (nell'ordine scelto dal giocatore), poi agiscono tutti i Bloon presenti in campo.
* Campo di battaglia e Coda: possono essere presenti contemporaneamente in campo al massimo **4 Bloon**. Eventuali nemici aggiuntivi (previsti da un'ondata o generati dallo scoppio di un boss)
  vengono inseriti in una **coda di rinforzi** e subentrano automaticamente non appena si libera uno slot.
* Fine ondata: l'ondata termina con la **vittoria** quando sia il campo sia la coda dei Bloon sono vuoti, oppure con il **game over** se tutte le scimmie raggiungono 0 HP. Alla vittoria dell’ondata,
  tutte le scimmie vengono curate al 100% degli HP (eventuali scimmie sconfitte vengono rianimate a pieni HP), si incassa il premio di fine ondata e si accede alla fase di **Shop e Potenziamenti**.

### Azioni ed Energia Bananica

Ad ogni turno, ciascuna scimmia ancora in vita esegue una delle seguenti azioni:
- **Attacco base:** infligge danni pari al parametro *Danno* a un singolo Bloon bersaglio e genera +4 Energia Bananica.
- **Attacco speciale:** consuma una quantità specifica di *Energia Bananica* per attivare l'abilità unica della scimmia (disponibile solo se l'energia è sufficiente).
- **Difesa:** dimezza i danni subiti dalla scimmia fino all'inizio del turno successivo (arrotondati per difetto) e genera **+16 Energia Bananica**.
- **Usa consumabile:** consuma un oggetto dall'inventario del party per applicarne immediatamente l'effetto.

**Energia Bananica:** Risorsa condivisa dall'intero party, compresa tra **0 e 100** (eventuali eccessi vengono scartati). Si ricarica tramite attacchi base, difesa e il consumabile *Coniglietto*.


### Scimmie e Potenziamenti

Tra un'ondata e l'altra è possibile potenziare permanentemente in modo separato i tre parametri di ogni scimmia fino a un massimo di **5 livelli** ciascuno:

| Livello | Costo (Banane) | Salute (HP) | Danno (Base) | Speciale |
| :--- | :--- | :--- | :--- | :--- |
| **Liv. 1** | 40 | +5 HP | +1 Danno | +2 Efficacia/Danno |
| **Liv. 2** | 80 | +5 HP | +1 Danno | +2 Efficacia/Danno |
| **Liv. 3** | 140 | +5 HP | +1 Danno | +2 Efficacia/Danno* |
| **Liv. 4** | 220 | +5 HP | +1 Danno | +2 Efficacia/Danno |
| **Liv. 5** | 320 | +5 HP | +1 Danno | +2 Efficacia/Danno |

*\*Per la Scimmia di Ghiaccio, raggiungere il Livello 3 in Speciale porta la durata del congelamento da 1 a 2 turni.*

### Tipologie di scimmie:
Il danno che una scimmia può infliggere si divide in varie tipologie, e questo determina le interazioni quando si attacca un bloon specifico:
- Freccetta: ne fanno parte l’attacco di base della scimmia a freccette e quello speciale, infligge danni doppi al Bloon viola ma non infligge danno al Bloon di piombo
- Fisico: ne fanno parte l’attacco di base (palla di neve) e quello speciale (Nebbia Congelante) della scimmia di ghiaccio, non infligge danno al Bloon di piombo
- Magia: ne fa parte l’attacco di base della scimmia mago, non infligge danno ai Bloon viola o quello di piombo
- Fuoco: ne fa parte l’attacco speciale della scimmia mago (palla di fuoco) e il consumabile bomba, infligge danni normali a tutti i tipi di bloon 

Inoltre, il danno inflitto da un attacco dipende dalla statistica base sommata ai potenziamenti applicati su una scimmia: 
- Esempio 1: utilizzo l’attacco di base della scimmia a freccette (base 1), a cui ho applicato due potenziamenti del danno (base). In questo caso infligge 1 + 2 di danno a un bloon normale, pari a 3
- Esempio 2: utilizzo l’attacco speciale della scimmia di ghiaccio, dopo aver applicato 5 potenziamenti in danno (base) e nessuno in quello speciale, il danno inflitto sará 0 + 0(non ho applicato potenziamenti alla statistica speciale)


| Scimmia | Costo Shop | HP | Danno a lvl. 0 (Tipo) | Speciale a lvl. 0 | Abilità Speciale (Costo Energia) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Freccette** | Iniziale | 10 | 1 (Freccetta) | 1 (+1) | **Freccetta Doppia (10):** Scaglia 2 colpi di tipo freccetta contro un singolo bersaglio; ogni colpo infligge danno pari a *Speciale*. Potenziando la statistica speciale, ogni freccetta aumenta di 1 il proprio danno (+2 in totale) |
| **Ghiaccio** | 300 | 12 | 1 (Fisico) | 0 | **Nebbia Congelante (25):** Infligge danno pari a *Speciale* a tutti i Bloon in campo e li congela per 1 turno (2 turni dal Liv. 3), impedendo loro di attaccare, congela anche il Bloon di piombo, anche se non può infliggergli danno. Potenziando la statistica speciale, dal livello 1 questo attacco infliggerà danno pari a 2, e nei livelli successivi 4, 6, 8... |
| **Mago** | 500 | 8 | 3 (Magia) | 5 | **Palla di Fuoco (40):** Infligge danno di tipo *Fuoco* pari a *Speciale* al bersaglio principale e la metà (arrotondata per difetto) a tutti gli altri Bloon in campo. |

### Bloons, Overkill e IA Nemica

I Bloon dispongono di punti vita (HP) e di un valore di attacco. La scelta del bersaglio da attaccare è gestita da un **motore decisionale**, che valuta lo stato del party (HP residui, stato di difesa, Energia Bananica disponibile) per selezionare la mossa tatticamente più efficace.

**Regola di Overkill (ricorsiva):**

* Se un Bloon genera un **singolo figlio** alla morte (es. Verde → Blu → Rosso), l'eventuale danno in eccesso si propaga ricorsivamente sullo strato figlio appena emerso.

  Esempio: attaccando un bloon verde (2 HP) con l'attacco di base della scimmia mago non potenziato (3 + 0), il bloon verde verrá sconfitto, e il danno rimanente, cioè 1, verrà passato al figlio, il bloon blu, sconfiggendolo a sua volta. Alla fine di questa interazione rimarrà quindi un bloon rosso in campo, figlio del bloon blu appena sconfitto.

* Se un Bloon (boss) si divide in **più figli** alla morte (es. Piombo → 3 Verdi), il danno in eccesso viene assorbito e i figli entrano in campo (o in coda) a pieni HP.

**Tipologie di Bloon**


| Bloon | HP | Danno | Figli alla morte | Ricompensa (per strato) | Abilità / Debolezze |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Rosso** | 1 | 1 | Nessuno | 10 | Nessuna. |
| **Blu** | 1 | 2 | 1 Rosso | 15 *(tot. 25)* | Nessuna. |
| **Verde** | 2 | 3 | 1 Blu | 20 *(tot. 45)* | Nessuna. |
| **Viola (Boss)** | 8 | 6 | 2 Verdi, 1 Blu | 150 *(tot. 265)* | Immune alla **Magia**; 50% di probabilità di attaccare due volte; subisce **danni doppi** dalla Scimmia a Freccette. |
| **Piombo (Boss)** | 10 | 12 | 3 Verdi | 200 *(tot. 335)* | Danneggiabile solo da **Fuoco**; attacca una volta ogni 2 turni. |


### Economia e Shop

Le **Banane** si ottengono scoppiando ogni singolo strato di Bloon e come bonus fisso al completamento di ogni ondata (Numero Ondata × 25).
A fine ondata si potrà quindi accedere ad uno shop, che permette di utilizzare la valuta di gioco per acquistare i seguenti oggetti:

| Oggetto Consumabile | Costo (Banane) | Effetto (uso singolo) |
| :--- | :--- | :--- |
| **Gattino** | 40 | Ripristina al 100% gli HP di una scimmia scelta; se usata su una scimmia sconfitta (0 HP), la rianima a pieni HP. |
| **Bomba** | 50 | Infligge **5 danni di tipo Fuoco** a un singolo Bloon (permette di danneggiare il Bloon Piombo anche senza il Mago). |
| **Coniglietto** | 50 | Aumenta di **+50** l'Energia Bananica del party. |
| **Tartaruga** | 90 | Riduce del **50%** i danni subiti dall'intero party per tutta l'ondata corrente. Non è cumulabile, non può essere riutilizzata se l'effetto è già attivo nell'ondata corrente |
| **Cagnolino** | 90 | Aumenta del **50%** i danni inflitti dall'intero party per tutta l'ondata corrente. Non è cumulabile allo stesso modo di tartaruga |

Si possono inoltre comprare UNA SOLA VOLTA la scimmia ghiaccio (300 banane) e la scimmia mago (500 banane)



## 3. Requisiti funzionali

### 3.1 Requisiti utente

### 3.2 Requisiti di sistema

## 4. Requisiti non funzionali

## 5. Requisiti di implementazione
