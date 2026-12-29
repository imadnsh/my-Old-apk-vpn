package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import java.util.HashMap;

/* renamed from: eP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6493eP {

    /* renamed from: a */
    public final C7467jO f44076a;

    /* renamed from: d */
    public InterfaceC0826MJ f44079d;

    /* renamed from: f */
    public C1162RP f44081f;

    /* renamed from: g */
    public InterfaceC8374wX f44082g;

    /* renamed from: b */
    public final HashMap f44077b = new HashMap();

    /* renamed from: c */
    public final HashMap f44078c = new HashMap();

    /* renamed from: e */
    public boolean f44080e = true;

    public C6493eP(C7467jO c7467jO, C1162RP c1162rp) {
        this.f44076a = c7467jO;
        this.f44081f = c1162rp;
    }

    /* renamed from: a */
    public final InterfaceC12749qY0 m29109a(int i) {
        InterfaceC11861l32 interfaceC11861l32;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.f44078c;
        InterfaceC12749qY0 interfaceC12749qY0 = (InterfaceC12749qY0) hashMap.get(valueOf);
        if (interfaceC12749qY0 != null) {
            return interfaceC12749qY0;
        }
        Integer valueOf2 = Integer.valueOf(i);
        HashMap hashMap2 = this.f44077b;
        InterfaceC11861l32 interfaceC11861l322 = (InterfaceC11861l32) hashMap2.get(valueOf2);
        if (interfaceC11861l322 == null) {
            final InterfaceC0826MJ interfaceC0826MJ = (InterfaceC0826MJ) Assertions.checkNotNull(this.f44079d);
            final int i2 = 0;
            if (i != 0) {
                final int i3 = 1;
                if (i != 1) {
                    final int i4 = 2;
                    if (i == 2) {
                        final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(InterfaceC12749qY0.class);
                        interfaceC11861l32 = new InterfaceC11861l32() { // from class: bP
                            @Override // p000.InterfaceC11861l32
                            public final Object get() {
                                switch (i4) {
                                }
                                return C6626gP.m29767e(asSubclass, interfaceC0826MJ);
                            }
                        };
                    } else if (i == 3) {
                        interfaceC11861l32 = new C2013cP(0, Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(InterfaceC12749qY0.class));
                    } else {
                        if (i != 4) {
                            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unrecognized contentType: "));
                        }
                        interfaceC11861l32 = new C6430dP(0, this, interfaceC0826MJ);
                    }
                } else {
                    final Class<? extends U> asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(InterfaceC12749qY0.class);
                    interfaceC11861l32 = new InterfaceC11861l32() { // from class: bP
                        @Override // p000.InterfaceC11861l32
                        public final Object get() {
                            switch (i3) {
                            }
                            return C6626gP.m29767e(asSubclass2, interfaceC0826MJ);
                        }
                    };
                }
                interfaceC11861l322 = interfaceC11861l32;
            } else {
                final Class<? extends U> asSubclass3 = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(InterfaceC12749qY0.class);
                interfaceC11861l322 = new InterfaceC11861l32() { // from class: bP
                    @Override // p000.InterfaceC11861l32
                    public final Object get() {
                        switch (i2) {
                        }
                        return C6626gP.m29767e(asSubclass3, interfaceC0826MJ);
                    }
                };
            }
            hashMap2.put(Integer.valueOf(i), interfaceC11861l322);
        }
        InterfaceC12749qY0 interfaceC12749qY02 = (InterfaceC12749qY0) interfaceC11861l322.get();
        InterfaceC8374wX interfaceC8374wX = this.f44082g;
        if (interfaceC8374wX != null) {
            interfaceC12749qY02.mo10208b(interfaceC8374wX);
        }
        interfaceC12749qY02.mo10209c(this.f44081f);
        interfaceC12749qY02.mo10210d(this.f44080e);
        hashMap.put(Integer.valueOf(i), interfaceC12749qY02);
        return interfaceC12749qY02;
    }
}
