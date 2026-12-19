/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class aeH {
    private final Connection bap;

    public aeH(Connection connection) {
        this.bap = connection;
    }

    public void avK() {
        int n2 = this.avL();
        if (n2 == 3) {
            return;
        }
        this.eS(n2);
    }

    private void eS(int n2) {
        try (Statement statement = this.bap.createStatement();){
            this.a(statement);
        }
    }

    private void a(Statement statement) {
        this.b(statement);
        statement.execute("DROP TABLE IF EXISTS lod_data");
        statement.execute("CREATE TABLE lod_data (world_id integer,region_x integer,region_z integer,lod_tier integer,data BLOB)");
        statement.execute("CREATE UNIQUE INDEX idx_world_pos_tier ON lod_data (world_id, region_x, region_z, lod_tier)");
        statement.execute("DROP TABLE IF EXISTS dirty_lod");
        statement.execute("CREATE TABLE dirty_lod (world_id integer,region_x integer,region_z integer,timestamp integer)");
        statement.execute("CREATE UNIQUE INDEX idx_world_pos ON dirty_lod (world_id, region_x, region_z)");
    }

    private void b(Statement statement) {
        statement.execute("DROP TABLE IF EXISTS db_version");
        statement.execute("CREATE TABLE db_version (version integer)");
        try (PreparedStatement preparedStatement = this.bap.prepareStatement("INSERT INTO db_version VALUES (?)");){
            preparedStatement.setInt(1, 3);
            preparedStatement.executeUpdate();
        }
    }

    private int avL() {
        if (this.fG("db_version")) {
            try (Statement statement = this.bap.createStatement();){
                int n2 = statement.executeQuery("SELECT version FROM db_version").getInt("version");
                return n2;
            }
        }
        return 0;
    }

    private boolean fG(String string) {
        try (PreparedStatement preparedStatement = this.bap.prepareStatement("SELECT name FROM sqlite_master WHERE type='table' AND name=?");){
            preparedStatement.setString(1, string);
            boolean bl2 = preparedStatement.executeQuery().next();
            return bl2;
        }
    }
}

