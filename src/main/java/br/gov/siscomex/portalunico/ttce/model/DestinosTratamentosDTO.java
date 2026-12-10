package br.gov.siscomex.portalunico.ttce.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DestinosTratamentosDTO", propOrder =
        {"destinos", "tratamentosTributarios"
        })

@XmlRootElement(name = "DestinosTratamentosDTO")
/**
 * Intervalo de Destinos/Tratamentos Tributários e seus atributos.
 **/
@ApiModel(description = "Intervalo de Destinos/Tratamentos Tributários e seus atributos.")
public class DestinosTratamentosDTO {

    @XmlElement(name = "destinos")
    @ApiModelProperty(value = "")
    @Valid
    private List<DestinoDTO> destinos = null;

    @XmlElement(name = "tratamentosTributarios")
    @ApiModelProperty(value = "Lista de Tratamentos Tributários de Importação. São apresentados todos os Tratamentos Tributários com Fundamento Legal do tipo de uso Normal e Teto, que possuem atributos adicionais. Também são retornados os Fundamentos Legais do tipo Opcional, que tenham ou não atributos adicionais. Observação: NÃO estão nesta lista os Tratamentos Tributários do tipo Normal ou Teto que NÃO tem atributos adicionais.")
    @Valid
    /**
     * Lista de Tratamentos Tributários de Importação. São apresentados todos os Tratamentos Tributários com Fundamento Legal do tipo de uso Normal e Teto, que possuem atributos adicionais. Também são retornados os Fundamentos Legais do tipo Opcional, que tenham ou não atributos adicionais. Observação: NÃO estão nesta lista os Tratamentos Tributários do tipo Normal ou Teto que NÃO tem atributos adicionais.
     **/
    private List<TratamentoTributarioDTO> tratamentosTributarios = null;

    /**
     * Get destinos
     *
     * @return destinos
     **/
    @JsonProperty("destinos")
    public List<DestinoDTO> getDestinos() {
        return destinos;
    }

    public void setDestinos(List<DestinoDTO> destinos) {
        this.destinos = destinos;
    }

    public DestinosTratamentosDTO destinos(List<DestinoDTO> destinos) {
        this.destinos = destinos;
        return this;
    }

    public DestinosTratamentosDTO addDestinosItem(DestinoDTO destinosItem) {
        this.destinos.add(destinosItem);
        return this;
    }

    /**
     * Lista de Tratamentos Tributários de Importação. São apresentados todos os Tratamentos Tributários com Fundamento Legal do tipo de uso Normal e Teto, que possuem atributos adicionais. Também são retornados os Fundamentos Legais do tipo Opcional, que tenham ou não atributos adicionais. Observação: NÃO estão nesta lista os Tratamentos Tributários do tipo Normal ou Teto que NÃO tem atributos adicionais.
     *
     * @return tratamentosTributarios
     **/
    @JsonProperty("tratamentosTributarios")
    public List<TratamentoTributarioDTO> getTratamentosTributarios() {
        return tratamentosTributarios;
    }

    public void setTratamentosTributarios(List<TratamentoTributarioDTO> tratamentosTributarios) {
        this.tratamentosTributarios = tratamentosTributarios;
    }

    public DestinosTratamentosDTO tratamentosTributarios(List<TratamentoTributarioDTO> tratamentosTributarios) {
        this.tratamentosTributarios = tratamentosTributarios;
        return this;
    }

    public DestinosTratamentosDTO addTratamentosTributariosItem(TratamentoTributarioDTO tratamentosTributariosItem) {
        this.tratamentosTributarios.add(tratamentosTributariosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DestinosTratamentosDTO {\n" +
                "    destinos: " + toIndentedString(destinos) + "\n" +
                "    tratamentosTributarios: " + toIndentedString(tratamentosTributarios) + "\n" +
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
