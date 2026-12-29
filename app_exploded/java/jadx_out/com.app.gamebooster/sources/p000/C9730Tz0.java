package p000;

import android.view.ViewParent;

/* renamed from: Tz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9730Tz0 implements InterfaceC10480ce1 {

    /* renamed from: a */
    public volatile int f15104a = -1;

    /* renamed from: b */
    public ViewParent f15105b;

    /* renamed from: a */
    public final void m7205a(int i, ViewParent viewParent) {
        this.f15104a = i;
        ViewParent viewParent2 = this.f15105b;
        if (viewParent2 != null) {
            viewParent2.requestDisallowInterceptTouchEvent(false);
        }
        this.f15105b = null;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(true);
            this.f15105b = viewParent;
        }
    }
}
