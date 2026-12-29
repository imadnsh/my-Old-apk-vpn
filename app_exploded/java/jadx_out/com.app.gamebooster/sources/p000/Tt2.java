package p000;

import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.animation.LinearInterpolator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Tt2 extends Vt2 {

    /* renamed from: a */
    public final WindowInsetsController f15064a;

    /* renamed from: b */
    public final C14213zX1 f15065b;

    /* renamed from: c */
    public final Window f15066c;

    public Tt2(WindowInsetsController windowInsetsController, C14213zX1 c14213zX1) {
        this.f15064a = windowInsetsController;
        this.f15065b = c14213zX1;
    }

    @Override // p000.Vt2
    /* renamed from: c */
    public final void mo6488c(LinearInterpolator linearInterpolator, CancellationSignal cancellationSignal, C11406iG0 c11406iG0) {
        this.f15064a.controlWindowInsetsAnimation(8, -1L, linearInterpolator, cancellationSignal, new St2(c11406iG0));
    }

    @Override // p000.Vt2
    /* renamed from: i */
    public final void mo6489i(int i) {
        if ((i & 8) != 0) {
            ((T41) this.f15065b.f61867a).mo6925r();
        }
        this.f15064a.hide(i & (-9));
    }

    @Override // p000.Vt2
    /* renamed from: k */
    public boolean mo6490k() {
        int systemBarsAppearance;
        this.f15064a.setSystemBarsAppearance(0, 0);
        systemBarsAppearance = this.f15064a.getSystemBarsAppearance();
        return (systemBarsAppearance & 8) != 0;
    }

    @Override // p000.Vt2
    /* renamed from: l */
    public final void mo6491l(boolean z) {
        Window window = this.f15066c;
        if (z) {
            if (window != null) {
                m7157p(16);
            }
            this.f15064a.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                m7158q(16);
            }
            this.f15064a.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // p000.Vt2
    /* renamed from: m */
    public final void mo6492m(boolean z) {
        Window window = this.f15066c;
        if (z) {
            if (window != null) {
                m7157p(8192);
            }
            this.f15064a.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                m7158q(8192);
            }
            this.f15064a.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // p000.Vt2
    /* renamed from: n */
    public void mo6493n() {
        Window window = this.f15066c;
        if (window == null) {
            this.f15064a.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        m7158q(2048);
        m7157p(4096);
    }

    @Override // p000.Vt2
    /* renamed from: o */
    public final void mo6494o(int i) {
        if ((i & 8) != 0) {
            ((T41) this.f15065b.f61867a).mo6917B();
        }
        this.f15064a.show(i & (-9));
    }

    /* renamed from: p */
    public final void m7157p(int i) {
        View decorView = this.f15066c.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    /* renamed from: q */
    public final void m7158q(int i) {
        View decorView = this.f15066c.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Tt2(android.view.Window r2, p000.C14213zX1 r3) {
        /*
            r1 = this;
            android.view.WindowInsetsController r0 = p000.AbstractC13790wt2.m35526h(r2)
            r1.<init>(r0, r3)
            r1.f15066c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Tt2.<init>(android.view.Window, zX1):void");
    }
}
