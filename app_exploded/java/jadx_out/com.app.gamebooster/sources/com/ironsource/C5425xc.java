package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.xc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5425xc extends C5005g0 {
    public /* synthetic */ C5425xc(UUID uuid, String str, C3336Cd c3336Cd, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, str, (i & 4) != 0 ? null : c3336Cd);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5425xc(UUID uuid, String str, C3336Cd c3336Cd) {
        super(IronSource.EnumC5137a.NATIVE_AD, uuid, str, c3336Cd, null, null, 48, null);
        AbstractC10379bz0.m10865q(uuid, "adId");
        AbstractC10379bz0.m10865q(str, "adUnitId");
    }

    public C5425xc() {
        this(C3492L7.f28882a.m18945a(), "", null, 4, null);
    }
}
