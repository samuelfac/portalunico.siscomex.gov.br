package br.gov.siscomex.portalunico.dimp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio", propOrder =
        {"codigo", "descricao"
        })

@XmlRootElement(name = "ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio")
public class ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio {

    @XmlElement(name = "codigo")
    @ApiModelProperty(example = "DESEMBARACO_AUTORIZADO", value = "Resultado da análise de risco da RFB até o momento da revelação do canal.<br>Domínio: <br>DESEMBARACO_AUTORIZADO <br>DESEMBARACO_CONDICIONADO <br>EXAME_DOCUMENTAL <br>EXAME_DOCUMENTAL_VERIFICACAO_FISICA <br>EXAME_DOCUMENTAL_VERIFICACAO_FISICA_APURACAO_INDICIOS_FRAUDE")
    /**
     * Resultado da análise de risco da RFB até o momento da revelação do canal.<br>Domínio: <br>DESEMBARACO_AUTORIZADO <br>DESEMBARACO_CONDICIONADO <br>EXAME_DOCUMENTAL <br>EXAME_DOCUMENTAL_VERIFICACAO_FISICA <br>EXAME_DOCUMENTAL_VERIFICACAO_FISICA_APURACAO_INDICIOS_FRAUDE
     **/
    private String codigo = null;

    @XmlElement(name = "descricao")
    @ApiModelProperty(example = "Desembaraço autorizado", value = "Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150")
    /**
     * Descrição correspondente ao valor informado no atributo 'codigo'. <br>Tamanho mínimo: 1<br>Tamanho máximo: 150
     **/
    private String descricao = null;

    /**
     * Resultado da análise de risco da RFB até o momento da revelação do canal.&lt;br&gt;Domínio: &lt;br&gt;DESEMBARACO_AUTORIZADO &lt;br&gt;DESEMBARACO_CONDICIONADO &lt;br&gt;EXAME_DOCUMENTAL &lt;br&gt;EXAME_DOCUMENTAL_VERIFICACAO_FISICA &lt;br&gt;EXAME_DOCUMENTAL_VERIFICACAO_FISICA_APURACAO_INDICIOS_FRAUDE
     *
     * @return codigo
     **/
    @JsonProperty("codigo")
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    /**
     * Descrição correspondente ao valor informado no atributo &#39;codigo&#39;. &lt;br&gt;Tamanho mínimo: 1&lt;br&gt;Tamanho máximo: 150
     *
     * @return descricao
     **/
    @JsonProperty("descricao")
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class ResultadoDaAnliseDeRiscoDaRFBObjetoCompostoPelosAtributosCdigoEDescrio {\n" +
                "    codigo: " + toIndentedString(codigo) + "\n" +
                "    descricao: " + toIndentedString(descricao) + "\n" +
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
