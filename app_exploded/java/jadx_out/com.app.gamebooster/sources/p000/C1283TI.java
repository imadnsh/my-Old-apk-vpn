package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;

/* renamed from: TI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1283TI extends Toolbar {

    /* renamed from: U */
    public final C10442cN1 f14611U;

    /* renamed from: V */
    public final boolean f14612V;

    /* renamed from: W */
    public final boolean f14613W;

    /* renamed from: a0 */
    public boolean f14614a0;

    /* renamed from: b0 */
    public C9670Sw0 f14615b0;

    /* renamed from: c0 */
    public boolean f14616c0;

    /* renamed from: d0 */
    public boolean f14617d0;

    /* renamed from: e0 */
    public final ChoreographerFrameCallbackC1220SI f14618e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1283TI(Context context, C10442cN1 c10442cN1) {
        super(context, null);
        AbstractC10379bz0.m10865q(context, "context");
        this.f14611U = c10442cN1;
        this.f14612V = true;
        this.f14613W = true;
        this.f14615b0 = C9670Sw0.f14251e;
        getMenu();
        this.f14618e0 = new ChoreographerFrameCallbackC1220SI(this, 0);
    }

    public final C10442cN1 getConfig() {
        return this.f14611U;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets onApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        C9670Sw0 m9214z0 = AbstractC10075a61.m9214z0(this, 128, onApplyWindowInsets);
        C9670Sw0 m9214z02 = AbstractC10075a61.m9214z0(this, 519, onApplyWindowInsets);
        C9670Sw0 m6813c = C9670Sw0.m6813c(m9214z0.f14252a + m9214z02.f14252a, 0, m9214z0.f14254c + m9214z02.f14254c, 0);
        C9670Sw0 m6813c2 = C9670Sw0.m6813c(0, Math.max(m9214z0.f14253b, this.f14613W ? m9214z02.f14253b : 0), 0, Math.max(m9214z0.f14255d, 0));
        C9670Sw0 m6813c3 = C9670Sw0.m6813c(m6813c.f14252a + m6813c2.f14252a, m6813c.f14253b + m6813c2.f14253b, m6813c.f14254c + m6813c2.f14254c, m6813c.f14255d + m6813c2.f14255d);
        if (!AbstractC10379bz0.m10859k(this.f14615b0, m6813c3)) {
            this.f14615b0 = m6813c3;
            int i = m6813c3.f14252a;
            int i2 = m6813c3.f14253b;
            int i3 = m6813c3.f14254c;
            int i4 = m6813c3.f14255d;
            this.f14614a0 = true;
            this.f14616c0 = this.f14612V;
            setPadding(i, i2, i3, i4);
        }
        return onApplyWindowInsets;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f14611U.m11028c(this, z || this.f14616c0);
        this.f14616c0 = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        ChoreographerFrameCallbackC1220SI choreographerFrameCallbackC1220SI;
        Window window;
        WindowManager.LayoutParams attributes;
        super.requestLayout();
        ViewParent parent = getParent();
        Integer num = null;
        C6685hI c6685hI = parent instanceof C6685hI ? (C6685hI) parent : null;
        if (c6685hI != null && this.f14614a0 && !c6685hI.isInLayout()) {
            int paddingTop = getPaddingTop();
            c6685hI.measure(View.MeasureSpec.makeMeasureSpec(c6685hI.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(c6685hI.getHeight() + paddingTop, 1073741824));
            c6685hI.layout(c6685hI.getLeft(), c6685hI.getTop(), c6685hI.getRight(), c6685hI.getBottom() + paddingTop);
            this.f14614a0 = false;
        }
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        Activity currentActivity = ((S92) context).f13719a.getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            num = Integer.valueOf(attributes.softInputMode);
        }
        if (Build.VERSION.SDK_INT > 29 || num == null || num.intValue() != 32 || this.f14617d0 || (choreographerFrameCallbackC1220SI = this.f14618e0) == null) {
            return;
        }
        this.f14617d0 = true;
        C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
        if (c9999Yy1 == null) {
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }
        c9999Yy1.m8776b(EnumC9945Xy1.f18156c, choreographerFrameCallbackC1220SI);
    }
}
