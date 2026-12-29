package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Mb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9305Mb2 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ long f9425i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9305Mb2(long j) {
        super(1);
        this.f9425i = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Long l = (Long) obj;
        if (l == null) {
            throw new IllegalStateException("Start the timer with startTimer before calling addTime");
        }
        C1624YX c1624yx = C1691ZX.f19391b;
        long j = this.f9425i;
        if (j <= 0) {
            throw new IllegalArgumentException("Cannot call addTime with a negative duration");
        }
        return Long.valueOf(C1691ZX.m9000f(j) + l.longValue());
    }
}
