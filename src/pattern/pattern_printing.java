package pattern;

public class pattern_printing {
    static void main(String[] args) {
        //pattern 1
//        int n = 4;
//        for (int row = 1; row <= n; row++) {
//            for (int col = 1; col <= n; col++) {
//                System.out.print("* ");//same line mein print karega
//            }
//            System.out.println();//agli line mei print karega
//        }

        //pattern 2
//        int n =3;
//        for (int row = 1; row <= n; row++) {
//            for (int col = 1; col <= 5; col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //pattern 3
//        int n =5;
//        for (int row = 1; row <= n; row++) {
//            for (int col = 1; col <= row; col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //pattern 4
//        int n = 5;
//        for (int row = 1; row <= n; row++) {
//            for (int col = 1; col <= n - row; col++) {
//                System.out.print(" ");
//            }
//            for (int col = 1; col <= n; col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //pattern 5
//        int n=5;
//        for (int row = 0; row <= n; row++) {
//            for (int col = 1; col <= n-row; col++) {
//                System.out.print("* ");
//            }
//            for (int col = 1; col <= row; col++) {
//                System.out.print(" ");
//            }
//            System.out.println();
//        }

        //pattern 6
//        int n=5;
//        for(int row =1 ; row<=n ; row++){
//            if(row == 1||row==n){
//                for(int col=1 ; col<=n;col++){
//                    System.out.print("* ");
//                }
//            }else{
//                for(int col=1;col<=n;col++){
//                    if(col==1||col==n){
//                        System.out.print("* ");
//                    }else{
//                        System.out.print("  ");
//                    }
//                }
//            }
//            System.out.println();
//        }
//
        //pattern 7
//        int n=5;
//        for(int row =1 ; row<=n ; row++){
//            for(int col=1 ; col<=n-row ; col++) {
//                    System.out.print("  ");
//            }
//            for(int col=1 ; col<=2*row-1 ; col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //pattern 8
//        int n=4;
//        for(int row =1 ; row<=n ; row++){
//            for(int col=1 ; col<=row-1 ; col++){
//                System.out.print("  ");
//            }
//            for(int col=1 ; col<=2*n-2*row+1 ; col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //pattern 9
//        int n=5;
//        for(int row =1 ; row<=n ; row++){
//            for( int col=1 ; col<=n-row ; col++){
//                System.out.print("  ");
//            }
//            if(row==1||row==n){
//                for(int col=1 ; col<=2*row-1; col++){
//                    System.out.print("* ");
//                }
//            }else{
//                for(int col=1 ; col<=2*row-1; col++){
//                    if(col==1||col==2*row-1){
//                        System.out.print("* ");
//                    }
//                    else{
//                        System.out.print("  ");
//                    }
//                }
//            }
//            System.out.println();
//        }

        //pattern 10
//        int n=5;
//        for(int row=1 ; row<=n ; row++){
//            for(int col=1 ; col<=row ; col++) {
//                if (row == 1 || row == n || row == 2||col==1||col==row ){
//                    System.out.print("* ");
//                }else{
//                        System.out.print("  ");
//                    }
//                }
//            System.out.println();
//        }

        //pattern 11
//        int n=5 ;
//        for(int row=1 ; row<=n ; row++){
//            for(int col=1 ; col<=n-row ; col++) {
//                System.out.print("  ");
//            }
//            for(int col=1 ; col<=2*row-1 ; col++) {
//                if(col==2*row-1||col==1||row==n||row==1){
//                    System.out.print("* ");
//                }else {
//                    System.out.print("  ");
//                }
//            }
//            System.out.println();
//        }

        //pattern 12
//        int n = 7;
//        for (int i = 1; i <= n - 3; i++) {
//            for (int j = 1; j <= n - 3 - i; j++) {
//                System.out.print("  ");
//            }
//            for (int j = 1; j <= 2 * i - 1; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//        for (int i = 1; i <= n - 3; i++) {
//            for (int j = 1; j <= i - 1; j++) {
//                System.out.print("  ");
//            }
//            if (i == 1) {
//                continue;
//            }
//            for (int j = 1; j <= 2 * (n - 3) - 2 * i + 1; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}

        //pattern 13
//        int n = 7;
//        for (int i = 1; i <= n - 3; i++) {
//            for (int j = 1; j <= n - 3 - i; j++) {
//                System.out.print("  ");
//            }
//            for (int j = 1; j <= 2 * i - 1; j++) {
//                if (i == 1 || j == 1 || j == 2 * i - 1) {
//                    System.out.print("* ");
//                } else {
//                    System.out.print("  ");
//                }
//            }
//            System.out.println();
//        }
//        for (int i = 1; i <= n - 3; i++) {
//            for (int j = 1; j <= i - 1; j++) {
//                System.out.print("  ");
//            }
//            if(i==1){
//                continue;
//            }
//            for (int j = 1; j <= 2 * (n - 3) - 2 * i + 1; j++) {
//                if (j == 1 || j == 2 * (n - 3) - 2 * i + 1||i==n-3) {
//                    System.out.print("* ");
//                } else {
//                    System.out.print("  ");
//                }
//            }
//            System.out.println();
//        }

        //pattern 14
//        int n=12;
//        for (int i = 1; i <= n - 4; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*  ");
//            }
//            for (int j = 1; j <= 2*(n-4)-2*i; j++) {
//                System.out.print("   ");
//            }
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*  ");
//            }
//            System.out.println();
//        }
//        for (int i = 1; i <= n - 4; i++) {
//            for (int j = 1; j <= (n-4)-i+1; j++) {
//                System.out.print("*  ");
//            }
//            for (int j = 1; j <= 2*i-2; j++) {
//                System.out.print("   ");
//            }
//            for (int j = 1; j <= (n-4)-i+1; j++) {
//                System.out.print("*  ");
//            }
//            System.out.println();
//        }

        //pattern 15
//        int n=5;
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print(j +"\t");
//            }
//            System.out.println();
//        }

        //pattern 16
//        int n=5;
//        int count=1;
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print(count++ +"\t");
//            }
//            System.out.println();
//        }

        //pattern 17
//

//        int n=5;
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print((char)(70-j) +" ");
//            }
//            System.out.println();
//        }

        //pattern 18
//        int n=8;
//        for(int i=1;i<=n-3;i++){
//            for(int j=1;j<=i-1;j++){
//                System.out.print("  ");
//            }
//            for(int j=1;j<=2*(n-3)-2*i+1;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//        for(int i=1;i<=n-3;i++){
//            if(i==1){
//                continue;
//            }
//            for(int j=1;j<=(n-3)-i;j++){
//                System.out.print("  ");
//            }
//                for (int j = 1; j <= (2 * i) - 1; j++) {
//                    System.out.print("* ");
//                }
//            System.out.println();
//        }

        //pattern 19
//        int n=5;
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=n-i;j++){
//                System.out.print("  ");
//            }
//            for(int j=1;j<=i;j++){
//                System.out.print(j +" ");
//            }
//            for(int j=1;j<=i-1;j++){
//                System.out.print(i-j +" ");
//            }
//            System.out.println();
//        }

        //pattern 20
//        int n=9;
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=n-i;j++){
//                System.out.print("  ");
//            }
//            for(int j=1;j<=2*i-1;j++){
//                System.out.print(i +" ");
//            }
//            System.out.println();
//        }

        //pattern 21
//        int n=4;
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=n-i;j++){
//                System.out.print("  ");
//            }
//            for(int j=1;j<=i;j++){
//                System.out.print((char)(64 + j) +" ");
//            }
//            for(int j=1;j<=i-1;j++){
//                System.out.print((char)((64+i)-j) +" ");
//            }
//            System.out.println();
//        }

        //pattern 22
        int n = 11;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            if (i == 1) {
                for (int j = 1; j <= 2 * n + 2 * i - 4; j++) {
                    System.out.print("-");
                }
            } else {
                for (int j = 1; j <= 1; j++) {
                    System.out.print("/");
                }
                for (int j = 1; j <= 2 * i - 3; j++) {
                    System.out.print("S");
                }
                for (int j = 1; j <= 2 * n - 2; j++) {
                    if (j == 1 || j == 2 * n - 2) {
                        System.out.print("\\");
                    } else {
                        System.out.print("Y");
                    }
                }
            }
            System.out.println();
        }
        int m = 5;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n * 4 - 4; j++) {
                if (j == 1 || j == 2 * n - 1 || j == n * 4 - 4) {
                    System.out.print("|");
                } else {
                    System.out.print("#");
                }
            }
            System.out.println();
        }
        int k = 7;
        for (int i = 1; i <= k; i++) {
            for (int j = 1; j <= n * 4 - 4; j++) {
                if (i > 4) {
                    if (j == 1 || j == n - 4 || j == n + 3 || j == 2 * n - 1 || j == n * 4 - 4) {
                        System.out.print("|");
                    } else {
                        if (j > n - 4 && j < n + 3) {
                            System.out.print(" ");
                        } else {
                            System.out.print("@");
                        }
                    }
                } else {
                    if (j == 1 || j == n - 4 || j == n + 3 || j == 2 * n - 1 || j == 2 * n + 1 || j == n * 4 - 4 || j == n * 4 - 6) {
                        System.out.print("|");
                    } else {
                        if (j > n - 4 && j < n + 3 || j > 2 * n + 1 && j < 4 * n - 6) {
                            System.out.print(" ");
                        } else {
                            System.out.print("@");
                        }
                    }
                }
            }
            System.out.println();
        }
    }
}
        //pattern 23
//        int n=4;
//        for(int i=0;i<n;i++){
//            for(int j=0;j<n-1-i;j++){
//                System.out.print("  ");
//            }
//            for(int j=0;j<i+1;j++){
//                System.out.print(" *");
//            }
//            System.out.println();
//        }
//    }
//}
