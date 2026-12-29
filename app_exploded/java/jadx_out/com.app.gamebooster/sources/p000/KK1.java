package p000;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KK1 extends TC1 implements InterfaceC9255Ld1, ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    public WeakReference f7863a;

    /* renamed from: b */
    public C1426VY f7864b;

    /* renamed from: c */
    public C1426VY f7865c;

    /* renamed from: d */
    public boolean f7866d;

    /* renamed from: e */
    public InterfaceC13159t02 f7867e;

    /* renamed from: f */
    public NK1 f7868f;

    /* renamed from: g */
    public EnumC9616Rw0 f7869g;

    public final InterfaceC13159t02 getStateWrapper() {
        return this.f7867e;
    }

    /* renamed from: i */
    public final C9670Sw0 m4109i(C9670Sw0 c9670Sw0) {
        NK1 nk1 = this.f7868f;
        return C9670Sw0.m6813c(nk1 != null ? nk1.f10065a : false ? 0 : c9670Sw0.f14252a, nk1 != null ? nk1.f10066b : false ? 0 : c9670Sw0.f14253b, nk1 != null ? nk1.f10067c : false ? 0 : c9670Sw0.f14254c, nk1 != null ? nk1.f10068d : false ? 0 : c9670Sw0.f14255d);
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        boolean z;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        Mt2 mt2 = qt2.f12764a;
        C9670Sw0 mo2445g = mt2.mo2445g(647);
        AbstractC10379bz0.m10864p(mo2445g, "getInsets(...)");
        if (!mo2445g.equals(this.f7865c)) {
            this.f7865c = new C1426VY(mo2445g.f14252a, mo2445g.f14253b, mo2445g.f14254c, mo2445g.f14255d);
            EnumC9616Rw0 enumC9616Rw0 = this.f7869g;
            enumC9616Rw0.getClass();
            if (enumC9616Rw0 == EnumC9616Rw0.f13531a || enumC9616Rw0 == EnumC9616Rw0.f13532b) {
                this.f7866d = true;
            }
        }
        int i = Build.VERSION.SDK_INT;
        Et2 dt2 = i >= 34 ? new Dt2(qt2) : i >= 31 ? new Ct2(qt2) : i >= 30 ? new Bt2(qt2) : i >= 29 ? new At2(qt2) : new C14115yt2(qt2);
        EnumC9616Rw0 enumC9616Rw02 = this.f7869g;
        enumC9616Rw02.getClass();
        if (enumC9616Rw02 == EnumC9616Rw0.f13531a || enumC9616Rw02 == EnumC9616Rw0.f13532b) {
            C9670Sw0 mo2445g2 = mt2.mo2445g(519);
            AbstractC10379bz0.m10864p(mo2445g2, "getInsets(...)");
            C9670Sw0 m4109i = m4109i(mo2445g2);
            C9670Sw0 mo2445g3 = mt2.mo2445g(128);
            AbstractC10379bz0.m10864p(mo2445g3, "getInsets(...)");
            C9670Sw0 m4109i2 = m4109i(mo2445g3);
            boolean equals = m4109i2.equals(C9670Sw0.f14251e);
            dt2.mo920c(519, m4109i);
            dt2.mo920c(128, m4109i2);
            z = equals;
        } else {
            z = false;
        }
        Qt2 mo353b = dt2.mo353b();
        AbstractC10379bz0.m10864p(mo353b, "build(...)");
        if (i >= 30 || !z) {
            return mo353b;
        }
        Qt2 mo3331a = mo353b.f12764a.mo3331a();
        AbstractC10379bz0.m10864p(mo3331a, "consumeDisplayCutout(...)");
        return mo3331a;
    }

    /* renamed from: k */
    public final void m4110k() {
        EnumC9616Rw0 enumC9616Rw0 = this.f7869g;
        enumC9616Rw0.getClass();
        EnumC9616Rw0 enumC9616Rw02 = EnumC9616Rw0.f13531a;
        C1426VY c1426vy = C1426VY.f16314e;
        C1426VY c1426vy2 = (enumC9616Rw0 == enumC9616Rw02 || enumC9616Rw0 == EnumC9616Rw0.f13533c) ? this.f7864b : c1426vy;
        EnumC9616Rw0 enumC9616Rw03 = this.f7869g;
        enumC9616Rw03.getClass();
        if (enumC9616Rw03 == enumC9616Rw02 || enumC9616Rw03 == EnumC9616Rw0.f13532b) {
            c1426vy = this.f7865c;
        }
        AbstractC10379bz0.m10865q(c1426vy2, "i1");
        AbstractC10379bz0.m10865q(c1426vy, "i2");
        float max = Math.max(c1426vy2.f16315a, c1426vy.f16315a);
        float max2 = Math.max(c1426vy2.f16316b, c1426vy.f16316b);
        float max3 = Math.max(c1426vy2.f16317c, c1426vy.f16317c);
        float max4 = Math.max(c1426vy2.f16318d, c1426vy.f16318d);
        InterfaceC13159t02 stateWrapper = getStateWrapper();
        if (stateWrapper != null) {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            createMap.putDouble("left", AbstractC13263th0.m34702W(max));
            createMap.putDouble("top", AbstractC13263th0.m34702W(max2));
            createMap.putDouble("right", AbstractC13263th0.m34702W(max3));
            createMap.putDouble("bottom", AbstractC13263th0.m34702W(max4));
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            createMap2.putMap("insets", createMap);
            stateWrapper.updateState(createMap2);
        }
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getViewTreeObserver().addOnPreDrawListener(this);
        ViewParent parent = getParent();
        while (parent != null && !(parent instanceof FK1)) {
            parent = parent.getParent();
        }
        FK1 fk1 = parent instanceof FK1 ? (FK1) parent : null;
        if (fk1 == null) {
            super.onAttachedToWindow();
            return;
        }
        ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52 = (ViewOnLayoutChangeListenerC11541j52) fk1;
        viewOnLayoutChangeListenerC11541j52.setOnInterfaceInsetsChangeListener(this);
        this.f7863a = new WeakReference(fk1);
        this.f7864b = viewOnLayoutChangeListenerC11541j52.getInterfaceInsets();
        m4110k();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        FK1 fk1 = (FK1) this.f7863a.get();
        if (fk1 != null) {
            ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52 = (ViewOnLayoutChangeListenerC11541j52) fk1;
            if (AbstractC10379bz0.m10859k(viewOnLayoutChangeListenerC11541j52.f49778l, this)) {
                viewOnLayoutChangeListenerC11541j52.f49778l = null;
                viewOnLayoutChangeListenerC11541j52.f49771e.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC11541j52);
            }
        }
        getViewTreeObserver().removeOnPreDrawListener(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean z = false;
        if (this.f7866d) {
            this.f7866d = false;
            m4110k();
            z = true;
        }
        if (z) {
            requestLayout();
        }
        return !z;
    }

    public final void setEdges(NK1 nk1) {
        AbstractC10379bz0.m10865q(nk1, "edges");
        this.f7868f = nk1;
        requestApplyInsets();
        this.f7866d = true;
    }

    public final void setInsetType(EnumC9616Rw0 enumC9616Rw0) {
        AbstractC10379bz0.m10865q(enumC9616Rw0, "insetType");
        this.f7869g = enumC9616Rw0;
        requestApplyInsets();
        this.f7866d = true;
    }

    public final void setStateWrapper(InterfaceC13159t02 interfaceC13159t02) {
        this.f7867e = interfaceC13159t02;
    }
}
