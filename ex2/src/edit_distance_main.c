#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <ctype.h>
#include <time.h>
#include "../include/edit_distance.h"

typedef struct
{
    char word[MAX_WORD_LENGTH];
    int distance;
} Suggestion;

// Struttura per i chunk del dizionario basati sulla lunghezza
typedef struct
{
    char **words;
    int count;
    int capacity;
} DictionaryChunk;

// Funzione di confronto per qsort
int compare_suggestions(const void *a, const void *b)
{
    const Suggestion *sa = (const Suggestion *)a;
    const Suggestion *sb = (const Suggestion *)b;
    return sa->distance - sb->distance;
}

// Funzione di filtro preliminare migliorata
int can_be_within_distance(const char *s1, const char *s2, int max_distance)
{
    int len1 = strlen(s1);
    int len2 = strlen(s2);

    // Se la differenza di lunghezza è maggiore della distanza massima,
    // non possono essere entro quella distanza
    if (abs(len1 - len2) > max_distance)
        return 0;

    // Controllo dei prefissi e suffissi comuni
    int common_prefix = 0;
    int min_len = len1 < len2 ? len1 : len2;

    // Conta i caratteri uguali all'inizio
    while (common_prefix < min_len && s1[common_prefix] == s2[common_prefix])
    {
        common_prefix++;
    }

    // Se la lunghezza rimanente è minore o uguale a 2*max_distance,
    // potrebbe essere entro la distanza max_distance
    if (len1 - common_prefix + len2 - common_prefix <= 2 * max_distance)
    {
        return 1;
    }

    // Conta i caratteri uguali alla fine
    int common_suffix = 0;
    while (common_suffix < min_len - common_prefix &&
           s1[len1 - 1 - common_suffix] == s2[len2 - 1 - common_suffix])
    {
        common_suffix++;
    }

    // Se la lunghezza rimanente (escludendo prefissi e suffissi comuni)
    // è minore o uguale a 2*max_distance, potrebbe essere entro la distanza max_distance
    return (len1 - common_prefix - common_suffix + len2 - common_prefix - common_suffix <= 2 * max_distance);
}

void trim(char *str)
{
    char *dest = str;
    char *src = str;

    // Rimuovi punteggiatura e converti in minuscolo in un solo passaggio
    while (*src)
    {
        if (!ispunct(*src))
        {
            *dest = tolower(*src);
            dest++;
        }
        src++;
    }
    *dest = '\0';

    // Rimuovi spazi finali
    while (dest > str && isspace(*(dest - 1)))
    {
        dest--;
        *dest = '\0';
    }
}

int main(int argc, char *argv[])
{
    if (argc != 3)
    {
        printf("Utilizzo: %s <file_dizionario> <file_testo>\n", argv[0]);
        return 1;
    }

    FILE *dict_file = fopen(argv[1], "r");
    if (!dict_file)
    {
        printf("Errore nell'apertura del file dizionario\n");
        return 1;
    }

    FILE *text_file = fopen(argv[2], "r");
    if (!text_file)
    {
        printf("Errore nell'apertura del file di testo\n");
        fclose(dict_file);
        return 1;
    }

    // Inizializza i chunk del dizionario basati sulla lunghezza
    DictionaryChunk *chunks = (DictionaryChunk *)calloc(MAX_WORD_LENGTH + 1, sizeof(DictionaryChunk));
    if (!chunks)
    {
        printf("Errore di allocazione memoria per i chunk\n");
        fclose(dict_file);
        fclose(text_file);
        return 1;
    }

    // Inizializza la capacità iniziale per ogni chunk
    for (int i = 0; i <= MAX_WORD_LENGTH; i++)
    {
        chunks[i].capacity = 100; // Capacità iniziale per ogni chunk
        chunks[i].words = (char **)malloc(chunks[i].capacity * sizeof(char *));
        chunks[i].count = 0;
        if (!chunks[i].words)
        {
            printf("Errore di allocazione memoria per chunk[%d]\n", i);
            // Libera la memoria già allocata
            for (int j = 0; j < i; j++)
            {
                free(chunks[j].words);
            }
            free(chunks);
            fclose(dict_file);
            fclose(text_file);
            return 1;
        }
    }

    // Carica il dizionario in memoria, organizzato per lunghezza
    char dict_word[MAX_WORD_LENGTH];
    int total_words = 0;

    while (fgets(dict_word, MAX_WORD_LENGTH, dict_file))
    {
        trim(dict_word);
        int len = strlen(dict_word);

        if (len > 0 && len <= MAX_WORD_LENGTH)
        {
            // Espandi il chunk se necessario
            if (chunks[len].count >= chunks[len].capacity)
            {
                chunks[len].capacity *= 2;
                chunks[len].words = (char **)realloc(chunks[len].words,
                                                     chunks[len].capacity * sizeof(char *));
                if (!chunks[len].words)
                {
                    printf("Errore di allocazione memoria durante l'espansione\n");
                    // Cleanup
                    for (int i = 0; i <= MAX_WORD_LENGTH; i++)
                    {
                        for (int j = 0; j < chunks[i].count; j++)
                        {
                            free(chunks[i].words[j]);
                        }
                        free(chunks[i].words);
                    }
                    free(chunks);
                    fclose(dict_file);
                    fclose(text_file);
                    return 1;
                }
            }

            chunks[len].words[chunks[len].count] = strdup(dict_word);
            chunks[len].count++;
            total_words++;
        }
    }

    fclose(dict_file);

    printf("Dizionario caricato: %d parole\n", total_words);

    char word[MAX_WORD_LENGTH];
    char word_clean[MAX_WORD_LENGTH];

    while (fscanf(text_file, "%s", word) == 1)
    {
        strcpy(word_clean, word);
        trim(word_clean);
        int word_len = strlen(word_clean);

        printf("\nParola analizzata: %s\n", word);
        printf("Correzioni suggerite:\n");

        // Allocazione per i suggerimenti
        Suggestion *suggestions = (Suggestion *)malloc(MAX_SUGGESTIONS * sizeof(Suggestion));
        if (!suggestions)
        {
            printf("Errore di allocazione memoria\n");
            break;
        }

        int suggestion_count = 0;
        int max_distance_found = 3; // Inizialmente consideriamo distanze fino a 3

        // Analizziamo i chunk in ordine di differenza di lunghezza crescente
        for (int diff = 0; diff <= 3; diff++)
        {
            // Analizziamo prima il chunk con lunghezza word_len + diff (se esiste)
            if (word_len + diff <= MAX_WORD_LENGTH)
            {
                for (int i = 0; i < chunks[word_len + diff].count; i++)
                {
                    // Filtro preliminare rapido
                    if (!can_be_within_distance(word_clean, chunks[word_len + diff].words[i], 3))
                        continue;

                    // Calcola la distanza effettiva
                    int distance = edit_distance_dyn(word_clean, chunks[word_len + diff].words[i]);

                    if (distance <= 3)
                    {
                        // Se abbiamo già MAX_SUGGESTIONS e questa distanza è maggiore della massima trovata,
                        // non la aggiungiamo
                        if (suggestion_count >= MAX_SUGGESTIONS && distance >= max_distance_found)
                        {
                            continue;
                        }

                        // Aggiungi o sostituisci la suggestione
                        if (suggestion_count < MAX_SUGGESTIONS)
                        {
                            strcpy(suggestions[suggestion_count].word, chunks[word_len + diff].words[i]);
                            suggestions[suggestion_count].distance = distance;
                            suggestion_count++;
                        }
                        else if (distance < max_distance_found)
                        {
                            // Sostituisci direttamente il suggerimento con la distanza maggiore
                            strcpy(suggestions[MAX_SUGGESTIONS - 1].word, chunks[word_len + diff].words[i]);
                            suggestions[MAX_SUGGESTIONS - 1].distance = distance;
                        }
                    }
                }
            }

            // Se diff è 0, abbiamo già analizzato l'unico chunk (quello con lunghezza word_len)
            // Altrimenti, analizziamo anche il chunk con lunghezza word_len - diff (se esiste)
            if (diff > 0 && word_len - diff > 0)
            {
                for (int i = 0; i < chunks[word_len - diff].count; i++)
                {
                    // Filtro preliminare rapido
                    if (!can_be_within_distance(word_clean, chunks[word_len - diff].words[i], 3))
                        continue;

                    // Calcola la distanza effettiva
                    int distance = edit_distance_dyn(word_clean, chunks[word_len - diff].words[i]);

                    if (distance <= 3)
                    {
                        // Se abbiamo già MAX_SUGGESTIONS e questa distanza è maggiore della massima trovata,
                        // non la aggiungiamo
                        if (suggestion_count >= MAX_SUGGESTIONS && distance >= max_distance_found)
                        {
                            continue;
                        }

                        // Aggiungi o sostituisci la suggestione
                        if (suggestion_count < MAX_SUGGESTIONS)
                        {
                            strcpy(suggestions[suggestion_count].word, chunks[word_len - diff].words[i]);
                            suggestions[suggestion_count].distance = distance;
                            suggestion_count++;
                        }
                        else if (distance < max_distance_found)
                        {
                            // Sostituisci direttamente il suggerimento con la distanza maggiore
                            strcpy(suggestions[MAX_SUGGESTIONS - 1].word, chunks[word_len - diff].words[i]);
                            suggestions[MAX_SUGGESTIONS - 1].distance = distance;
                        }
                    }
                }
            }

            // Ottimizzazione: se abbiamo già MAX_SUGGESTIONS con distanza < diff,
            // possiamo terminare in anticipo perché non troveremo suggerimenti migliori
            if (suggestion_count >= MAX_SUGGESTIONS && max_distance_found < diff)
            {
                break;
            }
        }

        // Ordinamento finale usando qsort
        qsort(suggestions, suggestion_count, sizeof(Suggestion), compare_suggestions);

        // Stampa i suggerimenti raggruppati per distanza
        if (suggestion_count > 0)
        {
            int current_distance = -1;

            for (int i = 0; i < suggestion_count; i++)
            {
                // Se troviamo una nuova distanza, stampiamo l'intestazione
                if (suggestions[i].distance != current_distance)
                {
                    current_distance = suggestions[i].distance;
                    printf("distanza = %d -> ", current_distance);
                }
                else
                {
                    // Altrimenti, aggiungiamo un separatore
                    printf(", ");
                }

                // Stampa la parola
                printf("%s", suggestions[i].word);

                // Se è l'ultima parola o la prossima ha una distanza diversa, aggiungi una nuova riga
                if (i == suggestion_count - 1 || suggestions[i + 1].distance != current_distance)
                {
                    printf("\n");
                }
            }
        }

        free(suggestions);
    }

    // Libera la memoria del dizionario
    for (int i = 0; i <= MAX_WORD_LENGTH; i++)
    {
        for (int j = 0; j < chunks[i].count; j++)
        {
            free(chunks[i].words[j]);
        }
        free(chunks[i].words);
    }
    free(chunks);

    fclose(text_file);
    return 0;
}
