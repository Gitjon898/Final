
JAVAC = javac
JAVA = java

SOURCES = Main.java Card.java Deck.java Hand.java Player.java Dealer.java BlackjackGame.java

all:
	$(JAVAC) $(SOURCES)

run: all
	$(JAVA) Main

clean:
	rm -f *.class

