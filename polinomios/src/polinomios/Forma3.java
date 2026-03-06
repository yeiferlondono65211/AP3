package polinomios;


public class Forma3 {
    //Atributos
    private Nodo Punta;

    public Forma3() {
        this.Punta = null;
    }

    public Nodo getPunta() {
        return Punta;
    }

    public void setPunta(Nodo Punta) {
        this.Punta = Punta;
    }
    public void InsertFinal(int Coe,int Exp ){
        
        Nodo P = Punta, x = new Nodo(Coe, Exp);
        
        if (Punta==null){
            
            Punta = x;
        
        }
        else {
            while (P.getLiga() != null ){
                P = P.getLiga();
            }
            P.setLiga(x);
        }
    
    
    }
    public void LlenarPoli(String Vs[])
    {
        int j=0;
                
        //ciclo vector string 
                //insertar al final(int Vs[i-1],Vs [i]);
        
    
    }
    
    //inserat termino
    //mostrar lista
    
}