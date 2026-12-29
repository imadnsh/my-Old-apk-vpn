package p000;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: q71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12690q71 extends T31 {

    /* renamed from: o */
    public final T31 f55323o;

    /* renamed from: p */
    public boolean f55324p;

    public C12690q71(long j, TW1 tw1, Function1 function1, Function1 function12, T31 t31) {
        super(j, tw1, function1, function12);
        this.f55323o = t31;
        t31.mo3867k();
    }

    @Override // p000.T31, p000.OW1
    /* renamed from: c */
    public final void mo3866c() {
        if (this.f10927c) {
            return;
        }
        super.mo3866c();
        if (this.f55324p) {
            return;
        }
        this.f55324p = true;
        this.f55323o.mo3868l();
    }

    @Override // p000.T31
    /* renamed from: w */
    public final AbstractC0492HP mo3871w() {
        C12690q71 c12690q71;
        T31 t31 = this.f55323o;
        if (t31.f14370m || t31.f10927c) {
            return new PW1(this);
        }
        P31 p31 = this.f14365h;
        long j = this.f10926b;
        HashMap m7642b = p31 != null ? VW1.m7642b(t31.mo5219g(), this, this.f55323o.mo5216d()) : null;
        Object obj = VW1.f16303c;
        synchronized (obj) {
            try {
                VW1.m7643c(this);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (p31 == null || p31.f11326d == 0) {
                    c12690q71 = this;
                    m5214a();
                } else {
                    c12690q71 = this;
                    AbstractC0492HP m6911z = c12690q71.m6911z(this.f55323o.mo5219g(), p31, m7642b, this.f55323o.mo5216d());
                    if (!m6911z.equals(QW1.f12508A)) {
                        return m6911z;
                    }
                    P31 mo6909x = c12690q71.f55323o.mo6909x();
                    if (mo6909x != null) {
                        mo6909x.m5528j(p31);
                    } else {
                        c12690q71.f55323o.mo6907B(p31);
                        c12690q71.f14365h = null;
                    }
                }
                if (AbstractC10379bz0.m10870v(c12690q71.f55323o.mo5219g(), j) < 0) {
                    c12690q71.f55323o.m6908v();
                }
                T31 t312 = c12690q71.f55323o;
                t312.mo5226r(t312.mo5216d().m7010b(j).m7009a(c12690q71.f14367j));
                c12690q71.f55323o.m6906A(j);
                T31 t313 = c12690q71.f55323o;
                int i = c12690q71.f10928d;
                c12690q71.f10928d = -1;
                if (i >= 0) {
                    int[] iArr = t313.f14368k;
                    AbstractC10379bz0.m10865q(iArr, "<this>");
                    int length = iArr.length;
                    int[] copyOf = Arrays.copyOf(iArr, length + 1);
                    copyOf[length] = i;
                    t313.f14368k = copyOf;
                } else {
                    t313.getClass();
                }
                T31 t314 = c12690q71.f55323o;
                TW1 tw1 = c12690q71.f14367j;
                t314.getClass();
                synchronized (obj) {
                    t314.f14367j = t314.f14367j.m7012f(tw1);
                    T31 t315 = c12690q71.f55323o;
                    int[] iArr2 = c12690q71.f14368k;
                    t315.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = t315.f14368k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] copyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, copyOf2, length2, length3);
                            AbstractC10379bz0.m10862n(copyOf2);
                            iArr2 = copyOf2;
                        }
                        t315.f14368k = iArr2;
                    }
                }
                c12690q71.f14370m = true;
                if (!c12690q71.f55324p) {
                    c12690q71.f55324p = true;
                    c12690q71.f55323o.mo3868l();
                }
                return QW1.f12508A;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }
}
