package ArrayProblems;

public class TwoMatrixEqual {

    public static void main(String[] args) {

        int A[][] = {{1,2},{3,4}};
        int B[][] = {{1,2},{7,4}};

        boolean equal = true;

        for(int i = 0; i < A.length; i++) {
            for(int j = 0; j < A[i].length; j++) {

                if(A[i][j] != B[i][j]) {
                    equal = false;
                    break;
                }
            }

            if(equal == false) {
                break;
            }
        }

        if(equal) {
            System.out.println("Two Matrices are equal");
        } else {
            System.out.println("Not Equal");
        }
    }


	}


