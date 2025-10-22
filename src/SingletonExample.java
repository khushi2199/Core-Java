public class SingletonExample {

        private static SingletonExample instance;

        //private constructor so that it can not be instantiated
        private SingletonExample()
        {
            System.out.println("Singleton instance created");
        }

        public static SingletonExample getInstance()
        {
            if(instance==null)
            {
                System.out.println("Creating first Instance");
                instance=new SingletonExample();
            }
            System.out.println("Fetching Resources");
            return instance;
        }

        public static void main(String[] args)
        {
            SingletonExample singleton1=SingletonExample.getInstance();
            SingletonExample singleton2=SingletonExample.getInstance();

            if(singleton1==singleton2)
            {
                System.out.println("Both have same reference");
            }
        }

}
