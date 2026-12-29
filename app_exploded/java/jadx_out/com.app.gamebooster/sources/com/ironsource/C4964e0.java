package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.e0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4964e0 implements InterfaceC4986f0 {

    /* renamed from: b */
    public static final a f34909b = new a(null);

    /* renamed from: c */
    private static final String f34910c = "ext_";

    /* renamed from: a */
    private final Map<String, String> f34911a = new HashMap();

    /* renamed from: com.ironsource.e0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // com.ironsource.InterfaceC4986f0
    /* renamed from: a */
    public void mo21560a(HashMap<String, String> hashMap) {
        AbstractC10379bz0.m10865q(hashMap, "params");
        this.f34911a.putAll(hashMap);
    }

    @Override // com.ironsource.InterfaceC4986f0
    /* renamed from: b */
    public void mo21561b(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        this.f34911a.put("ext_".concat(str), str2);
    }

    @Override // com.ironsource.InterfaceC4986f0
    public Map<String, String> get() {
        return this.f34911a;
    }

    @Override // com.ironsource.InterfaceC4986f0
    /* renamed from: a */
    public void mo21559a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        this.f34911a.put(str, str2);
    }
}
