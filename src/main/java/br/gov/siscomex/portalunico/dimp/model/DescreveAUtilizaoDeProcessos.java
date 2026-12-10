package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DescreveAUtilizaoDeProcessos", propOrder =
        {"indicadorUsoProcesso", "tributosProcesso"
        })

@XmlRootElement(name = "DescreveAUtilizaoDeProcessos")
public class DescreveAUtilizaoDeProcessos {

    @XmlElement(name = "indicadorUsoProcesso")
    @ApiModelProperty(example = "S", value = "Indica se a Duimp foi registrada utilizando processo para alteração de valores calculados.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1")
    /**
     * Indica se a Duimp foi registrada utilizando processo para alteração de valores calculados.<br>Dominio: <br>S - Sim, <br>N - Não<br>Tamanho: 1
     **/
    private String indicadorUsoProcesso = null;

    @XmlElement(name = "tributosProcesso")
    @ApiModelProperty(value = "Relação dos valores por tributo apurados em função da utilização de processo.")
    @Valid
    /**
     * Relação dos valores por tributo apurados em função da utilização de processo.
     **/
    private List<DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso> tributosProcesso = null;

    /**
     * Indica se a Duimp foi registrada utilizando processo para alteração de valores calculados.&lt;br&gt;Dominio: &lt;br&gt;S - Sim, &lt;br&gt;N - Não&lt;br&gt;Tamanho: 1
     *
     * @return indicadorUsoProcesso
     **/
    @JsonProperty("indicadorUsoProcesso")
    public String getIndicadorUsoProcesso() {
        return indicadorUsoProcesso;
    }

    public void setIndicadorUsoProcesso(String indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
    }

    public DescreveAUtilizaoDeProcessos indicadorUsoProcesso(String indicadorUsoProcesso) {
        this.indicadorUsoProcesso = indicadorUsoProcesso;
        return this;
    }

    /**
     * Relação dos valores por tributo apurados em função da utilização de processo.
     *
     * @return tributosProcesso
     **/
    @JsonProperty("tributosProcesso")
    public List<DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso> getTributosProcesso() {
        return tributosProcesso;
    }

    public void setTributosProcesso(List<DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso> tributosProcesso) {
        this.tributosProcesso = tributosProcesso;
    }

    public DescreveAUtilizaoDeProcessos tributosProcesso(List<DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso> tributosProcesso) {
        this.tributosProcesso = tributosProcesso;
        return this;
    }

    public DescreveAUtilizaoDeProcessos addTributosProcessoItem(DadosDoTributoApuradoEmFunoDaUtilizaoDeProcesso tributosProcessoItem) {
        this.tributosProcesso.add(tributosProcessoItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DescreveAUtilizaoDeProcessos {\n" +
                "    indicadorUsoProcesso: " + toIndentedString(indicadorUsoProcesso) + "\n" +
                "    tributosProcesso: " + toIndentedString(tributosProcesso) + "\n" +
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
