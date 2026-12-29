package p000;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Lp2 extends AbstractC10481ce2 {

    /* renamed from: H */
    public static final String[] f8970H = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: G */
    public int f8971G = 3;

    /* renamed from: O */
    public static void m4549O(C12275ne2 c12275ne2) {
        int visibility = c12275ne2.f53355b.getVisibility();
        HashMap hashMap = c12275ne2.f53354a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = c12275ne2.f53355b;
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.Kp2 m4550P(p000.C12275ne2 r8, p000.C12275ne2 r9) {
        /*
            Kp2 r0 = new Kp2
            r0.<init>()
            r1 = 0
            r0.f8219a = r1
            r0.f8220b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.f53354a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f8221c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f8223e = r6
            goto L33
        L2f:
            r0.f8221c = r3
            r0.f8223e = r2
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.f53354a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.f8222d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f8224f = r2
            goto L56
        L52:
            r0.f8222d = r3
            r0.f8224f = r2
        L56:
            r2 = 1
            if (r8 == 0) goto L8a
            if (r9 == 0) goto L8a
            int r8 = r0.f8221c
            int r9 = r0.f8222d
            if (r8 != r9) goto L68
            android.view.ViewGroup r3 = r0.f8223e
            android.view.ViewGroup r4 = r0.f8224f
            if (r3 != r4) goto L68
            goto L9f
        L68:
            if (r8 == r9) goto L78
            if (r8 != 0) goto L71
            r0.f8220b = r1
            r0.f8219a = r2
            return r0
        L71:
            if (r9 != 0) goto L9f
            r0.f8220b = r2
            r0.f8219a = r2
            return r0
        L78:
            android.view.ViewGroup r8 = r0.f8224f
            if (r8 != 0) goto L81
            r0.f8220b = r1
            r0.f8219a = r2
            return r0
        L81:
            android.view.ViewGroup r8 = r0.f8223e
            if (r8 != 0) goto L9f
            r0.f8220b = r2
            r0.f8219a = r2
            return r0
        L8a:
            if (r8 != 0) goto L95
            int r8 = r0.f8222d
            if (r8 != 0) goto L95
            r0.f8220b = r2
            r0.f8219a = r2
            return r0
        L95:
            if (r9 != 0) goto L9f
            int r8 = r0.f8221c
            if (r8 != 0) goto L9f
            r0.f8220b = r1
            r0.f8219a = r2
        L9f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Lp2.m4550P(ne2, ne2):Kp2");
    }

    /* renamed from: Q */
    public abstract ObjectAnimator mo3424Q(ViewGroup viewGroup, View view, C12275ne2 c12275ne2, C12275ne2 c12275ne22);

    /* renamed from: R */
    public abstract ObjectAnimator mo3425R(ViewGroup viewGroup, View view, C12275ne2 c12275ne2, C12275ne2 c12275ne22);

    @Override // p000.AbstractC10481ce2
    /* renamed from: d */
    public void mo4551d(C12275ne2 c12275ne2) {
        m4549O(c12275ne2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (m4550P(m11113o(r5, false), m11115s(r5, false)).f8219a != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d3  */
    @Override // p000.AbstractC10481ce2
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator mo4552k(android.view.ViewGroup r25, p000.C12275ne2 r26, p000.C12275ne2 r27) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Lp2.mo4552k(android.view.ViewGroup, ne2, ne2):android.animation.Animator");
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: r */
    public final String[] mo4553r() {
        return f8970H;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: v */
    public final boolean mo4554v(C12275ne2 c12275ne2, C12275ne2 c12275ne22) {
        if (c12275ne2 == null && c12275ne22 == null) {
            return false;
        }
        if (c12275ne2 != null && c12275ne22 != null && c12275ne22.f53354a.containsKey("android:visibility:visibility") != c12275ne2.f53354a.containsKey("android:visibility:visibility")) {
            return false;
        }
        Kp2 m4550P = m4550P(c12275ne2, c12275ne22);
        if (m4550P.f8219a) {
            return m4550P.f8221c == 0 || m4550P.f8222d == 0;
        }
        return false;
    }
}
