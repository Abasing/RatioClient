/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import com.mlomb.freetypejni.FreeTypeConstants;

public class SizeRequest {
    private int type;
    private long width;
    private long height;
    private int horiResolution;
    private int vertResolution;

    public SizeRequest(FreeTypeConstants.FT_Size_Request_Type fT_Size_Request_Type, long l2, long l3, int n2, int n3) {
        this.type = fT_Size_Request_Type.ordinal();
        this.width = l2;
        this.height = l3;
        this.horiResolution = n2;
        this.vertResolution = n3;
    }

    public FreeTypeConstants.FT_Size_Request_Type getType() {
        return FreeTypeConstants.FT_Size_Request_Type.values()[this.type];
    }

    public long getWidth() {
        return this.width;
    }

    public long getHeight() {
        return this.height;
    }

    public int getVertResolution() {
        return this.vertResolution;
    }

    public int getHoriResolution() {
        return this.horiResolution;
    }

    public void setType(FreeTypeConstants.FT_Size_Request_Type fT_Size_Request_Type) {
        this.type = fT_Size_Request_Type.ordinal();
    }

    public void setWidth(long l2) {
        this.width = l2;
    }

    public void setHeight(long l2) {
        this.height = l2;
    }

    public void setHoriResolution(int n2) {
        this.horiResolution = n2;
    }

    public void setVertResolution(int n2) {
        this.vertResolution = n2;
    }
}

