package game;

import java.util.Scanner;

public class tic_tac_toy {
    static void board(char[][] arr) {
        int number=1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(arr[i][j]==' '){
                    System.out.print(" "+number+" ");
                }
                else{
                    System.out.print(" " +arr[i][j]+" ");
                }
                if (j < 2) {
                    System.out.print("|");
                }
                number++;
            }
            System.out.println();
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }

    static boolean isValidMove(char arr[][],int row, int column) {
        if(arr[row][column]==' '){
            return true;
        }
        else{
            return false;
        }
    }

    static void input(char[][] arr,char currentplayer) {
        Scanner sc = new Scanner(System.in);
            while(true) {
                System.out.println("enter position");
                int position=sc.nextInt();
                int row = (position-1)/3;
                int column = (position-1)%3;
                boolean check = isValidMove(arr, row, column);
                if (check == true) {
                    arr[row][column] = currentplayer;
                    break;
                } else {
                    System.out.println("Cell is Ollready Occupied");
                }
            }
    }

    static char changeplayer(char currentplayer) {
        if (currentplayer == 'X') {
            currentplayer = 'O';
        }
        else{
            currentplayer = 'X';
        }
        return currentplayer;
    }

    static boolean checkwinner(char[][] arr,char currentplayer) {
            for (int i = 0; i < 3; i++) {
                if (arr[i][0] == currentplayer &&
                        arr[i][1] == currentplayer &&
                        arr[i][2] == currentplayer
                        || arr[0][i] == currentplayer &&
                        arr[1][i] == currentplayer &&
                        arr[2][i] == currentplayer) {
                    return true;
                }
        }
                if (arr[0][0] == currentplayer &&
                        arr[1][1] == currentplayer &&
                        arr[2][2] == currentplayer
                        || arr[0][2] == currentplayer &&
                        arr[1][1] == currentplayer &&
                        arr[2][0] == currentplayer) {
                    return true;
                }
        return false;
    }

    static boolean checkdraw(char[][] arr) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        while(true) {
            char arr[][] = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
            char currentplayer = 'X';
            while (true) {
                board(arr);
                input(arr, currentplayer);
                boolean winner = checkwinner(arr, currentplayer);
                if (winner == true) {
                    board(arr);
                    System.out.println("winner is " + currentplayer);
                    break;
                }
                boolean draw = checkdraw(arr);
                if (draw) {
                    board(arr);
                    System.out.println("Match Draw");
                    break;
                }
                currentplayer = changeplayer(currentplayer);
            }
            System.out.println("Play Again? (Y/N)");
            Scanner sc = new Scanner(System.in);
            char choice = sc.next().charAt(0);
            if (choice == 'N'|| choice == 'n') {
                break;
            }
        }
    }
}

