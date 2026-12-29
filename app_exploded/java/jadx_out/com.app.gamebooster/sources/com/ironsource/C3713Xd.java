package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3473K6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Xd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3713Xd {

    /* renamed from: b */
    public static final a f30191b = new a(null);

    /* renamed from: c */
    public static final String f30192c = "type";

    /* renamed from: d */
    public static final String f30193d = "single";

    /* renamed from: e */
    public static final String f30194e = "onShowSuccess";

    /* renamed from: f */
    public static final String f30195f = "onLoadSuccess";

    /* renamed from: a */
    private final InterfaceC3473K6.c f30196a;

    /* renamed from: com.ironsource.Xd$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3713Xd(JSONObject jSONObject) {
        InterfaceC3473K6.c cVar;
        AbstractC10379bz0.m10865q(jSONObject, C5126m4.a.f35781v);
        String optString = jSONObject.optString("type");
        if (optString != null) {
            int hashCode = optString.hashCode();
            if (hashCode != -1900843810) {
                if (hashCode != -999907609) {
                    if (hashCode == -902265784 && optString.equals(f30193d)) {
                        cVar = InterfaceC3473K6.c.f28831b;
                    }
                } else if (optString.equals(f30194e)) {
                    cVar = InterfaceC3473K6.c.f28832c;
                }
            } else if (optString.equals(f30195f)) {
                cVar = InterfaceC3473K6.c.f28833d;
            }
            this.f30196a = cVar;
        }
        cVar = null;
        this.f30196a = cVar;
    }

    /* renamed from: a */
    public final InterfaceC3473K6.c m20190a() {
        return this.f30196a;
    }
}
