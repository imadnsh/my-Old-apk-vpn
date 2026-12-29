package io.sentry.android.core.performance;

import android.os.Build;
import android.os.Looper;
import com.ironsource.C5126m4;
import io.sentry.AbstractC7120b2;
import io.sentry.EnumC7415w0;
import io.sentry.InterfaceC7262p0;
import io.sentry.android.core.internal.util.C6981e;

/* renamed from: io.sentry.android.core.performance.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7008b {

    /* renamed from: a */
    public final String f48157a;

    /* renamed from: b */
    public AbstractC7120b2 f48158b = null;

    /* renamed from: c */
    public AbstractC7120b2 f48159c = null;

    /* renamed from: d */
    public InterfaceC7262p0 f48160d = null;

    /* renamed from: e */
    public InterfaceC7262p0 f48161e = null;

    public C7008b(String str) {
        this.f48157a = str;
    }

    /* renamed from: a */
    public static InterfaceC7262p0 m30850a(InterfaceC7262p0 interfaceC7262p0, String str, AbstractC7120b2 abstractC7120b2) {
        InterfaceC7262p0 mo31073c = interfaceC7262p0.mo31073c(str, abstractC7120b2, EnumC7415w0.SENTRY);
        Thread thread = Looper.getMainLooper().getThread();
        C6981e c6981e = C6981e.f48074a;
        mo31073c.mo31083m(Long.valueOf(Build.VERSION.SDK_INT >= 36 ? thread.threadId() : thread.getId()), "thread.id");
        mo31073c.mo31083m(C5126m4.i.f35958c0, "thread.name");
        Boolean bool = Boolean.TRUE;
        mo31073c.mo31083m(bool, "ui.contributes_to_ttid");
        mo31073c.mo31083m(bool, "ui.contributes_to_ttfd");
        return mo31073c;
    }
}
