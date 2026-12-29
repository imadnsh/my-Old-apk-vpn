package p000;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* renamed from: Z2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1659Z2 extends AccessibilityNodeProvider {

    /* renamed from: a */
    public final C0941O5 f18959a;

    public C1659Z2(C0941O5 c0941o5) {
        this.f18959a = c0941o5;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        this.f18959a.mo5158j(i, new C1592Y2(accessibilityNodeInfo), str, bundle);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        C1592Y2 mo5161m = this.f18959a.mo5161m(i);
        if (mo5161m == null) {
            return null;
        }
        return mo5161m.f18207a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i) {
        this.f18959a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i) {
        C1592Y2 mo5162n = this.f18959a.mo5162n(i);
        if (mo5162n == null) {
            return null;
        }
        return mo5162n.f18207a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i, int i2, Bundle bundle) {
        return this.f18959a.mo5164q(i, i2, bundle);
    }
}
