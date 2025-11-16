CC=gcc

# Aggiungi le ottimizzazioni ai flag di compilazione
CFLAGS=-I./include -Wall -Wextra -g -O3 -march=native

# Aggiungi il percorso di Unity ai flag di compilazione
UNITY_DIR=./test
UNITY_CFLAGS=$(CFLAGS) -I$(UNITY_DIR)

DEPS=include/edit_distance.h

OBJ=src/edit_distance.o src/edit_distance_main.o

.PHONY: all clean test

all: bin/main_ex2 bin/test_ex2

bin/main_ex2: $(OBJ)
	$(CC) -o $@ $^ $(CFLAGS)

# Modificato per includere unity.o dalla cartella test
bin/test_ex2: test/test_edit_distance.o src/edit_distance.o test/unity.o
	$(CC) -o $@ $^ $(UNITY_CFLAGS)

test/unity.o: test/unity.c test/unity.h test/unity_internals.h
	$(CC) -c -o $@ $< $(UNITY_CFLAGS)

test/test_edit_distance.o: test/test_edit_distance.c $(DEPS)
	$(CC) -c -o $@ $< $(UNITY_CFLAGS)

%.o: %.c $(DEPS)
	$(CC) -c -o $@ $< $(CFLAGS)

clean:
	rm -f src/*.o test/*.o bin/main_ex2 bin/test_ex2

# Target per eseguire i test
test: bin/test_ex2
	./bin/test_ex2
