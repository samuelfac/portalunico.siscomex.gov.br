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
@XmlType(name = "ValorFiltroCampoTabx", propOrder =
        {"codigoCampo", "valorFiltro"
        })

@XmlRootElement(name = "ValorFiltroCampoTabx")
/**
 * Valor de um filtro para recuperação de domínio de um campo do tipo LISTA_TABX_FILTRO
 **/
@ApiModel(description = "Valor de um filtro para recuperação de domínio de um campo do tipo LISTA_TABX_FILTRO")
public class ValorFiltroCampoTabx {

    @XmlElement(name = "codigoCampo", required = true)
    @ApiModelProperty(example = "ATT_0001", required = true, value = "Código do campo utilizado como filtro para recuperar o domínio.")
    /**
     * Código do campo utilizado como filtro para recuperar o domínio.
     **/
    private String codigoCampo = null;

    @XmlElement(name = "valorFiltro", required = true)
    @ApiModelProperty(example = "01", required = true, value = "Valor do campo utilizado como filtro para recuperar o domínio.")
    /**
     * Valor do campo utilizado como filtro para recuperar o domínio.
     **/
    private String valorFiltro = null;

    /**
     * Código do campo utilizado como filtro para recuperar o domínio.
     *
     * @return codigoCampo
     **/
    @JsonProperty("codigoCampo")
    @NotNull
    public String getCodigoCampo() {
        return codigoCampo;
    }

    public void setCodigoCampo(String codigoCampo) {
        this.codigoCampo = codigoCampo;
    }

    public ValorFiltroCampoTabx codigoCampo(String codigoCampo) {
        this.codigoCampo = codigoCampo;
        return this;
    }

    /**
     * Valor do campo utilizado como filtro para recuperar o domínio.
     *
     * @return valorFiltro
     **/
    @JsonProperty("valorFiltro")
    @NotNull
    public String getValorFiltro() {
        return valorFiltro;
    }

    public void setValorFiltro(String valorFiltro) {
        this.valorFiltro = valorFiltro;
    }

    public ValorFiltroCampoTabx valorFiltro(String valorFiltro) {
        this.valorFiltro = valorFiltro;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ValorFiltroCampoTabx {\n" +
                "    codigoCampo: " + toIndentedString(codigoCampo) + "\n" +
                "    valorFiltro: " + toIndentedString(valorFiltro) + "\n" +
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
