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
@XmlType(name = "LoteSelecaoRemessaRfbDTO", propOrder =
        {"numeroLote", "encerramentoLote", "manifestos"
        })

@XmlRootElement(name = "LoteSelecaoRemessaRfbDTO")
public class LoteSelecaoRemessaRfbDTO {

    @XmlElement(name = "numeroLote", required = true)
    @ApiModelProperty(example = "ABC2024010100001", required = true, value = "Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.")
    /**
     * Número do lote composto por 16 caracteres alfanuméricos. Este campo é criado pelo sistema quando é feito o registro do lote de declaração.
     **/
    private String numeroLote = null;

    @XmlElement(name = "encerramentoLote")
    @ApiModelProperty(value = "Indica se deseja encerrar o lote. Valores pré-definidos:<br/>S: Encerrar o lote.<br/>N: Não encerrar o lote.")
    /**
     * Indica se deseja encerrar o lote. Valores pré-definidos:<br/>S: Encerrar o lote.<br/>N: Não encerrar o lote.
     **/
    private String encerramentoLote = null;

    @XmlElement(name = "manifestos", required = true)
    @ApiModelProperty(required = true, value = "Lista de manifestos.")
    @Valid
    /**
     * Lista de manifestos.
     **/
    private List<ManifestoSelecaoRemessaRfbDTO> manifestos = new ArrayList<>();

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

    public LoteSelecaoRemessaRfbDTO numeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
        return this;
    }

    /**
     * Indica se deseja encerrar o lote. Valores pré-definidos:&lt;br/&gt;S: Encerrar o lote.&lt;br/&gt;N: Não encerrar o lote.
     *
     * @return encerramentoLote
     **/
    @JsonProperty("encerramentoLote")
    public String getEncerramentoLote() {
        return encerramentoLote;
    }

    public void setEncerramentoLote(String encerramentoLote) {
        this.encerramentoLote = encerramentoLote;
    }

    public LoteSelecaoRemessaRfbDTO encerramentoLote(String encerramentoLote) {
        this.encerramentoLote = encerramentoLote;
        return this;
    }

    /**
     * Lista de manifestos.
     *
     * @return manifestos
     **/
    @JsonProperty("manifestos")
    @NotNull
    public List<ManifestoSelecaoRemessaRfbDTO> getManifestos() {
        return manifestos;
    }

    public void setManifestos(List<ManifestoSelecaoRemessaRfbDTO> manifestos) {
        this.manifestos = manifestos;
    }

    public LoteSelecaoRemessaRfbDTO manifestos(List<ManifestoSelecaoRemessaRfbDTO> manifestos) {
        this.manifestos = manifestos;
        return this;
    }

    public LoteSelecaoRemessaRfbDTO addManifestosItem(ManifestoSelecaoRemessaRfbDTO manifestosItem) {
        this.manifestos.add(manifestosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class LoteSelecaoRemessaRfbDTO {\n" +
                "    numeroLote: " + toIndentedString(numeroLote) + "\n" +
                "    encerramentoLote: " + toIndentedString(encerramentoLote) + "\n" +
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
