package arrayhard;

import java.util.ArrayList;
import java.util.List;

public class pascals_triangle {


    //--------------------------generate whole tringle--------------------------


    public static List<List<Integer>> generate(int numRows) {

        // Stores the entire Pascal's Triangle
        List<List<Integer>> ans = new ArrayList<>();

        //to store only one row
        // List<Integer> ans = new ArrayList<>();


        // Generate each row
        for (int i = 0; i < numRows; i++) {

            // Create a new row
            ArrayList<Integer> row = new ArrayList<>();

            // First element is always 1
            row.add(1);

            // Fill the middle elements (Row 2 onwards)
            if (i >= 2) {

                // Get the previous row
                List<Integer> previousRow = ans.get(i - 1);

                // Middle elements
                for (int j = 1; j < i; j++) {
                    row.add(previousRow.get(j - 1) + previousRow.get(j));
                }
            }

            // Last element is always 1 (except first row)
            if (i > 0) {
                row.add(1);
            }

            // Store the completed row
            ans.add(row);
        }
        //to store only one row
        //return(rowindex-1);     //int rowindex first
        return ans;
    }

    //----------------------generate only row------------------
    
      public static List<Integer> getRow_optimal(int rowIndex) {
        List<Integer> ans= new ArrayList<>();
        long current =1;
        ans.add(1);
        for(int r=0;r<rowIndex;r++){
            current =current*(rowIndex-r)/(r+1);
            ans.add((int)current);
        }
        return ans;
    }


    public static List<Integer> getrow_better(int rowIndex) {

    List<Integer> previousRow = new ArrayList<>();

    previousRow.add(1);

    for (int i = 1; i <= rowIndex; i++) {

        List<Integer> currentRow = new ArrayList<>();

        currentRow.add(1);

        for (int j = 1; j < i; j++) {
            currentRow.add(previousRow.get(j - 1) + previousRow.get(j));
        }

        if (i > 0) {
            currentRow.add(1);
        }

        previousRow = currentRow;
    }

    return previousRow;
}


   public static void main(String[] args) {

    int numRows = 6;
    List<List<Integer>> ans = generate(numRows);

    // for (List<Integer> row : ans) {
    //     System.out.println(row);
    // }
    //or
    for(int i = 0; i < ans.size(); i++){
    System.out.println(ans.get(i));
}
System.out.println();
int rowIndex=5;
List<Integer> solution= getRow_optimal( rowIndex);
System.out.println(solution);


System.out.println();
List<Integer> sol= getrow_better( rowIndex);
System.out.println(sol);
}
}
    
//Before the loop, I already have nC0 = 1; each iteration uses the current nCr to compute the next nC(r+1).
