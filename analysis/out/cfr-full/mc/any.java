/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class any {
    protected int a = 8;
    protected Random b = new Random();
    protected adm c;

    public void a(amv amv2, adm adm2, int n2, int n3, ans ans2) {
        int n4 = this.a;
        this.c = adm2;
        this.b.setSeed(adm2.J());
        long cfr_renamed_0 = this.b.nextLong();
        long cfr_renamed_2 = this.b.nextLong();
        for (cfr_renamed_1 = n2 - n4; cfr_renamed_1 <= n2 + n4; ++cfr_renamed_1) {
            for (cfr_renamed_1 = n3 - n4; cfr_renamed_1 <= n3 + n4; ++cfr_renamed_1) {
                long l2 = (long)cfr_renamed_1 * cfr_renamed_0;
                cfr_renamed_1 = (long)cfr_renamed_1 * cfr_renamed_2;
                this.b.setSeed(l2 ^ cfr_renamed_1 ^ adm2.J());
                this.a(adm2, cfr_renamed_1, cfr_renamed_1, n2, n3, ans2);
            }
        }
    }

    protected void a(adm adm2, int n2, int n3, int n4, int n5, ans ans2) {
    }
}

