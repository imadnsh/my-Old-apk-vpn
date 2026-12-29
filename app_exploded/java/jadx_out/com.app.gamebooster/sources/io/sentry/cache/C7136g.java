package io.sentry.cache;

import com.adjust.sdk.Constants;
import com.unity3d.ads.BuildConfig;
import io.sentry.AbstractC6820J1;
import io.sentry.C6808G1;
import io.sentry.C6864U2;
import io.sentry.C7176g;
import io.sentry.C7185h3;
import io.sentry.C7226j3;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.cache.tape.AbstractC7142f;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7307w;
import io.sentry.util.C7390f;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C10502cl2;
import p000.C8500yQ;

/* renamed from: io.sentry.cache.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7136g extends AbstractC6820J1 {

    /* renamed from: f */
    public static final Charset f48612f = Charset.forName(Constants.ENCODING);

    /* renamed from: g */
    public static final Object f48613g = new Object();

    /* renamed from: h */
    public static final Object f48614h = new Object();

    /* renamed from: a */
    public final SentryAndroidOptions f48615a;

    /* renamed from: b */
    public final C7390f f48616b = new C7390f(new C10502cl2(this, 28));

    /* renamed from: c */
    public final ConcurrentHashMap f48617c = new ConcurrentHashMap();

    /* renamed from: d */
    public final ConcurrentLinkedQueue f48618d = new ConcurrentLinkedQueue();

    /* renamed from: e */
    public final AtomicBoolean f48619e = new AtomicBoolean(false);

    public C7136g(SentryAndroidOptions sentryAndroidOptions) {
        this.f48615a = sentryAndroidOptions;
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: a */
    public final void mo30511a(Collection collection) {
        if (collection.isEmpty() && this.f48615a.isEnableScopePersistence()) {
            this.f48618d.offer(f48614h);
            m30982s();
        }
    }

    @Override // io.sentry.InterfaceC7177g0
    /* renamed from: c */
    public final void mo30896c(C7185h3 c7185h3, C6808G1 c6808g1) {
        if (c7185h3 == null) {
            C8500yQ c8500yQ = c6808g1.f47390s;
            C7185h3 c7185h32 = new C7185h3((C7307w) c8500yQ.f61103b, (C7226j3) c8500yQ.f61104c, BuildConfig.FLAVOR, null);
            c7185h32.f48767i = "auto";
            c7185h3 = c7185h32;
        }
        m30980o(c7185h3, "trace.json");
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: d */
    public final void mo30513d(C7286e c7286e) {
        m30980o(c7286e, "contexts.json");
    }

    @Override // io.sentry.InterfaceC7177g0
    /* renamed from: e */
    public final void mo30897e(C7176g c7176g) {
        if (this.f48615a.isEnableScopePersistence()) {
            this.f48618d.offer(c7176g);
            m30982s();
        }
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: f */
    public final void mo30514f(ConcurrentHashMap concurrentHashMap) {
        m30980o(concurrentHashMap, "extras.json");
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: i */
    public final void mo30517i(List list) {
        m30980o(list, "fingerprint.json");
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: j */
    public final void mo30518j(ConcurrentHashMap concurrentHashMap) {
        m30980o(concurrentHashMap, "tags.json");
    }

    @Override // io.sentry.InterfaceC7177g0
    /* renamed from: k */
    public final void mo30898k(C7279I c7279i) {
        m30980o(c7279i, "user.json");
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: l */
    public final void mo30519l(String str) {
        m30980o(str, "transaction.json");
    }

    /* renamed from: n */
    public final void m30979n(String str) {
        AbstractC7130a.m30964a(this.f48615a, ".scope-cache", str);
    }

    /* renamed from: o */
    public final void m30980o(Object obj, String str) {
        if (this.f48615a.isEnableScopePersistence()) {
            if (obj == null) {
                obj = f48613g;
            }
            this.f48617c.put(str, obj);
            m30982s();
        }
    }

    /* renamed from: p */
    public final Object m30981p(C6864U2 c6864u2, String str, Class cls) {
        if (!str.equals("breadcrumbs.json")) {
            return AbstractC7130a.m30966c(c6864u2, ".scope-cache", str, cls);
        }
        try {
            return cls.cast(((AbstractC7142f) this.f48616b.m31291a()).m30986i0());
        } catch (IOException unused) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.ERROR, "Unable to read serialized breadcrumbs from QueueFile", new Object[0]);
            return null;
        }
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: r */
    public final void mo30522r(C7307w c7307w) {
        m30980o(c7307w, "replay.json");
    }

    /* renamed from: s */
    public final void m30982s() {
        SentryAndroidOptions sentryAndroidOptions = this.f48615a;
        AtomicBoolean atomicBoolean = this.f48619e;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                if (sentryAndroidOptions.getExecutorService().submit(new RunnableC7135f(this, 0)).isCancelled()) {
                    atomicBoolean.set(false);
                }
            } catch (Throwable th) {
                atomicBoolean.set(false);
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Scope persistence flush could not be submitted", th);
            }
        }
    }
}
