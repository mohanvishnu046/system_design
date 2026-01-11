package org.example.singleton;

public class Principal {


    private static Principal instance;
    private Principal(){}

    /*
     * 2. Lazy pattern in singleton.
     * */
    public static Principal getInstance(){
        if (instance==null)
            instance=new Principal();
        return instance;
    }


    /*
    * 3. Synchronize in singleton.
    * which is expensive because locking a method at initial is required
    * But unnecessary lock from 2nd reference assigning because creating instance should be done at once
    * assigning same instance again and again lock is not required at method level.
    * */
    public static synchronized Principal getinstanceBySync(){
        if (instance==null)
            instance=new Principal();
        return instance;
    }

    /*
    * 4. DoubleLocking.
    * It solves the expensive locking even if instance has reference.
    * At initial creation of reference lock is required.
    * */
    public static Principal getinstanceByDoubleLock() {
        if (instance == null) {
            synchronized (Principal.class) {
                if (instance == null)
                    instance = new Principal();
            }
        }
        return instance;
    }

    public void inspire(){
        System.out.println("Principal is inspire student to get there future realistic..!");
    }

}
