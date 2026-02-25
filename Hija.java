public class Hija extends Animal {
    protected String raza;
    protected String sonido;

    @Override
    public void hacerSonido(){
        System.out.println("nombre: "+nombre);
        System.out.println("edad: "+edad);
        System.out.println("raza: "+this.raza);
        System.out.println("este animal: "+sonido);
    }

}
