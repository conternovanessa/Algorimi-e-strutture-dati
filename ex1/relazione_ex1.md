# Relazione Esercizio 1
## 1. Introduzione
* Implementazione avanzata di Merge Sort e Quick Sort per ordinamento generico
* Sistema robusto di gestione record CSV con campi eterogenei
* Architettura ottimizzata per performance e precisione
* Analisi comparativa delle prestazioni su diversi tipi di dati
## 2. Strutture Dati e Design
* Struttura Record ottimizzata:
* id: identificatore univoco intero
* field1: stringa dinamica (1024 bytes)
* field2: valore intero
* field3: valore floating point
* field3_str: buffer per preservazione formato (32 bytes)
## 3. Implementazione Algoritmi
### 3.1 Merge Sort
* Implementazione ricorsiva con ottimizzazione della memoria
* Partizionamento bilanciato per garantire complessità O(n log n)
* Gestione efficiente delle copie temporanee dei dati
### 3.2 Quick Sort
* Implementazione con pivot dinamico
* Partizionamento ottimizzato per minimizzare scambi
* Gestione efficiente dei casi di elementi duplicati
* Complessità media O(n log n), worst case O(n²)
### 3.3 Sistema di Ordinamento Records
* Parser robusto con gestione errori
* Gestione efficiente della memoria con batch processing
* Sistema di timing preciso per ogni fase
* Preservazione dell'integrità dei dati floating point
## 4. Analisi delle Prestazioni
### 4.1 Overview Generale
Dataset: records.csv (20M records)
Test eseguiti su tutti i campi con entrambi gli algoritmi
### 4.2 Risultati Chiave
- Quick Sort più veloce in tutti gli scenari
- Performance migliore su dati numerici (field2, field3)
- Tempi di ordinamento:
- Quick Sort: 1-3.5 secondi
- Merge Sort: 3.5-4 secondi
### 4.3 Distribuzione Tempi
Lettura: 70-90% del tempo totale
Ordinamento: 5-15% del tempo totale
Scrittura: costante intorno ai 4-5 secondi
## 5. Conclusioni
* Sistema scalabile per grandi dataset
* Performance prevedibili e stabili
* Preservazione dell'integrità dei dati
* Trade-off ottimale tra memoria e velocità
