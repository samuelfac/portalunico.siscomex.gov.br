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
@XmlType(name = "SimularTaResultado", propOrder =
        {"numeroTa", "tipoTratamento", "orgao", "modelos", "mensagem", "passivelInspecao", "validoParaMaisDeUmaOperacao", "impedeDesembaraco", "permiteRetificacao", "efeitos"
        })

@XmlRootElement(name = "SimularTaResultado")
/**
 * Resultado de uma simulação de um Tratamento Administrativo
 **/
@ApiModel(description = "Resultado de uma simulação de um Tratamento Administrativo")
public class SimularTaResultado {

    @XmlElement(name = "numeroTa", required = true)
    @ApiModelProperty(example = "E0001", required = true, value = "Número do tratamento administrativo aplicado")
    /**
     * Número do tratamento administrativo aplicado
     **/
    private String numeroTa = null;

    @XmlElement(name = "tipoTratamento", required = true)
    @ApiModelProperty(example = "Requer LPCO", required = true, value = "Tipo do tratamento administrativo aplicado")
    /**
     * Tipo do tratamento administrativo aplicado
     **/
    private String tipoTratamento = null;

    @XmlElement(name = "orgao", required = true)
    @ApiModelProperty(example = "ANVISA", required = true, value = "Órgão responsável pelo tratamento administrativo aplicado")
    /**
     * Órgão responsável pelo tratamento administrativo aplicado
     **/
    private String orgao = null;

    @XmlElement(name = "modelos")
    @ApiModelProperty(value = "Lista de modelos de LPCO que serão necessários, se houver")
    @Valid
    /**
     * Lista de modelos de LPCO que serão necessários, se houver
     **/
    private List<ModeloLpcoResumido> modelos = null;

    @XmlElement(name = "mensagem")
    @ApiModelProperty(example = "Texto livre configurado pelo órgão responsável pelo tratamento", value = "Mensagem do tratamento administrativo, se for o caso")
    /**
     * Mensagem do tratamento administrativo, se for o caso
     **/
    private String mensagem = null;

    @XmlElement(name = "passivelInspecao")
    @ApiModelProperty(example = "true", value = "Indica se o LPCO é passível de inspeção, se for o caso")
    /**
     * Indica se o LPCO é passível de inspeção, se for o caso
     **/
    private Boolean passivelInspecao = null;

    @XmlElement(name = "validoParaMaisDeUmaOperacao")
    @ApiModelProperty(example = "true", value = "Indica se o LPCO pode ser utilizado para mais de uma DU-E / DUIMP, se for o caso")
    /**
     * Indica se o LPCO pode ser utilizado para mais de uma DU-E / DUIMP, se for o caso
     **/
    private Boolean validoParaMaisDeUmaOperacao = null;

    @XmlElement(name = "impedeDesembaraco")
    @ApiModelProperty(example = "true", value = "Indica se o LPCO impede desembaraço, se for o caso")
    /**
     * Indica se o LPCO impede desembaraço, se for o caso
     **/
    private Boolean impedeDesembaraco = null;

    @XmlElement(name = "permiteRetificacao")
    @ApiModelProperty(example = "Antes do desembaraço", value = "Indica em que situações o LPCO pode ser retificado, se for o caso")
    /**
     * Indica em que situações o LPCO pode ser retificado, se for o caso
     **/
    private String permiteRetificacao = null;

    @XmlElement(name = "efeitos", required = true)
    @ApiModelProperty(required = true, value = "Lista de efeitos que podem ser causados pela aplicação do tratamento")
    @Valid
    /**
     * Lista de efeitos que podem ser causados pela aplicação do tratamento
     **/
    private List<SimularTaEfeito> efeitos = new ArrayList<>();

    /**
     * Número do tratamento administrativo aplicado
     *
     * @return numeroTa
     **/
    @JsonProperty("numeroTa")
    @NotNull
    public String getNumeroTa() {
        return numeroTa;
    }

    public void setNumeroTa(String numeroTa) {
        this.numeroTa = numeroTa;
    }

    public SimularTaResultado numeroTa(String numeroTa) {
        this.numeroTa = numeroTa;
        return this;
    }

    /**
     * Tipo do tratamento administrativo aplicado
     *
     * @return tipoTratamento
     **/
    @JsonProperty("tipoTratamento")
    @NotNull
    public String getTipoTratamento() {
        return tipoTratamento;
    }

    public void setTipoTratamento(String tipoTratamento) {
        this.tipoTratamento = tipoTratamento;
    }

    public SimularTaResultado tipoTratamento(String tipoTratamento) {
        this.tipoTratamento = tipoTratamento;
        return this;
    }

    /**
     * Órgão responsável pelo tratamento administrativo aplicado
     *
     * @return orgao
     **/
    @JsonProperty("orgao")
    @NotNull
    public String getOrgao() {
        return orgao;
    }

    public void setOrgao(String orgao) {
        this.orgao = orgao;
    }

    public SimularTaResultado orgao(String orgao) {
        this.orgao = orgao;
        return this;
    }

    /**
     * Lista de modelos de LPCO que serão necessários, se houver
     *
     * @return modelos
     **/
    @JsonProperty("modelos")
    public List<ModeloLpcoResumido> getModelos() {
        return modelos;
    }

    public void setModelos(List<ModeloLpcoResumido> modelos) {
        this.modelos = modelos;
    }

    public SimularTaResultado modelos(List<ModeloLpcoResumido> modelos) {
        this.modelos = modelos;
        return this;
    }

    public SimularTaResultado addModelosItem(ModeloLpcoResumido modelosItem) {
        this.modelos.add(modelosItem);
        return this;
    }

    /**
     * Mensagem do tratamento administrativo, se for o caso
     *
     * @return mensagem
     **/
    @JsonProperty("mensagem")
    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public SimularTaResultado mensagem(String mensagem) {
        this.mensagem = mensagem;
        return this;
    }

    /**
     * Indica se o LPCO é passível de inspeção, se for o caso
     *
     * @return passivelInspecao
     **/
    @JsonProperty("passivelInspecao")
    public Boolean isisPassivelInspecao() {
        return passivelInspecao;
    }

    public void setPassivelInspecao(Boolean passivelInspecao) {
        this.passivelInspecao = passivelInspecao;
    }

    public SimularTaResultado passivelInspecao(Boolean passivelInspecao) {
        this.passivelInspecao = passivelInspecao;
        return this;
    }

    /**
     * Indica se o LPCO pode ser utilizado para mais de uma DU-E / DUIMP, se for o caso
     *
     * @return validoParaMaisDeUmaOperacao
     **/
    @JsonProperty("validoParaMaisDeUmaOperacao")
    public Boolean isisValidoParaMaisDeUmaOperacao() {
        return validoParaMaisDeUmaOperacao;
    }

    public void setValidoParaMaisDeUmaOperacao(Boolean validoParaMaisDeUmaOperacao) {
        this.validoParaMaisDeUmaOperacao = validoParaMaisDeUmaOperacao;
    }

    public SimularTaResultado validoParaMaisDeUmaOperacao(Boolean validoParaMaisDeUmaOperacao) {
        this.validoParaMaisDeUmaOperacao = validoParaMaisDeUmaOperacao;
        return this;
    }

    /**
     * Indica se o LPCO impede desembaraço, se for o caso
     *
     * @return impedeDesembaraco
     **/
    @JsonProperty("impedeDesembaraco")
    public Boolean isisImpedeDesembaraco() {
        return impedeDesembaraco;
    }

    public void setImpedeDesembaraco(Boolean impedeDesembaraco) {
        this.impedeDesembaraco = impedeDesembaraco;
    }

    public SimularTaResultado impedeDesembaraco(Boolean impedeDesembaraco) {
        this.impedeDesembaraco = impedeDesembaraco;
        return this;
    }

    /**
     * Indica em que situações o LPCO pode ser retificado, se for o caso
     *
     * @return permiteRetificacao
     **/
    @JsonProperty("permiteRetificacao")
    public String getPermiteRetificacao() {
        return permiteRetificacao;
    }

    public void setPermiteRetificacao(String permiteRetificacao) {
        this.permiteRetificacao = permiteRetificacao;
    }

    public SimularTaResultado permiteRetificacao(String permiteRetificacao) {
        this.permiteRetificacao = permiteRetificacao;
        return this;
    }

    /**
     * Lista de efeitos que podem ser causados pela aplicação do tratamento
     *
     * @return efeitos
     **/
    @JsonProperty("efeitos")
    @NotNull
    public List<SimularTaEfeito> getEfeitos() {
        return efeitos;
    }

    public void setEfeitos(List<SimularTaEfeito> efeitos) {
        this.efeitos = efeitos;
    }

    public SimularTaResultado efeitos(List<SimularTaEfeito> efeitos) {
        this.efeitos = efeitos;
        return this;
    }

    public SimularTaResultado addEfeitosItem(SimularTaEfeito efeitosItem) {
        this.efeitos.add(efeitosItem);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class SimularTaResultado {\n" +
                "    numeroTa: " + toIndentedString(numeroTa) + "\n" +
                "    tipoTratamento: " + toIndentedString(tipoTratamento) + "\n" +
                "    orgao: " + toIndentedString(orgao) + "\n" +
                "    modelos: " + toIndentedString(modelos) + "\n" +
                "    mensagem: " + toIndentedString(mensagem) + "\n" +
                "    passivelInspecao: " + toIndentedString(passivelInspecao) + "\n" +
                "    validoParaMaisDeUmaOperacao: " + toIndentedString(validoParaMaisDeUmaOperacao) + "\n" +
                "    impedeDesembaraco: " + toIndentedString(impedeDesembaraco) + "\n" +
                "    permiteRetificacao: " + toIndentedString(permiteRetificacao) + "\n" +
                "    efeitos: " + toIndentedString(efeitos) + "\n" +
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
