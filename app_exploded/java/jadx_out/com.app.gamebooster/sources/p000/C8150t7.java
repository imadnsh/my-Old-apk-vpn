package p000;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.View;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: t7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8150t7 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f57557i;

    /* renamed from: j */
    public final /* synthetic */ Object f57558j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8150t7(Object obj, int i) {
        super(1);
        this.f57557i = i;
        this.f57558j = obj;
    }

    /* JADX WARN: Type inference failed for: r14v85, types: [EI0, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r1v8, types: [eo1, u7] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 0;
        switch (this.f57557i) {
            case 0:
                InterfaceC8216u7 interfaceC8216u7 = (InterfaceC8216u7) obj;
                C13534vJ0 c13534vJ0 = (C13534vJ0) this.f57558j;
                if (interfaceC8216u7.mo29117M() != Integer.MAX_VALUE) {
                    if (interfaceC8216u7.mo29119a().f58961b) {
                        interfaceC8216u7.mo29127w();
                    }
                    for (Map.Entry entry : interfaceC8216u7.mo29119a().f58966g.entrySet()) {
                        C13534vJ0.m35110a(c13534vJ0, (C9916Xk0) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC8216u7.mo29116J());
                    }
                    AbstractC11715k91 abstractC11715k91 = interfaceC8216u7.mo29116J().f50655q;
                    AbstractC10379bz0.m10862n(abstractC11715k91);
                    while (!abstractC11715k91.equals(c13534vJ0.f58960a.mo29116J())) {
                        for (C9916Xk0 c9916Xk0 : c13534vJ0.m35111b(abstractC11715k91).keySet()) {
                            C13534vJ0.m35110a(c13534vJ0, c9916Xk0, c13534vJ0.m35112c(abstractC11715k91, c9916Xk0), abstractC11715k91);
                        }
                        abstractC11715k91 = abstractC11715k91.f50655q;
                        AbstractC10379bz0.m10862n(abstractC11715k91);
                    }
                }
                return Ti2.f14964a;
            case 1:
                return Boolean.valueOf(((C11612jb0) obj).m31634y0(((C9030Ha0) this.f57558j).f5857a));
            case 2:
                VT0 vt0 = (VT0) obj;
                AndroidComposeView androidComposeView = ((C7588l8) this.f57558j).f51375b;
                if (androidComposeView.getInsetsListener().f17299e.m4510h() > 0) {
                    C12515p31 c12515p31 = AbstractC10530cu2.f42883a;
                    vt0.f16266a = true;
                    YT0 yt0 = vt0.f16269d;
                    YI0 mo8622z0 = yt0.mo8622z0();
                    if (C14125yx0.m36232a(vt0.f16267b, 9223372034707292159L)) {
                        vt0.f16267b = FB1.m2126A0(mo8622z0.mo8549O(0L));
                        vt0.f16268c = mo8622z0.mo8555o();
                    }
                    yt0.mo8609B0().f20652H.m36056b();
                    long mo8555o = mo8622z0.mo8555o();
                    O31 o31 = androidComposeView.getInsetsListener().f17298d;
                    int i2 = (int) (mo8555o >> 32);
                    int i3 = (int) (mo8555o & 4294967295L);
                    InterfaceC10203au2[] interfaceC10203au2Arr = AbstractC10530cu2.f42884b;
                    int length = interfaceC10203au2Arr.length;
                    int i4 = 0;
                    while (i4 < length) {
                        InterfaceC10203au2 interfaceC10203au2 = interfaceC10203au2Arr[i4];
                        Object m5135g = o31.m5135g(interfaceC10203au2);
                        AbstractC10379bz0.m10862n(m5135g);
                        C12323nu2 c12323nu2 = (C12323nu2) m5135g;
                        C10366bu2 c10366bu2 = (C10366bu2) interfaceC10203au2;
                        int i5 = i2;
                        AbstractC10530cu2.m28621a(vt0, c10366bu2.f22137c, c12323nu2.f53619h, i5, i3);
                        if (((Boolean) c12323nu2.f53613b.getValue()).booleanValue()) {
                            AbstractC10530cu2.m28621a(vt0, c12323nu2.f53617f, c12323nu2.f53621j, i5, i3);
                            AbstractC10530cu2.m28621a(vt0, c12323nu2.f53618g, c12323nu2.f53622k, i5, i3);
                        }
                        AbstractC10530cu2.m28621a(vt0, c10366bu2.f22138d, c12323nu2.f53620i, i5, i3);
                        i4++;
                        i2 = i5;
                    }
                    E31 e31 = androidComposeView.getInsetsListener().f17300f;
                    if (e31.m1776i()) {
                        C11930lX1 c11930lX1 = androidComposeView.getInsetsListener().f17301g;
                        Object[] objArr = e31.f3111a;
                        int i6 = e31.f3112b;
                        while (i < i6) {
                            V31 v31 = (V31) objArr[i];
                            C8860Dw0 c8860Dw0 = (C8860Dw0) c11930lX1.get(i);
                            Rect rect = (Rect) v31.getValue();
                            vt0.m7626a(c8860Dw0.m1674b(), rect.left);
                            vt0.m7626a(c8860Dw0.m1676d(), rect.top);
                            vt0.m7626a(c8860Dw0.m1675c(), rect.right);
                            vt0.m7626a(c8860Dw0.m1673a(), rect.bottom);
                            i++;
                        }
                    }
                }
                return Ti2.f14964a;
            case 3:
                return Boolean.valueOf(((AbstractC13800wx0) this.f57558j).m35547a(((QP1) obj).f12462g));
            case 4:
                return Boolean.valueOf(QF0.m5975g((QP1) obj, (Resources) this.f57558j));
            case 5:
                return new C0747L8((C1232SU) this.f57558j, i);
            case 6:
                ((LayoutNode) this.f57558j).m9486c0((InterfaceC2015cR) obj);
                return Ti2.f14964a;
            case 7:
                return Boolean.valueOf(AbstractC10379bz0.m10859k(obj, this.f57558j));
            case 8:
                ((C13786ws1) ((InterfaceC14273zs1) this.f57558j)).mo30060l(null);
                return Ti2.f14964a;
            case 9:
                C11403iE1 c11403iE1 = (C11403iE1) obj;
                C8393wq c8393wq = (C8393wq) this.f57558j;
                if (c8393wq.isAttached()) {
                    AbstractC13263th0.m34687G(c8393wq.getCoroutineScope(), null, null, new C8329vq(c8393wq, c11403iE1, null), 3);
                }
                return Ti2.f14964a;
            case 10:
                InterfaceC0683KE interfaceC0683KE = (InterfaceC0683KE) obj;
                ((C6471e3) this.f57558j).invoke(interfaceC0683KE);
                ((C13697wJ0) interfaceC0683KE).m35344a();
                return Ti2.f14964a;
            case 11:
                long j = ((C13089sd1) obj).f57104a;
                C0803Ly c0803Ly = (C0803Ly) this.f57558j;
                AbstractC13263th0.m34687G(c0803Ly.getCoroutineScope(), null, null, new C0590Iy(c0803Ly, j, null), 3);
                return Ti2.f14964a;
            case 12:
                C7821od c7821od = (C7821od) obj;
                float f = c7821od.f54105b;
                float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f3 = c7821od.f54106c;
                if (f3 < -0.5f) {
                    f3 = -0.5f;
                }
                if (f3 > 0.5f) {
                    f3 = 0.5f;
                }
                float f4 = c7821od.f54107d;
                float f5 = f4 >= -0.5f ? f4 : -0.5f;
                float f6 = f5 <= 0.5f ? f5 : 0.5f;
                float f7 = c7821od.f54104a;
                if (f7 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    f2 = f7;
                }
                return new C8604zz(C8604zz.m36407a(AbstractC14007yB2.m36026d(f, f3, f6, f2 <= 1.0f ? f2 : 1.0f, C1067Pz.f12111x), (AbstractC0934Nz) this.f57558j));
            case 13:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.f57558j).cancel();
                }
                return Ti2.f14964a;
            case 14:
                return Boolean.valueOf(!AbstractC10379bz0.m10859k(obj, ((C10645de2) this.f57558j).f43504d.getValue()));
            case 15:
                Throwable th = (Throwable) obj;
                C0022AK c0022ak = (C0022AK) this.f57558j;
                C13497v42 c13497v42 = c0022ak.f164j;
                if (th != null) {
                    c0022ak.f162h.m5889K(new V70(th));
                }
                if (c13497v42.isInitialized()) {
                    ((C13178t70) c13497v42.getValue()).close();
                }
                return Ti2.f14964a;
            case 16:
                YP1 yp1 = (YP1) obj;
                V31 v312 = (V31) this.f57558j;
                if (!AbstractC13814x12.m35599K0((CharSequence) v312.getValue())) {
                    String str = (String) v312.getValue();
                    InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
                    yp1.mo100a(UP1.f15404L, str);
                }
                return Ti2.f14964a;
            case 17:
                WP1.m7939b((YP1) obj, (String) ((Pair) this.f57558j).f51157a);
                return Ti2.f14964a;
            case 18:
                Map.Entry entry2 = (Map.Entry) obj;
                AbstractC10379bz0.m10865q(entry2, "entry");
                Collection collection = (Collection) this.f57558j;
                View view = (View) entry2.getValue();
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                return Boolean.valueOf(AbstractC8207tz.m34790L0(collection, AbstractC12631pn2.m33417f(view)));
            case 19:
                C0902NV c0902nv = (C0902NV) obj;
                if (!c0902nv.getNode().isAttached()) {
                    return EnumC14070ye2.f61312b;
                }
                C0902NV c0902nv2 = c0902nv.f10194b;
                if (c0902nv2 != null) {
                    C8150t7 c8150t7 = new C8150t7((Ow2) this.f57558j, 19);
                    if (c8150t7.invoke(c0902nv2) == EnumC14070ye2.f61311a) {
                        AbstractC9028Gz0.m2878e0(c0902nv2, c8150t7);
                    }
                }
                c0902nv.f10194b = null;
                c0902nv.f10193a = null;
                return EnumC14070ye2.f61311a;
            case 20:
                return new C14125yx0((0 << 32) | (((Number) ((Function1) this.f57558j).invoke(Integer.valueOf((int) (((C9024Gx0) obj).f5379a & 4294967295L)))).intValue() & 4294967295L));
            case 21:
                return new C14125yx0((0 << 32) | (((Number) ((EI0) this.f57558j).invoke(Integer.valueOf((int) (((C9024Gx0) obj).f5379a & 4294967295L)))).intValue() & 4294967295L));
            case 22:
                Ti2 ti2 = Ti2.f14964a;
                if (AbstractC9262Lh0.f8818b.compareAndSet(false, true)) {
                    ((C7496jr) this.f57558j).mo30060l(ti2);
                }
                return ti2;
            case 23:
                InterfaceC0562IW interfaceC0562IW = (InterfaceC0562IW) obj;
                C12940ri0 c12940ri0 = (C12940ri0) this.f57558j;
                InterfaceC11809km1 interfaceC11809km1 = c12940ri0.f56367l;
                if (c12940ri0.f56369n && c12940ri0.f56378w && interfaceC11809km1 != null) {
                    C0495HS mo3594h0 = interfaceC0562IW.mo3594h0();
                    long m3158G = mo3594h0.m3158G();
                    mo3594h0.m3155B().mo28761n();
                    try {
                        ((C0495HS) ((Q71) mo3594h0.f5793a).f12243a).m3155B().mo28749b(interfaceC11809km1);
                        c12940ri0.m33938c(interfaceC0562IW);
                    } finally {
                        mo3594h0.m3155B().mo28755h();
                        mo3594h0.m3172V(m3158G);
                    }
                } else {
                    c12940ri0.m33938c(interfaceC0562IW);
                }
                return Ti2.f14964a;
            case 24:
                InterfaceC0562IW interfaceC0562IW2 = (InterfaceC0562IW) obj;
                C13429ui0 c13429ui0 = (C13429ui0) this.f57558j;
                InterfaceC8202tu m3155B = interfaceC0562IW2.mo3594h0().m3155B();
                Function2 function2 = c13429ui0.f58600d;
                if (function2 != null) {
                    function2.invoke(m3155B, (C12940ri0) interfaceC0562IW2.mo3594h0().f5794b);
                }
                return Ti2.f14964a;
            case 25:
                AbstractC13114sl2 abstractC13114sl2 = (AbstractC13114sl2) obj;
                C9210Ki0 c9210Ki0 = (C9210Ki0) this.f57558j;
                c9210Ki0.m4168g(abstractC13114sl2);
                Function1 function1 = c9210Ki0.f8128i;
                if (function1 != null) {
                    function1.invoke(abstractC13114sl2);
                }
                return Ti2.f14964a;
            case 26:
                InputConnectionC14225zc1 inputConnectionC14225zc1 = (InputConnectionC14225zc1) obj;
                InputConnectionC10098aE1 inputConnectionC10098aE1 = inputConnectionC14225zc1.f61907b;
                if (inputConnectionC10098aE1 != null) {
                    inputConnectionC14225zc1.m36333a(inputConnectionC10098aE1);
                    inputConnectionC14225zc1.f61907b = null;
                }
                C9130Iw0 c9130Iw0 = (C9130Iw0) this.f57558j;
                X31 x31 = c9130Iw0.f6720d;
                Object[] objArr2 = x31.f17378a;
                int i7 = x31.f17380c;
                while (true) {
                    if (i >= i7) {
                        i = -1;
                    } else if (!AbstractC10379bz0.m10859k((C11662jr2) objArr2[i], inputConnectionC14225zc1)) {
                        i++;
                    }
                }
                if (i >= 0) {
                    x31.m8116l(i);
                }
                if (x31.f17380c == 0) {
                    c9130Iw0.f6718b.invoke();
                }
                return Ti2.f14964a;
            case 27:
                C9888Wx0 c9888Wx0 = (C9888Wx0) this.f57558j;
                synchronized (c9888Wx0.f17321c) {
                    c9888Wx0.f17322d = 5;
                    c9888Wx0.f17324f = null;
                }
                return Ti2.f14964a;
            case 28:
                Throwable th2 = (Throwable) obj;
                C10415cB0 c10415cB0 = (C10415cB0) this.f57558j;
                if (th2 == null) {
                    if (!c10415cB0.f22305a.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                } else if (th2 instanceof CancellationException) {
                    c10415cB0.f22305a.cancel(true);
                } else {
                    C12246nS1 c12246nS1 = c10415cB0.f22305a;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    c12246nS1.m32703i(th2);
                }
                return Ti2.f14964a;
            default:
                ((X31) this.f57558j).m8107b((InterfaceC10876f11) obj);
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C8150t7(Function1 function1) {
        super(1);
        this.f57557i = 21;
        this.f57558j = (EI0) function1;
    }
}
