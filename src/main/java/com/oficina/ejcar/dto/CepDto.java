package com.oficina.ejcar.dto;

public class CepDto {
    private Long id;
    private String cep;
    private String address_type;
    private String address_name;
    private String address;
    private String state;
    private String district;
    private String lat;
    private String lng;
    private String city;
    private String city_ibge;
    private String ddd;

    @Deprecated
    public CepDto() {
    }

    public CepDto(String cep, String address_type, String address_name, String address, String state, String district,
            String lat, String lng, String city, String city_ibge, String ddd) {
        this.cep = cep;
        this.address_type = address_type;
        this.address_name = address_name;
        this.address = address;
        this.state = state;
        this.district = district;
        this.lat = lat;
        this.lng = lng;
        this.city = city;
        this.city_ibge = city_ibge;
        this.ddd = ddd;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getAddress_type() {
        return address_type;
    }

    public void setAddress_type(String address_type) {
        this.address_type = address_type;
    }

    public String getAddress_name() {
        return address_name;
    }

    public void setAddress_name(String address_name) {
        this.address_name = address_name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLng() {
        return lng;
    }

    public void setLng(String lng) {
        this.lng = lng;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCity_ibge() {
        return city_ibge;
    }

    public void setCity_ibge(String city_ibge) {
        this.city_ibge = city_ibge;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    @Override
    public String toString() {
        return "CepDto [id=" + id + ", cep=" + cep + ", address_type=" + address_type + ", address_name=" + address_name
                + ", address=" + address + ", state=" + state + ", district=" + district + ", lat=" + lat + ", lng="
                + lng + ", city=" + city + ", city_ibge=" + city_ibge + ", ddd=" + ddd + "]";
    }
}
