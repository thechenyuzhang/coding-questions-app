import com.codingquestions.app.BinarySearch.SearchInSortedMatrixI;
import java.util.Arrays;
public class MatrixCheck {
    public static void main(String[] args) {
        SearchInSortedMatrixI search = new SearchInSortedMatrixI();
        int count = 0;
        for (int h = 1; h <= 9; h++) for (int w = 1; w <= 9; w++) {
            int[][] a = new int[h][w];
            for (int i = 0; i < h*w; i++) a[i/w][i%w] = 2*i;
            for (int t = -1; t <= 2*h*w; t++) {
                int[] expected = (t >= 0 && t < 2*h*w && t%2 == 0)
                    ? new int[]{t/2/w, t/2%w} : new int[]{-1, -1};
                int[] actual = search.search(a, t);
                if (!Arrays.equals(actual, expected)) throw new AssertionError(h+"x"+w+" target "+t);
                count++;
            }
        }
        System.out.println(count + " matrix searches passed");
    }
}
