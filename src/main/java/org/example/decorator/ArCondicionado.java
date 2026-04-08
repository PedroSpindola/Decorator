package org.example.decorator;

public class ArCondicionado extends ServicoQuartoDecorator{
    public ArCondicionado(ServicoQuarto servicoQuarto) {
        super(servicoQuarto);
    }

    public float getPercentualAumentoServico() {
        return 10.0f;
    }
}
