public class jaggedarr{
    public static void main(String[] args){
         // multidimensional array which dos not have fixed rows size

        int jdarray[][] = new int[3][];// just decleared the multi dimensional array just by rows and columns

        jdarray[0] = new int[3];
        jdarray[1] = new int[4];
        jdarray[2] = new int[2];
        // assining the random valus
        for (int i = 0; i < jdarray.length; i++) {
            for (int j = 0; j < jdarray[i].length; j++) {
                jdarray[i][j] = (int) (Math.random() * 10);
            }

        }

        // for (int i = 0; i < jdarray.length; i++) {
        //     for (int j = 0; j < jdarray[i].length; j++) {
        //         System.out.print(jdarray[i][j] + " ");
        //     }
        //     System.out.println();
        // }
        for(int n[] : jdarray){
            for(int m:n){
                System.out.print(m+" ");
            }
            System.out.println();
        }
    }
}