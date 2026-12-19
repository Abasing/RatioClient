/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import com.mlomb.freetypejni.Face;
import com.mlomb.freetypejni.FreeType;
import com.mlomb.freetypejni.LibraryVersion;
import com.mlomb.freetypejni.Utils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class Library
extends Utils.Pointer {
    public Library(long l2) {
        super(l2);
    }

    public boolean delete() {
        return FreeType.FT_Done_FreeType(this.pointer);
    }

    public Face newFace(String string, int n2) {
        try {
            return this.newFace(Utils.loadFileToByteArray(string), n2);
        }
        catch (IOException iOException) {
            return null;
        }
    }

    public Face newFace(byte[] byArray, int n2) {
        ByteBuffer byteBuffer = Utils.newBuffer(byArray.length);
        byteBuffer.order(ByteOrder.nativeOrder());
        byteBuffer.limit(byteBuffer.position() + byArray.length);
        Utils.fillBuffer(byArray, byteBuffer, byArray.length);
        return this.newFace(byteBuffer, n2);
    }

    public Face newFace(ByteBuffer byteBuffer, int n2) {
        long l2 = FreeType.FT_New_Memory_Face(this.pointer, byteBuffer, byteBuffer.remaining(), n2);
        if (l2 <= 0L) {
            Utils.deleteBuffer(byteBuffer);
            return null;
        }
        return new Face(l2, byteBuffer);
    }

    public LibraryVersion getVersion() {
        return FreeType.FT_Library_Version(this.pointer);
    }
}

