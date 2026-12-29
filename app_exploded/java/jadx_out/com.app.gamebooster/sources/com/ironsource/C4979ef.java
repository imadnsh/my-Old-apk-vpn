package com.ironsource;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.ef */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4979ef implements InterfaceC4960df {

    /* renamed from: a */
    private final InterfaceC3763a9 f34982a;

    /* renamed from: com.ironsource.ef$a */
    public static final class a {

        /* renamed from: a */
        public static final a f34983a = new a();

        /* renamed from: b */
        public static final String f34984b = "sessionNumber";

        /* renamed from: c */
        public static final String f34985c = "firstSessionTimestamp";

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4979ef() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.InterfaceC5001ff
    /* renamed from: a */
    public void mo21646a(Context context, int i) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f34982a.mo20441a(context, a.f34984b, i);
    }

    @Override // com.ironsource.InterfaceC5001ff
    /* renamed from: b */
    public int mo21647b(Context context, int i) {
        AbstractC10379bz0.m10865q(context, "context");
        return this.f34982a.mo20443b(context, a.f34984b, i);
    }

    public C4979ef(InterfaceC3763a9 interfaceC3763a9) {
        AbstractC10379bz0.m10865q(interfaceC3763a9, "sdkSharedPref");
        this.f34982a = interfaceC3763a9;
    }

    @Override // com.ironsource.InterfaceC3481Ke
    /* renamed from: a */
    public long mo18893a(Context context, long j) {
        AbstractC10379bz0.m10865q(context, "context");
        return this.f34982a.mo20444b(context, "firstSessionTimestamp", j);
    }

    @Override // com.ironsource.InterfaceC3481Ke
    /* renamed from: b */
    public void mo18894b(Context context, long j) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f34982a.mo20442a(context, "firstSessionTimestamp", j);
    }

    public /* synthetic */ C4979ef(InterfaceC3763a9 interfaceC3763a9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C5020gf() : interfaceC3763a9);
    }
}
