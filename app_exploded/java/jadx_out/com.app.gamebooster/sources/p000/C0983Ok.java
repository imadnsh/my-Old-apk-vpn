package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.C6944c;
import io.sentry.android.core.RunnableC6942b;
import io.sentry.android.core.RunnableC7029w0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.C6981e;
import io.sentry.util.C7385a;
import io.sentry.util.C7390f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* renamed from: Ok */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0983Ok implements InterfaceC11899lI0, C50 {

    /* renamed from: a */
    public Object f11080a;

    /* renamed from: b */
    public Object f11081b;

    /* renamed from: c */
    public Object f11082c;

    /* renamed from: d */
    public Object f11083d;

    /* renamed from: e */
    public Object f11084e;

    /* renamed from: f */
    public Object f11085f;

    /* renamed from: g */
    public Object f11086g;

    public C0983Ok(InterfaceC12681q41 interfaceC12681q41, QU1 qu1, Bm2 bm2, C0983Ok c0983Ok, List list) {
        AbstractC10379bz0.m10865q(interfaceC12681q41, "strings");
        AbstractC10379bz0.m10865q(list, "contextExtensions");
        this.f11080a = interfaceC12681q41;
        this.f11081b = qu1;
        this.f11082c = bm2;
        this.f11083d = c0983Ok;
        this.f11084e = list;
        this.f11085f = new LinkedHashMap();
        InterfaceC11036g01.f45334a.getClass();
        this.f11086g = C10873f01.m29273a();
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: B */
    public void mo5091B(C12352o41 c12352o41, Object obj) {
        ((HashMap) this.f11081b).put(c12352o41, Xx2.m8322u((Xx2) this.f11080a, c12352o41, obj));
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: a */
    public void mo5092a() {
        Xx2 xx2 = (Xx2) this.f11082c;
        C7576kx c7576kx = (C7576kx) this.f11084e;
        HashMap hashMap = (HashMap) this.f11081b;
        AbstractC10379bz0.m10865q(hashMap, "arguments");
        boolean z = false;
        if (c7576kx.equals(AbstractC10791eY1.f44217b)) {
            Object obj = hashMap.get(C12352o41.m32908e("value"));
            C11565jE0 c11565jE0 = obj instanceof C11565jE0 ? (C11565jE0) obj : null;
            if (c11565jE0 != null) {
                Object obj2 = c11565jE0.f7786a;
                C11239hE0 c11239hE0 = obj2 instanceof C11239hE0 ? (C11239hE0) obj2 : null;
                if (c11239hE0 != null) {
                    z = xx2.m8338S(c11239hE0.f46185a.f53643a);
                }
            }
        }
        if (z || xx2.m8338S(c7576kx)) {
            return;
        }
        ((List) this.f11085f).add(new C0633Jd(((InterfaceC6464dx) this.f11083d).mo2810h(), hashMap, (IX1) this.f11086g));
    }

    /* renamed from: b */
    public void m5351b(Activity activity) {
        C7385a c7385a = (C7385a) this.f11085f;
        c7385a.m31259c();
        try {
            if (!m5354e()) {
                c7385a.close();
                return;
            }
            m5355f(new RunnableC6942b(this, activity, 0), "FrameMetricsAggregator.add");
            C6944c m5352c = m5352c();
            if (m5352c != null) {
                ((WeakHashMap) this.f11083d).put(activity, m5352c);
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: c */
    public C6944c m5352c() {
        int i;
        int i2;
        SparseIntArray sparseIntArray;
        if (!m5354e() || !((Boolean) ((C7390f) this.f11086g).m31291a()).booleanValue()) {
            return null;
        }
        SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) ((FrameMetricsAggregator) ((C7390f) this.f11080a).m31291a()).f20823a.f20129b;
        int i3 = 0;
        if (sparseIntArrayArr.length <= 0 || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i = 0;
            i2 = 0;
        } else {
            int i4 = 0;
            i = 0;
            i2 = 0;
            while (i3 < sparseIntArray.size()) {
                int keyAt = sparseIntArray.keyAt(i3);
                int valueAt = sparseIntArray.valueAt(i3);
                i4 += valueAt;
                if (keyAt > 700) {
                    i2 += valueAt;
                } else if (keyAt > 16) {
                    i += valueAt;
                }
                i3++;
            }
            i3 = i4;
        }
        return new C6944c(i3, i, i2);
    }

    /* renamed from: d */
    public Integer m5353d(int i) {
        Integer num = (Integer) ((LinkedHashMap) this.f11085f).get(Integer.valueOf(i));
        if (num != null) {
            return num;
        }
        C0983Ok c0983Ok = (C0983Ok) this.f11083d;
        if (c0983Ok != null) {
            return c0983Ok.m5353d(i);
        }
        return null;
    }

    /* renamed from: e */
    public boolean m5354e() {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f11081b;
        return ((Boolean) ((C7390f) this.f11086g).m31291a()).booleanValue() && sentryAndroidOptions.isEnableFramesTracking() && !sentryAndroidOptions.isEnablePerformanceV2();
    }

    /* renamed from: f */
    public void m5355f(Runnable runnable, String str) {
        try {
            if (C6981e.f48074a.mo30837a()) {
                runnable.run();
                return;
            }
            C6926T c6926t = (C6926T) this.f11084e;
            ((Handler) c6926t.f47826a).post(new RunnableC7029w0(this, runnable, str, 1));
        } catch (Throwable unused) {
            if (str != null) {
                ((SentryAndroidOptions) this.f11081b).getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to execute ".concat(str), new Object[0]);
            }
        }
    }

    /* renamed from: g */
    public C0983Ok m5356g(List list) {
        AbstractC10379bz0.m10865q(list, "typeParameters");
        C0983Ok c0983Ok = new C0983Ok((InterfaceC12681q41) this.f11080a, (QU1) this.f11081b, (Bm2) this.f11082c, this, (List) this.f11084e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9073Hu1 c9073Hu1 = (C9073Hu1) it.next();
            ((LinkedHashMap) c0983Ok.f11085f).put(Integer.valueOf(c9073Hu1.f6072e), Integer.valueOf(c9073Hu1.f6071d));
        }
        return c0983Ok;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new C14250zk2((Context) ((Provider) this.f11080a).get(), (C10547d01) ((Provider) this.f11081b).get(), (H20) ((Provider) this.f11082c).get(), (C10252bB0) ((C12555pI1) this.f11083d).get(), (Executor) ((Provider) this.f11084e).get(), (InterfaceC13334u42) ((Provider) this.f11085f).get(), new C9695Th1(), new C9523Qc1(9), (InterfaceC0998Ox) ((Provider) this.f11086g).get());
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: m */
    public void mo5102m(C12352o41 c12352o41, C7773nx c7773nx) {
        ((HashMap) this.f11081b).put(c12352o41, new C11565jE0(new C11239hE0(c7773nx)));
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: o */
    public InterfaceC12062mI0 mo5103o(C12352o41 c12352o41) {
        return new C1320Ts((Xx2) this.f11080a, c12352o41, this);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: q */
    public void mo5104q(C12352o41 c12352o41, C7576kx c7576kx, C12352o41 c12352o412) {
        ((HashMap) this.f11081b).put(c12352o41, new B10(c7576kx, c12352o412));
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: u */
    public InterfaceC11899lI0 mo5105u(C7576kx c7576kx, C12352o41 c12352o41) {
        ArrayList arrayList = new ArrayList();
        C0983Ok m8340U = ((Xx2) this.f11080a).m8340U(c7576kx, IX1.f6443j9, arrayList);
        O02 o02 = new O02();
        o02.f10594b = m8340U;
        o02.f10595c = this;
        o02.f10596d = c12352o41;
        o02.f10597e = arrayList;
        o02.f10593a = m8340U;
        return o02;
    }
}
