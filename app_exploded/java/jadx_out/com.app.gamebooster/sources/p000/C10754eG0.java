package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.ads.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: eG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10754eG0 extends AbstractC12320nt2 implements InterfaceC9255Ld1 {

    /* renamed from: a */
    public final C2024cZ f43981a;

    /* renamed from: b */
    public final ViewGroup f43982b;

    /* renamed from: c */
    public final S92 f43983c;

    /* renamed from: d */
    public final C10917fG0 f43984d;

    /* renamed from: e */
    public final int f43985e;

    /* renamed from: f */
    public double f43986f;

    /* renamed from: g */
    public double f43987g;

    /* renamed from: h */
    public boolean f43988h;

    /* renamed from: i */
    public boolean f43989i;

    /* renamed from: j */
    public int f43990j;

    /* renamed from: k */
    public int f43991k;

    /* renamed from: l */
    public C9867Wm1 f43992l;

    /* renamed from: m */
    public final HashSet f43993m;

    /* renamed from: n */
    public boolean f43994n;

    /* renamed from: o */
    public final ViewTreeObserverOnGlobalFocusChangeListenerC13571vb0 f43995o;

    /* renamed from: p */
    public final C13734wb0 f43996p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10754eG0(C2024cZ c2024cZ, ViewGroup viewGroup, S92 s92, C10917fG0 c10917fG0) {
        super(1);
        AbstractC10379bz0.m10865q(c10917fG0, "config");
        this.f43981a = c2024cZ;
        this.f43982b = viewGroup;
        this.f43983c = s92;
        this.f43984d = c10917fG0;
        this.f43985e = LV1.m4350F(c2024cZ);
        this.f43986f = m29028c(null);
        this.f43987g = m29028c(null);
        this.f43991k = -1;
        this.f43993m = new HashSet();
        ViewTreeObserverOnGlobalFocusChangeListenerC13571vb0 viewTreeObserverOnGlobalFocusChangeListenerC13571vb0 = new ViewTreeObserverOnGlobalFocusChangeListenerC13571vb0(this, 1);
        this.f43995o = viewTreeObserverOnGlobalFocusChangeListenerC13571vb0;
        this.f43996p = new C13734wb0(viewGroup, c2024cZ, s92);
        viewGroup.getViewTreeObserver().addOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC13571vb0);
    }

    /* renamed from: a */
    public final void m29026a() {
        this.f43992l = null;
        this.f43982b.getViewTreeObserver().removeOnGlobalFocusChangeListener(this.f43995o);
        C13734wb0 c13734wb0 = this.f43996p;
        if (c13734wb0 != null) {
            ((ViewGroup) c13734wb0.f59800b).getViewTreeObserver().removeOnGlobalFocusChangeListener((ViewTreeObserverOnGlobalFocusChangeListenerC13571vb0) c13734wb0.f59810l);
            c13734wb0.m35480b();
        }
    }

    /* renamed from: b */
    public final void m29027b() {
        C9867Wm1 c9867Wm1 = this.f43992l;
        if (c9867Wm1 == null) {
            return;
        }
        this.f43992l = null;
        C13734wb0 c13734wb0 = this.f43996p;
        if (c13734wb0 != null) {
            c13734wb0.m35481c();
        }
        C2024cZ c2024cZ = this.f43981a;
        T92.m6942a(this.f43983c, c2024cZ.getId(), new IG0(this.f43985e, c2024cZ.getId(), IG0.f6252g, c9867Wm1.f17180a, c9867Wm1.f17181b, c9867Wm1.f17182c, c9867Wm1.f17183d));
    }

    /* renamed from: c */
    public final double m29028c(Qt2 qt2) {
        C9670Sw0 mo2445g;
        C9670Sw0 mo2445g2;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Qt2 m33688a = AbstractC12794qn2.m33688a(this.f43982b);
        if (qt2 == null) {
            qt2 = m33688a;
        }
        int i = 0;
        int i2 = (qt2 == null || (mo2445g2 = qt2.f12764a.mo2445g(8)) == null) ? 0 : mo2445g2.f14255d;
        if (!this.f43984d.f44847a && m33688a != null && (mo2445g = m33688a.f12764a.mo2445g(2)) != null) {
            i = mo2445g.f14255d;
        }
        double m34148B = AbstractC13032sC2.m34148B(i2 - i);
        return m34148B < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : m34148B;
    }

    /* renamed from: d */
    public final WritableMap m29029d(double d) {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putDouble("height", d);
        createMap.putInt("duration", this.f43990j);
        createMap.putDouble("timestamp", System.currentTimeMillis());
        createMap.putInt("target", this.f43991k);
        WeakReference weakReference = AbstractC10379bz0.f22188j;
        String str = null;
        EditText editText = weakReference != null ? (EditText) weakReference.get() : null;
        if (editText != null) {
            int inputType = editText.getInputType() & 15;
            int inputType2 = editText.getInputType() & 4080;
            str = inputType2 == 32 ? "email-address" : inputType2 == 16 ? "url" : inputType2 == 144 ? "visible-password" : inputType == 2 ? ((editText.getInputType() & 8192) == 0 || (editText.getInputType() & 4096) != 0) ? (editText.getInputType() & 4096) != 0 ? "numeric" : "number-pad" : "decimal-pad" : inputType == 3 ? "phone-pad" : BuildConfig.FLAVOR;
        }
        createMap.putString("type", str);
        S92 s92 = this.f43983c;
        String str2 = "light";
        if (s92 != null && IK1.m3485j0(s92)) {
            str2 = "dark";
        }
        createMap.putString("appearance", str2);
        return createMap;
    }

    /* renamed from: e */
    public final boolean m29030e() {
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Qt2 m33688a = AbstractC12794qn2.m33688a(this.f43982b);
        if (m33688a != null) {
            return m33688a.f12764a.mo2450q(8);
        }
        return false;
    }

    /* renamed from: f */
    public final void m29031f(double d) {
        this.f43990j = 0;
        C13734wb0 c13734wb0 = this.f43996p;
        if (c13734wb0 != null) {
            c13734wb0.m35481c();
        }
        WritableMap m29029d = m29029d(d);
        S92 s92 = this.f43983c;
        T92.m6943b(s92, "KeyboardController::keyboardWillShow", m29029d);
        Iterator it = Uv2.m7484S(IG0.f6252g, IG0.f6251f, IG0.f6253h).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C2024cZ c2024cZ = this.f43981a;
            if (!hasNext) {
                T92.m6943b(s92, "KeyboardController::keyboardDidShow", m29029d(d));
                T92.m6944c(s92, c2024cZ.getId());
                this.f43986f = d;
                return;
            } else {
                HG0 hg0 = (HG0) it.next();
                T92.m6942a(s92, c2024cZ.getId(), new IG0(this.f43985e, c2024cZ.getId(), hg0, d, 1.0d, 0, this.f43991k));
            }
        }
    }

    /* renamed from: g */
    public final void m29032g(Boolean bool, Double d) {
        double doubleValue = d != null ? d.doubleValue() : m29028c(null);
        boolean booleanValue = bool != null ? bool.booleanValue() : m29030e();
        this.f43988h = booleanValue;
        this.f43987g = doubleValue;
        this.f43989i = false;
        this.f43990j = 0;
        this.f43992l = null;
        String concat = "KeyboardController::".concat(!booleanValue ? "keyboardDidHide" : "keyboardDidShow");
        WritableMap m29029d = m29029d(doubleValue);
        S92 s92 = this.f43983c;
        T92.m6943b(s92, concat, m29029d);
        for (HG0 hg0 : Uv2.m7484S(IG0.f6252g, IG0.f6251f, IG0.f6253h)) {
            C2024cZ c2024cZ = this.f43981a;
            T92.m6942a(s92, c2024cZ.getId(), new IG0(this.f43985e, c2024cZ.getId(), hg0, doubleValue, !this.f43988h ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : 1.0d, this.f43990j, this.f43991k));
        }
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        AbstractC10379bz0.m10865q(view, "v");
        double m29028c = m29028c(null);
        boolean z = this.f43988h && m29030e();
        boolean z2 = this.f43989i || AbstractC8978Ga2.f5104k;
        boolean z3 = z && !z2;
        double d = this.f43986f;
        boolean z4 = d == m29028c;
        if (z3 && !z4 && !AbstractC11080gG0.f45490a) {
            AbstractC10379bz0.m10865q("onApplyWindowInsets: " + d + " -> " + m29028c, "message");
            m29031f(m29028c);
            return qt2;
        }
        double m29028c2 = m29028c(qt2);
        if (this.f43987g != m29028c2 && !z2 && !this.f43994n) {
            boolean z5 = AbstractC11080gG0.f45490a;
            AbstractC10379bz0.m10865q("detected desynchronized state - force updating it: " + m29028c2, "message");
            m29032g(Boolean.valueOf(m29028c2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), Double.valueOf(m29028c2));
        }
        return qt2;
    }

    @Override // p000.AbstractC12320nt2
    public final void onEnd(C13464ut2 c13464ut2) {
        if (!AbstractC13627vt2.m35238e(c13464ut2) || this.f43994n) {
            return;
        }
        this.f43989i = false;
        int mo34462b = (int) c13464ut2.f58704a.mo34462b();
        this.f43990j = mo34462b;
        RunnableC1614YN runnableC1614YN = new RunnableC1614YN(23, this, c13464ut2);
        if (mo34462b == -1) {
            this.f43982b.postDelayed(runnableC1614YN, Lh2.f8826a);
        } else {
            runnableC1614YN.run();
        }
    }

    @Override // p000.AbstractC12320nt2
    public final void onPrepare(C13464ut2 c13464ut2) {
        AbstractC10379bz0.m10865q(c13464ut2, "animation");
        super.onPrepare(c13464ut2);
        if (!AbstractC13627vt2.m35238e(c13464ut2) || this.f43994n) {
            return;
        }
        this.f43989i = true;
    }

    @Override // p000.AbstractC12320nt2
    public final Qt2 onProgress(Qt2 qt2, List list) {
        Object obj;
        AbstractC10379bz0.m10865q(qt2, "insets");
        Mt2 mt2 = qt2.f12764a;
        AbstractC10379bz0.m10865q(list, "runningAnimations");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            C13464ut2 c13464ut2 = (C13464ut2) obj;
            if (AbstractC13627vt2.m35238e(c13464ut2) && !this.f43993m.contains(c13464ut2)) {
                break;
            }
        }
        boolean z = obj == null;
        if (!this.f43994n && !z) {
            C10917fG0 c10917fG0 = this.f43984d;
            c10917fG0.getClass();
            C9670Sw0 mo2445g = mt2.mo2445g(8);
            AbstractC10379bz0.m10864p(mo2445g, "getInsets(...)");
            C9670Sw0 mo2445g2 = mt2.mo2445g(519);
            AbstractC10379bz0.m10864p(mo2445g2, "getInsets(...)");
            if (c10917fG0.f44847a) {
                mo2445g2 = C9670Sw0.f14251e;
            }
            C9670Sw0 m6813c = C9670Sw0.m6813c(mo2445g.f14252a - mo2445g2.f14252a, mo2445g.f14253b - mo2445g2.f14253b, mo2445g.f14254c - mo2445g2.f14254c, mo2445g.f14255d - mo2445g2.f14255d);
            C9670Sw0 m6813c2 = C9670Sw0.m6813c(Math.max(m6813c.f14252a, 0), Math.max(m6813c.f14253b, 0), Math.max(m6813c.f14254c, 0), Math.max(m6813c.f14255d, 0));
            float f = m6813c2.f14255d - m6813c2.f14253b;
            double m34148B = AbstractC13032sC2.m34148B(f);
            double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            try {
                double abs = Math.abs(m34148B / this.f43986f);
                if (!Double.isNaN(abs)) {
                    if (!Double.isInfinite(abs)) {
                        d = abs;
                    }
                }
            } catch (ArithmeticException e) {
                boolean z2 = AbstractC11080gG0.f45490a;
                AbstractC10379bz0.m10865q("Caught arithmetic exception during `progress` calculation: " + e, "message");
            }
            double d2 = d;
            boolean z3 = AbstractC11080gG0.f45490a;
            AbstractC10379bz0.m10865q("DiffY: " + f + " " + m34148B + " " + d2 + " " + AbstractC8978Ga2.f5104k + " " + this.f43991k, "message");
            m29027b();
            if (this.f43989i) {
                HG0 hg0 = AbstractC8978Ga2.f5104k ? IG0.f6254i : IG0.f6251f;
                C2024cZ c2024cZ = this.f43981a;
                T92.m6942a(this.f43983c, c2024cZ.getId(), new IG0(this.f43985e, c2024cZ.getId(), hg0, m34148B, d2, this.f43990j, this.f43991k));
            }
        }
        return qt2;
    }

    @Override // p000.AbstractC12320nt2
    public final C12157mt2 onStart(C13464ut2 c13464ut2, C12157mt2 c12157mt2) {
        if (AbstractC13627vt2.m35238e(c13464ut2) && !this.f43994n) {
            this.f43992l = null;
            this.f43988h = m29030e();
            this.f43990j = (int) c13464ut2.f58704a.mo34462b();
            double m29028c = m29028c(null);
            boolean z = this.f43988h;
            if (z) {
                this.f43986f = m29028c;
            }
            boolean z2 = false;
            boolean z3 = (m29028c == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || this.f43987g == m29028c) ? false : true;
            if (z && this.f43987g != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                z2 = true;
            }
            if (z3 && z2 && AbstractC11080gG0.f45490a) {
                m29031f(m29028c);
                this.f43993m.add(c13464ut2);
                return c12157mt2;
            }
            T92.m6943b(this.f43983c, "KeyboardController::".concat(!z ? "keyboardWillHide" : "keyboardWillShow"), m29029d(m29028c));
            boolean z4 = AbstractC11080gG0.f45490a;
            AbstractC10379bz0.m10865q("HEIGHT:: " + m29028c + " TAG:: " + this.f43991k, "message");
            double d = 0.0d;
            if (this.f43988h) {
                d = 1.0d;
            }
            this.f43992l = new C9867Wm1(m29028c, d, this.f43990j, this.f43991k);
        }
        return c12157mt2;
    }
}
