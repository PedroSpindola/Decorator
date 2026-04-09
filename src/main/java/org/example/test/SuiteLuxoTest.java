package org.example.test;

import org.example.decorator.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class SuiteLuxoTest {
    @Test
    public void deveRetornarPrecoSuite(){
        ServicoQuarto servicoQuarto = new SuiteLuxo(1000.0f);
        assertEquals(1000.0f, servicoQuarto.getValorServico(), 0.01f);
    }

    @Test
    public void deveRetornarPrecoSuiteLimpeza(){
        ServicoQuarto servicoQuarto = new Limpeza(new SuiteLuxo(1000.0f));
        assertEquals(1020.0f, servicoQuarto.getValorServico(), 0.01f);
    }
    @Test
    public void deveRetornarPrecoSuiteArCondicionado(){
        ServicoQuarto servicoQuarto = new ArCondicionado(new SuiteLuxo(1000.0f));
        assertEquals(1100.0f, servicoQuarto.getValorServico(), 0.01f);
    }
    @Test
    public void deveRetornarPrecoEntregaRefeicao(){
        ServicoQuarto servicoQuarto = new EntregaRefeicao(new SuiteLuxo(1000.0f));
        assertEquals(1050.0f, servicoQuarto.getValorServico(), 0.01f);
    }
    @Test
    public void deveRetornarPrecoSuiteHidromassagem(){
        ServicoQuarto servicoQuarto = new Hidromassagem(new SuiteLuxo(1000.0f));
        assertEquals(1200.0f, servicoQuarto.getValorServico(), 0.01f);
    }
    @Test
    public void deveRetornarPrecoSuiteLimpezaMaisEntregaRefeicao(){
        ServicoQuarto servicoQuarto = new EntregaRefeicao(new Limpeza(new SuiteLuxo(1000.0f)));
        assertEquals(1071.0f, servicoQuarto.getValorServico(), 0.01f);
    }
    @Test
    public void deveRetornarPrecoSuiteLimpezaMaisEntregaRefeicaoMaisArCondicionado(){
        ServicoQuarto servicoQuarto = new ArCondicionado(new EntregaRefeicao(new Limpeza(new SuiteLuxo(1000.0f))));
        assertEquals(1178.1f, servicoQuarto.getValorServico(), 0.01f);
    }
    @Test
    public void deveRetornarPrecoSuiteLimpezaMaisEntregaRefeicaoMaisArCondicionadoMaisHidromassagem(){
        ServicoQuarto servicoQuarto = new Hidromassagem(new ArCondicionado(new EntregaRefeicao(new Limpeza(new SuiteLuxo(1000.0f)))));
        assertEquals(1413.72f, servicoQuarto.getValorServico(), 0.01f);
    }
}
