#ifndef SORT_H_cvdfdfcvdfdf
#define SORT_H_cvdfdfcvdfdf

#include <stddef.h>
#include <ctype.h>

void merge_sort(void *base, size_t nitems, size_t size, int (*compar)(const void *, const void *));
/**
 * @brief Ordina un array utilizzando l'algoritmo Merge Sort.
 *
 * Merge Sort è un algoritmo di ordinamento efficiente e stabile che utilizza il paradigma "divide et impera".
 * L'array viene diviso ricorsivamente in due metà, ordinate separatamente, e poi fuse in un unico array ordinato.
 *
 * @param base Puntatore al primo elemento dell'array da ordinare.
 * @param nitems Numero di elementi nell'array.
 * @param size Dimensione in byte di ogni elemento dell'array.
 * @param compar Funzione di confronto che definisce l'ordinamento.
 *               Deve restituire un valore negativo se il primo argomento è "minore" del secondo,
 *               zero se sono "uguali", e un valore positivo se il primo argomento è "maggiore" del secondo.
 *
 * @note La funzione di confronto `compar` deve essere compatibile con la firma richiesta da `qsort` della libreria standard C.
 *          (Avere una firma specifica = cioè deve accettare determinati tipi di parametri e restituire un determinato tipo di valore)
 * @note Merge Sort ha una complessità temporale di O(n log n) nel caso peggiore e medio.
 */

void quick_sort(void *base, size_t nitems, size_t size, int (*compar)(const void *, const void *));
/**
 * @brief Ordina un array utilizzando l'algoritmo Quick Sort.
 *
 * Quick Sort è un algoritmo di ordinamento efficiente che utilizza il paradigma "divide et impera".
 * L'array viene partizionato attorno a un "pivot", e i sottoarray risultanti vengono ordinati ricorsivamente.
 *
 * @param base Puntatore al primo elemento dell'array da ordinare.
 * @param nitems Numero di elementi nell'array.
 * @param size Dimensione in byte di ogni elemento dell'array.
 * @param compar Funzione di confronto che definisce l'ordinamento.
 *               Deve restituire un valore negativo se il primo argomento è "minore" del secondo,
 *               zero se sono "uguali", e un valore positivo se il primo argomento è "maggiore" del secondo.
 *
 * @note La funzione di confronto `compar` deve essere compatibile con la firma richiesta da `qsort` della libreria standard C.
 * @note Quick Sort ha una complessità temporale media di O(n log n), ma nel caso peggiore può degradare a O(n^2).
 *       Tuttavia, nella pratica è spesso più veloce di altri algoritmi come Merge Sort grazie alle sue ottimizzazioni.
 */

#endif