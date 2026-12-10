 import java.util.ArrayList;
class Gasto { double valor;
             String categoria;
             String data;
            }
class Limite {
      String categoria;
      double valorlimite;
         }

class Main {
    public static void main(String[] args) {
 Scanner entrada=new Scanner(System.in);
        boolean rodando=true;
        double renda,totalgasto=0;
        int outrogasto;
                   
    do{    
    System.out.print("Digite sua renda: ");
             renda=entrada.nextDouble();
  if(renda<=0){
    System.out.println("Valor invalido, digite um valor maior que zero");
  }
    } while (renda<=0); 

                   System.out.printf("Renda cadastrada: R$ %.2f\n", renda);

 ArrayList<Gasto> gastos = new ArrayList<>();

ArrayList<Limite> limites = new ArrayList<>();
                   
                                    while (rodando) {
 System.out.println("Bem-Vindo(a) ao CostaFlow");
    System.out.println("Menu");
    System.out.println("1-Cadastrar Gastos");
    System.out.println("2-Listar gastos");
    System.out.println("3-Ver total e Saldo");                       System.out.println("4-Total por categoria");
 System.out.println("5-Definir limite por categoria");                            
  System.out.println("0-Sair");
     System.out.print("Escolha uma opcao: ");
       int opcao=entrada.nextInt();
                                                   
       switch(opcao){
           case 1: 
             do{               
               Gasto g = new Gasto();
      System.out.print("Valor: ");
               g.valor = entrada.nextDouble();      
      System.out.print("Categoria: ");
         g.categoria = entrada.next();
      System.out.print("Data: ");
         g.data = entrada.next();
          gastos.add(g);  
                            
 for(int j=0; j< limites.size(); j++){
     Limite lim=limites.get(j);
       if(lim.categoria.equalsIgnoreCase(g.categoria)){
    System.out.println("Limite encontrado");
          double somacat=0;
 for(int k=0; k<gastos.size();k++){
    Gasto  itemk=gastos.get(k);
      if(itemk.categoria.equalsIgnoreCase(lim.categoria)){
        somacat=somacat+itemk.valor;             
      }                   
 }     
  if(somacat>lim.valorlimite){
     System.out.printf("ATENCAO: voce passou R$ %.2f do limite de %s!\n", somacat-lim.valorlimite,lim.categoria);
  }
                      
       }     
                
 }
                            
       totalgasto=totalgasto+g.valor;
         if(totalgasto>renda){
              System.out.printf("ALERTA: gastos acima da renda em %.2f. Hora de segurar o bolso!\n",totalgasto-renda);
               }
         System.out.printf("%-4s %-12s %-12s %10s%n", "N", "Categoria", "Data", "Valor");
System.out.println("-----------------------------------------");    

          System.out.printf("%-4d %-12s %-12s %10.2f%n", gastos.size(), g.categoria, g.data, g.valor);                  
               
     System.out.println("Deseja cadastrar outro Gasto? 1-Sim/2-Nao");
   outrogasto=entrada.nextInt();                    
  }while(outrogasto==1);
               break;
                                     
           case 2:
      if(gastos.size()==0){
       System.out.println("Nenhum gasto registrado");
  }else{      

System.out.printf("%-4s %-12s %-12s %10s%n", "N", "Categoria", "Data", "Valor");
System.out.println("-----------------------------------------");
                     
               for(int i=0;i<gastos.size();i++){
      Gasto itens=gastos.get(i);
         System.out.printf("%-4d %-12s %-12s %10.2f%n", i + 1, itens.categoria, itens.data, itens.valor);
               }
                     }
               break;
                                     
           case 3:
           double total=0;
     for(int i=0; i<gastos.size();i++){
      Gasto itens=gastos.get(i);
       total=total+itens.valor;
     }
     double saldo=renda-total;
               System.out.printf("Total: R$ %.2f | Saldo: R$ %.2f\n", total, saldo);
         if(saldo<0){
          System.out.println("Atencao: Gasto alem do limite");  
              }
               
               break;

           case 4:  
                                     double totalcategoria=0;
     System.out.print("Categoria: ");         String categoriabusca=entrada.next();
         for(int i=0;i<gastos.size();i++){                            Gasto itens=gastos.get(i);
  if(itens.categoria.equalsIgnoreCase(categoriabusca)){
   totalcategoria=totalcategoria+itens.valor;
  }
  }
  System.out.printf("%s -- %.2f\n",categoriabusca, totalcategoria);
                                     
             break;    

           case 5:
                                
 System.out.println("Defina quanto voce quer gastar, no maximo, em uma categoria.");
                                     
      Limite l = new Limite();   

 System.out.print("Categoria: ");
     l.categoria=entrada.next();
                                     
System.out.print("Limite: ");
     l.valorlimite=entrada.nextDouble();
                                     
        limites.add(l);                           
System.out.printf("Limite de %s definido: R$ %.2f\n", l.categoria, l.valorlimite);

         break;                            
                                     
           case 0:
               System.out.println("Saindo...");
               rodando=false;
               break;
               
           default:
               System.out.println("Opcao invalida");
               
       }
           
        

        
    }
}
          }
