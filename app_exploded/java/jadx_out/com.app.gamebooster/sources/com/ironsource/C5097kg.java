package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.kg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5097kg {

    /* renamed from: a */
    private final String f35416a;

    /* renamed from: b */
    private final String f35417b;

    /* renamed from: c */
    private final boolean f35418c;

    /* renamed from: d */
    private final Boolean f35419d;

    public C5097kg(String str, boolean z, Boolean bool, String str2) {
        this.f35416a = str2;
        this.f35417b = str;
        this.f35418c = z;
        this.f35419d = bool;
    }

    /* renamed from: a */
    public final String m22212a() {
        return this.f35417b;
    }

    /* renamed from: b */
    public final String m22214b() {
        return this.f35416a;
    }

    /* renamed from: c */
    public final boolean m22215c() {
        return AbstractC10379bz0.m10859k(this.f35419d, Boolean.TRUE);
    }

    /* renamed from: a */
    public final boolean m22213a(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(networkSettings, "networkSettings");
        AbstractC10379bz0.m10865q(enumC5137a, "adUnit");
        String str = this.f35417b;
        if (str == null || str.length() == 0) {
            return true;
        }
        C5204ng c5204ng = C5204ng.f36792a;
        return AbstractC10379bz0.m10859k(c5204ng.m23172a(networkSettings), this.f35417b) && c5204ng.m23179a(networkSettings, enumC5137a) == this.f35418c;
    }

    public /* synthetic */ C5097kg(String str, boolean z, Boolean bool, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? Boolean.FALSE : bool, (i & 8) != 0 ? null : str2);
    }
}
