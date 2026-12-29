package p000;

import android.app.Activity;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NM1 extends TC1 {

    /* renamed from: a */
    public final ReactContext f10086a;

    /* renamed from: b */
    public int f10087b;

    /* renamed from: c */
    public boolean f10088c;

    /* renamed from: d */
    public float f10089d;

    /* renamed from: e */
    public int f10090e;

    /* renamed from: f */
    public boolean f10091f;

    /* renamed from: g */
    public final IT1 f10092g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM1(S92 s92) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "reactContext");
        this.f10086a = s92;
        C8034rb c8034rb = new C8034rb(this);
        Activity currentActivity = s92.f13719a.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("[RNScreens] Context detached from activity while creating ScreenFooter");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "getDecorView(...)");
        AbstractC13935xn2.m35859s(decorView, c8034rb);
        this.f10092g = new IT1(this, 2);
    }

    private final boolean getHasReceivedInitialLayoutFromParent() {
        return this.f10087b > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getReactHeight() {
        return getMeasuredHeight();
    }

    private final int getReactWidth() {
        return getMeasuredWidth();
    }

    private final DM1 getScreenParent() {
        ViewParent parent = getParent();
        if (parent instanceof DM1) {
            return (DM1) parent;
        }
        return null;
    }

    private final BottomSheetBehavior<DM1> getSheetBehavior() {
        DM1 screenParent = getScreenParent();
        if (screenParent != null) {
            return screenParent.getSheetBehavior();
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* renamed from: k */
    public static final int m4965k(NM1 nm1, float f) {
        DM1 screenParent = nm1.getScreenParent();
        if (screenParent != null) {
            return screenParent.getTop();
        }
        return (int) ((f * nm1.m4969o(3)) + ((1.0f - f) * nm1.m4969o(4)));
    }

    public final ReactContext getReactContext() {
        return this.f10086a;
    }

    /* renamed from: l */
    public final void m4966l(int i, int i2, int i3, int i4) {
        int max = ((i - i2) - i3) - Math.max(i4, 0);
        int reactHeight = getReactHeight();
        setTop(Math.max(max, 0));
        setBottom(getTop() + reactHeight);
    }

    /* renamed from: m */
    public final void m4967m(int i) {
        this.f10087b = i;
        int reactHeight = getReactHeight();
        BottomSheetBehavior<DM1> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        m4966l(i, reactHeight, m4969o(sheetBehavior.f26984O), 0);
    }

    /* renamed from: n */
    public final void m4968n(BottomSheetBehavior bottomSheetBehavior) {
        if (this.f10091f) {
            return;
        }
        bottomSheetBehavior.m16399t(this.f10092g);
        this.f10091f = true;
    }

    /* renamed from: o */
    public final int m4969o(int i) {
        BottomSheetBehavior<DM1> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (i == 3) {
            return sheetBehavior.m16381A();
        }
        if (i == 4) {
            return this.f10087b - (sheetBehavior.f27008g ? -1 : sheetBehavior.f27006f);
        }
        if (i == 5) {
            return this.f10087b;
        }
        if (i == 6) {
            return (int) ((1 - sheetBehavior.f26976G) * this.f10087b);
        }
        throw new IllegalArgumentException("[RNScreens] use of stable-state method for unstable state");
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BottomSheetBehavior<DM1> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            m4968n(sheetBehavior);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BottomSheetBehavior<DM1> sheetBehavior = getSheetBehavior();
        if (sheetBehavior == null || !this.f10091f) {
            return;
        }
        sheetBehavior.f26995Z.remove(this.f10092g);
        this.f10091f = false;
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getHasReceivedInitialLayoutFromParent()) {
            int i5 = this.f10087b;
            int i6 = i4 - i2;
            BottomSheetBehavior<DM1> sheetBehavior = getSheetBehavior();
            if (sheetBehavior == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            m4966l(i5, i6, m4969o(sheetBehavior.f26984O), this.f10090e);
        }
    }
}
