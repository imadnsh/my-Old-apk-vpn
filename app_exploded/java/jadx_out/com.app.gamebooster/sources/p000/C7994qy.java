package p000;

import android.content.ClipboardManager;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: qy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7994qy implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f55864a;

    /* renamed from: b */
    public final /* synthetic */ C8071ry f55865b;

    public /* synthetic */ C7994qy(C8071ry c8071ry, int i) {
        this.f55864a = i;
        this.f55865b = c8071ry;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Ti2 ti2;
        switch (this.f55864a) {
            case 0:
                C7645ly c7645ly = this.f55865b.f56597d;
                if (c7645ly != null) {
                    c7645ly.f51978a = false;
                    return Ti2.f14964a;
                }
                AbstractC10379bz0.m10851d0("clipboardEventEmitter");
                throw null;
            case 1:
                C7645ly c7645ly2 = this.f55865b.f56597d;
                if (c7645ly2 != null) {
                    c7645ly2.f51978a = true;
                    return Ti2.f14964a;
                }
                AbstractC10379bz0.m10851d0("clipboardEventEmitter");
                throw null;
            case 2:
                C8071ry c8071ry = this.f55865b;
                C7645ly c7645ly3 = new C7645ly(c8071ry);
                c8071ry.f56597d = c7645ly3;
                Ti2 ti22 = Ti2.f14964a;
                ClipboardManager clipboardManager = c7645ly3.f51981d;
                if (clipboardManager != null) {
                    clipboardManager.addPrimaryClipChangedListener(c7645ly3.f51980c);
                    ti2 = ti22;
                } else {
                    ti2 = null;
                }
                if (ti2 == null) {
                    AbstractC6925S.m30751h(AbstractC8137sy.f57397a, "'CLIPBOARD_SERVICE' unavailable. Events won't be received");
                }
                return ti22;
            default:
                C7645ly c7645ly4 = this.f55865b.f56597d;
                if (c7645ly4 == null) {
                    AbstractC10379bz0.m10851d0("clipboardEventEmitter");
                    throw null;
                }
                ClipboardManager clipboardManager2 = c7645ly4.f51981d;
                if (clipboardManager2 != null) {
                    clipboardManager2.removePrimaryClipChangedListener(c7645ly4.f51980c);
                }
                return Ti2.f14964a;
        }
    }
}
