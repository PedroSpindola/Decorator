package org.example.decorator;

public class Hidromassagem extends ServicoQuartoDecorator{

    public Hidromassagem(ServicoQuarto servicoQuarto) {
        super(servicoQuarto);
    }


    public float getPercentualAumentoServico() {
        return 20.0f;
    }
}
