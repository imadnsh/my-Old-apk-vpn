package p000;

import android.graphics.Bitmap;

/* renamed from: pi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7907pi extends AbstractC12141mo1 {

    /* renamed from: a */
    public final InterfaceC0580Io f54981a;

    /* renamed from: b */
    public final T41 f54982b;

    public C7907pi(InterfaceC0580Io interfaceC0580Io, T41 t41) {
        AbstractC10379bz0.m10865q(t41, "closeableReferenceFactory");
        this.f54981a = interfaceC0580Io;
        this.f54982b = t41;
    }

    @Override // p000.AbstractC12141mo1
    /* renamed from: a */
    public final C0025AN mo32539a(int i, int i2, Bitmap.Config config) {
        AbstractC10379bz0.m10865q(config, "bitmapConfig");
        int m5034c = AbstractC0922No.m5034c(i, i2, config);
        InterfaceC0580Io interfaceC0580Io = this.f54981a;
        Bitmap bitmap = (Bitmap) interfaceC0580Io.get(m5034c);
        if (bitmap.getAllocationByteCount() < AbstractC0922No.m5033b(config) * i * i2) {
            throw new IllegalStateException("Check failed.");
        }
        bitmap.reconfigure(i, i2, config);
        C0025AN m162G = C0025AN.m162G(bitmap, interfaceC0580Io, (C0941O5) this.f54982b.f14375b);
        AbstractC10379bz0.m10864p(m162G, "create(...)");
        return m162G;
    }
}
