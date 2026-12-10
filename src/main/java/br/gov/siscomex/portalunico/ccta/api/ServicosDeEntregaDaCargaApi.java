package br.gov.siscomex.portalunico.ccta.api;

import br.gov.siscomex.portalunico.ccta.model.EntregaCarga;
import br.gov.siscomex.portalunico.ccta.model.RetornoConsultaImpedimentosEntregaImportador;
import br.gov.siscomex.portalunico.ccta.model.RetornoSolicitacaEntregaImportador;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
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
public interface ServicosDeEntregaDaCargaApi {

    /**
     * Possibilitar a entrega da carga
     * <p>
     * &lt;p style&#x3D;\&quot;margin-bottom: 1em; margin-top: 1em;\&quot;&gt;Esse serviço tem por objetivo possibilitar a entrega da carga para o destinatário final, através do conhecimento de carga/DSIC e do documento de saída vinculado ao mesmo. A entrega poderá ser realizada de forma total ou parcial.&lt;/p&gt;&lt;p style&#x3D;\&quot;margin-bottom: 1em; margin-top: 1em;\&quot;&gt;Também  possibilita a entrega da Duimp do tipo SED Entrada/Saida Ficta ou de SED Nacionalização Entreposto, que não tem conhecimento de carga vinculado no CCT Importação. Esta entrega somente poderá ser realizada de forma total.&lt;/p&gt;&lt;p style&#x3D;\&quot;margin-bottom: 1em; margin-top: 1em;\&quot;&gt;O processamento dessa entrega é realizado de forma assíncrona, sendo retornado apenas o número de protocolo para consulta posterior.&lt;/p&gt;
     *
     */
    @POST
    @Path("/api/ext/entregas-carga")
    @Consumes({"application/json"})
    @Produces({"application/json"})
    @ApiOperation(value = "Possibilitar a entrega da carga", notes = "<p style=\"margin-bottom: 1em; margin-top: 1em;\">Esse serviço tem por objetivo possibilitar a entrega da carga para o destinatário final, através do conhecimento de carga/DSIC e do documento de saída vinculado ao mesmo. A entrega poderá ser realizada de forma total ou parcial.</p><p style=\"margin-bottom: 1em; margin-top: 1em;\">Também  possibilita a entrega da Duimp do tipo SED Entrada/Saida Ficta ou de SED Nacionalização Entreposto, que não tem conhecimento de carga vinculado no CCT Importação. Esta entrega somente poderá ser realizada de forma total.</p><p style=\"margin-bottom: 1em; margin-top: 1em;\">O processamento dessa entrega é realizado de forma assíncrona, sendo retornado apenas o número de protocolo para consulta posterior.</p>", tags = {"Servicos de Entrega da Carga"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = RetornoSolicitacaEntregaImportador.class),
            @ApiResponse(code = 204, message = "Operação realizada com sucesso. Nenhum conteúdo retornado"),
            @ApiResponse(code = 400, message = "Requisição mal formatada"),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida"),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso"),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio"),
            @ApiResponse(code = 500, message = "Erro interno no servidor")})
    RetornoSolicitacaEntregaImportador entregaImportadorUsingPOST1(@ApiParam(value = "Dados da entrega da carga", required = true) @Valid EntregaCarga body, @ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Este token é recuperado no parâmetro Set-Token no response da autenticação", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Este token é recuperado no parâmetro X-CSRF-Token no response da autenticação", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken);

    /**
     * Consultar a lista de impedimentos e condições para realização da entrega da carga
     * <p>
     * &lt;p style&#x3D;\&quot;margin-bottom: 1em; margin-top: 1em;\&quot;&gt;Esse serviço tem por objetivo retornar a lista de impedimentos e condições para a realização da entrega da carga.&lt;/p&gt;
     *
     */
    @GET
    @Path("/api/ext/entregas-carga/impedimentos")
    @Produces({"application/json"})
    @ApiOperation(value = "Consultar a lista de impedimentos e condições para realização da entrega da carga", notes = "<p style=\"margin-bottom: 1em; margin-top: 1em;\">Esse serviço tem por objetivo retornar a lista de impedimentos e condições para a realização da entrega da carga.</p>", tags = {"Servicos de Entrega da Carga"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = RetornoConsultaImpedimentosEntregaImportador.class),
            @ApiResponse(code = 204, message = "Operação realizada com sucesso. Nenhum conteúdo retornado"),
            @ApiResponse(code = 400, message = "Requisição mal formatada"),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida"),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso"),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio"),
            @ApiResponse(code = 500, message = "Erro interno no servidor")})
    RetornoConsultaImpedimentosEntregaImportador impedimentosEntregaImportadorUsingGET1(@ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Este token é recuperado no parâmetro Set-Token no response da autenticação", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Este token é recuperado no parâmetro X-CSRF-Token no response da autenticação", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken, @NotNull @ApiParam(value = "Número de documento de saída<br/>Tamanho mínimo: 1<br/>Tamanho máximo:17<br/> Formato: NNNNNNNNNNNNNNNNN", required = true) @QueryParam("numeroDocumentoSaida") String numeroDocumentoSaida, @NotNull @ApiParam(value = "Tipo de documento de saída. O CRT não pode ser vinculado ao documento de saída DI (vinculação automática).", required = true, allowableValues = "DI, PROCESSO, EDMOV, OUTROS, PMD, PDE_TR, DSI, DSI_FORMULARIO, DUIMP") @QueryParam("tipoDocumentoSaida") String tipoDocumentoSaida, @ApiParam(value = "CNPJ do responsável pelo arquivo do conhecimento de carga.<br/>Somente deve ser informado para conhecimentos do tipo HAWB<br/>Tamanho: 8<br/>Formato: NNNNNNNN ou <br/>Tamanho: 14<br/>Formato: NNNNNNNNNNNNNN") @QueryParam("cnpjResponsavelArquivo") String cnpjResponsavelArquivo, @ApiParam(value = "Data da emissão do conhecimento.<br/>Obrigatório para tipos de conhecimento AWB, MAWB, HAWB (conhecimentos do aéreo) e CRT (Conhecimento Internacional de Transporte Rodoviário).<br/>Para o tipo DSIC não deve ser informado.<br/>Formato: yyyy-MM-dd") @QueryParam("dataEmissao") String dataEmissao, @ApiParam(value = "Identificação da carga (AWB/MAWB/HAWB/DSIC/CRT)<br/>Tamanho mínimo: 1<br/>Tamanho máximo: 35") @QueryParam("identificacaoCarga") String identificacaoCarga, @ApiParam(value = "Tipo de carga. <p>Os tipos podem ser:</p><ul><li><em>740</em> – Air Waybill.</li><li><em>741</em> – Master Air Waybill.</li><li><em>703</em> – House Air Waybill.</li><li><em>14</em> – DSIC - Documento Subsidiário de Identificação de Carga.</li><li><em>13</em> – CRT - Conhecimento Internacional de Transporte Rodoviário.</li></ul>", allowableValues = "740, 741, 703, 14, 13") @QueryParam("tipoCarga") String tipoCarga);
}

