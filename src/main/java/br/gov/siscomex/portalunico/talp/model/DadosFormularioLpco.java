package br.gov.siscomex.portalunico.talp.model;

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
@XmlType(name = "DadosFormularioLpco", propOrder =
        {"listaCamposFormulario", "listaNcm"
        })

@XmlRootElement(name = "DadosFormularioLpco")
/**
 * Dados que compõem os campos de um formulário de LPCO
 **/
@ApiModel(description = "Dados que compõem os campos de um formulário de LPCO")
public class DadosFormularioLpco {

    @XmlElement(name = "listaCamposFormulario", required = true)
    @ApiModelProperty(required = true, value = "Lista de campos do pedido que fazem parte dos \"Dados Gerais\" do LPCO, ou seja, aqueles que não são informados por item.")
    @Valid
    /**
     * Lista de campos do pedido que fazem parte dos \"Dados Gerais\" do LPCO, ou seja, aqueles que não são informados por item.
     **/
    private List<CampoLpcoResponse> listaCamposFormulario = new ArrayList<>();

    @XmlElement(name = "listaNcm")
    @ApiModelProperty(value = "Lista dos itens do LPCO. Contém campos como NCM e código do produto de cada item do LPCO, entre outros.")
    @Valid
    /**
     * Lista dos itens do LPCO. Contém campos como NCM e código do produto de cada item do LPCO, entre outros.
     **/
    private List<ItemLpcoResponse> listaNcm = null;

    /**
     * Lista de campos do pedido que fazem parte dos \&quot;Dados Gerais\&quot; do LPCO, ou seja, aqueles que não são informados por item.
     *
     * @return listaCamposFormulario
     **/
    @JsonProperty("listaCamposFormulario")
    @NotNull
    public List<CampoLpcoResponse> getListaCamposFormulario() {
        return listaCamposFormulario;
    }

    public void setListaCamposFormulario(List<CampoLpcoResponse> listaCamposFormulario) {
        this.listaCamposFormulario = listaCamposFormulario;
    }

    public DadosFormularioLpco listaCamposFormulario(List<CampoLpcoResponse> listaCamposFormulario) {
        this.listaCamposFormulario = listaCamposFormulario;
        return this;
    }

    public DadosFormularioLpco addListaCamposFormularioItem(CampoLpcoResponse listaCamposFormularioItem) {
        this.listaCamposFormulario.add(listaCamposFormularioItem);
        return this;
    }

    /**
     * Lista dos itens do LPCO. Contém campos como NCM e código do produto de cada item do LPCO, entre outros.
     *
     * @return listaNcm
     **/
    @JsonProperty("listaNcm")
    public List<ItemLpcoResponse> getListaNcm() {
        return listaNcm;
    }

    public void setListaNcm(List<ItemLpcoResponse> listaNcm) {
        this.listaNcm = listaNcm;
    }

    public DadosFormularioLpco listaNcm(List<ItemLpcoResponse> listaNcm) {
        this.listaNcm = listaNcm;
        return this;
    }

    public DadosFormularioLpco addListaNcmItem(ItemLpcoResponse listaNcmItem) {
        this.listaNcm.add(listaNcmItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosFormularioLpco {\n" +
                "    listaCamposFormulario: " + toIndentedString(listaCamposFormulario) + "\n" +
                "    listaNcm: " + toIndentedString(listaNcm) + "\n" +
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
