package com.unity3d.coherence;

import p000.C1058Ps;

/* renamed from: com.unity3d.coherence.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC5804g {

    /* renamed from: a */
    public static volatile C1058Ps f41390a;

    /* renamed from: a */
    public static boolean m27286a(Class cls, String str) {
        if (cls == null) {
            return true;
        }
        C1058Ps c1058Ps = f41390a;
        if (c1058Ps == null) {
            try {
                Class.forName(CoherenceBridge.class.getName(), true, AbstractC5804g.class.getClassLoader());
                c1058Ps = f41390a;
            } catch (Throwable unused) {
                c1058Ps = null;
            }
        }
        if (c1058Ps == null) {
            return true;
        }
        try {
            return CoherenceBridge.reflectionDenied(cls, str);
        } catch (Throwable unused2) {
            return true;
        }
    }
}
