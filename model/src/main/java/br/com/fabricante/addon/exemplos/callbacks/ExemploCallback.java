package br.com.fabricante.addon.exemplos.callbacks;

import br.com.sankhya.modelcore.custommodule.ICustomCallBack;
import br.com.sankhya.studio.annotations.hooks.Callback;
import br.com.sankhya.studio.annotations.hooks.CallbackEvent;
import br.com.sankhya.studio.annotations.hooks.CallbackWhen;

import java.util.Map;
import java.util.logging.Logger;

/**
 * Exemplo de Callback no Addon.*

 * Para mais informações sobre a criação e utilização de Callback,
 consulte a documentação oficial da Sankhya em:
 <a href="https://developer.sankhya.com.br/docs/08_callback">Callbacks: Reagindo a Eventos de Documentos</a>

 * Ponto importante: Para criar um callback, anote uma classe que implementa br.com.sankhya.modelcore.custommodule.ICustomCallBack com @Callback.
 A classe deve implementar o método call(String id, Map<String, Object> data).
     * id: O ID do evento que disparou o callback
     * data: Um mapa contendo dados contextuais sobre o evento. O conteúdo deste mapa varia para cada CallbackEvent. O @Callback se diferencia por fornecer um mapa de dados (data) mais rico e específico para cada evento.
 */
@Callback(when = CallbackWhen.BEFORE, event = CallbackEvent.INSERTION, description = "Callback Executa Antes de...")
public class ExemploCallback implements ICustomCallBack {

    private static final Logger log = Logger.getLogger(ExemploCallback.class.getName());

    @Override
    public Object call(String id, Map<String, Object> data) {
        log.info("Callback foi chamado.");
        return null;
    }
}
