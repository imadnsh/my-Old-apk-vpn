package p000;

import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;

/* renamed from: Nh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9371Nh1 extends TC1 {

    /* renamed from: a */
    public final EventDispatcher f10383a;

    /* renamed from: b */
    public final WindowManager f10384b;

    /* renamed from: c */
    public final C9425Oh1 f10385c;

    public C9371Nh1(S92 s92) {
        super(s92);
        EventDispatcher m4412z = LV1.m4412z(s92, getId());
        this.f10383a = m4412z;
        Object systemService = s92.getSystemService("window");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f10384b = (WindowManager) systemService;
        C9425Oh1 c9425Oh1 = new C9425Oh1(s92);
        this.f10385c = c9425Oh1;
        c9425Oh1.setEventDispatcher$react_native_keyboard_controller_release(m4412z);
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void addChildrenForAccessibility(ArrayList arrayList) {
        AbstractC10379bz0.m10865q(arrayList, "outChildren");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        UiThreadUtil.assertOnUiThread();
        this.f10385c.addView(view, i);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        AbstractC10379bz0.m10865q(accessibilityEvent, "event");
        return false;
    }

    @Override // android.view.ViewGroup
    public final View getChildAt(int i) {
        return this.f10385c.getChildAt(i);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return this.f10385c.getChildCount();
    }

    public final InterfaceC13159t02 getStateWrapper() {
        return this.f10385c.getStateWrapper$react_native_keyboard_controller_release();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C9425Oh1 c9425Oh1 = this.f10385c;
        if (c9425Oh1.f11057f) {
            this.f10384b.removeView(c9425Oh1);
        }
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        UiThreadUtil.assertOnUiThread();
        if (view != null) {
            this.f10385c.removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        UiThreadUtil.assertOnUiThread();
        C9425Oh1 c9425Oh1 = this.f10385c;
        c9425Oh1.removeView(c9425Oh1.getChildAt(i));
    }

    public final void setStateWrapper(InterfaceC13159t02 interfaceC13159t02) {
        this.f10385c.setStateWrapper$react_native_keyboard_controller_release(interfaceC13159t02);
    }
}
