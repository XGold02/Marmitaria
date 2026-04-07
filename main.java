public class main {
    public static void main(String[] args) {
        Marmitaria marmitaria = new Marmitaria();
        marmitaria.iniciar();
    }

    public static void mostrarMenu(){
        int opcao = -1;
        do{
            System.out.println("===== MENU =====");
            System.out.println("1 - Pedidos");
            System.out.println("2 - Clientes");
            System.out.println("0 - Sair"); 
            opcao = scanner.nextInt();
            
        }
    }

    public static void validarEscolha(int op){
        switch(op){
            case 1:
                // Lógica para pedidos
                break;
            case 2:
                // Lógica para clientes
                break;
            case 0:
                System.out.println("Saindo do sistema...");
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }
    }

    public static void menuPedidos(){
        
    }

}