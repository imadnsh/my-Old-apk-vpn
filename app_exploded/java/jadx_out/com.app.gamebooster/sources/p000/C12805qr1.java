package p000;

import android.os.Trace;
import androidx.media3.common.PlaybackException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;

/* renamed from: qr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12805qr1 implements RL0 {

    /* renamed from: a */
    public final int f55805a;

    /* renamed from: b */
    public final C7473jU f55806b;

    /* renamed from: c */
    public final Function1 f55807c;

    /* renamed from: d */
    public C7945qE f55808d;

    /* renamed from: e */
    public W12 f55809e;

    /* renamed from: f */
    public boolean f55810f;

    /* renamed from: g */
    public boolean f55811g;

    /* renamed from: h */
    public boolean f55812h;

    /* renamed from: i */
    public Object f55813i;

    /* renamed from: j */
    public boolean f55814j;

    /* renamed from: k */
    public C12642pr1 f55815k;

    /* renamed from: l */
    public boolean f55816l;

    /* renamed from: m */
    public long f55817m;

    /* renamed from: n */
    public long f55818n;

    /* renamed from: o */
    public long f55819o = P11.m5486a();

    /* renamed from: p */
    public final /* synthetic */ C12273ne0 f55820p;

    public C12805qr1(C12273ne0 c12273ne0, int i, C7473jU c7473jU, Function1 function1) {
        this.f55820p = c12273ne0;
        this.f55805a = i;
        this.f55806b = c7473jU;
        this.f55807c = function1;
    }

    @Override // p000.RL0
    /* renamed from: a */
    public final void mo6343a() {
        this.f55816l = true;
    }

    /* renamed from: b */
    public final void m33694b() {
        W12 w12 = this.f55809e;
        if (w12 != null) {
            w12.dispose();
        }
        this.f55809e = null;
        this.f55815k = null;
    }

    /* renamed from: c */
    public final boolean m33695c(W22 w22) {
        boolean m33696d;
        if (!this.f55820p.f53350a) {
            return false;
        }
        if (this.f55816l) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                m33696d = m33696d(w22);
            } finally {
                Trace.endSection();
            }
        } else {
            m33696d = m33696d(w22);
        }
        AbstractC11188gw2.m29897d0("compose:lazy:prefetch:execute:item", -1L);
        return m33696d;
    }

    @Override // p000.RL0
    public final void cancel() {
        if (this.f55811g) {
            return;
        }
        this.f55811g = true;
        m33694b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0144, code lost:
    
        if (m33697e() == false) goto L135;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m33696d(p000.W22 r19) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12805qr1.m33696d(W22):boolean");
    }

    /* renamed from: e */
    public final boolean m33697e() {
        return this.f55812h;
    }

    /* renamed from: f */
    public final void m33698f(long j) {
        if (this.f55811g) {
            AbstractC13634vw0.m35244a("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if (this.f55810f) {
            AbstractC13634vw0.m35244a("Request was already measured!");
        }
        this.f55810f = true;
        W12 w12 = this.f55809e;
        if (w12 == null) {
            AbstractC13634vw0.m35245b("performComposition() must be called before performMeasure()");
            throw new KotlinNothingValueException();
        }
        int mo2552d = w12.mo2552d();
        for (int i = 0; i < mo2552d; i++) {
            w12.mo2551c(i, j);
        }
    }

    /* renamed from: g */
    public final C12642pr1 m33699g() {
        W12 w12 = this.f55809e;
        if (w12 == null) {
            AbstractC13634vw0.m35245b("Should precompose before resolving nested prefetch states");
            throw new KotlinNothingValueException();
        }
        YE1 ye1 = new YE1();
        w12.mo2550b(new C12479or1(ye1, 0));
        List list = (List) ye1.f18428a;
        if (list != null) {
            return new C12642pr1(this, list);
        }
        return null;
    }

    /* renamed from: h */
    public final boolean m33700h(long j, long j2) {
        if (this.f55816l) {
            j2 = 0;
        }
        return j > j2;
    }

    /* renamed from: i */
    public final void m33701i() {
        long m5486a = P11.m5486a();
        long m1259c = C8765Cb2.m1259c(m5486a, this.f55819o);
        long j = m1259c >> 1;
        C1624YX c1624yx = C1691ZX.f19391b;
        if ((((int) m1259c) & 1) != 0) {
            j = j > 9223372036854L ? Long.MAX_VALUE : j < -9223372036854L ? Long.MIN_VALUE : j * PlaybackException.CUSTOM_ERROR_CODE_BASE;
        }
        this.f55818n = j;
        long j2 = this.f55817m - j;
        this.f55817m = j2;
        this.f55819o = m5486a;
        AbstractC11188gw2.m29897d0("compose:lazy:prefetch:available_time_nanos", j2);
    }

    public final String toString() {
        return "HandleAndRequestImpl { index = " + this.f55805a + ", constraints = " + this.f55808d + ", isComposed = " + m33697e() + ", isMeasured = " + this.f55810f + ", isCanceled = " + this.f55811g + " }";
    }
}
