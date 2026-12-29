package p000;

import android.view.ViewGroup;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import java.lang.ref.WeakReference;

/* renamed from: gZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11119gZ1 extends ViewGroup implements InterfaceC13088sd0 {

    /* renamed from: i */
    public static final /* synthetic */ InterfaceC12711qF0[] f45651i;

    /* renamed from: a */
    public final S92 f45652a;

    /* renamed from: b */
    public final C10956fZ1 f45653b;

    /* renamed from: c */
    public boolean f45654c;

    /* renamed from: d */
    public WeakReference f45655d;

    /* renamed from: e */
    public final C10956fZ1 f45656e;

    /* renamed from: f */
    public String f45657f;

    /* renamed from: g */
    public C11771kZ1 f45658g;

    /* renamed from: h */
    public InterfaceC9283Lr1 f45659h;

    static {
        L31 l31 = new L31(C11119gZ1.class, "isPreventNativeDismissEnabled", "isPreventNativeDismissEnabled$react_native_screens_release()Z", 0);
        JF1 jf1 = IF1.f6249a;
        f45651i = new InterfaceC12711qF0[]{jf1.mo3772f(l31), AbstractC9327Mm1.m4801h(C11119gZ1.class, "activityMode", "getActivityMode()Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen$ActivityMode;", 0, jf1)};
    }

    public C11119gZ1(S92 s92) {
        super(s92);
        this.f45652a = s92;
        setTransitionGroup(true);
        this.f45653b = new C10956fZ1(this, 0);
        this.f45655d = new WeakReference(null);
        EnumC10793eZ1 enumC10793eZ1 = EnumC10793eZ1.f44234a;
        this.f45656e = new C10956fZ1(this, 1);
    }

    public final EnumC10793eZ1 getActivityMode() {
        return (EnumC10793eZ1) this.f45656e.getValue(this, f45651i[1]);
    }

    @Override // p000.InterfaceC13088sd0
    public AbstractComponentCallbacksC1822o getAssociatedFragment() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o;
        try {
            abstractComponentCallbacksC1822o = AbstractC1831x.m9838C(this);
        } catch (IllegalStateException unused) {
            abstractComponentCallbacksC1822o = null;
        }
        if (abstractComponentCallbacksC1822o == null) {
            return null;
        }
        if (abstractComponentCallbacksC1822o instanceof C11934lZ1) {
            return abstractComponentCallbacksC1822o;
        }
        throw new IllegalStateException("[RNScreens] Unexpected fragment type: ".concat(abstractComponentCallbacksC1822o.getClass().getSimpleName()).toString());
    }

    public final C11771kZ1 getEventEmitter$react_native_screens_release() {
        C11771kZ1 c11771kZ1 = this.f45658g;
        if (c11771kZ1 != null) {
            return c11771kZ1;
        }
        AbstractC10379bz0.m10851d0("eventEmitter");
        throw null;
    }

    /* renamed from: getPreventNativeDismissChangeObserver$react_native_screens_release */
    public final InterfaceC9283Lr1 m29797x7de63874() {
        return this.f45659h;
    }

    public final String getScreenKey() {
        return this.f45657f;
    }

    public final WeakReference<C10466cZ1> getStackHost$react_native_screens_release() {
        return this.f45655d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setActivityMode(EnumC10793eZ1 enumC10793eZ1) {
        AbstractC10379bz0.m10865q(enumC10793eZ1, "<set-?>");
        this.f45656e.setValue(this, f45651i[1], enumC10793eZ1);
    }

    public final void setEventEmitter$react_native_screens_release(C11771kZ1 c11771kZ1) {
        AbstractC10379bz0.m10865q(c11771kZ1, "<set-?>");
        this.f45658g = c11771kZ1;
    }

    public final void setNativelyDismissed$react_native_screens_release(boolean z) {
        if (!z) {
            throw new IllegalArgumentException("[RNScreens] Natively dismissed StackScreen must remain dismissed.");
        }
        this.f45654c = true;
    }

    /* renamed from: setPreventNativeDismissChangeObserver$react_native_screens_release */
    public final void m29798x782099e8(InterfaceC9283Lr1 interfaceC9283Lr1) {
        this.f45659h = interfaceC9283Lr1;
    }

    public final void setPreventNativeDismissEnabled$react_native_screens_release(boolean z) {
        this.f45653b.setValue(this, f45651i[0], Boolean.valueOf(z));
    }

    public final void setScreenKey(String str) {
        if (this.f45657f != null) {
            throw new IllegalArgumentException("[RNScreens] StackScreen can't change its screenKey.");
        }
        this.f45657f = str;
    }

    public final void setStackHost$react_native_screens_release(WeakReference<C10466cZ1> weakReference) {
        AbstractC10379bz0.m10865q(weakReference, "<set-?>");
        this.f45655d = weakReference;
    }
}
