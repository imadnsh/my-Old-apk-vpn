package com.speedchecker.android.sdk.Models.Config;

import java.util.List;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Debug {
    public static final String UNIQUE_ID_GDPR_MODE = "gdpr";
    public static final String UNIQUE_ID_NO_MODE = "no";
    public static final String UNIQUE_ID_YES_MODE = "yes";

    @JQ1("debugCommands")
    private List<DebugCmd> debugCmds = null;

    @JQ1("sendUniqueID")
    private String sendUniqueID = UNIQUE_ID_GDPR_MODE;

    public List<DebugCmd> getDebugCmds() {
        return this.debugCmds;
    }

    public String getSendUniqueID() {
        return this.sendUniqueID;
    }

    public void setSendUniqueID(String str) {
        this.sendUniqueID = str;
    }
}
