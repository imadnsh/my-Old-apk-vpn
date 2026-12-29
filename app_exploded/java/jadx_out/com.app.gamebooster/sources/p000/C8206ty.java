package p000;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;

/* renamed from: ty */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8206ty implements InterfaceC12397oL1 {

    /* renamed from: a */
    public final InterfaceC12397oL1 f58091a;

    /* renamed from: b */
    public boolean f58092b;

    /* renamed from: c */
    public final /* synthetic */ C8271uy f58093c;

    public C8206ty(C8271uy c8271uy, InterfaceC12397oL1 interfaceC12397oL1) {
        this.f58093c = c8271uy;
        this.f58091a = interfaceC12397oL1;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: a */
    public final void mo3312a() {
        this.f58091a.mo3312a();
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: b */
    public final int mo3313b(C11197gz2 c11197gz2, C0616JM c0616jm, int i) {
        C8271uy c8271uy = this.f58093c;
        if (c8271uy.m35017a()) {
            return -3;
        }
        if (this.f58092b) {
            c0616jm.f17139b = 4;
            return -4;
        }
        long mo4492p = c8271uy.mo4492p();
        int mo3313b = this.f58091a.mo3313b(c11197gz2, c0616jm, i);
        if (mo3313b == -5) {
            Format format = (Format) Assertions.checkNotNull((Format) c11197gz2.f45980c);
            int i2 = format.encoderDelay;
            if (i2 == 0 && format.encoderPadding == 0) {
                return -5;
            }
            if (c8271uy.f58752e != 0) {
                i2 = 0;
            }
            c11197gz2.f45980c = format.buildUpon().setEncoderDelay(i2).setEncoderPadding(c8271uy.f58753f == Long.MIN_VALUE ? format.encoderPadding : 0).build();
            return -5;
        }
        long j = c8271uy.f58753f;
        if (j == Long.MIN_VALUE || ((mo3313b != -4 || c0616jm.f7067g < j) && !(mo3313b == -3 && mo4492p == Long.MIN_VALUE && !c0616jm.f7066f))) {
            return mo3313b;
        }
        c0616jm.mo3790t();
        c0616jm.f17139b = 4;
        this.f58092b = true;
        return -4;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: c */
    public final int mo3314c(long j) {
        if (this.f58093c.m35017a()) {
            return -3;
        }
        return this.f58091a.mo3314c(j);
    }

    @Override // p000.InterfaceC12397oL1
    public final boolean isReady() {
        return !this.f58093c.m35017a() && this.f58091a.isReady();
    }
}
