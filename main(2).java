import java.util.ArrayList;
import java.util.List;

// classe principal
public class Main{
    public static void main(String [] args){
        List <Pagamento> listaDePagamento = new ArrayList<>();
        
        listaDePagamento.add(new Pix(100.00, "aluno@gmail.com"));
        listaDePagamento.add(new Dinheiro(50.00, 60.00));
        listaDePagamento.add(new Cartao(250.00, "123-456-789"));
        
        System.out.println("==== Processando Pagamentos ====");
        
        //chamada polimorfismo
        for (Pagamento p : listaDePagamento){
            p.processarPagamento();
        }
    }
    
    abstract static class Pagamento{
        private double valor;
        
        public Pagamento(double valor){
            this.valor = valor;
        }
        public double getValor(){
            return valor;
        }
        public abstract void processarPagamento();
    }
    
    static class Pix extends Pagamento{
        private String chavePix;
        
        public Pix(double valor, String chavePix){
            super(valor);
            this.chavePix = chavePix;
        } 
        @Override
        public void processarPagamento(){
            System.out.println("\n[PIX] Pagamento de R$" + getValor() +
            " realizado via chave " + chavePix);
        }
    }    
    
    static class Dinheiro extends Pagamento{
        private double valorEntregue;
        
        public Dinheiro(double valor, double valorEntregue){
            super(valor);
            this.valorEntregue = valorEntregue;
        }
        @Override
        public void processarPagamento(){
            double troco = valorEntregue - getValor();
            System.out.println("\n[DINHEIRO] Pagamento de R$" + getValor() +
            " Recebido em espécie.");
            System.out.println(" Valor entregue: R$" + valorEntregue + 
            "| Troco: R$ " + troco);
        }
    }
    
    static class Cartao extends Pagamento{
        private String numeroCartao;
        
        public Cartao(double valor, String numeroCartao){
            super(valor);
            this.numeroCartao = numeroCartao;
        }
        @Override
        public void processarPagamento(){
            System.out.println("\n[CARTAO] Pagamento de R$ " + getValor() + 
            " aprovado no cartão: " + numeroCartao);
        }
    }
}
