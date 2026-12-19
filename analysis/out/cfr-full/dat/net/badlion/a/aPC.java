/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.apa;
import net.badlion.a.asp;
import net.badlion.a.db;

public class apc
extends apa {
    public apc() {
        super("note.bassattack", "note.snare", "note.harp", "note.hat", "note.bd", "block.note.basedrum", "block.note.snare", "block.note.harp", "block.note.bass", "block.note.hat", "block.note_block.basedrum", "block.note_block.snare", "block.note_block.harp", "block.note_block.bass", "block.note_block.hat");
    }

    @Override
    protected boolean isEnabled() {
        return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().muteStereoPants.isTrue();
    }

    @Override
    public boolean o(UP uP2) {
        return "MUSIC_PANTS".equals(asp.ad(uP2.cI(2)));
    }
}

