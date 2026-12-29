package p000;

import androidx.compose.p003ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Gv2 implements InterfaceC0276EC, PN0 {

    /* renamed from: a */
    public final AndroidComposeView f5359a;

    /* renamed from: b */
    public final C0752LC f5360b;

    /* renamed from: c */
    public boolean f5361c;

    /* renamed from: d */
    public HN0 f5362d;

    /* renamed from: e */
    public Function2 f5363e = AbstractC0275EB.f3190a;

    public Gv2(AndroidComposeView androidComposeView, C0752LC c0752lc) {
        this.f5359a = androidComposeView;
        this.f5360b = c0752lc;
    }

    /* renamed from: a */
    public final void m2815a(Function2 function2) {
        this.f5359a.setOnViewTreeOwnersAvailable(new C6471e3(23, this, function2));
    }

    @Override // p000.InterfaceC0276EC
    public final void dispose() {
        if (!this.f5361c) {
            this.f5361c = true;
            this.f5359a.getView().setTag(2131362667, null);
            HN0 hn0 = this.f5362d;
            if (hn0 != null) {
                hn0.mo3079b(this);
            }
        }
        this.f5360b.dispose();
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        if (en0 == EN0.ON_DESTROY) {
            dispose();
        } else {
            if (en0 != EN0.ON_CREATE || this.f5361c) {
                return;
            }
            m2815a(this.f5363e);
        }
    }
}
