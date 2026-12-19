/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.WJ;
import net.badlion.a.Xl;
import net.badlion.a.YC;
import net.badlion.a.Yl;
import net.badlion.a.aBK;
import net.badlion.a.aBL;
import net.badlion.a.aBP;
import net.badlion.a.aKx;
import net.badlion.a.dm;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;

public interface dh {
    @Deprecated
    public YC getModProfileManager();

    @aBP
    public Yl getActiveModProfile();

    public void setBacServers(List<aBK> var1);

    public String getAvailableProfiles(String var1);

    public String refreshProfile(String var1, String var2);

    public String loginProfile(String var1, String var2, String var3);

    public String saveProfile(String var1, String var2, String var3, String var4, String var5);

    public String deleteProfile(String var1, String var2);

    public String disableCosmetic(String var1);

    public String enableCosmetic(String var1);

    public String disableCosmeticBulk(String var1);

    public String enableCosmeticsBulk(String var1);

    public String getAvailableCosmetics(String var1);

    public String checkCosmeticsBulk(String var1);

    public String getStoreItems();

    public String updateCosmetic(String var1);

    public boolean Unlock(String var1);

    public void verifyLogin(String var1);

    public String chatChangeColor(String var1);

    public String chatGetPendingMessages();

    public String chatSendMessage(String var1);

    public String chatModifyMessage(String var1);

    public String chatFetchMessage(String var1);

    public String chatSelectChannels(String var1);

    public String chatMuteUser(String var1);

    public String friendsGetPendingUpdates();

    public String friendsList(String var1);

    public String friendsCheck(String var1);

    public String friendsSettingsUpdate(String var1);

    public String friendsStateChange(String var1);

    public String getBACServers();

    public List<aBK> getBacServers();

    public String getWebPermissions();

    public String getMenu();

    public void sendClientToServerComparisonHash(String var1, int var2);

    public void sendServerToClientComparisonHash(String var1, int var2);

    public int doesServerHaveBACEnabled(String var1, int var2);

    public String isServerBACEnabled(String var1, int var2);

    public String sendInitialHeartbeat(String var1, int var2, String var3);

    public boolean submitHash(String var1, String var2);

    public String uploadImage(String var1);

    public void updateConnectionStatus(String var1);

    public void sendClientAnalytics(String var1);

    public String getLevelHeadBulk(String var1);

    public String getHypixelData(String var1);

    public String getPendingSpotifyUpdate();

    public String spotifyRequest(String var1);

    public boolean hasPerm(String var1);

    public void sortMods();

    public List<String> getPermissions();

    public String getBadlionUsername();

    public UUID getBadlionUUID();

    public String getBadlionPath();

    public aBL getBuildType();

    public void checkResourcePacks();

    public String getCurrentConnection();

    public boolean shouldDisplayResourcePackWarning();

    public void setDisplayedResourcePackWarning(boolean var1);

    public boolean hasDisplayedResourcePackWarning();

    public void hideResourcePackWarning();

    public boolean isOneShotStat(Xl var1);

    public ArrayList oneShotStatFormattedStringList(Xl var1);

    public String minecraftVersionString();

    public void openRealmsMenu();

    public String playCosmetic(String var1);

    public String sendPlayerUpdate(String var1);

    public String getPendingPlayerUpdate();

    public int initMumble();

    public int updateMumbleContext(String var1, String var2);

    public int updateMumblePosition(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13, float var14, float var15, float var16, float var17, float var18);

    public String getBlcVersion();

    public String getCurrentPremiumConnection();

    public void setCurrentPremiumConnection(String var1);

    public String getCurrentIp();

    public void setCurrentIp(String var1);

    public String getConnectingHostname();

    public void setConnectingHostname(String var1);

    public boolean isPremium();

    public void setPremium(boolean var1);

    public String contactOnlineResourcePacks(String var1);

    public int getShaderIndex();

    public void setShaderIndex(int var1);

    public void loadShader(WJ var1);

    public String createOrUpdateModProfile(String var1);

    public String getModProfiles(String var1);

    public String browseModProfiles(String var1);

    public String trackModProfileDownload(String var1);

    public String openFileSelector(int var1);

    public String getSkins(String var1);

    public dm getGlData();

    public String setCursor(String var1);

    public void crashData(String var1);

    public boolean hasLoadedSettings();

    public String copyImage(String var1);

    public String loginMicrosoftProfile();

    public void cancelLoginMicrosoftProfile();

    public void closeLoginPopup(boolean var1);

    public String searchDataPacks(String var1);

    public String incrementPackStat(String var1);

    public String sendStreamsMessage(String var1);

    public String getStreamsMessage();

    public void suggestCommand(String var1);

    public ByteBuffer[] loadResource(ByteBuffer var1, AVIFInfo var2);

    public void deleteResource(ByteBuffer var1);

    public String getVersionName();

    public aKx getHypixelApiLoader();

    public void handleFullScreen();
}

