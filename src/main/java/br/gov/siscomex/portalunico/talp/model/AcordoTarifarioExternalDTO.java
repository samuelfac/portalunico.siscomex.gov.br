package br.gov.siscomex.portalunico.talp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AcordoTarifarioExternalDTO", propOrder =
        {"tipoAcordo", "acordoAladi"
        })

@XmlRootElement(name = "AcordoTarifarioExternalDTO")
public class AcordoTarifarioExternalDTO {

    @XmlElement(name = "tipoAcordo")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO tipoAcordo = null;

    @XmlElement(name = "acordoAladi")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO acordoAladi = null;

    /**
     * Get tipoAcordo
     *
     * @return tipoAcordo
     **/
    @JsonProperty("tipoAcordo")
    public CodigoDescricaoExternalDTO getTipoAcordo() {
        return tipoAcordo;
    }

    public void setTipoAcordo(CodigoDescricaoExternalDTO tipoAcordo) {
        this.tipoAcordo = tipoAcordo;
    }

    public AcordoTarifarioExternalDTO tipoAcordo(CodigoDescricaoExternalDTO tipoAcordo) {
        this.tipoAcordo = tipoAcordo;
        return this;
    }

    /**
     * Get acordoAladi
     *
     * @return acordoAladi
     **/
    @JsonProperty("acordoAladi")
    public CodigoDescricaoExternalDTO getAcordoAladi() {
        return acordoAladi;
    }

    public void setAcordoAladi(CodigoDescricaoExternalDTO acordoAladi) {
        this.acordoAladi = acordoAladi;
    }

    public AcordoTarifarioExternalDTO acordoAladi(CodigoDescricaoExternalDTO acordoAladi) {
        this.acordoAladi = acordoAladi;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class AcordoTarifarioExternalDTO {\n" +
                "    tipoAcordo: " + toIndentedString(tipoAcordo) + "\n" +
                "    acordoAladi: " + toIndentedString(acordoAladi) + "\n" +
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
