package p000;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FP0 implements AccessibilityManager.AccessibilityStateChangeListener, InterfaceC10548d02 {

    /* renamed from: a */
    public final C9433Ol1 f4207a = AbstractC11621je0.m31648I(Boolean.FALSE);

    /* renamed from: b */
    public final EP0 f4208b = new EP0();

    /* renamed from: c */
    public final DP0 f4209c;

    public FP0() {
        this.f4209c = Build.VERSION.SDK_INT >= 33 ? new DP0(this) : null;
    }

    /* renamed from: b */
    public static boolean m2274b(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && AbstractC13814x12.m35631y0(settingsActivityName, "SwitchAccess", false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if ((r0 != null ? ((java.lang.Boolean) r0.f2657a.getValue()).booleanValue() : false) != false) goto L14;
     */
    @Override // p000.InterfaceC10548d02
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getValue() {
        /*
            r2 = this;
            Ol1 r0 = r2.f4207a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L38
            EP0 r0 = r2.f4208b
            if (r0 == 0) goto L20
            Ol1 r0 = r0.f3338a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L21
        L20:
            r0 = r1
        L21:
            if (r0 != 0) goto L37
            DP0 r0 = r2.f4209c
            if (r0 == 0) goto L34
            Ol1 r0 = r0.f2657a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L35
        L34:
            r0 = r1
        L35:
            if (r0 == 0) goto L38
        L37:
            r1 = 1
        L38:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.FP0.getValue():java.lang.Object");
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.f4207a.setValue(Boolean.valueOf(z));
    }
}
