package p000;

import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: Qa0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9516Qa0 {

    /* renamed from: a */
    public final C9786Va0 f12535a;

    /* renamed from: b */
    public final AndroidComposeView f12536b;

    /* renamed from: c */
    public final P31 f12537c;

    /* renamed from: d */
    public final P31 f12538d;

    /* renamed from: e */
    public boolean f12539e;

    public C9516Qa0(C9786Va0 c9786Va0, AndroidComposeView androidComposeView) {
        this.f12535a = c9786Va0;
        this.f12536b = androidComposeView;
        P31 p31 = YL1.f18506a;
        this.f12537c = new P31();
        this.f12538d = new P31();
    }

    /* renamed from: a */
    public final void m6062a() {
        if (this.f12539e) {
            return;
        }
        C7870p8 c7870p8 = new C7870p8(0, this, C9516Qa0.class, "invalidateNodes", "invalidateNodes()V", 0, 5);
        E31 e31 = this.f12536b.f20775x0;
        if (e31.m1774g(c7870p8) < 0) {
            e31.m1768a(c7870p8);
        }
        this.f12539e = true;
    }
}
