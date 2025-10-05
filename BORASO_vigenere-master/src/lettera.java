public class lettera {

    private char lettera;
    private int chiave;

    public lettera(char lettera, int chiave) {
        this.lettera = lettera;
        this.chiave=chiave;
    }
    public char criptazione(){
        char letteraCriptata;
        letteraCriptata=(char)(lettera+chiave);
        return letteraCriptata;
    }
    public char decriptazione(){
        char letteraCriptata;
        letteraCriptata=(char)(lettera-chiave);
        return letteraCriptata;
    }
}
