// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
        System.out.println("Try clicking the Run button.");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                    System.out.print(i +" ");
                }
            System.out.println();
        }
        
        System.out.println();
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                    System.out.print(i +" ");
                }
            System.out.println();
        }
    }
    
}
