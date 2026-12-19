/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

public class ModelBed
extends bbo {
    private final bct headPiece;
    private final bct footPiece;
    private final bct[] legs = new bct[4];

    public ModelBed() {
        this.t = 64;
        this.u = 64;
        this.headPiece = new bct(this, 0, 0);
        this.headPiece.a(0.0f, 0.0f, 0.0f, 16, 16, 6, 0.0f);
        this.footPiece = new bct(this, 0, 22);
        this.footPiece.a(0.0f, 0.0f, 0.0f, 16, 16, 6, 0.0f);
        this.legs[0] = new bct(this, 50, 0);
        this.legs[1] = new bct(this, 50, 6);
        this.legs[2] = new bct(this, 50, 12);
        this.legs[3] = new bct(this, 50, 18);
        this.legs[0].a(0.0f, 6.0f, -16.0f, 3, 3, 3);
        this.legs[1].a(0.0f, 6.0f, 0.0f, 3, 3, 3);
        this.legs[2].a(-16.0f, 6.0f, -16.0f, 3, 3, 3);
        this.legs[3].a(-16.0f, 6.0f, 0.0f, 3, 3, 3);
        this.legs[0].f = 1.5707964f;
        this.legs[1].f = 1.5707964f;
        this.legs[2].f = 1.5707964f;
        this.legs[3].f = 1.5707964f;
        this.legs[0].h = 0.0f;
        this.legs[1].h = 1.5707964f;
        this.legs[2].h = 4.712389f;
        this.legs[3].h = (float)Math.PI;
    }

    public int getModelVersion() {
        return 51;
    }

    public void render() {
        this.headPiece.a(0.0625f);
        this.footPiece.a(0.0625f);
        this.legs[0].a(0.0625f);
        this.legs[1].a(0.0625f);
        this.legs[2].a(0.0625f);
        this.legs[3].a(0.0625f);
    }

    public void preparePiece(boolean bl2) {
        this.headPiece.j = bl2;
        this.footPiece.j = !bl2;
        this.legs[0].j = !bl2;
        this.legs[1].j = bl2;
        this.legs[2].j = !bl2;
        this.legs[3].j = bl2;
    }
}

