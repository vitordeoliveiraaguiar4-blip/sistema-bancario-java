// Classe principal - demonstra o uso da classe Cliente
public class GerenciaBanco {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Vitor", "Aguiar", "000.000.000-00", 1000.00);

        System.out.println("Cliente: " + cliente.getNome() + " " + cliente.getSobrenome());
        System.out.println("Saldo inicial: R$ " + cliente.getSaldo());

        cliente.depositar(500.00);
        System.out.println("Após depósito: R$ " + cliente.getSaldo());

        boolean saqueOk = cliente.sacar(300.00);
        System.out.println("Saque realizado: " + saqueOk);
        System.out.println("Saldo final: R$ " + cliente.getSaldo());
    }
}
