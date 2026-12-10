package br.gov.siscomex.portalunico.ttce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DestinoDTO", propOrder =
        {"todasUfsMunicipios", "ufsMunicipios"
        })

@XmlRootElement(name = "DestinoDTO")
public class DestinoDTO {

    @XmlElement(name = "todasUfsMunicipios", required = true)
    @ApiModelProperty(example = "false", required = true, value = "Flag indicando se os tratamentos tributários listados se aplicam a todos os destinos (UF/Municipio) em um processo de importação.")
    /**
     * Flag indicando se os tratamentos tributários listados se aplicam a todos os destinos (UF/Municipio) em um processo de importação.
     **/
    private Boolean todasUfsMunicipios = null;

    @XmlElement(name = "ufsMunicipios")
    @ApiModelProperty(value = "Lista de códigos de UF e seus Municípios em que se aplicam os tratamentos tributários listados.<br/>Informação só disponível quando o atributo 'todasUfsMunicipios' tiver o valor 'false'.")
    @Valid
    /**
     * Lista de códigos de UF e seus Municípios em que se aplicam os tratamentos tributários listados.<br/>Informação só disponível quando o atributo 'todasUfsMunicipios' tiver o valor 'false'.
     **/
    private List<UfMunicipiosDTO> ufsMunicipios = null;

    /**
     * Flag indicando se os tratamentos tributários listados se aplicam a todos os destinos (UF/Municipio) em um processo de importação.
     *
     * @return todasUfsMunicipios
     **/
    @JsonProperty("todasUfsMunicipios")
    @NotNull
    public Boolean isisTodasUfsMunicipios() {
        return todasUfsMunicipios;
    }

    public void setTodasUfsMunicipios(Boolean todasUfsMunicipios) {
        this.todasUfsMunicipios = todasUfsMunicipios;
    }

    public DestinoDTO todasUfsMunicipios(Boolean todasUfsMunicipios) {
        this.todasUfsMunicipios = todasUfsMunicipios;
        return this;
    }

    /**
     * Lista de códigos de UF e seus Municípios em que se aplicam os tratamentos tributários listados.&lt;br/&gt;Informação só disponível quando o atributo &#39;todasUfsMunicipios&#39; tiver o valor &#39;false&#39;.
     *
     * @return ufsMunicipios
     **/
    @JsonProperty("ufsMunicipios")
    public List<UfMunicipiosDTO> getUfsMunicipios() {
        return ufsMunicipios;
    }

    public void setUfsMunicipios(List<UfMunicipiosDTO> ufsMunicipios) {
        this.ufsMunicipios = ufsMunicipios;
    }

    public DestinoDTO ufsMunicipios(List<UfMunicipiosDTO> ufsMunicipios) {
        this.ufsMunicipios = ufsMunicipios;
        return this;
    }

    public DestinoDTO addUfsMunicipiosItem(UfMunicipiosDTO ufsMunicipiosItem) {
        this.ufsMunicipios.add(ufsMunicipiosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DestinoDTO {\n" +
                "    todasUfsMunicipios: " + toIndentedString(todasUfsMunicipios) + "\n" +
                "    ufsMunicipios: " + toIndentedString(ufsMunicipios) + "\n" +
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
