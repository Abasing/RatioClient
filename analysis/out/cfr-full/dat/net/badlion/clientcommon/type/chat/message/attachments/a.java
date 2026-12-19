/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.chat.message.attachments;

import net.badlion.a.aBN;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;

@aBN
public class a {
    private MessageAttachment.Types type;
    private String data;

    public a(MessageAttachment.Types types, String string) {
        this.type = types;
        this.data = string;
    }

    public MessageAttachment.Types bqo() {
        return this.type;
    }

    public String getData() {
        return this.data;
    }
}

