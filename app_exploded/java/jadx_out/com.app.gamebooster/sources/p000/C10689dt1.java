package p000;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;

/* renamed from: dt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10689dt1 implements InterfaceC12749qY0 {

    /* renamed from: a */
    public final InterfaceC0826MJ f43686a;

    /* renamed from: b */
    public final WX0 f43687b;

    /* renamed from: c */
    public InterfaceC8374wX f43688c;

    /* renamed from: d */
    public final C1550XO f43689d;

    /* renamed from: e */
    public final int f43690e;

    public C10689dt1(InterfaceC0826MJ interfaceC0826MJ, C7467jO c7467jO) {
        WX0 wx0 = new WX0(c7467jO, 7);
        C1949bO c1949bO = new C1949bO();
        C1550XO c1550xo = new C1550XO();
        this.f43686a = interfaceC0826MJ;
        this.f43687b = wx0;
        this.f43688c = c1949bO;
        this.f43689d = c1550xo;
        this.f43690e = 1048576;
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: a */
    public final InterfaceC13238tY0 mo10207a(MediaItem mediaItem) {
        Assertions.checkNotNull(mediaItem.localConfiguration);
        return new C10852et1(mediaItem, this.f43686a, this.f43687b, ((C1949bO) this.f43688c).m10644b(mediaItem), this.f43689d, this.f43690e);
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: b */
    public final InterfaceC12749qY0 mo10208b(InterfaceC8374wX interfaceC8374wX) {
        this.f43688c = (InterfaceC8374wX) Assertions.checkNotNull(interfaceC8374wX, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        return this;
    }
}
