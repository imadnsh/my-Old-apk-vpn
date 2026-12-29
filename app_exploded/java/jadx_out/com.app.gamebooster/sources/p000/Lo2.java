package p000;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Lo2 {

    /* renamed from: c */
    public Interpolator f8958c;

    /* renamed from: d */
    public Mo2 f8959d;

    /* renamed from: e */
    public boolean f8960e;

    /* renamed from: b */
    public long f8957b = -1;

    /* renamed from: f */
    public final C13413uc2 f8961f = new C13413uc2(this);

    /* renamed from: a */
    public final ArrayList f8956a = new ArrayList();

    /* renamed from: a */
    public final void m4546a() {
        if (this.f8960e) {
            Iterator it = this.f8956a.iterator();
            while (it.hasNext()) {
                ((Ko2) it.next()).m4192b();
            }
            this.f8960e = false;
        }
    }

    /* renamed from: b */
    public final void m4547b() {
        View view;
        if (this.f8960e) {
            return;
        }
        Iterator it = this.f8956a.iterator();
        while (it.hasNext()) {
            Ko2 ko2 = (Ko2) it.next();
            long j = this.f8957b;
            if (j >= 0) {
                ko2.m4193c(j);
            }
            Interpolator interpolator = this.f8958c;
            if (interpolator != null && (view = (View) ko2.f8210a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f8959d != null) {
                ko2.m4194d(this.f8961f);
            }
            View view2 = (View) ko2.f8210a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f8960e = true;
    }
}
