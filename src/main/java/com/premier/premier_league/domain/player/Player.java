package com.premier.premier_league.domain.player;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="players_stats")
public class Player {
    @Id
    @Column(name = "name", unique = true)
    private String name;
    private String nation;
    private String pos;
    private Integer age;
    private Integer mp;
    private Integer starts;
    private Float min;
    private Float gls;
    private Float ast;
    private Float pk;
    private Float crdy;
    private Float crdr;
    private Float xg;
    private Float xag;
    private String team;

    public Player() {
    }

    public Player(String name) {
        this.name = name;
    }

    public Player(String name, String nation, String pos, Integer age, Integer mp, Integer starts, Float min, Float gls, Float ast, Float pk, Float crdy, Float crdr, Float xg, Float xag, String team) {
        this.name = name;
        this.nation = nation;
        this.pos = pos;
        this.age = age;
        this.mp = mp;
        this.starts = starts;
        this.min = min;
        this.gls = gls;
        this.ast = ast;
        this.pk = pk;
        this.crdy = crdy;
        this.crdr = crdr;
        this.xg = xg;
        this.xag = xag;
        this.team = team;
    }

    public String getName() {
        return name;
    }

    public String getNation() {
        return nation;
    }

    public String getPos() {
        return pos;
    }

    public Integer getAge() {
        return age;
    }

    public Integer getMp() {
        return mp;
    }

    public Integer getStarts() {
        return starts;
    }

    public Float getMin() {
        return min;
    }

    public Float getGls() {
        return gls;
    }

    public Float getAst() {
        return ast;
    }

    public Float getPk() {
        return pk;
    }

    public Float getCrdy() {
        return crdy;
    }

    public Float getCrdr() {
        return crdr;
    }

    public Float getXg() {
        return xg;
    }

    public Float getXag() {
        return xag;
    }

    public String getTeam() {
        return team;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNation(String nation) {
        this.nation = nation;
    }

    public void setPos(String pos) {
        this.pos = pos;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setMp(Integer mp) {
        this.mp = mp;
    }

    public void setStarts(Integer starts) {
        this.starts = starts;
    }

    public void setMin(Float min) {
        this.min = min;
    }

    public void setGls(Float gls) {
        this.gls = gls;
    }

    public void setAst(Float ast) {
        this.ast = ast;
    }

    public void setPk(Float pk) {
        this.pk = pk;
    }

    public void setCrdy(Float crdy) {
        this.crdy = crdy;
    }

    public void setCrdr(Float crdr) {
        this.crdr = crdr;
    }

    public void setXg(Float xg) {
        this.xg = xg;
    }

    public void setXag(Float xag) {
        this.xag = xag;
    }

    public void setTeam(String team) {
        this.team = team;
    }
}
