# Makefile per il progetto

# Variabili
SRC_DIR = src/main/java
TEST_DIR = src/test/java
BUILD_DIR = build
LIB_DIR = lib
CLASSPATH = $(BUILD_DIR):$(LIB_DIR)/junit-4.13.2.jar:$(LIB_DIR)/hamcrest-core-1.3.jar
DATA_FILE = /home/febby/laboratorio-algoritmi-2023-2024/.vscode/data/italian_dist_graph.csv

# Comandi
JAVAC = javac
JAVA = java
MKDIR = mkdir -p

# Target principali
all: compile test_compile

compile: $(BUILD_DIR)
	$(JAVAC) -d $(BUILD_DIR) -cp $(CLASSPATH) $(SRC_DIR)/priorityqueue/*.java
	$(JAVAC) -d $(BUILD_DIR) -cp $(CLASSPATH):$(BUILD_DIR) $(SRC_DIR)/graph/*.java

test_compile: compile
	$(JAVAC) -d $(BUILD_DIR) -cp $(CLASSPATH) $(TEST_DIR)/priorityqueue/*.java
	$(JAVAC) -d $(BUILD_DIR) -cp $(CLASSPATH) $(TEST_DIR)/graph/*.java

# Esercizio 3 - PriorityQueue
test_queue: test_compile
	$(JAVA) -cp $(CLASSPATH) org.junit.runner.JUnitCore priorityqueue.PriorityQueueTest

# Esercizio 4 - Graph
test_graph: test_compile
	$(JAVA) -cp $(CLASSPATH) org.junit.runner.JUnitCore graph.GraphTest

# Esercizio 4 - Prim
test_prim: test_compile
	$(JAVA) -cp $(CLASSPATH) org.junit.runner.JUnitCore graph.TestPrim

run_prim: compile
	$(JAVA) -cp $(BUILD_DIR) graph.Prim $(DATA_FILE)

# Target generici
run: run_prim

# Test in ordine: prima PriorityQueue, poi Graph, poi Prim
test: test_queue test_graph test_prim

clean:
	rm -rf $(BUILD_DIR)

$(BUILD_DIR):
	$(MKDIR) $(BUILD_DIR)
