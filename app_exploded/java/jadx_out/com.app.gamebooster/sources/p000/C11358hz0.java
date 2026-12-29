package p000;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: hz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11358hz0 implements InterfaceC12584pX0, InterfaceC9728Ty0 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9728Ty0 f46738a;

    /* renamed from: b */
    public final EnumC10270bJ0 f46739b;

    public C11358hz0(InterfaceC9728Ty0 interfaceC9728Ty0, EnumC10270bJ0 enumC10270bJ0) {
        this.f46738a = interfaceC9728Ty0;
        this.f46739b = enumC10270bJ0;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: G */
    public final int mo1649G(float f) {
        return this.f46738a.mo1649G(f);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: I */
    public final float mo1650I(long j) {
        return this.f46738a.mo1650I(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: X */
    public final float mo1651X(int i) {
        return this.f46738a.mo1651X(i);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: Y */
    public final float mo1652Y(float f) {
        return this.f46738a.mo1652Y(f);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f46738a.mo498d0();
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: f0 */
    public final float mo1656f0(float f) {
        return this.f46738a.mo1656f0(f);
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f46738a.getDensity();
    }

    @Override // p000.InterfaceC9728Ty0
    public final EnumC10270bJ0 getLayoutDirection() {
        return this.f46739b;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: h */
    public final long mo1657h(float f) {
        return this.f46738a.mo1657h(f);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: i */
    public final long mo1658i(long j) {
        return this.f46738a.mo1658i(j);
    }

    @Override // p000.InterfaceC12584pX0
    /* renamed from: j0 */
    public final InterfaceC12420oX0 mo1143j0(int i, int i2, Map map, Function1 function1, Function1 function12) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            AbstractC13145sw0.m34491b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C11195gz0(i, i2, map, function1);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: m0 */
    public final long mo1660m0(long j) {
        return this.f46738a.mo1660m0(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: n */
    public final float mo1661n(long j) {
        return this.f46738a.mo1661n(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: u */
    public final long mo1662u(float f) {
        return this.f46738a.mo1662u(f);
    }

    @Override // p000.InterfaceC9728Ty0
    /* renamed from: z */
    public final boolean mo1144z() {
        return this.f46738a.mo1144z();
    }
}
