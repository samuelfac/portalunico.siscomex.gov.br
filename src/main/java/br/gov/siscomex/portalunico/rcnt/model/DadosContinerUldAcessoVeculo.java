package br.gov.siscomex.portalunico.rcnt.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DadosContinerUldAcessoVeculo", propOrder =
        {"idElemento", "numeroConteiner", "identificacaoUld", "tipo", "ocrNumero", "vazio", "numeroBooking", "listaLacres", "avaria", "listaPortoDescarregamento", "listaPaisDestinoFinalCarga", "listaNavio", "listaCliente", "cnpjEstabelecimentoEstufagem", "nomeEstabelecimentoEstufagem"
        })

@XmlRootElement(name = "DadosContinerUldAcessoVeculo")
public class DadosContinerUldAcessoVeculo {

    @XmlElement(name = "idElemento", required = true)
    @ApiModelProperty(required = true, value = "Identificação de cada elemento da lista. Este atributo é obrigatório e deve ser único dentro da lista correspondente.<br/>Tamanho: 40")
    /**
     * Identificação de cada elemento da lista. Este atributo é obrigatório e deve ser único dentro da lista correspondente.<br/>Tamanho: 40
     **/
    private String idElemento = null;

    @XmlElement(name = "numeroConteiner")
    @ApiModelProperty(value = "Identificação do número do contêiner.<br/>Tamanho: 200")
    /**
     * Identificação do número do contêiner.<br/>Tamanho: 200
     **/
    private String numeroConteiner = null;

    @XmlElement(name = "identificacaoUld")
    @ApiModelProperty(example = "AZEB123_AA, AKE21001NZ", value = "Identificação da ULD no formato (TTTNNNNNPP) composta pelos seguintes atributos: Tipo de ULD (3 caracteres - TTT), Número da ULD (5 caracteres - NNNNN - Caso o número tenha menos que 5 caracteres, preencher à direita com o caracter especial \"_\") e Código do proprietário da ULD (2 caracteres - PP).<br/>Tamanho: 10")
    /**
     * Identificação da ULD no formato (TTTNNNNNPP) composta pelos seguintes atributos: Tipo de ULD (3 caracteres - TTT), Número da ULD (5 caracteres - NNNNN - Caso o número tenha menos que 5 caracteres, preencher à direita com o caracter especial \"_\") e Código do proprietário da ULD (2 caracteres - PP).<br/>Tamanho: 10
     **/
    private String identificacaoUld = null;

    @XmlElement(name = "tipo")
    @ApiModelProperty(example = "12U0", value = " Conforme tabela de domínio Tipo de Conteiner disponível no <a href=https://portalunico.siscomex.gov.br/tabx/#/tabelas rel=\"noopener noreferrer\" target=\"_blank\">Portal Único Siscomex.</a><font color=\"red\"><strong><br/>(!)</strong></font>É obrigatório informar os atributos 'tipo', 'ocrNumero' e 'vazio' quando o atributo 'operacao' for informado com valor 'C' e o atributo 'numeroConteiner' for informado.")
    /**
     *  Conforme tabela de domínio Tipo de Conteiner disponível no <a href=https://portalunico.siscomex.gov.br/tabx/#/tabelas rel=\"noopener noreferrer\" target=\"_blank\">Portal Único Siscomex.</a><font color=\"red\"><strong><br/>(!)</strong></font>É obrigatório informar os atributos 'tipo', 'ocrNumero' e 'vazio' quando o atributo 'operacao' for informado com valor 'C' e o atributo 'numeroConteiner' for informado.
     **/
    private String tipo = null;

    @XmlElement(name = "ocrNumero")
    @ApiModelProperty(example = "false", value = "Captura automática do número do contêiner ou ULD via OCR (Optical Character Recognition).<br/>Domínio:<br/>true - Sim<br/>false - Não<font color=\"red\"><strong><br/>(!)</strong></font>É obrigatório informar os atributos 'tipo', 'ocrNumero' e 'vazio' quando o atributo 'operacao' for informado com valor 'C' e o atributo 'numeroConteiner' for informado.")
    /**
     * Captura automática do número do contêiner ou ULD via OCR (Optical Character Recognition).<br/>Domínio:<br/>true - Sim<br/>false - Não<font color=\"red\"><strong><br/>(!)</strong></font>É obrigatório informar os atributos 'tipo', 'ocrNumero' e 'vazio' quando o atributo 'operacao' for informado com valor 'C' e o atributo 'numeroConteiner' for informado.
     **/
    private Boolean ocrNumero = null;

    @XmlElement(name = "vazio")
    @ApiModelProperty(example = "false", value = "Contêiner vazio.<br/>Domínio:<br/>true - Sim<br/>false - Não<font color=\"red\"><strong><br/>(!)</strong></font>É obrigatório informar os atributos 'tipo', 'ocrNumero' e 'vazio' quando o atributo 'operacao' for informado com valor 'C' e o atributo 'numeroConteiner' for informado.")
    /**
     * Contêiner vazio.<br/>Domínio:<br/>true - Sim<br/>false - Não<font color=\"red\"><strong><br/>(!)</strong></font>É obrigatório informar os atributos 'tipo', 'ocrNumero' e 'vazio' quando o atributo 'operacao' for informado com valor 'C' e o atributo 'numeroConteiner' for informado.
     **/
    private Boolean vazio = null;

    @XmlElement(name = "numeroBooking")
    @ApiModelProperty(value = "Número Booking<br/>Tamanho: 100")
    /**
     * Número Booking<br/>Tamanho: 100
     **/
    private String numeroBooking = null;

    @XmlElement(name = "listaLacres")
    @ApiModelProperty(value = "Lista de Lacres.")
    @Valid
    /**
     * Lista de Lacres.
     **/
    private List<DadosDoLacre> listaLacres = null;

    @XmlElement(name = "avaria")
    @ApiModelProperty(example = "false", value = "Avaria.<br/>Domínio:<br/>true - Sim<br/>false - Não")
    /**
     * Avaria.<br/>Domínio:<br/>true - Sim<br/>false - Não
     **/
    private Boolean avaria = null;

    @XmlElement(name = "listaPortoDescarregamento")
    @ApiModelProperty(value = "Lista de portos.")
    @Valid
    /**
     * Lista de portos.
     **/
    private List<DadosDoPorto> listaPortoDescarregamento = null;

    @XmlElement(name = "listaPaisDestinoFinalCarga")
    @ApiModelProperty(value = "Lista de países.")
    @Valid
    /**
     * Lista de países.
     **/
    private List<DadosDoPais> listaPaisDestinoFinalCarga = null;

    @XmlElement(name = "listaNavio")
    @ApiModelProperty(value = "Lista de navios.")
    @Valid
    /**
     * Lista de navios.
     **/
    private List<DadosListaNavio> listaNavio = null;

    @XmlElement(name = "listaCliente")
    @ApiModelProperty(value = "Lista de clientes.")
    @Valid
    /**
     * Lista de clientes.
     **/
    private List<DadosClienteConteinerOuULD> listaCliente = null;

    @XmlElement(name = "cnpjEstabelecimentoEstufagem")
    @ApiModelProperty(example = "A1B2C3D456EF90", value = "CNPJ do estabelecimento onde a carga foi estufada.<br/>Tamanho: 14<br/>Formato: 'AAAAAAAAAAAANN'")
    /**
     * CNPJ do estabelecimento onde a carga foi estufada.<br/>Tamanho: 14<br/>Formato: 'AAAAAAAAAAAANN'
     **/
    private String cnpjEstabelecimentoEstufagem = null;

    @XmlElement(name = "nomeEstabelecimentoEstufagem")
    @ApiModelProperty(value = "Nome do estabelecimento onde a carga foi estufada.<br/>Tamanho: 200")
    /**
     * Nome do estabelecimento onde a carga foi estufada.<br/>Tamanho: 200
     **/
    private String nomeEstabelecimentoEstufagem = null;

    /**
     * Identificação de cada elemento da lista. Este atributo é obrigatório e deve ser único dentro da lista correspondente.&lt;br/&gt;Tamanho: 40
     *
     * @return idElemento
     **/
    @JsonProperty("idElemento")
    @NotNull
    public String getIdElemento() {
        return idElemento;
    }

    public void setIdElemento(String idElemento) {
        this.idElemento = idElemento;
    }

    public DadosContinerUldAcessoVeculo idElemento(String idElemento) {
        this.idElemento = idElemento;
        return this;
    }

    /**
     * Identificação do número do contêiner.&lt;br/&gt;Tamanho: 200
     *
     * @return numeroConteiner
     **/
    @JsonProperty("numeroConteiner")
    public String getNumeroConteiner() {
        return numeroConteiner;
    }

    public void setNumeroConteiner(String numeroConteiner) {
        this.numeroConteiner = numeroConteiner;
    }

    public DadosContinerUldAcessoVeculo numeroConteiner(String numeroConteiner) {
        this.numeroConteiner = numeroConteiner;
        return this;
    }

    /**
     * Identificação da ULD no formato (TTTNNNNNPP) composta pelos seguintes atributos: Tipo de ULD (3 caracteres - TTT), Número da ULD (5 caracteres - NNNNN - Caso o número tenha menos que 5 caracteres, preencher à direita com o caracter especial \&quot;_\&quot;) e Código do proprietário da ULD (2 caracteres - PP).&lt;br/&gt;Tamanho: 10
     *
     * @return identificacaoUld
     **/
    @JsonProperty("identificacaoUld")
    public String getIdentificacaoUld() {
        return identificacaoUld;
    }

    public void setIdentificacaoUld(String identificacaoUld) {
        this.identificacaoUld = identificacaoUld;
    }

    public DadosContinerUldAcessoVeculo identificacaoUld(String identificacaoUld) {
        this.identificacaoUld = identificacaoUld;
        return this;
    }

    /**
     * Conforme tabela de domínio Tipo de Conteiner disponível no &lt;a href&#x3D;https://portalunico.siscomex.gov.br/tabx/#/tabelas rel&#x3D;\&quot;noopener noreferrer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;Portal Único Siscomex.&lt;/a&gt;&lt;font color&#x3D;\&quot;red\&quot;&gt;&lt;strong&gt;&lt;br/&gt;(!)&lt;/strong&gt;&lt;/font&gt;É obrigatório informar os atributos &#39;tipo&#39;, &#39;ocrNumero&#39; e &#39;vazio&#39; quando o atributo &#39;operacao&#39; for informado com valor &#39;C&#39; e o atributo &#39;numeroConteiner&#39; for informado.
     *
     * @return tipo
     **/
    @JsonProperty("tipo")
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public DadosContinerUldAcessoVeculo tipo(String tipo) {
        this.tipo = tipo;
        return this;
    }

    /**
     * Captura automática do número do contêiner ou ULD via OCR (Optical Character Recognition).&lt;br/&gt;Domínio:&lt;br/&gt;true - Sim&lt;br/&gt;false - Não&lt;font color&#x3D;\&quot;red\&quot;&gt;&lt;strong&gt;&lt;br/&gt;(!)&lt;/strong&gt;&lt;/font&gt;É obrigatório informar os atributos &#39;tipo&#39;, &#39;ocrNumero&#39; e &#39;vazio&#39; quando o atributo &#39;operacao&#39; for informado com valor &#39;C&#39; e o atributo &#39;numeroConteiner&#39; for informado.
     *
     * @return ocrNumero
     **/
    @JsonProperty("ocrNumero")
    public Boolean isisOcrNumero() {
        return ocrNumero;
    }

    public void setOcrNumero(Boolean ocrNumero) {
        this.ocrNumero = ocrNumero;
    }

    public DadosContinerUldAcessoVeculo ocrNumero(Boolean ocrNumero) {
        this.ocrNumero = ocrNumero;
        return this;
    }

    /**
     * Contêiner vazio.&lt;br/&gt;Domínio:&lt;br/&gt;true - Sim&lt;br/&gt;false - Não&lt;font color&#x3D;\&quot;red\&quot;&gt;&lt;strong&gt;&lt;br/&gt;(!)&lt;/strong&gt;&lt;/font&gt;É obrigatório informar os atributos &#39;tipo&#39;, &#39;ocrNumero&#39; e &#39;vazio&#39; quando o atributo &#39;operacao&#39; for informado com valor &#39;C&#39; e o atributo &#39;numeroConteiner&#39; for informado.
     *
     * @return vazio
     **/
    @JsonProperty("vazio")
    public Boolean isisVazio() {
        return vazio;
    }

    public void setVazio(Boolean vazio) {
        this.vazio = vazio;
    }

    public DadosContinerUldAcessoVeculo vazio(Boolean vazio) {
        this.vazio = vazio;
        return this;
    }

    /**
     * Número Booking&lt;br/&gt;Tamanho: 100
     *
     * @return numeroBooking
     **/
    @JsonProperty("numeroBooking")
    public String getNumeroBooking() {
        return numeroBooking;
    }

    public void setNumeroBooking(String numeroBooking) {
        this.numeroBooking = numeroBooking;
    }

    public DadosContinerUldAcessoVeculo numeroBooking(String numeroBooking) {
        this.numeroBooking = numeroBooking;
        return this;
    }

    /**
     * Lista de Lacres.
     *
     * @return listaLacres
     **/
    @JsonProperty("listaLacres")
    public List<DadosDoLacre> getListaLacres() {
        return listaLacres;
    }

    public void setListaLacres(List<DadosDoLacre> listaLacres) {
        this.listaLacres = listaLacres;
    }

    public DadosContinerUldAcessoVeculo listaLacres(List<DadosDoLacre> listaLacres) {
        this.listaLacres = listaLacres;
        return this;
    }

    public DadosContinerUldAcessoVeculo addListaLacresItem(DadosDoLacre listaLacresItem) {
        this.listaLacres.add(listaLacresItem);
        return this;
    }

    /**
     * Avaria.&lt;br/&gt;Domínio:&lt;br/&gt;true - Sim&lt;br/&gt;false - Não
     *
     * @return avaria
     **/
    @JsonProperty("avaria")
    public Boolean isisAvaria() {
        return avaria;
    }

    public void setAvaria(Boolean avaria) {
        this.avaria = avaria;
    }

    public DadosContinerUldAcessoVeculo avaria(Boolean avaria) {
        this.avaria = avaria;
        return this;
    }

    /**
     * Lista de portos.
     *
     * @return listaPortoDescarregamento
     **/
    @JsonProperty("listaPortoDescarregamento")
    public List<DadosDoPorto> getListaPortoDescarregamento() {
        return listaPortoDescarregamento;
    }

    public void setListaPortoDescarregamento(List<DadosDoPorto> listaPortoDescarregamento) {
        this.listaPortoDescarregamento = listaPortoDescarregamento;
    }

    public DadosContinerUldAcessoVeculo listaPortoDescarregamento(List<DadosDoPorto> listaPortoDescarregamento) {
        this.listaPortoDescarregamento = listaPortoDescarregamento;
        return this;
    }

    public DadosContinerUldAcessoVeculo addListaPortoDescarregamentoItem(DadosDoPorto listaPortoDescarregamentoItem) {
        this.listaPortoDescarregamento.add(listaPortoDescarregamentoItem);
        return this;
    }

    /**
     * Lista de países.
     *
     * @return listaPaisDestinoFinalCarga
     **/
    @JsonProperty("listaPaisDestinoFinalCarga")
    public List<DadosDoPais> getListaPaisDestinoFinalCarga() {
        return listaPaisDestinoFinalCarga;
    }

    public void setListaPaisDestinoFinalCarga(List<DadosDoPais> listaPaisDestinoFinalCarga) {
        this.listaPaisDestinoFinalCarga = listaPaisDestinoFinalCarga;
    }

    public DadosContinerUldAcessoVeculo listaPaisDestinoFinalCarga(List<DadosDoPais> listaPaisDestinoFinalCarga) {
        this.listaPaisDestinoFinalCarga = listaPaisDestinoFinalCarga;
        return this;
    }

    public DadosContinerUldAcessoVeculo addListaPaisDestinoFinalCargaItem(DadosDoPais listaPaisDestinoFinalCargaItem) {
        this.listaPaisDestinoFinalCarga.add(listaPaisDestinoFinalCargaItem);
        return this;
    }

    /**
     * Lista de navios.
     *
     * @return listaNavio
     **/
    @JsonProperty("listaNavio")
    public List<DadosListaNavio> getListaNavio() {
        return listaNavio;
    }

    public void setListaNavio(List<DadosListaNavio> listaNavio) {
        this.listaNavio = listaNavio;
    }

    public DadosContinerUldAcessoVeculo listaNavio(List<DadosListaNavio> listaNavio) {
        this.listaNavio = listaNavio;
        return this;
    }

    public DadosContinerUldAcessoVeculo addListaNavioItem(DadosListaNavio listaNavioItem) {
        this.listaNavio.add(listaNavioItem);
        return this;
    }

    /**
     * Lista de clientes.
     *
     * @return listaCliente
     **/
    @JsonProperty("listaCliente")
    public List<DadosClienteConteinerOuULD> getListaCliente() {
        return listaCliente;
    }

    public void setListaCliente(List<DadosClienteConteinerOuULD> listaCliente) {
        this.listaCliente = listaCliente;
    }

    public DadosContinerUldAcessoVeculo listaCliente(List<DadosClienteConteinerOuULD> listaCliente) {
        this.listaCliente = listaCliente;
        return this;
    }

    public DadosContinerUldAcessoVeculo addListaClienteItem(DadosClienteConteinerOuULD listaClienteItem) {
        this.listaCliente.add(listaClienteItem);
        return this;
    }

    /**
     * CNPJ do estabelecimento onde a carga foi estufada.&lt;br/&gt;Tamanho: 14&lt;br/&gt;Formato: &#39;AAAAAAAAAAAANN&#39;
     *
     * @return cnpjEstabelecimentoEstufagem
     **/
    @JsonProperty("cnpjEstabelecimentoEstufagem")
    public String getCnpjEstabelecimentoEstufagem() {
        return cnpjEstabelecimentoEstufagem;
    }

    public void setCnpjEstabelecimentoEstufagem(String cnpjEstabelecimentoEstufagem) {
        this.cnpjEstabelecimentoEstufagem = cnpjEstabelecimentoEstufagem;
    }

    public DadosContinerUldAcessoVeculo cnpjEstabelecimentoEstufagem(String cnpjEstabelecimentoEstufagem) {
        this.cnpjEstabelecimentoEstufagem = cnpjEstabelecimentoEstufagem;
        return this;
    }

    /**
     * Nome do estabelecimento onde a carga foi estufada.&lt;br/&gt;Tamanho: 200
     *
     * @return nomeEstabelecimentoEstufagem
     **/
    @JsonProperty("nomeEstabelecimentoEstufagem")
    public String getNomeEstabelecimentoEstufagem() {
        return nomeEstabelecimentoEstufagem;
    }

    public void setNomeEstabelecimentoEstufagem(String nomeEstabelecimentoEstufagem) {
        this.nomeEstabelecimentoEstufagem = nomeEstabelecimentoEstufagem;
    }

    public DadosContinerUldAcessoVeculo nomeEstabelecimentoEstufagem(String nomeEstabelecimentoEstufagem) {
        this.nomeEstabelecimentoEstufagem = nomeEstabelecimentoEstufagem;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DadosContinerUldAcessoVeculo {\n" +
                "    idElemento: " + toIndentedString(idElemento) + "\n" +
                "    numeroConteiner: " + toIndentedString(numeroConteiner) + "\n" +
                "    identificacaoUld: " + toIndentedString(identificacaoUld) + "\n" +
                "    tipo: " + toIndentedString(tipo) + "\n" +
                "    ocrNumero: " + toIndentedString(ocrNumero) + "\n" +
                "    vazio: " + toIndentedString(vazio) + "\n" +
                "    numeroBooking: " + toIndentedString(numeroBooking) + "\n" +
                "    listaLacres: " + toIndentedString(listaLacres) + "\n" +
                "    avaria: " + toIndentedString(avaria) + "\n" +
                "    listaPortoDescarregamento: " + toIndentedString(listaPortoDescarregamento) + "\n" +
                "    listaPaisDestinoFinalCarga: " + toIndentedString(listaPaisDestinoFinalCarga) + "\n" +
                "    listaNavio: " + toIndentedString(listaNavio) + "\n" +
                "    listaCliente: " + toIndentedString(listaCliente) + "\n" +
                "    cnpjEstabelecimentoEstufagem: " + toIndentedString(cnpjEstabelecimentoEstufagem) + "\n" +
                "    nomeEstabelecimentoEstufagem: " + toIndentedString(nomeEstabelecimentoEstufagem) + "\n" +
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
