package comp2402a5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class IslandProvinces {
	/**
	 * @param r the reader to read from
	 * @param w the writer to write to
	 * @throws IOException
	 */
    public static void doIt(BufferedReader r, PrintWriter w) throws IOException {

        // =========================
        // STEP 1: Read input grid (dynamic resizing)
        // =========================
        byte[][] grid = new byte[10][];
        int rows = 0;
        int cols = 0;

        String line;
        while ((line = r.readLine()) != null) {

            if (rows == grid.length) {
                byte[][] newGrid = new byte[grid.length * 2][];
                for (int i = 0; i < grid.length; i++) {
                    newGrid[i] = grid[i];
                }
                grid = newGrid;
            }

            cols = line.length();
            grid[rows] = new byte[cols];

            for (int i = 0; i < cols; i++) {
                grid[rows][i] = (byte)(line.charAt(i) - '0');
            }

            rows++;
        }

        // =========================
        // STEP 2: Find islands (DFS)
        // =========================
        int[] islandSizes = new int[10];
        int islandCount = 0;

        int[] dr = {-1,-1,-1,0,0,1,1,1};
        int[] dc = {-1,0,1,-1,1,-1,0,1};

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == 1) {

                    int size = 0;

                    // dynamic stack
                    int[] stackR = new int[10];
                    int[] stackC = new int[10];
                    int top = 0;

                    // push start
                    stackR[top] = i;
                    stackC[top] = j;
                    top++;

                    grid[i][j] = 0; // mark visited

                    while (top > 0) {
                        top--;
                        int r0 = stackR[top];
                        int c0 = stackC[top];

                        size++;

                        for (int d = 0; d < 8; d++) {
                            int nr = r0 + dr[d];
                            int nc = c0 + dc[d];

                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                                if (grid[nr][nc] == 1) {

                                    grid[nr][nc] = 0; // mark visited

                                    // resize stack if needed
                                    if (top == stackR.length) {
                                        int newSize = stackR.length * 2;

                                        int[] newR = new int[newSize];
                                        int[] newC = new int[newSize];

                                        for (int x = 0; x < stackR.length; x++) {
                                            newR[x] = stackR[x];
                                            newC[x] = stackC[x];
                                        }

                                        stackR = newR;
                                        stackC = newC;
                                    }

                                    stackR[top] = nr;
                                    stackC[top] = nc;
                                    top++;
                                }
                            }
                        }
                    }

                    // store island size
                    if (islandCount == islandSizes.length) {
                        int[] newArr = new int[islandSizes.length * 2];
                        for (int x = 0; x < islandSizes.length; x++) {
                            newArr[x] = islandSizes[x];
                        }
                        islandSizes = newArr;
                    }

                    islandSizes[islandCount++] = size;
                }
            }
        }

        // =========================
        // STEP 3: Group into provinces (by digit sum)
        // =========================
        int[] provinceSizes = new int[100];
        boolean[] used = new boolean[100];

        for (int i = 0; i < islandCount; i++) {
            int size = islandSizes[i];

            int sum = 0;
            while (size > 0) {
                sum += size % 10;
                size /= 10;
            }

            provinceSizes[sum] += islandSizes[i];
            used[sum] = true;
        }

        // =========================
        // STEP 4: Collect results
        // =========================
        int[] result = new int[100];
        int count = 0;

        for (int i = 0; i < 100; i++) {
            if (used[i]) {
                result[count++] = provinceSizes[i];
            }
        }

        // =========================
        // STEP 5: Sort (selection sort)
        // =========================
        for (int i = 0; i < count; i++) {
            int min = i;
            for (int j = i + 1; j < count; j++) {
                if (result[j] < result[min]) {
                    min = j;
                }
            }

            int temp = result[i];
            result[i] = result[min];
            result[min] = temp;
        }

        // =========================
        // STEP 6: Output
        // =========================
        for (int i = 0; i < count; i++) {
            w.println(result[i]);
        }
    }

	/**
	 * The driver.  Open a BufferedReader and a PrintWriter, either from System.in
	 * and System.out or from filenames specified on the command line, then call doIt.
	 * @param args
	 */
	public static void main(String[] args) {
		try {
			BufferedReader r;
			PrintWriter w;
			if (args.length == 0) {
				r = new BufferedReader(new InputStreamReader(System.in));
				w = new PrintWriter(System.out);
			} else if (args.length == 1) {
				r = new BufferedReader(new FileReader(args[0]));
				w = new PrintWriter(System.out);
			} else {
				r = new BufferedReader(new FileReader(args[0]));
				w = new PrintWriter(new FileWriter(args[1]));
			}
			long start = System.nanoTime();
			doIt(r, w);
			w.flush();
			long stop = System.nanoTime();
			System.out.println("Execution time: " + 1e-9 * (stop-start));
		} catch (IOException e) {
			System.err.println(e);
			System.exit(-1);
		}
	}
}