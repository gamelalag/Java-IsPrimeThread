public class LazyPrimeFactorization implements Runnable {
    @Override
    public void run() {
        long startTime = System.currentTimeMillis();
        int number = 2;
        while (true) { // Vòng lặp vô hạn để liên tục tìm số nguyên tố
            if (isPrime(number)) {
                long endTime = System.currentTimeMillis();
                System.out.println("[Lazy] Found prime: " + number + " (took " + (endTime - startTime) + "ms)");
                startTime = System.currentTimeMillis(); // Reset bộ đếm thời gian
            }
            number++;
        }
    }

    private boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i < num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
