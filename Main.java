public class Main {
    public static void main(String[] args) {
        // 1. Criando um objeto do sistema ANTIGO
        MPay oldPayment = new MpayImpl();
        oldPayment.setCreditCardNo("4111-2222-3333-4444");
        oldPayment.setCustomerName("Ernandes Costa");
        oldPayment.setCardExpMonth("12");
        oldPayment.setCardExpYear("2030");
        oldPayment.setCardCVVNo((short) 123);
        oldPayment.setAmount(150.00);

        // 2. Usando o ADAPTER para conectar ao sistema NOVO
        PPay adapter = new PPayAdapter(oldPayment);

        // 3. Testando a compatibilidade
        System.out.println("--- Teste de Migração (Adapter) ---");
        testPPay(adapter);
    }

    // Método de teste exigido pelo professor
    public static void testPPay(PPay pp){
        System.out.println("Titular: " + pp.getCardOwnerName());
        System.out.println("Cartão: " + pp.getCustCardNo());
        System.out.println("Validade: " + pp.getCardExpMonthDate()); // Deve sair 12/2030
        System.out.println("CVV: " + pp.getCVVNo());
        System.out.println("Valor: " + pp.getTotalAmount());
    }
}