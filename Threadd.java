public class Threadd {

    private Trava trava;
    private String nome;

    public Threadd(String nome, Trava trava) {
        this.trava = trava;
        this.nome = nome;
    }

    public void usarTrava() {
        if (trava.travado(this)){
            System.out.println("Thread: "+nome+" está na região critica e está usando a trava.");

        } else {
            System.out.println("Necessário esperar, outra Thread está em sua região crítica.");
        }
    }

    public void desTravar(){
        if (trava.destravado(this)){
            System.out.println("A Thread "+nome+" saiu de sua região crítica e liberou a trava.");
        }  else {
            System.out.println("A Thread "+nome+" não possui a trava então não pode liberá-la.");}
    }


}
