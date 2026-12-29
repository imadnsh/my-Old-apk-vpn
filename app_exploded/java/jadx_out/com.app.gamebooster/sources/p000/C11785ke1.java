package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: ke1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11785ke1 extends AbstractC11039g11 implements TI0 {

    /* renamed from: a */
    public Function1 f51046a;

    /* renamed from: b */
    public long f51047b;

    @Override // p000.TI0
    /* renamed from: f */
    public final void mo4503f(long j) {
        if (C9024Gx0.m2832a(this.f51047b, j)) {
            return;
        }
        this.f51046a.invoke(new C9024Gx0(j));
        this.f51047b = j;
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return true;
    }
}
