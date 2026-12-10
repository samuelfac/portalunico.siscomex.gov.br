package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MensagemDTO", propOrder =
        {"codigo", "texto"
        })

@XmlRootElement(name = "MensagemDTO")
public class MensagemDTO {

    @XmlElement(name = "codigo")
    @ApiModelProperty(example = "DIMPDIAGCARGA085", value = "Código de erro ou alerta de diagnóstico.")
    /**
     * Código de erro ou alerta de diagnóstico.
     **/
    private String codigo = null;

    @XmlElement(name = "texto")
    @ApiModelProperty(example = "Texto complementando informações sobre o item de diagnóstico.", value = "Texto da mensagem de erro ou alerta de diagnóstico.")
    /**
     * Texto da mensagem de erro ou alerta de diagnóstico.
     **/
    private String texto = null;

    /**
     * Código de erro ou alerta de diagnóstico.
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

    public MensagemDTO codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    /**
     * Texto da mensagem de erro ou alerta de diagnóstico.
     *
     * @return texto
     **/
    @JsonProperty("texto")
    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public MensagemDTO texto(String texto) {
        this.texto = texto;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class MensagemDTO {\n" +
                "    codigo: " + toIndentedString(codigo) + "\n" +
                "    texto: " + toIndentedString(texto) + "\n" +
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
