package androidx.media3.exoplayer.hls;

import androidx.media3.common.C1848C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import java.util.List;
import p000.C10251bA2;
import p000.C1162RP;
import p000.C1224SM;
import p000.C14046yV0;
import p000.C14248zk0;
import p000.C1550XO;
import p000.C1949bO;
import p000.C8168tO;
import p000.C8233uO;
import p000.C8434xO;
import p000.InterfaceC0826MJ;
import p000.InterfaceC12749qY0;
import p000.InterfaceC12783qk0;
import p000.InterfaceC13238tY0;
import p000.InterfaceC8308vX;
import p000.InterfaceC8374wX;
import p000.InterfaceC8944Fk0;
import p000.Y81;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class HlsMediaSource$Factory implements InterfaceC12749qY0 {

    /* renamed from: a */
    public final C8168tO f21217a;

    /* renamed from: b */
    public final C8233uO f21218b;

    /* renamed from: e */
    public final C14046yV0 f21221e;

    /* renamed from: g */
    public final C1550XO f21223g;

    /* renamed from: h */
    public final boolean f21224h;

    /* renamed from: i */
    public final int f21225i;

    /* renamed from: j */
    public final long f21226j;

    /* renamed from: f */
    public InterfaceC8374wX f21222f = new C1949bO();

    /* renamed from: c */
    public final Y81 f21219c = new Y81(18);

    /* renamed from: d */
    public final C1224SM f21220d = C8434xO.f60335o;

    public HlsMediaSource$Factory(InterfaceC0826MJ interfaceC0826MJ) {
        this.f21217a = (C8168tO) Assertions.checkNotNull(new C8168tO(interfaceC0826MJ));
        C8233uO c8233uO = InterfaceC12783qk0.f55741a;
        this.f21218b = c8233uO;
        this.f21223g = new C1550XO();
        this.f21221e = new C14046yV0(18);
        this.f21225i = 1;
        this.f21226j = C1848C.TIME_UNSET;
        this.f21224h = true;
        c8233uO.f58405c = true;
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: a */
    public final InterfaceC13238tY0 mo10207a(MediaItem mediaItem) {
        Assertions.checkNotNull(mediaItem.localConfiguration);
        List<StreamKey> list = mediaItem.localConfiguration.streamKeys;
        boolean isEmpty = list.isEmpty();
        InterfaceC8944Fk0 interfaceC8944Fk0 = this.f21219c;
        if (!isEmpty) {
            interfaceC8944Fk0 = new C10251bA2(interfaceC8944Fk0, list);
        }
        InterfaceC8308vX m10644b = ((C1949bO) this.f21222f).m10644b(mediaItem);
        this.f21220d.getClass();
        C8168tO c8168tO = this.f21217a;
        C1550XO c1550xo = this.f21223g;
        return new C14248zk0(mediaItem, this.f21217a, this.f21218b, this.f21221e, m10644b, c1550xo, new C8434xO(c8168tO, c1550xo, interfaceC8944Fk0), this.f21226j, this.f21224h, this.f21225i);
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: b */
    public final InterfaceC12749qY0 mo10208b(InterfaceC8374wX interfaceC8374wX) {
        this.f21222f = (InterfaceC8374wX) Assertions.checkNotNull(interfaceC8374wX, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        return this;
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: c */
    public final void mo10209c(C1162RP c1162rp) {
        this.f21218b.f58404b = (C1162RP) Assertions.checkNotNull(c1162rp);
    }

    @Override // p000.InterfaceC12749qY0
    /* renamed from: d */
    public final void mo10210d(boolean z) {
        this.f21218b.f58405c = z;
    }
}
