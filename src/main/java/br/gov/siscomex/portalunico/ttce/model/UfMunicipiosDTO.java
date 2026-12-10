package br.gov.siscomex.portalunico.ttce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "UfMunicipiosDTO", propOrder =
        {"ufDestino", "todosMunicipios", "municipioDestino"
        })

@XmlRootElement(name = "UfMunicipiosDTO")
/**
 * Código da UF e seus Municípios, em que se aplicam os tratamentos tributários listados.
 **/
@ApiModel(description = "Código da UF e seus Municípios, em que se aplicam os tratamentos tributários listados.")
public class UfMunicipiosDTO {

    @XmlElement(name = "ufDestino", required = true)
    @ApiModelProperty(example = "SP", required = true, value = "Código da UF de destino da importação em que se aplicam os tratamentos tributários listados.")
    /**
     * Código da UF de destino da importação em que se aplicam os tratamentos tributários listados.
     **/
    private String ufDestino = null;

    @XmlElement(name = "todosMunicipios", required = true)
    @ApiModelProperty(example = "false", required = true, value = "Flag indicando se os tratamentos tributários listados se aplicam a todos os Municipios da UF em um processo de importação.")
    /**
     * Flag indicando se os tratamentos tributários listados se aplicam a todos os Municipios da UF em um processo de importação.
     **/
    private Boolean todosMunicipios = null;

    @XmlElement(name = "municipioDestino")
    @ApiModelProperty(value = "Lista de códigos de Municipios da UF em que se aplicam os tratamentos tributários listados. Informação só disponível quando o atributo 'todosMunicipios' tiver o valor 'false'.")
    /**
     * Lista de códigos de Municipios da UF em que se aplicam os tratamentos tributários listados. Informação só disponível quando o atributo 'todosMunicipios' tiver o valor 'false'.
     **/
    private List<String> municipioDestino = null;

    /**
     * Código da UF de destino da importação em que se aplicam os tratamentos tributários listados.
     *
     * @return ufDestino
     **/
    @JsonProperty("ufDestino")
    @NotNull
    public String getUfDestino() {
        return ufDestino;
    }

    public void setUfDestino(String ufDestino) {
        this.ufDestino = ufDestino;
    }

    public UfMunicipiosDTO ufDestino(String ufDestino) {
        this.ufDestino = ufDestino;
        return this;
    }

    /**
     * Flag indicando se os tratamentos tributários listados se aplicam a todos os Municipios da UF em um processo de importação.
     *
     * @return todosMunicipios
     **/
    @JsonProperty("todosMunicipios")
    @NotNull
    public Boolean isisTodosMunicipios() {
        return todosMunicipios;
    }

    public void setTodosMunicipios(Boolean todosMunicipios) {
        this.todosMunicipios = todosMunicipios;
    }

    public UfMunicipiosDTO todosMunicipios(Boolean todosMunicipios) {
        this.todosMunicipios = todosMunicipios;
        return this;
    }

    /**
     * Lista de códigos de Municipios da UF em que se aplicam os tratamentos tributários listados. Informação só disponível quando o atributo &#39;todosMunicipios&#39; tiver o valor &#39;false&#39;.
     *
     * @return municipioDestino
     **/
    @JsonProperty("municipioDestino")
    public List<String> getMunicipioDestino() {
        return municipioDestino;
    }

    public void setMunicipioDestino(List<String> municipioDestino) {
        this.municipioDestino = municipioDestino;
    }

    public UfMunicipiosDTO municipioDestino(List<String> municipioDestino) {
        this.municipioDestino = municipioDestino;
        return this;
    }

    public UfMunicipiosDTO addMunicipioDestinoItem(String municipioDestinoItem) {
        this.municipioDestino.add(municipioDestinoItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class UfMunicipiosDTO {\n" +
                "    ufDestino: " + toIndentedString(ufDestino) + "\n" +
                "    todosMunicipios: " + toIndentedString(todosMunicipios) + "\n" +
                "    municipioDestino: " + toIndentedString(municipioDestino) + "\n" +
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
