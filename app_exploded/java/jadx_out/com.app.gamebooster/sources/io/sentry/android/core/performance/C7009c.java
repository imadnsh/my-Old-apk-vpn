package io.sentry.android.core.performance;

/* renamed from: io.sentry.android.core.performance.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7009c implements Comparable {

    /* renamed from: a */
    public final C7014h f48162a = new C7014h();

    /* renamed from: b */
    public final C7014h f48163b = new C7014h();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C7009c c7009c = (C7009c) obj;
        int compare = Long.compare(this.f48162a.f48196c, c7009c.f48162a.f48196c);
        return compare == 0 ? Long.compare(this.f48163b.f48196c, c7009c.f48163b.f48196c) : compare;
    }
}
