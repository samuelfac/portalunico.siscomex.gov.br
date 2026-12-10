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
@XmlType(name = "EquipeTrabalhoCover", propOrder =
        {"siglaOrgao", "codigo", "descricao"
        })

@XmlRootElement(name = "EquipeTrabalhoCover")
public class EquipeTrabalhoCover {


    @XmlType(name = "SiglaOrgaoEnum")
    @XmlEnum(String.class)
    public enum SiglaOrgaoEnum {

        @XmlEnumValue("RFB")
        @JsonProperty("RFB")
        RFB("RFB"),

        @XmlEnumValue("MAPA")
        @JsonProperty("MAPA")
        MAPA("MAPA"),

        @XmlEnumValue("ANVISA")
        @JsonProperty("ANVISA")
        ANVISA("ANVISA"),

        @XmlEnumValue("DFPC")
        @JsonProperty("DFPC")
        DFPC("DFPC"),

        @XmlEnumValue("IBAMA")
        @JsonProperty("IBAMA")
        IBAMA("IBAMA");


        private final String value;

        SiglaOrgaoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static SiglaOrgaoEnum fromValue(String v) {
            for (SiglaOrgaoEnum b : SiglaOrgaoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to SiglaOrgaoEnum");
        }
    }

    @XmlElement(name = "siglaOrgao")
    @ApiModelProperty(example = "RFB", value = "Sigla do órgão da administração pública.<br>Tamanho mínimo: 1<br>Tamanho máximo: 30")
    /**
     * Sigla do órgão da administração pública.<br>Tamanho mínimo: 1<br>Tamanho máximo: 30
     **/
    private SiglaOrgaoEnum siglaOrgao = null;

    @XmlElement(name = "codigo")
    @ApiModelProperty(example = "07106001", value = "Código da equipe de trabalho associado ao órgão.<br>Tamanho: 10")
    /**
     * Código da equipe de trabalho associado ao órgão.<br>Tamanho: 10
     **/
    private String codigo = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(example = "Conferência de importação do Porto do Rio", value = "Descrição da equipe de trabalho associado ao órgão.<br>Tamanho: 60")
    /**
     * Descrição da equipe de trabalho associado ao órgão.<br>Tamanho: 60
     **/
    private String descricao = null;

    /**
     * Sigla do órgão da administração pública.&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 30
     *
     * @return siglaOrgao
     **/
    @JsonProperty("siglaOrgao")
    public String getSiglaOrgao() {
        if (siglaOrgao == null) {
            return null;
        }
        return siglaOrgao.value();
    }

    public void setSiglaOrgao(SiglaOrgaoEnum siglaOrgao) {
        this.siglaOrgao = siglaOrgao;
    }

    public EquipeTrabalhoCover siglaOrgao(SiglaOrgaoEnum siglaOrgao) {
        this.siglaOrgao = siglaOrgao;
        return this;
    }

    /**
     * Código da equipe de trabalho associado ao órgão.&lt;br&gt;Tamanho: 10
     *
     * @return codigo
     **/
    @JsonProperty("codigo")
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public EquipeTrabalhoCover codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    /**
     * Descrição da equipe de trabalho associado ao órgão.&lt;br&gt;Tamanho: 60
     *
     * @return descricao
     **/
    @JsonProperty("descricao")
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public EquipeTrabalhoCover descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class EquipeTrabalhoCover {\n" +
                "    siglaOrgao: " + toIndentedString(siglaOrgao) + "\n" +
                "    codigo: " + toIndentedString(codigo) + "\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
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
