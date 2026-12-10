package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LoteSelecaoRemessaAnuenteDTO", propOrder =
        {"numeroLote", "manifestos"
        })

@XmlRootElement(name = "LoteSelecaoRemessaAnuenteDTO")
public class LoteSelecaoRemessaAnuenteDTO {

    @XmlElement(name = "numeroLote", required = true)
    @ApiModelProperty(example = "ABC2024010100001", required = true, value = "Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.")
    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     **/
    private String numeroLote = null;

    @XmlElement(name = "manifestos", required = true)
    @ApiModelProperty(required = true, value = "Lista de manifestos.")
    @Valid
    /**
     * Lista de manifestos.
     **/
    private List<ManifestoSelecaoRemessaAnuenteDTO> manifestos = new ArrayList<>();

    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     *
     * @return numeroLote
     **/
    @JsonProperty("numeroLote")
    @NotNull
    @Size(min = 1)
    public String getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
    }

    public LoteSelecaoRemessaAnuenteDTO numeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
        return this;
    }

    /**
     * Lista de manifestos.
     *
     * @return manifestos
     **/
    @JsonProperty("manifestos")
    @NotNull
    public List<ManifestoSelecaoRemessaAnuenteDTO> getManifestos() {
        return manifestos;
    }

    public void setManifestos(List<ManifestoSelecaoRemessaAnuenteDTO> manifestos) {
        this.manifestos = manifestos;
    }

    public LoteSelecaoRemessaAnuenteDTO manifestos(List<ManifestoSelecaoRemessaAnuenteDTO> manifestos) {
        this.manifestos = manifestos;
        return this;
    }

    public LoteSelecaoRemessaAnuenteDTO addManifestosItem(ManifestoSelecaoRemessaAnuenteDTO manifestosItem) {
        this.manifestos.add(manifestosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class LoteSelecaoRemessaAnuenteDTO {\n" +
                "    numeroLote: " + toIndentedString(numeroLote) + "\n" +
                "    manifestos: " + toIndentedString(manifestos) + "\n" +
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
