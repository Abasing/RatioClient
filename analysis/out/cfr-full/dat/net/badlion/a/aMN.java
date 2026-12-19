/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.amb;
import net.badlion.a.amg;
import net.badlion.a.amp;
import net.badlion.a.amq;

@aBN
public class amn {
    private final int dataVersion;
    private final amg requirements;
    private final String rawData;
    private final amp meta;
    private final List<amq> sectionMetas;

    public amn(amb amb2) {
        this.dataVersion = 2;
        this.requirements = amb2.aMl();
        this.meta = amb2.aMo();
        this.sectionMetas = amb2.aMp();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        amb2.a(dataOutputStream);
        this.rawData = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
    }

    public amb hM(String string) {
        if (this.dataVersion != 1 && this.dataVersion != 2) {
            throw new IOException("Unknown route data version!");
        }
        byte[] byArray = Base64.getDecoder().decode(this.rawData);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        amb amb2 = amb.e(dataInputStream);
        amb2.b(this.requirements);
        amb2.setName(string);
        amb2.a(this.meta);
        amb2.ag(this.sectionMetas);
        return amb2;
    }
}

