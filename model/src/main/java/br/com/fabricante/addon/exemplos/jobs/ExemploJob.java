package br.com.fabricante.addon.exemplos.jobs;

import br.com.sankhya.studio.annotations.Job;
import br.com.sankhya.studio.annotations.enums.EJBTransactionType;
import br.com.sankhya.studio.stereotypes.IJob;

import java.util.logging.Logger;

/**
 * Exemplo de Job agendado no Addon.*

 * Para mais informações sobre a criação e utilização de job,
  consulte a documentação oficial da Sankhya em:
  <a href="https://developer.sankhya.com.br/docs/jobs-agendados-com-job">Jobs Agendados com `@Job`</a>

 * Ponto importante: Para criar um Job, basta seguir dois passos: Anotar uma classe com @Job e implementar a interface IJob.
 */
@Job(serviceName = "ExemploJobSP", frequency = "&1000", transactionType = EJBTransactionType.Supports)
public class ExemploJob extends IJob {

    private static final Logger log = Logger.getLogger(ExemploJob.class.getName());

    @Override
    public void onSchedule() {
        log.info("Job Local foi chamado.");
    }
}
