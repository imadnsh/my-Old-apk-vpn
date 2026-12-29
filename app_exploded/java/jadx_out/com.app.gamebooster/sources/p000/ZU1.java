package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZU1 implements InterfaceC10774eQ0 {

    /* renamed from: a */
    public final C1221SJ f19297a;

    /* renamed from: b */
    public final I02 f19298b;

    /* renamed from: c */
    public byte[] f19299c;

    public ZU1(InterfaceC0955OJ interfaceC0955OJ, C1221SJ c1221sj) {
        YP0.f18562b.getAndIncrement();
        this.f19297a = c1221sj;
        this.f19298b = new I02(interfaceC0955OJ);
    }

    @Override // p000.InterfaceC10774eQ0
    /* renamed from: a */
    public final void mo8282a() {
    }

    @Override // p000.InterfaceC10774eQ0
    public final void load() {
        I02 i02 = this.f19298b;
        i02.f6152b = 0L;
        try {
            i02.open(this.f19297a);
            int i = 0;
            while (i != -1) {
                int i2 = (int) i02.f6152b;
                byte[] bArr = this.f19299c;
                if (bArr == null) {
                    this.f19299c = new byte[1024];
                } else if (i2 == bArr.length) {
                    this.f19299c = Arrays.copyOf(bArr, bArr.length * 2);
                }
                byte[] bArr2 = this.f19299c;
                i = i02.read(bArr2, i2, bArr2.length - i2);
            }
            QF0.m5987s(i02);
        } catch (Throwable th) {
            QF0.m5987s(i02);
            throw th;
        }
    }
}
