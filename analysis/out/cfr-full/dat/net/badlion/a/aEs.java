/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import org.lwjgl.BufferUtils;

public class aes {
    private static final int MAP_SIZE = 256;
    private final int[][] aYN = new int[256][];
    private IntBuffer aYO;
    private ByteBuffer aYP;
    private int count = 0;

    public aes() {
        this(8);
    }

    public aes(int n2) {
        this.aYO = BufferUtils.createIntBuffer((int)(n2 * 3));
        this.aYP = BufferUtils.createByteBuffer((int)(n2 * 6));
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.count);
        for (int i2 = 0; i2 < this.count; ++i2) {
            dataOutputStream.writeInt(this.aYO.get(i2 * 3));
            dataOutputStream.writeInt(this.aYO.get(i2 * 3 + 1));
            dataOutputStream.writeInt(this.aYO.get(i2 * 3 + 2));
            dataOutputStream.writeByte(this.aYP.get(i2 * 6));
            dataOutputStream.writeByte(this.aYP.get(i2 * 6 + 1));
            dataOutputStream.writeByte(this.aYP.get(i2 * 6 + 2));
            dataOutputStream.writeByte(this.aYP.get(i2 * 6 + 3));
            dataOutputStream.writeByte(this.aYP.get(i2 * 6 + 4));
            dataOutputStream.writeByte(this.aYP.get(i2 * 6 + 5));
        }
    }

    public static aes d(DataInputStream dataInputStream) {
        int n2 = dataInputStream.readInt();
        aes aes2 = new aes(n2);
        aes2.count = n2;
        for (int i2 = 0; i2 < n2; ++i2) {
            aes2.a(i2, dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte());
        }
        return aes2;
    }

    public int a(int n2, int n3, int n4, byte by2, byte by3, byte by4, byte by5, byte by6, byte by7) {
        int n5 = this.d(n2, n3, n4, by2, by3, by4, by5, by6, by7);
        if (n5 != -1) {
            return n5;
        }
        n5 = this.count++;
        this.a(n5, n2, n3, n4, by2, by3, by4, by5, by6, by7);
        return n5;
    }

    private void a(int n2, int n3, int n4, int n5, byte by2, byte by3, byte by4, byte by5, byte by6, byte by7) {
        this.eC(n2);
        this.aYO.put(n2 * 3, n3);
        this.aYO.put(n2 * 3 + 1, n4);
        this.aYO.put(n2 * 3 + 2, n5);
        this.aYP.put(n2 * 6, by2);
        this.aYP.put(n2 * 6 + 1, by3);
        this.aYP.put(n2 * 6 + 2, by4);
        this.aYP.put(n2 * 6 + 3, by5);
        this.aYP.put(n2 * 6 + 4, by6);
        this.aYP.put(n2 * 6 + 5, by7);
        int n6 = aes.b(n3, n4, n5, by2, by3, by4, by5, by6, by7);
        int[] nArray = this.aYN[n6];
        if (nArray == null) {
            nArray = new int[]{n2};
        } else {
            nArray = Arrays.copyOf(nArray, nArray.length + 1);
            nArray[nArray.length - 1] = n2;
        }
        this.aYN[n6] = nArray;
    }

    private static int b(int n2, int n3, int n4, byte by2, byte by3, byte by4, byte by5, byte by6, byte by7) {
        int n5 = n2;
        n5 = 31 * n5 + n3;
        n5 = 31 * n5 + n4;
        n5 = 31 * n5 + by2;
        n5 = 31 * n5 + by3;
        n5 = 31 * n5 + by4;
        n5 = 31 * n5 + by5;
        n5 = 31 * n5 + by6;
        n5 = 31 * n5 + by7;
        n5 ^= n5 >> 16;
        n5 *= 2146121005;
        n5 ^= n5 >> 15;
        n5 *= -2073254261;
        n5 ^= n5 >> 16;
        return n5 & 0xFF;
    }

    private void eC(int n2) {
        if (n2 * 3 + 3 > this.aYO.capacity()) {
            this.eD(n2 * 3 + 3 - this.aYO.capacity() + 1);
        }
        if (n2 * 6 + 6 > this.aYP.capacity()) {
            this.eE(n2 * 6 + 6 - this.aYP.capacity() + 1);
        }
    }

    private void eD(int n2) {
        int n3 = Math.max(this.aYO.capacity() >> 1, n2);
        IntBuffer intBuffer = BufferUtils.createIntBuffer((int)(this.aYO.capacity() + n3));
        intBuffer.put(this.aYO);
        intBuffer.flip();
        intBuffer.limit(intBuffer.capacity());
        this.aYO = intBuffer;
    }

    private void eE(int n2) {
        int n3 = Math.max(this.aYP.capacity() >> 1, n2);
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)(this.aYP.capacity() + n3));
        byteBuffer.put(this.aYP);
        byteBuffer.flip();
        byteBuffer.limit(byteBuffer.capacity());
        this.aYP = byteBuffer;
    }

    public boolean c(int n2, int n3, int n4, byte by2, byte by3, byte by4, byte by5, byte by6, byte by7) {
        return this.d(n2, n3, n4, by2, by3, by4, by5, by6, by7) != -1;
    }

    public int d(int n2, int n3, int n4, byte by2, byte by3, byte by4, byte by5, byte by6, byte by7) {
        int n5 = aes.b(n2, n3, n4, by2, by3, by4, by5, by6, by7);
        int[] nArray = this.aYN[n5];
        if (nArray == null) {
            return -1;
        }
        for (int n6 : nArray) {
            if (this.aYO.get(n6 * 3) != n2 || this.aYO.get(n6 * 3 + 1) != n3 || this.aYO.get(n6 * 3 + 2) != n4 || this.aYP.get(n6 * 6) != by2 || this.aYP.get(n6 * 6 + 1) != by3 || this.aYP.get(n6 * 6 + 2) != by4 || this.aYP.get(n6 * 6 + 3) != by5 || this.aYP.get(n6 * 6 + 4) != by6 || this.aYP.get(n6 * 6 + 5) != by7) continue;
            return n6;
        }
        return -1;
    }

    public int eF(int n2) {
        return this.aYO.get(n2 * 3);
    }

    public int eG(int n2) {
        return this.aYO.get(n2 * 3 + 1);
    }

    public int eH(int n2) {
        return this.aYO.get(n2 * 3 + 2);
    }

    public byte eI(int n2) {
        return this.aYP.get(n2 * 6);
    }

    public byte eJ(int n2) {
        return this.aYP.get(n2 * 6 + 1);
    }

    public byte eK(int n2) {
        return this.aYP.get(n2 * 6 + 2);
    }

    public byte eL(int n2) {
        return this.aYP.get(n2 * 6 + 3);
    }

    public byte eM(int n2) {
        return this.aYP.get(n2 * 6 + 4);
    }

    public byte eN(int n2) {
        return this.aYP.get(n2 * 6 + 5);
    }

    public int getSize() {
        return this.count;
    }
}

