package p000;

import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F51 {

    /* renamed from: a */
    public final InterfaceC12348o30 f3973a;

    /* renamed from: b */
    public final T42 f3974b;

    /* renamed from: c */
    public final C13336u51 f3975c;

    /* renamed from: d */
    public final InterfaceC1218SG f3976d;

    /* renamed from: e */
    public final InterfaceC0560IU f3977e;

    /* renamed from: f */
    public final InterfaceC13254te0 f3978f;

    /* renamed from: g */
    public final InterfaceC13254te0 f3979g;

    /* renamed from: h */
    public final InterfaceC13254te0 f3980h;

    /* renamed from: i */
    public final C12407oQ1 f3981i;

    /* renamed from: j */
    public final AtomicBoolean f3982j;

    /* renamed from: k */
    public final AtomicBoolean f3983k;

    /* renamed from: l */
    public final C1079QA f3984l;

    /* renamed from: m */
    public final C11037g02 f3985m;

    public F51(InterfaceC12348o30 interfaceC12348o30, T42 t42, C13336u51 c13336u51, InterfaceC1218SG interfaceC1218SG, InterfaceC0560IU interfaceC0560IU, C0372Fg c0372Fg, C12407oQ1 c12407oQ1) {
        C12125mj0 c12125mj0 = new C12125mj0(28);
        C13173t51 c13173t51 = C13173t51.f57537b;
        this.f3973a = interfaceC12348o30;
        this.f3974b = t42;
        this.f3975c = c13336u51;
        this.f3976d = interfaceC1218SG;
        this.f3977e = interfaceC0560IU;
        this.f3978f = c0372Fg;
        this.f3979g = c12125mj0;
        this.f3980h = c13173t51;
        this.f3981i = c12407oQ1;
        this.f3982j = new AtomicBoolean(false);
        this.f3983k = new AtomicBoolean(false);
        this.f3984l = C90.m1075a();
        this.f3985m = AbstractC8978Ga2.m2690d(C14150z51.f61625a);
    }

    /* renamed from: b */
    public static InterfaceC13825x51 m2083b(F51 f51) {
        f51.f3975c.getClass();
        C1079QA c1079qa = f51.f3984l;
        if (c1079qa.m32621R()) {
            return (InterfaceC13825x51) c1079qa.m32614E();
        }
        return (InterfaceC13825x51) AbstractC13263th0.m34699T(C12505p00.f54523a, new D51(f51, null));
    }

    /* renamed from: d */
    public static long m2084d(long j, long j2) {
        return TimeUnit.NANOSECONDS.toMillis(j2 - j);
    }

    /* renamed from: a */
    public final void m2085a(File file, String str) {
        AbstractC10379bz0.m10865q(file, "filesDir");
        AbstractC10379bz0.m10865q(str, "caller");
        boolean m32621R = this.f3984l.m32621R();
        AtomicBoolean atomicBoolean = this.f3983k;
        if (m32621R) {
            if (atomicBoolean.compareAndSet(false, true)) {
                Log.i("NativeCoreInit", AbstractC0804Lz.m4594k("first native access caller=", str, " thread=", Thread.currentThread().getName(), " waited=0ms"));
            }
            m2083b(this);
            return;
        }
        atomicBoolean.set(true);
        m2086c(file);
        boolean booleanValue = ((Boolean) this.f3979g.invoke()).booleanValue();
        if (booleanValue) {
            AbstractC6925S.m30769z("NativeCoreInit", str.concat(" is waiting for native init on the main thread"));
        }
        InterfaceC13254te0 interfaceC13254te0 = this.f3980h;
        long longValue = ((Number) interfaceC13254te0.invoke()).longValue();
        InterfaceC13825x51 m2083b = m2083b(this);
        long m2084d = m2084d(longValue, ((Number) interfaceC13254te0.invoke()).longValue());
        if (m2083b != null) {
            StringBuilder m34593k = AbstractC13186t92.m34593k("gate caller=", str, " thread=", Thread.currentThread().getName(), " mainThread=");
            m34593k.append(booleanValue);
            m34593k.append(" waited=");
            m34593k.append(m2084d);
            m34593k.append("ms");
            Log.i("NativeCoreInit", m34593k.toString());
            return;
        }
        AbstractC6925S.m30751h("NativeCoreInit", "gate timed out after " + m2084d + "ms: caller=" + str + "; continuing without native init");
        this.f3981i.m32993a(new V51(str, m2084d, booleanValue));
    }

    /* renamed from: c */
    public final void m2086c(File file) {
        AbstractC10379bz0.m10865q(file, "filesDir");
        if (this.f3982j.compareAndSet(false, true)) {
            C11037g02 c11037g02 = this.f3985m;
            c11037g02.getClass();
            c11037g02.m29682k(null, A51.f58a);
            ((C1225SN) this.f3977e).getClass();
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            AbstractC13263th0.m34687G(this.f3976d, ExecutorC0554IO.f6345b, null, new E51(this, file, null), 2);
        }
    }
}
