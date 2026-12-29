package io.sentry;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import io.sentry.android.replay.C7070i;
import java.io.File;
import java.io.FilenameFilter;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.E12;

/* renamed from: io.sentry.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C7418x implements FilenameFilter {

    /* renamed from: a */
    public final /* synthetic */ int f49482a;

    /* renamed from: b */
    public final /* synthetic */ Object f49483b;

    public /* synthetic */ C7418x(Object obj, int i) {
        this.f49482a = i;
        this.f49483b = obj;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f49482a) {
            case 0:
                return ((AbstractC7426z) this.f49483b).mo30446a(str);
            default:
                C7070i c7070i = (C7070i) this.f49483b;
                AbstractC10379bz0.m10862n(str);
                if (E12.m1724k0(str, BrandSafetyUtils.f38767a, false)) {
                    File file2 = new File(file, str);
                    String name = file2.getName();
                    AbstractC10379bz0.m10864p(name, "getName(...)");
                    Long m1737x0 = E12.m1737x0(AbstractC13814x12.m35623i1(name, ".", name));
                    if (m1737x0 != null) {
                        c7070i.m30934c(file2, m1737x0.longValue(), null);
                    }
                }
                return false;
        }
    }
}
