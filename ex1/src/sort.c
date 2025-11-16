#include <string.h>
#include <stdlib.h>
#include <stdio.h>
#include <stddef.h>
#include "../include/sort.h"

void swap(void *elem1, void *elem2, size_t size)
{
    char *temp = malloc(size);  // Allocazione dinamica di memoria temporanea della dimensione size
    memcpy(temp, elem1, size);  // Copia contenuto di memoria di elem1 in temp
    memcpy(elem1, elem2, size); // Copia contenuto di elem2 in elem1 di conseguenza al momento elem1 vecchio è perso
    memcpy(elem2, temp, size);  // Copiamo contenuto di temp in elem2
    free(temp);                 // Molto importante perché devo liberare la memoria precedentemente allocata
}

int partition(void *base, size_t nitems, size_t size, int (*compar)(const void *, const void *))
{
    /*PARTITION(A[1 … n])
     *    i← 2, j←n
     *   while i≤j do
     *       if(A[i]≤ A[1] then
     *           i ← i+1
     *       else
     *           if A[j] > A[1] then
     *               j ← j-1
     *           else
     *               scambia A[i] con A[j]
     *                i ← i+1, j ← j-1
     *           end if
     *       end if
     *   end while
     *   scambia A[1] con A[j]
     *   return j
     */
    char *arr = (char *)base;
    int i = 1;          // Parte da 1
    int j = nitems - 1; // Ultimo elemento è nitems-1

    while (i <= j)
    {
        while (i <= j && compar(arr + i * size, arr) <= 0)
        {
            i++;
        }
        while (i <= j && compar(arr + j * size, arr) > 0)
        {
            j--;
        }
        if (i < j)
        {
            swap(arr + i * size, arr + j * size, size);
            i++;
            j--;
        }
    }

    swap(arr, arr + j * size, size); // Scambia con il primo elemento
    return j;
}

void merge(void *base, size_t middle, size_t nitems, size_t size, int (*compar)(const void *, const void *))
{
    /*   merge(A,f,m,l)                  f=first, m = middle, l =last
     *      i, j, k ← f, m + 1, 1
     *      while i ≤ m ∧ j ≤ l do
     *          if A[i] ≤ A[j] then
     *              B[k] ← A[i]
     *              i ← i + 1
     *          else
     *               B[k] ← A[j]
     *              j ← j + 1
     *          end if
     *          k ← k + 1
     *      end while
     *       if i ≤ m then
     *          B[k..k + m − i] ← A[i..m]
     *      else
     *          B[k..k + l − j] ← A[j..l]
     *      end if
     *      A[f, l] ← B[1..l − f + 1]
     */
    char *arr = (char *)base;
    size_t i = 0;      // Deve partire da 0
    size_t m = middle; // indice seconda metà
    size_t k = 0;      // indice per array temporaneo

    char *temp = malloc(nitems * size);

    // Ciclo principale del merge
    while (i < middle && m < nitems)
    {
        if (compar(arr + i * size, arr + m * size) <= 0)
        {
            memcpy(temp + k * size, arr + i * size, size);
            i++;
        }
        else
        {
            memcpy(temp + k * size, arr + m * size, size);
            m++;
        }
        k++;
    }

    while (i < middle)
    {
        memcpy(temp + k * size, arr + i * size, size);
        i++;
        k++;
    }

    while (m < nitems)
    {
        memcpy(temp + k * size, arr + m * size, size);
        m++;
        k++;
    }

    memcpy(arr, temp, nitems * size);
    free(temp);
}

void quick_sort(void *base, size_t nitems, size_t size, int (*compar)(const void *, const void *))
{
    /*  *base = è un puntatore al primo elemento dell'array da ordinare;
        nitems =  è il numero di elementi nell'array da ordinare;
        size = è la dimensione in bytes di ogni elemento dell'array;
        * compar = è il criterio secondo cui ordinare i dati
    * QUICK SORT (A[1 ... n])                   > n = size;
    *   if n >1 then
    *       p <- PARTITION(A[1 ... n])          > scelta del perno e PARTITION restituisce un elemento dell'array
    *       if p>2 then
    *           QUICK-SORT(A[1 ... p-1])
    *       end if
    *       if p < n-1 then
    *           QUICK-SORT(A[p+1 ... n)
    *       end if
    *   end if
    */
    if (nitems <= 1)
        return; // Caso base

    // Esegui partition
    int pivot_idx = partition(base, nitems, size, compar);

    // Ordina sottovettore sinistro
    quick_sort(base, pivot_idx, size, compar);

    // Ordina sottovettore destro
    quick_sort((char *)base + (pivot_idx + 1) * size, nitems - pivot_idx - 1, size, compar);
}

void merge_sort(void *base, size_t nitems, size_t size, int (*compar)(const void *, const void *))
{
    /* merge_sort(A[1 ... n])
     *      if ( n>1 ) then
     *          m <- n/2
     *          merge_sort(A[1 ... m])
     *          merge_sort(A[m+1 ... n])
     *          merge(A,1,m,n)
     */
    if (nitems > 1)
    {
        size_t middle = nitems / 2;                                              // divisione senza resto e arrotonadamento in eccesso : 13/2 = 7
        merge_sort(base, middle, size, compar);                                  // prima metà
        merge_sort((char *)base + middle * size, nitems - middle, size, compar); // seconda metà ha il primo elemento calcolato con cast di base(1) + middle * size il *size serve per il calcolodell'indirizzo
        merge(base, middle, nitems, size, compar);
    }
}