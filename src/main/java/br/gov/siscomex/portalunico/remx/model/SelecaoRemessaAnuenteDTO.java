package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SelecaoRemessaAnuenteDTO", propOrder =
        {"manifesto", "lote"
        })

@XmlRootElement(name = "SelecaoRemessaAnuenteDTO")
public class SelecaoRemessaAnuenteDTO {

    @XmlElement(name = "manifesto")
    @ApiModelProperty(value = "")
    @Valid
    private ManifestoSelecaoRemessaAnuenteDTO manifesto = null;

    @XmlElement(name = "lote")
    @ApiModelProperty(value = "")
    @Valid
    private LoteSelecaoRemessaAnuenteDTO lote = null;

    /**
     * Get manifesto
     *
     * @return manifesto
     **/
    @JsonProperty("manifesto")
    public ManifestoSelecaoRemessaAnuenteDTO getManifesto() {
        return manifesto;
    }

    public void setManifesto(ManifestoSelecaoRemessaAnuenteDTO manifesto) {
        this.manifesto = manifesto;
    }

    public SelecaoRemessaAnuenteDTO manifesto(ManifestoSelecaoRemessaAnuenteDTO manifesto) {
        this.manifesto = manifesto;
        return this;
    }

    /**
     * Get lote
     *
     * @return lote
     **/
    @JsonProperty("lote")
    public LoteSelecaoRemessaAnuenteDTO getLote() {
        return lote;
    }

    public void setLote(LoteSelecaoRemessaAnuenteDTO lote) {
        this.lote = lote;
    }

    public SelecaoRemessaAnuenteDTO lote(LoteSelecaoRemessaAnuenteDTO lote) {
        this.lote = lote;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SelecaoRemessaAnuenteDTO {\n" +
                "    manifesto: " + toIndentedString(manifesto) + "\n" +
                "    lote: " + toIndentedString(lote) + "\n" +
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
