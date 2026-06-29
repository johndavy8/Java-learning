/**
 * Multithreading Basics — Part 1
 * 
 * Topics covered:
 * - What is a Thread? (Main thread, creating new threads)
 * - 3 ways to create a thread (Thread class, Runnable, Lambda)
 * - start() vs run() — why run() is WRONG
 * - Thread.sleep(), join() — controlling execution
 * - Thread naming & current thread info
 * - Thread lifecycle
 * 
 * ⚠️ Note: Multithreaded output may appear in different order each run!
 *    That's the whole point — threads run concurrently.
 */
public class MultithreadingBasics {

    public static void main(String[] args) throws InterruptedException {

        // ==========================================
        // 0. WHAT IS A THREAD?
        // ==========================================
        /*
         * Thread = a lightweight unit of execution within a program
         * 
         * Without threads:
         *   Task A ████████████████████
         *   Task B                     ████████████████████
         *   (sequential — B waits for A to finish)
         *
         * With threads:
         *   Task A ████████████████████
         *   Task B ████████████████████
         *   (concurrent — both run at the same time!)
         *
         * Every Java program has at least ONE thread: the "main" thread.
         */

        System.out.println("=== What is a Thread? ===");
        // This code is running on the "main" thread
        Thread mainThread = Thread.currentThread();
        System.out.println("Current thread: " + mainThread.getName());    // "main"
        System.out.println("Thread ID: " + mainThread.getId());
        System.out.println("Is alive? " + mainThread.isAlive());          // true
        System.out.println("Priority: " + mainThread.getPriority());      // 5 (default)

        // ==========================================
        // 1. CREATING THREADS — Method 1: Extending Thread class
        // ==========================================
        System.out.println("\n=== Method 1: Extending Thread ===");

        // ❌ Not recommended — Java doesn't support multiple inheritance
        // If you extend Thread, you can't extend any other class!
        Thread t1 = new MyThread("Worker-1");
        t1.start();  // ✅ start() creates a new thread and calls run()
        t1.join();   // wait for t1 to finish before continuing

        // ==========================================
        // 2. CREATING THREADS — Method 2: Implementing Runnable ✅
        // ==========================================
        System.out.println("\n=== Method 2: Implementing Runnable ===");

        // ✅ Recommended — you can still extend another class
        // Runnable is a functional interface with one method: void run()
        MyRunnable task = new MyRunnable("Worker-2");
        Thread t2 = new Thread(task);   // wrap Runnable in a Thread
        t2.start();
        t2.join();

        // ==========================================
        // 3. CREATING THREADS — Method 3: Lambda (Java 8+) ✅✅
        // ==========================================
        System.out.println("\n=== Method 3: Lambda ===");

        // ✅✅ Best for simple tasks — clean and concise
        Thread t3 = new Thread(() -> {
            System.out.println("Lambda thread: " + Thread.currentThread().getName());
            System.out.println("Doing some work in lambda...");
        }, "Lambda-Worker");  // second argument = thread name

        t3.start();
        t3.join();

        // ==========================================
        // 4. ⚠️ start() vs run() — CRITICAL INTERVIEW QUESTION
        // ==========================================
        System.out.println("\n=== ⚠️ start() vs run() ===");

        Thread t4 = new Thread(() -> {
            System.out.println("  Running on: " + Thread.currentThread().getName());
        }, "NewThread");

        // ❌ WRONG: calling run() directly — runs on MAIN thread, not a new thread!
        System.out.println("Calling run() directly (WRONG):");
        t4.run();   // prints "main" — no new thread created!

        // ✅ CORRECT: calling start() — creates a NEW thread, then calls run() on it
        System.out.println("Calling start() (CORRECT):");
        t4.start(); // prints "NewThread" — runs on a separate thread!
        t4.join();

        /*
         * ⚠️ Interview explanation:
         * run()   → just a normal method call, executes on the CURRENT thread
         * start() → asks the JVM to create a NEW thread, which then calls run()
         * 
         * start() does 3 things:
         *   1. Creates a new thread in the JVM
         *   2. Puts the thread in RUNNABLE state
         *   3. Calls the run() method on that new thread
         *
         * You can call run() multiple times, but start() only ONCE!
         * Calling start() twice → IllegalThreadStateException
         */

        // ==========================================
        // 5. Thread.sleep() — Pausing a thread
        // ==========================================
        System.out.println("\n=== Thread.sleep() ===");

        Thread sleepyThread = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("  Count: " + i + " (on " + Thread.currentThread().getName() + ")");
                try {
                    Thread.sleep(500);  // pause for 500ms (0.5 seconds)
                } catch (InterruptedException e) {
                    System.out.println("Thread was interrupted!");
                }
            }
        }, "Sleepy");

        long startTime = System.currentTimeMillis();
        sleepyThread.start();
        sleepyThread.join();
        long elapsed = System.currentTimeMillis() - startTime;
        System.out.println("  Took ~" + elapsed + "ms (expected ~1500ms)");

        // sleep() does NOT release locks (unlike wait())
        // sleep() can throw InterruptedException — must handle it

        // ==========================================
        // 6. join() — Waiting for a thread to finish
        // ==========================================
        System.out.println("\n=== join() ===");

        Thread worker1 = new Thread(() -> {
            System.out.println("  Worker1: Starting (takes 1s)...");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            System.out.println("  Worker1: Done!");
        }, "Worker1");

        Thread worker2 = new Thread(() -> {
            System.out.println("  Worker2: Starting (takes 500ms)...");
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            System.out.println("  Worker2: Done!");
        }, "Worker2");

        worker1.start();
        worker2.start();

        // Without join: main thread continues immediately, output is messy
        // With join: main thread WAITS for both to finish
        worker1.join();  // main waits for worker1
        worker2.join();  // main waits for worker2

        System.out.println("  Both workers finished! Main continues.");

        // join(timeout): wait at most N milliseconds
        // thread.join(2000); — wait max 2 seconds, then continue regardless

        // ==========================================
        // 7. THREAD LIFECYCLE
        // ==========================================
        System.out.println("\n=== Thread Lifecycle ===");
        /*
         * Thread States (Thread.State enum):
         * 
         *  NEW ──→ RUNNABLE ──→ RUNNING ──→ TERMINATED
         *              ↑            │
         *              │            ↓
         *              ←── BLOCKED / WAITING / TIMED_WAITING
         * 
         * NEW           → Thread created but start() not yet called
         * RUNNABLE      → start() called, waiting for CPU time
         * RUNNING       → CPU is executing this thread's run() method
         * BLOCKED       → Waiting to acquire a lock (synchronized)
         * WAITING       → Waiting indefinitely (wait(), join())
         * TIMED_WAITING → Waiting with timeout (sleep(ms), join(ms))
         * TERMINATED    → run() finished or exception thrown
         */

        Thread stateDemo = new Thread(() -> {
            try { Thread.sleep(100); } catch (InterruptedException e) {}
        }, "StateDemo");

        System.out.println("Before start: " + stateDemo.getState());  // NEW
        stateDemo.start();
        System.out.println("After start:  " + stateDemo.getState());  // RUNNABLE
        Thread.sleep(50);
        System.out.println("While sleeping: " + stateDemo.getState()); // TIMED_WAITING
        stateDemo.join();
        System.out.println("After finish: " + stateDemo.getState());   // TERMINATED

        // ==========================================
        // 8. THREAD NAMING & DAEMON THREADS
        // ==========================================
        System.out.println("\n=== Thread Names & Daemon ===");

        Thread namedThread = new Thread(() -> {
            System.out.println("  I am: " + Thread.currentThread().getName());
            System.out.println("  Daemon? " + Thread.currentThread().isDaemon());
        });
        namedThread.setName("MyCustomThread");
        // namedThread.setDaemon(true);  // daemon = background thread, dies when main exits
        namedThread.start();
        namedThread.join();

        /*
         * Daemon threads:
         * - Background threads (e.g., garbage collector)
         * - JVM exits when ONLY daemon threads are left (doesn't wait for them)
         * - Set BEFORE calling start(): thread.setDaemon(true)
         * 
         * User threads (default):
         * - JVM waits for ALL user threads to finish before exiting
         */

        // ==========================================
        // 9. MULTIPLE THREADS — See concurrency in action!
        // ==========================================
        System.out.println("\n=== Concurrency Demo ===");
        System.out.println("Watch the interleaved output — threads run simultaneously:");

        Thread printer1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("  🔵 Thread-A: " + i);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        }, "Thread-A");

        Thread printer2 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("  🔴 Thread-B: " + i);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        }, "Thread-B");

        printer1.start();
        printer2.start();
        printer1.join();
        printer2.join();

        System.out.println("  Both threads finished!\n");

        // ==========================================
        // 10. ⚠️ THE PROBLEM — Why we need synchronization
        // ==========================================
        System.out.println("=== ⚠️ Race Condition Demo ===");

        // Shared counter — multiple threads modifying the same variable
        Counter counter = new Counter();

        Thread inc1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) counter.increment();
        }, "Incrementer-1");

        Thread inc2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) counter.increment();
        }, "Incrementer-2");

        inc1.start();
        inc2.start();
        inc1.join();
        inc2.join();

        // Expected: 20000, but might get less due to race condition!
        System.out.println("Expected: 20000");
        System.out.println("Actual:   " + counter.getCount());
        System.out.println("(If less than 20000 → race condition! Threads overwrote each other)");
        System.out.println("(Run multiple times — you might get different results each time!)");

        /*
         * Why it happens:
         * count++ is NOT atomic — it's actually 3 steps:
         *   1. READ count   (e.g., count = 5)
         *   2. ADD 1         (5 + 1 = 6)
         *   3. WRITE count   (count = 6)
         * 
         * Two threads can READ the same value (5), both add 1 (6),
         * both write 6 — so one increment is LOST!
         * 
         * Fix: synchronized, volatile, AtomicInteger
         * (covered in Part 2)
         */

        System.out.println("\n==========================================");
        System.out.println("Next: Synchronized, Volatile, Locks → Part 2");
        System.out.println("==========================================");
    }
}

// ==========================================
// Creating thread by extending Thread class
// ==========================================
class MyThread extends Thread {
    public MyThread(String name) {
        super(name);  // sets thread name
    }

    @Override
    public void run() {
        System.out.println("MyThread running: " + getName());
        System.out.println("Thread ID: " + getId());
    }
}

// ==========================================
// Creating thread by implementing Runnable ✅
// ==========================================
class MyRunnable implements Runnable {
    private String taskName;

    public MyRunnable(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        System.out.println("MyRunnable running: " + taskName);
        System.out.println("On thread: " + Thread.currentThread().getName());
    }
}

// ==========================================
// Shared resource — demonstrates race condition
// ==========================================
class Counter {
    private int count = 0;

    // ❌ NOT thread-safe — race condition!
    public void increment() {
        count++;  // read → add → write (3 steps, not atomic)
    }

    public int getCount() {
        return count;
    }
}
