package secretciphers;

import java.util.Scanner;

public class Main {
	public static void main(String args[]) {
		String message, newMessage = "";
		boolean on = true; //enables loop
		Scanner input = new Scanner(System.in);
		String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		while (on == true) {
			System.out.println("Enter message: ");
			message = input.nextLine();
			message = message.toUpperCase();//upper message
			for (int letter = 0; letter < message.length(); letter++) {
				if (message.charAt(letter) == alphabet.charAt(0)){ //A
                    newMessage = newMessage + "B";
                }
				if (message.charAt(letter) == alphabet.charAt(1)){ //B
                    newMessage = newMessage + "C";
                }
				if (message.charAt(letter) == alphabet.charAt(2)){ //C
                    newMessage = newMessage + "D";
                }
				if (message.charAt(letter) == alphabet.charAt(3)){ //D
                    newMessage = newMessage + "E";
                }
				if (message.charAt(letter) == alphabet.charAt(4)){ //E
                    newMessage = newMessage + "F";
                }
				if (message.charAt(letter) == alphabet.charAt(5)){ //F
                    newMessage = newMessage + "G";
                }
				if (message.charAt(letter) == alphabet.charAt(6)){ //G
                    newMessage = newMessage + "H";
                }
				if (message.charAt(letter) == alphabet.charAt(7)){ //H
                    newMessage = newMessage + "I";
                }
				if (message.charAt(letter) == alphabet.charAt(8)){ //I
                    newMessage = newMessage + "J";
                }
				if (message.charAt(letter) == alphabet.charAt(9)){ //J
                    newMessage = newMessage + "K";
                }
				if (message.charAt(letter) == alphabet.charAt(10)){ //K
                    newMessage = newMessage + "L";
                }
				if (message.charAt(letter) == alphabet.charAt(11)){ //L
                    newMessage = newMessage + "M";
                }
				if (message.charAt(letter) == alphabet.charAt(12)){ //M
                    newMessage = newMessage + "N";
                }
				if (message.charAt(letter) == alphabet.charAt(13)){ //N
                    newMessage = newMessage + "O";
                }
				if (message.charAt(letter) == alphabet.charAt(14)){ //O
                    newMessage = newMessage + "P";
                }
				if (message.charAt(letter) == alphabet.charAt(15)){ //P
                    newMessage = newMessage + "Q";
                }
				if (message.charAt(letter) == alphabet.charAt(16)){ //Q
                    newMessage = newMessage + "R";
                }
				if (message.charAt(letter) == alphabet.charAt(17)){ //R
                    newMessage = newMessage + "S";
                }
				if (message.charAt(letter) == alphabet.charAt(18)){ //S
                    newMessage = newMessage + "T";
                }
				if (message.charAt(letter) == alphabet.charAt(19)){ //T
                    newMessage = newMessage + "U";
                }
				if (message.charAt(letter) == alphabet.charAt(20)){ //U
                    newMessage = newMessage + "V";
                }
				if (message.charAt(letter) == alphabet.charAt(21)){ //V
                    newMessage = newMessage + "W";
                }
				if (message.charAt(letter) == alphabet.charAt(22)){ //W
                    newMessage = newMessage + "X";
                }
				if (message.charAt(letter) == alphabet.charAt(23)){ //X
                    newMessage = newMessage + "Y";
                }
				if (message.charAt(letter) == alphabet.charAt(24)){ //Y
                    newMessage = newMessage + "Z";
                }
				if (message.charAt(letter) == alphabet.charAt(25)){ //Z
                    newMessage = newMessage + "A";
                }
            }
			System.out.println(newMessage);
			message = "";//resets
		}
	}
}
