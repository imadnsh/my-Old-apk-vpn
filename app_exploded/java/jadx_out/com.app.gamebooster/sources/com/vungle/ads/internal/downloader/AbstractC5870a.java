package com.vungle.ads.internal.downloader;

import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.downloader.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC5870a {
    /* renamed from: a */
    public static boolean m27645a(C5872c c5872c) {
        AbstractC10379bz0.m10865q(c5872c, "error");
        if (c5872c.m27647b() != 1) {
            return false;
        }
        int m27648c = c5872c.m27648c();
        if (m27648c != -1 && m27648c != 408 && m27648c != 500) {
            switch (m27648c) {
                case 502:
                case 503:
                case 504:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }
}
