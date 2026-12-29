package io.sentry.android.replay.util;

import android.os.Build;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;

/* renamed from: io.sentry.android.replay.util.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7101i {
    /* renamed from: a */
    public static String m30948a(EnumC7099g enumC7099g) {
        String str;
        AbstractC10379bz0.m10865q(enumC7099g, "key");
        if (Build.VERSION.SDK_INT < 31) {
            return "";
        }
        int i = AbstractC7100h.f48527a[enumC7099g.ordinal()];
        if (i == 1) {
            str = Build.SOC_MODEL;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = Build.SOC_MANUFACTURER;
        }
        AbstractC10379bz0.m10862n(str);
        return str;
    }
}
