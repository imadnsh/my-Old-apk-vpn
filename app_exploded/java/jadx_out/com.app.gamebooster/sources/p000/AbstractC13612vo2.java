package p000;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: vo2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13612vo2 extends AbstractC0822MF {

    /* renamed from: a */
    public C0997Ow f59348a;

    /* renamed from: b */
    public int f59349b = 0;

    public AbstractC13612vo2() {
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: h */
    public boolean mo4691h(CoordinatorLayout coordinatorLayout, View view, int i) {
        mo16372t(coordinatorLayout, view, i);
        if (this.f59348a == null) {
            this.f59348a = new C0997Ow(view, 4);
        }
        C0997Ow c0997Ow = this.f59348a;
        View view2 = (View) c0997Ow.f11263e;
        c0997Ow.f11260b = view2.getTop();
        c0997Ow.f11261c = view2.getLeft();
        this.f59348a.m5446c();
        int i2 = this.f59349b;
        if (i2 == 0) {
            return true;
        }
        C0997Ow c0997Ow2 = this.f59348a;
        if (c0997Ow2.f11262d != i2) {
            c0997Ow2.f11262d = i2;
            c0997Ow2.m5446c();
        }
        this.f59349b = 0;
        return true;
    }

    /* renamed from: s */
    public final int m35224s() {
        C0997Ow c0997Ow = this.f59348a;
        if (c0997Ow != null) {
            return c0997Ow.f11262d;
        }
        return 0;
    }

    /* renamed from: t */
    public void mo16372t(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.m9568q(i, view);
    }

    public AbstractC13612vo2(int i) {
    }
}
