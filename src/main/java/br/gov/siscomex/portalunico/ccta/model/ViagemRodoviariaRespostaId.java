package br.gov.siscomex.portalunico.ccta.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.LocalDate;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ViagemRodoviariaRespostaId", propOrder =
        {"dataEmissao", "numeroDocumento", "tipoDocumento"
        })

@XmlRootElement(name = "ViagemRodoviariaRespostaId")
public class ViagemRodoviariaRespostaId {

    @XmlElement(name = "dataEmissao")
    @ApiModelProperty(example = "Fri Aug 07 02:00:00 CEST 2020", value = "Data de emissão do documento de transporte<br/>Formato: yyyy-MM-dd")
    /**
     * Data de emissão do documento de transporte<br/>Formato: yyyy-MM-dd
     **/
    private LocalDate dataEmissao = null;

    @XmlElement(name = "numeroDocumento")
    @ApiModelProperty(example = "AR123040104", value = "Número do documento de transporte.<br/>Não pode haver outro documento de transporte com a mesma chave tipoDocumentoTransporte, numeroDocumentoTransporte e dataEmissao.<br/> Tamanho Máximo: 15")
    /**
     * Número do documento de transporte.<br/>Não pode haver outro documento de transporte com a mesma chave tipoDocumentoTransporte, numeroDocumentoTransporte e dataEmissao.<br/> Tamanho Máximo: 15
     **/
    private String numeroDocumento = null;

    @XmlElement(name = "tipoDocumento")
    @ApiModelProperty(value = "Tipo de documento de viagem")
    /**
     * Tipo de documento de viagem
     **/
    private Integer tipoDocumento = null;

    /**
     * Data de emissão do documento de transporte&lt;br/&gt;Formato: yyyy-MM-dd
     *
     * @return dataEmissao
     **/
    @JsonProperty("dataEmissao")
    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(LocalDate dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public ViagemRodoviariaRespostaId dataEmissao(LocalDate dataEmissao) {
        this.dataEmissao = dataEmissao;
        return this;
    }

    /**
     * Número do documento de transporte.&lt;br/&gt;Não pode haver outro documento de transporte com a mesma chave tipoDocumentoTransporte, numeroDocumentoTransporte e dataEmissao.&lt;br/&gt; Tamanho Máximo: 15
     *
     * @return numeroDocumento
     **/
    @JsonProperty("numeroDocumento")
    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public ViagemRodoviariaRespostaId numeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
        return this;
    }

    /**
     * Tipo de documento de viagem
     *
     * @return tipoDocumento
     **/
    @JsonProperty("tipoDocumento")
    public Integer getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(Integer tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public ViagemRodoviariaRespostaId tipoDocumento(Integer tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ViagemRodoviariaRespostaId {\n" +
                "    dataEmissao: " + toIndentedString(dataEmissao) + "\n" +
                "    numeroDocumento: " + toIndentedString(numeroDocumento) + "\n" +
                "    tipoDocumento: " + toIndentedString(tipoDocumento) + "\n" +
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
