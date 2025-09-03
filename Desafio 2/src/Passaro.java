public class Passaro extends Animal{
    private double envergadura;
    
    public double getEvergadura() {
        return envergadura;
    }


    public void setEvergadura(double evergadura) {
        this.envergadura = evergadura;
    }

    @Override
    public String toString() {
        return getNome() + ", Envergadura: " + getEvergadura() + "m";
    }
}
