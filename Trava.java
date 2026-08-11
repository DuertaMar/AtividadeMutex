public class Trava {
    private boolean trava;
    private Threadd usando;

    public Trava (){
    }
    public boolean travado(Threadd thread) {
        if (!trava) {
            trava = true;
            usando = thread;
            return true;
        }
        return false;
    }

    public boolean destravado(Threadd thread) {
        if (trava && usando == thread) {
            trava = false;
            usando = null;
            return true;
        }
        return false;
    }
}
