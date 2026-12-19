/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package net.badlion.a;

import net.badlion.a.VS;
import net.badlion.a.Wa;
import net.badlion.a.Wb;
import net.badlion.a.db;
import net.badlion.a.o;
import org.joml.Matrix4f;

public class p
implements VS {
    public o controller;

    public p(o o2) {
        this.controller = o2;
    }

    @Override
    public void b(String string, int n2, int n3) {
    }

    @Override
    public void a(Wa.a a2, float f2) {
        switch (a2) {
            case BIPED_BODY: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_body"));
                db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
                db.iW.s(0.0f, -0.375f, 0.0f);
                break;
            }
            case BIPED_HEAD: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("head"));
                db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
                db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case BIPED_LEFT_ARM: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_left_arm.end"));
                db.iW.s(-0.0625f, -0.5f, 0.0f);
                break;
            }
            case BIPED_RIGHT_ARM: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_right_arm.end"));
                db.iW.s(0.0625f, -0.5f, 0.0f);
                break;
            }
            case BIPED_LEFT_LEG: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_left_leg"));
                db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
                db.iW.s(0.0f, -0.375f, 0.0f);
                break;
            }
            case BIPED_RIGHT_LEG: {
                this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get("low_leg_right"));
                db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
                db.iW.s(0.0f, -0.375f, 0.0f);
            }
        }
    }

    @Override
    public void b(Wa.a a2, float f2) {
    }

    @Override
    public void a(Wb wb2) {
    }

    @Override
    public Wb a(Wa.a a2) {
        return null;
    }

    @Override
    public Matrix4f p(String string) {
        return this.controller.cm.oZ.get((int)0).pc.pF.get((Object)string).pM;
    }

    @Override
    public void b(String string, float f2) {
        this.controller.a(this.controller.cm.oZ.get((int)0).pc.pF.get(string));
    }
}

