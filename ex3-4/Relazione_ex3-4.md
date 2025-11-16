# Relazione Esercizio 3 e 4: Priority Queue e Algoritmo di Prim

## Indice
1. [Analisi dell'Implementazione Priority Queue](#analisi-dellimplementazione-priority-queue)
   - [Struttura dell'Interfaccia](#1-struttura-dellinterfaccia)
   - [Implementazione](#2-implementazione)
     - [Strutture Dati Utilizzate](#21-strutture-dati-utilizzate)
     - [Metodi Principali](#22-metodi-principali)
     - [Metodi Ausiliari](#23-metodi-ausiliari)
   - [Test Suite](#3-test-suite)
   - [Punti di Forza](#4-punti-di-forza)
   - [Possibili Miglioramenti](#5-possibili-miglioramenti)
   - [Conclusioni Priority Queue](#6-conclusioni)

2. [Analisi dell'Implementazione Grafo e Algoritmo di Prim](#analisi-dellimplementazione-grafo-e-algoritmo-di-prim)
   - [Struttura del Grafo](#7-struttura-del-grafo)
     - [Interfacce](#71-interfacce)
     - [Implementazione del Grafo](#72-implementazione-del-grafo)
   - [Algoritmo di Prim](#8-algoritmo-di-prim)
     - [Implementazione](#81-implementazione)
     - [Caratteristiche dell'Implementazione](#82-caratteristiche-dellimplementazione)
   - [Test Suite](#9-test-suite)
   - [Applicazione Pratica](#10-applicazione-pratica)
   - [Punti di Forza](#11-punti-di-forza)
   - [Possibili Miglioramenti](#12-possibili-miglioramenti)
   - [Conclusioni Grafo e Prim](#13-conclusioni)

3. [Istruzioni di Esecuzione](#istruzioni-di-esecuzione)
   - [Esercizio 3](#per-eseguire-lesericizio-3)
   - [Esercizio 4](#per-eseguire-lesericizio-4)

# Analisi dell'Implementazione Priority Queue

## 1. Struttura dell'Interfaccia

L'interfaccia `AbstractQueue<E>` definisce le operazioni fondamentali per una coda con priorità:

- `empty()`: Verifica se la coda è vuota (O(1))
- `push(E e)`: Inserisce un nuovo elemento (O(logN))
- `top()`: Restituisce l'elemento con priorità maggiore (O(1))
- `pop()`: Rimuove l'elemento con priorità maggiore (O(logN))
- `contains(E e)`: Verifica la presenza di un elemento (O(1))
- `remove(E e)`: Rimuove un elemento specifico (O(logN))

## 2. Implementazione

### 2.1 Strutture Dati Utilizzate

La classe `PriorityQueue<E>` utilizza tre campi principali:

1. `ArrayList<E> heap`: Memorizza gli elementi in un heap binario
2. `HashMap<E, Integer> positions`: Mantiene le posizioni degli elementi nell'heap
3. `Comparator<E> comparator`: Definisce l'ordinamento degli elementi

### 2.2 Metodi Principali

#### push(E e)
- Controlla elementi null e duplicati
- Aggiunge l'elemento in fondo all'heap
- Aggiorna la mappa delle posizioni
- Riorganizza l'heap con bubbleUp
- Complessità: O(logN)

#### pop()
- Rimuove l'elemento radice
- Sposta l'ultimo elemento in radice
- Riorganizza l'heap con bubbleDown
- Gestisce correttamente il caso di heap vuoto
- Complessità: O(logN)

#### remove(E e)
- Localizza l'elemento usando la HashMap
- Sostituisce con l'ultimo elemento
- Riorganizza con bubbleUp e bubbleDown
- Complessità: O(logN)

### 2.3 Metodi Ausiliari

#### bubbleUp(int index)
- Confronta con il genitore e scambia se necessario
- Mantiene la proprietà dell'heap minimo
- Aggiorna la mappa delle posizioni

#### bubbleDown(int index)
- Confronta con i figli e scambia con il minore
- Mantiene la proprietà dell'heap minimo
- Aggiorna la mappa delle posizioni

## 3. Test Suite

La test suite è completa e verifica:

### 3.1 Funzionalità Base
- Operazioni su coda vuota
- Inserimento e rimozione base
- Gestione elementi null

### 3.2 Casi Complessi
- Mantenimento dell'ordine dell'heap
- Rimozione di elementi specifici
- Reinserimento dopo rimozione

### 3.3 Casi Edge
- Operazioni su coda vuota
- Rimozione dell'ultimo elemento
- Gestione di elementi duplicati

## 4. Punti di Forza

1. **Efficienza**: 
   - Uso di HashMap per `contains()` in O(1)
   - Operazioni principali in O(logN)

2. **Robustezza**:
   - Gestione corretta di null e casi edge
   - Mantenimento consistente della mappa positions

3. **Flessibilità**:
   - Utilizzo di Comparator per ordinamento personalizzabile
   - Supporto per tipi generici

## 5. Possibili Miglioramenti

1. **Documentazione**:
   - Aggiungere JavaDoc per i metodi pubblici
   - Documentare le invarianti della struttura dati

2. **Funzionalità**:
   - Aggiungere metodo size()
   - Implementare iteratore
   - Supporto per serializzazione

3. **Performance**:
   - Preallocazione della capacità iniziale
   - Ottimizzazione della gestione della memoria

## 6. Conclusioni

L'implementazione fornisce una robusta ed efficiente coda con priorità, con particolare attenzione alla gestione degli errori e ai casi edge. La combinazione di ArrayList e HashMap permette di ottenere le complessità computazionali ottimali per tutte le operazioni richieste.

## Per eseguire l'esericizio 3:

make ex3
make test-ex3

# Analisi dell'Implementazione Grafo e Algoritmo di Prim

## 7. Struttura del Grafo

### 7.1 Interfacce

#### AbstractEdge<V, L>
- `getStart()`: Restituisce il nodo di partenza
- `getEnd()`: Restituisce il nodo di arrivo
- `getLabel()`: Restituisce l'etichetta dell'arco

#### AbstractGraph<V, L>
Definisce le operazioni fondamentali con relative complessità:
- Operazioni O(1): `isDirected()`, `isLabelled()`, `addNode()`, `addEdge()`, `containsNode()`, `containsEdge()`
- Operazioni O(N): `removeNode()`, `numEdges()`, `getNodes()`, `getEdges()`
- Operazioni sui vicini O(1): `getNeighbours()`, `getLabel()`

### 7.2 Implementazione del Grafo

La classe `Graph<V, L>` utilizza:
- `Map<V, Map<V,L>> adjacencyMap`: Mappa di adiacenza per rappresentare il grafo
- Supporto per grafi diretti e non diretti
- Supporto per grafi etichettati e non etichettati

#### Caratteristiche principali:
1. **Flessibilità**:
   - Gestione uniforme di grafi diretti e non diretti
   - Supporto per etichette di tipo generico

2. **Efficienza**:
   - Uso di HashMap per accesso O(1) ai nodi e archi
   - Ottimizzazione delle operazioni sui vicini

3. **Consistenza**:
   - Mantenimento automatico della bidirezionalità per grafi non diretti
   - Gestione coerente delle etichette

## 8. Algoritmo di Prim

### 8.1 Implementazione

La classe `Prim` implementa l'algoritmo per trovare la foresta ricoprente minima:

```java
public static <V, L extends Number> Collection<AbstractEdge<V, L>> minimumSpanningForest(Graph<V, L> graph)
```

#### Componenti chiave:
1. **Strutture dati**:
   - `Set<V> visited`: Tiene traccia dei nodi visitati
   - `List<AbstractEdge<V, L>> forest`: Raccoglie gli archi della foresta
   - `PriorityQueue<AbstractEdge<V, L>>`: Gestisce gli archi candidati

2. **Metodi ausiliari**:
   - `processComponent()`: Elabora una componente connessa
   - `addEdgesToPQ()`: Aggiunge archi candidati alla coda

### 8.2 Caratteristiche dell'Implementazione

1. **Gestione componenti multiple**:
   - Supporto per grafi disconnessi
   - Creazione di una foresta ricoprente minima

2. **Generalità**:
   - Supporto per qualsiasi tipo numerico di peso
   - Utilizzo di `Number` e `doubleValue()` per confronti

3. **Efficienza**:
   - Uso di PriorityQueue per selezione efficiente
   - Complessità O(E log V)

## 9. Test Suite

### 9.1 Test del Grafo

La classe `GraphTest` verifica:
- Creazione e proprietà base del grafo
- Operazioni su nodi e archi
- Gestione dei vicini
- Consistenza delle etichette

### 9.2 Test dell'Algoritmo di Prim

La classe `PrimTest` verifica:
- Calcolo foresta ricoprente minima
- Gestione grafi disconnessi
- Casi limite (grafo vuoto, singolo nodo)
- Correttezza dei pesi totali

## 10. Applicazione Pratica

Il metodo `main` implementa:
- Lettura di un grafo da file CSV
- Calcolo della foresta ricoprente minima
- Output di statistiche:
  - Numero di nodi
  - Numero di archi
  - Peso totale in km

## 11. Punti di Forza

1. **Robustezza**:
   - Gestione completa dei casi edge
   - Validazione degli input
   - Test completi

2. **Modularità**:
   - Separazione chiara delle responsabilità
   - Interfacce ben definite
   - Riutilizzabilità dei componenti

3. **Performance**:
   - Strutture dati ottimizzate
   - Complessità algoritmica ottimale
   - Gestione efficiente della memoria

## 12. Possibili Miglioramenti

1. **Funzionalità**:
   - Implementazione di altri algoritmi su grafi
   - Supporto per serializzazione
   - Metodi di utility per analisi del grafo

2. **Performance**:
   - Parallelizzazione per grafi molto grandi
   - Ottimizzazione della memoria per grafi sparsi
   - Caching dei risultati intermedi

3. **Usabilità**:
   - Builder pattern per costruzione del grafo
   - Migliore gestione degli errori
   - Logging delle operazioni

## 13. Conclusioni

L'implementazione fornisce una solida base per la gestione di grafi e il calcolo di foreste ricoprenti minime. La combinazione di strutture dati efficienti e un'implementazione robusta dell'algoritmo di Prim permette di gestire efficacemente sia grafi piccoli che grandi, connessi o disconnessi.

## Per eseguire l'esericizio 4:

make all oppure se è già stato fatto il make ex3 si può utilizzare make ex4
make test-ex4
make run-prim per l'esecuzione del file italian_dist_graph.csv 

ATTENZIONE: per eseguire il file italian_sit_graph.csv bisogna modificare il path nella classe Prim.java con il path di dove è posizionato il file.

Conterno:   /home/vconterno/laboratorio-algoritmi-2023-2024/data/italian_dist_graph.csv
Delia:      /home/data/italian_dist_graph.csv
Ditto:      /home/fil123456w/Data/italian_dist_graph.csv