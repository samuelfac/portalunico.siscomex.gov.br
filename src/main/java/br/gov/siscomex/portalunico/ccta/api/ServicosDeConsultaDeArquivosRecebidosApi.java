package br.gov.siscomex.portalunico.ccta.api;

import br.gov.siscomex.portalunico.ccta.model.Recebimento;
import br.gov.siscomex.portalunico.ccta.model.RespostaRecebimento;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.validation.constraints.NotNull;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;

/**
 * Consultas e Operações - Modal Aéreo e Rodoviário
 *
 * <p><h4>Introdução</h4><p style=\"margin-bottom: 1em; margin-top: 1em;\">Bem-vindo à Application Programming Interface (API) de interação com o    novo Sistema de Controle de Carga e Trânsito (CCT Importação - Modal Aéreo e Rodoviário). Trata-se de um conjunto de rotinas e    padrões de programação para acesso a um aplicativo de software baseado nos padrões Web, que permitirá a     manifestação e gestão do fluxo logístico de viagens e cargas dentro do Portal Único de Comércio Exterior.</p><p style=\"margin-bottom: 1em; margin-top: 1em;\">A documentação a seguir descreve os serviços da versão atual do sistema,     disponível no ambiente de validação do setor privado. Não há, até o momento, versão disponível para uso em produção.  O intuito da API é permitir que as empresas possam realizar testes, preparando as adaptações necessárias em seus  sistemas. As informações encaminhadas para os endpoints, neste momento, não terão valor legal, nem serão  reaproveitadas em produção.</p>     <p style=\"margin-bottom: 1em; margin-top: 1em;\">Os perfis de acesso que podem utilizar cada serviço encontram-se listados no       manual do usuário. Os Operadores de Remessa Postal/Expressa podem atuar como transportador, agente de carga,       depositário ou importador, desde que devidamente cadastrados nestes perfis de atuação.       As ESATA (Empresas de Serviços Auxiliares ao Transporte Aéreo) podem interagir com os serviços desde que possuam       representação para atuar como transportador ou agente de carga. Para executar as ações relacionadas à recepção de carga e       à chegada de veículo terrestre (trânsito aduaneiro), os recintos aduaneiros (depositários) devem utilizar os serviços       disponibilizados pela <a               href=\"https://api-docs.portalunico.siscomex.gov.br/swagger/rcnt.html\">API Recintos Aduaneiros</a>.</p><p style=\"margin-bottom: 1em; margin-top: 1em;\">Para a utilização dos serviços do CCT Importação – Modal Aéreo e Rodoviário, a     autenticação via certificação digital por e-CPF é obrigatória. Na seção <a          href=\"https://docs.portalunico.siscomex.gov.br/introducao-api-publica/\">Introdução</a> da API do Portal Único de     Comércio Exterior, podem ser encontradas as orientações gerais sobre os padrões de comunicação dos serviços, os     procedimentos para autenticação e os códigos de resposta das requisições.</p><p style=\"margin-bottom: 1em; margin-top: 1em;\">Os serviços, a princípio, não estarão disponíveis no horário de 1:00h às     3:00h, em virtude de parada programada dos sistemas de comércio exterior.</p><h4>URLs de Acesso</h4><p style=\"margin-bottom: 1em; margin-top: 1em;\">Para utilizar os servi&ccedil;os dispon&iacute;veis nessa API deve-se     seguir o seguinte padr&atilde;o de URL:</p><p style=\"margin-bottom: 1em; margin-top: 1em;\"><em>https://{ambiente}/<strong>ccta</strong>/{servi&ccedil;o}</em></p><p style=\"margin-bottom: 1em; margin-top: 1em;\">Onde, em <strong>{ambiente}</strong> deve-se informar o ambiente     desejado dentro os ambientes dispon&iacute;veis na tabela abaixo e em <strong>{servi&ccedil;o}</strong> utilizar a     URL do servi&ccedil;o desejado.</p><style type=\"text/css\">     .tg {          border-collapse: collapse;          border-color: #bbb;          border-spacing: 0;          width: 604px;     }     .tg td {          background-color: #E0FFEB;          border-color: #bbb;          border-style: solid;          border-width: 1px;          color: #594F4F;          font-family: Arial, sans-serif;          font-size: 14px;          overflow: hidden;          padding: 10px 5px;          word-break: normal;     }     .tg th {          background-color: #9DE0AD;          border-color: #bbb;          border-style: solid;          border-width: 1px;          color: #493F3F;          font-family: Arial, sans-serif;          font-size: 14px;          font-weight: normal;          overflow: hidden;          padding: 10px 5px;          word-break: normal;     }     .tg .tg-cabecalho {          text-align: left;          vertical-align: top     }     .tg .tg-corpo {          border-color: inherit;          text-align: left;          vertical-align: top     }</style><span id=\"ip1\">&nbsp;</span><table class=\"tg\" style=\"width: 100%;\" aria-describedby=\"ip1\">     <thead>          <tr>               <th class=\"tg-cabecalho\"><span style=\"font-weight:bold\">Nome do ambiente</span></th>               <th class=\"tg-cabecalho\"><span style=\"font-weight:bold\">URL de acesso</span></th>               <th class=\"tg-cabecalho\"><span style=\"font-weight:bold\">Público alvo</span></th>          </tr>     </thead>     <tbody>          <tr>               <td class=\"tg-corpo\">Ambiente de Homologação</td>               <td class=\"tg-corpo\">hom.pucomex.serpro.gov.br</td>               <td class=\"tg-corpo\">Intervenientes Públicos</br>(conforme perfil de acesso)</td>          </tr>          <tr>               <td class=\"tg-corpo\">Ambiente de Validação das Empresas</td>               <td class=\"tg-corpo\">val.portalunico.siscomex.gov.br</td>               <td class=\"tg-corpo\">Intervenientes Privados</td>          </tr>          <tr>               <td class=\"\\tg-corpo\">Ambiente de Produção</td>               <td class=\"\\tg-corpo\">portalunico.siscomex.gov.br</td>               <td class=\"tg-corpo\">Todos Intervenientes</br>(públicos e privados)</td>          </tr>     </tbody></table><p style=\"margin-bottom: 1em; margin-top: 1em;\">&nbsp;</p><p style=\"margin-bottom: 1em; margin-top: 1em;\"><strong>Exemplo:</strong> Para o servi&ccedil;o \"Consultar Situação de     Arquivos por Número de Protocolo\" a URL &eacute; \"/api/ext/check/received-files/{protocolNumber}\".</p><p style=\"margin-bottom: 1em; margin-top: 1em;\">Logo, abaixo temos um exemplo de URL completa considerando o ambiente de     Valida&ccedil;&atilde;o, consumindo este servi&ccedil;o </p><p style=\"margin-bottom: 1em; margin-top: 1em;\">     <em>https://val.portalunico.siscomex.gov.br/ccta/api/ext/check/received-files/{protocolNumber}</em></p></br>
 *
 */
@Path("/")
@Api(value = "/", description = "")
public interface ServicosDeConsultaDeArquivosRecebidosApi {

    /**
     * Consultar Situação de Arquivos por Número de Protocolo
     * <p>
     * &lt;p style&#x3D;\&quot;margin-bottom: 1em; margin-top: 1em;\&quot;&gt;Consulta, para um determinado número de protocolo, a situação atual do processamento do arquivo enviado. O número de protocolo é aquele gerado pelo sistema após o recebimento do arquivo, quando o mesmo passa pela validação do XSD da IATA.&lt;/p&gt;&lt;p style&#x3D;\&quot;margin-bottom: 1em; margin-top: 1em;\&quot;&gt;As situações podem ser:&lt;/p&gt;&lt;ul&gt;&lt;li&gt;&lt;em&gt;Received&lt;/em&gt; – Aguardando processamento.&lt;/li&gt;&lt;li&gt;&lt;em&gt;Processed&lt;/em&gt; – Processamento realizado com sucesso, com gravação dos dados na base de dados.&lt;/li&gt;&lt;li&gt;&lt;em&gt;Rejected&lt;/em&gt; – Arquivo rejeitado por erro no processamento. Neste caso, a lista de erros encontrados é exibida.&lt;/li&gt;&lt;/ul&gt;
     *
     */
    @GET
    @Path("/api/ext/check/received-files/{protocolNumber}")
    @Produces({"application/json"})
    @ApiOperation(value = "Consultar Situação de Arquivos por Número de Protocolo", notes = "<p style=\"margin-bottom: 1em; margin-top: 1em;\">Consulta, para um determinado número de protocolo, a situação atual do processamento do arquivo enviado. O número de protocolo é aquele gerado pelo sistema após o recebimento do arquivo, quando o mesmo passa pela validação do XSD da IATA.</p><p style=\"margin-bottom: 1em; margin-top: 1em;\">As situações podem ser:</p><ul><li><em>Received</em> – Aguardando processamento.</li><li><em>Processed</em> – Processamento realizado com sucesso, com gravação dos dados na base de dados.</li><li><em>Rejected</em> – Arquivo rejeitado por erro no processamento. Neste caso, a lista de erros encontrados é exibida.</li></ul>", tags = {"Servicos de Consulta de Arquivos Recebidos"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = Recebimento.class),
            @ApiResponse(code = 400, message = "Requisição mal formatada"),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida"),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso"),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio"),
            @ApiResponse(code = 500, message = "Erro interno no servidor")})
    Recebimento consultarRecepcaoPorProtocoloUsingGET1(@ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Este token é recuperado no parâmetro Set-Token no response da autenticação", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Este token é recuperado no parâmetro X-CSRF-Token no response da autenticação", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken, @ApiParam(value = "Número do protocolo.<br/>Tamanho: 36<br/>Formato: AAAAAAAA-AAAA-AAAA-AAAA-AAAAAAAAAAAA", required = true) @PathParam("protocolNumber") String protocolNumber);

    /**
     * Consultar Situação de Arquivos por Data
     * <p>
     * &lt;p style&#x3D;\&quot;margin-bottom: 1em; margin-top: 1em;\&quot;&gt;Consulta, para uma determinada data, a lista de arquivos enviados que passaram pela validação do XSD da IATA, tendo número de protocolo gerado. O retorno traz a situação atual do processamento de cada arquivo.&lt;/p&gt;&lt;p style&#x3D;\&quot;margin-bottom: 1em; margin-top: 1em;\&quot;&gt;As situações podem ser:&lt;/p&gt;&lt;ul&gt;&lt;li&gt;&lt;em&gt;Received&lt;/em&gt; – Aguardando processamento.&lt;/li&gt;&lt;li&gt;&lt;em&gt;Processed&lt;/em&gt; – Processamento realizado com sucesso, com gravação dos dados na base.&lt;/li&gt;&lt;li&gt;&lt;em&gt;Rejected&lt;/em&gt; – Arquivo rejeitado por erro no processamento. Neste caso, a lista de erros encontrados é exibida.&lt;/li&gt;&lt;/ul&gt;
     *
     */
    @GET
    @Path("/api/ext/check/received-files")
    @Produces({"application/json"})
    @ApiOperation(value = "Consultar Situação de Arquivos por Data", notes = "<p style=\"margin-bottom: 1em; margin-top: 1em;\">Consulta, para uma determinada data, a lista de arquivos enviados que passaram pela validação do XSD da IATA, tendo número de protocolo gerado. O retorno traz a situação atual do processamento de cada arquivo.</p><p style=\"margin-bottom: 1em; margin-top: 1em;\">As situações podem ser:</p><ul><li><em>Received</em> – Aguardando processamento.</li><li><em>Processed</em> – Processamento realizado com sucesso, com gravação dos dados na base.</li><li><em>Rejected</em> – Arquivo rejeitado por erro no processamento. Neste caso, a lista de erros encontrados é exibida.</li></ul>", tags = {"Servicos de Consulta de Arquivos Recebidos"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = RespostaRecebimento.class),
            @ApiResponse(code = 204, message = "Operação realizada com sucesso. Nenhum conteúdo retornado"),
            @ApiResponse(code = 400, message = "Requisição mal formatada"),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida"),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso"),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio"),
            @ApiResponse(code = 500, message = "Erro interno no servidor")})
    RespostaRecebimento consultarRecepcaoUsingGET1(@ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Este token é recuperado no parâmetro Set-Token no response da autenticação", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Este token é recuperado no parâmetro X-CSRF-Token no response da autenticação", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken, @NotNull @ApiParam(value = "Data de término período recebimento do arquivo  Tamanho: 10  Formato YYYY-MM-DD ou YYYY-MM-DD'T'HH:MI:SS", required = true) @QueryParam("endDate") String endDate, @NotNull @ApiParam(value = "Data de início período recebimento do arquivo  Tamanho: 10  Formato YYYY-MM-DD ou YYYY-MM-DD'T'HH:MI:SS", required = true) @QueryParam("startDate") String startDate, @ApiParam(value = "CNPJ do Transportador (Cia Aérea) ou do Agente de Carga responsável pelo envio do arquivo  Tamanho mínimo: 8  Tamanho máximo: 14  Formato: NNNNNNNNNNNNNN") @QueryParam("cnpj") String cnpj);
}

