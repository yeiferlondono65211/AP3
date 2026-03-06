package polinomios;
import javax.swing.JOptionPane;

public class Forma1 {
    //atributos
    private int DU, VPF1[];
    public String[] Vs;
    //Metodos

    public Forma1(int Grado) {
        this.DU = Grado +1 ;
        VPF1 = new int[DU + 1];
        VPF1[0] = Grado; 
    }

    public int getDU() {
        return DU;
    }

    public void setDU(int DU) {
        this.DU = DU;
    }

    public int getVPF1(int i) {
        return VPF1[i];
    }

    public void setVPF1(int d, int i) {
        VPF1[i] = d;
    }

    public static int  Grado(String Vs[])
    {
        int mayor = 0;
        int exp; 
        for (int i=1; i<Vs.length; i = i+2)
        {
            exp =Integer.parseInt(Vs[i]);
            if (exp>mayor){
                mayor=exp;
            
            }
        }
        
        return mayor;
    }
    
    public String[] Ajustar(String Vs[]){
        int c = 0;
        for (int i=0; i < Vs.length; i++ ){
            if (Vs[i]!=null){
                c++;
            }
        }
        String [] NVs= new String[c];
        int j=0;
        for (int i =0; i<Vs.length; i++)
        {
            if (Vs[i]!=null){
                NVs[j]=Vs[i];
                j++;
            }    
        }
        return NVs;
    }
    
    public void Mostrar(String[] Vs){
        for (int i = 0; i < Vs.length; i++) {
            System.out.print("|"+Vs[i]+"|");
        }
        System.out.println();
    }
    
    
    public void LlenarPoli(String Vs[]){
        int coe,exp,pos;
        
        for (int i=1; i<=DU;i++){
            VPF1[i]=0;
        }
        
            for (int i=0; i<Vs.length; i= i+2)
            {
                coe = Integer.parseInt(Vs[i]); //recorre el vector dado
                if (i+1<Vs.length)
                {
                    exp = Integer.parseInt(Vs[i+1]);
                }else {exp=0;}//se obtiene el exp y si no hay se le da valor de 0
                
                
            pos=DU-exp;     
            
            if (pos >=1 && pos <=DU)//verificamos que la posicion sea valida
            
            {
                VPF1[pos]+=coe;
                        
            }
            }
        
        
        }
    public void MostrarForma1() {
    for (int i = 0; i < VPF1.length; i++) {
        System.out.print("|" + VPF1[i] + "|");
    }
    System.out.println();
    }    
    
    public int ObternerCoe(int exp)
    {
        int pos = DU -exp;
            if (pos >= 1 && pos <= DU)
            {
                return VPF1[pos];
            }
    return 0;
    }
    
    public static Forma1 Sumar(Forma1 A, Forma1 B){
        int GA = A.getVPF1(0);
        int GB = B.getVPF1(0);
        int GS;
        if (GA>GB){
            GS = GA;
        }else 
        {
            GS =GB;
        }
        
        Forma1 Rsuma = new Forma1(GS);
        for (int i = 0; i <= GS; i++)
        {
            int suma = A.ObternerCoe(i)+B.ObternerCoe(i);
            int posGS = Rsuma.getDU()-i;
            Rsuma.setVPF1(suma, posGS);
            
        }
        return Rsuma;
        
        
    
    
    }
 
   
    public String[] quitarceros(String Vs[])
    {
        int c=0; 
        for (int i=0; i <Vs.length; i= i+2)
        {
            if(Vs[i]!= null)
            {
                int coe = Integer.parseInt(Vs[i]);
                
                if (coe !=0)
                {
                    c = c+2;
                }
            }
    
        }
        
        String[] VC = new String [c];
        int j=0;
        for (int i=0; i< Vs.length; i=i+2)
        {
            if (Vs[i] != null)
            {
                int coe = Integer.parseInt(Vs[i]);
                
                if (coe !=0 )
                {
                    VC[j]=Vs[i];
                    VC[j+1]= Vs[i+1];
                    j= j+2;
                }
            }
        }
       return VC; 
    }

    public void mostrarsincero()
    {
        for (int i=0; i < VPF1.length;i++)
        {
            if (VPF1[i]!=0){
                System.out.print("|"+VPF1[i]+"|");
            }
        
        }
        
    }
    
    
    
    
    
    public static Forma1 Multiplicar(Forma1 A, Forma1 B)
    {
        int GA = A.getVPF1(0);
        int GB = B.getVPF1(0);
        int GM = GA + GB;
        
        Forma1 RM = new Forma1(GM);
        
        for(int i =0; i<=GA; i++)
        
        {
            int coeA = A.ObternerCoe(i);
            if(coeA !=0){
            for (int j=0; j <= GB;j++)
            {
                int coeB = B.ObternerCoe(j);
                
                if(coeB!=0){
                int coeRM = coeA * coeB;
                int expR = i+j; 
                int pos = RM.getDU()-expR;
                if(pos>= 1 && pos <= RM.getDU())
                {
                    int act= RM.getVPF1(pos);
                    RM.setVPF1(act+coeRM, pos);
                }
            }
        }
        }    
        }    
        return RM;
    }
}