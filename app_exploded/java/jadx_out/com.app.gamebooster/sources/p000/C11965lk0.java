package p000;

import java.util.Arrays;

/* renamed from: lk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11965lk0 extends AbstractC8601zw {

    /* renamed from: j */
    public byte[] f51771j;

    /* renamed from: k */
    public volatile boolean f51772k;

    /* renamed from: l */
    public byte[] f51773l;

    @Override // p000.InterfaceC10774eQ0
    /* renamed from: a */
    public final void mo8282a() {
        this.f51772k = true;
    }

    @Override // p000.InterfaceC10774eQ0
    public final void load() {
        try {
            this.f62131i.open(this.f62124b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.f51772k) {
                byte[] bArr = this.f51771j;
                if (bArr.length < i2 + 16384) {
                    this.f51771j = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i = this.f62131i.read(this.f51771j, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.f51772k) {
                this.f51773l = Arrays.copyOf(this.f51771j, i2);
            }
            QF0.m5987s(this.f62131i);
        } catch (Throwable th) {
            QF0.m5987s(this.f62131i);
            throw th;
        }
    }
}
