public class find_nthRoot {
    
    public static int bruteforce(int N, int M) {
        for (int i = 1; i <= M; i++) {
            long power = 1;

            for (int j = 0; j < N; j++) {
                power *= i;

                if (power > M) {
                    break;
                }
            }

            if (power == M) {
                return i;
            }
        }

        return -1;
    }

    public static int optimal(int N,int M){
    
        int left = 1;
        int right = M;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long power = 1;

            for (int i = 0; i < N; i++) {
                power *= mid;

                if (power > M) {
                    break;
                }
            }

            if (power == M) {
                return mid;
            } else if (power < M) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
    return -1;
    }

    public static void main(String[] args) {
        //N = 3, M = 27 → answer is 3. If N = 3, M = 20 → answer is -1.
        int N=5;
        int M=225 ;
        System.out.println(bruteforce(N,M));
        System.out.println();
        System.out.println(optimal(N,M));
    }
}

