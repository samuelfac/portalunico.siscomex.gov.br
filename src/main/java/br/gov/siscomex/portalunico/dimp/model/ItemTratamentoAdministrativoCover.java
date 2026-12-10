package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ItemTratamentoAdministrativoCover", propOrder =
        {"numeroItemDuimp", "tipoTratamento", "numeroTA", "descricao", "orgao", "numeroLPCO", "observacoes"
        })

@XmlRootElement(name = "ItemTratamentoAdministrativoCover")
/**
 * Lista de itens do tratamento administrativo.
 **/
@ApiModel(description = "Lista de itens do tratamento administrativo.")
public class ItemTratamentoAdministrativoCover {

    @XmlElement(name = "numeroItemDuimp")
    @ApiModelProperty(example = "1", value = "Identificação de cada item de Duimp que possui TA (número sequencial).<br>Tamanho: 15")
    /**
     * Identificação de cada item de Duimp que possui TA (número sequencial).<br>Tamanho: 15
     **/
    private Integer numeroItemDuimp = null;


    @XmlType(name = "TipoTratamentoEnum")
    @XmlEnum(String.class)
    public enum TipoTratamentoEnum {

        @XmlEnumValue("IMPEDE_REGISTRO")
        @JsonProperty("IMPEDE_REGISTRO")
        IMPEDE_REGISTRO("IMPEDE_REGISTRO"),

        @XmlEnumValue("REQUER_LPCO")
        @JsonProperty("REQUER_LPCO")
        REQUER_LPCO("REQUER_LPCO"),

        @XmlEnumValue("ALERTA")
        @JsonProperty("ALERTA")
        ALERTA("ALERTA");


        private final String value;

        TipoTratamentoEnum(String v) {
            value = v;
        }

        public String value() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        public static TipoTratamentoEnum fromValue(String v) {
            for (TipoTratamentoEnum b : TipoTratamentoEnum.values()) {
                if (String.valueOf(b.value).equals(v)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + v + "' to TipoTratamentoEnum");
        }
    }

    @XmlElement(name = "tipoTratamento")
    @ApiModelProperty(example = "IMPEDE_REGISTRO", value = "Tipo de tratamento administrativo.<br>Domínio:")
    /**
     * Tipo de tratamento administrativo.<br>Domínio:
     **/
    private TipoTratamentoEnum tipoTratamento = null;

    @XmlElement(name = "numeroTA")
    @ApiModelProperty(example = "I0074", value = "Número único do tratamento administrativo (TA). <br>Tamanho: 5 <br>Formato: 'INNNN'")
    /**
     * Número único do tratamento administrativo (TA). <br>Tamanho: 5 <br>Formato: 'INNNN'
     **/
    private String numeroTA = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(example = "ALERTA", value = "Descrição do código de retorno do item do TA.<br>Tamanho mínimo: 0<br>Tamanho máximo: 4000")
    /**
     * Descrição do código de retorno do item do TA.<br>Tamanho mínimo: 0<br>Tamanho máximo: 4000
     **/
    private String descricao = null;

    @XmlElement(name = "orgao")
    @ApiModelProperty(example = "DECEX", value = "Sigla do Órgão Anuente associado ao TA.<br>Tamanho mínimo: 1<br>Tamanho máximo: 30")
    /**
     * Sigla do Órgão Anuente associado ao TA.<br>Tamanho mínimo: 1<br>Tamanho máximo: 30
     **/
    private String orgao = null;

    @XmlElement(name = "numeroLPCO")
    @ApiModelProperty(example = "I2000000063", value = "Número do um LPCO.<br>Tamanho: 11<br>Formato: 'OAANNNNNNNN'<br>Lei de formação. O número do LPCO é composto por: <br>* O = Operação (E para exportação, I para importação).<br>* AA = Ano do registro do LPCO.<br>* NNNNNNNN = 8 caracteres númericos. Número sequencial do LPCO no ano.")
    /**
     * Número do um LPCO.<br>Tamanho: 11<br>Formato: 'OAANNNNNNNN'<br>Lei de formação. O número do LPCO é composto por: <br>* O = Operação (E para exportação, I para importação).<br>* AA = Ano do registro do LPCO.<br>* NNNNNNNN = 8 caracteres númericos. Número sequencial do LPCO no ano.
     **/
    private String numeroLPCO = null;

    @XmlElement(name = "observacoes")
    @ApiModelProperty(example = "Texto de observação.", value = "Observação cadastrada no Sistema TA/LPCO para este tratamento admnistrativo.<br>Tamanho mínimo: 0<br>Tamanho máximo: 4000")
    /**
     * Observação cadastrada no Sistema TA/LPCO para este tratamento admnistrativo.<br>Tamanho mínimo: 0<br>Tamanho máximo: 4000
     **/
    private String observacoes = null;

    /**
     * Identificação de cada item de Duimp que possui TA (número sequencial).&lt;br&gt;Tamanho: 15
     *
     * @return numeroItemDuimp
     **/
    @JsonProperty("numeroItemDuimp")
    public Integer getNumeroItemDuimp() {
        return numeroItemDuimp;
    }

    public void setNumeroItemDuimp(Integer numeroItemDuimp) {
        this.numeroItemDuimp = numeroItemDuimp;
    }

    public ItemTratamentoAdministrativoCover numeroItemDuimp(Integer numeroItemDuimp) {
        this.numeroItemDuimp = numeroItemDuimp;
        return this;
    }

    /**
     * Tipo de tratamento administrativo.&lt;br&gt;Domínio:
     *
     * @return tipoTratamento
     **/
    @JsonProperty("tipoTratamento")
    public String getTipoTratamento() {
        if (tipoTratamento == null) {
            return null;
        }
        return tipoTratamento.value();
    }

    public void setTipoTratamento(TipoTratamentoEnum tipoTratamento) {
        this.tipoTratamento = tipoTratamento;
    }

    public ItemTratamentoAdministrativoCover tipoTratamento(TipoTratamentoEnum tipoTratamento) {
        this.tipoTratamento = tipoTratamento;
        return this;
    }

    /**
     * Número único do tratamento administrativo (TA). &lt;br&gt;Tamanho: 5 &lt;br&gt;Formato: &#39;INNNN&#39;
     *
     * @return numeroTA
     **/
    @JsonProperty("numeroTA")
    public String getNumeroTA() {
        return numeroTA;
    }

    public void setNumeroTA(String numeroTA) {
        this.numeroTA = numeroTA;
    }

    public ItemTratamentoAdministrativoCover numeroTA(String numeroTA) {
        this.numeroTA = numeroTA;
        return this;
    }

    /**
     * Descrição do código de retorno do item do TA.&lt;br&gt;Tamanho mínimo: 0&lt;br&gt;Tamanho máximo: 4000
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

    public ItemTratamentoAdministrativoCover descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    /**
     * Sigla do Órgão Anuente associado ao TA.&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 30
     *
     * @return orgao
     **/
    @JsonProperty("orgao")
    public String getOrgao() {
        return orgao;
    }

    public void setOrgao(String orgao) {
        this.orgao = orgao;
    }

    public ItemTratamentoAdministrativoCover orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Número do um LPCO.&lt;br&gt;Tamanho: 11&lt;br&gt;Formato: &#39;OAANNNNNNNN&#39;&lt;br&gt;Lei de formação. O número do LPCO é composto por: &lt;br&gt;* O &#x3D; Operação (E para exportação, I para importação).&lt;br&gt;* AA &#x3D; Ano do registro do LPCO.&lt;br&gt;* NNNNNNNN &#x3D; 8 caracteres númericos. Número sequencial do LPCO no ano.
     *
     * @return numeroLPCO
     **/
    @JsonProperty("numeroLPCO")
    public String getNumeroLPCO() {
        return numeroLPCO;
    }

    public void setNumeroLPCO(String numeroLPCO) {
        this.numeroLPCO = numeroLPCO;
    }

    public ItemTratamentoAdministrativoCover numeroLPCO(String numeroLPCO) {
        this.numeroLPCO = numeroLPCO;
        return this;
    }

    /**
     * Observação cadastrada no Sistema TA/LPCO para este tratamento admnistrativo.&lt;br&gt;Tamanho mínimo: 0&lt;br&gt;Tamanho máximo: 4000
     *
     * @return observacoes
     **/
    @JsonProperty("observacoes")
    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public ItemTratamentoAdministrativoCover observacoes(String observacoes) {
        this.observacoes = observacoes;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ItemTratamentoAdministrativoCover {\n" +
                "    numeroItemDuimp: " + toIndentedString(numeroItemDuimp) + "\n" +
                "    tipoTratamento: " + toIndentedString(tipoTratamento) + "\n" +
                "    numeroTA: " + toIndentedString(numeroTA) + "\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
                "    orgao: " + toIndentedString(orgao) + "\n" +
                "    numeroLPCO: " + toIndentedString(numeroLPCO) + "\n" +
                "    observacoes: " + toIndentedString(observacoes) + "\n" +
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
