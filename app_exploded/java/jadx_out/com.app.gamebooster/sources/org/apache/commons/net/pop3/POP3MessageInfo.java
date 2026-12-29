package org.apache.commons.net.pop3;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class POP3MessageInfo {
    public String identifier;
    public int number;
    public int size;

    public POP3MessageInfo() {
        this(0, null, 0);
    }

    public String toString() {
        return "Number: " + this.number + ". Size: " + this.size + ". Id: " + this.identifier;
    }

    public POP3MessageInfo(int i, int i2) {
        this(i, null, i2);
    }

    public POP3MessageInfo(int i, String str) {
        this(i, str, -1);
    }

    private POP3MessageInfo(int i, String str, int i2) {
        this.number = i;
        this.size = i2;
        this.identifier = str;
    }
}
