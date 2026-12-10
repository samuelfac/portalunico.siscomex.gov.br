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
@XmlType(name = "FornecedorExternalDTO", propOrder =
        {"fabricante", "exportador", "tipoFornecedor"
        })

@XmlRootElement(name = "FornecedorExternalDTO")
public class FornecedorExternalDTO {

    @XmlElement(name = "fabricante")
    @ApiModelProperty(value = "")
    @Valid
    private FabricanteExternalDTO fabricante = null;

    @XmlElement(name = "exportador")
    @ApiModelProperty(value = "")
    @Valid
    private ExportadorExternalDTO exportador = null;

    @XmlElement(name = "tipoFornecedor")
    @ApiModelProperty(value = "")
    @Valid
    private CodigoDescricaoExternalDTO tipoFornecedor = null;

    /**
     * Get fabricante
     *
     * @return fabricante
     **/
    @JsonProperty("fabricante")
    public FabricanteExternalDTO getFabricante() {
        return fabricante;
    }

    public void setFabricante(FabricanteExternalDTO fabricante) {
        this.fabricante = fabricante;
    }

    public FornecedorExternalDTO fabricante(FabricanteExternalDTO fabricante) {
        this.fabricante = fabricante;
        return this;
    }

    /**
     * Get exportador
     *
     * @return exportador
     **/
    @JsonProperty("exportador")
    public ExportadorExternalDTO getExportador() {
        return exportador;
    }

    public void setExportador(ExportadorExternalDTO exportador) {
        this.exportador = exportador;
    }

    public FornecedorExternalDTO exportador(ExportadorExternalDTO exportador) {
        this.exportador = exportador;
        return this;
    }

    /**
     * Get tipoFornecedor
     *
     * @return tipoFornecedor
     **/
    @JsonProperty("tipoFornecedor")
    public CodigoDescricaoExternalDTO getTipoFornecedor() {
        return tipoFornecedor;
    }

    public void setTipoFornecedor(CodigoDescricaoExternalDTO tipoFornecedor) {
        this.tipoFornecedor = tipoFornecedor;
    }

    public FornecedorExternalDTO tipoFornecedor(CodigoDescricaoExternalDTO tipoFornecedor) {
        this.tipoFornecedor = tipoFornecedor;
        return this;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FornecedorExternalDTO {\n");

        sb.append("    fabricante: ").append(toIndentedString(fabricante)).append("\n");
        sb.append("    exportador: ").append(toIndentedString(exportador)).append("\n");
        sb.append("    tipoFornecedor: ").append(toIndentedString(tipoFornecedor)).append("\n");
        sb.append("}");
        return sb.toString();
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
