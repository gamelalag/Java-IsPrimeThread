public class App {
    static void main(String[] args) {
        LazyPrimeFactorization lazyPrimeFactorization = new LazyPrimeFactorization();
        OptimizedPrimeFactorization optimizedPrimeFactorization = new OptimizedPrimeFactorization();
        Thread myThread = new Thread(lazyPrimeFactorization);
        Thread myThread2 = new Thread(optimizedPrimeFactorization);
        System.out.println("Ham Main chay xong o day");
        myThread.start();
        try {
            myThread.join();
        } catch (Exception e) {
        }
        myThread2.start();

    }
}
