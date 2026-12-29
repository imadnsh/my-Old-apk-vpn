package p000;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: Ei0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8886Ei0 implements InterfaceC11419iM1, InterfaceC9957Yd1, N20 {

    /* renamed from: o */
    public static final String f3589o = C13996y80.m35990l("GreedyScheduler");

    /* renamed from: a */
    public final Context f3590a;

    /* renamed from: c */
    public final C0556IQ f3592c;

    /* renamed from: d */
    public boolean f3593d;

    /* renamed from: g */
    public final C12971rs1 f3596g;

    /* renamed from: h */
    public final C11254hL1 f3597h;

    /* renamed from: i */
    public final C8087sD f3598i;

    /* renamed from: k */
    public Boolean f3600k;

    /* renamed from: l */
    public final C12835r11 f3601l;

    /* renamed from: m */
    public final InterfaceC13503v62 f3602m;

    /* renamed from: n */
    public final C8508yU f3603n;

    /* renamed from: b */
    public final HashMap f3591b = new HashMap();

    /* renamed from: e */
    public final Object f3594e = new Object();

    /* renamed from: f */
    public final PH1 f3595f = new PH1(3);

    /* renamed from: j */
    public final HashMap f3599j = new HashMap();

    public C8886Ei0(Context context, C8087sD c8087sD, C11620jd2 c11620jd2, C12971rs1 c12971rs1, C11254hL1 c11254hL1, InterfaceC13503v62 interfaceC13503v62) {
        this.f3590a = context;
        C0941O5 c0941o5 = c8087sD.f56814f;
        this.f3592c = new C0556IQ(this, c0941o5, c8087sD.f56811c);
        this.f3603n = new C8508yU(c0941o5, c11254hL1);
        this.f3602m = interfaceC13503v62;
        this.f3601l = new C12835r11(c11620jd2);
        this.f3598i = c8087sD;
        this.f3596g = c12971rs1;
        this.f3597h = c11254hL1;
    }

    @Override // p000.N20
    /* renamed from: a */
    public final void mo441a(Tu2 tu2, boolean z) {
        ZA0 za0;
        RZ1 m5583j = this.f3595f.m5583j(tu2);
        if (m5583j != null) {
            this.f3603n.m36096a(m5583j);
        }
        synchronized (this.f3594e) {
            za0 = (ZA0) this.f3591b.remove(tu2);
        }
        if (za0 != null) {
            C13996y80.m35989h().m35991e(f3589o, "Stopping tracking for " + tu2);
            za0.mo8854c(null);
        }
        if (z) {
            return;
        }
        synchronized (this.f3594e) {
            this.f3599j.remove(tu2);
        }
    }

    @Override // p000.InterfaceC11419iM1
    /* renamed from: b */
    public final void mo1946b(String str) {
        Runnable runnable;
        if (this.f3600k == null) {
            this.f3600k = Boolean.valueOf(AbstractC12482os1.m33098a(this.f3590a, this.f3598i));
        }
        boolean booleanValue = this.f3600k.booleanValue();
        String str2 = f3589o;
        if (!booleanValue) {
            C13996y80.m35989h().m35995k(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f3593d) {
            this.f3596g.m33981a(this);
            this.f3593d = true;
        }
        C13996y80.m35989h().m35991e(str2, "Cancelling work ID " + str);
        C0556IQ c0556iq = this.f3592c;
        if (c0556iq != null && (runnable = (Runnable) c0556iq.f6357d.remove(str)) != null) {
            ((Handler) c0556iq.f6355b.f10640b).removeCallbacks(runnable);
        }
        for (RZ1 rz1 : this.f3595f.m5584k(str)) {
            this.f3603n.m36096a(rz1);
            C11254hL1 c11254hL1 = this.f3597h;
            c11254hL1.getClass();
            c11254hL1.m30044g(rz1, -512);
        }
    }

    @Override // p000.InterfaceC11419iM1
    /* renamed from: c */
    public final void mo1947c(C12655pv2... c12655pv2Arr) {
        long max;
        if (this.f3600k == null) {
            this.f3600k = Boolean.valueOf(AbstractC12482os1.m33098a(this.f3590a, this.f3598i));
        }
        if (!this.f3600k.booleanValue()) {
            C13996y80.m35989h().m35995k(f3589o, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f3593d) {
            this.f3596g.m33981a(this);
            this.f3593d = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C12655pv2 c12655pv2 : c12655pv2Arr) {
            if (!this.f3595f.m5580g(Xo2.m8272a(c12655pv2))) {
                synchronized (this.f3594e) {
                    try {
                        Tu2 m8272a = Xo2.m8272a(c12655pv2);
                        C8832Di0 c8832Di0 = (C8832Di0) this.f3599j.get(m8272a);
                        if (c8832Di0 == null) {
                            int i = c12655pv2.f55197k;
                            this.f3598i.f56811c.getClass();
                            c8832Di0 = new C8832Di0(i, System.currentTimeMillis());
                            this.f3599j.put(m8272a, c8832Di0);
                        }
                        max = (Math.max((c12655pv2.f55197k - c8832Di0.f2857a) - 5, 0) * DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) + c8832Di0.f2858b;
                    } finally {
                    }
                }
                long max2 = Math.max(c12655pv2.m33446a(), max);
                this.f3598i.f56811c.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (c12655pv2.f55188b == Vu2.f16571a) {
                    if (currentTimeMillis < max2) {
                        C0556IQ c0556iq = this.f3592c;
                        if (c0556iq != null) {
                            C0941O5 c0941o5 = c0556iq.f6355b;
                            HashMap hashMap = c0556iq.f6357d;
                            Runnable runnable = (Runnable) hashMap.remove(c12655pv2.f55187a);
                            if (runnable != null) {
                                ((Handler) c0941o5.f10640b).removeCallbacks(runnable);
                            }
                            RunnableC12605pf0 runnableC12605pf0 = new RunnableC12605pf0(c0556iq, false, c12655pv2, 29);
                            hashMap.put(c12655pv2.f55187a, runnableC12605pf0);
                            ((C13252td1) c0556iq.f6356c).getClass();
                            ((Handler) c0941o5.f10640b).postDelayed(runnableC12605pf0, max2 - System.currentTimeMillis());
                        }
                    } else if (c12655pv2.m33447b()) {
                        C7876pE c7876pE = c12655pv2.f55196j;
                        if (c7876pE.f54649c) {
                            C13996y80.m35989h().m35991e(f3589o, "Ignoring " + c12655pv2 + ". Requires device idle.");
                        } else if (c7876pE.m33189a()) {
                            C13996y80.m35989h().m35991e(f3589o, "Ignoring " + c12655pv2 + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(c12655pv2);
                            hashSet2.add(c12655pv2.f55187a);
                        }
                    } else if (!this.f3595f.m5580g(Xo2.m8272a(c12655pv2))) {
                        C13996y80.m35989h().m35991e(f3589o, "Starting work for " + c12655pv2.f55187a);
                        PH1 ph1 = this.f3595f;
                        ph1.getClass();
                        RZ1 m5586m = ph1.m5586m(Xo2.m8272a(c12655pv2));
                        this.f3603n.m36098c(m5586m);
                        C11254hL1 c11254hL1 = this.f3597h;
                        ((InterfaceC13503v62) c11254hL1.f46235b).m35079a(new RunnableC8478y4((C12971rs1) c11254hL1.f46234a, m5586m, (C12555pI1) null));
                    }
                }
            }
        }
        synchronized (this.f3594e) {
            try {
                if (!hashSet.isEmpty()) {
                    C13996y80.m35989h().m35991e(f3589o, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        C12655pv2 c12655pv22 = (C12655pv2) it.next();
                        Tu2 m8272a2 = Xo2.m8272a(c12655pv22);
                        if (!this.f3591b.containsKey(m8272a2)) {
                            this.f3591b.put(m8272a2, Ju2.m3930a(this.f3601l, c12655pv22, ((C10859ev2) this.f3602m).f44477b, this));
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // p000.InterfaceC9957Yd1
    /* renamed from: d */
    public final void mo1948d(C12655pv2 c12655pv2, AbstractC8355wE abstractC8355wE) {
        Tu2 m8272a = Xo2.m8272a(c12655pv2);
        boolean z = abstractC8355wE instanceof C8223uE;
        C11254hL1 c11254hL1 = this.f3597h;
        C8508yU c8508yU = this.f3603n;
        String str = f3589o;
        PH1 ph1 = this.f3595f;
        if (z) {
            if (ph1.m5580g(m8272a)) {
                return;
            }
            C13996y80.m35989h().m35991e(str, "Constraints met: Scheduling work ID " + m8272a);
            RZ1 m5586m = ph1.m5586m(m8272a);
            c8508yU.m36098c(m5586m);
            ((InterfaceC13503v62) c11254hL1.f46235b).m35079a(new RunnableC8478y4((C12971rs1) c11254hL1.f46234a, m5586m, (C12555pI1) null));
            return;
        }
        C13996y80.m35989h().m35991e(str, "Constraints not met: Cancelling work ID " + m8272a);
        RZ1 m5583j = ph1.m5583j(m8272a);
        if (m5583j != null) {
            c8508yU.m36096a(m5583j);
            int i = ((C8289vE) abstractC8355wE).f58921a;
            c11254hL1.getClass();
            c11254hL1.m30044g(m5583j, i);
        }
    }

    @Override // p000.InterfaceC11419iM1
    /* renamed from: e */
    public final boolean mo1949e() {
        return false;
    }
}
