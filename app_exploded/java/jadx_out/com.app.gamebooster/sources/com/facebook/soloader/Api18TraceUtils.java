package com.facebook.soloader;

import android.annotation.TargetApi;
import android.os.Trace;
import p000.AbstractC8323vk;
import p000.InterfaceC7474jV;

@TargetApi(18)
@InterfaceC7474jV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
class Api18TraceUtils {
    /* renamed from: a */
    public static void m16263a(String str, String str2, String str3) {
        String m35212w = AbstractC8323vk.m35212w(str, str2, str3);
        if (m35212w.length() > 127 && str2 != null) {
            int length = (127 - str.length()) - str3.length();
            StringBuilder m35205p = AbstractC8323vk.m35205p(str);
            m35205p.append(str2.substring(0, length));
            m35205p.append(str3);
            m35212w = m35205p.toString();
        }
        Trace.beginSection(m35212w);
    }
}
