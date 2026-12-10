package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoErroDTO", propOrder =
        {"codigoBarrasDarf", "numeroRemessa", "numeroDIR", "numeroLote", "numeroManifesto", "codigoMensagem", "mensagem"
        })

@XmlRootElement(name = "ResultadoErroDTO")
public class ResultadoErroDTO {

    @XmlElement(name = "codigoBarrasDarf")
    @ApiModelProperty(value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String codigoBarrasDarf = null;

    @XmlElement(name = "numeroRemessa")
    @ApiModelProperty(value = "Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private String numeroRemessa = null;

    @XmlElement(name = "numeroDIR")
    @ApiModelProperty(value = "Número da DIR")
    /**
     * Número da DIR
     **/
    private String numeroDIR = null;

    @XmlElement(name = "numeroLote")
    @ApiModelProperty(value = "Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.")
    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     **/
    private String numeroLote = null;

    @XmlElement(name = "numeroManifesto")
    @ApiModelProperty(value = "Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.")
    /**
     * Número do manifesto composto por 15 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do manifesto de carga para modalidade expressa ou registro do lote de declaração para modalidade postal.
     **/
    private String numeroManifesto = null;

    @XmlElement(name = "codigoMensagem")
    @ApiModelProperty(value = "Código da mensagem de erro, composto de 5 caracteres, sendo 2 caracteres referentes ao tipo da mensagem e 3 referentes à mensagem de erro.")
    /**
     * Código da mensagem de erro, composto de 5 caracteres, sendo 2 caracteres referentes ao tipo da mensagem e 3 referentes à mensagem de erro.
     **/
    private String codigoMensagem = null;

    @XmlElement(name = "mensagem")
    @ApiModelProperty(value = "Mensagem de erro. Até 300 caracteres alfanuméricos, incluindo '.', '-' e '/'.")
    /**
     * Mensagem de erro. Até 300 caracteres alfanuméricos, incluindo '.', '-' e '/'.
     **/
    private String mensagem = null;

    /**
     * Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return codigoBarrasDarf
     **/
    @JsonProperty("codigoBarrasDarf")
    public String getCodigoBarrasDarf() {
        return codigoBarrasDarf;
    }

    public void setCodigoBarrasDarf(String codigoBarrasDarf) {
        this.codigoBarrasDarf = codigoBarrasDarf;
    }

    public ResultadoErroDTO codigoBarrasDarf(String codigoBarrasDarf) {
        this.codigoBarrasDarf = codigoBarrasDarf;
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

    public ResultadoErroDTO numeroRemessa(String numeroRemessa) {
        this.numeroRemessa = numeroRemessa;
        return this;
    }

    /**
     * Número da DIR
     *
     * @return numeroDIR
     **/
    @JsonProperty("numeroDIR")
    public String getNumeroDIR() {
        return numeroDIR;
    }

    public void setNumeroDIR(String numeroDIR) {
        this.numeroDIR = numeroDIR;
    }

    public ResultadoErroDTO numeroDIR(String numeroDIR) {
        this.numeroDIR = numeroDIR;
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

    public ResultadoErroDTO numeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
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

    public ResultadoErroDTO numeroManifesto(String numeroManifesto) {
        this.numeroManifesto = numeroManifesto;
        return this;
    }

    /**
     * Código da mensagem de erro, composto de 5 caracteres, sendo 2 caracteres referentes ao tipo da mensagem e 3 referentes à mensagem de erro.
     *
     * @return codigoMensagem
     **/
    @JsonProperty("codigoMensagem")
    public String getCodigoMensagem() {
        return codigoMensagem;
    }

    public void setCodigoMensagem(String codigoMensagem) {
        this.codigoMensagem = codigoMensagem;
    }

    public ResultadoErroDTO codigoMensagem(String codigoMensagem) {
        this.codigoMensagem = codigoMensagem;
        return this;
    }

    /**
     * Mensagem de erro. Até 300 caracteres alfanuméricos, incluindo &#39;.&#39;, &#39;-&#39; e &#39;/&#39;.
     *
     * @return mensagem
     **/
    @JsonProperty("mensagem")
    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public ResultadoErroDTO mensagem(String mensagem) {
        this.mensagem = mensagem;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoErroDTO {\n" +
                "    codigoBarrasDarf: " + toIndentedString(codigoBarrasDarf) + "\n" +
                "    numeroRemessa: " + toIndentedString(numeroRemessa) + "\n" +
                "    numeroDIR: " + toIndentedString(numeroDIR) + "\n" +
                "    numeroLote: " + toIndentedString(numeroLote) + "\n" +
                "    numeroManifesto: " + toIndentedString(numeroManifesto) + "\n" +
                "    codigoMensagem: " + toIndentedString(codigoMensagem) + "\n" +
                "    mensagem: " + toIndentedString(mensagem) + "\n" +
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
