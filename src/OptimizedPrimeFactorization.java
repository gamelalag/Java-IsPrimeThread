public class OptimizedPrimeFactorization implements Runnable {
    @Override
    public void run() {
        long startTime = System.currentTimeMillis();
        int number = 2;
        while (true) { // Vòng lặp vô hạn để liên tục tìm số nguyên tố
            if (isPrime(number)) {
                long endTime = System.currentTimeMillis();
                System.out.println("\t\t[Optimized] Found prime: " + number + " (took " + (endTime - startTime) + "ms)");
                startTime = System.currentTimeMillis(); // Reset bộ đếm thời gian
            }
            number++;
        }
    }

    private boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true; // 2 và 3 là số nguyên tố
        if (n % 2 == 0 || n % 3 == 0) return false; // Loại bỏ bội của 2 và 3
        // Chỉ cần kiểm tra các ước số đến căn bậc hai của n
        for (int i = 5; i * i <= n; i = i + 6) {
            if (n % i == 0) return false;
        }
        return true;
    }
}