package p000;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: QT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1098QT extends ViewGroup implements InterfaceC10707dz1, InterfaceC13354uB1 {

    /* renamed from: a */
    public final C1294TT f12488a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1098QT(S92 s92, float f) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "context");
        C1294TT c1294tt = new C1294TT(1);
        c1294tt.f14726b = null;
        this.f12488a = c1294tt;
        c1294tt.f14726b = new C1294TT(this);
        setFocusable(false);
        setBackgroundColor(-16777216);
        setAlpha(f);
    }

    public final boolean getBlockGestures$react_native_screens_release() {
        return !(Math.abs(getAlpha() - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) <= 1.0E-4f);
    }

    @Override // p000.InterfaceC13354uB1
    public EnumC9441Op1 getPointerEvents() {
        return this.f12488a.getPointerEvents();
    }

    @Override // p000.InterfaceC10707dz1
    public final boolean interceptsTouchEvent(float f, float f2) {
        return getBlockGestures$react_native_screens_release();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f12488a.f14726b = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getBlockGestures$react_native_screens_release()) {
            callOnClick();
        }
        return getBlockGestures$react_native_screens_release();
    }

    @Override // p000.InterfaceC10544cz1
    public final int reactTagForTouch(float f, float f2) {
        throw new IllegalStateException("[RNScreens] DimmingView should never be asked for the view tag!");
    }
}
