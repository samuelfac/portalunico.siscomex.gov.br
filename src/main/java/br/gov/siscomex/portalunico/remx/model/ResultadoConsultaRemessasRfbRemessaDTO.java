package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoConsultaRemessasRfbRemessaDTO", propOrder =
        {"numeroRemessa", "master", "infoFiscalizacao", "destinacaoComercial", "volumes", "totalVolumesRecebidos", "peso", "descricao", "valorRemessaDolar", "valorRemessaReal", "freteDolar", "freteReal", "freteModoPagto", "valorTributavelDolar", "valorTributavelReal", "valorMultasReal", "situacao", "txCambioDtRegistro", "atuacaoRFB", "informacoesComplementares", "pedidos", "dir", "destinatario", "remetente", "mercadorias", "selecoes", "ocorrencias", "remessaConforme", "ii", "cbs", "ibs", "multas", "multaMora", "jurosMora", "jurosOficio", "multaMoraCBS", "jurosMoraCBS", "divergencias", "documentosAnexados", "historicoOperacional", "informacaoEntrega"
        })

@XmlRootElement(name = "ResultadoConsultaRemessasRfbRemessaDTO")
public class ResultadoConsultaRemessasRfbRemessaDTO {

    @XmlElement(name = "numeroRemessa")
    @ApiModelProperty(value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "master")
    @ApiModelProperty(value = "Número do Master (11 caracteres numéricos) ou o número da Mala Postal (29 caracteres alfanuméricos).")
    /**
     * Número do Master (11 caracteres numéricos) ou o número da Mala Postal (29 caracteres alfanuméricos).
     **/
    private String master = null;

    @XmlElement(name = "infoFiscalizacao")
    @ApiModelProperty(value = "Informações de fiscalização. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Informações de fiscalização. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String infoFiscalizacao = null;

    @XmlElement(name = "destinacaoComercial")
    @ApiModelProperty(value = "Indica se a remessa tem destinação comercial ou não. Sim – 's' e Não – 'n'.")
    /**
     * Indica se a remessa tem destinação comercial ou não. Sim – 's' e Não – 'n'.
     **/
    private String destinacaoComercial = null;

    @XmlElement(name = "volumes")
    @ApiModelProperty(value = "Quantidade de volumes da remessa. Máximo de 4 caracteres numéricos (de 1 a 9999).")
    /**
     * Quantidade de volumes da remessa. Máximo de 4 caracteres numéricos (de 1 a 9999).
     **/
    private Integer volumes = null;

    @XmlElement(name = "totalVolumesRecebidos")
    @ApiModelProperty(value = "Quantidade de volumes que foram recebidos. Máximo de quatro caracteres numéricos (de 1 a 9999).")
    /**
     * Quantidade de volumes que foram recebidos. Máximo de quatro caracteres numéricos (de 1 a 9999).
     **/
    private Integer totalVolumesRecebidos = null;

    @XmlElement(name = "peso")
    @ApiModelProperty(value = "Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.")
    @Valid
    /**
     * Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.
     **/
    private BigDecimal peso = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(value = "Descrição da remessa. Máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Descrição da remessa. Máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String descricao = null;

    @XmlElement(name = "valorRemessaDolar")
    @ApiModelProperty(value = "Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorRemessaDolar = null;

    @XmlElement(name = "valorRemessaReal")
    @ApiModelProperty(value = "Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorRemessaReal = null;

    @XmlElement(name = "freteDolar")
    @ApiModelProperty(value = "Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal freteDolar = null;

    @XmlElement(name = "freteReal")
    @ApiModelProperty(value = "Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal freteReal = null;

    @XmlElement(name = "freteModoPagto")
    @ApiModelProperty(value = "Modo de pagamento do frete. Valores pré-definidos: 'PREPAID' ou 'COLLECT'.")
    /**
     * Modo de pagamento do frete. Valores pré-definidos: 'PREPAID' ou 'COLLECT'.
     **/
    private String freteModoPagto = null;

    @XmlElement(name = "valorTributavelDolar")
    @ApiModelProperty(value = "Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTributavelDolar = null;

    @XmlElement(name = "valorTributavelReal")
    @ApiModelProperty(value = "Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTributavelReal = null;

    @XmlElement(name = "valorMultasReal")
    @ApiModelProperty(value = "Valor total das multas da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total das multas da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorMultasReal = null;

    @XmlElement(name = "situacao")
    @ApiModelProperty(value = "Código da situação da remessa. O código da situação é composto por 2 dígitos.")
    /**
     * Código da situação da remessa. O código da situação é composto por 2 dígitos.
     **/
    private Integer situacao = null;

    @XmlElement(name = "txCambioDtRegistro")
    @ApiModelProperty(value = "Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.")
    /**
     * Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.
     **/
    private String txCambioDtRegistro = null;

    @XmlElement(name = "atuacaoRFB")
    @ApiModelProperty(value = "Indicativo sobre necessidade de atuação do fiscal RFB. Valores:<br/>Sim - \"s\";<br/>Não - \"n\".")
    /**
     * Indicativo sobre necessidade de atuação do fiscal RFB. Valores:<br/>Sim - \"s\";<br/>Não - \"n\".
     **/
    private String atuacaoRFB = null;

    @XmlElement(name = "informacoesComplementares")
    @ApiModelProperty(value = "Lista de todas as informações complementares da remessa. Cada informação complementar tem no máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    @Valid
    /**
     * Lista de todas as informações complementares da remessa. Cada informação complementar tem no máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private List<ResultadoConsultaInformacoesComplementaresDTO> informacoesComplementares = null;

    @XmlElement(name = "pedidos")
    @ApiModelProperty(value = "Lista de pedidos de revisão e devolução.")
    @Valid
    /**
     * Lista de pedidos de revisão e devolução.
     **/
    private List<ResultadoConsultaPedidosDTO> pedidos = null;

    @XmlElement(name = "dir")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaDeclaracaoRemessaRfbDTO dir = null;

    @XmlElement(name = "destinatario")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaRemessasRfbDestinatarioDTO destinatario = null;

    @XmlElement(name = "remetente")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaPessoaRemetenteDTO remetente = null;

    @XmlElement(name = "mercadorias")
    @ApiModelProperty(value = "Lista de mercadorias.")
    @Valid
    /**
     * Lista de mercadorias.
     **/
    private List<ResultadoConsultaMercadoriaDTO> mercadorias = null;

    @XmlElement(name = "selecoes")
    @ApiModelProperty(value = "Lista de seleções para fiscalização.")
    @Valid
    /**
     * Lista de seleções para fiscalização.
     **/
    private List<ResultadoConsultaSelecaoDTO> selecoes = null;

    @XmlElement(name = "ocorrencias")
    @ApiModelProperty(value = "Lista de ocorrências.")
    @Valid
    /**
     * Lista de ocorrências.
     **/
    private List<ResultadoConsultaOcorrenciaDTO> ocorrencias = null;

    @XmlElement(name = "remessaConforme")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaRemessaConformeDTO remessaConforme = null;

    @XmlElement(name = "ii")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaImpostoImportacaoDTO ii = null;

    @XmlElement(name = "cbs")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaCbsDTO cbs = null;

    @XmlElement(name = "ibs")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaIbsDTO ibs = null;

    @XmlElement(name = "multas")
    @ApiModelProperty(value = "Lista de multas.")
    @Valid
    /**
     * Lista de multas.
     **/
    private List<ResultadoConsultaMultaDTO> multas = null;

    @XmlElement(name = "multaMora")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaMultaMoraDTO multaMora = null;

    @XmlElement(name = "jurosMora")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaJurosMoraDTO jurosMora = null;

    @XmlElement(name = "jurosOficio")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaJurosOficioDTO jurosOficio = null;

    @XmlElement(name = "multaMoraCBS")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaMultaMoraDTO multaMoraCBS = null;

    @XmlElement(name = "jurosMoraCBS")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaJurosMoraDTO jurosMoraCBS = null;

    @XmlElement(name = "divergencias")
    @ApiModelProperty(value = "Lista de divergências.")
    @Valid
    /**
     * Lista de divergências.
     **/
    private List<ResultadoConsultaDivergenciaDTO> divergencias = null;

    @XmlElement(name = "documentosAnexados")
    @ApiModelProperty(value = "Lista de documentos anexados.")
    @Valid
    /**
     * Lista de documentos anexados.
     **/
    private List<ResultadoConsultaDocumentoAnexadoDTO> documentosAnexados = null;

    @XmlElement(name = "historicoOperacional")
    @ApiModelProperty(value = "Lista de dados do histórico operacional.")
    @Valid
    /**
     * Lista de dados do histórico operacional.
     **/
    private List<ResultadoConsultaRemessasRfbHistoricoOperacionalDTO> historicoOperacional = null;

    @XmlElement(name = "informacaoEntrega")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaInformacaoEntregaDTO informacaoEntrega = null;

    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return numeroRemessa
     **/
    @JsonProperty("numeroRemessa")
    public String getNumeroRemessa() {
        return numeroRemessa;
    }

    public void setNumeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Número do Master (11 caracteres numéricos) ou o número da Mala Postal (29 caracteres alfanuméricos).
     *
     * @return master
     **/
    @JsonProperty("master")
    public String getMaster() {
        return master;
    }

    public void setMaster(String master) {
        this.master = master;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO master(String master) {
        this.master = master;
        return this;
    }

    /**
     * Informações de fiscalização. Máximo de 500 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return infoFiscalizacao
     **/
    @JsonProperty("infoFiscalizacao")
    public String getInfoFiscalizacao() {
        return infoFiscalizacao;
    }

    public void setInfoFiscalizacao(String infoFiscalizacao) {
        this.infoFiscalizacao = infoFiscalizacao;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO infoFiscalizacao(String infoFiscalizacao) {
        this.infoFiscalizacao = infoFiscalizacao;
        return this;
    }

    /**
     * Indica se a remessa tem destinação comercial ou não. Sim – &#39;s&#39; e Não – &#39;n&#39;.
     *
     * @return destinacaoComercial
     **/
    @JsonProperty("destinacaoComercial")
    public String getDestinacaoComercial() {
        return destinacaoComercial;
    }

    public void setDestinacaoComercial(String destinacaoComercial) {
        this.destinacaoComercial = destinacaoComercial;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO destinacaoComercial(String destinacaoComercial) {
        this.destinacaoComercial = destinacaoComercial;
        return this;
    }

    /**
     * Quantidade de volumes da remessa. Máximo de 4 caracteres numéricos (de 1 a 9999).
     *
     * @return volumes
     **/
    @JsonProperty("volumes")
    public Integer getVolumes() {
        return volumes;
    }

    public void setVolumes(Integer volumes) {
        this.volumes = volumes;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO volumes(Integer volumes) {
        this.volumes = volumes;
        return this;
    }

    /**
     * Quantidade de volumes que foram recebidos. Máximo de quatro caracteres numéricos (de 1 a 9999).
     *
     * @return totalVolumesRecebidos
     **/
    @JsonProperty("totalVolumesRecebidos")
    public Integer getTotalVolumesRecebidos() {
        return totalVolumesRecebidos;
    }

    public void setTotalVolumesRecebidos(Integer totalVolumesRecebidos) {
        this.totalVolumesRecebidos = totalVolumesRecebidos;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO totalVolumesRecebidos(Integer totalVolumesRecebidos) {
        this.totalVolumesRecebidos = totalVolumesRecebidos;
        return this;
    }

    /**
     * Peso em quilogramas da remessa. Número fracionário, maior que zero, aceitando no máximo até 10 dígitos antes do ponto e 2 dígitos após o ponto. O peso da remessa deve ser maior ou igual ao somatório dos pesos das suas mercadorias.
     *
     * @return peso
     **/
    @JsonProperty("peso")
    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO peso(BigDecimal peso) {
        this.peso = peso;
        return this;
    }

    /**
     * Descrição da remessa. Máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return descricao
     **/
    @JsonProperty("descricao")
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    /**
     * Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorRemessaDolar
     **/
    @JsonProperty("valorRemessaDolar")
    public BigDecimal getValorRemessaDolar() {
        return valorRemessaDolar;
    }

    public void setValorRemessaDolar(BigDecimal valorRemessaDolar) {
        this.valorRemessaDolar = valorRemessaDolar;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO valorRemessaDolar(BigDecimal valorRemessaDolar) {
        this.valorRemessaDolar = valorRemessaDolar;
        return this;
    }

    /**
     * Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorRemessaReal
     **/
    @JsonProperty("valorRemessaReal")
    public BigDecimal getValorRemessaReal() {
        return valorRemessaReal;
    }

    public void setValorRemessaReal(BigDecimal valorRemessaReal) {
        this.valorRemessaReal = valorRemessaReal;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO valorRemessaReal(BigDecimal valorRemessaReal) {
        this.valorRemessaReal = valorRemessaReal;
        return this;
    }

    /**
     * Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return freteDolar
     **/
    @JsonProperty("freteDolar")
    public BigDecimal getFreteDolar() {
        return freteDolar;
    }

    public void setFreteDolar(BigDecimal freteDolar) {
        this.freteDolar = freteDolar;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO freteDolar(BigDecimal freteDolar) {
        this.freteDolar = freteDolar;
        return this;
    }

    /**
     * Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return freteReal
     **/
    @JsonProperty("freteReal")
    public BigDecimal getFreteReal() {
        return freteReal;
    }

    public void setFreteReal(BigDecimal freteReal) {
        this.freteReal = freteReal;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO freteReal(BigDecimal freteReal) {
        this.freteReal = freteReal;
        return this;
    }

    /**
     * Modo de pagamento do frete. Valores pré-definidos: &#39;PREPAID&#39; ou &#39;COLLECT&#39;.
     *
     * @return freteModoPagto
     **/
    @JsonProperty("freteModoPagto")
    public String getFreteModoPagto() {
        return freteModoPagto;
    }

    public void setFreteModoPagto(String freteModoPagto) {
        this.freteModoPagto = freteModoPagto;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO freteModoPagto(String freteModoPagto) {
        this.freteModoPagto = freteModoPagto;
        return this;
    }

    /**
     * Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTributavelDolar
     **/
    @JsonProperty("valorTributavelDolar")
    public BigDecimal getValorTributavelDolar() {
        return valorTributavelDolar;
    }

    public void setValorTributavelDolar(BigDecimal valorTributavelDolar) {
        this.valorTributavelDolar = valorTributavelDolar;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO valorTributavelDolar(BigDecimal valorTributavelDolar) {
        this.valorTributavelDolar = valorTributavelDolar;
        return this;
    }

    /**
     * Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTributavelReal
     **/
    @JsonProperty("valorTributavelReal")
    public BigDecimal getValorTributavelReal() {
        return valorTributavelReal;
    }

    public void setValorTributavelReal(BigDecimal valorTributavelReal) {
        this.valorTributavelReal = valorTributavelReal;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO valorTributavelReal(BigDecimal valorTributavelReal) {
        this.valorTributavelReal = valorTributavelReal;
        return this;
    }

    /**
     * Valor total das multas da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorMultasReal
     **/
    @JsonProperty("valorMultasReal")
    public BigDecimal getValorMultasReal() {
        return valorMultasReal;
    }

    public void setValorMultasReal(BigDecimal valorMultasReal) {
        this.valorMultasReal = valorMultasReal;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO valorMultasReal(BigDecimal valorMultasReal) {
        this.valorMultasReal = valorMultasReal;
        return this;
    }

    /**
     * Código da situação da remessa. O código da situação é composto por 2 dígitos.
     *
     * @return situacao
     **/
    @JsonProperty("situacao")
    public Integer getSituacao() {
        return situacao;
    }

    public void setSituacao(Integer situacao) {
        this.situacao = situacao;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO situacao(Integer situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.
     *
     * @return txCambioDtRegistro
     **/
    @JsonProperty("txCambioDtRegistro")
    public String getTxCambioDtRegistro() {
        return txCambioDtRegistro;
    }

    public void setTxCambioDtRegistro(String txCambioDtRegistro) {
        this.txCambioDtRegistro = txCambioDtRegistro;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO txCambioDtRegistro(String txCambioDtRegistro) {
        this.txCambioDtRegistro = txCambioDtRegistro;
        return this;
    }

    /**
     * Indicativo sobre necessidade de atuação do fiscal RFB. Valores:&lt;br/&gt;Sim - \&quot;s\&quot;;&lt;br/&gt;Não - \&quot;n\&quot;.
     *
     * @return atuacaoRFB
     **/
    @JsonProperty("atuacaoRFB")
    public String getAtuacaoRFB() {
        return atuacaoRFB;
    }

    public void setAtuacaoRFB(String atuacaoRFB) {
        this.atuacaoRFB = atuacaoRFB;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO atuacaoRFB(String atuacaoRFB) {
        this.atuacaoRFB = atuacaoRFB;
        return this;
    }

    /**
     * Lista de todas as informações complementares da remessa. Cada informação complementar tem no máximo de 4.000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return informacoesComplementares
     **/
    @JsonProperty("informacoesComplementares")
    public List<ResultadoConsultaInformacoesComplementaresDTO> getInformacoesComplementares() {
        return informacoesComplementares;
    }

    public void setInformacoesComplementares(List<ResultadoConsultaInformacoesComplementaresDTO> informacoesComplementares) {
        this.informacoesComplementares = informacoesComplementares;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO informacoesComplementares(List<ResultadoConsultaInformacoesComplementaresDTO> informacoesComplementares) {
        this.informacoesComplementares = informacoesComplementares;
        return this;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO addInformacoesComplementaresItem(ResultadoConsultaInformacoesComplementaresDTO informacoesComplementaresItem) {
        this.informacoesComplementares.add(informacoesComplementaresItem);
        return this;
    }

    /**
     * Lista de pedidos de revisão e devolução.
     *
     * @return pedidos
     **/
    @JsonProperty("pedidos")
    public List<ResultadoConsultaPedidosDTO> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<ResultadoConsultaPedidosDTO> pedidos) {
        this.pedidos = pedidos;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO pedidos(List<ResultadoConsultaPedidosDTO> pedidos) {
        this.pedidos = pedidos;
        return this;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO addPedidosItem(ResultadoConsultaPedidosDTO pedidosItem) {
        this.pedidos.add(pedidosItem);
        return this;
    }

    /**
     * Get dir
     *
     * @return dir
     **/
    @JsonProperty("dir")
    public ResultadoConsultaDeclaracaoRemessaRfbDTO getDir() {
        return dir;
    }

    public void setDir(ResultadoConsultaDeclaracaoRemessaRfbDTO dir) {
        this.dir = dir;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO dir(ResultadoConsultaDeclaracaoRemessaRfbDTO dir) {
        this.dir = dir;
        return this;
    }

    /**
     * Get destinatario
     *
     * @return destinatario
     **/
    @JsonProperty("destinatario")
    public ResultadoConsultaRemessasRfbDestinatarioDTO getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(ResultadoConsultaRemessasRfbDestinatarioDTO destinatario) {
        this.destinatario = destinatario;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO destinatario(ResultadoConsultaRemessasRfbDestinatarioDTO destinatario) {
        this.destinatario = destinatario;
        return this;
    }

    /**
     * Get remetente
     *
     * @return remetente
     **/
    @JsonProperty("remetente")
    public ResultadoConsultaPessoaRemetenteDTO getRemetente() {
        return remetente;
    }

    public void setRemetente(ResultadoConsultaPessoaRemetenteDTO remetente) {
        this.remetente = remetente;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO remetente(ResultadoConsultaPessoaRemetenteDTO remetente) {
        this.remetente = remetente;
        return this;
    }

    /**
     * Lista de mercadorias.
     *
     * @return mercadorias
     **/
    @JsonProperty("mercadorias")
    public List<ResultadoConsultaMercadoriaDTO> getMercadorias() {
        return mercadorias;
    }

    public void setMercadorias(List<ResultadoConsultaMercadoriaDTO> mercadorias) {
        this.mercadorias = mercadorias;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO mercadorias(List<ResultadoConsultaMercadoriaDTO> mercadorias) {
        this.mercadorias = mercadorias;
        return this;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO addMercadoriasItem(ResultadoConsultaMercadoriaDTO mercadoriasItem) {
        this.mercadorias.add(mercadoriasItem);
        return this;
    }

    /**
     * Lista de seleções para fiscalização.
     *
     * @return selecoes
     **/
    @JsonProperty("selecoes")
    public List<ResultadoConsultaSelecaoDTO> getSelecoes() {
        return selecoes;
    }

    public void setSelecoes(List<ResultadoConsultaSelecaoDTO> selecoes) {
        this.selecoes = selecoes;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO selecoes(List<ResultadoConsultaSelecaoDTO> selecoes) {
        this.selecoes = selecoes;
        return this;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO addSelecoesItem(ResultadoConsultaSelecaoDTO selecoesItem) {
        this.selecoes.add(selecoesItem);
        return this;
    }

    /**
     * Lista de ocorrências.
     *
     * @return ocorrencias
     **/
    @JsonProperty("ocorrencias")
    public List<ResultadoConsultaOcorrenciaDTO> getOcorrencias() {
        return ocorrencias;
    }

    public void setOcorrencias(List<ResultadoConsultaOcorrenciaDTO> ocorrencias) {
        this.ocorrencias = ocorrencias;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO ocorrencias(List<ResultadoConsultaOcorrenciaDTO> ocorrencias) {
        this.ocorrencias = ocorrencias;
        return this;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO addOcorrenciasItem(ResultadoConsultaOcorrenciaDTO ocorrenciasItem) {
        this.ocorrencias.add(ocorrenciasItem);
        return this;
    }

    /**
     * Get remessaConforme
     *
     * @return remessaConforme
     **/
    @JsonProperty("remessaConforme")
    public ResultadoConsultaRemessaConformeDTO getRemessaConforme() {
        return remessaConforme;
    }

    public void setRemessaConforme(ResultadoConsultaRemessaConformeDTO remessaConforme) {
        this.remessaConforme = remessaConforme;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO remessaConforme(ResultadoConsultaRemessaConformeDTO remessaConforme) {
        this.remessaConforme = remessaConforme;
        return this;
    }

    /**
     * Get ii
     *
     * @return ii
     **/
    @JsonProperty("ii")
    public ResultadoConsultaImpostoImportacaoDTO getIi() {
        return ii;
    }

    public void setIi(ResultadoConsultaImpostoImportacaoDTO ii) {
        this.ii = ii;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO ii(ResultadoConsultaImpostoImportacaoDTO ii) {
        this.ii = ii;
        return this;
    }

    /**
     * Get cbs
     *
     * @return cbs
     **/
    @JsonProperty("cbs")
    public ResultadoConsultaCbsDTO getCbs() {
        return cbs;
    }

    public void setCbs(ResultadoConsultaCbsDTO cbs) {
        this.cbs = cbs;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO cbs(ResultadoConsultaCbsDTO cbs) {
        this.cbs = cbs;
        return this;
    }

    /**
     * Get ibs
     *
     * @return ibs
     **/
    @JsonProperty("ibs")
    public ResultadoConsultaIbsDTO getIbs() {
        return ibs;
    }

    public void setIbs(ResultadoConsultaIbsDTO ibs) {
        this.ibs = ibs;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO ibs(ResultadoConsultaIbsDTO ibs) {
        this.ibs = ibs;
        return this;
    }

    /**
     * Lista de multas.
     *
     * @return multas
     **/
    @JsonProperty("multas")
    public List<ResultadoConsultaMultaDTO> getMultas() {
        return multas;
    }

    public void setMultas(List<ResultadoConsultaMultaDTO> multas) {
        this.multas = multas;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO multas(List<ResultadoConsultaMultaDTO> multas) {
        this.multas = multas;
        return this;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO addMultasItem(ResultadoConsultaMultaDTO multasItem) {
        this.multas.add(multasItem);
        return this;
    }

    /**
     * Get multaMora
     *
     * @return multaMora
     **/
    @JsonProperty("multaMora")
    public ResultadoConsultaMultaMoraDTO getMultaMora() {
        return multaMora;
    }

    public void setMultaMora(ResultadoConsultaMultaMoraDTO multaMora) {
        this.multaMora = multaMora;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO multaMora(ResultadoConsultaMultaMoraDTO multaMora) {
        this.multaMora = multaMora;
        return this;
    }

    /**
     * Get jurosMora
     *
     * @return jurosMora
     **/
    @JsonProperty("jurosMora")
    public ResultadoConsultaJurosMoraDTO getJurosMora() {
        return jurosMora;
    }

    public void setJurosMora(ResultadoConsultaJurosMoraDTO jurosMora) {
        this.jurosMora = jurosMora;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO jurosMora(ResultadoConsultaJurosMoraDTO jurosMora) {
        this.jurosMora = jurosMora;
        return this;
    }

    /**
     * Get jurosOficio
     *
     * @return jurosOficio
     **/
    @JsonProperty("jurosOficio")
    public ResultadoConsultaJurosOficioDTO getJurosOficio() {
        return jurosOficio;
    }

    public void setJurosOficio(ResultadoConsultaJurosOficioDTO jurosOficio) {
        this.jurosOficio = jurosOficio;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO jurosOficio(ResultadoConsultaJurosOficioDTO jurosOficio) {
        this.jurosOficio = jurosOficio;
        return this;
    }

    /**
     * Get multaMoraCBS
     *
     * @return multaMoraCBS
     **/
    @JsonProperty("multaMoraCBS")
    public ResultadoConsultaMultaMoraDTO getMultaMoraCBS() {
        return multaMoraCBS;
    }

    public void setMultaMoraCBS(ResultadoConsultaMultaMoraDTO multaMoraCBS) {
        this.multaMoraCBS = multaMoraCBS;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO multaMoraCBS(ResultadoConsultaMultaMoraDTO multaMoraCBS) {
        this.multaMoraCBS = multaMoraCBS;
        return this;
    }

    /**
     * Get jurosMoraCBS
     *
     * @return jurosMoraCBS
     **/
    @JsonProperty("jurosMoraCBS")
    public ResultadoConsultaJurosMoraDTO getJurosMoraCBS() {
        return jurosMoraCBS;
    }

    public void setJurosMoraCBS(ResultadoConsultaJurosMoraDTO jurosMoraCBS) {
        this.jurosMoraCBS = jurosMoraCBS;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO jurosMoraCBS(ResultadoConsultaJurosMoraDTO jurosMoraCBS) {
        this.jurosMoraCBS = jurosMoraCBS;
        return this;
    }

    /**
     * Lista de divergências.
     *
     * @return divergencias
     **/
    @JsonProperty("divergencias")
    public List<ResultadoConsultaDivergenciaDTO> getDivergencias() {
        return divergencias;
    }

    public void setDivergencias(List<ResultadoConsultaDivergenciaDTO> divergencias) {
        this.divergencias = divergencias;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO divergencias(List<ResultadoConsultaDivergenciaDTO> divergencias) {
        this.divergencias = divergencias;
        return this;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO addDivergenciasItem(ResultadoConsultaDivergenciaDTO divergenciasItem) {
        this.divergencias.add(divergenciasItem);
        return this;
    }

    /**
     * Lista de documentos anexados.
     *
     * @return documentosAnexados
     **/
    @JsonProperty("documentosAnexados")
    public List<ResultadoConsultaDocumentoAnexadoDTO> getDocumentosAnexados() {
        return documentosAnexados;
    }

    public void setDocumentosAnexados(List<ResultadoConsultaDocumentoAnexadoDTO> documentosAnexados) {
        this.documentosAnexados = documentosAnexados;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO documentosAnexados(List<ResultadoConsultaDocumentoAnexadoDTO> documentosAnexados) {
        this.documentosAnexados = documentosAnexados;
        return this;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO addDocumentosAnexadosItem(ResultadoConsultaDocumentoAnexadoDTO documentosAnexadosItem) {
        this.documentosAnexados.add(documentosAnexadosItem);
        return this;
    }

    /**
     * Lista de dados do histórico operacional.
     *
     * @return historicoOperacional
     **/
    @JsonProperty("historicoOperacional")
    public List<ResultadoConsultaRemessasRfbHistoricoOperacionalDTO> getHistoricoOperacional() {
        return historicoOperacional;
    }

    public void setHistoricoOperacional(List<ResultadoConsultaRemessasRfbHistoricoOperacionalDTO> historicoOperacional) {
        this.historicoOperacional = historicoOperacional;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO historicoOperacional(List<ResultadoConsultaRemessasRfbHistoricoOperacionalDTO> historicoOperacional) {
        this.historicoOperacional = historicoOperacional;
        return this;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO addHistoricoOperacionalItem(ResultadoConsultaRemessasRfbHistoricoOperacionalDTO historicoOperacionalItem) {
        this.historicoOperacional.add(historicoOperacionalItem);
        return this;
    }

    /**
     * Get informacaoEntrega
     *
     * @return informacaoEntrega
     **/
    @JsonProperty("informacaoEntrega")
    public ResultadoConsultaInformacaoEntregaDTO getInformacaoEntrega() {
        return informacaoEntrega;
    }

    public void setInformacaoEntrega(ResultadoConsultaInformacaoEntregaDTO informacaoEntrega) {
        this.informacaoEntrega = informacaoEntrega;
    }

    public ResultadoConsultaRemessasRfbRemessaDTO informacaoEntrega(ResultadoConsultaInformacaoEntregaDTO informacaoEntrega) {
        this.informacaoEntrega = informacaoEntrega;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaRemessasRfbRemessaDTO {\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    master: " + toIndentedString(master) + "\n" +
                "    infoFiscalizacao: " + toIndentedString(infoFiscalizacao) + "\n" +
                "    destinacaoComercial: " + toIndentedString(destinacaoComercial) + "\n" +
                "    volumes: " + toIndentedString(volumes) + "\n" +
                "    totalVolumesRecebidos: " + toIndentedString(totalVolumesRecebidos) + "\n" +
                "    peso: " + toIndentedString(peso) + "\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    valorRemessaDolar: " + toIndentedString(valorRemessaDolar) + "\n" +
                "    valorRemessaReal: " + toIndentedString(valorRemessaReal) + "\n" +
                "    freteDolar: " + toIndentedString(freteDolar) + "\n" +
                "    freteReal: " + toIndentedString(freteReal) + "\n" +
                "    freteModoPagto: " + toIndentedString(freteModoPagto) + "\n" +
                "    valorTributavelDolar: " + toIndentedString(valorTributavelDolar) + "\n" +
                "    valorTributavelReal: " + toIndentedString(valorTributavelReal) + "\n" +
                "    valorMultasReal: " + toIndentedString(valorMultasReal) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    txCambioDtRegistro: " + toIndentedString(txCambioDtRegistro) + "\n" +
                "    atuacaoRFB: " + toIndentedString(atuacaoRFB) + "\n" +
                "    informacoesComplementares: " + toIndentedString(informacoesComplementares) + "\n" +
                "    pedidos: " + toIndentedString(pedidos) + "\n" +
                "    dir: " + toIndentedString(dir) + "\n" +
                "    destinatario: " + toIndentedString(destinatario) + "\n" +
                "    remetente: " + toIndentedString(remetente) + "\n" +
                "    mercadorias: " + toIndentedString(mercadorias) + "\n" +
                "    selecoes: " + toIndentedString(selecoes) + "\n" +
                "    ocorrencias: " + toIndentedString(ocorrencias) + "\n" +
                "    remessaConforme: " + toIndentedString(remessaConforme) + "\n" +
                "    ii: " + toIndentedString(ii) + "\n" +
                "    cbs: " + toIndentedString(cbs) + "\n" +
                "    ibs: " + toIndentedString(ibs) + "\n" +
                "    multas: " + toIndentedString(multas) + "\n" +
                "    multaMora: " + toIndentedString(multaMora) + "\n" +
                "    jurosMora: " + toIndentedString(jurosMora) + "\n" +
                "    jurosOficio: " + toIndentedString(jurosOficio) + "\n" +
                "    multaMoraCBS: " + toIndentedString(multaMoraCBS) + "\n" +
                "    jurosMoraCBS: " + toIndentedString(jurosMoraCBS) + "\n" +
                "    divergencias: " + toIndentedString(divergencias) + "\n" +
                "    documentosAnexados: " + toIndentedString(documentosAnexados) + "\n" +
                "    historicoOperacional: " + toIndentedString(historicoOperacional) + "\n" +
                "    informacaoEntrega: " + toIndentedString(informacaoEntrega) + "\n" +
                "}";
        return sb;
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private static String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
