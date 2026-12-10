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

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoDiagnosticoDTO", propOrder =
        {"tipo", "item", "mensagem", "sistemaOrigem"
        })

@XmlRootElement(name = "ResultadoDiagnosticoDTO")
/**
 * Item de diagnóstico da Declaração Única de Importação.
 **/
@ApiModel(description = "Item de diagnóstico da Declaração Única de Importação.")
public class ResultadoDiagnosticoDTO {


    @XmlType(name = "TipoEnum")
    @XmlEnum(String.class)
    public enum TipoEnum {

        @XmlEnumValue("MENSAGEM_ALERTA")
        @JsonProperty("MENSAGEM_ALERTA")
        MENSAGEM_ALERTA("MENSAGEM_ALERTA"),

        @XmlEnumValue("ERRO_NAO_IMPEDITIVO")
        @JsonProperty("ERRO_NAO_IMPEDITIVO")
        ERRO_NAO_IMPEDITIVO("ERRO_NAO_IMPEDITIVO"),

        @XmlEnumValue("ERRO_IMPEDITIVO")
        @JsonProperty("ERRO_IMPEDITIVO")
        ERRO_IMPEDITIVO("ERRO_IMPEDITIVO");


        private final String value;

        TipoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoEnum fromValue(String v) {
            for (TipoEnum b : TipoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoEnum");
        }
    }

    @XmlElement(name = "tipo")
    @ApiModelProperty(example = "ERRO_NAO_IMPEDITIVO", value = "Severidade do item de diagnóstico.<br>Domínio:")
    /**
     * Severidade do item de diagnóstico.<br>Domínio:
     **/
    private TipoEnum tipo = null;

    @XmlElement(name = "item")
    @ApiModelProperty(example = "1", value = "Número do item de diagnóstico.")
    /**
     * Número do item de diagnóstico.
     **/
    private Integer item = null;

    @XmlElement(name = "mensagem")
    @ApiModelProperty(value = "")
    @Valid
    private MensagemDTO mensagem = null;

    @XmlElement(name = "sistemaOrigem")
    @ApiModelProperty(example = "DIMP", value = "Sistema de origem do item de diagnóstico.")
    /**
     * Sistema de origem do item de diagnóstico.
     **/
    private String sistemaOrigem = null;

    /**
     * Severidade do item de diagnóstico.&lt;br&gt;Domínio:
     *
     * @return tipo
     **/
    @JsonProperty("tipo")
    public String getTipo() {
        if (tipo == null) {
            return null;
        }
        return tipo.value();
    }

    public void setTipo(TipoEnum tipo) {
        this.tipo = tipo;
    }

    public ResultadoDiagnosticoDTO tipo(TipoEnum tipo) {
        this.tipo = tipo;
        return this;
    }

    /**
     * Número do item de diagnóstico.
     *
     * @return item
     **/
    @JsonProperty("item")
    public Integer getItem() {
        return item;
    }

    public void setItem(Integer item) {
        this.item = item;
    }

    public ResultadoDiagnosticoDTO item(Integer item) {
        this.item = item;
        return this;
    }

    /**
     * Get mensagem
     *
     * @return mensagem
     **/
    @JsonProperty("mensagem")
    public MensagemDTO getMensagem() {
        return mensagem;
    }

    public void setMensagem(MensagemDTO mensagem) {
        this.mensagem = mensagem;
    }

    public ResultadoDiagnosticoDTO mensagem(MensagemDTO mensagem) {
        this.mensagem = mensagem;
        return this;
    }

    /**
     * Sistema de origem do item de diagnóstico.
     *
     * @return sistemaOrigem
     **/
    @JsonProperty("sistemaOrigem")
    public String getSistemaOrigem() {
        return sistemaOrigem;
    }

    public void setSistemaOrigem(String sistemaOrigem) {
        this.sistemaOrigem = sistemaOrigem;
    }

    public ResultadoDiagnosticoDTO sistemaOrigem(String sistemaOrigem) {
        this.sistemaOrigem = sistemaOrigem;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoDiagnosticoDTO {\n" +
                "    tipo: " + toIndentedString(tipo) + "\n" +
                "    item: " + toIndentedString(item) + "\n" +
                "    mensagem: " + toIndentedString(mensagem) + "\n" +
                "    sistemaOrigem: " + toIndentedString(sistemaOrigem) + "\n" +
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
