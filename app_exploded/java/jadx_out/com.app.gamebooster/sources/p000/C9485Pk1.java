package p000;

import android.view.View;
import androidx.recyclerview.widget.AbstractC1900l;
import androidx.recyclerview.widget.AbstractC1909u;

/* renamed from: Pk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C9485Pk1 extends AbstractC1909u {

    /* renamed from: c */
    public C8991Gg1 f11822c;

    /* renamed from: d */
    public C8991Gg1 f11823d;

    /* renamed from: e */
    public static int m5682e(View view, AbstractC8194tm abstractC8194tm) {
        return ((abstractC8194tm.mo2765c(view) / 2) + abstractC8194tm.mo2767e(view)) - ((abstractC8194tm.mo2774l() / 2) + abstractC8194tm.mo2773k());
    }

    /* renamed from: f */
    public static View m5683f(AbstractC1900l abstractC1900l, AbstractC8194tm abstractC8194tm) {
        int m10428v = abstractC1900l.m10428v();
        View view = null;
        if (m10428v == 0) {
            return null;
        }
        int mo2774l = (abstractC8194tm.mo2774l() / 2) + abstractC8194tm.mo2773k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < m10428v; i2++) {
            View m10427u = abstractC1900l.m10427u(i2);
            int abs = Math.abs(((abstractC8194tm.mo2765c(m10427u) / 2) + abstractC8194tm.mo2767e(m10427u)) - mo2774l);
            if (abs < i) {
                view = m10427u;
                i = abs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.AbstractC1909u
    /* renamed from: b */
    public final int[] mo5684b(AbstractC1900l abstractC1900l, View view) {
        int[] iArr = new int[2];
        if (abstractC1900l.mo10315d()) {
            iArr[0] = m5682e(view, m5685g(abstractC1900l));
        } else {
            iArr[0] = 0;
        }
        if (abstractC1900l.mo10317e()) {
            iArr[1] = m5682e(view, m5686h(abstractC1900l));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC1909u
    /* renamed from: c */
    public View mo1645c(AbstractC1900l abstractC1900l) {
        if (abstractC1900l.mo10317e()) {
            return m5683f(abstractC1900l, m5686h(abstractC1900l));
        }
        if (abstractC1900l.mo10315d()) {
            return m5683f(abstractC1900l, m5685g(abstractC1900l));
        }
        return null;
    }

    /* renamed from: g */
    public final AbstractC8194tm m5685g(AbstractC1900l abstractC1900l) {
        C8991Gg1 c8991Gg1 = this.f11823d;
        if (c8991Gg1 == null || ((AbstractC1900l) c8991Gg1.f57988b) != abstractC1900l) {
            this.f11823d = new C8991Gg1(abstractC1900l, 0);
        }
        return this.f11823d;
    }

    /* renamed from: h */
    public final AbstractC8194tm m5686h(AbstractC1900l abstractC1900l) {
        C8991Gg1 c8991Gg1 = this.f11822c;
        if (c8991Gg1 == null || ((AbstractC1900l) c8991Gg1.f57988b) != abstractC1900l) {
            this.f11822c = new C8991Gg1(abstractC1900l, 1);
        }
        return this.f11822c;
    }
}
