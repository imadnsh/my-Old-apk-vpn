package p000;

import java.util.Comparator;

/* renamed from: KA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0679KA extends AbstractC0817MA {
    /* renamed from: f */
    public static AbstractC0817MA m4078f(int i) {
        return i < 0 ? AbstractC0817MA.f9206b : i > 0 ? AbstractC0817MA.f9207c : AbstractC0817MA.f9205a;
    }

    @Override // p000.AbstractC0817MA
    /* renamed from: a */
    public final AbstractC0817MA mo4079a(int i, int i2) {
        return m4078f(i < i2 ? -1 : i > i2 ? 1 : 0);
    }

    @Override // p000.AbstractC0817MA
    /* renamed from: b */
    public final AbstractC0817MA mo4080b(Object obj, Object obj2, Comparator comparator) {
        return m4078f(comparator.compare(obj, obj2));
    }

    @Override // p000.AbstractC0817MA
    /* renamed from: c */
    public final AbstractC0817MA mo4081c(boolean z, boolean z2) {
        return m4078f(z == z2 ? 0 : z ? 1 : -1);
    }

    @Override // p000.AbstractC0817MA
    /* renamed from: d */
    public final AbstractC0817MA mo4082d(boolean z, boolean z2) {
        return m4078f(z2 == z ? 0 : z2 ? 1 : -1);
    }

    @Override // p000.AbstractC0817MA
    /* renamed from: e */
    public final int mo4083e() {
        return 0;
    }
}
