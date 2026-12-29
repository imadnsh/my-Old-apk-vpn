package com.adapty.p007ui.internal.p008ui.element;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC10548d02;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B4\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u000f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;", "", "Ld02;", "Lzz;", C5126m4.i.f35949V, "", "blurRadius", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "offset", "<init>", "(Ld02;Ld02;Ld02;)V", "Ld02;", "getColor", "()Ld02;", "getBlurRadius", "getOffset", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class InnerShadowProvider {
    private final InterfaceC10548d02 blurRadius;
    private final InterfaceC10548d02 color;
    private final InterfaceC10548d02 offset;

    public InnerShadowProvider(InterfaceC10548d02 interfaceC10548d02, InterfaceC10548d02 interfaceC10548d022, InterfaceC10548d02 interfaceC10548d023) {
        AbstractC10379bz0.m10865q(interfaceC10548d02, C5126m4.i.f35949V);
        AbstractC10379bz0.m10865q(interfaceC10548d022, "blurRadius");
        AbstractC10379bz0.m10865q(interfaceC10548d023, "offset");
        this.color = interfaceC10548d02;
        this.blurRadius = interfaceC10548d022;
        this.offset = interfaceC10548d023;
    }

    public final InterfaceC10548d02 getBlurRadius() {
        return this.blurRadius;
    }

    public final InterfaceC10548d02 getColor() {
        return this.color;
    }

    public final InterfaceC10548d02 getOffset() {
        return this.offset;
    }
}
