package org.example.decorator;

public class EntregaRefeicao extends ServicoQuartoDecorator {
    public EntregaRefeicao(ServicoQuarto servicoQuarto) {
        super(servicoQuarto);
    }
    public float getPercentualAumentoServico() {
        return 5.0f;
    }
}
