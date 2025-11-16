#ifndef EDIT_DISTANCE_H
#define EDIT_DISTANCE_H

#define MAX_WORD_LENGTH 30 // Lunghezza massima di una parola
#define MAX_SUGGESTIONS 20 // Numero massimo di correzioni suggerite

int edit_distance(const char *s1, const char *s2);
int edit_distance_dyn(const char *s1, const char *s2);

#endif