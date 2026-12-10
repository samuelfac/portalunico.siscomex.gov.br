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
@XmlType(name = "CargaDuimpConsultaDepositarioCover", propOrder =
        {"tipoIdentificacaoCarga", "identificacao", "pesoLiquidoTotal", "valorTotalMercadoriaLocalEmbarque", "seguro", "frete", "motivoSituacaoEspecial"
        })

@XmlRootElement(name = "CargaDuimpConsultaDepositarioCover")
public class CargaDuimpConsultaDepositarioCover {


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

    @XmlElement(name = "identificacao")
    @ApiModelProperty(value = "Número de Identificação da Carga.<br>Quando tipo de identificação da carga for CE: <br> - Tamanho: 15 <br> - Formato: NNNNNNNNNNNNNNN<br>Quando tipo de identificação da carga for RUC: <br> - Tamanho mínimo: 1<br> - Tamanho máximo: 32<br>Origem: Sistema Siscomex Carga - https://www4.receita.fazenda.gov.br/g33159/jsp/logon.jsp?ind=11<br><br>Origem: Portal Único Siscomex - Sistema CCT Importação - https://portalunico.siscomex.gov.br/<br>Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo")
    /**
     * Número de Identificação da Carga.<br>Quando tipo de identificação da carga for CE: <br> - Tamanho: 15 <br> - Formato: NNNNNNNNNNNNNNN<br>Quando tipo de identificação da carga for RUC: <br> - Tamanho mínimo: 1<br> - Tamanho máximo: 32<br>Origem: Sistema Siscomex Carga - https://www4.receita.fazenda.gov.br/g33159/jsp/logon.jsp?ind=11<br><br>Origem: Portal Único Siscomex - Sistema CCT Importação - https://portalunico.siscomex.gov.br/<br>Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
     **/
    private String identificacao = null;

    @XmlElement(name = "pesoLiquidoTotal")
    @ApiModelProperty(value = "Peso líquido Total")
    @Valid
    /**
     * Peso líquido Total
     **/
    private BigDecimal pesoLiquidoTotal = null;

    @XmlElement(name = "valorTotalMercadoriaLocalEmbarque")
    @ApiModelProperty(value = "")
    @Valid
    private ValorTotalMercadoriaLocalEmbarqueDepositarioCover valorTotalMercadoriaLocalEmbarque = null;

    @XmlElement(name = "seguro")
    @ApiModelProperty(value = "")
    @Valid
    private CargaDuimpSeguroConsultaDepositarioCover seguro = null;

    @XmlElement(name = "frete")
    @ApiModelProperty(value = "")
    @Valid
    private CargaDuimpFreteConsultaDepositarioCover frete = null;

    @XmlElement(name = "motivoSituacaoEspecial")
    @ApiModelProperty(value = "")
    @Valid
    private CargaDuimpMotivoSituacaoEspecialCover motivoSituacaoEspecial = null;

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

    public CargaDuimpConsultaDepositarioCover tipoIdentificacaoCarga(TipoIdentificacaoCargaEnum tipoIdentificacaoCarga) {
        this.tipoIdentificacaoCarga = tipoIdentificacaoCarga;
        return this;
    }

    /**
     * Número de Identificação da Carga.&lt;br&gt;Quando tipo de identificação da carga for CE: &lt;br&gt; - Tamanho: 15 &lt;br&gt; - Formato: NNNNNNNNNNNNNNN&lt;br&gt;Quando tipo de identificação da carga for RUC: &lt;br&gt; - Tamanho mínimo: 1&lt;br&gt; - Tamanho máximo: 32&lt;br&gt;Origem: Sistema Siscomex Carga - https://www4.receita.fazenda.gov.br/g33159/jsp/logon.jsp?ind&#x3D;11&lt;br&gt;&lt;br&gt;Origem: Portal Único Siscomex - Sistema CCT Importação - https://portalunico.siscomex.gov.br/&lt;br&gt;Para Duimp COM situação especial de despacho (atributo carga.motivoSituacaoEspecial.codigo preenchido), este atributo será retornado nulo
     *
     * @return identificacao
     **/
    @JsonProperty("identificacao")
    public String getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(String identificacao) {
        this.identificacao = identificacao;
    }

    public CargaDuimpConsultaDepositarioCover identificacao(String identificacao) {
        this.identificacao = identificacao;
        return this;
    }

    /**
     * Peso líquido Total
     *
     * @return pesoLiquidoTotal
     **/
    @JsonProperty("pesoLiquidoTotal")
    public BigDecimal getPesoLiquidoTotal() {
        return pesoLiquidoTotal;
    }

    public void setPesoLiquidoTotal(BigDecimal pesoLiquidoTotal) {
        this.pesoLiquidoTotal = pesoLiquidoTotal;
    }

    public CargaDuimpConsultaDepositarioCover pesoLiquidoTotal(BigDecimal pesoLiquidoTotal) {
        this.pesoLiquidoTotal = pesoLiquidoTotal;
        return this;
    }

    /**
     * Get valorTotalMercadoriaLocalEmbarque
     *
     * @return valorTotalMercadoriaLocalEmbarque
     **/
    @JsonProperty("valorTotalMercadoriaLocalEmbarque")
    public ValorTotalMercadoriaLocalEmbarqueDepositarioCover getValorTotalMercadoriaLocalEmbarque() {
        return valorTotalMercadoriaLocalEmbarque;
    }

    public void setValorTotalMercadoriaLocalEmbarque(ValorTotalMercadoriaLocalEmbarqueDepositarioCover valorTotalMercadoriaLocalEmbarque) {
        this.valorTotalMercadoriaLocalEmbarque = valorTotalMercadoriaLocalEmbarque;
    }

    public CargaDuimpConsultaDepositarioCover valorTotalMercadoriaLocalEmbarque(ValorTotalMercadoriaLocalEmbarqueDepositarioCover valorTotalMercadoriaLocalEmbarque) {
        this.valorTotalMercadoriaLocalEmbarque = valorTotalMercadoriaLocalEmbarque;
        return this;
    }

    /**
     * Get seguro
     *
     * @return seguro
     **/
    @JsonProperty("seguro")
    public CargaDuimpSeguroConsultaDepositarioCover getSeguro() {
        return seguro;
    }

    public void setSeguro(CargaDuimpSeguroConsultaDepositarioCover seguro) {
        this.seguro = seguro;
    }

    public CargaDuimpConsultaDepositarioCover seguro(CargaDuimpSeguroConsultaDepositarioCover seguro) {
        this.seguro = seguro;
        return this;
    }

    /**
     * Get frete
     *
     * @return frete
     **/
    @JsonProperty("frete")
    public CargaDuimpFreteConsultaDepositarioCover getFrete() {
        return frete;
    }

    public void setFrete(CargaDuimpFreteConsultaDepositarioCover frete) {
        this.frete = frete;
    }

    public CargaDuimpConsultaDepositarioCover frete(CargaDuimpFreteConsultaDepositarioCover frete) {
        this.frete = frete;
        return this;
    }

    /**
     * Get motivoSituacaoEspecial
     *
     * @return motivoSituacaoEspecial
     **/
    @JsonProperty("motivoSituacaoEspecial")
    public CargaDuimpMotivoSituacaoEspecialCover getMotivoSituacaoEspecial() {
        return motivoSituacaoEspecial;
    }

    public void setMotivoSituacaoEspecial(CargaDuimpMotivoSituacaoEspecialCover motivoSituacaoEspecial) {
        this.motivoSituacaoEspecial = motivoSituacaoEspecial;
    }

    public CargaDuimpConsultaDepositarioCover motivoSituacaoEspecial(CargaDuimpMotivoSituacaoEspecialCover motivoSituacaoEspecial) {
        this.motivoSituacaoEspecial = motivoSituacaoEspecial;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class CargaDuimpConsultaDepositarioCover {\n" +
                "    tipoIdentificacaoCarga: " + toIndentedString(tipoIdentificacaoCarga) + "\n" +
                "    identificacao: " + toIndentedString(identificacao) + "\n" +
                "    pesoLiquidoTotal: " + toIndentedString(pesoLiquidoTotal) + "\n" +
                "    valorTotalMercadoriaLocalEmbarque: " + toIndentedString(valorTotalMercadoriaLocalEmbarque) + "\n" +
                "    seguro: " + toIndentedString(seguro) + "\n" +
                "    frete: " + toIndentedString(frete) + "\n" +
                "    motivoSituacaoEspecial: " + toIndentedString(motivoSituacaoEspecial) + "\n" +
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
