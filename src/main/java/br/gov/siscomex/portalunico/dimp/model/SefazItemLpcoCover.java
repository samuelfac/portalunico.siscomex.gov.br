package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SefazItemLpcoCover", propOrder =
        {"numero", "modelo", "orgao", "justificativaUsoProcesso"
        })

@XmlRootElement(name = "SefazItemLpcoCover")
/**
 * Dados do LPCO
 **/
@ApiModel(description = "Dados do LPCO")
public class SefazItemLpcoCover {

    @XmlElement(name = "numero")
    @ApiModelProperty(example = "I2000000007", value = "Número do LPCO<br><br>Tamanho: 11<br>Formato: 'IAANNNNNNNN'<br>Lei de formação. O número do LPCO é composto por: <br>* I = Prefixo para modelos utilizados na Importação.<br>* AA = Ano do registro do LPCO.<br>* NNNNNNNN = 8 caracteres númericos. Número sequencial do modelo.")
    /**
     * Número do LPCO<br><br>Tamanho: 11<br>Formato: 'IAANNNNNNNN'<br>Lei de formação. O número do LPCO é composto por: <br>* I = Prefixo para modelos utilizados na Importação.<br>* AA = Ano do registro do LPCO.<br>* NNNNNNNN = 8 caracteres númericos. Número sequencial do modelo.
     **/
    private String numero = null;

    @XmlElement(name = "modelo")
    @ApiModelProperty(example = "I00101", value = "Código do modelo do LPCO<br><br>Tamanho: 6<br>Formato: 'INNNNN'<br>Lei de formação. O modelo do LPCO é composto por: <br>* I = Prefixo para modelos utilizados na Importação.<br>* NNNNN = 5 caracteres númericos. Número sequencial do modelo.")
    /**
     * Código do modelo do LPCO<br><br>Tamanho: 6<br>Formato: 'INNNNN'<br>Lei de formação. O modelo do LPCO é composto por: <br>* I = Prefixo para modelos utilizados na Importação.<br>* NNNNN = 5 caracteres númericos. Número sequencial do modelo.
     **/
    private String modelo = null;

    @XmlElement(name = "orgao")
    @ApiModelProperty(example = "DECEX", value = "Sigla do Órgão Anuente<br><br>Tamanho mínimo: 1<br>Tamanho máximo: 30")
    /**
     * Sigla do Órgão Anuente<br><br>Tamanho mínimo: 1<br>Tamanho máximo: 30
     **/
    private String orgao = null;

    @XmlElement(name = "justificativaUsoProcesso")
    @ApiModelProperty(example = "Exemplo de justificativa", value = "Texto com Justificativa para utilização de processo judicial para um LPCO em específico.<br>Tamanho mínimo: 0<br>Tamanho máximo: 250")
    /**
     * Texto com Justificativa para utilização de processo judicial para um LPCO em específico.<br>Tamanho mínimo: 0<br>Tamanho máximo: 250
     **/
    private String justificativaUsoProcesso = null;

    /**
     * Número do LPCO&lt;br&gt;&lt;br&gt;Tamanho: 11&lt;br&gt;Formato: &#39;IAANNNNNNNN&#39;&lt;br&gt;Lei de formação. O número do LPCO é composto por: &lt;br&gt;* I &#x3D; Prefixo para modelos utilizados na Importação.&lt;br&gt;* AA &#x3D; Ano do registro do LPCO.&lt;br&gt;* NNNNNNNN &#x3D; 8 caracteres númericos. Número sequencial do modelo.
     *
     * @return numero
     **/
    @JsonProperty("numero")
    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public SefazItemLpcoCover numero(String numero) {
        this.numero = numero;
        return this;
    }

    /**
     * Código do modelo do LPCO&lt;br&gt;&lt;br&gt;Tamanho: 6&lt;br&gt;Formato: &#39;INNNNN&#39;&lt;br&gt;Lei de formação. O modelo do LPCO é composto por: &lt;br&gt;* I &#x3D; Prefixo para modelos utilizados na Importação.&lt;br&gt;* NNNNN &#x3D; 5 caracteres númericos. Número sequencial do modelo.
     *
     * @return modelo
     **/
    @JsonProperty("modelo")
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public SefazItemLpcoCover modelo(String modelo) {
        this.modelo = modelo;
        return this;
    }

    /**
     * Sigla do Órgão Anuente&lt;br&gt;&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 30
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

    public SefazItemLpcoCover orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Texto com Justificativa para utilização de processo judicial para um LPCO em específico.&lt;br&gt;Tamanho mínimo: 0&lt;br&gt;Tamanho máximo: 250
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

    public SefazItemLpcoCover justificativaUsoProcesso(String justificativaUsoProcesso) {
        this.justificativaUsoProcesso = justificativaUsoProcesso;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SefazItemLpcoCover {\n" +
                "    numero: " + toIndentedString(numero) + "\n" +
                "    modelo: " + toIndentedString(modelo) + "\n" +
                "    orgao: " + toIndentedString(orgao) + "\n" +
                "    justificativaUsoProcesso: " + toIndentedString(justificativaUsoProcesso) + "\n" +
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
