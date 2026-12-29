package com.ironsource;

import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.RunnableC7579l;
import p000.RunnableC8390wn;

/* renamed from: com.ironsource.Bb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3316Bb {

    /* renamed from: d */
    public static final a f28145d = new a(null);

    /* renamed from: e */
    private static C3316Bb f28146e;

    /* renamed from: a */
    private final C3478Kb f28147a;

    /* renamed from: b */
    private final C5141c f28148b;

    /* renamed from: c */
    private final C5036hc f28149c;

    /* renamed from: com.ironsource.Bb$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C3316Bb m17860a() {
            return C3316Bb.f28146e;
        }

        private a() {
        }

        /* renamed from: a */
        public final void m17861a(C3316Bb c3316Bb) {
            AbstractC10379bz0.m10865q(c3316Bb, "testInstance");
            C3316Bb.f28146e = c3316Bb;
        }
    }

    static {
        C3478Kb c3478Kb = new C3478Kb();
        C5141c m22536c = C5141c.m22536c();
        AbstractC10379bz0.m10864p(m22536c, "getInstance(...)");
        f28146e = new C3316Bb(c3478Kb, m22536c, new C5036hc(null, null, null, null, null, 31, null));
    }

    public C3316Bb(C3478Kb c3478Kb, C5141c c5141c, C5036hc c5036hc) {
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        AbstractC10379bz0.m10865q(c5141c, "adapterRepository");
        AbstractC10379bz0.m10865q(c5036hc, "metaDataManager");
        this.f28147a = c3478Kb;
        this.f28148b = c5141c;
        this.f28149c = c5036hc;
    }

    /* renamed from: c */
    public final void m17859c(boolean z) {
        this.f28147a.m18872a(new RunnableC8390wn(this, z, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m17852c(C3316Bb c3316Bb, boolean z) {
        c3316Bb.f28147a.m18886c(z);
        c3316Bb.f28148b.m22559c(z);
    }

    /* renamed from: b */
    public final void m17858b(boolean z) {
        this.f28147a.m18872a(new RunnableC8390wn(this, z, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m17851b(C3316Bb c3316Bb, boolean z) {
        c3316Bb.f28147a.m18885b(z);
        if (c3316Bb.f28147a.m18878a()) {
            c3316Bb.f28147a.m18882b();
            IronLog.API.error("LevelPlayPrivacySettings.setCOPPA() must be called before LevelPlay.init()");
        } else {
            c3316Bb.f28149c.m21930b(z);
        }
    }

    /* renamed from: a */
    public final void m17856a(Map<String, Boolean> map) {
        AbstractC10379bz0.m10865q(map, "networkConsents");
        this.f28147a.m18872a(new RunnableC7579l(18, this, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m17848a(C3316Bb c3316Bb, Map map) {
        c3316Bb.f28147a.m18876a((Map<String, Boolean>) map);
        c3316Bb.f28148b.m22550a((Map<String, Boolean>) map);
    }

    /* renamed from: a */
    public final void m17857a(boolean z) {
        this.f28147a.m18872a(new RunnableC8390wn(this, z, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m17849a(C3316Bb c3316Bb, boolean z) {
        c3316Bb.f28147a.m18877a(z);
        c3316Bb.f28149c.m21929a(z);
    }
}
