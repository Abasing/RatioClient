/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.chat.message.attachments;

import java.util.Objects;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;

public class d
implements MessageAttachment {
    private String csp;

    @Override
    public void setData(String string) {
        this.csp = string;
    }

    @Override
    public String toJson() {
        return Objects.requireNonNull(this.csp);
    }

    @Override
    public void bqp() {
        db.getInstance().fJ().a(new aHI().lM(LC.b("Attachment", new Object[0])).lN(LC.b("Downloading Mod Profile", new Object[0])).a(aHH.a.INFO).byS());
    }

    @Override
    public MessageAttachment.Types bqo() {
        return MessageAttachment.Types.MOD_PROFILE;
    }
}

