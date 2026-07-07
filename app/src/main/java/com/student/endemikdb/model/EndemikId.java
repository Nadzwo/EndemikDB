package com.student.endemikdb.model;

import com.google.gson.annotations.SerializedName;

public class EndemikId {

    @SerializedName("$oid")
    private String oid;

    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid;
    }
}