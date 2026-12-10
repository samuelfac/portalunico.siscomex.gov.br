package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AtributosDiDeclaracaoVinculadaCover", propOrder =
        {"itemProdutoDI", "freteInternacional", "seguroInternacional", "fundamentoLegal", "tipoCoberturaCambial", "recintoArmazenamento", "identificacaoImportador", "itemNcmAssociada", "quantidadeUME", "valorAfrmm", "valorTum"
        })

@XmlRootElement(name = "AtributosDiDeclaracaoVinculadaCover")
public class AtributosDiDeclaracaoVinculadaCover {

    @XmlElement(name = "itemProdutoDI", required = true)
    @ApiModelProperty(example = "1", required = true, value = "Item/Produto da Adição da DI")
    /**
     * Item/Produto da Adição da DI
     **/
    private Integer itemProdutoDI = null;

    @XmlElement(name = "freteInternacional", required = true)
    @ApiModelProperty(example = "1234567890123456", required = true, value = "Valor do frete internacional DI em reais<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor do frete internacional DI em reais<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double freteInternacional = null;

    @XmlElement(name = "seguroInternacional", required = true)
    @ApiModelProperty(example = "1234567890123456", required = true, value = "Valor do seguro internacional DI em reais<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.")
    /**
     * Valor do seguro internacional DI em reais<br>Tamanho: 16,7<br>Formato: Decimal, com até 7 casas decimais separadas por ponto.
     **/
    private Double seguroInternacional = null;

    @XmlElement(name = "fundamentoLegal", required = true)
    @ApiModelProperty(example = "1001", required = true, value = "Código do fundamento legal do regime tributário de importação utilizado na declaração.<br>Dominio: Fundamentos legais existentes no sistema Tratamento Tributário.")
    /**
     * Código do fundamento legal do regime tributário de importação utilizado na declaração.<br>Dominio: Fundamentos legais existentes no sistema Tratamento Tributário.
     **/
    private Integer fundamentoLegal = null;


    @XmlType(name = "TipoCoberturaCambialEnum")
    @XmlEnum(String.class)
    public enum TipoCoberturaCambialEnum {

        @XmlEnumValue("ATE_180_DIAS")
        @JsonProperty("ATE_180_DIAS")
        ATE_180_DIAS("ATE_180_DIAS"),

        @XmlEnumValue("DE_180_ATE_360")
        @JsonProperty("DE_180_ATE_360")
        DE_180_ATE_360("DE_180_ATE_360"),

        @XmlEnumValue("ACIMA_360")
        @JsonProperty("ACIMA_360")
        ACIMA_360("ACIMA_360"),

        @XmlEnumValue("SEM_COBERTURA")
        @JsonProperty("SEM_COBERTURA")
        SEM_COBERTURA("SEM_COBERTURA");


        private final String value;

        TipoCoberturaCambialEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoCoberturaCambialEnum fromValue(String v) {
            for (TipoCoberturaCambialEnum b : TipoCoberturaCambialEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoCoberturaCambialEnum");
        }
    }

    @XmlElement(name = "tipoCoberturaCambial", required = true)
    @ApiModelProperty(example = "ATE_180_DIAS", required = true, value = "Código da cobertura cambial.<br>Domínio:")
    /**
     * Código da cobertura cambial.<br>Domínio:
     **/
    private TipoCoberturaCambialEnum tipoCoberturaCambial = null;

    @XmlElement(name = "recintoArmazenamento", required = true)
    @ApiModelProperty(required = true, value = "Código de recinto de armazenamento<br> - Tamanho: 7")
    /**
     * Código de recinto de armazenamento<br> - Tamanho: 7
     **/
    private Integer recintoArmazenamento = null;

    @XmlElement(name = "identificacaoImportador", required = true)
    @ApiModelProperty(example = "00055555000130", required = true, value = "<br>Número do Importador: <br>Caso seja CNPJ: <br>Tamanho: 14<br>Formato: 'AAAAAAAAAAAANN'<br>Caso seja CPF: <br>Tamanho: 11<br>Formato: 'NNNNNNNNNNN'")
    /**
     * <br>Número do Importador: <br>Caso seja CNPJ: <br>Tamanho: 14<br>Formato: 'AAAAAAAAAAAANN'<br>Caso seja CPF: <br>Tamanho: 11<br>Formato: 'NNNNNNNNNNN'
     **/
    private String identificacaoImportador = null;

    @XmlElement(name = "itemNcmAssociada", required = true)
    @ApiModelProperty(example = "01012100", required = true, value = "Código da NCM da DI vinculada ou da equivalente vigente na data de registro da Duimp atual.<br>Tamanho: 8<br>Formato: 'NNNNNNNN'")
    /**
     * Código da NCM da DI vinculada ou da equivalente vigente na data de registro da Duimp atual.<br>Tamanho: 8<br>Formato: 'NNNNNNNN'
     **/
    private String itemNcmAssociada = null;

    @XmlElement(name = "quantidadeUME", required = true)
    @ApiModelProperty(example = "1234567890123456", required = true, value = "Quantidade da mercadoria na unidade de medida estatística associada à NCM do produto.<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.")
    /**
     * Quantidade da mercadoria na unidade de medida estatística associada à NCM do produto.<br>Tamanho: 16,5<br>Formato: Decimal, com até 5 casas decimais separadas por ponto.
     **/
    private Double quantidadeUME = null;

    @XmlElement(name = "valorAfrmm", required = true)
    @ApiModelProperty(example = "1234567890123456", required = true, value = "Valor rateado do AFRMM em real proporcional a UME do item da Duimp.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    /**
     * Valor rateado do AFRMM em real proporcional a UME do item da Duimp.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private Double valorAfrmm = null;

    @XmlElement(name = "valorTum", required = true)
    @ApiModelProperty(example = "1234567890123456", required = true, value = "Valor rateado da TUM em real proporcional a UME do item da Duimp.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.")
    /**
     * Valor rateado da TUM em real proporcional a UME do item da Duimp.<br>Tamanho: 13,2<br>Formato: Decimal, com até 2 casas decimais separadas por ponto.
     **/
    private Double valorTum = null;

    /**
     * Item/Produto da Adição da DI
     *
     * @return itemProdutoDI
     **/
    @JsonProperty("itemProdutoDI")
    @NotNull
    public Integer getItemProdutoDI() {
        return itemProdutoDI;
    }

    public void setItemProdutoDI(Integer itemProdutoDI) {
        this.itemProdutoDI = itemProdutoDI;
    }

    public AtributosDiDeclaracaoVinculadaCover itemProdutoDI(Integer itemProdutoDI) {
        this.itemProdutoDI = itemProdutoDI;
        return this;
    }

    /**
     * Valor do frete internacional DI em reais&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return freteInternacional
     **/
    @JsonProperty("freteInternacional")
    @NotNull
    public Double getFreteInternacional() {
        return freteInternacional;
    }

    public void setFreteInternacional(Double freteInternacional) {
        this.freteInternacional = freteInternacional;
    }

    public AtributosDiDeclaracaoVinculadaCover freteInternacional(Double freteInternacional) {
        this.freteInternacional = freteInternacional;
        return this;
    }

    /**
     * Valor do seguro internacional DI em reais&lt;br&gt;Tamanho: 16,7&lt;br&gt;Formato: Decimal, com até 7 casas decimais separadas por ponto.
     *
     * @return seguroInternacional
     **/
    @JsonProperty("seguroInternacional")
    @NotNull
    public Double getSeguroInternacional() {
        return seguroInternacional;
    }

    public void setSeguroInternacional(Double seguroInternacional) {
        this.seguroInternacional = seguroInternacional;
    }

    public AtributosDiDeclaracaoVinculadaCover seguroInternacional(Double seguroInternacional) {
        this.seguroInternacional = seguroInternacional;
        return this;
    }

    /**
     * Código do fundamento legal do regime tributário de importação utilizado na declaração.&lt;br&gt;Dominio: Fundamentos legais existentes no sistema Tratamento Tributário.
     *
     * @return fundamentoLegal
     **/
    @JsonProperty("fundamentoLegal")
    @NotNull
    public Integer getFundamentoLegal() {
        return fundamentoLegal;
    }

    public void setFundamentoLegal(Integer fundamentoLegal) {
        this.fundamentoLegal = fundamentoLegal;
    }

    public AtributosDiDeclaracaoVinculadaCover fundamentoLegal(Integer fundamentoLegal) {
        this.fundamentoLegal = fundamentoLegal;
        return this;
    }

    /**
     * Código da cobertura cambial.&lt;br&gt;Domínio:
     *
     * @return tipoCoberturaCambial
     **/
    @JsonProperty("tipoCoberturaCambial")
    @NotNull
    public String getTipoCoberturaCambial() {
        if (tipoCoberturaCambial == null) {
            return null;
        }
        return tipoCoberturaCambial.value();
    }

    public void setTipoCoberturaCambial(TipoCoberturaCambialEnum tipoCoberturaCambial) {
        this.tipoCoberturaCambial = tipoCoberturaCambial;
    }

    public AtributosDiDeclaracaoVinculadaCover tipoCoberturaCambial(TipoCoberturaCambialEnum tipoCoberturaCambial) {
        this.tipoCoberturaCambial = tipoCoberturaCambial;
        return this;
    }

    /**
     * Código de recinto de armazenamento&lt;br&gt; - Tamanho: 7
     *
     * @return recintoArmazenamento
     **/
    @JsonProperty("recintoArmazenamento")
    @NotNull
    public Integer getRecintoArmazenamento() {
        return recintoArmazenamento;
    }

    public void setRecintoArmazenamento(Integer recintoArmazenamento) {
        this.recintoArmazenamento = recintoArmazenamento;
    }

    public AtributosDiDeclaracaoVinculadaCover recintoArmazenamento(Integer recintoArmazenamento) {
        this.recintoArmazenamento = recintoArmazenamento;
        return this;
    }

    /**
     * &lt;br&gt;Número do Importador: &lt;br&gt;Caso seja CNPJ: &lt;br&gt;Tamanho: 14&lt;br&gt;Formato: &#39;AAAAAAAAAAAANN&#39;&lt;br&gt;Caso seja CPF: &lt;br&gt;Tamanho: 11&lt;br&gt;Formato: &#39;NNNNNNNNNNN&#39;
     *
     * @return identificacaoImportador
     **/
    @JsonProperty("identificacaoImportador")
    @NotNull
    public String getIdentificacaoImportador() {
        return identificacaoImportador;
    }

    public void setIdentificacaoImportador(String identificacaoImportador) {
        this.identificacaoImportador = identificacaoImportador;
    }

    public AtributosDiDeclaracaoVinculadaCover identificacaoImportador(String identificacaoImportador) {
        this.identificacaoImportador = identificacaoImportador;
        return this;
    }

    /**
     * Código da NCM da DI vinculada ou da equivalente vigente na data de registro da Duimp atual.&lt;br&gt;Tamanho: 8&lt;br&gt;Formato: &#39;NNNNNNNN&#39;
     *
     * @return itemNcmAssociada
     **/
    @JsonProperty("itemNcmAssociada")
    @NotNull
    public String getItemNcmAssociada() {
        return itemNcmAssociada;
    }

    public void setItemNcmAssociada(String itemNcmAssociada) {
        this.itemNcmAssociada = itemNcmAssociada;
    }

    public AtributosDiDeclaracaoVinculadaCover itemNcmAssociada(String itemNcmAssociada) {
        this.itemNcmAssociada = itemNcmAssociada;
        return this;
    }

    /**
     * Quantidade da mercadoria na unidade de medida estatística associada à NCM do produto.&lt;br&gt;Tamanho: 16,5&lt;br&gt;Formato: Decimal, com até 5 casas decimais separadas por ponto.
     *
     * @return quantidadeUME
     **/
    @JsonProperty("quantidadeUME")
    @NotNull
    public Double getQuantidadeUME() {
        return quantidadeUME;
    }

    public void setQuantidadeUME(Double quantidadeUME) {
        this.quantidadeUME = quantidadeUME;
    }

    public AtributosDiDeclaracaoVinculadaCover quantidadeUME(Double quantidadeUME) {
        this.quantidadeUME = quantidadeUME;
        return this;
    }

    /**
     * Valor rateado do AFRMM em real proporcional a UME do item da Duimp.&lt;br&gt;Tamanho: 13,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorAfrmm
     **/
    @JsonProperty("valorAfrmm")
    @NotNull
    public Double getValorAfrmm() {
        return valorAfrmm;
    }

    public void setValorAfrmm(Double valorAfrmm) {
        this.valorAfrmm = valorAfrmm;
    }

    public AtributosDiDeclaracaoVinculadaCover valorAfrmm(Double valorAfrmm) {
        this.valorAfrmm = valorAfrmm;
        return this;
    }

    /**
     * Valor rateado da TUM em real proporcional a UME do item da Duimp.&lt;br&gt;Tamanho: 13,2&lt;br&gt;Formato: Decimal, com até 2 casas decimais separadas por ponto.
     *
     * @return valorTum
     **/
    @JsonProperty("valorTum")
    @NotNull
    public Double getValorTum() {
        return valorTum;
    }

    public void setValorTum(Double valorTum) {
        this.valorTum = valorTum;
    }

    public AtributosDiDeclaracaoVinculadaCover valorTum(Double valorTum) {
        this.valorTum = valorTum;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class AtributosDiDeclaracaoVinculadaCover {\n" +
                "    itemProdutoDI: " + toIndentedString(itemProdutoDI) + "\n" +
                "    freteInternacional: " + toIndentedString(freteInternacional) + "\n" +
                "    seguroInternacional: " + toIndentedString(seguroInternacional) + "\n" +
                "    fundamentoLegal: " + toIndentedString(fundamentoLegal) + "\n" +
                "    tipoCoberturaCambial: " + toIndentedString(tipoCoberturaCambial) + "\n" +
                "    recintoArmazenamento: " + toIndentedString(recintoArmazenamento) + "\n" +
                "    identificacaoImportador: " + toIndentedString(identificacaoImportador) + "\n" +
                "    itemNcmAssociada: " + toIndentedString(itemNcmAssociada) + "\n" +
                "    quantidadeUME: " + toIndentedString(quantidadeUME) + "\n" +
                "    valorAfrmm: " + toIndentedString(valorAfrmm) + "\n" +
                "    valorTum: " + toIndentedString(valorTum) + "\n" +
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
