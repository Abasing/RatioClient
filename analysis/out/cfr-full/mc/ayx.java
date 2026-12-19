/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class ayx {
    private static final ayx a = new ayx();
    private Random b = new Random();
    private String[] c = "the elder scrolls klaatu berata niktu xyzzy bless curse light darkness fire air earth water hot dry cold wet ignite snuff embiggen twist shorten stretch fiddle destroy imbue galvanize enchant free limited range of towards inside sphere cube self other ball mental physical grow shrink demon elemental spirit animal creature beast humanoid undead fresh stale ".split(" ");

    private ayx() {
    }

    public static ayx a() {
        return a;
    }

    public String b() {
        int n2 = this.b.nextInt(2) + 3;
        String cfr_renamed_0 = "";
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
            if (cfr_renamed_1 > 0) {
                cfr_renamed_0 = cfr_renamed_0 + " ";
            }
            cfr_renamed_0 = cfr_renamed_0 + this.c[this.b.nextInt(this.c.length)];
        }
        return cfr_renamed_0;
    }

    public void a(long l2) {
        this.b.setSeed(l2);
    }
}

