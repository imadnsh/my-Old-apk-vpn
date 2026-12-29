package p000;

import java.time.Instant;
import java.util.function.LongSupplier;

/* renamed from: Ua2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9734Ua2 extends AbstractC9788Va2 {

    /* renamed from: g */
    public final LongSupplier f15581g;

    public C9734Ua2(final InterfaceC0130C interfaceC0130C, C8403x c8403x, final Long l) {
        super(interfaceC0130C, c8403x);
        LongSupplier longSupplier;
        if (l.longValue() == 4294967295L) {
            if (interfaceC0130C instanceof C0198D) {
                final int i = 0;
                longSupplier = new LongSupplier() { // from class: Ra2
                    @Override // java.util.function.LongSupplier
                    public final long getAsLong() {
                        long mo952F;
                        switch (i) {
                            case 0:
                                mo952F = interfaceC0130C.mo952F(4);
                                break;
                            default:
                                mo952F = interfaceC0130C.nextLong() >>> 32;
                                break;
                        }
                        return mo952F + 1;
                    }
                };
            } else {
                final int i2 = 1;
                longSupplier = new LongSupplier() { // from class: Ra2
                    @Override // java.util.function.LongSupplier
                    public final long getAsLong() {
                        long mo952F;
                        switch (i2) {
                            case 0:
                                mo952F = interfaceC0130C.mo952F(4);
                                break;
                            default:
                                mo952F = interfaceC0130C.nextLong() >>> 32;
                                break;
                        }
                        return mo952F + 1;
                    }
                };
            }
        } else if (interfaceC0130C instanceof C0198D) {
            final int m4587d = AbstractC0804Lz.m4587d((int) Math.ceil(Math.log(l.longValue()) / Math.log(2.0d)), 1, 8, 1);
            longSupplier = new LongSupplier() { // from class: Sa2
                @Override // java.util.function.LongSupplier
                public final long getAsLong() {
                    return ((InterfaceC0130C.this.mo952F(m4587d) & Long.MAX_VALUE) % l.longValue()) + 1;
                }
            };
        } else {
            longSupplier = new LongSupplier() { // from class: Ta2
                @Override // java.util.function.LongSupplier
                public final long getAsLong() {
                    return ((InterfaceC0130C.this.nextLong() & Long.MAX_VALUE) % l.longValue()) + 1;
                }
            };
        }
        this.f15581g = longSupplier;
    }

    @Override // p000.AbstractC9788Va2
    /* renamed from: b */
    public final void mo5655b(Instant instant) {
        m7684c(instant);
        long asLong = this.f15581g.getAsLong() + (this.f16353b | (-4611686018427387904L));
        this.f16353b = asLong;
        if (asLong == 0) {
            this.f16352a = (this.f16352a | 61440) + 1;
        }
    }
}
