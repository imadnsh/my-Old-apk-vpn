package p000;

import java.util.Arrays;

/* renamed from: b2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1926b2 {

    /* renamed from: a */
    public AbstractC1990c2[] f21627a;

    /* renamed from: b */
    public int f21628b;

    /* renamed from: c */
    public int f21629c;

    /* renamed from: d */
    public C12513p22 f21630d;

    /* renamed from: d */
    public final AbstractC1990c2 m10532d() {
        AbstractC1990c2 abstractC1990c2;
        C12513p22 c12513p22;
        synchronized (this) {
            try {
                AbstractC1990c2[] abstractC1990c2Arr = this.f21627a;
                if (abstractC1990c2Arr == null) {
                    abstractC1990c2Arr = mo10534f();
                    this.f21627a = abstractC1990c2Arr;
                } else if (this.f21628b >= abstractC1990c2Arr.length) {
                    Object[] copyOf = Arrays.copyOf(abstractC1990c2Arr, abstractC1990c2Arr.length * 2);
                    AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
                    this.f21627a = (AbstractC1990c2[]) copyOf;
                    abstractC1990c2Arr = (AbstractC1990c2[]) copyOf;
                }
                int i = this.f21629c;
                do {
                    abstractC1990c2 = abstractC1990c2Arr[i];
                    if (abstractC1990c2 == null) {
                        abstractC1990c2 = mo10533e();
                        abstractC1990c2Arr[i] = abstractC1990c2;
                    }
                    i++;
                    if (i >= abstractC1990c2Arr.length) {
                        i = 0;
                    }
                } while (!abstractC1990c2.mo10938a(this));
                this.f21629c = i;
                this.f21628b++;
                c12513p22 = this.f21630d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c12513p22 != null) {
            c12513p22.m33130v(1);
        }
        return abstractC1990c2;
    }

    /* renamed from: e */
    public abstract AbstractC1990c2 mo10533e();

    /* renamed from: f */
    public abstract AbstractC1990c2[] mo10534f();

    /* renamed from: g */
    public final void m10535g(AbstractC1990c2 abstractC1990c2) {
        C12513p22 c12513p22;
        int i;
        InterfaceC8489yF[] mo10939b;
        synchronized (this) {
            try {
                int i2 = this.f21628b - 1;
                this.f21628b = i2;
                c12513p22 = this.f21630d;
                if (i2 == 0) {
                    this.f21629c = 0;
                }
                AbstractC10379bz0.m10863o(abstractC1990c2, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                mo10939b = abstractC1990c2.mo10939b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC8489yF interfaceC8489yF : mo10939b) {
            if (interfaceC8489yF != null) {
                interfaceC8489yF.resumeWith(Ti2.f14964a);
            }
        }
        if (c12513p22 != null) {
            c12513p22.m33130v(-1);
        }
    }

    /* renamed from: h */
    public final C12513p22 m10536h() {
        C12513p22 c12513p22;
        synchronized (this) {
            c12513p22 = this.f21630d;
            if (c12513p22 == null) {
                int i = this.f21628b;
                c12513p22 = new C12513p22(1, Integer.MAX_VALUE, EnumC6392cr.f42843b);
                c12513p22.mo6630b(Integer.valueOf(i));
                this.f21630d = c12513p22;
            }
        }
        return c12513p22;
    }
}
