CC=gcc
CFLAGS=-I./include -I./unity -Wall -Wextra -O3 -march=native -pipe
DEPS=include/sort.h
SRC_DIR=src
TEST_DIR=test
BIN_DIR=bin

OBJ=$(SRC_DIR)/sort.o $(SRC_DIR)/sort_records.o
TEST_OBJ=$(SRC_DIR)/sort.o $(TEST_DIR)/test_sort.o test/unity.o

.PHONY: all clean test

all: $(BIN_DIR)/main_ex1 $(BIN_DIR)/test_sort

$(BIN_DIR):
	mkdir -p $(BIN_DIR)

$(BIN_DIR)/main_ex1: $(OBJ) | $(BIN_DIR)
	$(CC) -o $@ $^ $(CFLAGS)

$(BIN_DIR)/test_sort: $(TEST_OBJ) | $(BIN_DIR)
	$(CC) -o $@ $^ $(CFLAGS)

%.o: %.c $(DEPS)
	$(CC) -c -o $@ $< $(CFLAGS)

test/unity.o: test/unity.c test/unity.h
	$(CC) -c -o test/unity.o test/unity.c $(CFLAGS)

test: $(BIN_DIR)/test_sort
	./$(BIN_DIR)/test_sort

clean:
	rm -f $(SRC_DIR)/*.o $(TEST_DIR)/*.o $(BIN_DIR)/*