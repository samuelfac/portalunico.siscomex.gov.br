package br.gov.siscomex.portalunico.ttce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IntervaloNcmDTO", propOrder =
        {"intervaloInicialNcm", "intervaloFinalNcm", "origensDestinosTratamentos"
        })

@XmlRootElement(name = "IntervaloNcmDTO")
/**
 * DTO contendo o intervalo de NCMs/Origens/Destinos/Tratamentos Tributários e seus atributos.
 **/
@ApiModel(description = "DTO contendo o intervalo de NCMs/Origens/Destinos/Tratamentos Tributários e seus atributos.")
public class IntervaloNcmDTO {

    @XmlElement(name = "intervaloInicialNcm", required = true)
    @ApiModelProperty(example = "01000000", required = true, value = "Intervalo Inicial de NCMs em que se aplicam os tratamentos tributários.")
    /**
     * Intervalo Inicial de NCMs em que se aplicam os tratamentos tributários.
     **/
    private String intervaloInicialNcm = null;

    @XmlElement(name = "intervaloFinalNcm", required = true)
    @ApiModelProperty(example = "01999999", required = true, value = "Intervalo Final de NCMs em que se aplicam os tratamentos tributários.")
    /**
     * Intervalo Final de NCMs em que se aplicam os tratamentos tributários.
     **/
    private String intervaloFinalNcm = null;

    @XmlElement(name = "origensDestinosTratamentos", required = true)
    @ApiModelProperty(required = true, value = "Lista de intervalos de Origens/Destinos/Tratamentos Tributários e seus atributos.")
    @Valid
    /**
     * Lista de intervalos de Origens/Destinos/Tratamentos Tributários e seus atributos.
     **/
    private List<OrigensDestinosTratamentosDTO> origensDestinosTratamentos = new ArrayList<>();

    /**
     * Intervalo Inicial de NCMs em que se aplicam os tratamentos tributários.
     *
     * @return intervaloInicialNcm
     **/
    @JsonProperty("intervaloInicialNcm")
    @NotNull
    public String getIntervaloInicialNcm() {
        return intervaloInicialNcm;
    }

    public void setIntervaloInicialNcm(String intervaloInicialNcm) {
        this.intervaloInicialNcm = intervaloInicialNcm;
    }

    public IntervaloNcmDTO intervaloInicialNcm(String intervaloInicialNcm) {
        this.intervaloInicialNcm = intervaloInicialNcm;
        return this;
    }

    /**
     * Intervalo Final de NCMs em que se aplicam os tratamentos tributários.
     *
     * @return intervaloFinalNcm
     **/
    @JsonProperty("intervaloFinalNcm")
    @NotNull
    public String getIntervaloFinalNcm() {
        return intervaloFinalNcm;
    }

    public void setIntervaloFinalNcm(String intervaloFinalNcm) {
        this.intervaloFinalNcm = intervaloFinalNcm;
    }

    public IntervaloNcmDTO intervaloFinalNcm(String intervaloFinalNcm) {
        this.intervaloFinalNcm = intervaloFinalNcm;
        return this;
    }

    /**
     * Lista de intervalos de Origens/Destinos/Tratamentos Tributários e seus atributos.
     *
     * @return origensDestinosTratamentos
     **/
    @JsonProperty("origensDestinosTratamentos")
    @NotNull
    public List<OrigensDestinosTratamentosDTO> getOrigensDestinosTratamentos() {
        return origensDestinosTratamentos;
    }

    public void setOrigensDestinosTratamentos(List<OrigensDestinosTratamentosDTO> origensDestinosTratamentos) {
        this.origensDestinosTratamentos = origensDestinosTratamentos;
    }

    public IntervaloNcmDTO origensDestinosTratamentos(List<OrigensDestinosTratamentosDTO> origensDestinosTratamentos) {
        this.origensDestinosTratamentos = origensDestinosTratamentos;
        return this;
    }

    public IntervaloNcmDTO addOrigensDestinosTratamentosItem(OrigensDestinosTratamentosDTO origensDestinosTratamentosItem) {
        this.origensDestinosTratamentos.add(origensDestinosTratamentosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class IntervaloNcmDTO {\n" +
                "    intervaloInicialNcm: " + toIndentedString(intervaloInicialNcm) + "\n" +
                "    intervaloFinalNcm: " + toIndentedString(intervaloFinalNcm) + "\n" +
                "    origensDestinosTratamentos: " + toIndentedString(origensDestinosTratamentos) + "\n" +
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
