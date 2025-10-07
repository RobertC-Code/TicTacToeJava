import java.util.Random;
import java.util.Scanner;

public class Tic_Tac_Toe
{
	public static void main(String[] args)
	{
		//Logo aufrufen
		logoStart();
		//Spielfeld deklarieren (mehrdimensionales Array)
		char field [][] = new char[3][3];
		//Modus des Spiels, entweder Spieler gegen Spieler oder Spieler gegen CPU
		int mode;
		mode= menu();
		//Züge zähler, bis alle 9 Felder besetzt sind
		int turnCount = 0;
		//Start des Spiels
		while(turnCount <9)
		{
			//Konsole löschen
			clearScreen();
			//Feld aufbauen
			createField(field);
			//Zug der erster Spieler startet
			field=turn('X',field);
			//Konsole löschen
			clearScreen();
			//Feld aktualisieren
			createField(field);
			//Prüfen, ob X gewonnen hat
			if (winCheck('X',field) == true)
			{
				clearScreen();
				createField(field);
				System.out.println("X Gewinnt!");
				break;
				
			}
			//Zug inkrementieren und prüfen, ob 9 Züge gespielt wurden
			turnCount++;
			if(turnCount ==9)
			{
				System.out.println("SPIEL IST UNENTSCHIEDEN");
				break;
			}
			//Wenn es ein Spieler-gegen-Spieler-Spiel ist, dann startet der Zug der zweiter Spieler
			if(mode == 1)
			{
			field=turn('O',field);
			}
			//Wenn es ein Spieler-gegen-CPU-Spiel ist, dann startet der Zug des CPUs
			if(mode == 2)
			field=aiTurn('O',field);
			//Prüfen, ob O gewonnen hat
			if (winCheck('O',field) == true)
			{
				clearScreen();
				createField(field);
				System.out.println("O Gewinnt!");
				break;
			}
			//Zug inkrementieren und prüfen, ob 9 Züge gespielt wurden
			turnCount++;
			if(turnCount ==9)
			{
				System.out.println("Spiel ist unentschieden");
				break;
			}
				
			}	
		}

//Hier wird das Feld aufgebaut
public static void createField(char field [][])
{
for (int y=0; y< field.length; y++)
{
	for (int x=0; x < field.length; x++)
	{
		System.out.printf("[ %s ]",field[x][y]);	
	}
	System.out.println();
}
}
public static char[][] turn(char chr,char field[][])
{
	//Bescheid geben, wer am Zug ist
	System.out.printf("%s setzen! Geben Sie die Zeile und Spalte ein!", chr);
	//Benutzereingabe deklarieren
	Scanner sc = new Scanner(System.in);
	int row, column;

	//Es werden gleichzeitig die Zeile und Spalte, wo man 'X' oder 'O' einsetzen will, in einer Zeile aufgefordert
	row = sc.nextInt();
	column = sc.nextInt();
	
	//Es wird geprüft, ob die Eingabe richtig ist
	if 	(correctCheck(chr,field,row,column)== true)
	{
		//Das Zeichen ins Feld einsetzen
		field[column-1][row-1]=chr;	
	}
	//Wenn nicht, der Zug wird wiederholt
	else {
		
		turn(chr,field);
	}
	return field;
}
//Diese Methode ist für die Überprüfung der Eingabe zuständig
public static boolean correctCheck(char chr,char[][] field, int row, int column)
{
	boolean correctCheck = true;
	//Wenn die Zeile oder Spalte großer als 3 oder kleiner als 0 sind
	if (row < 0 || row > 3 || column < 0 || column > 3)
	{
		correctCheck=false;
		System.out.println("FALSCHE EINGABE! Die Zahlen müssen zwischen 1 und 3 liegen!");
		return correctCheck;
	}
		
	//Wenn bereits ein Zeichen im Feld schon vorliegt
	if (field[column-1][row-1]=='X' || field[column-1][row-1]=='O')
	{
		correctCheck=false;
		clearScreen();
		createField(field);
		System.out.printf("FALSCHE EINGABE! Beim Feld %s %s liegt bereits ein Zeichen! Bitte versuchen Sie es nochmal!%n",row,column);
		return correctCheck;
	}
	return correctCheck;
}

//Hier werden alle möglichen Kombinationen geprüft, um zu bestätigen, ob man Gewinnt oder nicht
public static boolean winCheck(char chr,char[][] field)
{
	if((field[0][0] == chr && field[0][1] == chr && field[0][2] == chr) || (field[1][0] == chr && field[1][1] == chr && field[1][2] == chr) || (field[2][0] == chr && field[2][1] == chr && field[2][2] == chr) || (field[0][0] == chr && field[1][0] == chr && field[2][0] == chr || (field[0][1] == chr && field[1][1] == chr && field[2][1] == chr)|| (field[0][2] == chr && field[1][2] == chr && field[2][2] == chr) || (field[0][0] == chr && field[1][1] == chr && field[2][2] == chr) || (field[2][0] == chr && field[1][1] == chr && field[0][2] == chr)))
	{
	return true;
	}
	return false;
	
}

//Hier liegt ein Menu, um zu wählen, gegen wer man spielen will (anderer Spieler oder CPU)
public static int menu()
{
	Scanner sc = new Scanner(System.in);
	int option = 0;
	System.out.println("Willkomen zum Tik-Tak-Toe-Spiel! Wählen Sie bitte eine Option aus (1 oder 2).");
	System.out.println("(1) Spieler gegen Spieler");
	System.out.println("(2) Spieler gegen CPU");
	option = sc.nextInt();
	if(option <1 || option > 2)
	{
		System.out.println("Falsche Eingabe! Bitte versuchen Sie es nochmal.");
		menu();
	}
	return option;
	
}

//Hier wird der Zug des KIs gespielt
public static char[][] aiTurn(char chr,char field[][])
{
	//Hier werden alle mögliche Gewinnbedingungen geprüft und falls ein vorhanden ist
	//dann der CPU wird ein Zeichen machen
	//PRÜFUNG START
	
	//Für 'O'
	//Spalte 1
	if(field[0][0]== chr && field[0][1] == chr && (field [0][2] != 'X' && field [0][2] != 'O'))
	{
		field[0][2] = chr;
	}
	else if(field[0][1]== chr && field[0][2] == chr && (field [0][0] != 'X' && field [0][0] != 'O'))
	{
		field[0][0] = chr;
	}
	else if(field[0][0]== chr && field[0][2] == chr && (field [0][1] != 'X' && field [0][1] != 'O'))
	{
		field[0][1] = chr;
	}
	//Reihe 1
	else if(field[0][0]== chr && field[1][0] == chr && (field [2][0] != 'X' && field [2][0] != 'O'))
	{
		field[2][0] = chr;
	}
	else if(field[1][0]== chr && field[2][0] == chr && (field [0][0] != 'X' && field [0][0] != 'O'))
	{
		field[0][0] = chr;
	}
	else if(field[0][0]== chr && field[2][0] == chr && (field [1][0] != 'X' && field [1][0] != 'O'))
	{
		field[1][0] = chr;
	}
	//Diagonale 1
	else if(field[0][0]== chr && field[1][1] == chr && (field [2][2] != 'X' && field [2][2] != 'O'))
	{
		field[2][2] = chr;
	}
	else if(field[0][0]== chr && field[2][2] == chr && (field [1][1] != 'X' && field [1][1] != 'O'))
	{
		field[1][1] = chr;
	}
	else if(field[1][1]== chr && field[2][2] == chr && (field [0][0] != 'X' && field [0][0] != 'O'))
	{
		field[0][0] = chr;
	}
	//Reihe 2
	else if(field[1][0]== chr && field[1][1] == chr && (field [1][2] != 'X' && field [1][2] != 'O'))
	{
		field[1][2] = chr;
	}
	else if(field[1][1]== chr && field[1][2] == chr && (field [1][0] != 'X' && field [1][0] != 'O'))
	{
		field[1][0] = chr;
	}
	else if(field[1][0]== chr && field[1][2] == chr && (field [1][1] != 'X' && field [1][1] != 'O'))
	{
		field[1][1] = chr;
	}
	//Spalte 2
	else if(field[0][1]== chr && field[1][1] == chr && (field [2][1] != 'X' && field [2][1] != 'O'))
	{
		field[2][1] = chr;
	}
	else if(field[1][1]== chr && field[2][1] == chr && (field [0][1] != 'X' && field [0][1] != 'O'))
	{
		field[0][1] = chr;
	}
	else if(field[0][1]== chr && field[2][1] == chr && (field [1][1] != 'X' && field [1][1] != 'O'))
	{
		field[1][1] = chr;
	}
	//Diagonale 2
	else if(field[0][2]== chr && field[1][1] == chr && (field [2][0] != 'X' && field [2][0] != 'O'))
	{
		field[2][0] = chr;
	}
	else if(field[0][2]== chr && field[2][0] == chr && (field [1][1] != 'X' && field [1][1] != 'O'))
	{
		field[1][1] = chr;
	}
	else if(field[1][1]== chr && field[2][0] == chr && (field [0][2] != 'X' && field [0][2] != 'O'))
	{
		field[0][2] = chr;
	}
	//Reihe 3
	else if(field[2][0]== chr && field[2][1] == chr && (field [2][2] != 'X' && field [2][2] != 'O'))
	{
		field[2][2] = chr;
	}
	else if(field[2][1]== chr && field[2][2] == chr && (field [2][0] != 'X' && field [2][0] != 'O'))
	{
		field[2][0] = chr;
	}
	else if(field[2][0]== chr && field[2][2] == chr && (field [2][1] != 'X' && field [2][1] != 'O'))
	{
		field[2][1] = chr;
	}
	//Spalte 3
	else if(field[0][2]== chr && field[1][2] == chr && (field [2][2] != 'X' && field [2][2] != 'O'))
	{
		field[2][2] = chr;
	}
	else if(field[1][2]== chr && field[2][2] == chr && (field [0][2] != 'X' && field [0][2] != 'O'))
	{
		field[0][2] = chr;
	}
	else if(field[0][2]== chr && field[2][2] == chr && (field [1][2] != 'X' && field [1][2] != 'O'))
	{
		field[1][2] = chr;
	}
	else if(field[0][0]== 'X' && field[0][1] == 'X' && (field [0][2] != 'X' && field [0][2] != 'O'))
	{
		field[0][2] = chr;
	}
	else if(field[0][1]== 'X' && field[0][2] == 'X' && (field [0][0] != 'X' && field [0][0] != 'O'))
	{
		field[0][0] = chr;
	}
	else if(field[0][0]== 'X' && field[0][2] == 'X' && (field [0][1] != 'X' && field [0][1] != 'O'))
	{
		field[0][1] = chr;
	}
	//Für X
	//Reihe 1
	else if(field[0][0]== 'X' && field[1][0] == 'X' && (field [2][0] != 'X' && field [2][0] != 'O'))
	{
		field[2][0] = chr;
	}
	else if(field[1][0]== 'X' && field[2][0] == 'X' && (field [0][0] != 'X' && field [0][0] != 'O'))
	{
		field[0][0] = chr;
	}
	else if(field[0][0]== 'X' && field[2][0] == 'X' && (field [1][0] != 'X' && field [1][0] != 'O'))
	{
		field[1][0] = chr;
	}
	//Diagonale 1
	else if(field[0][0]== 'X' && field[1][1] == 'X' && (field [2][2] != 'X' && field [2][2] != 'O'))
	{
		field[2][2] = chr;
	}
	else if(field[0][0]== 'X' && field[2][2] == 'X' && (field [1][1] != 'X' && field [1][1] != 'O'))
	{
		field[1][1] = chr;
	}
	else if(field[1][1]== 'X' && field[2][2] == 'X' && (field [0][0] != 'X' && field [0][0] != 'O'))
	{
		field[0][0] = chr;
	}
	//Reihe 2
	else if(field[1][0]== 'X' && field[1][1] == 'X' && (field [1][2] != 'X' && field [1][2] != 'O'))
	{
		field[1][2] = chr;
	}
	else if(field[1][1]== 'X' && field[1][2] == 'X' && (field [1][0] != 'X' && field [1][0] != 'O'))
	{
		field[1][0] = chr;
	}
	else if(field[1][0]== 'X' && field[1][2] == 'X' && (field [1][1] != 'X' && field [1][1] != 'O'))
	{
		field[1][1] = chr;
	}
	//Spalte 2
	else if(field[0][1]== 'X' && field[1][1] == 'X' && (field [2][1] != 'X' && field [2][1] != 'O'))
	{
		field[2][1] = chr;
	}
	else if(field[1][1]== 'X' && field[2][1] == 'X' && (field [0][1] != 'X' && field [0][1] != 'O'))
	{
		field[0][1] = chr;
	}
	else if(field[0][1]== 'X' && field[2][1] == 'X' && (field [1][1] != 'X' && field [1][1] != 'O'))
	{
		field[1][1] = chr;
	}
	//Diagonale 2
	else if(field[0][2]== 'X' && field[1][1] == 'X' && (field [2][0] != 'X' && field [2][0] != 'O'))
	{
		field[2][0] = chr;
	}
	else if(field[0][2]== 'X' && field[2][0] == 'X' && (field [1][1] != 'X' && field [1][1] != 'O'))
	{
		field[1][1] = chr;
	}
	else if(field[1][1]== 'X' && field[2][0] == 'X' && (field [0][2] != 'X' && field [0][2] != 'O'))
	{
		field[0][2] = chr;
	}
	//Reihe 3
	else if(field[2][0]== 'X' && field[2][1] == 'X' && (field [2][2] != 'X' && field [2][2] != 'O'))
	{
		field[2][2] = chr;
	}
	else if(field[2][1]== 'X' && field[2][2] == 'X' && (field [2][0] != 'X' && field [2][0] != 'O'))
	{
		field[2][0] = chr;
	}
	else if(field[2][0]== 'X' && field[2][2] == 'X' && (field [2][1] != 'X' && field [2][1] != 'O'))
	{
		field[2][1] = chr;
	}
	//Spalte 3
	else if(field[0][2]== 'X' && field[1][2] == 'X' && (field [2][2] != 'X' && field [2][2] != 'O'))
	{
		field[2][2] = chr;
	}
	else if(field[1][2]== 'X' && field[2][2] == 'X' && (field [0][2] != 'X' && field [0][2] != 'O'))
	{
		field[0][2] = chr;
	}
	else if(field[0][2]== 'X' && field[2][2] == 'X' && (field [1][2] != 'X' && field [1][2] != 'O'))
	{
		field[1][2] = chr;
	}
	//PRÜFUNG ENDE
	//Wenn keine der Möglichkeiten zutreffen, dann sollte ein Zeichen zufällig eingesetzt
	else
	{
		Random zf = new Random();
		int zahlReihe = zf.nextInt(3);
		int zahlSpalte = zf.nextInt(3);
		if (field[zahlSpalte][zahlReihe]== 'X' || field[zahlSpalte][zahlReihe]== 'O')
		{
			aiTurn(chr,field);
		}
		else
		{
			field[zahlSpalte][zahlReihe] = 'O';
		}
	}
	return field;
	
}
//Hier wird das Bildschirm 'geleert', indem man 30 leere Zeile addiert
public static void clearScreen() {  
    for(int i=0; i<30; i++)
   {
    	System.out.println();
    }
	}
//Logo in einer Methode einlegen, um die Lesbarkeit im Main zu verbessern
public static void logoStart()
{
	System.out.println(" _____  _  _  _______  ____  _  _______  ____  _____\r\n"
			+ "/__ __\\/ \\/ |/ /__ __\\/  _ \\/ |/ /__ __\\/  _ \\/  __/\r\n"
			+ "  / \\  | ||   /  / \\  | / \\||   /  / \\  | / \\||  \\  \r\n"
			+ "  | |  | ||   \\  | |  | |-|||   \\  | |  | \\_/||  /_ \r\n"
			+ "  \\_/  \\_/\\_|\\_\\ \\_/  \\_/ \\|\\_|\\_\\ \\_/  \\____/\\____\\\r\n"
			+ "                                                    ");
	System.out.println();
}
}
