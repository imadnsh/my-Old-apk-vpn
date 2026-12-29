package p000;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.WindowInsets;

/* renamed from: ip2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11493ip2 {

    /* renamed from: a */
    public static final C11493ip2 f49568a = new C11493ip2();

    private C11493ip2() {
    }

    /* renamed from: a */
    public static int m31334a(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x004c, code lost:
    
        r4 = r4.getWindowManager().getDefaultDisplay().getCutout();
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] m31335b(android.app.Activity r4) {
        /*
            java.lang.String r0 = "activity"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.view.Window r1 = r4.getWindow()
            android.view.View r1 = r1.getDecorView()
            r1.getWindowVisibleDisplayFrame(r0)
            android.view.Window r1 = r4.getWindow()
            r2 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r1 = r1.findViewById(r2)
            int r2 = r0.top
            int r3 = r1.getTop()
            int r2 = r2 - r3
            float r2 = (float) r2
            android.content.res.Resources r3 = android.content.res.Resources.getSystem()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r2 = r2 / r3
            int r1 = r1.getBottom()
            int r0 = r0.bottom
            int r1 = r1 - r0
            float r0 = (float) r1
            android.content.res.Resources r1 = android.content.res.Resources.getSystem()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            float r0 = r0 / r1
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r1 != r3) goto L7b
            android.view.WindowManager r4 = r4.getWindowManager()
            android.view.Display r4 = r4.getDefaultDisplay()
            android.view.DisplayCutout r4 = p000.BB1.m475l(r4)
            if (r4 == 0) goto L7b
            int r1 = p000.AbstractC11384i72.m30200e(r4)
            float r1 = (float) r1
            android.content.res.Resources r3 = android.content.res.Resources.getSystem()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r1 = r1 / r3
            int r4 = p000.AbstractC11384i72.m30220y(r4)
            float r4 = (float) r4
            android.content.res.Resources r3 = android.content.res.Resources.getSystem()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r4 = r4 / r3
            goto L7d
        L7b:
            r1 = 0
            r4 = r1
        L7d:
            int r2 = p000.C10987fk0.m29576l0(r2)
            int r0 = p000.C10987fk0.m29576l0(r0)
            int r1 = p000.C10987fk0.m29576l0(r1)
            int r4 = p000.C10987fk0.m29576l0(r4)
            int[] r4 = new int[]{r2, r0, r1, r4}
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11493ip2.m31335b(android.app.Activity):int[]");
    }

    /* renamed from: c */
    public static int m31336c(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        View decorView = activity.getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "getDecorView(...)");
        WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
        return rootWindowInsets == null ? decorView.getHeight() : (decorView.getHeight() - rootWindowInsets.getStableInsetBottom()) - rootWindowInsets.getStableInsetTop();
    }
}
