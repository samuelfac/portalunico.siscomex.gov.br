package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConsultaDetalhadaCampoValor", propOrder =
        {"valor", "dataInclusao"
        })

@XmlRootElement(name = "ConsultaDetalhadaCampoValor")
/**
 * Valor de um campo de um LPCO, exibido na consulta detalhada de LPCOs
 **/
@ApiModel(description = "Valor de um campo de um LPCO, exibido na consulta detalhada de LPCOs")
public class ConsultaDetalhadaCampoValor {

    @XmlElement(name = "valor", required = true)
    @ApiModelProperty(example = "01", required = true, value = "Valor do campo.<br>Tamanho mínimo: 1<br>Tamanho máximo: 10000")
    /**
     * Valor do campo.<br>Tamanho mínimo: 1<br>Tamanho máximo: 10000
     **/
    private String valor = null;

    @XmlElement(name = "dataInclusao", required = true)
    @ApiModelProperty(example = "2019-09-02T10:04:38.123Z", required = true, value = "Data de inclusão do valor<br>Formato: YYYY-MM-DD'T'HH:MI:SS.SSSZ")
    /**
     * Data de inclusão do valor<br>Formato: YYYY-MM-DD'T'HH:MI:SS.SSSZ
     **/
    private String dataInclusao = null;

    /**
     * Valor do campo.&lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 10000
     *
     * @return valor
     **/
    @JsonProperty("valor")
    @NotNull
    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public ConsultaDetalhadaCampoValor valor(String valor) {
        this.valor = valor;
        return this;
    }

    /**
     * Data de inclusão do valor&lt;br&gt;Formato: YYYY-MM-DD&#39;T&#39;HH:MI:SS.SSSZ
     *
     * @return dataInclusao
     **/
    @JsonProperty("dataInclusao")
    @NotNull
    public String getDataInclusao() {
        return dataInclusao;
    }

    public void setDataInclusao(String dataInclusao) {
        this.dataInclusao = dataInclusao;
    }

    public ConsultaDetalhadaCampoValor dataInclusao(String dataInclusao) {
        this.dataInclusao = dataInclusao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ConsultaDetalhadaCampoValor {\n" +
                "    valor: " + toIndentedString(valor) + "\n" +
                "    dataInclusao: " + toIndentedString(dataInclusao) + "\n" +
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
