public class muldimarr{
    public static void main(String[] args){
         // multidimensional array which dos not have fixed rows size

        int array[][][] = new int[3][4][5];// just decleared the multi dimensional array just by rows and columns

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                for(int k=0;k< array[i][j].length;k++){
                array[i][j][k] = (int) (Math.random() * 10);
            }
        }
        }

        // for (int i = 0; i < jdarray.length; i++) {
        //     for (int j = 0; j < jdarray[i].length; j++) {
        //         System.out.print(jdarray[i][j] + " ");
        //     }
        //     System.out.println();
        // }
        for(int n[][] : array){
            for(int m[] : n){
                for(int o:m){
                System.out.print(o+" ");
            }
           System.out.println(); 
        }
            System.out.println();
        }
    }
}