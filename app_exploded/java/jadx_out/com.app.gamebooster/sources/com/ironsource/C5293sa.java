package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.sa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5293sa {

    /* renamed from: a */
    public static final C5293sa f37281a = new C5293sa();

    private C5293sa() {
    }

    /* renamed from: a */
    public static final <T> T m23703a(T t, T t2) {
        return t == null ? t2 : t;
    }

    /* renamed from: a */
    public static final boolean m23704a(Object obj) {
        return m23707a(obj, null, false, 6, null);
    }

    /* renamed from: a */
    public static final boolean m23705a(Object obj, String str) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
        return m23707a(obj, str, false, 4, null);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m23707a(Object obj, String str, boolean z, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = "reference is null";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return m23706a(obj, str, z);
    }

    /* renamed from: a */
    public static final boolean m23706a(Object obj, String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
        if (obj != null) {
            return true;
        }
        if (z) {
            throw new NullPointerException(str);
        }
        if (!z) {
            IronLog.API.error(str);
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
