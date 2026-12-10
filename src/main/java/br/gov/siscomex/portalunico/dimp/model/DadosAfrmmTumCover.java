package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DadosAfrmmTumCover", propOrder =
        {"valorDevido", "valorPago", "quitado"
        })

@XmlRootElement(name = "DadosAfrmmTumCover")
public class DadosAfrmmTumCover {

    @XmlElement(name = "valorDevido")
    @ApiModelProperty(example = "1234567890123456", value = "Valor do frete total em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor do frete total em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double valorDevido = null;

    @XmlElement(name = "valorPago")
    @ApiModelProperty(example = "1234567890123456", value = "Valor pago do Afrm<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor pago do Afrm<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double valorPago = null;


    @XmlType(name = "QuitadoEnum")
    @XmlEnum(String.class)
    public enum QuitadoEnum {

        @XmlEnumValue("SIM")
        @JsonProperty("SIM")
        SIM("SIM"),

        @XmlEnumValue("NAO")
        @JsonProperty("NAO")
        NAO("NAO"),

        @XmlEnumValue("NA")
        @JsonProperty("NA")
        NA("NA");


        private final String value;

        QuitadoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static QuitadoEnum fromValue(String v) {
            for (QuitadoEnum b : QuitadoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to QuitadoEnum");
        }
    }

    @XmlElement(name = "quitado")
    @ApiModelProperty(example = "SIM", value = "Indicador se os dados afrmm foram quitado.<br>Domínio:")
    /**
     * Indicador se os dados afrmm foram quitado.<br>Domínio:
     **/
    private QuitadoEnum quitado = null;

    /**
     * Valor do frete total em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorDevido
     **/
    @JsonProperty("valorDevido")
    public Double getValorDevido() {
        return valorDevido;
    }

    public void setValorDevido(Double valorDevido) {
        this.valorDevido = valorDevido;
    }

    public DadosAfrmmTumCover valorDevido(Double valorDevido) {
        this.valorDevido = valorDevido;
        return this;
    }

    /**
     * Valor pago do Afrm&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorPago
     **/
    @JsonProperty("valorPago")
    public Double getValorPago() {
        return valorPago;
    }

    public void setValorPago(Double valorPago) {
        this.valorPago = valorPago;
    }

    public DadosAfrmmTumCover valorPago(Double valorPago) {
        this.valorPago = valorPago;
        return this;
    }

    /**
     * Indicador se os dados afrmm foram quitado.&lt;br&gt;Domínio:
     *
     * @return quitado
     **/
    @JsonProperty("quitado")
    public String getQuitado() {
        if (quitado == null) {
            return null;
        }
        return quitado.value();
    }

    public void setQuitado(QuitadoEnum quitado) {
        this.quitado = quitado;
    }

    public DadosAfrmmTumCover quitado(QuitadoEnum quitado) {
        this.quitado = quitado;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosAfrmmTumCover {\n" +
                "    valorDevido: " + toIndentedString(valorDevido) + "\n" +
                "    valorPago: " + toIndentedString(valorPago) + "\n" +
                "    quitado: " + toIndentedString(quitado) + "\n" +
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
