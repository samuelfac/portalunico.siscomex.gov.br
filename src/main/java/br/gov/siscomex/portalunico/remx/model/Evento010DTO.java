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
@XmlType(name = "Evento010DTO", propOrder =
        {"tipoEvento", "dataHorarioEvento", "sequenciaEvento", "numeroRemessa", "numeroManifesto", "numeroLote", "fiscal", "orgao", "valorIIBRL", "valorIIPendenteBRL", "valorTotalBRL", "valorTotalUSD", "valorTributavelBRL", "valorTributavelUSD", "valorFreteBRL", "valorFreteUSD", "txCambioDtRegistro", "valorCBSBRL", "valorCBSPendenteBRL", "aliquotaCBS", "valorIBSEstadualBRL", "aliquotaIBSEstadual", "valorIBSMunicipalBRL", "aliquotaIBSMunicipal", "multas"
        })

@XmlRootElement(name = "Evento010DTO")
public class Evento010DTO {

    @XmlElement(name = "tipoEvento")
    @ApiModelProperty(example = "010", value = "Tipo do evento")
    /**
     * Tipo do evento
     **/
    private String tipoEvento = null;

    @XmlElement(name = "dataHorarioEvento")
    @ApiModelProperty(example = "2023-01-15T10:30:00.000", value = "Data e horário do evento. Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data e horário do evento. Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private String dataHorarioEvento = null;

    @XmlElement(name = "sequenciaEvento")
    @ApiModelProperty(example = "1", value = "Número sequencial do evento")
    /**
     * Número sequencial do evento
     **/
    private Integer sequenciaEvento = null;

    @XmlElement(name = "numeroRemessa")
    @ApiModelProperty(example = "123456789", value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "numeroManifesto")
    @ApiModelProperty(example = "987654321", value = "Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.")
    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     **/
    private String numeroManifesto = null;

    @XmlElement(name = "numeroLote")
    @ApiModelProperty(example = "1", value = "Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.")
    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     **/
    private String numeroLote = null;

    @XmlElement(name = "fiscal")
    @ApiModelProperty(example = "12345678901", value = "Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.")
    /**
     * Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.
     **/
    private String fiscal = null;

    @XmlElement(name = "orgao")
    @ApiModelProperty(example = "ANC", value = "Código do órgão (mneumônico) fiscalizador.  Máximo de 50 caracteres alfanuméricos.")
    /**
     * Código do órgão (mneumônico) fiscalizador.  Máximo de 50 caracteres alfanuméricos.
     **/
    private String orgao = null;

    @XmlElement(name = "valorIIBRL")
    @ApiModelProperty(example = "500.0", value = "Valor total do Imposto de Importação em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total do Imposto de Importação em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIIBRL = null;

    @XmlElement(name = "valorIIPendenteBRL")
    @ApiModelProperty(example = "200.0", value = "Valor pendente de pagamento do II. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor pendente de pagamento do II. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIIPendenteBRL = null;

    @XmlElement(name = "valorTotalBRL")
    @ApiModelProperty(example = "2000.0", value = "Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTotalBRL = null;

    @XmlElement(name = "valorTotalUSD")
    @ApiModelProperty(example = "400.0", value = "Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTotalUSD = null;

    @XmlElement(name = "valorTributavelBRL")
    @ApiModelProperty(example = "1800.0", value = "Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTributavelBRL = null;

    @XmlElement(name = "valorTributavelUSD")
    @ApiModelProperty(example = "360.0", value = "Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorTributavelUSD = null;

    @XmlElement(name = "valorFreteBRL")
    @ApiModelProperty(example = "100.0", value = "Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorFreteBRL = null;

    @XmlElement(name = "valorFreteUSD")
    @ApiModelProperty(example = "20.0", value = "Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorFreteUSD = null;

    @XmlElement(name = "txCambioDtRegistro")
    @ApiModelProperty(example = "5.0", value = "Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal txCambioDtRegistro = null;

    @XmlElement(name = "valorCBSBRL")
    @ApiModelProperty(example = "150.0", value = "Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorCBSBRL = null;

    @XmlElement(name = "valorCBSPendenteBRL")
    @ApiModelProperty(example = "75.0", value = "Valor pendente de pagamento da CBS. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor pendente de pagamento da CBS. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorCBSPendenteBRL = null;

    @XmlElement(name = "aliquotaCBS")
    @ApiModelProperty(example = "1.0", value = "Alíquota CBS. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Alíquota CBS. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal aliquotaCBS = null;

    @XmlElement(name = "valorIBSEstadualBRL")
    @ApiModelProperty(example = "120.0", value = "Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSEstadualBRL = null;

    @XmlElement(name = "aliquotaIBSEstadual")
    @ApiModelProperty(example = "0.8", value = "Alíquota IBS estadual. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Alíquota IBS estadual. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal aliquotaIBSEstadual = null;

    @XmlElement(name = "valorIBSMunicipalBRL")
    @ApiModelProperty(example = "90.0", value = "Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.")
    @Valid
    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     **/
    private BigDecimal valorIBSMunicipalBRL = null;

    @XmlElement(name = "aliquotaIBSMunicipal")
    @ApiModelProperty(example = "0.6", value = "Alíquota IBS municipal. Número fracionário com 5 dígitos após o ponto.")
    @Valid
    /**
     * Alíquota IBS municipal. Número fracionário com 5 dígitos após o ponto.
     **/
    private BigDecimal aliquotaIBSMunicipal = null;

    @XmlElement(name = "multas")
    @ApiModelProperty(value = "Lista de multas.")
    @Valid
    /**
     * Lista de multas.
     **/
    private List<Multa> multas = null;

    /**
     * Tipo do evento
     *
     * @return tipoEvento
     **/
    @JsonProperty("tipoEvento")
    public String getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public Evento010DTO tipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
        return this;
    }

    /**
     * Data e horário do evento. Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHorarioEvento
     **/
    @JsonProperty("dataHorarioEvento")
    public String getDataHorarioEvento() {
        return dataHorarioEvento;
    }

    public void setDataHorarioEvento(String dataHorarioEvento) {
        this.dataHorarioEvento = dataHorarioEvento;
    }

    public Evento010DTO dataHorarioEvento(String dataHorarioEvento) {
        this.dataHorarioEvento = dataHorarioEvento;
        return this;
    }

    /**
     * Número sequencial do evento
     *
     * @return sequenciaEvento
     **/
    @JsonProperty("sequenciaEvento")
    public Integer getSequenciaEvento() {
        return sequenciaEvento;
    }

    public void setSequenciaEvento(Integer sequenciaEvento) {
        this.sequenciaEvento = sequenciaEvento;
    }

    public Evento010DTO sequenciaEvento(Integer sequenciaEvento) {
        this.sequenciaEvento = sequenciaEvento;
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

    public Evento010DTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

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

    public Evento010DTO numeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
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

    public Evento010DTO numeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
        return this;
    }

    /**
     * Nome do fiscal responsável pela ocorrência. Máximo de 50 caracteres.
     *
     * @return fiscal
     **/
    @JsonProperty("fiscal")
    public String getFiscal() {
        return fiscal;
    }

    public void setFiscal(String fiscal) {
        this.fiscal = fiscal;
    }

    public Evento010DTO fiscal(String fiscal) {
        this.fiscal = fiscal;
        return this;
    }

    /**
     * Código do órgão (mneumônico) fiscalizador.  Máximo de 50 caracteres alfanuméricos.
     *
     * @return orgao
     **/
    @JsonProperty("orgao")
    public String getOrgao() {
        return orgao;
    }

    public void setOrgao(String orgao) {
        this.orgao = orgao;
    }

    public Evento010DTO orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Valor total do Imposto de Importação em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIIBRL
     **/
    @JsonProperty("valorIIBRL")
    public BigDecimal getValorIIBRL() {
        return valorIIBRL;
    }

    public void setValorIIBRL(BigDecimal valorIIBRL) {
        this.valorIIBRL = valorIIBRL;
    }

    public Evento010DTO valorIIBRL(BigDecimal valorIIBRL) {
        this.valorIIBRL = valorIIBRL;
        return this;
    }

    /**
     * Valor pendente de pagamento do II. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIIPendenteBRL
     **/
    @JsonProperty("valorIIPendenteBRL")
    public BigDecimal getValorIIPendenteBRL() {
        return valorIIPendenteBRL;
    }

    public void setValorIIPendenteBRL(BigDecimal valorIIPendenteBRL) {
        this.valorIIPendenteBRL = valorIIPendenteBRL;
    }

    public Evento010DTO valorIIPendenteBRL(BigDecimal valorIIPendenteBRL) {
        this.valorIIPendenteBRL = valorIIPendenteBRL;
        return this;
    }

    /**
     * Valor total da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTotalBRL
     **/
    @JsonProperty("valorTotalBRL")
    public BigDecimal getValorTotalBRL() {
        return valorTotalBRL;
    }

    public void setValorTotalBRL(BigDecimal valorTotalBRL) {
        this.valorTotalBRL = valorTotalBRL;
    }

    public Evento010DTO valorTotalBRL(BigDecimal valorTotalBRL) {
        this.valorTotalBRL = valorTotalBRL;
        return this;
    }

    /**
     * Valor total da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTotalUSD
     **/
    @JsonProperty("valorTotalUSD")
    public BigDecimal getValorTotalUSD() {
        return valorTotalUSD;
    }

    public void setValorTotalUSD(BigDecimal valorTotalUSD) {
        this.valorTotalUSD = valorTotalUSD;
    }

    public Evento010DTO valorTotalUSD(BigDecimal valorTotalUSD) {
        this.valorTotalUSD = valorTotalUSD;
        return this;
    }

    /**
     * Valor tributável da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTributavelBRL
     **/
    @JsonProperty("valorTributavelBRL")
    public BigDecimal getValorTributavelBRL() {
        return valorTributavelBRL;
    }

    public void setValorTributavelBRL(BigDecimal valorTributavelBRL) {
        this.valorTributavelBRL = valorTributavelBRL;
    }

    public Evento010DTO valorTributavelBRL(BigDecimal valorTributavelBRL) {
        this.valorTributavelBRL = valorTributavelBRL;
        return this;
    }

    /**
     * Valor tributável da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorTributavelUSD
     **/
    @JsonProperty("valorTributavelUSD")
    public BigDecimal getValorTributavelUSD() {
        return valorTributavelUSD;
    }

    public void setValorTributavelUSD(BigDecimal valorTributavelUSD) {
        this.valorTributavelUSD = valorTributavelUSD;
    }

    public Evento010DTO valorTributavelUSD(BigDecimal valorTributavelUSD) {
        this.valorTributavelUSD = valorTributavelUSD;
        return this;
    }

    /**
     * Valor do Frete da remessa em Reais (BRL). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorFreteBRL
     **/
    @JsonProperty("valorFreteBRL")
    public BigDecimal getValorFreteBRL() {
        return valorFreteBRL;
    }

    public void setValorFreteBRL(BigDecimal valorFreteBRL) {
        this.valorFreteBRL = valorFreteBRL;
    }

    public Evento010DTO valorFreteBRL(BigDecimal valorFreteBRL) {
        this.valorFreteBRL = valorFreteBRL;
        return this;
    }

    /**
     * Valor do Frete da remessa em Dólares Americanos (USD). Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorFreteUSD
     **/
    @JsonProperty("valorFreteUSD")
    public BigDecimal getValorFreteUSD() {
        return valorFreteUSD;
    }

    public void setValorFreteUSD(BigDecimal valorFreteUSD) {
        this.valorFreteUSD = valorFreteUSD;
    }

    public Evento010DTO valorFreteUSD(BigDecimal valorFreteUSD) {
        this.valorFreteUSD = valorFreteUSD;
        return this;
    }

    /**
     * Valor da taxa de câmbio USD x BRL na data de registro da DIR. Número fracionário com 5 dígitos após o ponto.
     *
     * @return txCambioDtRegistro
     **/
    @JsonProperty("txCambioDtRegistro")
    public BigDecimal getTxCambioDtRegistro() {
        return txCambioDtRegistro;
    }

    public void setTxCambioDtRegistro(BigDecimal txCambioDtRegistro) {
        this.txCambioDtRegistro = txCambioDtRegistro;
    }

    public Evento010DTO txCambioDtRegistro(BigDecimal txCambioDtRegistro) {
        this.txCambioDtRegistro = txCambioDtRegistro;
        return this;
    }

    /**
     * Valor devido de CBS. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorCBSBRL
     **/
    @JsonProperty("valorCBSBRL")
    public BigDecimal getValorCBSBRL() {
        return valorCBSBRL;
    }

    public void setValorCBSBRL(BigDecimal valorCBSBRL) {
        this.valorCBSBRL = valorCBSBRL;
    }

    public Evento010DTO valorCBSBRL(BigDecimal valorCBSBRL) {
        this.valorCBSBRL = valorCBSBRL;
        return this;
    }

    /**
     * Valor pendente de pagamento da CBS. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorCBSPendenteBRL
     **/
    @JsonProperty("valorCBSPendenteBRL")
    public BigDecimal getValorCBSPendenteBRL() {
        return valorCBSPendenteBRL;
    }

    public void setValorCBSPendenteBRL(BigDecimal valorCBSPendenteBRL) {
        this.valorCBSPendenteBRL = valorCBSPendenteBRL;
    }

    public Evento010DTO valorCBSPendenteBRL(BigDecimal valorCBSPendenteBRL) {
        this.valorCBSPendenteBRL = valorCBSPendenteBRL;
        return this;
    }

    /**
     * Alíquota CBS. Número fracionário com 5 dígitos após o ponto.
     *
     * @return aliquotaCBS
     **/
    @JsonProperty("aliquotaCBS")
    public BigDecimal getAliquotaCBS() {
        return aliquotaCBS;
    }

    public void setAliquotaCBS(BigDecimal aliquotaCBS) {
        this.aliquotaCBS = aliquotaCBS;
    }

    public Evento010DTO aliquotaCBS(BigDecimal aliquotaCBS) {
        this.aliquotaCBS = aliquotaCBS;
        return this;
    }

    /**
     * Valor devido de IBS estadual. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSEstadualBRL
     **/
    @JsonProperty("valorIBSEstadualBRL")
    public BigDecimal getValorIBSEstadualBRL() {
        return valorIBSEstadualBRL;
    }

    public void setValorIBSEstadualBRL(BigDecimal valorIBSEstadualBRL) {
        this.valorIBSEstadualBRL = valorIBSEstadualBRL;
    }

    public Evento010DTO valorIBSEstadualBRL(BigDecimal valorIBSEstadualBRL) {
        this.valorIBSEstadualBRL = valorIBSEstadualBRL;
        return this;
    }

    /**
     * Alíquota IBS estadual. Número fracionário com 5 dígitos após o ponto.
     *
     * @return aliquotaIBSEstadual
     **/
    @JsonProperty("aliquotaIBSEstadual")
    public BigDecimal getAliquotaIBSEstadual() {
        return aliquotaIBSEstadual;
    }

    public void setAliquotaIBSEstadual(BigDecimal aliquotaIBSEstadual) {
        this.aliquotaIBSEstadual = aliquotaIBSEstadual;
    }

    public Evento010DTO aliquotaIBSEstadual(BigDecimal aliquotaIBSEstadual) {
        this.aliquotaIBSEstadual = aliquotaIBSEstadual;
        return this;
    }

    /**
     * Valor devido de IBS municipal. Número fracionário com 2 dígitos após o ponto.
     *
     * @return valorIBSMunicipalBRL
     **/
    @JsonProperty("valorIBSMunicipalBRL")
    public BigDecimal getValorIBSMunicipalBRL() {
        return valorIBSMunicipalBRL;
    }

    public void setValorIBSMunicipalBRL(BigDecimal valorIBSMunicipalBRL) {
        this.valorIBSMunicipalBRL = valorIBSMunicipalBRL;
    }

    public Evento010DTO valorIBSMunicipalBRL(BigDecimal valorIBSMunicipalBRL) {
        this.valorIBSMunicipalBRL = valorIBSMunicipalBRL;
        return this;
    }

    /**
     * Alíquota IBS municipal. Número fracionário com 5 dígitos após o ponto.
     *
     * @return aliquotaIBSMunicipal
     **/
    @JsonProperty("aliquotaIBSMunicipal")
    public BigDecimal getAliquotaIBSMunicipal() {
        return aliquotaIBSMunicipal;
    }

    public void setAliquotaIBSMunicipal(BigDecimal aliquotaIBSMunicipal) {
        this.aliquotaIBSMunicipal = aliquotaIBSMunicipal;
    }

    public Evento010DTO aliquotaIBSMunicipal(BigDecimal aliquotaIBSMunicipal) {
        this.aliquotaIBSMunicipal = aliquotaIBSMunicipal;
        return this;
    }

    /**
     * Lista de multas.
     *
     * @return multas
     **/
    @JsonProperty("multas")
    public List<Multa> getMultas() {
        return multas;
    }

    public void setMultas(List<Multa> multas) {
        this.multas = multas;
    }

    public Evento010DTO multas(List<Multa> multas) {
        this.multas = multas;
        return this;
    }

    public Evento010DTO addMultasItem(Multa multasItem) {
        this.multas.add(multasItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class Evento010DTO {\n" +
                "    tipoEvento: " + toIndentedString(tipoEvento) + "\n" +
                "    dataHorarioEvento: " + toIndentedString(dataHorarioEvento) + "\n" +
                "    sequenciaEvento: " + toIndentedString(sequenciaEvento) + "\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    numeroLote: " + toIndentedString(numeroLote) + "\n" +
                "    fiscal: " + toIndentedString(fiscal) + "\n" +
                "    orgao: " + toIndentedString(orgao) + "\n" +
                "    valorIIBRL: " + toIndentedString(valorIIBRL) + "\n" +
                "    valorIIPendenteBRL: " + toIndentedString(valorIIPendenteBRL) + "\n" +
                "    valorTotalBRL: " + toIndentedString(valorTotalBRL) + "\n" +
                "    valorTotalUSD: " + toIndentedString(valorTotalUSD) + "\n" +
                "    valorTributavelBRL: " + toIndentedString(valorTributavelBRL) + "\n" +
                "    valorTributavelUSD: " + toIndentedString(valorTributavelUSD) + "\n" +
                "    valorFreteBRL: " + toIndentedString(valorFreteBRL) + "\n" +
                "    valorFreteUSD: " + toIndentedString(valorFreteUSD) + "\n" +
                "    txCambioDtRegistro: " + toIndentedString(txCambioDtRegistro) + "\n" +
                "    valorCBSBRL: " + toIndentedString(valorCBSBRL) + "\n" +
                "    valorCBSPendenteBRL: " + toIndentedString(valorCBSPendenteBRL) + "\n" +
                "    aliquotaCBS: " + toIndentedString(aliquotaCBS) + "\n" +
                "    valorIBSEstadualBRL: " + toIndentedString(valorIBSEstadualBRL) + "\n" +
                "    aliquotaIBSEstadual: " + toIndentedString(aliquotaIBSEstadual) + "\n" +
                "    valorIBSMunicipalBRL: " + toIndentedString(valorIBSMunicipalBRL) + "\n" +
                "    aliquotaIBSMunicipal: " + toIndentedString(aliquotaIBSMunicipal) + "\n" +
                "    multas: " + toIndentedString(multas) + "\n" +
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
