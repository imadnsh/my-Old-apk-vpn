package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.InterfaceC10548d02;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/OffsetProvider;", "", "Ld02;", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "offset", "", "active", "<init>", "(Ld02;Z)V", "Ld02;", "getOffset", "()Ld02;", "Z", "getActive", "()Z", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OffsetProvider {
    private final boolean active;
    private final InterfaceC10548d02 offset;

    public OffsetProvider(InterfaceC10548d02 interfaceC10548d02, boolean z) {
        AbstractC10379bz0.m10865q(interfaceC10548d02, "offset");
        this.offset = interfaceC10548d02;
        this.active = z;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final InterfaceC10548d02 getOffset() {
        return this.offset;
    }

    public /* synthetic */ OffsetProvider(InterfaceC10548d02 interfaceC10548d02, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC10548d02, (i & 2) != 0 ? true : z);
    }
}
