package org.example.decorator;

public class Limpeza extends ServicoQuartoDecorator{

    public Limpeza(ServicoQuarto servicoQuarto) {
        super(servicoQuarto);
    }

    public float getPercentualAumentoServico() {
        return 2.0f;
    }
}
