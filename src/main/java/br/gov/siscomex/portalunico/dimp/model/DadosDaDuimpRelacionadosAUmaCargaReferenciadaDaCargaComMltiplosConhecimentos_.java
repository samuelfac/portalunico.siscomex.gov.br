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
@XmlType(name = "DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_", propOrder =
        {"tipoIdentificacaoCarga", "identificacaoCarga", "moedaFrete", "valorFreteMoedaUtilizada", "valorFreteEmReal", "dadosAfrmmTum"
        })

@XmlRootElement(name = "DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_")
public class DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_ {


    @XmlType(name = "TipoIdentificacaoCargaEnum")
    @XmlEnum(String.class)
    public enum TipoIdentificacaoCargaEnum {

        @XmlEnumValue("CE")
        @JsonProperty("CE")
        CE("CE"),

        @XmlEnumValue("RUC")
        @JsonProperty("RUC")
        RUC("RUC");


        private final String value;

        TipoIdentificacaoCargaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoIdentificacaoCargaEnum fromValue(String v) {
            for (TipoIdentificacaoCargaEnum b : TipoIdentificacaoCargaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoIdentificacaoCargaEnum");
        }
    }

    @XmlElement(name = "tipoIdentificacaoCarga")
    @ApiModelProperty(example = "CE", value = "Tipo de identificação da carga")
    /**
     * Tipo de identificação da carga
     **/
    private TipoIdentificacaoCargaEnum tipoIdentificacaoCarga = null;

    @XmlElement(name = "identificacaoCarga")
    @ApiModelProperty(example = "131905000719512", value = "Número de Identificação da Carga.<br>Quando tipo de identificação da carga for CE: <br> - Tamanho: 15 <br> - Formato: NNNNNNNNNNNNNNN<br>Quando tipo de identificação da carga for RUC: <br> - Tamanho mínimo: 1<br> - Tamanho máximo: 32")
    /**
     * Número de Identificação da Carga.<br>Quando tipo de identificação da carga for CE: <br> - Tamanho: 15 <br> - Formato: NNNNNNNNNNNNNNN<br>Quando tipo de identificação da carga for RUC: <br> - Tamanho mínimo: 1<br> - Tamanho máximo: 32
     **/
    private String identificacaoCarga = null;

    @XmlElement(name = "moedaFrete")
    @ApiModelProperty(example = "USD", value = "Moeda utilizada no frete da carga referenciada.<br> Domínio: Tabela de Moedas do Siscomex.<br>Tamanho: 3<br>Formato: 'NNN'")
    /**
     * Moeda utilizada no frete da carga referenciada.<br> Domínio: Tabela de Moedas do Siscomex.<br>Tamanho: 3<br>Formato: 'NNN'
     **/
    private String moedaFrete = null;

    @XmlElement(name = "valorFreteMoedaUtilizada")
    @ApiModelProperty(example = "1234567890123456", value = "Valor total do frete da carga referenciada na moeda utilizada no atributo freteMoeda.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor total do frete da carga referenciada na moeda utilizada no atributo freteMoeda.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorFreteMoedaUtilizada = null;

    @XmlElement(name = "valorFreteEmReal")
    @ApiModelProperty(example = "1234567890123456", value = "Valor total do frete da carga referenciada em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    @Valid
    /**
     * Valor total do frete da carga referenciada em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private BigDecimal valorFreteEmReal = null;

    @XmlElement(name = "dadosAfrmmTum")
    @ApiModelProperty(value = "")
    @Valid
    private DadosDeAFRMMETUMDaCargaReferenciada_ dadosAfrmmTum = null;

    /**
     * Tipo de identificação da carga
     *
     * @return tipoIdentificacaoCarga
     **/
    @JsonProperty("tipoIdentificacaoCarga")
    public String getTipoIdentificacaoCarga() {
        if (tipoIdentificacaoCarga == null) {
            return null;
        }
        return tipoIdentificacaoCarga.value();
    }

    public void setTipoIdentificacaoCarga(TipoIdentificacaoCargaEnum tipoIdentificacaoCarga) {
        this.tipoIdentificacaoCarga = tipoIdentificacaoCarga;
    }

    public DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_ tipoIdentificacaoCarga(TipoIdentificacaoCargaEnum tipoIdentificacaoCarga) {
        this.tipoIdentificacaoCarga = tipoIdentificacaoCarga;
        return this;
    }

    /**
     * Número de Identificação da Carga.&lt;br&gt;Quando tipo de identificação da carga for CE: &lt;br&gt; - Tamanho: 15 &lt;br&gt; - Formato: NNNNNNNNNNNNNNN&lt;br&gt;Quando tipo de identificação da carga for RUC: &lt;br&gt; - Tamanho mínimo: 1&lt;br&gt; - Tamanho máximo: 32
     *
     * @return identificacaoCarga
     **/
    @JsonProperty("identificacaoCarga")
    public String getIdentificacaoCarga() {
        return identificacaoCarga;
    }

    public void setIdentificacaoCarga(String identificacaoCarga) {
        this.identificacaoCarga = identificacaoCarga;
    }

    public DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_ identificacaoCarga(String identificacaoCarga) {
        this.identificacaoCarga = identificacaoCarga;
        return this;
    }

    /**
     * Moeda utilizada no frete da carga referenciada.&lt;br&gt; Domínio: Tabela de Moedas do Siscomex.&lt;br&gt;Tamanho: 3&lt;br&gt;Formato: &#39;NNN&#39;
     *
     * @return moedaFrete
     **/
    @JsonProperty("moedaFrete")
    public String getMoedaFrete() {
        return moedaFrete;
    }

    public void setMoedaFrete(String moedaFrete) {
        this.moedaFrete = moedaFrete;
    }

    public DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_ moedaFrete(String moedaFrete) {
        this.moedaFrete = moedaFrete;
        return this;
    }

    /**
     * Valor total do frete da carga referenciada na moeda utilizada no atributo freteMoeda.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorFreteMoedaUtilizada
     **/
    @JsonProperty("valorFreteMoedaUtilizada")
    public BigDecimal getValorFreteMoedaUtilizada() {
        return valorFreteMoedaUtilizada;
    }

    public void setValorFreteMoedaUtilizada(BigDecimal valorFreteMoedaUtilizada) {
        this.valorFreteMoedaUtilizada = valorFreteMoedaUtilizada;
    }

    public DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_ valorFreteMoedaUtilizada(BigDecimal valorFreteMoedaUtilizada) {
        this.valorFreteMoedaUtilizada = valorFreteMoedaUtilizada;
        return this;
    }

    /**
     * Valor total do frete da carga referenciada em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return valorFreteEmReal
     **/
    @JsonProperty("valorFreteEmReal")
    public BigDecimal getValorFreteEmReal() {
        return valorFreteEmReal;
    }

    public void setValorFreteEmReal(BigDecimal valorFreteEmReal) {
        this.valorFreteEmReal = valorFreteEmReal;
    }

    public DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_ valorFreteEmReal(BigDecimal valorFreteEmReal) {
        this.valorFreteEmReal = valorFreteEmReal;
        return this;
    }

    /**
     * Get dadosAfrmmTum
     *
     * @return dadosAfrmmTum
     **/
    @JsonProperty("dadosAfrmmTum")
    public DadosDeAFRMMETUMDaCargaReferenciada_ getDadosAfrmmTum() {
        return dadosAfrmmTum;
    }

    public void setDadosAfrmmTum(DadosDeAFRMMETUMDaCargaReferenciada_ dadosAfrmmTum) {
        this.dadosAfrmmTum = dadosAfrmmTum;
    }

    public DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_ dadosAfrmmTum(DadosDeAFRMMETUMDaCargaReferenciada_ dadosAfrmmTum) {
        this.dadosAfrmmTum = dadosAfrmmTum;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosDaDuimpRelacionadosAUmaCargaReferenciadaDaCargaComMltiplosConhecimentos_ {\n" +
                "    tipoIdentificacaoCarga: " + toIndentedString(tipoIdentificacaoCarga) + "\n" +
                "    identificacaoCarga: " + toIndentedString(identificacaoCarga) + "\n" +
                "    moedaFrete: " + toIndentedString(moedaFrete) + "\n" +
                "    valorFreteMoedaUtilizada: " + toIndentedString(valorFreteMoedaUtilizada) + "\n" +
                "    valorFreteEmReal: " + toIndentedString(valorFreteEmReal) + "\n" +
                "    dadosAfrmmTum: " + toIndentedString(dadosAfrmmTum) + "\n" +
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
