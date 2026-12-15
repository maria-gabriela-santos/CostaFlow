 import java.util.Scanner;
 import java.util.ArrayList;
import java.util.InputMismatchException;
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
        int outrogasto=2;
        double meta=0;
        double guardado=0; 
                    
    do {
    try {
        System.out.print("Digite sua renda: ");
        renda = entrada.nextDouble();
    } catch (InputMismatchException e) {
        System.out.println("Digite apenas numeros");
        entrada.next();
        renda = 0;
    }
    if (renda <= 0) {
        System.out.println("Valor invalido, digite um valor maior que zero");
    }
} while (renda <= 0);

                   System.out.printf("Renda cadastrada: R$ %.2f\n", renda);

 ArrayList<Gasto> gastos = new ArrayList<>();

ArrayList<Limite> limites = new ArrayList<>();
                   
                                    while (rodando){
                                        System.out.println("=================================");
System.out.println("          C O S T A F L O W");
System.out.println("=================================");
                                        System.out.println();
    System.out.println("---- Menu ----");
    System.out.println("1-Cadastrar Gastos");
    System.out.println("2-Listar gastos");
    System.out.println("3-Ver total e Saldo");                       System.out.println("4-Total por categoria");
 System.out.println("5-Definir limite por categoria");  
System.out.println("6-Remover gasto");
 System.out.println("7-Editar gasto");      
                                         System.out.println("8-Meta de reserva");     
  System.out.println("0-Sair");
     System.out.print("Escolha uma opcao: ");
       int opcao= -1;
 try{
   opcao=entrada.nextInt();
 }catch(InputMismatchException e){
   System.out.println("Digite apenas numeros");
   entrada.next();
 }
                                      
       switch(opcao){
           
           case 1: 
             do{                
           Gasto g = new Gasto();
          boolean valorok=false;
          boolean outrook=false;     
          while(!valorok){
            try { System.out.print("Valor: ");
      g.valor=entrada.nextDouble();
      valorok=true;                
      }catch 
      (InputMismatchException e) {
    System.out.println("Digite apenas numeros");
    entrada.next();
}
          }         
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

       while(!outrook){

   try{
       System.out.println("Deseja cadastrar outro Gasto? 1-Sim/2-Nao");
       outrogasto=entrada.nextInt();
       outrook=true;
   }catch(InputMismatchException e) {
       System.out.println("Digite apenas numeros");
       entrada.next();
   }
           
       }         
        
  }while(outrogasto==1);
System.out.println();
     System.out.println();
               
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
        System.out.println();
     System.out.println();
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
               System.out.println();
     System.out.println();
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
                         System.out.println();
     System.out.println();          
             break;    

           case 5:
     boolean limiteok=false;
    
 System.out.println("Defina quanto voce quer gastar, no maximo, em uma categoria.");

   Limite l = new Limite();
                     
 System.out.print("Categoria: ");
     l.categoria=entrada.next();
                     while(!limiteok) {
      try{
       System.out.print("Limite: ");
     l.valorlimite=entrada.nextDouble();
       limiteok=true;
     } catch (InputMismatchException e){
       System.out.println("Limite invalido, digite apenas numeros");
       entrada.next();
     }
           
                     }
                                      
        limites.add(l);                           
System.out.printf("Limite de %s definido: R$ %.2f\n", l.categoria, l.valorlimite);
   System.out.println();
     System.out.println();
         break;                            
           case 6:
    
    int numeroremover=-1;                               
   if(gastos.size()==0){
       System.out.println("Nenhum gasto registrado");
  }else{      

System.out.printf("%-4s %-12s %-12s %10s%n", "N", "Categoria", "Data", "Valor");
System.out.println("-----------------------------------------");
                     
               for(int i=0;i<gastos.size();i++){
      Gasto itens=gastos.get(i);
         System.out.printf("%-4d %-12s %-12s %10.2f%n", i + 1, itens.categoria, itens.data, itens.valor);
               }

   System.out.print("Digite o numero que deseja remover: ");

try{
       numeroremover=entrada.nextInt();
}catch(InputMismatchException e){
       System.out.println("Digite apenas numeros");
       entrada.next();
       numeroremover=-1;
}      
  if(numeroremover>=1 && numeroremover<= gastos.size()){
 Gasto gastoremovido=gastos.get(numeroremover- 1);
       totalgasto=totalgasto-gastoremovido.valor;         
     gastos.remove(numeroremover-1);
       System.out.println("Gasto removido!");
  }else{
        System.out.println("Numero invalido");    
  }                  
   }           
               System.out.println();
     System.out.println();
break;

            case 7:

   int numeroeditar=-1;                               
   if(gastos.size()==0){
       System.out.println("Nenhum gasto registrado");
  }else{      

System.out.printf("%-4s %-12s %-12s %10s%n", "N", "Categoria", "Data", "Valor");
System.out.println("-----------------------------------------");
                     
               for(int i=0;i<gastos.size();i++){
      Gasto itens=gastos.get(i);
         System.out.printf("%-4d %-12s %-12s %10.2f%n", i + 1, itens.categoria, itens.data, itens.valor);
               }

   System.out.print("Digite o numero que deseja editar: ");

       try{
              numeroeditar=entrada.nextInt();
       }catch(InputMismatchException e){
         System.out.println("Digite apenas numeros");
             entrada.next();
           numeroeditar=-1;   
       }
               
  if(numeroeditar>=1 && numeroeditar<= gastos.size()){
 Gasto gastoeditar=gastos.get(numeroeditar- 1);
       totalgasto=totalgasto-gastoeditar.valor;    

    boolean editok=false;
      while(!editok){

    try{
        System.out.print("Valor novo: "); 
        gastoeditar.valor=entrada.nextDouble();
        editok=true;
    } catch(InputMismatchException e){
        System.out.println("Digite apenas numero");
            entrada.next();
    }

          
      }

   System.out.println("Digite os novos valores para alteracao");
           
    System.out.print("Categoria nova: ");
        gastoeditar.categoria=entrada.next();

     System.out.print("Data nova: ");
    gastoeditar.data=entrada.next();
                 
  totalgasto=totalgasto+gastoeditar.valor;         
  System.out.println("Gasto atualizado!");
                 
  }else{
        System.out.println("Numero invalido");    

  }
   }                                   
               System.out.println();
     System.out.println();
    break;

           case 8:

   if(meta==0){
     do{
       try{
   System.out.print("Defina sua meta de reserva: ");
         meta=entrada.nextDouble();
       }catch (InputMismatchException e) {
        System.out.println("Digite apenas numeros");
        entrada.next();
        meta = 0;
       }
       if(meta<=0){
    System.out.println("Valor invalido");
                      
       }                 
   }while(meta<=0);      
   }         
       double valorguardado = 0;
       boolean guardadook = false;

  while(!guardadook){
      try{
          System.out.print("Quanto voce guardou agora? ");
          valorguardado=entrada.nextDouble(); 
          guardadook=true;
          
     }catch(InputMismatchException e){
          System.out.println("Digite apenas numeros");
          entrada.next();
      }
  }
    guardado=guardado+valorguardado;

   double faltam=meta-guardado;
       if(faltam<0){
         faltam= 0;          
       }                        
          double porcentagem=guardado/meta* 100;
                                     
System.out.printf("Objetivo: R$  %.2f | Juntado: R$ %.2f | Faltam: R$ %.2f | %.1f%%\n",meta, guardado, faltam, porcentagem);      

 if(guardado>=meta){
     System.out.println("Parabens! Voce atingiu a sua meta");       
 }
        System.out.println();
     System.out.println();                            
                 break;                                       
           case 0:
               System.out.println("Saindo...");
               rodando=false;
               System.out.println();
     System.out.println();
               break;
               
           default:
               System.out.println("Opcao invalida");
               
       }
           
        

        
    }
}
    }
