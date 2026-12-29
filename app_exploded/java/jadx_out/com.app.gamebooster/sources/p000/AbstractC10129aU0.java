package p000;

import androidx.compose.p003ui.node.LayoutNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: aU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10129aU0 extends YT0 implements InterfaceC11440iX0 {

    /* renamed from: o */
    public final AbstractC11715k91 f20069o;

    /* renamed from: q */
    public LinkedHashMap f20071q;

    /* renamed from: s */
    public InterfaceC12420oX0 f20073s;

    /* renamed from: t */
    public final A31 f20074t;

    /* renamed from: p */
    public long f20070p = 0;

    /* renamed from: r */
    public final C10292bU0 f20072r = new C10292bU0(this);

    public AbstractC10129aU0(AbstractC11715k91 abstractC11715k91) {
        this.f20069o = abstractC11715k91;
        A31 a31 = AbstractC9631Sc1.f14005a;
        this.f20074t = new A31();
    }

    /* renamed from: J0 */
    public static final void m9269J0(AbstractC10129aU0 abstractC10129aU0, InterfaceC12420oX0 interfaceC12420oX0) {
        LinkedHashMap linkedHashMap;
        if (interfaceC12420oX0 != null) {
            abstractC10129aU0.m29200r0((interfaceC12420oX0.getHeight() & 4294967295L) | (interfaceC12420oX0.getWidth() << 32));
        } else {
            abstractC10129aU0.m29200r0(0L);
        }
        if (!AbstractC10379bz0.m10859k(abstractC10129aU0.f20073s, interfaceC12420oX0) && interfaceC12420oX0 != null && ((((linkedHashMap = abstractC10129aU0.f20071q) != null && !linkedHashMap.isEmpty()) || !interfaceC12420oX0.mo510a().isEmpty()) && !AbstractC10379bz0.m10859k(interfaceC12420oX0.mo510a(), abstractC10129aU0.f20071q))) {
            C10782eU0 c10782eU0 = abstractC10129aU0.f20069o.f50653o.f20652H.f61022q;
            AbstractC10379bz0.m10862n(c10782eU0);
            c10782eU0.f44125q.m35115f();
            LinkedHashMap linkedHashMap2 = abstractC10129aU0.f20071q;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                abstractC10129aU0.f20071q = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC12420oX0.mo510a());
        }
        abstractC10129aU0.f20073s = interfaceC12420oX0;
    }

    @Override // p000.YT0
    /* renamed from: A0 */
    public final boolean mo8608A0() {
        return this.f20073s != null;
    }

    @Override // p000.YT0
    /* renamed from: B0 */
    public final LayoutNode mo8609B0() {
        return this.f20069o.f50653o;
    }

    @Override // p000.YT0
    /* renamed from: C0 */
    public final InterfaceC12420oX0 mo8610C0() {
        InterfaceC12420oX0 interfaceC12420oX0 = this.f20073s;
        if (interfaceC12420oX0 != null) {
            return interfaceC12420oX0;
        }
        throw AbstractC0804Lz.m4600q("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // p000.YT0
    /* renamed from: D0 */
    public final YT0 mo8611D0() {
        AbstractC11715k91 abstractC11715k91 = this.f20069o.f50655q;
        if (abstractC11715k91 != null) {
            return abstractC11715k91.mo1419S0();
        }
        return null;
    }

    @Override // p000.YT0
    /* renamed from: E0 */
    public final long mo8612E0() {
        return this.f20070p;
    }

    @Override // p000.YT0
    /* renamed from: I0 */
    public final void mo8615I0() {
        mo1423q0(this.f20070p, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
    }

    /* renamed from: K0 */
    public void mo933K0() {
        mo8610C0().mo511b();
    }

    /* renamed from: L0 */
    public final void m9270L0(long j) {
        if (!C14125yx0.m36232a(this.f20070p, j)) {
            this.f20070p = j;
            AbstractC11715k91 abstractC11715k91 = this.f20069o;
            C10782eU0 c10782eU0 = abstractC11715k91.f50653o.f20652H.f61022q;
            if (c10782eU0 != null) {
                c10782eU0.m29128w0();
            }
            YT0.m8607G0(abstractC11715k91);
        }
        if (this.f18587k) {
            return;
        }
        m8619w0(mo8610C0());
    }

    /* renamed from: M0 */
    public final long m9271M0(AbstractC10129aU0 abstractC10129aU0, boolean z) {
        long j = 0;
        AbstractC10129aU0 abstractC10129aU02 = this;
        while (!abstractC10129aU02.equals(abstractC10129aU0)) {
            if (!abstractC10129aU02.f18585i || !z) {
                j = C14125yx0.m36234c(j, abstractC10129aU02.f20070p);
            }
            AbstractC11715k91 abstractC11715k91 = abstractC10129aU02.f20069o.f50655q;
            AbstractC10379bz0.m10862n(abstractC11715k91);
            abstractC10129aU02 = abstractC11715k91.mo1419S0();
            AbstractC10379bz0.m10862n(abstractC10129aU02);
        }
        return j;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f20069o.mo498d0();
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f20069o.getDensity();
    }

    @Override // p000.InterfaceC9728Ty0
    public final EnumC10270bJ0 getLayoutDirection() {
        return this.f20069o.f50653o.f20645A;
    }

    @Override // p000.AbstractC10837eo1
    /* renamed from: q0 */
    public final void mo1423q0(long j, float f, Function1 function1) {
        m9270L0(j);
        if (this.f18586j) {
            return;
        }
        mo933K0();
    }

    @Override // p000.AbstractC10837eo1, p000.InterfaceC9674Sy0
    /* renamed from: t */
    public final Object mo3081t() {
        return this.f20069o.mo3081t();
    }

    @Override // p000.YT0
    /* renamed from: y0 */
    public final YT0 mo8621y0() {
        AbstractC11715k91 abstractC11715k91 = this.f20069o.f50654p;
        if (abstractC11715k91 != null) {
            return abstractC11715k91.mo1419S0();
        }
        return null;
    }

    @Override // p000.YT0, p000.InterfaceC9728Ty0
    /* renamed from: z */
    public final boolean mo1144z() {
        return true;
    }

    @Override // p000.YT0
    /* renamed from: z0 */
    public final YI0 mo8622z0() {
        return this.f20072r;
    }
}
