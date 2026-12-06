# Dossiers
SRC_DIR = src
TEST_DIR = test
OUT_DIR = out
LIB_DIR = lib

# Nom du jar et classe principale
MAIN_CLASS = Main
JAR_NAME = bike-sharing.jar
JUNIT_JAR = $(LIB_DIR)/junit-platform-console-standalone-1.9.3.jar

# Classpath séparateur selon OS
ifeq ($(OS),Windows_NT)
    CP = ;
    MKDIR = if not exist $(OUT_DIR) mkdir $(OUT_DIR)
    RM = if exist $(OUT_DIR) rmdir /S /Q $(OUT_DIR)
else
    CP = :
    MKDIR = mkdir -p $(OUT_DIR)
    RM = rm -rf $(OUT_DIR)
endif

# Liste des fichiers source et test
SRC_FILES = $(wildcard $(SRC_DIR)/*.java) $(wildcard $(SRC_DIR)/exception/*.java) \
            $(wildcard $(SRC_DIR)/model/*.java) $(wildcard $(SRC_DIR)/service/*.java) \
            $(wildcard $(SRC_DIR)/simulation/*.java)

TEST_FILES = $(wildcard $(TEST_DIR)/model/*.java) $(wildcard $(TEST_DIR)/service/*.java)

# ===============================
# Targets
# ===============================

# Compilation principale
all: compile

compile:
	$(MKDIR)
	javac -encoding UTF-8 -d $(OUT_DIR) $(SRC_FILES)

# Compilation des tests
compile-tests: compile
	javac -encoding UTF-8 -cp "$(OUT_DIR)$(CP)$(JUNIT_JAR)" -d $(OUT_DIR) $(TEST_FILES)

# Exécuter le programme principal
run: compile
	java -cp $(OUT_DIR) $(MAIN_CLASS)

# Lancer les tests JUnit
test: compile-tests
	java -jar $(JUNIT_JAR) --class-path $(OUT_DIR) --scan-classpath

# Générer le JAR exécutable
jar: compile
	jar cfe $(OUT_DIR)/$(JAR_NAME) $(MAIN_CLASS) -C $(OUT_DIR) .

# Supprimer tout ce qui est compilé
clean:
	$(RM)

# ===============================
# Déclaration des phony targets
# ===============================
.PHONY: all compile compile-tests run test jar clean
