package br.gov.siscomex.portalunico.remx.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConsultaRemessasECEDTO", propOrder =
        {"cnpjDeclarante", "listaNumeroRemessa", "dataInicioManifesto", "dataFimManifesto"
        })

@XmlRootElement(name = "ConsultaRemessasECEDTO")
public class ConsultaRemessasECEDTO {

    @XmlElement(name = "cnpjDeclarante", required = true)
    @ApiModelProperty(example = "12345678901234", required = true, value = "CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.")
    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como '.', '-' e '/'.
     **/
    private String cnpjDeclarante = null;

    @XmlElement(name = "listaNumeroRemessa", required = true)
    @ApiModelProperty(required = true, value = "Lista de números de remessas. Cada item da lista contém: <br/>Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.")
    /**
     * Lista de números de remessas. Cada item da lista contém: <br/>Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     **/
    private List<String> listaNumeroRemessa = new ArrayList<>();

    @XmlElement(name = "dataInicioManifesto", required = true)
    @ApiModelProperty(required = true, value = "Data inicial relacionada ao filtro por período de registro de manifesto.<br/>Período de data deve ser de no máximo 366 dias<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data inicial relacionada ao filtro por período de registro de manifesto.<br/>Período de data deve ser de no máximo 366 dias<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataInicioManifesto = null;

    @XmlElement(name = "dataFimManifesto", required = true)
    @ApiModelProperty(required = true, value = "Data final relacionada ao filtro por período de registro de manifesto.<br/>Período de data deve ser de no máximo 366 dias<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS")
    /**
     * Data final relacionada ao filtro por período de registro de manifesto.<br/>Período de data deve ser de no máximo 366 dias<br/>Formato: yyyy-MM-dd'T'HH:mm:ss.SSS
     **/
    private OffsetDateTime dataFimManifesto = null;

    /**
     * CNPJ da empresa responsável composto por 14 caracteres alfanuméricos. Não deve conter caracteres como &#39;.&#39;, &#39;-&#39; e &#39;/&#39;.
     *
     * @return cnpjDeclarante
     **/
    @JsonProperty("cnpjDeclarante")
    @NotNull
    @Size(min = 1)
    public String getCnpjDeclarante() {
        return cnpjDeclarante;
    }

    public void setCnpjDeclarante(String cnpjDeclarante) {
        this.cnpjDeclarante = cnpjDeclarante;
    }

    public ConsultaRemessasECEDTO cnpjDeclarante(String cnpjDeclarante) {
        this.cnpjDeclarante = cnpjDeclarante;
        return this;
    }

    /**
     * Lista de números de remessas. Cada item da lista contém: &lt;br/&gt;Número da remessa composto por no máximo 18 caracteres maiúsculos alfanuméricos.
     *
     * @return listaNumeroRemessa
     **/
    @JsonProperty("listaNumeroRemessa")
    @NotNull
    public List<String> getListaNumeroRemessa() {
        return listaNumeroRemessa;
    }

    public void setListaNumeroRemessa(List<String> listaNumeroRemessa) {
        this.listaNumeroRemessa = listaNumeroRemessa;
    }

    public ConsultaRemessasECEDTO listaNumeroRemessa(List<String> listaNumeroRemessa) {
        this.listaNumeroRemessa = listaNumeroRemessa;
        return this;
    }

    public ConsultaRemessasECEDTO addListaNumeroRemessaItem(String listaNumeroRemessaItem) {
        this.listaNumeroRemessa.add(listaNumeroRemessaItem);
        return this;
    }

    /**
     * Data inicial relacionada ao filtro por período de registro de manifesto.&lt;br/&gt;Período de data deve ser de no máximo 366 dias&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataInicioManifesto
     **/
    @JsonProperty("dataInicioManifesto")
    @NotNull
    public OffsetDateTime getDataInicioManifesto() {
        return dataInicioManifesto;
    }

    public void setDataInicioManifesto(OffsetDateTime dataInicioManifesto) {
        this.dataInicioManifesto = dataInicioManifesto;
    }

    public ConsultaRemessasECEDTO dataInicioManifesto(OffsetDateTime dataInicioManifesto) {
        this.dataInicioManifesto = dataInicioManifesto;
        return this;
    }

    /**
     * Data final relacionada ao filtro por período de registro de manifesto.&lt;br/&gt;Período de data deve ser de no máximo 366 dias&lt;br/&gt;Formato: yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSS
     *
     * @return dataFimManifesto
     **/
    @JsonProperty("dataFimManifesto")
    @NotNull
    public OffsetDateTime getDataFimManifesto() {
        return dataFimManifesto;
    }

    public void setDataFimManifesto(OffsetDateTime dataFimManifesto) {
        this.dataFimManifesto = dataFimManifesto;
    }

    public ConsultaRemessasECEDTO dataFimManifesto(OffsetDateTime dataFimManifesto) {
        this.dataFimManifesto = dataFimManifesto;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ConsultaRemessasECEDTO {\n" +
                "    cnpjDeclarante: " + toIndentedString(cnpjDeclarante) + "\n" +
                "    listaNumeroRemessa: " + toIndentedString(listaNumeroRemessa) + "\n" +
                "    dataInicioManifesto: " + toIndentedString(dataInicioManifesto) + "\n" +
                "    dataFimManifesto: " + toIndentedString(dataFimManifesto) + "\n" +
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
