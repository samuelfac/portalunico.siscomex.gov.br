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

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MultiplosConhecimentosCargaReferenciadaConsultaCover", propOrder =
        {"tipoIdentificacaoCarga", "identificacaoCarga", "freteTotalMoeda", "freteTotalValor", "freteValorReal", "dadosAfrmmTum"
        })

@XmlRootElement(name = "MultiplosConhecimentosCargaReferenciadaConsultaCover")
public class MultiplosConhecimentosCargaReferenciadaConsultaCover {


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
    @ApiModelProperty(example = "CE", value = "Descreve se a identificação da carga é do tipo CE ou RUC")
    /**
     * Descreve se a identificação da carga é do tipo CE ou RUC
     **/
    private TipoIdentificacaoCargaEnum tipoIdentificacaoCarga = null;

    @XmlElement(name = "identificacaoCarga")
    @ApiModelProperty(value = "Número de Identificação da Carga.<br>Quando tipo de identificação da carga for CE: <br> - Tamanho: 15 <br> - Formato: NNNNNNNNNNNNNNN<br>Quando tipo de identificação da carga for RUC: <br> - Tamanho mínimo: 1<br> - Tamanho máximo: 32<br>Origem: Sistema Siscomex Carga - https://www4.receita.fazenda.gov.br/g33159/jsp/logon.jsp?ind=11<br><br>Origem: Portal Único Siscomex - Sistema CCT Importação - https://portalunico.siscomex.gov.br/<br>Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo")
    /**
     * Número de Identificação da Carga.<br>Quando tipo de identificação da carga for CE: <br> - Tamanho: 15 <br> - Formato: NNNNNNNNNNNNNNN<br>Quando tipo de identificação da carga for RUC: <br> - Tamanho mínimo: 1<br> - Tamanho máximo: 32<br>Origem: Sistema Siscomex Carga - https://www4.receita.fazenda.gov.br/g33159/jsp/logon.jsp?ind=11<br><br>Origem: Portal Único Siscomex - Sistema CCT Importação - https://portalunico.siscomex.gov.br/<br>Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
     **/
    private String identificacaoCarga = null;

    @XmlElement(name = "freteTotalMoeda")
    @ApiModelProperty(example = "USD", value = "Código da moeda frete da carga referenciada (ISO-4217).<br>Tamanho: 3<br>Formato: 'AAA'")
    /**
     * Código da moeda frete da carga referenciada (ISO-4217).<br>Tamanho: 3<br>Formato: 'AAA'
     **/
    private String freteTotalMoeda = null;

    @XmlElement(name = "freteTotalValor")
    @ApiModelProperty(example = "1234567890123456", value = "Valor do frete total da carga referenciada.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor do frete total da carga referenciada.<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double freteTotalValor = null;

    @XmlElement(name = "freteValorReal")
    @ApiModelProperty(example = "1234567890123456", value = "Valor do frete total em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor do frete total em R$ (Reais).<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double freteValorReal = null;

    @XmlElement(name = "dadosAfrmmTum")
    @ApiModelProperty(value = "")
    @Valid
    private DadosAfrmmTumCover dadosAfrmmTum = null;

    /**
     * Descreve se a identificação da carga é do tipo CE ou RUC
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

    public MultiplosConhecimentosCargaReferenciadaConsultaCover tipoIdentificacaoCarga(TipoIdentificacaoCargaEnum tipoIdentificacaoCarga) {
        this.tipoIdentificacaoCarga = tipoIdentificacaoCarga;
        return this;
    }

    /**
     * Número de Identificação da Carga.&lt;br&gt;Quando tipo de identificação da carga for CE: &lt;br&gt; - Tamanho: 15 &lt;br&gt; - Formato: NNNNNNNNNNNNNNN&lt;br&gt;Quando tipo de identificação da carga for RUC: &lt;br&gt; - Tamanho mínimo: 1&lt;br&gt; - Tamanho máximo: 32&lt;br&gt;Origem: Sistema Siscomex Carga - https://www4.receita.fazenda.gov.br/g33159/jsp/logon.jsp?ind&#x3D;11&lt;br&gt;&lt;br&gt;Origem: Portal Único Siscomex - Sistema CCT Importação - https://portalunico.siscomex.gov.br/&lt;br&gt;Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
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

    public MultiplosConhecimentosCargaReferenciadaConsultaCover identificacaoCarga(String identificacaoCarga) {
        this.identificacaoCarga = identificacaoCarga;
        return this;
    }

    /**
     * Código da moeda frete da carga referenciada (ISO-4217).&lt;br&gt;Tamanho: 3&lt;br&gt;Formato: &#39;AAA&#39;
     *
     * @return freteTotalMoeda
     **/
    @JsonProperty("freteTotalMoeda")
    public String getFreteTotalMoeda() {
        return freteTotalMoeda;
    }

    public void setFreteTotalMoeda(String freteTotalMoeda) {
        this.freteTotalMoeda = freteTotalMoeda;
    }

    public MultiplosConhecimentosCargaReferenciadaConsultaCover freteTotalMoeda(String freteTotalMoeda) {
        this.freteTotalMoeda = freteTotalMoeda;
        return this;
    }

    /**
     * Valor do frete total da carga referenciada.&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return freteTotalValor
     **/
    @JsonProperty("freteTotalValor")
    public Double getFreteTotalValor() {
        return freteTotalValor;
    }

    public void setFreteTotalValor(Double freteTotalValor) {
        this.freteTotalValor = freteTotalValor;
    }

    public MultiplosConhecimentosCargaReferenciadaConsultaCover freteTotalValor(Double freteTotalValor) {
        this.freteTotalValor = freteTotalValor;
        return this;
    }

    /**
     * Valor do frete total em R$ (Reais).&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return freteValorReal
     **/
    @JsonProperty("freteValorReal")
    public Double getFreteValorReal() {
        return freteValorReal;
    }

    public void setFreteValorReal(Double freteValorReal) {
        this.freteValorReal = freteValorReal;
    }

    public MultiplosConhecimentosCargaReferenciadaConsultaCover freteValorReal(Double freteValorReal) {
        this.freteValorReal = freteValorReal;
        return this;
    }

    /**
     * Get dadosAfrmmTum
     *
     * @return dadosAfrmmTum
     **/
    @JsonProperty("dadosAfrmmTum")
    public DadosAfrmmTumCover getDadosAfrmmTum() {
        return dadosAfrmmTum;
    }

    public void setDadosAfrmmTum(DadosAfrmmTumCover dadosAfrmmTum) {
        this.dadosAfrmmTum = dadosAfrmmTum;
    }

    public MultiplosConhecimentosCargaReferenciadaConsultaCover dadosAfrmmTum(DadosAfrmmTumCover dadosAfrmmTum) {
        this.dadosAfrmmTum = dadosAfrmmTum;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class MultiplosConhecimentosCargaReferenciadaConsultaCover {\n" +
                "    tipoIdentificacaoCarga: " + toIndentedString(tipoIdentificacaoCarga) + "\n" +
                "    identificacaoCarga: " + toIndentedString(identificacaoCarga) + "\n" +
                "    freteTotalMoeda: " + toIndentedString(freteTotalMoeda) + "\n" +
                "    freteTotalValor: " + toIndentedString(freteTotalValor) + "\n" +
                "    freteValorReal: " + toIndentedString(freteValorReal) + "\n" +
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
