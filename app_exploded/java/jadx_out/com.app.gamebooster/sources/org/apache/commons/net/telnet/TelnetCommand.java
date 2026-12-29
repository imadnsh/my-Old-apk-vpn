package org.apache.commons.net.telnet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class TelnetCommand {
    public static final int ABORT = 238;

    /* renamed from: AO */
    public static final int f54352AO = 245;
    public static final int AYT = 246;
    public static final int BREAK = 243;

    /* renamed from: DM */
    public static final int f54353DM = 242;

    /* renamed from: DO */
    public static final int f54354DO = 253;
    public static final int DONT = 254;

    /* renamed from: EC */
    public static final int f54355EC = 247;

    /* renamed from: EL */
    public static final int f54356EL = 248;
    public static final int EOF = 236;
    public static final int EOR = 239;
    private static final int FIRST_COMMAND = 255;

    /* renamed from: GA */
    public static final int f54357GA = 249;
    public static final int IAC = 255;

    /* renamed from: IP */
    public static final int f54358IP = 244;
    private static final int LAST_COMMAND = 236;
    public static final int MAX_COMMAND_VALUE = 255;
    public static final int NOP = 241;

    /* renamed from: SB */
    public static final int f54359SB = 250;

    /* renamed from: SE */
    public static final int f54360SE = 240;
    public static final int SUSP = 237;
    public static final int SYNCH = 242;
    public static final int WILL = 251;
    public static final int WONT = 252;
    private static final String[] commandString = {"IAC", "DONT", "DO", "WONT", "WILL", "SB", "GA", "EL", "EC", "AYT", "AO", "IP", "BRK", "DMARK", "NOP", "SE", "EOR", "ABORT", "SUSP", "EOF"};

    private TelnetCommand() {
    }

    public static String getCommand(int i) {
        return commandString[255 - i];
    }

    public static boolean isValidCommand(int i) {
        return i <= 255 && i >= 236;
    }
}
