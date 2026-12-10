package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InformaesSobreAUtilizaoDeProcessoNoTributo", propOrder =
        {"tributo", "valorCalculado", "valorReduzir", "valorDevido", "valorSuspenso", "valorRecolher", "valorRecolhido", "valorComplementar"
        })

@XmlRootElement(name = "InformaesSobreAUtilizaoDeProcessoNoTributo")
public class InformaesSobreAUtilizaoDeProcessoNoTributo {


    @XmlType(name = "TributoEnum")
    @XmlEnum(String.class)
    public enum TributoEnum {

        @XmlEnumValue("II")
        @JsonProperty("II")
        II("II"),

        @XmlEnumValue("SALVAGUARDA")
        @JsonProperty("SALVAGUARDA")
        SALVAGUARDA("SALVAGUARDA"),

        @XmlEnumValue("IPI")
        @JsonProperty("IPI")
        IPI("IPI"),

        @XmlEnumValue("PIS")
        @JsonProperty("PIS")
        PIS("PIS"),

        @XmlEnumValue("COFINS")
        @JsonProperty("COFINS")
        COFINS("COFINS"),

        @XmlEnumValue("CIDE")
        @JsonProperty("CIDE")
        CIDE("CIDE"),

        @XmlEnumValue("ANTIDUMPING")
        @JsonProperty("ANTIDUMPING")
        ANTIDUMPING("ANTIDUMPING"),

        @XmlEnumValue("MEDIDAS_COMPENSATORIAS")
        @JsonProperty("MEDIDAS_COMPENSATORIAS")
        MEDIDAS_COMPENSATORIAS("MEDIDAS_COMPENSATORIAS"),

        @XmlEnumValue("CBS")
        @JsonProperty("CBS")
        CBS("CBS"),

        @XmlEnumValue("IBS_ESTADUAL")
        @JsonProperty("IBS_ESTADUAL")
        IBS_ESTADUAL("IBS_ESTADUAL"),

        @XmlEnumValue("IBS_MUNICIPAL")
        @JsonProperty("IBS_MUNICIPAL")
        IBS_MUNICIPAL("IBS_MUNICIPAL"),

        @XmlEnumValue("TipoTributoItemCover")
        @JsonProperty("TipoTributoItemCover")
        TIPOTRIBUTOITEMCOVER("TipoTributoItemCover");


        private final String value;

        TributoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TributoEnum fromValue(String v) {
            for (TributoEnum b : TributoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TributoEnum");
        }
    }

    @XmlElement(name = "tributo", required = true)
    @ApiModelProperty(example = "IPI", required = true, value = "Código do regime tributário.<br>Domínio:")
    /**
     * Código do regime tributário.<br>Domínio:
     **/
    private TributoEnum tributo = null;

    @XmlElement(name = "valorCalculado")
    @ApiModelProperty(example = "1234567890123456", value = "Valor calculado em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor calculado em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorCalculado = null;

    @XmlElement(name = "valorReduzir")
    @ApiModelProperty(example = "1234567890123456", value = "Valor a reduzir em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor a reduzir em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorReduzir = null;

    @XmlElement(name = "valorDevido")
    @ApiModelProperty(example = "1234567890123456", value = "Valor devido em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor devido em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorDevido = null;

    @XmlElement(name = "valorSuspenso")
    @ApiModelProperty(example = "1234567890123456", value = "Valor suspenso em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor suspenso em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorSuspenso = null;

    @XmlElement(name = "valorRecolher")
    @ApiModelProperty(example = "1234567890123456", value = "Valor a recolher em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor a recolher em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorRecolher = null;

    @XmlElement(name = "valorRecolhido")
    @ApiModelProperty(example = "1234567890123456", value = "Valor recolhido em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor recolhido em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorRecolhido = null;

    @XmlElement(name = "valorComplementar")
    @ApiModelProperty(example = "1234567890123456", value = "Valor complementar em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor complementar em R$ (Reais) do tributo informado devido a processo,<br> só é possível o preenchimento se for informado que houve uso de processo para valores<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorComplementar = null;

    /**
     * Código do regime tributário.&lt;br&gt;Domínio:
     *
     * @return tributo
     **/
    @JsonProperty("tributo")
    @NotNull
    public String getTributo() {
        if (tributo == null) {
            return null;
        }
        return tributo.value();
    }

    public void setTributo(TributoEnum tributo) {
        this.tributo = tributo;
    }

    public InformaesSobreAUtilizaoDeProcessoNoTributo tributo(TributoEnum tributo) {
        this.tributo = tributo;
        return this;
    }

    /**
     * Valor calculado em R$ (Reais) do tributo informado devido a processo,&lt;br&gt; só é possível o preenchimento se for informado que houve uso de processo para valores&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorCalculado
     **/
    @JsonProperty("valorCalculado")
    public BigDecimal getValorCalculado() {
        return valorCalculado;
    }

    public void setValorCalculado(BigDecimal valorCalculado) {
        this.valorCalculado = valorCalculado;
    }

    public InformaesSobreAUtilizaoDeProcessoNoTributo valorCalculado(BigDecimal valorCalculado) {
        this.valorCalculado = valorCalculado;
        return this;
    }

    /**
     * Valor a reduzir em R$ (Reais) do tributo informado devido a processo,&lt;br&gt; só é possível o preenchimento se for informado que houve uso de processo para valores&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorReduzir
     **/
    @JsonProperty("valorReduzir")
    public BigDecimal getValorReduzir() {
        return valorReduzir;
    }

    public void setValorReduzir(BigDecimal valorReduzir) {
        this.valorReduzir = valorReduzir;
    }

    public InformaesSobreAUtilizaoDeProcessoNoTributo valorReduzir(BigDecimal valorReduzir) {
        this.valorReduzir = valorReduzir;
        return this;
    }

    /**
     * Valor devido em R$ (Reais) do tributo informado devido a processo,&lt;br&gt; só é possível o preenchimento se for informado que houve uso de processo para valores&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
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

    public InformaesSobreAUtilizaoDeProcessoNoTributo valorDevido(BigDecimal valorDevido) {
        this.valorDevido = valorDevido;
        return this;
    }

    /**
     * Valor suspenso em R$ (Reais) do tributo informado devido a processo,&lt;br&gt; só é possível o preenchimento se for informado que houve uso de processo para valores&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorSuspenso
     **/
    @JsonProperty("valorSuspenso")
    public BigDecimal getValorSuspenso() {
        return valorSuspenso;
    }

    public void setValorSuspenso(BigDecimal valorSuspenso) {
        this.valorSuspenso = valorSuspenso;
    }

    public InformaesSobreAUtilizaoDeProcessoNoTributo valorSuspenso(BigDecimal valorSuspenso) {
        this.valorSuspenso = valorSuspenso;
        return this;
    }

    /**
     * Valor a recolher em R$ (Reais) do tributo informado devido a processo,&lt;br&gt; só é possível o preenchimento se for informado que houve uso de processo para valores&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorRecolher
     **/
    @JsonProperty("valorRecolher")
    public BigDecimal getValorRecolher() {
        return valorRecolher;
    }

    public void setValorRecolher(BigDecimal valorRecolher) {
        this.valorRecolher = valorRecolher;
    }

    public InformaesSobreAUtilizaoDeProcessoNoTributo valorRecolher(BigDecimal valorRecolher) {
        this.valorRecolher = valorRecolher;
        return this;
    }

    /**
     * Valor recolhido em R$ (Reais) do tributo informado devido a processo,&lt;br&gt; só é possível o preenchimento se for informado que houve uso de processo para valores&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorRecolhido
     **/
    @JsonProperty("valorRecolhido")
    public BigDecimal getValorRecolhido() {
        return valorRecolhido;
    }

    public void setValorRecolhido(BigDecimal valorRecolhido) {
        this.valorRecolhido = valorRecolhido;
    }

    public InformaesSobreAUtilizaoDeProcessoNoTributo valorRecolhido(BigDecimal valorRecolhido) {
        this.valorRecolhido = valorRecolhido;
        return this;
    }

    /**
     * Valor complementar em R$ (Reais) do tributo informado devido a processo,&lt;br&gt; só é possível o preenchimento se for informado que houve uso de processo para valores&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorComplementar
     **/
    @JsonProperty("valorComplementar")
    public BigDecimal getValorComplementar() {
        return valorComplementar;
    }

    public void setValorComplementar(BigDecimal valorComplementar) {
        this.valorComplementar = valorComplementar;
    }

    public InformaesSobreAUtilizaoDeProcessoNoTributo valorComplementar(BigDecimal valorComplementar) {
        this.valorComplementar = valorComplementar;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class InformaesSobreAUtilizaoDeProcessoNoTributo {\n" +
                "    tributo: " + toIndentedString(tributo) + "\n" +
                "    valorCalculado: " + toIndentedString(valorCalculado) + "\n" +
                "    valorReduzir: " + toIndentedString(valorReduzir) + "\n" +
                "    valorDevido: " + toIndentedString(valorDevido) + "\n" +
                "    valorSuspenso: " + toIndentedString(valorSuspenso) + "\n" +
                "    valorRecolher: " + toIndentedString(valorRecolher) + "\n" +
                "    valorRecolhido: " + toIndentedString(valorRecolhido) + "\n" +
                "    valorComplementar: " + toIndentedString(valorComplementar) + "\n" +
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
