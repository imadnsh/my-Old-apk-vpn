package p000;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HL0 implements InterfaceC12584pX0 {

    /* renamed from: a */
    public final DL0 f5664a;

    /* renamed from: b */
    public final Z12 f5665b;

    /* renamed from: c */
    public final EL0 f5666c;

    /* renamed from: d */
    public final C12515p31 f5667d;

    public HL0(DL0 dl0, Z12 z12) {
        this.f5664a = dl0;
        this.f5665b = z12;
        this.f5666c = (EL0) dl0.f2593b.invoke();
        AbstractC13963xx0.m35947a();
        this.f5667d = new C12515p31();
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: G */
    public final int mo1649G(float f) {
        return this.f5665b.mo1649G(f);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: I */
    public final float mo1650I(long j) {
        return this.f5665b.mo1650I(j);
    }

    @Override // p000.InterfaceC12584pX0
    /* renamed from: R */
    public final InterfaceC12420oX0 mo3059R(int i, int i2, Map map, Function1 function1) {
        return this.f5665b.mo3059R(i, i2, map, function1);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: X */
    public final float mo1651X(int i) {
        return this.f5665b.mo1651X(i);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: Y */
    public final float mo1652Y(float f) {
        return this.f5665b.mo1652Y(f);
    }

    /* renamed from: a */
    public final List m3060a(int i) {
        C12515p31 c12515p31 = this.f5667d;
        List list = (List) c12515p31.m35548b(i);
        if (list != null) {
            return list;
        }
        EL0 el0 = this.f5666c;
        Object mo1856e = el0.mo1856e(i);
        List mo1142e = this.f5665b.mo1142e(mo1856e, this.f5664a.m1493a(i, mo1856e, el0.mo1854c(i)));
        c12515p31.m33137i(i, mo1142e);
        return mo1142e;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f5665b.mo498d0();
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: f0 */
    public final float mo1656f0(float f) {
        return this.f5665b.mo1656f0(f);
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f5665b.getDensity();
    }

    @Override // p000.InterfaceC9728Ty0
    public final EnumC10270bJ0 getLayoutDirection() {
        return this.f5665b.getLayoutDirection();
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: h */
    public final long mo1657h(float f) {
        return this.f5665b.mo1657h(f);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: i */
    public final long mo1658i(long j) {
        return this.f5665b.mo1658i(j);
    }

    @Override // p000.InterfaceC12584pX0
    /* renamed from: j0 */
    public final InterfaceC12420oX0 mo1143j0(int i, int i2, Map map, Function1 function1, Function1 function12) {
        return this.f5665b.mo1143j0(i, i2, map, function1, function12);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: m0 */
    public final long mo1660m0(long j) {
        return this.f5665b.mo1660m0(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: n */
    public final float mo1661n(long j) {
        return this.f5665b.mo1661n(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: u */
    public final long mo1662u(float f) {
        return this.f5665b.mo1662u(f);
    }

    @Override // p000.InterfaceC9728Ty0
    /* renamed from: z */
    public final boolean mo1144z() {
        return this.f5665b.mo1144z();
    }
}
