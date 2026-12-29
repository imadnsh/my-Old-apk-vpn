package p000;

import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Rt2 extends Vt2 {

    /* renamed from: a */
    public final Window f13433a;

    /* renamed from: b */
    public final C14213zX1 f13434b;

    public Rt2(Window window, C14213zX1 c14213zX1) {
        this.f13433a = window;
        this.f13434b = c14213zX1;
    }

    @Override // p000.Vt2
    /* renamed from: c */
    public final void mo6488c(LinearInterpolator linearInterpolator, CancellationSignal cancellationSignal, C11406iG0 c11406iG0) {
    }

    @Override // p000.Vt2
    /* renamed from: i */
    public final void mo6489i(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    m6495p(4);
                } else if (i2 == 2) {
                    m6495p(2);
                } else if (i2 == 8) {
                    ((T41) this.f13434b.f61867a).mo6925r();
                }
            }
        }
    }

    @Override // p000.Vt2
    /* renamed from: k */
    public final boolean mo6490k() {
        return (this.f13433a.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @Override // p000.Vt2
    /* renamed from: l */
    public final void mo6491l(boolean z) {
        if (!z) {
            m6496q(16);
            return;
        }
        Window window = this.f13433a;
        window.clearFlags(C1848C.BUFFER_FLAG_FIRST_SAMPLE);
        window.addFlags(Integer.MIN_VALUE);
        m6495p(16);
    }

    @Override // p000.Vt2
    /* renamed from: m */
    public final void mo6492m(boolean z) {
        if (!z) {
            m6496q(8192);
            return;
        }
        Window window = this.f13433a;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        m6495p(8192);
    }

    @Override // p000.Vt2
    /* renamed from: n */
    public final void mo6493n() {
        this.f13433a.getDecorView().setTag(356039078, 2);
        m6496q(2048);
        m6495p(4096);
    }

    @Override // p000.Vt2
    /* renamed from: o */
    public final void mo6494o(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    m6496q(4);
                    this.f13433a.clearFlags(1024);
                } else if (i2 == 2) {
                    m6496q(2);
                } else if (i2 == 8) {
                    ((T41) this.f13434b.f61867a).mo6917B();
                }
            }
        }
    }

    /* renamed from: p */
    public final void m6495p(int i) {
        View decorView = this.f13433a.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    /* renamed from: q */
    public final void m6496q(int i) {
        View decorView = this.f13433a.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
