package p000;

import java.util.LinkedHashSet;
import java.util.UUID;

/* renamed from: df1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10647df1 extends W91 {
    @Override // p000.W91
    /* renamed from: c */
    public final AbstractC12000lv2 mo7863c() {
        if (this.f16769a && ((C12655pv2) this.f16771c).f55196j.f54649c) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
        return new C10810ef1((UUID) this.f16770b, (C12655pv2) this.f16771c, (LinkedHashSet) this.f16772d);
    }

    @Override // p000.W91
    /* renamed from: e */
    public final W91 mo7864e() {
        return this;
    }
}
