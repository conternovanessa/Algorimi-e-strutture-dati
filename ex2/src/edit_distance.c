#include "../include/edit_distance.h"
#include <string.h>
#include <limits.h>

int edit_distance(const char *s1, const char *s2)
{   
    // Casi base
    if (*s1 == '\0')
        return strlen(s2);
    if (*s2 == '\0')
        return strlen(s1);
    
    // Calcolo della distanza
    if (*s1 == *s2)
    {
        return edit_distance(s1 + 1, s2 + 1);
    }

    int dcanc = 1 + edit_distance(s1, s2 + 1);
    int dins = 1 + edit_distance(s1 + 1, s2);

    return dcanc < dins ? dcanc : dins;
}

int edit_distance_dyn(const char *s1, const char *s2)
{
    static int memo[MAX_WORD_LENGTH][MAX_WORD_LENGTH];
    static const char *orig_s1 = NULL;
    static const char *orig_s2 = NULL;
    static int len1, len2;

    // Verifica se è una nuova chiamata con stringhe diverse
    if (s1 != orig_s1 + (orig_s1 ? strlen(orig_s1) - strlen(s1) : 0) ||
        s2 != orig_s2 + (orig_s2 ? strlen(orig_s2) - strlen(s2) : 0))
    {
        // Nuova chiamata, reinizializza la matrice
        memset(memo, -1, sizeof(memo));
        orig_s1 = s1;
        orig_s2 = s2;
        len1 = strlen(s1);
        len2 = strlen(s2);
    }

    // Casi base
    if (*s1 == '\0')
        return strlen(s2);
    if (*s2 == '\0')
        return strlen(s1);

    // Calcolo delle posizioni nella matrice
    int pos1 = len1 - strlen(s1);
    int pos2 = len2 - strlen(s2);

    // Controllo se il risultato è già in memoria
    if (memo[pos1][pos2] != -1)
    {
        return memo[pos1][pos2];
    }

    // Calcolo della distanza
    if (*s1 == *s2)
    {
        memo[pos1][pos2] = edit_distance_dyn(s1 + 1, s2 + 1);
    }
    else
    {
        int dcanc = 1 + edit_distance_dyn(s1, s2 + 1);
        int dins = 1 + edit_distance_dyn(s1 + 1, s2);
        memo[pos1][pos2] = (dcanc < dins) ? dcanc : dins;
    }

    return memo[pos1][pos2];
}
