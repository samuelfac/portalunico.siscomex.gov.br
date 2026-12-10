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
@XmlType(name = "OrigensDestinosTratamentosDTO", propOrder =
        {"todosPaisesOrigem", "paisesOrigem", "destinosTratamentos"
        })

@XmlRootElement(name = "OrigensDestinosTratamentosDTO")
/**
 * Intervalo de Origens/Destinos/Tratamentos Tributários e seus atributos.
 **/
@ApiModel(description = "Intervalo de Origens/Destinos/Tratamentos Tributários e seus atributos.")
public class OrigensDestinosTratamentosDTO {

    @XmlElement(name = "todosPaisesOrigem", required = true)
    @ApiModelProperty(example = "false", required = true, value = "Flag indicando se os tratamentos tributários listados se aplicam a todos os países de origem da importação.")
    /**
     * Flag indicando se os tratamentos tributários listados se aplicam a todos os países de origem da importação.
     **/
    private Boolean todosPaisesOrigem = null;

    @XmlElement(name = "paisesOrigem")
    @ApiModelProperty(example = "\"031\", \"043\", \"111\", \"154\", \"235\"", value = "Lista de códigos de países em que se aplicam os tratamentos tributários listados.<br/>Informação só disponível quando o atributo 'todosPaisesOrigem' tiver o valor 'false'.")
    /**
     * Lista de códigos de países em que se aplicam os tratamentos tributários listados.<br/>Informação só disponível quando o atributo 'todosPaisesOrigem' tiver o valor 'false'.
     **/
    private List<String> paisesOrigem = null;

    @XmlElement(name = "destinosTratamentos", required = true)
    @ApiModelProperty(required = true, value = "Lista de intervalos de Destinos/Tratamentos Tributários e seus atributos.")
    @Valid
    /**
     * Lista de intervalos de Destinos/Tratamentos Tributários e seus atributos.
     **/
    private List<DestinosTratamentosDTO> destinosTratamentos = new ArrayList<>();

    /**
     * Flag indicando se os tratamentos tributários listados se aplicam a todos os países de origem da importação.
     *
     * @return todosPaisesOrigem
     **/
    @JsonProperty("todosPaisesOrigem")
    @NotNull
    public Boolean isisTodosPaisesOrigem() {
        return todosPaisesOrigem;
    }

    public void setTodosPaisesOrigem(Boolean todosPaisesOrigem) {
        this.todosPaisesOrigem = todosPaisesOrigem;
    }

    public OrigensDestinosTratamentosDTO todosPaisesOrigem(Boolean todosPaisesOrigem) {
        this.todosPaisesOrigem = todosPaisesOrigem;
        return this;
    }

    /**
     * Lista de códigos de países em que se aplicam os tratamentos tributários listados.&lt;br/&gt;Informação só disponível quando o atributo &#39;todosPaisesOrigem&#39; tiver o valor &#39;false&#39;.
     *
     * @return paisesOrigem
     **/
    @JsonProperty("paisesOrigem")
    public List<String> getPaisesOrigem() {
        return paisesOrigem;
    }

    public void setPaisesOrigem(List<String> paisesOrigem) {
        this.paisesOrigem = paisesOrigem;
    }

    public OrigensDestinosTratamentosDTO paisesOrigem(List<String> paisesOrigem) {
        this.paisesOrigem = paisesOrigem;
        return this;
    }

    public OrigensDestinosTratamentosDTO addPaisesOrigemItem(String paisesOrigemItem) {
        this.paisesOrigem.add(paisesOrigemItem);
        return this;
    }

    /**
     * Lista de intervalos de Destinos/Tratamentos Tributários e seus atributos.
     *
     * @return destinosTratamentos
     **/
    @JsonProperty("destinosTratamentos")
    @NotNull
    public List<DestinosTratamentosDTO> getDestinosTratamentos() {
        return destinosTratamentos;
    }

    public void setDestinosTratamentos(List<DestinosTratamentosDTO> destinosTratamentos) {
        this.destinosTratamentos = destinosTratamentos;
    }

    public OrigensDestinosTratamentosDTO destinosTratamentos(List<DestinosTratamentosDTO> destinosTratamentos) {
        this.destinosTratamentos = destinosTratamentos;
        return this;
    }

    public OrigensDestinosTratamentosDTO addDestinosTratamentosItem(DestinosTratamentosDTO destinosTratamentosItem) {
        this.destinosTratamentos.add(destinosTratamentosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class OrigensDestinosTratamentosDTO {\n" +
                "    todosPaisesOrigem: " + toIndentedString(todosPaisesOrigem) + "\n" +
                "    paisesOrigem: " + toIndentedString(paisesOrigem) + "\n" +
                "    destinosTratamentos: " + toIndentedString(destinosTratamentos) + "\n" +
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
