
public class Main {

    public static void main(String[] args) {
        Trava trava = new Trava();
        Threadd thread1 = new Threadd("1", trava);
        Threadd thread2 = new Threadd("2", trava);
        thread2.usarTrava();
        thread1.usarTrava();
        thread1.desTravar();
        thread2.desTravar();
        thread1.usarTrava();
        thread2.usarTrava();
        thread2.desTravar();
        thread1.desTravar();
        thread1.desTravar();
    }
}