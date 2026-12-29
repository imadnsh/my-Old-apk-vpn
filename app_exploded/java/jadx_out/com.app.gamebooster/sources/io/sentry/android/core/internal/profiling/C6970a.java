package io.sentry.android.core.internal.profiling;

import io.sentry.AbstractC7120b2;
import io.sentry.profiling.EnumC7270c;
import io.sentry.protocol.C7307w;

/* renamed from: io.sentry.android.core.internal.profiling.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6970a {

    /* renamed from: a */
    public final C7307w f48012a;

    /* renamed from: b */
    public final AbstractC7120b2 f48013b;

    /* renamed from: c */
    public volatile AbstractC7120b2 f48014c = null;

    /* renamed from: d */
    public EnumC7270c f48015d = EnumC7270c.UNKNOWN;

    public C6970a(C7307w c7307w, AbstractC7120b2 abstractC7120b2) {
        this.f48012a = c7307w;
        this.f48013b = abstractC7120b2;
    }

    /* renamed from: a */
    public final synchronized void m30820a(EnumC7270c enumC7270c) {
        if (this.f48015d == EnumC7270c.NOT_RECORDED) {
            return;
        }
        this.f48015d = enumC7270c;
    }
}
