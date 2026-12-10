package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InformacaoEntregaDTO", propOrder =
        {"cnpjDeclarante", "numeroDIR", "numeroManifesto", "numeroRemessa", "entregueComSucesso", "dataHoraEntrega", "motivoCancelamento", "obsCancelamento", "municipioCancelamento", "ufCancelamento"
        })

@XmlRootElement(name = "InformacaoEntregaDTO")
public class InformacaoEntregaDTO {

    @XmlElement(name = "cnpjDeclarante", required = true)
    @ApiModelProperty(example = "99999999999999", required = true, value = "CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.")
    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.
     **/
    private String cnpjDeclarante = null;

    @XmlElement(name = "numeroDIR", required = true)
    @ApiModelProperty(example = "123456789012", required = true, value = "Número da DIR gerado pelo sistema. O número da DIR é composto por 12 caracteres numéricos.")
    /**
     * Número da DIR gerado pelo sistema. O número da DIR é composto por 12 caracteres numéricos.
     **/
    private String numeroDIR = null;

    @XmlElement(name = "numeroManifesto", required = true)
    @ApiModelProperty(example = "SRP201300000017", required = true, value = "Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.")
    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     **/
    private String numeroManifesto = null;

    @XmlElement(name = "numeroRemessa", required = true)
    @ApiModelProperty(example = "1059756472772322", required = true, value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "entregueComSucesso", required = true)
    @ApiModelProperty(example = "S", required = true, value = " Indica se a mercadoria foi entregue com sucesso ao destinatário.<br/> Domínio: <br/>S - Sim;<br/>N - Não.")
    /**
     *  Indica se a mercadoria foi entregue com sucesso ao destinatário.<br/> Domínio: <br/>S - Sim;<br/>N - Não.
     **/
    private String entregueComSucesso = null;

    @XmlElement(name = "dataHoraEntrega")
    @ApiModelProperty(value = "Data relacionada a entrega da mercadoria, conforme <br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data relacionada a entrega da mercadoria, conforme <br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataHoraEntrega = null;

    @XmlElement(name = "motivoCancelamento")
    @ApiModelProperty(value = "Motivos pré-definidos da não entrega da mercadoria ao destinatário.<br/>Domínio:<br/>Extravio<br/>Devolução ou cancelamento da compra - Art. 177<br/>Impossibilidade operacional de entrega")
    /**
     * Motivos pré-definidos da não entrega da mercadoria ao destinatário.<br/>Domínio:<br/>Extravio<br/>Devolução ou cancelamento da compra - Art. 177<br/>Impossibilidade operacional de entrega
     **/
    private String motivoCancelamento = null;

    @XmlElement(name = "obsCancelamento")
    @ApiModelProperty(value = "Observação relacionada à não entrega da mercadoria ao destinatário.<br/> Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.")
    /**
     * Observação relacionada à não entrega da mercadoria ao destinatário.<br/> Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     **/
    private String obsCancelamento = null;

    @XmlElement(name = "municipioCancelamento")
    @ApiModelProperty(value = "Código do município do local onde ficou caracterizado o extravio da remessa.<br/>Valores de acordo com a tabela de domínio.")
    /**
     * Código do município do local onde ficou caracterizado o extravio da remessa.<br/>Valores de acordo com a tabela de domínio.
     **/
    private Integer municipioCancelamento = null;

    @XmlElement(name = "ufCancelamento")
    @ApiModelProperty(value = "Código da UF do local onde ficou caracterizado o extravio da remessa.<br/>Valores de acordo com a tabela de domínio.")
    /**
     * Código da UF do local onde ficou caracterizado o extravio da remessa.<br/>Valores de acordo com a tabela de domínio.
     **/
    private String ufCancelamento = null;

    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como &#39;.&#39;, &#39;-&#39; e &#39;/&#39;.
     *
     * @return cnpjDeclarante
     **/
    @JsonProperty("cnpjDeclarante")
    @NotNull
    @Size(min = 1)
    public String getCnpjDeclarante() {
        return cnpjDeclarante;
    }

    public void setCnpjDeclarante(String cnpjDeclarante) {
        this.cnpjDeclarante = cnpjDeclarante;
    }

    public InformacaoEntregaDTO cnpjDeclarante(String cnpjDeclarante) {
        this.cnpjDeclarante = cnpjDeclarante;
        return this;
    }

    /**
     * Número da DIR gerado pelo sistema. O número da DIR é composto por 12 caracteres numéricos.
     *
     * @return numeroDIR
     **/
    @JsonProperty("numeroDIR")
    @NotNull
    @Size(min = 1)
    public String getNumeroDIR() {
        return numeroDIR;
    }

    public void setNumeroDIR(String numeroDIR) {
        this.numeroDIR = numeroDIR;
    }

    public InformacaoEntregaDTO numeroDIR(String numeroDIR) {
        this.numeroDIR = numeroDIR;
        return this;
    }

    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     *
     * @return numeroManifesto
     **/
    @JsonProperty("numeroManifesto")
    @NotNull
    @Size(min = 1)
    public String getNumeroManifesto() {
        return numeroManifesto;
    }

    public void setNumeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
    }

    public InformacaoEntregaDTO numeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
        return this;
    }

    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return numeroRemessa
     **/
    @JsonProperty("numeroRemessa")
    @NotNull
    @Size(min = 1)
    public String getNumeroRemessa() {
        return numeroRemessa;
    }

    public void setNumeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
    }

    public InformacaoEntregaDTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Indica se a mercadoria foi entregue com sucesso ao destinatário.&lt;br/&gt; Domínio: &lt;br/&gt;S - Sim;&lt;br/&gt;N - Não.
     *
     * @return entregueComSucesso
     **/
    @JsonProperty("entregueComSucesso")
    @NotNull
    @Size(min = 1)
    public String getEntregueComSucesso() {
        return entregueComSucesso;
    }

    public void setEntregueComSucesso(String entregueComSucesso) {
        this.entregueComSucesso = entregueComSucesso;
    }

    public InformacaoEntregaDTO entregueComSucesso(String entregueComSucesso) {
        this.entregueComSucesso = entregueComSucesso;
        return this;
    }

    /**
     * Data relacionada a entrega da mercadoria, conforme &lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataHoraEntrega
     **/
    @JsonProperty("dataHoraEntrega")
    public OffsetDateTime getDataHoraEntrega() {
        return dataHoraEntrega;
    }

    public void setDataHoraEntrega(OffsetDateTime dataHoraEntrega) {
        this.dataHoraEntrega = dataHoraEntrega;
    }

    public InformacaoEntregaDTO dataHoraEntrega(OffsetDateTime dataHoraEntrega) {
        this.dataHoraEntrega = dataHoraEntrega;
        return this;
    }

    /**
     * Motivos pré-definidos da não entrega da mercadoria ao destinatário.&lt;br/&gt;Domínio:&lt;br/&gt;Extravio&lt;br/&gt;Devolução ou cancelamento da compra - Art. 177&lt;br/&gt;Impossibilidade operacional de entrega
     *
     * @return motivoCancelamento
     **/
    @JsonProperty("motivoCancelamento")
    public String getMotivoCancelamento() {
        return motivoCancelamento;
    }

    public void setMotivoCancelamento(String motivoCancelamento) {
        this.motivoCancelamento = motivoCancelamento;
    }

    public InformacaoEntregaDTO motivoCancelamento(String motivoCancelamento) {
        this.motivoCancelamento = motivoCancelamento;
        return this;
    }

    /**
     * Observação relacionada à não entrega da mercadoria ao destinatário.&lt;br/&gt; Máximo de 4000 caracteres, que podem ser letras, números, além de quaisquer caracteres referentes a codificação UTF-8.
     *
     * @return obsCancelamento
     **/
    @JsonProperty("obsCancelamento")
    @Size(min = 1, max = 4000)
    public String getObsCancelamento() {
        return obsCancelamento;
    }

    public void setObsCancelamento(String obsCancelamento) {
        this.obsCancelamento = obsCancelamento;
    }

    public InformacaoEntregaDTO obsCancelamento(String obsCancelamento) {
        this.obsCancelamento = obsCancelamento;
        return this;
    }

    /**
     * Código do município do local onde ficou caracterizado o extravio da remessa.&lt;br/&gt;Valores de acordo com a tabela de domínio.
     *
     * @return municipioCancelamento
     **/
    @JsonProperty("municipioCancelamento")
    public Integer getMunicipioCancelamento() {
        return municipioCancelamento;
    }

    public void setMunicipioCancelamento(Integer municipioCancelamento) {
        this.municipioCancelamento = municipioCancelamento;
    }

    public InformacaoEntregaDTO municipioCancelamento(Integer municipioCancelamento) {
        this.municipioCancelamento = municipioCancelamento;
        return this;
    }

    /**
     * Código da UF do local onde ficou caracterizado o extravio da remessa.&lt;br/&gt;Valores de acordo com a tabela de domínio.
     *
     * @return ufCancelamento
     **/
    @JsonProperty("ufCancelamento")
    public String getUfCancelamento() {
        return ufCancelamento;
    }

    public void setUfCancelamento(String ufCancelamento) {
        this.ufCancelamento = ufCancelamento;
    }

    public InformacaoEntregaDTO ufCancelamento(String ufCancelamento) {
        this.ufCancelamento = ufCancelamento;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class InformacaoEntregaDTO {\n" +
                "    cnpjDeclarante: " + toIndentedString(cnpjDeclarante) + "\n" +
                "    numeroDIR: " + toIndentedString(numeroDIR) + "\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    entregueComSucesso: " + toIndentedString(entregueComSucesso) + "\n" +
                "    dataHoraEntrega: " + toIndentedString(dataHoraEntrega) + "\n" +
                "    motivoCancelamento: " + toIndentedString(motivoCancelamento) + "\n" +
                "    obsCancelamento: " + toIndentedString(obsCancelamento) + "\n" +
                "    municipioCancelamento: " + toIndentedString(municipioCancelamento) + "\n" +
                "    ufCancelamento: " + toIndentedString(ufCancelamento) + "\n" +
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
