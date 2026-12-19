/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class XF {
    public static final XF[] aOl = new XF[64];
    public static final XF aOm = new XF(0, 0);
    public static final XF aOn = new XF(1, 8368696);
    public static final XF aOo = new XF(2, 16247203);
    public static final XF aOp = new XF(3, 0xC7C7C7);
    public static final XF aOq = new XF(4, 0xFF0000);
    public static final XF aOr = new XF(5, 0xA0A0FF);
    public static final XF aOs = new XF(6, 0xA7A7A7);
    public static final XF aOt = new XF(7, 31744);
    public static final XF aOu = new XF(8, 0xFFFFFF);
    public static final XF aOv = new XF(9, 10791096);
    public static final XF aOw = new XF(10, 9923917);
    public static final XF aOx = new XF(11, 0x707070);
    public static final XF aOy = new XF(12, 0x4040FF);
    public static final XF aOz = new XF(13, 9402184);
    public static final XF aOA = new XF(14, 0xFFFCF5);
    public static final XF aOB = new XF(15, 14188339);
    public static final XF aOC = new XF(16, 11685080);
    public static final XF aOD = new XF(17, 6724056);
    public static final XF aOE = new XF(18, 0xE5E533);
    public static final XF aOF = new XF(19, 8375321);
    public static final XF aOG = new XF(20, 15892389);
    public static final XF aOH = new XF(21, 0x4C4C4C);
    public static final XF aOI = new XF(22, 0x999999);
    public static final XF aOJ = new XF(23, 5013401);
    public static final XF aOK = new XF(24, 8339378);
    public static final XF aOL = new XF(25, 3361970);
    public static final XF aOM = new XF(26, 6704179);
    public static final XF aON = new XF(27, 6717235);
    public static final XF aOO = new XF(28, 0x993333);
    public static final XF aOP = new XF(29, 0x191919);
    public static final XF aOQ = new XF(30, 16445005);
    public static final XF aOR = new XF(31, 6085589);
    public static final XF aOS = new XF(32, 4882687);
    public static final XF aOT = new XF(33, 55610);
    public static final XF aOU = new XF(34, 8476209);
    public static final XF aOV = new XF(35, 0x700200);
    public static final XF aOW = new XF(36, 13742497);
    public static final XF aOX = new XF(37, 10441252);
    public static final XF aOY = new XF(38, 9787244);
    public static final XF aOZ = new XF(39, 7367818);
    public static final XF aPa = new XF(40, 12223780);
    public static final XF aPb = new XF(41, 6780213);
    public static final XF aPc = new XF(42, 10505550);
    public static final XF aPd = new XF(43, 0x392923);
    public static final XF aPe = new XF(44, 8874850);
    public static final XF aPf = new XF(45, 0x575C5C);
    public static final XF aPg = new XF(46, 8014168);
    public static final XF aPh = new XF(47, 4996700);
    public static final XF aPi = new XF(48, 4993571);
    public static final XF aPj = new XF(49, 5001770);
    public static final XF aPk = new XF(50, 9321518);
    public static final XF aPl = new XF(51, 2430480);
    public static final XF aPm = new XF(52, 12398641);
    public static final XF aPn = new XF(53, 9715553);
    public static final XF aPo = new XF(54, 6035741);
    public static final XF aPp = new XF(55, 1474182);
    public static final XF aPq = new XF(56, 3837580);
    public static final XF aPr = new XF(57, 5647422);
    public static final XF aPs = new XF(58, 1356933);
    public static final XF aPt = new XF(59, 0x646464);
    public static final XF aPu = new XF(60, 14200723);
    public static final XF aPv = new XF(61, 8365974);
    public final int aPw;
    public final int colorIndex;

    private XF(int n2, int n3) {
        if (n2 < 0 || n2 > 63) {
            throw new IndexOutOfBoundsException("Map colour ID must be between 0 and 63 (inclusive)");
        }
        this.colorIndex = n2;
        this.aPw = n3;
        XF.aOl[n2] = this;
    }

    public int dT(int n2) {
        int n3 = 220;
        if (n2 == 3) {
            n3 = 135;
        }
        if (n2 == 2) {
            n3 = 255;
        }
        if (n2 == 1) {
            n3 = 220;
        }
        if (n2 == 0) {
            n3 = 180;
        }
        int n4 = (this.aPw >> 16 & 0xFF) * n3 / 255;
        int n5 = (this.aPw >> 8 & 0xFF) * n3 / 255;
        int n6 = (this.aPw & 0xFF) * n3 / 255;
        return 0xFF000000 | n4 << 16 | n5 << 8 | n6;
    }
}

