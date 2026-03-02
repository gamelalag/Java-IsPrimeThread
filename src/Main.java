public class Main {
    public static void main(String[] args) {
        // Tạo các đối tượng Runnable
        LazyPrimeFactorization lazyTask = new LazyPrimeFactorization();
        OptimizedPrimeFactorization optimizedTask = new OptimizedPrimeFactorization();
        // Tạo các Thread từ Runnable
        Thread lazyThread = new Thread(lazyTask);
        Thread optimizedThread = new Thread(optimizedTask);
        // Bắt đầu chạy cả hai luồng đồng thời
        lazyThread.start();
        optimizedThread.start();
    }
}