package p000;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Ko2 {

    /* renamed from: a */
    public final WeakReference f8210a;

    public Ko2(View view) {
        this.f8210a = new WeakReference(view);
    }

    /* renamed from: a */
    public final void m4191a(float f) {
        View view = (View) this.f8210a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    /* renamed from: b */
    public final void m4192b() {
        View view = (View) this.f8210a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: c */
    public final void m4193c(long j) {
        View view = (View) this.f8210a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    /* renamed from: d */
    public final void m4194d(Mo2 mo2) {
        View view = (View) this.f8210a.get();
        if (view != null) {
            if (mo2 != null) {
                view.animate().setListener(new Sd2(mo2, view, 1));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* renamed from: e */
    public final void m4195e(float f) {
        View view = (View) this.f8210a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }
}
