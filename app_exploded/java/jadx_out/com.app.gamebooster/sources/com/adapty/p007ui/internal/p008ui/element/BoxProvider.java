package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC10548d02;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B&\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BoxProvider;", "", "Ld02;", "LGV;", "width", "height", "<init>", "(Ld02;Ld02;)V", "Ld02;", "getWidth", "()Ld02;", "getHeight", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BoxProvider {
    private final InterfaceC10548d02 height;
    private final InterfaceC10548d02 width;

    public BoxProvider(InterfaceC10548d02 interfaceC10548d02, InterfaceC10548d02 interfaceC10548d022) {
        AbstractC10379bz0.m10865q(interfaceC10548d02, "width");
        AbstractC10379bz0.m10865q(interfaceC10548d022, "height");
        this.width = interfaceC10548d02;
        this.height = interfaceC10548d022;
    }

    public final InterfaceC10548d02 getHeight() {
        return this.height;
    }

    public final InterfaceC10548d02 getWidth() {
        return this.width;
    }
}
