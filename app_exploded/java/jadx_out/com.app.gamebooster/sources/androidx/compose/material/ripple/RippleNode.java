package androidx.compose.material.ripple;

import android.view.View;
import androidx.compose.material3.C1786a;
import androidx.compose.material3.C1787b;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC1010P8;
import p000.AbstractC10216az0;
import p000.AbstractC10379bz0;
import p000.AbstractC10598dJ1;
import p000.AbstractC11039g11;
import p000.AbstractC13263th0;
import p000.AbstractC6476e8;
import p000.AbstractC9028Gz0;
import p000.C0300Ea;
import p000.C10924fJ1;
import p000.C10987fk0;
import p000.C11413iJ1;
import p000.C11902lJ1;
import p000.C13697wJ0;
import p000.C1399V7;
import p000.C8112sc;
import p000.C8905Er1;
import p000.C8959Fr1;
import p000.C9013Gr1;
import p000.E31;
import p000.H02;
import p000.IK1;
import p000.InterfaceC0499HW;
import p000.InterfaceC0528Hz;
import p000.InterfaceC0683KE;
import p000.InterfaceC0882NC;
import p000.InterfaceC2015cR;
import p000.InterfaceC8202tu;
import p000.InterfaceC9067Hr1;
import p000.InterfaceC9672Sx0;
import p000.TI0;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Landroidx/compose/material/ripple/RippleNode;", "Lg11;", "LNC;", "LHW;", "LTI0;", "LHz;", C5126m4.i.f35949V, "LHz;", "material-ripple"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class RippleNode extends AbstractC11039g11 implements InterfaceC0882NC, InterfaceC0499HW, TI0 {

    /* renamed from: a */
    public final InterfaceC9672Sx0 f20600a;

    /* renamed from: b */
    public final boolean f20601b;

    /* renamed from: c */
    public final float f20602c;
    private final InterfaceC0528Hz color;

    /* renamed from: d */
    public final C1787b f20603d;

    /* renamed from: e */
    public C8112sc f20604e;

    /* renamed from: f */
    public float f20605f;

    /* renamed from: h */
    public boolean f20607h;

    /* renamed from: g */
    public long f20606g = 0;

    /* renamed from: i */
    public final E31 f20608i = new E31();

    public RippleNode(InterfaceC9672Sx0 interfaceC9672Sx0, boolean z, float f, C1786a c1786a, C1787b c1787b) {
        this.f20600a = interfaceC9672Sx0;
        this.f20601b = z;
        this.f20602c = f;
        this.color = c1786a;
        this.f20603d = c1787b;
    }

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE;
        c13697wJ0.m35344a();
        C8112sc c8112sc = this.f20604e;
        if (c8112sc != null) {
            c8112sc.m34271a(c13697wJ0, this.f20605f, this.color.mo3392a());
        }
        C0300Ea c0300Ea = (C0300Ea) this;
        InterfaceC8202tu m3155B = c13697wJ0.f59631a.f59386b.m3155B();
        C11413iJ1 c11413iJ1 = c0300Ea.f3492k;
        if (c11413iJ1 != null) {
            long j = c0300Ea.f20606g;
            int m29576l0 = C10987fk0.m29576l0(c0300Ea.f20605f);
            long mo3392a = c0300Ea.color.mo3392a();
            c0300Ea.f20603d.invoke();
            c11413iJ1.m30280e(0.1f, m29576l0, j, mo3392a);
            c11413iJ1.draw(AbstractC6476e8.m29000a(m3155B));
        }
    }

    @Override // p000.TI0
    /* renamed from: f */
    public final void mo4503f(long j) {
        this.f20607h = true;
        InterfaceC2015cR interfaceC2015cR = IK1.m3494s0(this).f20688z;
        this.f20606g = H02.m2931c0(j);
        float f = this.f20602c;
        this.f20605f = Float.isNaN(f) ? AbstractC10598dJ1.m28802a(interfaceC2015cR, this.f20601b, this.f20606g) : interfaceC2015cR.mo1656f0(f);
        E31 e31 = this.f20608i;
        Object[] objArr = e31.f3111a;
        int i = e31.f3112b;
        for (int i2 = 0; i2 < i; i2++) {
            m9443r0((InterfaceC9067Hr1) objArr[i2]);
        }
        e31.m1771d();
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C11902lJ1(this, null), 3);
    }

    /* renamed from: r0 */
    public final void m9443r0(InterfaceC9067Hr1 interfaceC9067Hr1) {
        if (!(interfaceC9067Hr1 instanceof C8959Fr1)) {
            if (interfaceC9067Hr1 instanceof C9013Gr1) {
                C8959Fr1 c8959Fr1 = ((C9013Gr1) interfaceC9067Hr1).f5313a;
                C11413iJ1 c11413iJ1 = ((C0300Ea) this).f3492k;
                if (c11413iJ1 != null) {
                    c11413iJ1.m30279d();
                    return;
                }
                return;
            }
            if (interfaceC9067Hr1 instanceof C8905Er1) {
                C8959Fr1 c8959Fr12 = ((C8905Er1) interfaceC9067Hr1).f3770a;
                C11413iJ1 c11413iJ12 = ((C0300Ea) this).f3492k;
                if (c11413iJ12 != null) {
                    c11413iJ12.m30279d();
                    return;
                }
                return;
            }
            return;
        }
        C8959Fr1 c8959Fr13 = (C8959Fr1) interfaceC9067Hr1;
        long j = this.f20606g;
        float f = this.f20605f;
        C0300Ea c0300Ea = (C0300Ea) this;
        C10924fJ1 c10924fJ1 = c0300Ea.f3491j;
        if (c10924fJ1 == null) {
            c10924fJ1 = AbstractC9028Gz0.m2894s(AbstractC9028Gz0.m2895t((View) AbstractC10379bz0.m10819B(c0300Ea, AbstractC1010P8.f11361f)));
            c0300Ea.f3491j = c10924fJ1;
            AbstractC10379bz0.m10862n(c10924fJ1);
        }
        C11413iJ1 m29420a = c10924fJ1.m29420a(c0300Ea);
        int m29576l0 = C10987fk0.m29576l0(f);
        long mo3392a = c0300Ea.color.mo3392a();
        c0300Ea.f20603d.invoke();
        m29420a.m30277b(c8959Fr13, c0300Ea.f20601b, j, m29576l0, mo3392a, 0.1f, new C1399V7(c0300Ea, 15));
        c0300Ea.f3492k = m29420a;
        AbstractC10216az0.m10525u(c0300Ea);
    }
}
