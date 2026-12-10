package br.gov.siscomex.portalunico.remx.model;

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
@XmlType(name = "EventosContainer", propOrder =
        {"eventos001", "eventos002", "eventos003", "eventos004", "eventos005", "eventos006", "eventos007", "eventos008", "eventos009", "eventos010", "eventos011", "eventos012", "eventos013", "eventos014", "eventos015", "eventos016", "eventos017", "eventos018", "eventos019", "eventos020", "eventos021", "eventos022", "eventos023", "eventos024", "eventos025", "eventos026", "eventos027", "eventos028"
        })

@XmlRootElement(name = "EventosContainer")
public class EventosContainer {

    @XmlElement(name = "eventos001")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento001DTO> eventos001 = null;

    @XmlElement(name = "eventos002")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento002DTO> eventos002 = null;

    @XmlElement(name = "eventos003")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento003DTO> eventos003 = null;

    @XmlElement(name = "eventos004")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento004DTO> eventos004 = null;

    @XmlElement(name = "eventos005")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento005DTO> eventos005 = null;

    @XmlElement(name = "eventos006")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento006DTO> eventos006 = null;

    @XmlElement(name = "eventos007")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento007DTO> eventos007 = null;

    @XmlElement(name = "eventos008")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento008DTO> eventos008 = null;

    @XmlElement(name = "eventos009")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento009DTO> eventos009 = null;

    @XmlElement(name = "eventos010")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento010DTO> eventos010 = null;

    @XmlElement(name = "eventos011")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento011DTO> eventos011 = null;

    @XmlElement(name = "eventos012")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento012DTO> eventos012 = null;

    @XmlElement(name = "eventos013")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento013DTO> eventos013 = null;

    @XmlElement(name = "eventos014")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento014DTO> eventos014 = null;

    @XmlElement(name = "eventos015")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento015DTO> eventos015 = null;

    @XmlElement(name = "eventos016")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento016DTO> eventos016 = null;

    @XmlElement(name = "eventos017")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento017DTO> eventos017 = null;

    @XmlElement(name = "eventos018")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento018DTO> eventos018 = null;

    @XmlElement(name = "eventos019")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento019DTO> eventos019 = null;

    @XmlElement(name = "eventos020")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento020DTO> eventos020 = null;

    @XmlElement(name = "eventos021")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento021DTO> eventos021 = null;

    @XmlElement(name = "eventos022")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento022DTO> eventos022 = null;

    @XmlElement(name = "eventos023")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento023DTO> eventos023 = null;

    @XmlElement(name = "eventos024")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento024DTO> eventos024 = null;

    @XmlElement(name = "eventos025")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento025DTO> eventos025 = null;

    @XmlElement(name = "eventos026")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento026DTO> eventos026 = null;

    @XmlElement(name = "eventos027")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento027DTO> eventos027 = null;

    @XmlElement(name = "eventos028")
    @ApiModelProperty(value = "")
    @Valid
    private List<Evento028DTO> eventos028 = null;

    /**
     * Get eventos001
     *
     * @return eventos001
     **/
    @JsonProperty("eventos001")
    public List<Evento001DTO> getEventos001() {
        return eventos001;
    }

    public void setEventos001(List<Evento001DTO> eventos001) {
        this.eventos001 = eventos001;
    }

    public EventosContainer eventos001(List<Evento001DTO> eventos001) {
        this.eventos001 = eventos001;
        return this;
    }

    public EventosContainer addEventos001Item(Evento001DTO eventos001Item) {
        this.eventos001.add(eventos001Item);
        return this;
    }

    /**
     * Get eventos002
     *
     * @return eventos002
     **/
    @JsonProperty("eventos002")
    public List<Evento002DTO> getEventos002() {
        return eventos002;
    }

    public void setEventos002(List<Evento002DTO> eventos002) {
        this.eventos002 = eventos002;
    }

    public EventosContainer eventos002(List<Evento002DTO> eventos002) {
        this.eventos002 = eventos002;
        return this;
    }

    public EventosContainer addEventos002Item(Evento002DTO eventos002Item) {
        this.eventos002.add(eventos002Item);
        return this;
    }

    /**
     * Get eventos003
     *
     * @return eventos003
     **/
    @JsonProperty("eventos003")
    public List<Evento003DTO> getEventos003() {
        return eventos003;
    }

    public void setEventos003(List<Evento003DTO> eventos003) {
        this.eventos003 = eventos003;
    }

    public EventosContainer eventos003(List<Evento003DTO> eventos003) {
        this.eventos003 = eventos003;
        return this;
    }

    public EventosContainer addEventos003Item(Evento003DTO eventos003Item) {
        this.eventos003.add(eventos003Item);
        return this;
    }

    /**
     * Get eventos004
     *
     * @return eventos004
     **/
    @JsonProperty("eventos004")
    public List<Evento004DTO> getEventos004() {
        return eventos004;
    }

    public void setEventos004(List<Evento004DTO> eventos004) {
        this.eventos004 = eventos004;
    }

    public EventosContainer eventos004(List<Evento004DTO> eventos004) {
        this.eventos004 = eventos004;
        return this;
    }

    public EventosContainer addEventos004Item(Evento004DTO eventos004Item) {
        this.eventos004.add(eventos004Item);
        return this;
    }

    /**
     * Get eventos005
     *
     * @return eventos005
     **/
    @JsonProperty("eventos005")
    public List<Evento005DTO> getEventos005() {
        return eventos005;
    }

    public void setEventos005(List<Evento005DTO> eventos005) {
        this.eventos005 = eventos005;
    }

    public EventosContainer eventos005(List<Evento005DTO> eventos005) {
        this.eventos005 = eventos005;
        return this;
    }

    public EventosContainer addEventos005Item(Evento005DTO eventos005Item) {
        this.eventos005.add(eventos005Item);
        return this;
    }

    /**
     * Get eventos006
     *
     * @return eventos006
     **/
    @JsonProperty("eventos006")
    public List<Evento006DTO> getEventos006() {
        return eventos006;
    }

    public void setEventos006(List<Evento006DTO> eventos006) {
        this.eventos006 = eventos006;
    }

    public EventosContainer eventos006(List<Evento006DTO> eventos006) {
        this.eventos006 = eventos006;
        return this;
    }

    public EventosContainer addEventos006Item(Evento006DTO eventos006Item) {
        this.eventos006.add(eventos006Item);
        return this;
    }

    /**
     * Get eventos007
     *
     * @return eventos007
     **/
    @JsonProperty("eventos007")
    public List<Evento007DTO> getEventos007() {
        return eventos007;
    }

    public void setEventos007(List<Evento007DTO> eventos007) {
        this.eventos007 = eventos007;
    }

    public EventosContainer eventos007(List<Evento007DTO> eventos007) {
        this.eventos007 = eventos007;
        return this;
    }

    public EventosContainer addEventos007Item(Evento007DTO eventos007Item) {
        this.eventos007.add(eventos007Item);
        return this;
    }

    /**
     * Get eventos008
     *
     * @return eventos008
     **/
    @JsonProperty("eventos008")
    public List<Evento008DTO> getEventos008() {
        return eventos008;
    }

    public void setEventos008(List<Evento008DTO> eventos008) {
        this.eventos008 = eventos008;
    }

    public EventosContainer eventos008(List<Evento008DTO> eventos008) {
        this.eventos008 = eventos008;
        return this;
    }

    public EventosContainer addEventos008Item(Evento008DTO eventos008Item) {
        this.eventos008.add(eventos008Item);
        return this;
    }

    /**
     * Get eventos009
     *
     * @return eventos009
     **/
    @JsonProperty("eventos009")
    public List<Evento009DTO> getEventos009() {
        return eventos009;
    }

    public void setEventos009(List<Evento009DTO> eventos009) {
        this.eventos009 = eventos009;
    }

    public EventosContainer eventos009(List<Evento009DTO> eventos009) {
        this.eventos009 = eventos009;
        return this;
    }

    public EventosContainer addEventos009Item(Evento009DTO eventos009Item) {
        this.eventos009.add(eventos009Item);
        return this;
    }

    /**
     * Get eventos010
     *
     * @return eventos010
     **/
    @JsonProperty("eventos010")
    public List<Evento010DTO> getEventos010() {
        return eventos010;
    }

    public void setEventos010(List<Evento010DTO> eventos010) {
        this.eventos010 = eventos010;
    }

    public EventosContainer eventos010(List<Evento010DTO> eventos010) {
        this.eventos010 = eventos010;
        return this;
    }

    public EventosContainer addEventos010Item(Evento010DTO eventos010Item) {
        this.eventos010.add(eventos010Item);
        return this;
    }

    /**
     * Get eventos011
     *
     * @return eventos011
     **/
    @JsonProperty("eventos011")
    public List<Evento011DTO> getEventos011() {
        return eventos011;
    }

    public void setEventos011(List<Evento011DTO> eventos011) {
        this.eventos011 = eventos011;
    }

    public EventosContainer eventos011(List<Evento011DTO> eventos011) {
        this.eventos011 = eventos011;
        return this;
    }

    public EventosContainer addEventos011Item(Evento011DTO eventos011Item) {
        this.eventos011.add(eventos011Item);
        return this;
    }

    /**
     * Get eventos012
     *
     * @return eventos012
     **/
    @JsonProperty("eventos012")
    public List<Evento012DTO> getEventos012() {
        return eventos012;
    }

    public void setEventos012(List<Evento012DTO> eventos012) {
        this.eventos012 = eventos012;
    }

    public EventosContainer eventos012(List<Evento012DTO> eventos012) {
        this.eventos012 = eventos012;
        return this;
    }

    public EventosContainer addEventos012Item(Evento012DTO eventos012Item) {
        this.eventos012.add(eventos012Item);
        return this;
    }

    /**
     * Get eventos013
     *
     * @return eventos013
     **/
    @JsonProperty("eventos013")
    public List<Evento013DTO> getEventos013() {
        return eventos013;
    }

    public void setEventos013(List<Evento013DTO> eventos013) {
        this.eventos013 = eventos013;
    }

    public EventosContainer eventos013(List<Evento013DTO> eventos013) {
        this.eventos013 = eventos013;
        return this;
    }

    public EventosContainer addEventos013Item(Evento013DTO eventos013Item) {
        this.eventos013.add(eventos013Item);
        return this;
    }

    /**
     * Get eventos014
     *
     * @return eventos014
     **/
    @JsonProperty("eventos014")
    public List<Evento014DTO> getEventos014() {
        return eventos014;
    }

    public void setEventos014(List<Evento014DTO> eventos014) {
        this.eventos014 = eventos014;
    }

    public EventosContainer eventos014(List<Evento014DTO> eventos014) {
        this.eventos014 = eventos014;
        return this;
    }

    public EventosContainer addEventos014Item(Evento014DTO eventos014Item) {
        this.eventos014.add(eventos014Item);
        return this;
    }

    /**
     * Get eventos015
     *
     * @return eventos015
     **/
    @JsonProperty("eventos015")
    public List<Evento015DTO> getEventos015() {
        return eventos015;
    }

    public void setEventos015(List<Evento015DTO> eventos015) {
        this.eventos015 = eventos015;
    }

    public EventosContainer eventos015(List<Evento015DTO> eventos015) {
        this.eventos015 = eventos015;
        return this;
    }

    public EventosContainer addEventos015Item(Evento015DTO eventos015Item) {
        this.eventos015.add(eventos015Item);
        return this;
    }

    /**
     * Get eventos016
     *
     * @return eventos016
     **/
    @JsonProperty("eventos016")
    public List<Evento016DTO> getEventos016() {
        return eventos016;
    }

    public void setEventos016(List<Evento016DTO> eventos016) {
        this.eventos016 = eventos016;
    }

    public EventosContainer eventos016(List<Evento016DTO> eventos016) {
        this.eventos016 = eventos016;
        return this;
    }

    public EventosContainer addEventos016Item(Evento016DTO eventos016Item) {
        this.eventos016.add(eventos016Item);
        return this;
    }

    /**
     * Get eventos017
     *
     * @return eventos017
     **/
    @JsonProperty("eventos017")
    public List<Evento017DTO> getEventos017() {
        return eventos017;
    }

    public void setEventos017(List<Evento017DTO> eventos017) {
        this.eventos017 = eventos017;
    }

    public EventosContainer eventos017(List<Evento017DTO> eventos017) {
        this.eventos017 = eventos017;
        return this;
    }

    public EventosContainer addEventos017Item(Evento017DTO eventos017Item) {
        this.eventos017.add(eventos017Item);
        return this;
    }

    /**
     * Get eventos018
     *
     * @return eventos018
     **/
    @JsonProperty("eventos018")
    public List<Evento018DTO> getEventos018() {
        return eventos018;
    }

    public void setEventos018(List<Evento018DTO> eventos018) {
        this.eventos018 = eventos018;
    }

    public EventosContainer eventos018(List<Evento018DTO> eventos018) {
        this.eventos018 = eventos018;
        return this;
    }

    public EventosContainer addEventos018Item(Evento018DTO eventos018Item) {
        this.eventos018.add(eventos018Item);
        return this;
    }

    /**
     * Get eventos019
     *
     * @return eventos019
     **/
    @JsonProperty("eventos019")
    public List<Evento019DTO> getEventos019() {
        return eventos019;
    }

    public void setEventos019(List<Evento019DTO> eventos019) {
        this.eventos019 = eventos019;
    }

    public EventosContainer eventos019(List<Evento019DTO> eventos019) {
        this.eventos019 = eventos019;
        return this;
    }

    public EventosContainer addEventos019Item(Evento019DTO eventos019Item) {
        this.eventos019.add(eventos019Item);
        return this;
    }

    /**
     * Get eventos020
     *
     * @return eventos020
     **/
    @JsonProperty("eventos020")
    public List<Evento020DTO> getEventos020() {
        return eventos020;
    }

    public void setEventos020(List<Evento020DTO> eventos020) {
        this.eventos020 = eventos020;
    }

    public EventosContainer eventos020(List<Evento020DTO> eventos020) {
        this.eventos020 = eventos020;
        return this;
    }

    public EventosContainer addEventos020Item(Evento020DTO eventos020Item) {
        this.eventos020.add(eventos020Item);
        return this;
    }

    /**
     * Get eventos021
     *
     * @return eventos021
     **/
    @JsonProperty("eventos021")
    public List<Evento021DTO> getEventos021() {
        return eventos021;
    }

    public void setEventos021(List<Evento021DTO> eventos021) {
        this.eventos021 = eventos021;
    }

    public EventosContainer eventos021(List<Evento021DTO> eventos021) {
        this.eventos021 = eventos021;
        return this;
    }

    public EventosContainer addEventos021Item(Evento021DTO eventos021Item) {
        this.eventos021.add(eventos021Item);
        return this;
    }

    /**
     * Get eventos022
     *
     * @return eventos022
     **/
    @JsonProperty("eventos022")
    public List<Evento022DTO> getEventos022() {
        return eventos022;
    }

    public void setEventos022(List<Evento022DTO> eventos022) {
        this.eventos022 = eventos022;
    }

    public EventosContainer eventos022(List<Evento022DTO> eventos022) {
        this.eventos022 = eventos022;
        return this;
    }

    public EventosContainer addEventos022Item(Evento022DTO eventos022Item) {
        this.eventos022.add(eventos022Item);
        return this;
    }

    /**
     * Get eventos023
     *
     * @return eventos023
     **/
    @JsonProperty("eventos023")
    public List<Evento023DTO> getEventos023() {
        return eventos023;
    }

    public void setEventos023(List<Evento023DTO> eventos023) {
        this.eventos023 = eventos023;
    }

    public EventosContainer eventos023(List<Evento023DTO> eventos023) {
        this.eventos023 = eventos023;
        return this;
    }

    public EventosContainer addEventos023Item(Evento023DTO eventos023Item) {
        this.eventos023.add(eventos023Item);
        return this;
    }

    /**
     * Get eventos024
     *
     * @return eventos024
     **/
    @JsonProperty("eventos024")
    public List<Evento024DTO> getEventos024() {
        return eventos024;
    }

    public void setEventos024(List<Evento024DTO> eventos024) {
        this.eventos024 = eventos024;
    }

    public EventosContainer eventos024(List<Evento024DTO> eventos024) {
        this.eventos024 = eventos024;
        return this;
    }

    public EventosContainer addEventos024Item(Evento024DTO eventos024Item) {
        this.eventos024.add(eventos024Item);
        return this;
    }

    /**
     * Get eventos025
     *
     * @return eventos025
     **/
    @JsonProperty("eventos025")
    public List<Evento025DTO> getEventos025() {
        return eventos025;
    }

    public void setEventos025(List<Evento025DTO> eventos025) {
        this.eventos025 = eventos025;
    }

    public EventosContainer eventos025(List<Evento025DTO> eventos025) {
        this.eventos025 = eventos025;
        return this;
    }

    public EventosContainer addEventos025Item(Evento025DTO eventos025Item) {
        this.eventos025.add(eventos025Item);
        return this;
    }

    /**
     * Get eventos026
     *
     * @return eventos026
     **/
    @JsonProperty("eventos026")
    public List<Evento026DTO> getEventos026() {
        return eventos026;
    }

    public void setEventos026(List<Evento026DTO> eventos026) {
        this.eventos026 = eventos026;
    }

    public EventosContainer eventos026(List<Evento026DTO> eventos026) {
        this.eventos026 = eventos026;
        return this;
    }

    public EventosContainer addEventos026Item(Evento026DTO eventos026Item) {
        this.eventos026.add(eventos026Item);
        return this;
    }

    /**
     * Get eventos027
     *
     * @return eventos027
     **/
    @JsonProperty("eventos027")
    public List<Evento027DTO> getEventos027() {
        return eventos027;
    }

    public void setEventos027(List<Evento027DTO> eventos027) {
        this.eventos027 = eventos027;
    }

    public EventosContainer eventos027(List<Evento027DTO> eventos027) {
        this.eventos027 = eventos027;
        return this;
    }

    public EventosContainer addEventos027Item(Evento027DTO eventos027Item) {
        this.eventos027.add(eventos027Item);
        return this;
    }

    /**
     * Get eventos028
     *
     * @return eventos028
     **/
    @JsonProperty("eventos028")
    public List<Evento028DTO> getEventos028() {
        return eventos028;
    }

    public void setEventos028(List<Evento028DTO> eventos028) {
        this.eventos028 = eventos028;
    }

    public EventosContainer eventos028(List<Evento028DTO> eventos028) {
        this.eventos028 = eventos028;
        return this;
    }

    public EventosContainer addEventos028Item(Evento028DTO eventos028Item) {
        this.eventos028.add(eventos028Item);
        return this;
    }


    @Override
    public String toString() {

        String sb = "class EventosContainer {\n" +
                "    eventos001: " + toIndentedString(eventos001) + "\n" +
                "    eventos002: " + toIndentedString(eventos002) + "\n" +
                "    eventos003: " + toIndentedString(eventos003) + "\n" +
                "    eventos004: " + toIndentedString(eventos004) + "\n" +
                "    eventos005: " + toIndentedString(eventos005) + "\n" +
                "    eventos006: " + toIndentedString(eventos006) + "\n" +
                "    eventos007: " + toIndentedString(eventos007) + "\n" +
                "    eventos008: " + toIndentedString(eventos008) + "\n" +
                "    eventos009: " + toIndentedString(eventos009) + "\n" +
                "    eventos010: " + toIndentedString(eventos010) + "\n" +
                "    eventos011: " + toIndentedString(eventos011) + "\n" +
                "    eventos012: " + toIndentedString(eventos012) + "\n" +
                "    eventos013: " + toIndentedString(eventos013) + "\n" +
                "    eventos014: " + toIndentedString(eventos014) + "\n" +
                "    eventos015: " + toIndentedString(eventos015) + "\n" +
                "    eventos016: " + toIndentedString(eventos016) + "\n" +
                "    eventos017: " + toIndentedString(eventos017) + "\n" +
                "    eventos018: " + toIndentedString(eventos018) + "\n" +
                "    eventos019: " + toIndentedString(eventos019) + "\n" +
                "    eventos020: " + toIndentedString(eventos020) + "\n" +
                "    eventos021: " + toIndentedString(eventos021) + "\n" +
                "    eventos022: " + toIndentedString(eventos022) + "\n" +
                "    eventos023: " + toIndentedString(eventos023) + "\n" +
                "    eventos024: " + toIndentedString(eventos024) + "\n" +
                "    eventos025: " + toIndentedString(eventos025) + "\n" +
                "    eventos026: " + toIndentedString(eventos026) + "\n" +
                "    eventos027: " + toIndentedString(eventos027) + "\n" +
                "    eventos028: " + toIndentedString(eventos028) + "\n" +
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
