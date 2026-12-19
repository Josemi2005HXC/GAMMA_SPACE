public class Personaje {
    
    //-----Atributos

    private String nombre;
    private String clase;
    private String subClase;
    private String raza;
    private String subRaza;
    private int fuerza;
    private int resistencia;
    private int agilidad;
    private int percepcion;
    private int carisma;
    private int suerte;
    private int vida;

    //-----Metodos

    public Personaje(String nombre, String clase, String subClase, 
        String raza, String subRaza, int fuerza, int resistencia, int agilidad,
        int inteligencia, int percepcion, int carisma, int suerte, int vida){
        
        this.nombre = nombre;
        this.clase = clase;
        this.subClase = subClase;
        this.raza = raza;
        this.subRaza = subRaza;
        this.fuerza = fuerza;
        this.resistencia = resistencia;
        this.agilidad = agilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public String getSubClase() {
        return subClase;
    }

    public void setSubClase(String subClase) {
        this.subClase = subClase;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getSubRaza() {
        return subRaza;
    }

    public void setSubRaza(String subRaza) {
        this.subRaza = subRaza;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    public int getAgilidad() {
        return agilidad;
    }

    public void setAgilidad(int agilidad) {
        this.agilidad = agilidad;
    }

    public int getPercepcion() {
        return percepcion;
    }

    public void setPercepcion(int percepcion) {
        this.percepcion = percepcion;
    }

    public int getCarisma() {
        return carisma;
    }

    public void setCarisma(int carisma) {
        this.carisma = carisma;
    }

    public int getSuerte() {
        return suerte;
    }

    public void setSuerte(int suerte) {
        this.suerte = suerte;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    





}
