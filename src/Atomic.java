class atomicEx {

        private int count;

        public void increment()
        {
            count++;
        }

        public int getCounter()
        {
            return count;
        }
    }

    public class Atomic {
        public static void main(String[] args) throws InterruptedException {
            atomicEx ac=new atomicEx();

            //Thread 1
            Thread t1= new Thread(()-> {
                System.out.println("Thread 1 Started");
                for(int i=0;i<50000;i++)
                {
                    ac.increment();
                }
                System.out.println("Thread 1 has completed");
            });

            //Thread 2

            Thread t2= new Thread(()-> {
                System.out.println("Thread 2 started");
                for(int i=0;i<50000;i++)
                {
                    ac.increment();
                }
                System.out.println("Thread 2 has completed");
            });

            t1.start();
            t2.start();

            t1.join();
            t2.join();

            // Now it's safe to print
            System.out.println("Final Counter Value: " + ac.getCounter());
        }



    }
