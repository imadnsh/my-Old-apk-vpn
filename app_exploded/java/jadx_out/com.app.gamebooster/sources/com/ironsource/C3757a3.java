package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.a3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C3757a3 extends C5005g0 {

    /* renamed from: g */
    private final LevelPlayAdSize f30391g;

    /* renamed from: h */
    private final Boolean f30392h;

    /* renamed from: i */
    private final Long f30393i;

    public /* synthetic */ C3757a3(UUID uuid, String str, C3336Cd c3336Cd, LevelPlayAdSize levelPlayAdSize, Boolean bool, Long l, C5097kg c5097kg, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, str, (i & 4) != 0 ? null : c3336Cd, (i & 8) != 0 ? LevelPlayAdSize.BANNER : levelPlayAdSize, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : c5097kg, (i & 128) != 0 ? null : d);
    }

    /* renamed from: i */
    public final LevelPlayAdSize m20407i() {
        return this.f30391g;
    }

    /* renamed from: j */
    public final Boolean m20408j() {
        return this.f30392h;
    }

    /* renamed from: k */
    public final Long m20409k() {
        return this.f30393i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3757a3(UUID uuid, String str, C3336Cd c3336Cd, LevelPlayAdSize levelPlayAdSize, Boolean bool, Long l, C5097kg c5097kg, Double d) {
        super(IronSource.EnumC5137a.BANNER, uuid, str, c3336Cd, c5097kg, d);
        AbstractC10379bz0.m10865q(uuid, "adId");
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(levelPlayAdSize, C5126m4.i.f35945R);
        this.f30391g = levelPlayAdSize;
        this.f30392h = bool;
        this.f30393i = l;
    }

    public C3757a3() {
        this(C3492L7.f28882a.m18945a(), "", null, null, null, null, null, null, TelnetCommand.WONT, null);
    }
}
