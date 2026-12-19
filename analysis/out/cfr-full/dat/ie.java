/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  em
 *  ff
 *  ic
 */
import net.badlion.a.db;

public class ie
implements ff<ic> {
    private String a;

    public ie() {
    }

    public ie(String string) {
        int n2 = db.getInstance().getActiveModProfile().getChat().bdI();
        if (string.length() > n2) {
            string = string.substring(0, n2);
        }
        this.a = string;
    }

    public void a(em em2) {
        this.a = em2.c(100);
    }

    public void b(em em2) {
        em2.a(this.a);
    }

    public void a(ic ic2) {
        ic2.a(this);
    }

    public String a() {
        return this.a;
    }
}

