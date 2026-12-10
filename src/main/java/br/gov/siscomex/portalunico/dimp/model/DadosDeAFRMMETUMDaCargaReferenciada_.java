package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DadosDeAFRMMETUMDaCargaReferenciada_", propOrder =
        {"valorDevido", "valorPago", "quitado"
        })

@XmlRootElement(name = "DadosDeAFRMMETUMDaCargaReferenciada_")
public class DadosDeAFRMMETUMDaCargaReferenciada_ {

    @XmlElement(name = "valorDevido")
    @ApiModelProperty(example = "1234567890123456", value = "Valor devido do AFRMM e da TUM em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor devido do AFRMM e da TUM em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorDevido = null;

    @XmlElement(name = "valorPago")
    @ApiModelProperty(example = "1234567890123456", value = "Valor pago do AFRMM e da TUM em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor pago do AFRMM e da TUM em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorPago = null;


    @XmlType(name = "QuitadoEnum")
    @XmlEnum(Integer.class)
    public enum QuitadoEnum {

        @XmlEnumValue("1")
        @JsonProperty("1")
        NUMBER_1(Integer.valueOf(1)),

        @XmlEnumValue("2")
        @JsonProperty("2")
        NUMBER_2(Integer.valueOf(2)),

        @XmlEnumValue("0")
        @JsonProperty("0")
        NUMBER_0(Integer.valueOf(0));


        private final Integer value;

        QuitadoEnum(Integer v) {
            value = v;
        }

        public Integer value() {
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
    @ApiModelProperty(example = "1", value = "Indica se o AFRMM encontra-se quitado ou exonerado.<br>Dominio: <br>1 - Sim,<br>2 - Não,<br>0 - informação não recebida do sistema de controle de Carga")
    /**
     * Indica se o AFRMM encontra-se quitado ou exonerado.<br>Dominio: <br>1 - Sim,<br>2 - Não,<br>0 - informação não recebida do sistema de controle de Carga
     **/
    private QuitadoEnum quitado = null;

    /**
     * Valor devido do AFRMM e da TUM em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorDevido
     **/
    @JsonProperty("valorDevido")
    public BigDecimal getValorDevido() {
        return valorDevido;
    }

    public void setValorDevido(BigDecimal valorDevido) {
        this.valorDevido = valorDevido;
    }

    public DadosDeAFRMMETUMDaCargaReferenciada_ valorDevido(BigDecimal valorDevido) {
        this.valorDevido = valorDevido;
        return this;
    }

    /**
     * Valor pago do AFRMM e da TUM em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorPago
     **/
    @JsonProperty("valorPago")
    public BigDecimal getValorPago() {
        return valorPago;
    }

    public void setValorPago(BigDecimal valorPago) {
        this.valorPago = valorPago;
    }

    public DadosDeAFRMMETUMDaCargaReferenciada_ valorPago(BigDecimal valorPago) {
        this.valorPago = valorPago;
        return this;
    }

    /**
     * Indica se o AFRMM encontra-se quitado ou exonerado.&lt;br&gt;Dominio: &lt;br&gt;1 - Sim,&lt;br&gt;2 - Não,&lt;br&gt;0 - informação não recebida do sistema de controle de Carga
     *
     * @return quitado
     **/
    @JsonProperty("quitado")
    public Integer getQuitado() {
        if (quitado == null) {
            return null;
        }
        return quitado.value();
    }

    public void setQuitado(QuitadoEnum quitado) {
        this.quitado = quitado;
    }

    public DadosDeAFRMMETUMDaCargaReferenciada_ quitado(QuitadoEnum quitado) {
        this.quitado = quitado;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosDeAFRMMETUMDaCargaReferenciada_ {\n" +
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
