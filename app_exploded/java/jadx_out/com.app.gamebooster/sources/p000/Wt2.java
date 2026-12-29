package p000;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Wt2 {

    /* renamed from: a */
    public final Vt2 f17239a;

    public Wt2(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f17239a = new Ut2(windowInsetsController, new C14213zX1(windowInsetsController));
        } else {
            this.f17239a = new Tt2(windowInsetsController, new C14213zX1(windowInsetsController));
        }
    }

    /* renamed from: a */
    public final void m8033a(int i) {
        this.f17239a.mo6489i(i);
    }

    /* renamed from: b */
    public final void m8034b(boolean z) {
        this.f17239a.mo6492m(z);
    }

    /* renamed from: c */
    public final void m8035c(int i) {
        this.f17239a.mo6494o(i);
    }

    public Wt2(Window window, View view) {
        C14213zX1 c14213zX1 = new C14213zX1(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.f17239a = new Ut2(window, c14213zX1);
        } else if (i >= 30) {
            this.f17239a = new Tt2(window, c14213zX1);
        } else {
            this.f17239a = new Rt2(window, c14213zX1);
        }
    }
}
