package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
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
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SefazValoresCover", propOrder =
        {"indicadorUsoProcesso", "justificativaUsoProcesso", "valorAduaneiroInformado", "tributosInformados"
        })

@XmlRootElement(name = "SefazValoresCover")
/**
 * Valores
 **/
@ApiModel(description = "Valores")
public class SefazValoresCover {


    @XmlType(name = "IndicadorUsoProcessoEnum")
    @XmlEnum(String.class)
    public enum IndicadorUsoProcessoEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


        private final String value;

        IndicadorUsoProcessoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorUsoProcessoEnum fromValue(String v) {
            for (IndicadorUsoProcessoEnum b : IndicadorUsoProcessoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorUsoProcessoEnum");
        }
    }

    @XmlElement(name = "indicadorUsoProcesso")
    @ApiModelProperty(example = "S", value = "Indicador de uso de processo para preenchimento de valores diferentes dos valores calculados pelo sistema.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de uso de processo para preenchimento de valores diferentes dos valores calculados pelo sistema.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorUsoProcessoEnum indicadorUsoProcesso = null;

    @XmlElement(name = "justificativaUsoProcesso")
    @ApiModelProperty(example = "Exemplo de justificativa", value = "Texto com justificativa para utilização de processo para o preenchimento de valores diferentes dos valores calculados pelo sistema.<br>Tamanho mínimo: 0<br>Tamanho máximo: 250")
    /**
     * Texto com justificativa para utilização de processo para o preenchimento de valores diferentes dos valores calculados pelo sistema.<br>Tamanho mínimo: 0<br>Tamanho máximo: 250
     **/
    private String justificativaUsoProcesso = null;

    @XmlElement(name = "valorAduaneiroInformado")
    @ApiModelProperty(example = "380.65", value = "Valor aduaneiro do item informado mediante utilização de processo.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor aduaneiro do item informado mediante utilização de processo.<br>Tamanho: 17,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private BigDecimal valorAduaneiroInformado = null;

    @XmlElement(name = "tributosInformados")
    @ApiModelProperty(value = "Relação de valores informados especificamente para cada tributo.")
    @Valid
    /**
     * Relação de valores informados especificamente para cada tributo.
     **/
    private List<SefazTributoInformadoCover> tributosInformados = null;

    /**
     * Indicador de uso de processo para preenchimento de valores diferentes dos valores calculados pelo sistema.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorUsoProcesso
     **/
    @JsonProperty("indicadorUsoProcesso")
    public String getIndicadorUsoProcesso() {
        if (indicadorUsoProcesso == null) {
            return null;
        }
        return indicadorUsoProcesso.value();
    }

    public void setIndicadorUsoProcesso(IndicadorUsoProcessoEnum indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
    }

    public SefazValoresCover indicadorUsoProcesso(IndicadorUsoProcessoEnum indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
        return this;
    }

    /**
     * Texto com justificativa para utilização de processo para o preenchimento de valores diferentes dos valores calculados pelo sistema.&lt;br&gt;Tamanho mínimo: 0&lt;br&gt;Tamanho máximo: 250
     *
     * @return justificativaUsoProcesso
     **/
    @JsonProperty("justificativaUsoProcesso")
    public String getJustificativaUsoProcesso() {
        return justificativaUsoProcesso;
    }

    public void setJustificativaUsoProcesso(String justificativaUsoProcesso) {
        this.justificativaUsoProcesso = justificativaUsoProcesso;
    }

    public SefazValoresCover justificativaUsoProcesso(String justificativaUsoProcesso) {
        this.justificativaUsoProcesso = justificativaUsoProcesso;
        return this;
    }

    /**
     * Valor aduaneiro do item informado mediante utilização de processo.&lt;br&gt;Tamanho: 17,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorAduaneiroInformado
     **/
    @JsonProperty("valorAduaneiroInformado")
    public BigDecimal getValorAduaneiroInformado() {
        return valorAduaneiroInformado;
    }

    public void setValorAduaneiroInformado(BigDecimal valorAduaneiroInformado) {
        this.valorAduaneiroInformado = valorAduaneiroInformado;
    }

    public SefazValoresCover valorAduaneiroInformado(BigDecimal valorAduaneiroInformado) {
        this.valorAduaneiroInformado = valorAduaneiroInformado;
        return this;
    }

    /**
     * Relação de valores informados especificamente para cada tributo.
     *
     * @return tributosInformados
     **/
    @JsonProperty("tributosInformados")
    public List<SefazTributoInformadoCover> getTributosInformados() {
        return tributosInformados;
    }

    public void setTributosInformados(List<SefazTributoInformadoCover> tributosInformados) {
        this.tributosInformados = tributosInformados;
    }

    public SefazValoresCover tributosInformados(List<SefazTributoInformadoCover> tributosInformados) {
        this.tributosInformados = tributosInformados;
        return this;
    }

    public SefazValoresCover addTributosInformadosItem(SefazTributoInformadoCover tributosInformadosItem) {
        this.tributosInformados.add(tributosInformadosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazValoresCover {\n" +
                "    indicadorUsoProcesso: " + toIndentedString(indicadorUsoProcesso) + "\n" +
                "    justificativaUsoProcesso: " + toIndentedString(justificativaUsoProcesso) + "\n" +
                "    valorAduaneiroInformado: " + toIndentedString(valorAduaneiroInformado) + "\n" +
                "    tributosInformados: " + toIndentedString(tributosInformados) + "\n" +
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
