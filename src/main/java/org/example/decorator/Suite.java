package org.example.decorator;

public abstract class Suite implements ServicoQuarto {
    private float ValorSuite;
    public Suite(){}
    public Suite(float ValorSuite) {
        this.ValorSuite = ValorSuite;
    }
    public float getValorServico() {
        return ValorSuite;
    }
}
