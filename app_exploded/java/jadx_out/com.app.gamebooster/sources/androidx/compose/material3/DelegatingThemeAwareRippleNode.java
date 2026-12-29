package androidx.compose.material3;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0766LQ;
import p000.AbstractC12602pe0;
import p000.C0300Ea;
import p000.InterfaceC0528Hz;
import p000.InterfaceC0882NC;
import p000.InterfaceC12271nd1;
import p000.InterfaceC9672Sx0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Landroidx/compose/material3/DelegatingThemeAwareRippleNode;", "LLQ;", "LNC;", "Lnd1;", "LHz;", C5126m4.i.f35949V, "LHz;", "material3_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class DelegatingThemeAwareRippleNode extends AbstractC0766LQ implements InterfaceC0882NC, InterfaceC12271nd1 {

    /* renamed from: c */
    public final InterfaceC9672Sx0 f20609c;
    private final InterfaceC0528Hz color;

    /* renamed from: d */
    public final boolean f20610d;

    /* renamed from: e */
    public final float f20611e;

    /* renamed from: f */
    public C0300Ea f20612f;

    public DelegatingThemeAwareRippleNode(InterfaceC9672Sx0 interfaceC9672Sx0, boolean z, float f, InterfaceC0528Hz interfaceC0528Hz) {
        this.f20609c = interfaceC9672Sx0;
        this.f20610d = z;
        this.f20611e = f;
        this.color = interfaceC0528Hz;
    }

    @Override // p000.InterfaceC12271nd1
    /* renamed from: E */
    public final void mo3317E() {
        AbstractC12602pe0.m33334I(this, new C1787b(this, 1));
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        AbstractC12602pe0.m33334I(this, new C1787b(this, 1));
    }
}
