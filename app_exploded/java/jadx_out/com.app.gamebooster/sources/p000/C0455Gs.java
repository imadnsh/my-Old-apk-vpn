package p000;

import androidx.media3.common.util.Assertions;

/* renamed from: Gs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0455Gs implements InterfaceC0826MJ {

    /* renamed from: a */
    public InterfaceC0255Ds f5316a;

    /* renamed from: b */
    public S60 f5317b;

    /* renamed from: c */
    public C8498yO f5318c;

    /* renamed from: d */
    public int f5319d;

    @Override // p000.InterfaceC0826MJ
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0521Hs createDataSource() {
        C8498yO c8498yO = this.f5318c;
        InterfaceC0955OJ createDataSource = c8498yO != null ? c8498yO.createDataSource() : null;
        int i = this.f5319d;
        InterfaceC0255Ds interfaceC0255Ds = (InterfaceC0255Ds) Assertions.checkNotNull(this.f5316a);
        return new C0521Hs(interfaceC0255Ds, createDataSource, this.f5317b.createDataSource(), createDataSource != null ? new C0384Fs((InterfaceC0255Ds) Assertions.checkNotNull(interfaceC0255Ds)) : null, i);
    }
}
