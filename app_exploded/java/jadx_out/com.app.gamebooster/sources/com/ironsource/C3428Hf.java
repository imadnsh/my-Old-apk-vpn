package com.ironsource;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Hf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3428Hf implements InterfaceC3578Q3 {

    /* renamed from: d */
    public static final a f28591d = new a(null);

    /* renamed from: e */
    public static final int f28592e = -1;

    /* renamed from: f */
    public static final long f28593f = -1;

    /* renamed from: a */
    private final Context f28594a;

    /* renamed from: b */
    private final String f28595b;

    /* renamed from: c */
    private final InterfaceC3763a9 f28596c;

    /* renamed from: com.ironsource.Hf$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3428Hf(Context context, String str, InterfaceC3763a9 interfaceC3763a9) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "baseName");
        AbstractC10379bz0.m10865q(interfaceC3763a9, "sdkSharedPref");
        this.f28594a = context;
        this.f28595b = str;
        this.f28596c = interfaceC3763a9;
    }

    @Override // com.ironsource.InterfaceC3578Q3
    /* renamed from: a */
    public void mo18546a(String str, int i) {
        AbstractC10379bz0.m10865q(str, "identifier");
        this.f28596c.mo20441a(this.f28594a, new C3464Jf(str, AbstractC0804Lz.m4593j(this.f28595b, ".show_count_show_counter")).m18728a(), i);
    }

    @Override // com.ironsource.InterfaceC3578Q3
    /* renamed from: b */
    public Long mo18548b(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        return m18544a(Long.valueOf(this.f28596c.mo20444b(this.f28594a, new C3464Jf(str, AbstractC0804Lz.m4593j(this.f28595b, ".pacing_last_show_time")).m18728a(), -1L)));
    }

    @Override // com.ironsource.InterfaceC3578Q3
    /* renamed from: c */
    public Integer mo18550c(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        return m18543a(Integer.valueOf(this.f28596c.mo20443b(this.f28594a, new C3464Jf(str, AbstractC0804Lz.m4593j(this.f28595b, ".show_count_show_counter")).m18728a(), -1)));
    }

    public /* synthetic */ C3428Hf(Context context, String str, InterfaceC3763a9 interfaceC3763a9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? new C5020gf() : interfaceC3763a9);
    }

    @Override // com.ironsource.InterfaceC3578Q3
    /* renamed from: a */
    public void mo18547a(String str, long j) {
        AbstractC10379bz0.m10865q(str, "identifier");
        this.f28596c.mo20442a(this.f28594a, new C3464Jf(str, AbstractC0804Lz.m4593j(this.f28595b, ".pacing_last_show_time")).m18728a(), j);
    }

    @Override // com.ironsource.InterfaceC3578Q3
    /* renamed from: b */
    public void mo18549b(String str, long j) {
        AbstractC10379bz0.m10865q(str, "identifier");
        this.f28596c.mo20442a(this.f28594a, new C3464Jf(str, AbstractC0804Lz.m4593j(this.f28595b, ".show_count_threshold")).m18728a(), j);
    }

    @Override // com.ironsource.InterfaceC3578Q3
    /* renamed from: a */
    public Long mo18545a(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        return m18544a(Long.valueOf(this.f28596c.mo20444b(this.f28594a, new C3464Jf(str, AbstractC0804Lz.m4593j(this.f28595b, ".show_count_threshold")).m18728a(), -1L)));
    }

    /* renamed from: a */
    private final Long m18544a(Long l) {
        if (l != null && l.longValue() == -1) {
            return null;
        }
        return l;
    }

    /* renamed from: a */
    private final Integer m18543a(Integer num) {
        if (num != null && num.intValue() == -1) {
            return null;
        }
        return num;
    }
}
