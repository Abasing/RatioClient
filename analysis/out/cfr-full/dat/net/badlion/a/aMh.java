/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import net.badlion.a.XG;
import net.badlion.a.amb;
import net.badlion.a.aml;
import net.badlion.a.amq;
import net.badlion.clientcommon.util.Pair;

public class amh {
    private final amb bxk;
    private List<int[]> bxl = new ArrayList<int[]>();
    private List<Pair<aml, int[]>> bxm = new ArrayList<Pair<aml, int[]>>();

    public amh(amb amb2) {
        this.bxk = amb2;
    }

    public amh(amh amh2, amb amb2) {
        this.bxk = amb2;
        this.bxl = amh2.bxl.stream().map(object -> (int[])((int[])object).clone()).collect(Collectors.toList());
        this.bxm = amh2.bxm.stream().map(pair -> Pair.of(pair.getA(), ((int[])pair.getB()).clone())).collect(Collectors.toList());
    }

    public void a(aml aml2, int[] nArray) {
        this.bxm.add(Pair.of(aml2, nArray));
    }

    public void n(int[] nArray) {
        if (!this.bxl.isEmpty()) {
            double d2;
            int[] nArray2 = this.bxl.get(this.bxl.size() - 1);
            if (nArray2[0] == nArray[0] && nArray2[1] == nArray[1] && nArray2[2] == nArray[2]) {
                return;
            }
            if (this.bxl.size() >= 2) {
                int[] nArray3 = this.bxl.get(this.bxl.size() - 2);
                double[] dArray = new double[]{nArray3[0] - nArray2[0], nArray3[1] - nArray2[1], nArray3[2] - nArray2[2]};
                double[] dArray2 = new double[]{nArray3[0] - nArray[0], nArray3[1] - nArray[1], nArray3[2] - nArray[2]};
                for (double[] dArray3 : new double[][]{dArray, dArray2}) {
                    double d3 = Math.sqrt(Math.pow(dArray3[0], 2.0) + Math.pow(dArray3[1], 2.0) + Math.pow(dArray3[2], 2.0));
                    dArray3[0] = dArray3[0] / d3;
                    dArray3[1] = dArray3[1] / d3;
                    dArray3[2] = dArray3[2] / d3;
                }
                if (XG.F(dArray2[0], dArray[0], 0.01) && XG.F(dArray2[1], dArray[1], 0.01) && XG.F(dArray2[2], dArray[2], 0.01)) {
                    nArray2[0] = nArray[0];
                    nArray2[1] = nArray[1];
                    nArray2[2] = nArray[2];
                    return;
                }
            }
            if ((d2 = Math.pow(nArray2[0] - nArray[0], 2.0) + Math.pow(nArray2[1] - nArray[1], 2.0) + Math.pow(nArray2[2] - nArray[2], 2.0)) < 3.61) {
                return;
            }
        }
        this.bxl.add(nArray);
    }

    public List<int[]> aMU() {
        return this.bxl;
    }

    public List<Pair<aml, int[]>> aMV() {
        return this.bxm;
    }

    public amb aMW() {
        return this.bxk;
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.bxl.size());
        for (int[] object : this.bxl) {
            dataOutputStream.writeInt(object[0]);
            dataOutputStream.writeInt(object[1]);
            dataOutputStream.writeInt(object[2]);
        }
        dataOutputStream.writeInt(this.bxm.size());
        for (Pair pair : this.bxm) {
            dataOutputStream.writeInt(((aml)((Object)pair.getA())).ordinal());
            int[] nArray = (int[])pair.getB();
            dataOutputStream.writeInt(nArray[0]);
            dataOutputStream.writeInt(nArray[1]);
            dataOutputStream.writeInt(nArray[2]);
        }
    }

    public static amh a(DataInputStream dataInputStream, amb amb2) {
        int n2;
        int n3;
        int n4;
        amh amh2 = new amh(amb2);
        int n5 = dataInputStream.readInt();
        for (n4 = 0; n4 < n5; ++n4) {
            n3 = dataInputStream.readInt();
            n2 = dataInputStream.readInt();
            int n6 = dataInputStream.readInt();
            amh2.bxl.add(new int[]{n3, n2, n6});
        }
        n4 = dataInputStream.readInt();
        for (n3 = 0; n3 < n4; ++n3) {
            n2 = dataInputStream.readInt();
            aml aml2 = aml.values()[n2];
            int n7 = dataInputStream.readInt();
            int n8 = dataInputStream.readInt();
            int n9 = dataInputStream.readInt();
            amh2.bxm.add(Pair.of(aml2, new int[]{n7, n8, n9}));
        }
        return amh2;
    }

    public boolean b(aml aml2, int[] nArray) {
        return this.bxm.stream().anyMatch(pair -> pair.getA() == aml2 && Arrays.equals((int[])pair.getB(), nArray));
    }

    public int getIndex() {
        return this.bxk.aMh().indexOf(this);
    }

    public amq aMX() {
        return this.bxk.b(this);
    }
}

