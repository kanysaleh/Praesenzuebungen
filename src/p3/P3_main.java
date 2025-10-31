package p3;

public class P3_main {
    public static void main(String[] args) {
        // TODO uto-generated method stub
        int j=2; int k=3; int i=1;

        if (i < j) {
            System.out.println("A");
            //if (i)
        }

        if (k > i) {
            System.out.println("B");
        }

        if (j < k) {
            System.out.println("C");
        }

        /* Kombinationen
         * 1) i<j<k -> int i=1; int j=2; int k=3; ABC
         * 2) i<k<j -> int i=1; int k=2; int j=3; AB
         * 3) j<i<k -> int j=1; int i=2; int k=3; BC
         * 4) k<j<i -> int k=1; int j=2; int i=3;
         * 5) k<i<j -> int k=1; int i=2; int j=3; A
         * 6) j<k<i -> int j=1; int k=2; int i=3;C
         */
    }
}
