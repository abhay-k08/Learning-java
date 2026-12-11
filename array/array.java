public class array {
    public static void main(String[] args) {
        // types to decleare array
        int nums[] = { 1, 2, 3, 4 };// the static memory allocation
        int nums1[] = new int[4];
        // here we not inserted the elment so the only memory is allocated
        System.out.println(nums[0]);
        System.out.println(nums1[0]);// as you can see otput is zero
        // multidimensional array

        int array[][] = new int[4][5];// just decleared the multi dimensional array just by rows and columns

        // assining the random valus
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 4; j++) {
                array[i][j] = (int) (Math.random() * 100);
            }

        }

        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 4; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.print("\n");
        }
    }
}
