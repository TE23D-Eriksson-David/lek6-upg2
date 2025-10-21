public class SkolKlass {
    
private String klassNamn;
private Larare Lärare;
private Elev[] Elever;

public SkolKlass(String klassNamn, Larare Lärare, Elev[] Elever){
    this.klassNamn = klassNamn;
    this.Lärare = Lärare;
    this.Elever = Elever; 
}

public void set_elever(Elev[] Elever){
this.Elever = Elever;
}

public Elev[] get_elever(){
    return this.Elever;
}

public void set_lärare(Larare Lärare){
this.Lärare = Lärare;
}

public Larare get_lärare(){
    return this.Lärare;
}

}
