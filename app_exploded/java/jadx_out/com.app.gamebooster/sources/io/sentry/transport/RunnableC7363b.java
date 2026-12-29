package io.sentry.transport;

import io.sentry.AbstractC7120b2;
import io.sentry.C6826L;
import io.sentry.C7160d2;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.cache.InterfaceC7133d;
import io.sentry.clientreport.EnumC7149d;
import io.sentry.config.AbstractC7152a;
import io.sentry.hints.AbstractC7188c;
import io.sentry.hints.InterfaceC7193h;
import io.sentry.hints.InterfaceC7196k;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.util.AbstractC7386b;
import java.io.IOException;
import java.util.Date;

/* renamed from: io.sentry.transport.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC7363b implements Runnable {

    /* renamed from: a */
    public final C7213c f49352a;

    /* renamed from: b */
    public final C6826L f49353b;

    /* renamed from: c */
    public final InterfaceC7133d f49354c;

    /* renamed from: d */
    public final C7379r f49355d = new C7379r(-1);

    /* renamed from: e */
    public final /* synthetic */ C7364c f49356e;

    public RunnableC7363b(C7364c c7364c, C7213c c7213c, C6826L c6826l, InterfaceC7133d interfaceC7133d) {
        this.f49356e = c7364c;
        AbstractC7386b.m31279t(c7213c, "Envelope is required.");
        this.f49352a = c7213c;
        this.f49353b = c6826l;
        AbstractC7386b.m31279t(interfaceC7133d, "EnvelopeCache is required.");
        this.f49354c = interfaceC7133d;
    }

    /* renamed from: a */
    public static /* synthetic */ void m31243a(RunnableC7363b runnableC7363b, AbstractC7152a abstractC7152a, InterfaceC7196k interfaceC7196k) {
        runnableC7363b.f49356e.f49359c.getLogger().mo30505i(EnumC7361t2.DEBUG, "Marking envelope submission result: %s", Boolean.valueOf(abstractC7152a.mo31058H()));
        interfaceC7196k.mo30795b(abstractC7152a.mo31058H());
    }

    /* renamed from: b */
    public final AbstractC7152a m31244b() {
        Class cls;
        AbstractC7120b2 now;
        C7213c c7213c = this.f49352a;
        ((C7160d2) c7213c.f48805b).f48664d = null;
        InterfaceC7133d interfaceC7133d = this.f49354c;
        C6826L c6826l = this.f49353b;
        boolean mo30806p = interfaceC7133d.mo30806p(c7213c, c6826l);
        Object m30524b = c6826l.m30524b("sentry:typeCheckHint");
        boolean isInstance = AbstractC7188c.class.isInstance(c6826l.m30524b("sentry:typeCheckHint"));
        C7364c c7364c = this.f49356e;
        if (isInstance && m30524b != null) {
            AbstractC7188c abstractC7188c = (AbstractC7188c) m30524b;
            SentryAndroidOptions sentryAndroidOptions = c7364c.f49359c;
            if (abstractC7188c.mo30702f(((C7160d2) c7213c.f48805b).f48661a)) {
                abstractC7188c.f48774a.countDown();
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Disk flush envelope fired", new Object[0]);
            } else {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Not firing envelope flush as there's an ongoing transaction", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = c7364c.f49359c;
        if (!c7364c.f49361e.isConnected()) {
            Object m30524b2 = c6826l.m30524b("sentry:typeCheckHint");
            boolean isInstance2 = InterfaceC7193h.class.isInstance(c6826l.m30524b("sentry:typeCheckHint"));
            C7379r c7379r = this.f49355d;
            if (isInstance2 && m30524b2 != null) {
                ((InterfaceC7193h) m30524b2).mo30796c(true);
                return c7379r;
            }
            if (!mo30806p) {
                AbstractC7386b.m31275p(InterfaceC7193h.class, m30524b2, sentryAndroidOptions2.getLogger());
                sentryAndroidOptions2.getClientReportRecorder().mo31014r(EnumC7149d.NETWORK_ERROR, c7213c);
            }
            return c7379r;
        }
        C7213c mo31013m = sentryAndroidOptions2.getClientReportRecorder().mo31013m(c7213c);
        try {
            now = sentryAndroidOptions2.getDateProvider().now();
            cls = InterfaceC7193h.class;
        } catch (IOException e) {
            e = e;
            cls = InterfaceC7193h.class;
        }
        try {
            ((C7160d2) mo31013m.f48805b).f48664d = new Date((long) (now.mo30442d() / 1000000.0d));
            AbstractC7152a m31253d = c7364c.f49362f.m31253d(mo31013m);
            if (m31253d.mo31058H()) {
                interfaceC7133d.mo30968G(c7213c);
                return m31253d;
            }
            String str = "The transport failed to send the envelope with response code " + m31253d.mo31057C();
            sentryAndroidOptions2.getLogger().mo30505i(EnumC7361t2.ERROR, str, new Object[0]);
            if (m31253d.mo31057C() >= 400) {
                interfaceC7133d.mo30968G(c7213c);
                if (m31253d.mo31057C() != 429) {
                    sentryAndroidOptions2.getClientReportRecorder().mo31014r(EnumC7149d.SEND_ERROR, mo31013m);
                }
            }
            throw new IllegalStateException(str);
        } catch (IOException e2) {
            e = e2;
            Object m30524b3 = c6826l.m30524b("sentry:typeCheckHint");
            Class cls2 = cls;
            if (cls2.isInstance(c6826l.m30524b("sentry:typeCheckHint")) && m30524b3 != null) {
                ((InterfaceC7193h) m30524b3).mo30796c(true);
            } else if (!mo30806p) {
                AbstractC7386b.m31275p(cls2, m30524b3, sentryAndroidOptions2.getLogger());
                sentryAndroidOptions2.getClientReportRecorder().mo31014r(EnumC7149d.NETWORK_ERROR, mo31013m);
            }
            throw new IllegalStateException("Sending the event failed.", e);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f49356e.f49363g = this;
        AbstractC7152a abstractC7152a = this.f49355d;
        try {
            abstractC7152a = m31244b();
            this.f49356e.f49359c.getLogger().mo30505i(EnumC7361t2.DEBUG, "Envelope flushed", new Object[0]);
        } catch (Throwable th) {
            try {
                this.f49356e.f49359c.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Envelope submission failed", new Object[0]);
                throw th;
            } finally {
                C6826L c6826l = this.f49353b;
                Object m30524b = c6826l.m30524b("sentry:typeCheckHint");
                if (InterfaceC7196k.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) && m30524b != null) {
                    m31243a(this, abstractC7152a, (InterfaceC7196k) m30524b);
                }
                this.f49356e.f49363g = null;
            }
        }
    }
}
