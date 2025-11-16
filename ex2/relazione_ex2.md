# Relazione Esercizio 2: Implementazione Edit Distance

## Indice
1. [Introduzione](#introduzione)
2. [Strutture Dati](#strutture-dati)
3. [Implementazione](#implementazione)
4. [Funzionalità Aggiuntive](#funzionalità-aggiuntive)
5. [Test](#test)
6. [Risultati dell'Esecuzione](#risultati-dellesecuzione)
7. [Makefile](#makefile)
8. [Conclusioni](#conclusioni)

## Introduzione
L'implementazione realizza un correttore ortografico basato sull'algoritmo di Edit Distance, con due versioni:
1. Implementazione ricorsiva ('edit_distance')
2. Implementazione con programmazione dinamica ('edit_distance_dyn')

Il sistema è ottimizzato attraverso:
- Organizzazione del dizionario in chunk per lunghezza
- Filtro preliminare per ridurre i calcoli
- Memorizzazione efficiente

## Strutture Dati
Sono state implementate due strutture principali:

```c:
typedef struct {
    char word[MAX_WORD_LENGTH];
    int distance;
} Suggestion;

typedef struct {
    char **words;
    int count;
    int capacity;
} DictionaryChunk;
```

## Implementazione

### Versione Ricorsiva
```c:
int edit_distance(const char *s1, const char *s2) {
    if (*s1 == '\0') return strlen(s2);
    if (*s2 == '\0') return strlen(s1);
    if (*s1 == *s2) {
        return edit_distance(s1 + 1, s2 + 1);
    }
    int dcanc = 1 + edit_distance(s1, s2 + 1);
    int dins = 1 + edit_distance(s1 + 1, s2);
    return dcanc < dins ? dcanc : dins;
}
```

L'algoritmo ricorsivo procede attraverso le seguenti fasi:

1. **Casi Base**:
   - Se la prima stringa è vuota, la distanza è la lunghezza della seconda
   - Se la seconda stringa è vuota, la distanza è la lunghezza della prima

2. **Caso di Caratteri Uguali**:
   - Se i caratteri correnti sono uguali, procede ricorsivamente con i caratteri successivi
   - Non incrementa la distanza in questo caso

3. **Caso di Caratteri Diversi**:
   - Calcola la distanza minima tra:
     - Cancellazione: rimuove un carattere dalla seconda stringa
     - Inserimento: rimuove un carattere dalla prima stringa
   - Aggiunge 1 alla distanza minima trovata

Questa versione, sebbene intuitiva, ha una complessità computazionale esponenziale O(2^n), poiché calcola ripetutamente le stesse sottostringhe senza memorizzazione.

### Versione Dinamica
```c:
int edit_distance_dyn(const char *s1, const char *s2) {
    static int memo[MAX_LEN][MAX_LEN];
    static const char *orig_s1 = NULL;
    static const char *orig_s2 = NULL;
    static int len1, len2;
}
```

L'algoritmo procede attraverso le seguenti fasi:

1. **Fase di Inizializzazione**:
   - Crea una matrice per memorizzare i risultati intermedi
   - Ogni cella memo[i][j] rappresenterà la distanza minima tra i prefissi s1[0..i] e s2[0..j]

2. **Calcolo delle Posizioni**:
   ```c:edit_distance.c
   int pos1 = len1 - strlen(s1);
   int pos2 = len2 - strlen(s2);
   ```
   - Determina la posizione corrente nelle stringhe

3. **Processo Ricorsivo con Memorizzazione**:
   ```c:
   if (*s1 == *s2) {
       memo[pos1][pos2] = edit_distance_dyn(s1 + 1, s2 + 1);
   } else {
       int dcanc = 1 + edit_distance_dyn(s1, s2 + 1);
       int dins = 1 + edit_distance_dyn(s1 + 1, s2);
       memo[pos1][pos2] = (dcanc < dins) ? dcanc : dins;
   }
   ```
   - Se i caratteri sono uguali, procede ricorsivamente
   - Altrimenti, calcola il minimo tra:
     - Cancellazione (dcanc)
     - Inserimento (dins)

4. **Riutilizzo dei Risultati**:
   ```c:edit_distance.c
   if (memo[pos1][pos2] != -1) {
       return memo[pos1][pos2];
   }
   ```
   - Se un risultato è già stato calcolato, lo restituisce direttamente
   - Evita calcoli ripetuti delle stesse sottostringhe

Questa implementazione riduce significativamente la complessità computazionale da O(2^n) della versione ricorsiva a O(mn), dove m e n sono le lunghezze delle stringhe.

## Funzionalità Aggiuntive

### Gestione del Testo
La funzione trim gestisce la pulizia del testo:
- Rimuove punteggiatura
- Converte in minuscolo
- Elimina spazi finali

### Ottimizzazioni
1. Filtro preliminare con can_be_within_distance
2. Organizzazione del dizionario in chunk per lunghezza
3. Terminazione anticipata della ricerca

## Test
Il sistema è stato testato con varie tipologie di input:
- Parole con errori comuni
- Casi limite
- Dizionari di diverse dimensioni

## Risultati dell'Esecuzione

Il programma è stato testato con un dizionario di 661562 parole, mostrando ottimi risultati nella correzione di vari tipi di errori. Ecco alcuni esempi significativi:

### Esempio 1: "cinqve"
Correzioni suggerite:
distanza = 2 -> cinque, cive
distanza = 3 -> ciane, cigne, cince, cinge, cinne, cinse, cinte, cin, ive

### Esempio 2: "perpeteva"
Correzioni suggerite:
distanza = 3 -> permetteva, perpendeva, perpetrava, perpetrera, perpetuava, perpetuera, perpetra, perpetua, perpetue, repeteva, ripeteva

### Esempio 3: "grande."
Correzioni suggerite:
distanza = 0 -> grande
distanza = 1 -> gande, grade, grane, rande
distanza = 2 -> brande, glande, grader, grance, grandi, granfe, grange, gronde, prande, grandeur, grandige, grandine, grandule, ande, gran

### Esempio 4: "domandrono"
Correzioni suggerite:
distanza = 1 -> domandarono
distanza = 2 -> domarono
distanza = 3 -> domandano, domandero, domandino, domando

### Esempio 5: "wita"
Correzioni suggerite:
distanza = 2 -> vita, aita, cita, dita, gita

## Makefile

Caratteristiche principali:
- Ottimizzazioni aggressive (-O3)
- Ottimizzazioni specifiche per l'architettura (-march=native)
- Warning completi (-Wall -Wextra)
- Supporto al debugging (-g)

Il Makefile gestisce:
- Compilazione separata dei moduli
- Gestione delle dipendenze
- Build dei test unitari con Unity framework
- Target specifici per compilazione e testing
- Pulizia degli artefatti di compilazione

## Conclusioni

L'implementazione realizzata offre un sistema robusto ed efficiente per la correzione ortografica, dimostrando:

1. Eccellenti prestazioni computazionali grazie a:
   - Organizzazione ottimizzata del dizionario in chunk
   - Implementazione dinamica dell'algoritmo di edit distance
   - Filtri preliminari per ridurre i calcoli

2. Alta qualità del codice attraverso:
   - Gestione efficiente della memoria
   - Strutture dati ottimizzate
   - Compilazione con warning stretti e ottimizzazioni

3. Risultati accurati dimostrati da:
   - Correzioni appropriate per errori comuni
   - Gestione efficace di varie tipologie di errori
   - Suggerimenti ordinati per rilevanza

4. Sistema scalabile che gestisce efficacemente:
   - Dizionari di grandi dimensioni (testato con 661562 parole)
   - Varie tipologie di errori ortografici
   - Multiple correzioni per ogni parola

L'implementazione soddisfa pienamente i requisiti iniziali, fornendo uno strumento affidabile e performante per la correzione ortografica.