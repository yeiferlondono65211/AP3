package polinomios;
import javax.swing.JOptionPane;



public class Polinomios {

   public String[] Vs, Vs2;
    public  static void main(String[] args) {
        int opc = 0;
        
        String Vs[] = CrearVector();
        
        Forma1 tem = new Forma1(0); 
        Vs =tem.Ajustar(Vs);
        Vs =tem.quitarceros(Vs);

        int G1 = Forma1.Grado(Vs);
        Forma1 V1 = new Forma1(G1);
        //Vs = F1.Ajustar(Vs);        
        V1.Mostrar(Vs);
        V1.LlenarPoli(Vs);
        V1.MostrarForma1();

        //Forma2 F2 = new Forma2(NumeroTerminos());
        //Forma3 F3 = new Forma3();
        do{
            opc = Menu();
            switch (opc) {
                case 1:
                    String[] Vs2 = CrearVector();
                    Forma1 tem2 = new Forma1(0);
                    Vs2 = tem2.Ajustar(Vs2);
                    //Vs2 = tem2.quitarceros(Vs2;
                    int G2 = Forma1.Grado(Vs2);
                    Forma1 V2 = new Forma1(G2);
                    V2.Mostrar(Vs2);
                    V2.LlenarPoli(Vs2);
                    V2.MostrarForma1();
                    
                    
                    
                    Forma1 suma = Forma1.Sumar(V1, V2);
                    System.out.println("Resultado de la suma:");
                    //suma.quitarceros(Vs);
                    suma.MostrarForma1();
                    suma.mostrarsincero();
                    //F1.Sumar();
                    break;
                case 2:
                    String[] Vs3 = CrearVector();
                    Forma1 tem3 = new Forma1(0);
                    Vs3 = tem3.Ajustar(Vs3);
                    int G3 = Forma1.Grado(Vs3);
                    Forma1 V3 = new Forma1(G3);
                    V3.Mostrar(Vs3);
                    V3.LlenarPoli(Vs3);
                    V3.MostrarForma1();
                    
                    Forma1 Multi = Forma1.Multiplicar(V1, V3);
                    System.out.println("Resultado de la multiplicacion:");
                    Multi.MostrarForma1();
                    Multi.mostrarsincero();
                    
                    
                    break;
                case 3:
                    
                    break;    
                case 4:
                    
                    break;    
                case 0:
                    System.out.println("\nSaliendo...");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }
        }while(opc != 0);{
    
    
        }
        
        
        
        
        
}
    
    public static int Menu(){
        int opc = Integer.parseInt(JOptionPane.showInputDialog("""
                                                               *** MENU PRINCIPAL ***
                                                               1.Sumar. 
                                                               2.Multiplicar 
                                                               3.Insertar Termino. 
                                                               4.Eliminar termino. 
                                                               0.Salir. 
                                                               Ingrese una opción: 
                                                               """));
    
    return opc; 
    }
    public static String[] CrearVector(){
        int j = 0;
      String Cadena = JOptionPane.showInputDialog("ingrese el polinomio: ");
      char Vchar[] = Cadena.toCharArray();
     
      //Polinomios poli = new Polinomios();
     
      //poli.Vs=new String[Vchar.length];
      String Vs[] = new String[Vchar.length];  
      String S ="";
        for (int i = 0; i < Vchar.length; i++) {
              System.out.print("|"+Vchar[i]+"|");
        }
        for (int i = 0; i < Vchar.length; i++) {
            if (Vchar[i] == '-' || Character.isDigit(Vchar[i])){
                S = S+Vchar[i];
            }else{

                if(Vchar[i]=='x'){
                    Vs[j]=S;
                    S="";
                    j++;
                if(i+1 >= Vchar.length || Vchar[i+1] != '^'){
                    Vs[j] = "1";
                    j++;
                }    
                    
                    
                }else{
                    if(Vchar[i]=='^'){
                        Vs[j]=Character.toString(Vchar[i+1]);
                        
                        j++;
                        i++;
                    }
                   
                    }                    
                }}
        if (!S.equals("")){
            Vs[j]=S;          
            j++;
            Vs[j]="0";
            j++;
       
        }
        System.out.println("\n"+ j);
       
       
       
       return Vs;
       
}
        //3x^2-18x^5+2x^3-10x^8+26x-15
        //System.out.println("\n\n");
        /*for (int i = 0; i < Vs.length; i++) {
            System.out.print("|"+Vs[i]+"|");
        }*/
      
       
   
   

    
    
    
    
    
    public static int NumeroTerminos()
    {
        int cont=0;
        return cont; 
    }
}
