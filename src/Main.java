//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Random rand = new Random();

    int[][] matrix = new int[10][10];

    int sum = 0;

    // Populate the matrix
    for (int i = 0; i < 10; i++) {
        for (int j = 0; j < 10; j++) {

            if (i == j ) {
                matrix[i][j] = rand.nextInt(9) + 1;
                sum += matrix[i][j];
            } else {
                matrix[i][j] = 0;
            }
        }
    }

    for (int i = 0; i < 10; i++) {
        for (int j = 0; j < 10; j++) {
            System.out.print(matrix[i][j] + "\t");
        }
        System.out.println();
    }

    System.out.println("\nSum of diagonal: " + sum);
}
