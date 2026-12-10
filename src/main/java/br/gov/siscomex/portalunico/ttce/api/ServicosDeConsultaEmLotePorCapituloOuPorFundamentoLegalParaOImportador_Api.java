package br.gov.siscomex.portalunico.ttce.api;

import br.gov.siscomex.portalunico.ttce.model.ArquivoJsonImportadorV2RetornoDTO;
import br.gov.siscomex.portalunico.ttce.model.ExceptionCover;
import br.gov.siscomex.portalunico.ttce.model.RespostaVerificarAtualizacoesAlternativasDTO;
import br.gov.siscomex.portalunico.ttce.model.RespostaVerificarAtualizacoesCapitulosDTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import java.io.File;
import java.time.LocalDate;

/**
 * Tratamento Tributário
 *
 * <p><hr/><h4>Introdução</h4><p>O <strong>Tratamento Tributário do Comércio Exterior (TT ou TTCE)</strong> é o sistema responsável pelo cálculo de tributos incidentes na Importação, Exportação e Transporte de mercadorias. Com base nas informações de NCM, país de origem e valor aduaneiro, o sistema retorna o cálculo dos tributos incidentes em uma operação do Comércio Exterior.</p><p>Nesta documentação, será apresentada uma API, cujo objetivo é retornar os dados para auxiliar o importador a preencher a lista de 'tributos' no JSON dos serviços da DUIMP.</p><hr/><style type=\"text/css\"> div.info tr, div.info th, div.info td { border: 1px solid lightgray; padding: 5px !important } </style><h4>URLs de Acesso</h4><p>Para utilizar os serviços disponíveis nessa API deve-se seguir o seguinte padrão de URL:</p><p><em>https://{ambiente}/<strong>ttce</strong>{serviço}</em></p><p>Onde, em <strong>{ambiente}</strong> deve-se informar a <strong>URL de Acesso</strong> do ambiente desejado, dentre os ambientes disponíveis na tabela abaixo, e em <strong>{serviço}</strong> utilizar a URI do serviço desejado.</p><table style=\"width: 100%\"><thead   ><tr><th  >Nome do Ambiente</th>    <th  >URL de Acesso</th>    <th  >Público Alvo</th></tr></thead><tbody><tr><td    >Ambiente de Homologação</td><td  >hom.pucomex.serpro.gov.br</td><td  >Intervenientes Públicos (conforme perfil de acesso)</td></tr><tr><td>Ambiente de Validação das Empresas</td><td  >val.portalunico.siscomex.gov.br</td><td  >Intervenientes Privados</td></tr><tr><td  >Ambiente de Produção</td><td  >portalunico.siscomex.gov.br</td><td  >Todos Intervenientes (públicos e privados)</td></tr></tbody></table><br/><hr/><h4>Dados de apoio e documentação adicional</h4><p>- Para consultar dados de apoio, <a href=\"/pages/exemplos/ttce/dados-apoio/index.html\" target=\"_blank\">clique aqui</a>.</p><p>- Para consultar informações de acesso, <a href=\"/pages/exemplos/ttce/acesso/index.html\" target=\"_blank\">clique aqui</a>.</p><p>- Para consultar a documentação adicional sobre a API de consulta individual (por NCM), <a href=\"/pages/exemplos/ttce/documentacao-adicional-api-consulta-individual/index.html\" target=\"_blank\">clique aqui</a>.</p><p>- Para consultar a documentação adicional sobre a API de consulta em lote (por Capítulo ou por Fundamento Legal), <a href=\"/pages/exemplos/ttce/documentacao-adicional-api-consulta-lote/index.html\" target=\"_blank\">clique aqui</a>.</p><hr/>
 *
 */
@Path("/")
@Api(value = "/", description = "")
public interface ServicosDeConsultaEmLotePorCapituloOuPorFundamentoLegalParaOImportador_Api {

    /**
     * Retorna um arquivo (download), no formato JSON, correspondente aos parâmetros de entrada: capítulo da NCM, data do fato gerador e hash do conteúdo do arquivo. O hash deve ser obtido usando os seguintes endpoints: /api/ext/importacao/ncm-capitulos/{capitulo}/hash e/ou /api/ext/importacao/ncm-capitulos/hash.
     * <p>
     * Retorna um arquivo (download), no formato JSON, correspondente aos parâmetros de entrada: capítulo da NCM, data do fato gerador e hash do conteúdo do arquivo. O hash deve ser obtido usando os seguintes endpoints: /api/ext/importacao/ncm-capitulos/{capitulo}/hash e/ou /api/ext/importacao/ncm-capitulos/hash.
     *
     */
    @GET
    @Path("/api/ext/importacao/ncm-capitulos/{capitulo}/tratamentos-tributarios")
    @Produces({"*/*", "application/json"})
    @ApiOperation(value = "Retorna um arquivo (download), no formato JSON, correspondente aos parâmetros de entrada: capítulo da NCM, data do fato gerador e hash do conteúdo do arquivo. O hash deve ser obtido usando os seguintes endpoints: /api/ext/importacao/ncm-capitulos/{capitulo}/hash e/ou /api/ext/importacao/ncm-capitulos/hash.", notes = "Retorna um arquivo (download), no formato JSON, correspondente aos parâmetros de entrada: capítulo da NCM, data do fato gerador e hash do conteúdo do arquivo. O hash deve ser obtido usando os seguintes endpoints: /api/ext/importacao/ncm-capitulos/{capitulo}/hash e/ou /api/ext/importacao/ncm-capitulos/hash.", tags = {"Servicos de consulta em lote (por Capitulo ou por Fundamento Legal) para o importador."})
    @ApiResponses(value = {
            @ApiResponse(code = 204, message = "Operação realizada com sucesso. Nenhum conteúdo retornado"),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida", response = ExceptionCover.class),
            @ApiResponse(code = 400, message = "Requisição mal formatada", response = ExceptionCover.class),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso", response = ExceptionCover.class),
            @ApiResponse(code = 500, message = "Erro interno no servidor", response = ExceptionCover.class),
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = File.class),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio", response = ExceptionCover.class)})
    File capituloBaixar(@ApiParam(value = "Código do capítulo da NCM, com dois dígitos.", required = true) @PathParam("capitulo") String capitulo, @NotNull @ApiParam(value = "Data do fato gerador, no formato YYYY-MM-DD.", required = true) @QueryParam("data") LocalDate data, @NotNull @ApiParam(value = "Hash do conteúdo do arquivo desejado.", required = true) @QueryParam("hash") String hash, @ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Recuperado no parâmetro Set-Token no response da autenticação.", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Recuperado no parâmetro X-CSRF-Token no response da autenticação.", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken);

    /**
     * Retorna o nome e o hash correspondente ao arquivo de tratamentos tributários de um capítulo e data fornecidos pelo usuário. Caso esse arquivo ainda não tenha sido gerado, o sistema informará que ele está sendo construído e a chamada deve ser refeita dentro de alguns instantes para obter o hash.
     * <p>
     * Retorna o nome e o hash correspondente ao arquivo de tratamentos tributários de um capítulo e data fornecidos pelo usuário. Caso esse arquivo ainda não tenha sido gerado, o sistema informará que ele está sendo construído e a chamada deve ser refeita dentro de alguns instantes para obter o hash.
     *
     */
    @GET
    @Path("/api/ext/importacao/ncm-capitulos/{capitulo}/hash")
    @Produces({"application/json", "*/*"})
    @ApiOperation(value = "Retorna o nome e o hash correspondente ao arquivo de tratamentos tributários de um capítulo e data fornecidos pelo usuário. Caso esse arquivo ainda não tenha sido gerado, o sistema informará que ele está sendo construído e a chamada deve ser refeita dentro de alguns instantes para obter o hash.", notes = "Retorna o nome e o hash correspondente ao arquivo de tratamentos tributários de um capítulo e data fornecidos pelo usuário. Caso esse arquivo ainda não tenha sido gerado, o sistema informará que ele está sendo construído e a chamada deve ser refeita dentro de alguns instantes para obter o hash.", tags = {"Servicos de consulta em lote (por Capitulo ou por Fundamento Legal) para o importador."})
    @ApiResponses(value = {
            @ApiResponse(code = 204, message = "Operação realizada com sucesso. Nenhum conteúdo retornado"),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = ArquivoJsonImportadorV2RetornoDTO.class),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida", response = ExceptionCover.class),
            @ApiResponse(code = 400, message = "Requisição mal formatada", response = ExceptionCover.class),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso", response = ExceptionCover.class),
            @ApiResponse(code = 500, message = "Erro interno no servidor", response = ExceptionCover.class),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio", response = ExceptionCover.class)})
    ArquivoJsonImportadorV2RetornoDTO capituloHash(@ApiParam(value = "Código do capítulo da NCM, com dois dígitos.", required = true) @PathParam("capitulo") String capitulo, @NotNull @ApiParam(value = "Data do fato gerador, no formato YYYY-MM-DD.", required = true) @QueryParam("data") LocalDate data, @ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Recuperado no parâmetro Set-Token no response da autenticação.", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Recuperado no parâmetro X-CSRF-Token no response da autenticação.", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken);

    /**
     * Retorna um arquivo (download), no formato JSON, correspondente aos parâmetros de entrada: código do fundamento legal de nomenclatura alternativa, data do fato gerador e hash do conteúdo do arquivo. O hash deve ser obtido usando os seguintes endpoints: /api/ext/importacao/fundamentos-legais/{codigoFundamentoLegal}/nomenclatura-alternativas/hash e/ou /api/ext/importacao/fundamentos-legais/nomenclatura-alternativas/hashes.
     * <p>
     * Retorna um arquivo (download), no formato JSON, correspondente aos parâmetros de entrada: código do fundamento legal de nomenclatura alternativa, data do fato gerador e hash do conteúdo do arquivo. O hash deve ser obtido usando os seguintes endpoints: /api/ext/importacao/fundamentos-legais/{codigoFundamentoLegal}/nomenclatura-alternativas/hash e/ou /api/ext/importacao/fundamentos-legais/nomenclatura-alternativas/hashes.
     *
     */
    @GET
    @Path("/api/ext/importacao/fundamentos-legais/{codigoFundamentoLegal}/nomenclaturas-alternativas/tratamentos-tributarios")
    @Produces({"*/*", "application/json"})
    @ApiOperation(value = "Retorna um arquivo (download), no formato JSON, correspondente aos parâmetros de entrada: código do fundamento legal de nomenclatura alternativa, data do fato gerador e hash do conteúdo do arquivo. O hash deve ser obtido usando os seguintes endpoints: /api/ext/importacao/fundamentos-legais/{codigoFundamentoLegal}/nomenclatura-alternativas/hash e/ou /api/ext/importacao/fundamentos-legais/nomenclatura-alternativas/hashes.", notes = "Retorna um arquivo (download), no formato JSON, correspondente aos parâmetros de entrada: código do fundamento legal de nomenclatura alternativa, data do fato gerador e hash do conteúdo do arquivo. O hash deve ser obtido usando os seguintes endpoints: /api/ext/importacao/fundamentos-legais/{codigoFundamentoLegal}/nomenclatura-alternativas/hash e/ou /api/ext/importacao/fundamentos-legais/nomenclatura-alternativas/hashes.", tags = {"Servicos de consulta em lote (por Capitulo ou por Fundamento Legal) para o importador."})
    @ApiResponses(value = {
            @ApiResponse(code = 204, message = "Operação realizada com sucesso. Nenhum conteúdo retornado"),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida", response = ExceptionCover.class),
            @ApiResponse(code = 400, message = "Requisição mal formatada", response = ExceptionCover.class),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso", response = ExceptionCover.class),
            @ApiResponse(code = 500, message = "Erro interno no servidor", response = ExceptionCover.class),
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = File.class),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio", response = ExceptionCover.class)})
    File nomenclaturasAlternativasBaixar(@Size(min = 4, max = 4) @ApiParam(value = "Código do Fundamento Legal, com 4 dígitos.", required = true) @PathParam("codigoFundamentoLegal") String codigoFundamentoLegal, @NotNull @ApiParam(value = "Data do fato gerador, no formato YYYY-MM-DD.", required = true) @QueryParam("data") LocalDate data, @NotNull @ApiParam(value = "Hash do conteúdo do arquivo desejado.", required = true) @QueryParam("hash") String hash, @ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Recuperado no parâmetro Set-Token no response da autenticação.", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Recuperado no parâmetro X-CSRF-Token no response da autenticação.", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken);

    /**
     * Retorna o nome e o hash correspondente ao arquivo de tratamentos tributários de nomenclatura alternativa de um fundamento legal e data fornecidos pelo usuário. Caso esse arquivo ainda não tenha sido gerado, o sistema informará que ele está sendo construído e a chamada deve ser refeita dentro de alguns instantes para obter o hash.
     * <p>
     * Retorna o nome e o hash correspondente ao arquivo de tratamentos tributários de nomenclatura alternativa de um fundamento legal e data fornecidos pelo usuário. Caso esse arquivo ainda não tenha sido gerado, o sistema informará que ele está sendo construído e a chamada deve ser refeita dentro de alguns instantes para obter o hash.
     *
     */
    @GET
    @Path("/api/ext/importacao/fundamentos-legais/{codigoFundamentoLegal}/nomenclaturas-alternativas/hash")
    @Produces({"application/json", "*/*"})
    @ApiOperation(value = "Retorna o nome e o hash correspondente ao arquivo de tratamentos tributários de nomenclatura alternativa de um fundamento legal e data fornecidos pelo usuário. Caso esse arquivo ainda não tenha sido gerado, o sistema informará que ele está sendo construído e a chamada deve ser refeita dentro de alguns instantes para obter o hash.", notes = "Retorna o nome e o hash correspondente ao arquivo de tratamentos tributários de nomenclatura alternativa de um fundamento legal e data fornecidos pelo usuário. Caso esse arquivo ainda não tenha sido gerado, o sistema informará que ele está sendo construído e a chamada deve ser refeita dentro de alguns instantes para obter o hash.", tags = {"Servicos de consulta em lote (por Capitulo ou por Fundamento Legal) para o importador."})
    @ApiResponses(value = {
            @ApiResponse(code = 204, message = "Operação realizada com sucesso. Nenhum conteúdo retornado"),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = ArquivoJsonImportadorV2RetornoDTO.class),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida", response = ExceptionCover.class),
            @ApiResponse(code = 400, message = "Requisição mal formatada", response = ExceptionCover.class),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso", response = ExceptionCover.class),
            @ApiResponse(code = 500, message = "Erro interno no servidor", response = ExceptionCover.class),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio", response = ExceptionCover.class)})
    ArquivoJsonImportadorV2RetornoDTO nomenclaturasAlternativasHash(@Size(min = 4, max = 4) @ApiParam(value = "Código do Fundamento Legal, com 4 dígitos.", required = true) @PathParam("codigoFundamentoLegal") String codigoFundamentoLegal, @NotNull @ApiParam(value = "Data do fato gerador, no formato yyyy-MM-dd.", required = true) @QueryParam("data") LocalDate data, @ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Recuperado no parâmetro Set-Token no response da autenticação.", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Recuperado no parâmetro X-CSRF-Token no response da autenticação.", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken);

    /**
     * Retorna a data atual, o hash correspondente ao arquivo de tratamentos tributários de cada fundamento legal de nomenclatura alternativa na data atual e o seu status.
     * <p>
     * Retorna a data dos dados e uma lista de hashes relativos aos arquivos de nomenclatura alternativa para os fundamentos legais, permitindo verificar se houve atualizações em relação à última consulta. Retorna uma lista com os capítulos, um status de geração e os respectivos códigos hash, para a data atual.
     *
     */
    @GET
    @Path("/api/ext/importacao/fundamentos-legais/nomenclaturas-alternativas/hashes")
    @Produces({"*/*", "application/json"})
    @ApiOperation(value = "Retorna a data atual, o hash correspondente ao arquivo de tratamentos tributários de cada fundamento legal de nomenclatura alternativa na data atual e o seu status.", notes = "Retorna a data dos dados e uma lista de hashes relativos aos arquivos de nomenclatura alternativa para os fundamentos legais, permitindo verificar se houve atualizações em relação à última consulta. Retorna uma lista com os capítulos, um status de geração e os respectivos códigos hash, para a data atual.", tags = {"Servicos de consulta em lote (por Capitulo ou por Fundamento Legal) para o importador."})
    @ApiResponses(value = {
            @ApiResponse(code = 204, message = "Operação realizada com sucesso. Nenhum conteúdo retornado"),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida", response = ExceptionCover.class),
            @ApiResponse(code = 400, message = "Requisição mal formatada", response = ExceptionCover.class),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso", response = ExceptionCover.class),
            @ApiResponse(code = 500, message = "Erro interno no servidor", response = ExceptionCover.class),
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = RespostaVerificarAtualizacoesAlternativasDTO.class),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio", response = ExceptionCover.class)})
    RespostaVerificarAtualizacoesAlternativasDTO verificarAtualizacaoAlternativas(@ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Recuperado no parâmetro Set-Token no response da autenticação.", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Recuperado no parâmetro X-CSRF-Token no response da autenticação.", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken);

    /**
     * Retorna a data atual, o hash correspondente ao arquivo de tratamentos tributários de cada capítulo de NCM na data atual e o seu status.
     * <p>
     * Retorna a data atual, o hash correspondente ao arquivo de tratamentos tributários de cada capítulo de NCM na data atual e o seu status.
     *
     */
    @GET
    @Path("/api/ext/importacao/ncm-capitulos/hashes")
    @Produces({"application/json", "*/*"})
    @ApiOperation(value = "Retorna a data atual, o hash correspondente ao arquivo de tratamentos tributários de cada capítulo de NCM na data atual e o seu status.", notes = "Retorna a data atual, o hash correspondente ao arquivo de tratamentos tributários de cada capítulo de NCM na data atual e o seu status.", tags = {"Servicos de consulta em lote (por Capitulo ou por Fundamento Legal) para o importador."})
    @ApiResponses(value = {
            @ApiResponse(code = 204, message = "Operação realizada com sucesso. Nenhum conteúdo retornado"),
            @ApiResponse(code = 200, message = "Operação realizada com sucesso", response = RespostaVerificarAtualizacoesCapitulosDTO.class),
            @ApiResponse(code = 404, message = "Recurso não encontrado"),
            @ApiResponse(code = 401, message = "Usuário não autenticado ou autenticação inválida", response = ExceptionCover.class),
            @ApiResponse(code = 400, message = "Requisição mal formatada", response = ExceptionCover.class),
            @ApiResponse(code = 403, message = "Usuário não tem permissão de acesso ao recurso", response = ExceptionCover.class),
            @ApiResponse(code = 500, message = "Erro interno no servidor", response = ExceptionCover.class),
            @ApiResponse(code = 422, message = "Erro(s) de validação da camada de negócio", response = ExceptionCover.class)})
    RespostaVerificarAtualizacoesCapitulosDTO verificarAtualizacaoCapitulos(@ApiParam(value = "JSON Web Token (JWT) contendo as informações do usuário. Recuperado no parâmetro Set-Token no response da autenticação.", required = true) @HeaderParam("Authorization") String authorization, @ApiParam(value = "Token de prevenção contra ataques CSRF. Recuperado no parâmetro X-CSRF-Token no response da autenticação.", required = true) @HeaderParam("X-CSRF-Token") String xCSRFToken);
}

