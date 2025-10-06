package br.com.fabricante.addon.exemplos.services;

import br.com.fabricante.addon.exemplos.dto.RequestDTO;
import br.com.fabricante.addon.exemplos.dto.ResponseDTO;
import br.com.sankhya.studio.annotations.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Exemplo de Serviço no Add-on.
 *
 * Para mais informações sobre a criação e utilização de serviços,
 * consulte a documentação oficial da Sankhya em:
 * <a href="https://developer.sankhya.com.br/docs/09_service">
 * A Camada de Serviço (`@Service`)</a>
 *
 * Ponto importante: Na arquitetura Sankhya, os Serviços desempenham o papel equivalente a Controllers (endpoint). Nomeei a classe como Controller,
 * porém o nome do serviço (serviceName) deve terminar obrigatoriamente com o sufixo **SP**.
 */
@Service(serviceName = "ExemploServiceSP")
public class ExemploController {

    //Exemplo com utilização de DTO de requisição e resposta
    public ResponseDTO testeComDTO(RequestDTO request) throws Exception {
        //Recebe os dados do DTO da requisição
        String nome = request.getNome();
        //Pode enviar o documento para um processamento, por exemplo.
        String documento = request.getDocumento();
        //processadorDocumentos.processar(documento);

        //Após o processamento, monta ae retorna com o DTO de resposta
        ResponseDTO response = new ResponseDTO();

        response.setMensagem("Olá " + nome + ", seu documento foi processado com sucesso!");
        response.setCodigoParceiro("123456");

        return response;
    }

    //Exemplo com utilização de MAP, mas podem ser utilizados diferentes retornos conforme a necessidade do projeto
    public Map<String, Object> testeComMap() throws Exception {
        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", "Teste Service.");
        response.put("CODPARC", "123456");
        return response;
    }
}
