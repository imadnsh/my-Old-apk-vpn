package p000;

import java.io.IOException;

/* renamed from: i50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11376i50 implements InterfaceC12397oL1 {

    /* renamed from: a */
    public int f46903a = 0;

    /* renamed from: b */
    public final /* synthetic */ C11539j50 f46904b;

    public C11376i50(C11539j50 c11539j50) {
        this.f46904b = c11539j50;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: a */
    public final void mo3312a() {
        Throwable th = (Throwable) this.f46904b.f49760d.get();
        if (th != null) {
            throw new IOException(th);
        }
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: b */
    public final int mo3313b(C11197gz2 c11197gz2, C0616JM c0616jm, int i) {
        C11539j50 c11539j50 = this.f46904b;
        byte[] bArr = c11539j50.f49758b;
        int i2 = this.f46903a;
        if (i2 == 2) {
            c0616jm.m7985e(4);
            return -4;
        }
        if ((i & 2) != 0 || i2 == 0) {
            c11197gz2.f45980c = c11539j50.f49757a.m7690a(0).getFormat(0);
            this.f46903a = 1;
            return -5;
        }
        if (!c11539j50.f49759c.get()) {
            return -3;
        }
        int length = bArr.length;
        c0616jm.m7985e(1);
        c0616jm.f7067g = 0L;
        if ((i & 4) == 0) {
            c0616jm.m3792v(length);
            c0616jm.f7065e.put(bArr, 0, length);
        }
        if ((i & 1) == 0) {
            this.f46903a = 2;
        }
        return -4;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: c */
    public final int mo3314c(long j) {
        return 0;
    }

    @Override // p000.InterfaceC12397oL1
    public final boolean isReady() {
        return this.f46904b.f49759c.get();
    }
}
