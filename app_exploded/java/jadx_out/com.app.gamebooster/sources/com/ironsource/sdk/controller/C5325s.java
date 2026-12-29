package com.ironsource.sdk.controller;

import com.ironsource.C3327C4;
import com.ironsource.C4919bc;
import com.ironsource.mediationsdk.logger.IronLog;
import java.security.MessageDigest;
import java.util.UUID;

/* renamed from: com.ironsource.sdk.controller.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C5325s {

    /* renamed from: b */
    private static final String f37591b = "MD5";

    /* renamed from: a */
    private String f37592a;

    public C5325s(String str) {
        this.f37592a = str;
    }

    /* renamed from: a */
    public static String m23909a() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: b */
    private String m23912b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return m23911a(messageDigest.digest());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return "";
        }
    }

    /* renamed from: a */
    private String m23910a(String str) {
        try {
            return C4919bc.m21212a(str);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return m23912b(str);
        }
    }

    /* renamed from: a */
    private String m23911a(byte[] bArr) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                hexString = "0".concat(hexString);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public String m23914b() {
        return this.f37592a;
    }

    /* renamed from: a */
    public boolean m23913a(String str, String str2, String str3) {
        try {
            return str3.equalsIgnoreCase(m23910a(str + str2 + this.f37592a));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return false;
        }
    }
}
