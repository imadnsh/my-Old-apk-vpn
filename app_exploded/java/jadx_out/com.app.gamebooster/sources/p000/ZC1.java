package p000;

import android.graphics.Rect;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZC1 extends TC1 implements ZB1, WB1, View.OnLayoutChangeListener {

    /* renamed from: a */
    public EnumC13452up2 f19079a;

    /* renamed from: b */
    public EnumC13941xp2 f19080b;

    /* renamed from: c */
    public O01 f19081c;

    /* renamed from: d */
    public double f19082d;

    /* renamed from: e */
    public final boolean f19083e;

    /* renamed from: f */
    public final boolean f19084f;

    /* renamed from: g */
    public final YC1 f19085g;

    /* renamed from: h */
    public ViewGroup f19086h;

    /* renamed from: i */
    public final Rect f19087i;

    /* renamed from: j */
    public final Rect f19088j;

    /* renamed from: k */
    public final Rect f19089k;

    /* renamed from: l */
    public int f19090l;

    /* renamed from: m */
    public int f19091m;

    /* renamed from: n */
    public boolean f19092n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v5, types: [YC1] */
    public ZC1(S92 s92) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "context");
        this.f19080b = EnumC13941xp2.f60657a;
        JA1 ja1 = (JA1) AbstractC1676ZI.f19141f;
        this.f19082d = ja1.virtualViewPrerenderRatio();
        this.f19083e = ja1.enableVirtualViewDebugFeatures();
        this.f19084f = ja1.enableVirtualViewWindowFocusDetection();
        this.f19085g = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: YC1
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                ZC1.this.m8857i(false);
            }
        };
        this.f19087i = new Rect();
        this.f19088j = new Rect();
        this.f19089k = new Rect();
    }

    private final ViewGroup getParentScrollView() {
        return m8858l(true);
    }

    /* renamed from: k */
    public static boolean m8856k(Rect rect, Rect rect2) {
        return rect.top < rect2.bottom && rect2.top < rect.bottom && rect.left < rect2.right && rect2.left < rect.right;
    }

    public final boolean getDebugLogEnabled$ReactAndroid_release() {
        return this.f19083e;
    }

    public final boolean getDetectWindowFocus$ReactAndroid_release() {
        return this.f19084f;
    }

    public final EnumC13452up2 getMode$ReactAndroid_release() {
        return this.f19079a;
    }

    public final O01 getModeChangeEmitter$ReactAndroid_release() {
        return this.f19081c;
    }

    public final String getNativeId$ReactAndroid_release() {
        Object tag = getTag(2131362649);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public final double getPrerenderRatio$ReactAndroid_release() {
        return this.f19082d;
    }

    public final EnumC13941xp2 getRenderState$ReactAndroid_release() {
        return this.f19080b;
    }

    /* renamed from: i */
    public final void m8857i(boolean z) {
        ViewGroup viewGroup;
        boolean z2;
        EnumC13452up2 enumC13452up2;
        if (this.f19081c == null || (viewGroup = this.f19086h) == null) {
            return;
        }
        if (this.f19092n) {
            this.f19090l = 0;
            this.f19091m = 0;
            this.f19092n = false;
            for (ViewParent parent = getParent(); parent != null && !parent.equals(viewGroup); parent = parent.getParent()) {
                if (parent instanceof View) {
                    View view = (View) parent;
                    this.f19090l = view.getLeft() + this.f19090l;
                    this.f19091m = view.getTop() + this.f19091m;
                }
            }
        }
        int left = getLeft() + this.f19090l;
        int top = getTop() + this.f19091m;
        int right = getRight() + this.f19090l;
        int bottom = getBottom() + this.f19091m;
        Rect rect = this.f19088j;
        rect.set(left, top, right, bottom);
        Rect rect2 = this.f19089k;
        viewGroup.getDrawingRect(rect2);
        if ((rect.width() == 0 && rect.height() == 0) || rect2.isEmpty()) {
            if (getDebugLogEnabled$ReactAndroid_release()) {
                String m4812s = AbstractC9327Mm1.m4812s("empty rects target=", rect.toShortString(), " threshold=", rect2.toShortString());
                AbstractC13498v50.m35073s("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) m4812s) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + C5126m4.j.f36039e);
                return;
            }
            return;
        }
        if (z) {
            Rect rect3 = this.f19087i;
            if (!rect3.isEmpty() && rect3.equals(rect)) {
                if (getDebugLogEnabled$ReactAndroid_release()) {
                    AbstractC13498v50.m35073s("ReactVirtualView:dispatchOnModeChangeIfNeeded", "no rect change [" + getId() + "][" + getNativeId$ReactAndroid_release() + C5126m4.j.f36039e);
                    return;
                }
                return;
            }
            rect3.set(rect);
        }
        if (m8856k(rect, rect2)) {
            enumC13452up2 = this.f19084f ? hasWindowFocus() ? EnumC13452up2.f58670b : EnumC13452up2.f58671c : EnumC13452up2.f58670b;
        } else {
            if (this.f19082d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                rect2.inset((int) ((-rect2.width()) * this.f19082d), (int) ((-rect2.height()) * this.f19082d));
                z2 = m8856k(rect, rect2);
            } else {
                z2 = false;
            }
            if (z2) {
                enumC13452up2 = EnumC13452up2.f58671c;
            } else {
                enumC13452up2 = EnumC13452up2.f58672d;
                rect2.setEmpty();
            }
        }
        if (getDebugLogEnabled$ReactAndroid_release()) {
            String str = "mode=" + this.f19079a + " target=" + rect.toShortString() + " threshold=" + rect2.toShortString();
            AbstractC13498v50.m35073s("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) str) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + C5126m4.j.f36039e);
        }
        EnumC13452up2 enumC13452up22 = this.f19079a;
        if (enumC13452up2 == enumC13452up22) {
            return;
        }
        this.f19079a = enumC13452up2;
        if (getDebugLogEnabled$ReactAndroid_release()) {
            int id = getId();
            String nativeId$ReactAndroid_release = getNativeId$ReactAndroid_release();
            AbstractC13498v50.m35073s("ReactVirtualView:Mode change", ((Object) (enumC13452up22 + "->" + enumC13452up2)) + " [" + id + "][" + nativeId$ReactAndroid_release + C5126m4.j.f36039e);
        }
        AbstractC11621je0.m31682i("VirtualView::mode change " + enumC13452up22 + " -> " + enumC13452up2 + ", nativeID=" + getNativeId$ReactAndroid_release());
        int ordinal = enumC13452up2.ordinal();
        if (ordinal == 0) {
            EnumC13941xp2 enumC13941xp2 = this.f19080b;
            if (enumC13941xp2 == EnumC13941xp2.f60657a) {
                EnumC13452up2 enumC13452up23 = EnumC13452up2.f58670b;
                O01 o01 = this.f19081c;
                if (o01 != null) {
                    ((C8661Ad1) o01).m255u(enumC13452up23, rect, rect2, true);
                }
            } else if (enumC13452up22 != EnumC13452up2.f58671c || enumC13941xp2 != EnumC13941xp2.f60658b) {
                EnumC13452up2 enumC13452up24 = EnumC13452up2.f58670b;
                O01 o012 = this.f19081c;
                if (o012 != null) {
                    ((C8661Ad1) o012).m255u(enumC13452up24, rect, rect2, true);
                }
            }
        } else if (ordinal != 1) {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            EnumC13452up2 enumC13452up25 = EnumC13452up2.f58672d;
            O01 o013 = this.f19081c;
            if (o013 != null) {
                ((C8661Ad1) o013).m255u(enumC13452up25, rect, rect2, false);
            }
        } else if (enumC13452up22 != EnumC13452up2.f58670b) {
            EnumC13452up2 enumC13452up26 = EnumC13452up2.f58671c;
            O01 o014 = this.f19081c;
            if (o014 != null) {
                ((C8661Ad1) o014).m255u(enumC13452up26, rect, rect2, false);
            }
        }
        Trace.endSection();
    }

    /* renamed from: l */
    public final ViewGroup m8858l(boolean z) {
        ViewParent parent = getParent();
        while (parent != null) {
            if (!(parent instanceof KB1) && !(parent instanceof ViewGroupOnHierarchyChangeListenerC8867Dz1)) {
                if (parent instanceof AB1) {
                    return null;
                }
                if (parent instanceof View) {
                    View view = (View) parent;
                    view.removeOnLayoutChangeListener(this);
                    if (z) {
                        view.addOnLayoutChangeListener(this);
                    }
                }
                parent = parent.getParent();
            }
            return (ViewGroup) parent;
        }
        return null;
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup parentScrollView = getParentScrollView();
        if (parentScrollView != null) {
            this.f19092n = true;
            AbstractC10256bC1.f21702a.add(new WeakReference(this));
            AbstractC10256bC1.f21703b.add(new WeakReference(this));
        } else {
            parentScrollView = null;
        }
        this.f19086h = parentScrollView;
        if (getDebugLogEnabled$ReactAndroid_release()) {
            AbstractC13498v50.m35073s("ReactVirtualView:onAttachedToWindow", " [" + getId() + "][" + getNativeId$ReactAndroid_release() + C5126m4.j.f36039e);
        }
        if (this.f19084f) {
            getViewTreeObserver().addOnWindowFocusChangeListener(this.f19085g);
        }
        m8857i(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC10256bC1.f21702a.removeIf(new QB1(new PB1(this, 0), 0));
        AbstractC10256bC1.f21703b.removeIf(new QB1(new PB1(this, 1), 1));
        if (this.f19084f) {
            getViewTreeObserver().addOnWindowFocusChangeListener(this.f19085g);
        }
        m8858l(false);
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.f19092n = true;
            m8857i(false);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f19092n = (!this.f19092n && i5 == i && i6 == i2) ? false : true;
        m8857i(true);
    }

    @Override // p000.TC1
    public final void recycleView$ReactAndroid_release() {
        AbstractC10256bC1.f21702a.removeIf(new QB1(new PB1(this, 0), 0));
        AbstractC10256bC1.f21703b.removeIf(new QB1(new PB1(this, 1), 1));
        m8858l(false);
        this.f19079a = null;
        this.f19081c = null;
        this.f19087i.setEmpty();
        this.f19086h = null;
        this.f19090l = 0;
        this.f19091m = 0;
        this.f19092n = false;
    }

    public final void setMode$ReactAndroid_release(EnumC13452up2 enumC13452up2) {
        this.f19079a = enumC13452up2;
    }

    public final void setModeChangeEmitter$ReactAndroid_release(O01 o01) {
        this.f19081c = o01;
    }

    public final void setPrerenderRatio$ReactAndroid_release(double d) {
        this.f19082d = d;
    }

    public final void setRenderState$ReactAndroid_release(EnumC13941xp2 enumC13941xp2) {
        AbstractC10379bz0.m10865q(enumC13941xp2, "<set-?>");
        this.f19080b = enumC13941xp2;
    }
}
