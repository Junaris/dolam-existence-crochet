##
## DOLAM EXISTENCE CROCHET
## Makefile
##

SRC	=	$(wildcard src/dolam/*.java)

BUILD	=	build

all:
	javac -d $(BUILD) $(SRC)

run:	all
	java -cp $(BUILD) dolam.Main

clean:
	rm -rf $(BUILD)

re:	clean all

.PHONY:	all run clean re
