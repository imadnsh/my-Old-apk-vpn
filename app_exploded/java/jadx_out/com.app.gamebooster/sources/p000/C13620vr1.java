package p000;

import java.time.Instant;
import java.util.UUID;

/* renamed from: vr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13620vr1 extends AbstractC8540z {

    /* renamed from: e */
    public final /* synthetic */ int f59374e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C13620vr1(int i, AbstractC8472y abstractC8472y, int i2) {
        super(i, abstractC8472y);
        this.f59374e = i2;
    }

    @Override // p000.AbstractC12462ol2
    /* renamed from: a */
    public final UUID mo6038a() {
        switch (this.f59374e) {
            case 0:
                InterfaceC0130C interfaceC0130C = this.f3089b;
                this.f3090c.lock();
                try {
                    this.f61579d.getClass();
                    return m33080b((Instant.now().toEpochMilli() << 16) | (interfaceC0130C.mo952F(2) & 65535), interfaceC0130C.mo952F(8));
                } finally {
                }
            default:
                InterfaceC0130C interfaceC0130C2 = this.f3089b;
                this.f3090c.lock();
                try {
                    this.f61579d.getClass();
                    return m33080b(interfaceC0130C2.mo952F(8), (Instant.now().toEpochMilli() & 281474976710655L) | (interfaceC0130C2.mo952F(2) << 48));
                } finally {
                }
        }
    }
}
