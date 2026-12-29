package p000;

import java.time.Instant;

/* renamed from: Pa2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9464Pa2 extends AbstractC9788Va2 {
    @Override // p000.AbstractC9788Va2
    /* renamed from: b */
    public final void mo5655b(Instant instant) {
        m7684c(instant);
        long j = ((this.f16353b & (-281474976710656L)) | (-4611686018427387904L)) + 281474976710656L;
        this.f16353b = j;
        if (j == 0) {
            this.f16352a = (this.f16352a | 61440) + 1;
        }
        this.f16353b = (j & (-281474976710656L)) | this.f16354c.mo952F(6);
    }
}
