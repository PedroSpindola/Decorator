package org.example.decorator;

public abstract class ServicoQuartoDecorator implements ServicoQuarto{
    private ServicoQuarto servicoQuarto;
    public ServicoQuartoDecorator(ServicoQuarto servicoQuarto) {
        this.servicoQuarto = servicoQuarto;
    }

    public ServicoQuarto getServicoQuarto() {
        return servicoQuarto;
    }

    public void setServicoQuarto(ServicoQuarto servicoQuarto) {
        this.servicoQuarto = servicoQuarto;
    }

    public abstract float getPercentualAumentoServico();

    public float getValorServico() {
        return this.servicoQuarto.getValorServico() *(1+this.getPercentualAumentoServico()/100);
    }
}
