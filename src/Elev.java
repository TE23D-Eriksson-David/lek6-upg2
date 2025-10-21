public class Elev {
    
private int pnr;
private String namn;
private String klass; 


public Elev(int personumer,String namn, String klass){
    this.pnr = personumer;
    this.namn = namn;
    this.klass = klass;
}

public int get_pnr(){
    return this.pnr;
}

public String get_namn(){
    return this.namn;
}

public void set_namn(String newNamn){
    this.namn = newNamn;
}

public void set_klass(String newKlass){
    this.klass = newKlass;
}

}
