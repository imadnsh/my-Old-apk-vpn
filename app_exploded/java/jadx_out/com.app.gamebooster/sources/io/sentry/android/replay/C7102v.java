package io.sentry.android.replay;

import io.sentry.android.core.C6902G;
import io.sentry.util.C7385a;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.sentry.android.replay.v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7102v implements Closeable {

    /* renamed from: a */
    public final AtomicBoolean f48528a = new AtomicBoolean(false);

    /* renamed from: b */
    public final C7385a f48529b = new C7385a();

    /* renamed from: c */
    public final C6902G f48530c = new C6902G(this, 1);

    /* renamed from: d */
    public final C7092u f48531d = new C7092u(this);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f48528a.set(true);
        this.f48530c.clear();
    }
}
