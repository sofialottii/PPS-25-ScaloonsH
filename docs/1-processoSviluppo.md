# Processo di Sviluppo

Il gruppo ha scelto di adottare la metodologia Agile, declinata mediante
il framework Scrum. Il processo di sviluppo Scrum è un processo iterativo e
incrementale, in cui a ogni iterazione si aggiungono nuove
funzionalità al sistema o si raffinano delle funzionalità pre-esistenti.

## Pianificazione Sprint e Meeting di Allineamento

La fase di avvio ha previsto un incontro di allineamento dedicato alla
specifica dei requisti e alla successiva definizione del Product Backlog,
ossia lo strumento che raccoglie tutto lo sviluppo del prodotto. La tabella è
composta da item: singole voci di lavoro, ordinate per priorità, che compongono
la lista di tutto ciò che serve per realizzare il prodotto. Per ogni item, gli
sviluppatori stimano una complessità in termini di "punti".

Il processo prevede 4 iterazioni della durata di una settimana circa,
denominate sprint. Ogni sprint prevede una serie di attività strutturate a
partire da un incontro preliminare per discutere l'avanzamento e lo stato del 
progetto.

Il team seleziona gli item del Product Backlog da sviluppare durante la settimana:
a ciascun componente viene assegnata una serie di task da svolgere, in modo da 
definire obiettivi che ciascuno membro è tenuto a portare a termine.

Alla fine di ciascuno sprint, durante la **Sprint Review**, ciascun componente
informa gli altri dei progressi nello svolgimento dei task a lui assegnati,
notificando eventuali difficoltà riscontrate. Sulla base dei risultati ottenuti,
viene periodicamente aggiornato e revisionato il Product Backlog.

## Organizzazione

Il processo di sviluppo ha previsto i seguenti ruoli:
* Esperto del dominio, specialista che risponde a domande specifiche di settore
e aiuta a tradurre processi complessi in requisiti comprensibili. Il ruolo è stato
assunto da Federico De Leonardis
* Scrum Master, agisce da esperto del processo Scrum e da mediatore tra gli altri
due ruoli. Il ruolo è stato assunto da Margherita Zanchini
* Product Owner, che si occupa di redarre il Product Backlog e di verificare
l’adeguatezza del sistema realizzato. Il ruolo è stato assunto da Irene Sofia Lotti

## Strumenti adottati

Gli strumenti utilizzati sono i seguenti:
* `Git` per il versioning. Si è scelto di adottare la convenzione standardizzata
dei **Conventional Commits** per avere una chiara cronologia del progetto
* `Intellij IDEA` come IDE
* `Diagrammi UML` per progettare, visualizzare e documentare sistemi
e processi in modo chiaro e standardizzato
* `sbt` per build/test

## Test-Driven Development

È stato scelto di applicare il più possibile il Test-Driven Development (TDD),
con l'obiettivo di effettuare i test prima di realizzare il codice di produzione,
per minimizzare i costi di manutenzione e il rischio di fallimento del progetto.

Il funzionamento si basa su tre passaggi (ciclo Red-Green-Refactor) per ogni
funzionalità da aggiungere:
1. Red: si scrive un test unitario per una piccola parte di comportamento non
ancora impleemntata. Eseguendolo, il test fallisce.
2. Green: si scrive il codice minimo indispensabile per superare il test
precedentemente progettato, senza preoccuparsi di eleganza e ottimizzazione.
3. Refactor: si ripulisce il codice, migliorandolo e verificando che tutti i test
restino "verdi".

## Definition of Done

Un Product Backlog Item (User Story, Task o Bug) può essere considerato **"Done"** solo quando soddisfa tutti i seguenti criteri:

- Il codice è stato implementato rispettando le convenzioni e gli standard del team.
- Il codice è stato sottoposto a **Code Review** ed è stato approvato da almeno un altro sviluppatore.
- Tutti gli **Acceptance Criteria** definiti nell'item sono stati soddisfatti.
- I **test unitari** per le nuove funzionalità/modifiche sono stati scritti e superati.
- Non sono presenti bug bloccanti o critici noti introdotti dall'item.
- La documentazione tecnica (es. README, commenti) è stata aggiornata, se applicabile.
- Il **Product Owner** ha verificato che l'item risponda all'obiettivo concordato.