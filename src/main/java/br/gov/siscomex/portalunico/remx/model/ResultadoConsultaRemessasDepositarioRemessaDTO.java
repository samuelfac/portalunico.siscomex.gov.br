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
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoConsultaRemessasDepositarioRemessaDTO", propOrder =
        {"numeroManifesto", "dataHoraManifesto", "uaDespacho", "operadora", "numeroRemessa", "master", "volumes", "totalVolumesRecebidos", "peso", "situacao", "numeroDevolucao", "numeroDeclaracao", "numeroLote", "dataRegistro", "versaoDIR", "nomeDestinatario", "idOrgaoResponsavelSelecao", "informacaoEntrega"
        })

@XmlRootElement(name = "ResultadoConsultaRemessasDepositarioRemessaDTO")
public class ResultadoConsultaRemessasDepositarioRemessaDTO {

    @XmlElement(name = "numeroManifesto")
    @ApiModelProperty(value = "Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.")
    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     **/
    private String numeroManifesto = null;

    @XmlElement(name = "dataHoraManifesto")
    @ApiModelProperty(value = "Data e horário do registro do manifesto de carga.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e horário do registro do manifesto de carga.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataHoraManifesto = null;

    @XmlElement(name = "uaDespacho")
    @ApiModelProperty(value = "Código da unidade administrativa de despacho da carga. Composto por 7 caracteres numéricos. Valores de acordo com a tabela de domínio.")
    /**
     * Código da unidade administrativa de despacho da carga. Composto por 7 caracteres numéricos. Valores de acordo com a tabela de domínio.
     **/
    private String uaDespacho = null;

    @XmlElement(name = "operadora")
    @ApiModelProperty(value = "Código da empresa operadora de remessa (mneumônico). Composto por 3 caracteres alfanuméricos. Valores de acordo com a tabela de domínio.")
    /**
     * Código da empresa operadora de remessa (mneumônico). Composto por 3 caracteres alfanuméricos. Valores de acordo com a tabela de domínio.
     **/
    private String operadora = null;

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

    @XmlElement(name = "situacao")
    @ApiModelProperty(value = "Código da situação da remessa. O código da situação é composto por 2 dígitos.")
    /**
     * Código da situação da remessa. O código da situação é composto por 2 dígitos.
     **/
    private Integer situacao = null;

    @XmlElement(name = "numeroDevolucao")
    @ApiModelProperty(value = "Número do registro de devolução gerado pelo sistema.")
    /**
     * Número do registro de devolução gerado pelo sistema.
     **/
    private String numeroDevolucao = null;

    @XmlElement(name = "numeroDeclaracao")
    @ApiModelProperty(value = "Número da DIR. O número da DIR é composto por 12 caracteres numéricos.")
    /**
     * Número da DIR. O número da DIR é composto por 12 caracteres numéricos.
     **/
    private String numeroDeclaracao = null;

    @XmlElement(name = "numeroLote")
    @ApiModelProperty(value = "Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.")
    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     **/
    private String numeroLote = null;

    @XmlElement(name = "dataRegistro")
    @ApiModelProperty(value = "Data e horário do registro do lote.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e horário do registro do lote.<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataRegistro = null;

    @XmlElement(name = "versaoDIR")
    @ApiModelProperty(value = "Número da versão da DIR. Máximo de 4 caracteres numéricos (de 1 a 9999).")
    /**
     * Número da versão da DIR. Máximo de 4 caracteres numéricos (de 1 a 9999).
     **/
    private String versaoDIR = null;

    @XmlElement(name = "nomeDestinatario")
    @ApiModelProperty(value = "Nome do destinatário. 255 caracteres que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Nome do destinatário. 255 caracteres que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String nomeDestinatario = null;

    @XmlElement(name = "idOrgaoResponsavelSelecao")
    @ApiModelProperty(value = "Identificação do órgão responsável pela seleção para fiscalização.")
    /**
     * Identificação do órgão responsável pela seleção para fiscalização.
     **/
    private String idOrgaoResponsavelSelecao = null;

    @XmlElement(name = "informacaoEntrega")
    @ApiModelProperty(value = "")
    @Valid
    private ResultadoConsultaInformacaoEntregaDTO informacaoEntrega = null;

    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     *
     * @return numeroManifesto
     **/
    @JsonProperty("numeroManifesto")
    public String getNumeroManifesto() {
        return numeroManifesto;
    }

    public void setNumeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO numeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
        return this;
    }

    /**
     * Data e horário do registro do manifesto de carga.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHoraManifesto
     **/
    @JsonProperty("dataHoraManifesto")
    public OffsetDateTime getDataHoraManifesto() {
        return dataHoraManifesto;
    }

    public void setDataHoraManifesto(OffsetDateTime dataHoraManifesto) {
        this.dataHoraManifesto = dataHoraManifesto;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO dataHoraManifesto(OffsetDateTime dataHoraManifesto) {
        this.dataHoraManifesto = dataHoraManifesto;
        return this;
    }

    /**
     * Código da unidade administrativa de despacho da carga. Composto por 7 caracteres numéricos. Valores de acordo com a tabela de domínio.
     *
     * @return uaDespacho
     **/
    @JsonProperty("uaDespacho")
    public String getUaDespacho() {
        return uaDespacho;
    }

    public void setUaDespacho(String uaDespacho) {
        this.uaDespacho = uaDespacho;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO uaDespacho(String uaDespacho) {
        this.uaDespacho = uaDespacho;
        return this;
    }

    /**
     * Código da empresa operadora de remessa (mneumônico). Composto por 3 caracteres alfanuméricos. Valores de acordo com a tabela de domínio.
     *
     * @return operadora
     **/
    @JsonProperty("operadora")
    public String getOperadora() {
        return operadora;
    }

    public void setOperadora(String operadora) {
        this.operadora = operadora;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO operadora(String operadora) {
        this.operadora = operadora;
        return this;
    }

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

    public ResultadoConsultaRemessasDepositarioRemessaDTO numeroRemessa(String numeroRemessa) {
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

    public ResultadoConsultaRemessasDepositarioRemessaDTO master(String master) {
        this.master = master;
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

    public ResultadoConsultaRemessasDepositarioRemessaDTO volumes(Integer volumes) {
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

    public ResultadoConsultaRemessasDepositarioRemessaDTO totalVolumesRecebidos(Integer totalVolumesRecebidos) {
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

    public ResultadoConsultaRemessasDepositarioRemessaDTO peso(BigDecimal peso) {
        this.peso = peso;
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

    public ResultadoConsultaRemessasDepositarioRemessaDTO situacao(Integer situacao) {
        this.situacao = situacao;
        return this;
    }

    /**
     * Número do registro de devolução gerado pelo sistema.
     *
     * @return numeroDevolucao
     **/
    @JsonProperty("numeroDevolucao")
    public String getNumeroDevolucao() {
        return numeroDevolucao;
    }

    public void setNumeroDevolucao(String numeroDevolucao) {
        this.numeroDevolucao = numeroDevolucao;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO numeroDevolucao(String numeroDevolucao) {
        this.numeroDevolucao = numeroDevolucao;
        return this;
    }

    /**
     * Número da DIR. O número da DIR é composto por 12 caracteres numéricos.
     *
     * @return numeroDeclaracao
     **/
    @JsonProperty("numeroDeclaracao")
    public String getNumeroDeclaracao() {
        return numeroDeclaracao;
    }

    public void setNumeroDeclaracao(String numeroDeclaracao) {
        this.numeroDeclaracao = numeroDeclaracao;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO numeroDeclaracao(String numeroDeclaracao) {
        this.numeroDeclaracao = numeroDeclaracao;
        return this;
    }

    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     *
     * @return numeroLote
     **/
    @JsonProperty("numeroLote")
    public String getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO numeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
        return this;
    }

    /**
     * Data e horário do registro do lote.&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataRegistro
     **/
    @JsonProperty("dataRegistro")
    public OffsetDateTime getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(OffsetDateTime dataRegistro) {
        this.dataRegistro = dataRegistro;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO dataRegistro(OffsetDateTime dataRegistro) {
        this.dataRegistro = dataRegistro;
        return this;
    }

    /**
     * Número da versão da DIR. Máximo de 4 caracteres numéricos (de 1 a 9999).
     *
     * @return versaoDIR
     **/
    @JsonProperty("versaoDIR")
    public String getVersaoDIR() {
        return versaoDIR;
    }

    public void setVersaoDIR(String versaoDIR) {
        this.versaoDIR = versaoDIR;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO versaoDIR(String versaoDIR) {
        this.versaoDIR = versaoDIR;
        return this;
    }

    /**
     * Nome do destinatário. 255 caracteres que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return nomeDestinatario
     **/
    @JsonProperty("nomeDestinatario")
    public String getNomeDestinatario() {
        return nomeDestinatario;
    }

    public void setNomeDestinatario(String nomeDestinatario) {
        this.nomeDestinatario = nomeDestinatario;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO nomeDestinatario(String nomeDestinatario) {
        this.nomeDestinatario = nomeDestinatario;
        return this;
    }

    /**
     * Identificação do órgão responsável pela seleção para fiscalização.
     *
     * @return idOrgaoResponsavelSelecao
     **/
    @JsonProperty("idOrgaoResponsavelSelecao")
    public String getIdOrgaoResponsavelSelecao() {
        return idOrgaoResponsavelSelecao;
    }

    public void setIdOrgaoResponsavelSelecao(String idOrgaoResponsavelSelecao) {
        this.idOrgaoResponsavelSelecao = idOrgaoResponsavelSelecao;
    }

    public ResultadoConsultaRemessasDepositarioRemessaDTO idOrgaoResponsavelSelecao(String idOrgaoResponsavelSelecao) {
        this.idOrgaoResponsavelSelecao = idOrgaoResponsavelSelecao;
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

    public ResultadoConsultaRemessasDepositarioRemessaDTO informacaoEntrega(ResultadoConsultaInformacaoEntregaDTO informacaoEntrega) {
        this.informacaoEntrega = informacaoEntrega;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoConsultaRemessasDepositarioRemessaDTO {\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    dataHoraManifesto: " + toIndentedString(dataHoraManifesto) + "\n" +
                "    uaDespacho: " + toIndentedString(uaDespacho) + "\n" +
                "    operadora: " + toIndentedString(operadora) + "\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    master: " + toIndentedString(master) + "\n" +
                "    volumes: " + toIndentedString(volumes) + "\n" +
                "    totalVolumesRecebidos: " + toIndentedString(totalVolumesRecebidos) + "\n" +
                "    peso: " + toIndentedString(peso) + "\n" +
                "    situacao: " + toIndentedString(situacao) + "\n" +
                "    numeroDevolucao: " + toIndentedString(numeroDevolucao) + "\n" +
                "    numeroDeclaracao: " + toIndentedString(numeroDeclaracao) + "\n" +
                "    numeroLote: " + toIndentedString(numeroLote) + "\n" +
                "    dataRegistro: " + toIndentedString(dataRegistro) + "\n" +
                "    versaoDIR: " + toIndentedString(versaoDIR) + "\n" +
                "    nomeDestinatario: " + toIndentedString(nomeDestinatario) + "\n" +
                "    idOrgaoResponsavelSelecao: " + toIndentedString(idOrgaoResponsavelSelecao) + "\n" +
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
