package br.gov.siscomex.portalunico.cctr.model;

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
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DocumentoTransporteCover", propOrder =
        {"identificacaoDocumentoTransporte", "tipoDocumentoTransporte", "dataEmissaoDocumentoTransporte", "numeroRUT", "dadosVeiculoConferem", "dadosUnidadeTransporteConferem", "dadosConteinerConferem", "dadosEmbalagemConferem", "pesoAferido", "motivoNaoPesagem"
        })

@XmlRootElement(name = "DocumentoTransporteCover")
/**
 * Dados dos documentos de transporte
 **/
@ApiModel(description = "Dados dos documentos de transporte")
public class DocumentoTransporteCover {

    @XmlElement(name = "identificacaoDocumentoTransporte")
    @ApiModelProperty(example = "16BR0008093", value = "Identificação do documento de transporte<br>Tamanho mínimo: 5<br>Tamanho Máximo: 15<br>Formato: AAAAAAAAAAAAAAA<br>Obrigatório quando o <code>numeroRUT</code> não for informado. Não deve ser informado junto com o <code>numeroRUT</code>.")
    /**
     * Identificação do documento de transporte<br>Tamanho mínimo: 5<br>Tamanho Máximo: 15<br>Formato: AAAAAAAAAAAAAAA<br>Obrigatório quando o <code>numeroRUT</code> não for informado. Não deve ser informado junto com o <code>numeroRUT</code>.
     **/
    private String identificacaoDocumentoTransporte = null;

    @XmlElement(name = "tipoDocumentoTransporte")
    @ApiModelProperty(example = "1", value = "Tipo do documento de transporte<br>Tamanho: 2<br>Domínio<br>01 - MIC/DTA<br>02 - TIF/DTA<br>03 - DTAI<br>04 - Outros<br>Obrigatório quando o <code>numeroRUT</code> não for informado. Não deve ser informado junto com o <code>numeroRUT</code>.")
    /**
     * Tipo do documento de transporte<br>Tamanho: 2<br>Domínio<br>01 - MIC/DTA<br>02 - TIF/DTA<br>03 - DTAI<br>04 - Outros<br>Obrigatório quando o <code>numeroRUT</code> não for informado. Não deve ser informado junto com o <code>numeroRUT</code>.
     **/
    private Integer tipoDocumentoTransporte = null;

    @XmlElement(name = "dataEmissaoDocumentoTransporte")
    @ApiModelProperty(example = "2018-04-01", value = "Data de emissão do documento de transporte<br>Formato: AAAA-MM-DD<br>Obrigatório quando o <code>numeroRUT</code> não for informado. Não deve ser informado junto com o <code>numeroRUT</code>.")
    /**
     * Data de emissão do documento de transporte<br>Formato: AAAA-MM-DD<br>Obrigatório quando o <code>numeroRUT</code> não for informado. Não deve ser informado junto com o <code>numeroRUT</code>.
     **/
    private String dataEmissaoDocumentoTransporte = null;

    @XmlElement(name = "numeroRUT")
    @ApiModelProperty(example = "24BR000060R", value = "Número do RUT vinculado ao MIC/DTA<br>Tamanho: 11<br>Formato: AAAAAAAAAAA (letras minúsculas são convertidas para maiúsculas)<br>Pode ser informado no lugar de <code>identificacaoDocumentoTransporte</code>, <code>tipoDocumentoTransporte</code> e <code>dataEmissaoDocumentoTransporte</code>. O sistema localiza o MIC/DTA vinculado ao RUT e a operação segue sobre esse documento, com as mesmas validações. Se não houver MIC/DTA vinculado ao RUT, retorna a mensagem CCTR-ER2012.")
    /**
     * Número do RUT vinculado ao MIC/DTA<br>Tamanho: 11<br>Formato: AAAAAAAAAAA (letras minúsculas são convertidas para maiúsculas)<br>Pode ser informado no lugar de <code>identificacaoDocumentoTransporte</code>, <code>tipoDocumentoTransporte</code> e <code>dataEmissaoDocumentoTransporte</code>. O sistema localiza o MIC/DTA vinculado ao RUT e a operação segue sobre esse documento, com as mesmas validações. Se não houver MIC/DTA vinculado ao RUT, retorna a mensagem CCTR-ER2012.
     **/
    private String numeroRUT = null;

    @XmlElement(name = "dadosVeiculoConferem", required = true)
    @ApiModelProperty(example = "N", required = true, value = "Indicador de conferência dos dados do veículo com os dados informados na entrega<br>Domínio: S = Sim, N = Não e NA = Não se aplica")
    /**
     * Indicador de conferência dos dados do veículo com os dados informados na entrega<br>Domínio: S = Sim, N = Não e NA = Não se aplica
     **/
    private String dadosVeiculoConferem = null;

    @XmlElement(name = "dadosUnidadeTransporteConferem", required = true)
    @ApiModelProperty(example = "N", required = true, value = "Indicador de conferência dos dados da unidade de transporte com os dados informados na entrega<br>Domínio: S = Sim, N = Não e NA = Não se aplica")
    /**
     * Indicador de conferência dos dados da unidade de transporte com os dados informados na entrega<br>Domínio: S = Sim, N = Não e NA = Não se aplica
     **/
    private String dadosUnidadeTransporteConferem = null;

    @XmlElement(name = "dadosConteinerConferem", required = true)
    @ApiModelProperty(example = "N", required = true, value = "Indicador de conferência dos dados do contêiner com os dados informados na entrega<br>Domínio: S = Sim, N = Não e NA = Não se aplica")
    /**
     * Indicador de conferência dos dados do contêiner com os dados informados na entrega<br>Domínio: S = Sim, N = Não e NA = Não se aplica
     **/
    private String dadosConteinerConferem = null;

    @XmlElement(name = "dadosEmbalagemConferem", required = true)
    @ApiModelProperty(example = "N", required = true, value = "Indicador de conferência dos dados das embalagens com os dados informados na entrega<br>Domínio: S = Sim, N = Não e NA = Não se aplica")
    /**
     * Indicador de conferência dos dados das embalagens com os dados informados na entrega<br>Domínio: S = Sim, N = Não e NA = Não se aplica
     **/
    private String dadosEmbalagemConferem = null;

    @XmlElement(name = "pesoAferido")
    @ApiModelProperty(example = "100.0", value = "Peso aferido na balança do recinto em Kg.<br>Deve ser informado somente quando há informação de pesagem. Neste caso, é obrigatório.<br>Tamanho: 12.3<br>Formato: NNNNNNNNNNNN.NNN")
    @Valid
    /**
     * Peso aferido na balança do recinto em Kg.<br>Deve ser informado somente quando há informação de pesagem. Neste caso, é obrigatório.<br>Tamanho: 12.3<br>Formato: NNNNNNNNNNNN.NNN
     **/
    private BigDecimal pesoAferido = null;

    @XmlElement(name = "motivoNaoPesagem")
    @ApiModelProperty(example = "Motivo da não realização da pesagem", value = "Motivo da não realização da pesagem<br>Tamanho: 250<br>Deve ser informado somente quando não há informação de pesagem. Neste caso, é obrigatório.")
    /**
     * Motivo da não realização da pesagem<br>Tamanho: 250<br>Deve ser informado somente quando não há informação de pesagem. Neste caso, é obrigatório.
     **/
    private String motivoNaoPesagem = null;

    /**
     * Identificação do documento de transporte&lt;br&gt;Tamanho mínimo: 5&lt;br&gt;Tamanho Máximo: 15&lt;br&gt;Formato: AAAAAAAAAAAAAAA&lt;br&gt;Obrigatório quando o &lt;code&gt;numeroRUT&lt;/code&gt; não for informado. Não deve ser informado junto com o &lt;code&gt;numeroRUT&lt;/code&gt;.
     *
     * @return identificacaoDocumentoTransporte
     **/
    @JsonProperty("identificacaoDocumentoTransporte")
    public String getIdentificacaoDocumentoTransporte() {
        return identificacaoDocumentoTransporte;
    }

    public void setIdentificacaoDocumentoTransporte(String identificacaoDocumentoTransporte) {
        this.identificacaoDocumentoTransporte = identificacaoDocumentoTransporte;
    }

    public DocumentoTransporteCover identificacaoDocumentoTransporte(String identificacaoDocumentoTransporte) {
        this.identificacaoDocumentoTransporte = identificacaoDocumentoTransporte;
        return this;
    }

    /**
     * Tipo do documento de transporte&lt;br&gt;Tamanho: 2&lt;br&gt;Domínio&lt;br&gt;01 - MIC/DTA&lt;br&gt;02 - TIF/DTA&lt;br&gt;03 - DTAI&lt;br&gt;04 - Outros&lt;br&gt;Obrigatório quando o &lt;code&gt;numeroRUT&lt;/code&gt; não for informado. Não deve ser informado junto com o &lt;code&gt;numeroRUT&lt;/code&gt;.
     *
     * @return tipoDocumentoTransporte
     **/
    @JsonProperty("tipoDocumentoTransporte")
    public Integer getTipoDocumentoTransporte() {
        return tipoDocumentoTransporte;
    }

    public void setTipoDocumentoTransporte(Integer tipoDocumentoTransporte) {
        this.tipoDocumentoTransporte = tipoDocumentoTransporte;
    }

    public DocumentoTransporteCover tipoDocumentoTransporte(Integer tipoDocumentoTransporte) {
        this.tipoDocumentoTransporte = tipoDocumentoTransporte;
        return this;
    }

    /**
     * Data de emissão do documento de transporte&lt;br&gt;Formato: AAAA-MM-DD&lt;br&gt;Obrigatório quando o &lt;code&gt;numeroRUT&lt;/code&gt; não for informado. Não deve ser informado junto com o &lt;code&gt;numeroRUT&lt;/code&gt;.
     *
     * @return dataEmissaoDocumentoTransporte
     **/
    @JsonProperty("dataEmissaoDocumentoTransporte")
    public String getDataEmissaoDocumentoTransporte() {
        return dataEmissaoDocumentoTransporte;
    }

    public void setDataEmissaoDocumentoTransporte(String dataEmissaoDocumentoTransporte) {
        this.dataEmissaoDocumentoTransporte = dataEmissaoDocumentoTransporte;
    }

    public DocumentoTransporteCover dataEmissaoDocumentoTransporte(String dataEmissaoDocumentoTransporte) {
        this.dataEmissaoDocumentoTransporte = dataEmissaoDocumentoTransporte;
        return this;
    }

    /**
     * Número do RUT vinculado ao MIC/DTA&lt;br&gt;Tamanho: 11&lt;br&gt;Formato: AAAAAAAAAAA (letras minúsculas são convertidas para maiúsculas)&lt;br&gt;Pode ser informado no lugar de &lt;code&gt;identificacaoDocumentoTransporte&lt;/code&gt;, &lt;code&gt;tipoDocumentoTransporte&lt;/code&gt; e &lt;code&gt;dataEmissaoDocumentoTransporte&lt;/code&gt;. O sistema localiza o MIC/DTA vinculado ao RUT e a operação segue sobre esse documento, com as mesmas validações. Se não houver MIC/DTA vinculado ao RUT, retorna a mensagem CCTR-ER2012.
     *
     * @return numeroRUT
     **/
    @JsonProperty("numeroRUT")
    public String getNumeroRUT() {
        return numeroRUT;
    }

    public void setNumeroRUT(String numeroRUT) {
        this.numeroRUT = numeroRUT;
    }

    public DocumentoTransporteCover numeroRUT(String numeroRUT) {
        this.numeroRUT = numeroRUT;
        return this;
    }

    /**
     * Indicador de conferência dos dados do veículo com os dados informados na entrega&lt;br&gt;Domínio: S &#x3D; Sim, N &#x3D; Não e NA &#x3D; Não se aplica
     *
     * @return dadosVeiculoConferem
     **/
    @JsonProperty("dadosVeiculoConferem")
    @NotNull
    public String getDadosVeiculoConferem() {
        return dadosVeiculoConferem;
    }

    public void setDadosVeiculoConferem(String dadosVeiculoConferem) {
        this.dadosVeiculoConferem = dadosVeiculoConferem;
    }

    public DocumentoTransporteCover dadosVeiculoConferem(String dadosVeiculoConferem) {
        this.dadosVeiculoConferem = dadosVeiculoConferem;
        return this;
    }

    /**
     * Indicador de conferência dos dados da unidade de transporte com os dados informados na entrega&lt;br&gt;Domínio: S &#x3D; Sim, N &#x3D; Não e NA &#x3D; Não se aplica
     *
     * @return dadosUnidadeTransporteConferem
     **/
    @JsonProperty("dadosUnidadeTransporteConferem")
    @NotNull
    public String getDadosUnidadeTransporteConferem() {
        return dadosUnidadeTransporteConferem;
    }

    public void setDadosUnidadeTransporteConferem(String dadosUnidadeTransporteConferem) {
        this.dadosUnidadeTransporteConferem = dadosUnidadeTransporteConferem;
    }

    public DocumentoTransporteCover dadosUnidadeTransporteConferem(String dadosUnidadeTransporteConferem) {
        this.dadosUnidadeTransporteConferem = dadosUnidadeTransporteConferem;
        return this;
    }

    /**
     * Indicador de conferência dos dados do contêiner com os dados informados na entrega&lt;br&gt;Domínio: S &#x3D; Sim, N &#x3D; Não e NA &#x3D; Não se aplica
     *
     * @return dadosConteinerConferem
     **/
    @JsonProperty("dadosConteinerConferem")
    @NotNull
    public String getDadosConteinerConferem() {
        return dadosConteinerConferem;
    }

    public void setDadosConteinerConferem(String dadosConteinerConferem) {
        this.dadosConteinerConferem = dadosConteinerConferem;
    }

    public DocumentoTransporteCover dadosConteinerConferem(String dadosConteinerConferem) {
        this.dadosConteinerConferem = dadosConteinerConferem;
        return this;
    }

    /**
     * Indicador de conferência dos dados das embalagens com os dados informados na entrega&lt;br&gt;Domínio: S &#x3D; Sim, N &#x3D; Não e NA &#x3D; Não se aplica
     *
     * @return dadosEmbalagemConferem
     **/
    @JsonProperty("dadosEmbalagemConferem")
    @NotNull
    public String getDadosEmbalagemConferem() {
        return dadosEmbalagemConferem;
    }

    public void setDadosEmbalagemConferem(String dadosEmbalagemConferem) {
        this.dadosEmbalagemConferem = dadosEmbalagemConferem;
    }

    public DocumentoTransporteCover dadosEmbalagemConferem(String dadosEmbalagemConferem) {
        this.dadosEmbalagemConferem = dadosEmbalagemConferem;
        return this;
    }

    /**
     * Peso aferido na balança do recinto em Kg.&lt;br&gt;Deve ser informado somente quando há informação de pesagem. Neste caso, é obrigatório.&lt;br&gt;Tamanho: 12.3&lt;br&gt;Formato: NNNNNNNNNNNN.NNN
     *
     * @return pesoAferido
     **/
    @JsonProperty("pesoAferido")
    public BigDecimal getPesoAferido() {
        return pesoAferido;
    }

    public void setPesoAferido(BigDecimal pesoAferido) {
        this.pesoAferido = pesoAferido;
    }

    public DocumentoTransporteCover pesoAferido(BigDecimal pesoAferido) {
        this.pesoAferido = pesoAferido;
        return this;
    }

    /**
     * Motivo da não realização da pesagem&lt;br&gt;Tamanho: 250&lt;br&gt;Deve ser informado somente quando não há informação de pesagem. Neste caso, é obrigatório.
     *
     * @return motivoNaoPesagem
     **/
    @JsonProperty("motivoNaoPesagem")
    public String getMotivoNaoPesagem() {
        return motivoNaoPesagem;
    }

    public void setMotivoNaoPesagem(String motivoNaoPesagem) {
        this.motivoNaoPesagem = motivoNaoPesagem;
    }

    public DocumentoTransporteCover motivoNaoPesagem(String motivoNaoPesagem) {
        this.motivoNaoPesagem = motivoNaoPesagem;
        return this;
    }


    @Override
    public String toString() {

        String sb = "class DocumentoTransporteCover {\n" +
                "    identificacaoDocumentoTransporte: " + toIndentedString(identificacaoDocumentoTransporte) + "\n" +
                "    tipoDocumentoTransporte: " + toIndentedString(tipoDocumentoTransporte) + "\n" +
                "    dataEmissaoDocumentoTransporte: " + toIndentedString(dataEmissaoDocumentoTransporte) + "\n" +
                "    numeroRUT: " + toIndentedString(numeroRUT) + "\n" +
                "    dadosVeiculoConferem: " + toIndentedString(dadosVeiculoConferem) + "\n" +
                "    dadosUnidadeTransporteConferem: " + toIndentedString(dadosUnidadeTransporteConferem) + "\n" +
                "    dadosConteinerConferem: " + toIndentedString(dadosConteinerConferem) + "\n" +
                "    dadosEmbalagemConferem: " + toIndentedString(dadosEmbalagemConferem) + "\n" +
                "    pesoAferido: " + toIndentedString(pesoAferido) + "\n" +
                "    motivoNaoPesagem: " + toIndentedString(motivoNaoPesagem) + "\n" +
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
