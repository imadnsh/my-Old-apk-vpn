package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: X2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1528X2 {

    /* renamed from: b */
    public static C1528X2 f17368b;

    /* renamed from: a */
    public final Object f17369a;

    public C1528X2() {
        this.f17369a = new Object();
        new Handler(Looper.getMainLooper(), new C14236zg0(this, 1));
    }

    public C1528X2(AccessibilityNodeInfo.RangeInfo rangeInfo) {
        this.f17369a = rangeInfo;
    }
}
