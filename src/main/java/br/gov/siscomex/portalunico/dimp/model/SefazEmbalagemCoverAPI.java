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

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SefazEmbalagemCoverAPI", propOrder =
        {"itemCarga", "numeroConteiner", "tipoItemCarga", "codigoTipoEmbalagem", "descricaoTipoEmbalagem", "quantidade", "pesoBruto", "indicadorMercadoriaPerigosa", "classePerigo", "indicadorEmbalagemMadeira", "caracteristicaEmbalagemMadeira"
        })

@XmlRootElement(name = "SefazEmbalagemCoverAPI")
/**
 * Dados de embalagem de um item da carga aquaviária
 **/
@ApiModel(description = "Dados de embalagem de um item da carga aquaviária")
public class SefazEmbalagemCoverAPI {

    @XmlElement(name = "itemCarga")
    @ApiModelProperty(example = "1", value = "Número do item da carga")
    /**
     * Número do item da carga
     **/
    private String itemCarga = null;

    @XmlElement(name = "numeroConteiner")
    @ApiModelProperty(example = "ABCU1234567", value = "Número do contêiner (quando o item da carga for contêiner)")
    /**
     * Número do contêiner (quando o item da carga for contêiner)
     **/
    private String numeroConteiner = null;

    @XmlElement(name = "tipoItemCarga")
    @ApiModelProperty(value = "")
    @Valid
    private TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio tipoItemCarga = null;

    @XmlElement(name = "codigoTipoEmbalagem")
    @ApiModelProperty(example = "45G1", value = "Código do tipo de contêiner, embalagem ou granel, conforme o tipo do item da carga")
    /**
     * Código do tipo de contêiner, embalagem ou granel, conforme o tipo do item da carga
     **/
    private String codigoTipoEmbalagem = null;

    @XmlElement(name = "descricaoTipoEmbalagem")
    @ApiModelProperty(example = "Contêiner 40 pés", value = "Descrição do tipo de contêiner, embalagem ou granel, conforme o tipo do item da carga")
    /**
     * Descrição do tipo de contêiner, embalagem ou granel, conforme o tipo do item da carga
     **/
    private String descricaoTipoEmbalagem = null;

    @XmlElement(name = "quantidade")
    @ApiModelProperty(example = "10", value = "Quantidade (carga solta)")
    /**
     * Quantidade (carga solta)
     **/
    private Integer quantidade = null;

    @XmlElement(name = "pesoBruto")
    @ApiModelProperty(example = "1500.25", value = "Peso bruto do item da carga (kg)")
    @Valid
    /**
     * Peso bruto do item da carga (kg)
     **/
    private BigDecimal pesoBruto = null;


    @XmlType(name = "IndicadorMercadoriaPerigosaEnum")
    @XmlEnum(String.class)
    public enum IndicadorMercadoriaPerigosaEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


        private final String value;

        IndicadorMercadoriaPerigosaEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorMercadoriaPerigosaEnum fromValue(String v) {
            for (IndicadorMercadoriaPerigosaEnum b : IndicadorMercadoriaPerigosaEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorMercadoriaPerigosaEnum");
        }
    }

    @XmlElement(name = "indicadorMercadoriaPerigosa")
    @ApiModelProperty(example = "N", value = "Indicador de mercadoria perigosa.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de mercadoria perigosa.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorMercadoriaPerigosaEnum indicadorMercadoriaPerigosa = null;

    @XmlElement(name = "classePerigo")
    @ApiModelProperty(example = "3", value = "Classe de perigo da mercadoria")
    /**
     * Classe de perigo da mercadoria
     **/
    private String classePerigo = null;


    @XmlType(name = "IndicadorEmbalagemMadeiraEnum")
    @XmlEnum(String.class)
    public enum IndicadorEmbalagemMadeiraEnum {

        @XmlEnumValue("S")
        @JsonProperty("S")
        S("S"),

        @XmlEnumValue("N")
        @JsonProperty("N")
        N("N");


        private final String value;

        IndicadorEmbalagemMadeiraEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static IndicadorEmbalagemMadeiraEnum fromValue(String v) {
            for (IndicadorEmbalagemMadeiraEnum b : IndicadorEmbalagemMadeiraEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to IndicadorEmbalagemMadeiraEnum");
        }
    }

    @XmlElement(name = "indicadorEmbalagemMadeira")
    @ApiModelProperty(example = "N", value = "Indicador de utilização de embalagem de madeira.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indicador de utilização de embalagem de madeira.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private IndicadorEmbalagemMadeiraEnum indicadorEmbalagemMadeira = null;

    @XmlElement(name = "caracteristicaEmbalagemMadeira")
    @ApiModelProperty(example = "Tratada e certificada", value = "Característica da embalagem de madeira")
    /**
     * Característica da embalagem de madeira
     **/
    private String caracteristicaEmbalagemMadeira = null;

    /**
     * Número do item da carga
     *
     * @return itemCarga
     **/
    @JsonProperty("itemCarga")
    public String getItemCarga() {
        return itemCarga;
    }

    public void setItemCarga(String itemCarga) {
        this.itemCarga = itemCarga;
    }

    public SefazEmbalagemCoverAPI itemCarga(String itemCarga) {
        this.itemCarga = itemCarga;
        return this;
    }

    /**
     * Número do contêiner (quando o item da carga for contêiner)
     *
     * @return numeroConteiner
     **/
    @JsonProperty("numeroConteiner")
    public String getNumeroConteiner() {
        return numeroConteiner;
    }

    public void setNumeroConteiner(String numeroConteiner) {
        this.numeroConteiner = numeroConteiner;
    }

    public SefazEmbalagemCoverAPI numeroConteiner(String numeroConteiner) {
        this.numeroConteiner = numeroConteiner;
        return this;
    }

    /**
     * Get tipoItemCarga
     *
     * @return tipoItemCarga
     **/
    @JsonProperty("tipoItemCarga")
    public TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio getTipoItemCarga() {
        return tipoItemCarga;
    }

    public void setTipoItemCarga(TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio tipoItemCarga) {
        this.tipoItemCarga = tipoItemCarga;
    }

    public SefazEmbalagemCoverAPI tipoItemCarga(TipoDoItemDaCargaObjetoCompostoPelosAtributosCdigoEDescrio tipoItemCarga) {
        this.tipoItemCarga = tipoItemCarga;
        return this;
    }

    /**
     * Código do tipo de contêiner, embalagem ou granel, conforme o tipo do item da carga
     *
     * @return codigoTipoEmbalagem
     **/
    @JsonProperty("codigoTipoEmbalagem")
    public String getCodigoTipoEmbalagem() {
        return codigoTipoEmbalagem;
    }

    public void setCodigoTipoEmbalagem(String codigoTipoEmbalagem) {
        this.codigoTipoEmbalagem = codigoTipoEmbalagem;
    }

    public SefazEmbalagemCoverAPI codigoTipoEmbalagem(String codigoTipoEmbalagem) {
        this.codigoTipoEmbalagem = codigoTipoEmbalagem;
        return this;
    }

    /**
     * Descrição do tipo de contêiner, embalagem ou granel, conforme o tipo do item da carga
     *
     * @return descricaoTipoEmbalagem
     **/
    @JsonProperty("descricaoTipoEmbalagem")
    public String getDescricaoTipoEmbalagem() {
        return descricaoTipoEmbalagem;
    }

    public void setDescricaoTipoEmbalagem(String descricaoTipoEmbalagem) {
        this.descricaoTipoEmbalagem = descricaoTipoEmbalagem;
    }

    public SefazEmbalagemCoverAPI descricaoTipoEmbalagem(String descricaoTipoEmbalagem) {
        this.descricaoTipoEmbalagem = descricaoTipoEmbalagem;
        return this;
    }

    /**
     * Quantidade (carga solta)
     *
     * @return quantidade
     **/
    @JsonProperty("quantidade")
    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public SefazEmbalagemCoverAPI quantidade(Integer quantidade) {
        this.quantidade = quantidade;
        return this;
    }

    /**
     * Peso bruto do item da carga (kg)
     *
     * @return pesoBruto
     **/
    @JsonProperty("pesoBruto")
    public BigDecimal getPesoBruto() {
        return pesoBruto;
    }

    public void setPesoBruto(BigDecimal pesoBruto) {
        this.pesoBruto = pesoBruto;
    }

    public SefazEmbalagemCoverAPI pesoBruto(BigDecimal pesoBruto) {
        this.pesoBruto = pesoBruto;
        return this;
    }

    /**
     * Indicador de mercadoria perigosa.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorMercadoriaPerigosa
     **/
    @JsonProperty("indicadorMercadoriaPerigosa")
    public String getIndicadorMercadoriaPerigosa() {
        if (indicadorMercadoriaPerigosa == null) {
            return null;
        }
        return indicadorMercadoriaPerigosa.value();
    }

    public void setIndicadorMercadoriaPerigosa(IndicadorMercadoriaPerigosaEnum indicadorMercadoriaPerigosa) {
        this.indicadorMercadoriaPerigosa = indicadorMercadoriaPerigosa;
    }

    public SefazEmbalagemCoverAPI indicadorMercadoriaPerigosa(IndicadorMercadoriaPerigosaEnum indicadorMercadoriaPerigosa) {
        this.indicadorMercadoriaPerigosa = indicadorMercadoriaPerigosa;
        return this;
    }

    /**
     * Classe de perigo da mercadoria
     *
     * @return classePerigo
     **/
    @JsonProperty("classePerigo")
    public String getClassePerigo() {
        return classePerigo;
    }

    public void setClassePerigo(String classePerigo) {
        this.classePerigo = classePerigo;
    }

    public SefazEmbalagemCoverAPI classePerigo(String classePerigo) {
        this.classePerigo = classePerigo;
        return this;
    }

    /**
     * Indicador de utilização de embalagem de madeira.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorEmbalagemMadeira
     **/
    @JsonProperty("indicadorEmbalagemMadeira")
    public String getIndicadorEmbalagemMadeira() {
        if (indicadorEmbalagemMadeira == null) {
            return null;
        }
        return indicadorEmbalagemMadeira.value();
    }

    public void setIndicadorEmbalagemMadeira(IndicadorEmbalagemMadeiraEnum indicadorEmbalagemMadeira) {
        this.indicadorEmbalagemMadeira = indicadorEmbalagemMadeira;
    }

    public SefazEmbalagemCoverAPI indicadorEmbalagemMadeira(IndicadorEmbalagemMadeiraEnum indicadorEmbalagemMadeira) {
        this.indicadorEmbalagemMadeira = indicadorEmbalagemMadeira;
        return this;
    }

    /**
     * Característica da embalagem de madeira
     *
     * @return caracteristicaEmbalagemMadeira
     **/
    @JsonProperty("caracteristicaEmbalagemMadeira")
    public String getCaracteristicaEmbalagemMadeira() {
        return caracteristicaEmbalagemMadeira;
    }

    public void setCaracteristicaEmbalagemMadeira(String caracteristicaEmbalagemMadeira) {
        this.caracteristicaEmbalagemMadeira = caracteristicaEmbalagemMadeira;
    }

    public SefazEmbalagemCoverAPI caracteristicaEmbalagemMadeira(String caracteristicaEmbalagemMadeira) {
        this.caracteristicaEmbalagemMadeira = caracteristicaEmbalagemMadeira;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazEmbalagemCoverAPI {\n" +
                "    itemCarga: " + toIndentedString(itemCarga) + "\n" +
                "    numeroConteiner: " + toIndentedString(numeroConteiner) + "\n" +
                "    tipoItemCarga: " + toIndentedString(tipoItemCarga) + "\n" +
                "    codigoTipoEmbalagem: " + toIndentedString(codigoTipoEmbalagem) + "\n" +
                "    descricaoTipoEmbalagem: " + toIndentedString(descricaoTipoEmbalagem) + "\n" +
                "    quantidade: " + toIndentedString(quantidade) + "\n" +
                "    pesoBruto: " + toIndentedString(pesoBruto) + "\n" +
                "    indicadorMercadoriaPerigosa: " + toIndentedString(indicadorMercadoriaPerigosa) + "\n" +
                "    classePerigo: " + toIndentedString(classePerigo) + "\n" +
                "    indicadorEmbalagemMadeira: " + toIndentedString(indicadorEmbalagemMadeira) + "\n" +
                "    caracteristicaEmbalagemMadeira: " + toIndentedString(caracteristicaEmbalagemMadeira) + "\n" +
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
