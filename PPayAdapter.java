public class PPayAdapter implements PPay {

    private MPay mpay;

    public PPayAdapter(MPay mpay) {
        this.mpay = mpay;
    }

    @Override
    public String getCustCardNo() {
        return mpay.getCreditCardNo();
    }

    @Override
    public String getCardOwnerName() {
        return mpay.getCustomerName();
    }

    @Override
    public String getCardExpMonthDate() {
        // Lógica de adaptação: O sistema novo espera MM/AA.
        // O sistema antigo tem mês e ano separados.
        return mpay.getCardExpMonth() + "/" + mpay.getCardExpYear();
    }

    @Override
    public Integer getCVVNo() {
        // Conversão de tipo: Short (antigo) -> Integer (novo)
        if (mpay.getCardCVVNo() != null) {
            return mpay.getCardCVVNo().intValue();
        }
        return 0;
    }

    @Override
    public Double getTotalAmount() {
        return mpay.getAmount();
    }

    // Setters vazios pois o enunciado foca na leitura (get)
    @Override public void setCustCardNo(String custCardNo) {}
    @Override public void setCardOwnerName(String cardOwnerName) {}
    @Override public void setCardExpMonthDate(String cardExpMonthDate) {}
    @Override public void setCVVNo(Integer cVVNo) {}
    @Override public void setTotalAmount(Double totalAmount) {}
}