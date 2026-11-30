import org.example.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CentralLeitosTest {
    CentralLeitos central;
    Leito leito;

    @BeforeEach
    void setUp() {
        central = new CentralLeitos();
        leito = new Leito(101, "UTI");
    }

    @Test
    void deveInternarPaciente() {
        Tarefa internacao = new InternacaoTarefa(leito);
        central.executarTarefa(internacao);

        assertEquals("Leito ocupado", leito.getSituacao());
    }

    @Test
    void deveDarAltaPaciente() {
        Tarefa alta = new AltaTarefa(leito);
        central.executarTarefa(alta);

        assertEquals("Leito livre", leito.getSituacao());
    }

    @Test
    void deveCancelarAltaPaciente() {
        Tarefa internacao = new InternacaoTarefa(leito);
        Tarefa alta = new AltaTarefa(leito);

        central.executarTarefa(internacao);
        central.executarTarefa(alta);

        central.cancelarUltimaTarefa();

        assertEquals("Leito ocupado", leito.getSituacao());
    }

    @Test
    void deveCancelarInternacaoPaciente() {
        Tarefa internacao = new InternacaoTarefa(leito);
        central.executarTarefa(internacao);

        central.cancelarUltimaTarefa();

        assertEquals("Leito livre", leito.getSituacao());
    }
}