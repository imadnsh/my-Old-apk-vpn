package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.C12400oN0;
import p000.C12890rN0;
import p000.FA2;

/* renamed from: com.ironsource.p9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5235p9 {

    /* renamed from: c */
    private static final a f37015c = new a(null);

    /* renamed from: d */
    @Deprecated
    public static final String f37016d = "pub";

    /* renamed from: e */
    @Deprecated
    public static final String f37017e = "sdk";

    /* renamed from: a */
    private final C5413x0 f37018a;

    /* renamed from: b */
    private LevelPlayImpressionDataListener f37019b;

    /* renamed from: com.ironsource.p9$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C5235p9(C5413x0 c5413x0) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        this.f37018a = c5413x0;
    }

    /* renamed from: a */
    public final LevelPlayImpressionDataListener m23402a() {
        return this.f37019b;
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m23403a(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        m23400a(levelPlayImpressionDataListener, f37016d);
    }

    @InterfaceC3460Jb
    /* renamed from: b */
    public final void m23405b() {
        m23400a((LevelPlayImpressionDataListener) null, "sdk");
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    private final void m23400a(LevelPlayImpressionDataListener levelPlayImpressionDataListener, String str) {
        boolean z = this.f37019b != null;
        this.f37019b = levelPlayImpressionDataListener;
        C3411Gg m19313h = this.f37018a.m24638f().m19313h();
        if (levelPlayImpressionDataListener == null) {
            m19313h.m18462a(str, z);
        } else {
            m19313h.m18466a(z);
        }
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m23404a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        if (this.f37019b == null || c12400oN0.m32970f().length() == 0) {
            return;
        }
        C12890rN0 c12890rN0 = new C12890rN0(c12400oN0.m32981q());
        IronLog ironLog = IronLog.CALLBACK;
        C5413x0 c5413x0 = this.f37018a;
        LevelPlayImpressionDataListener levelPlayImpressionDataListener = this.f37019b;
        ironLog.verbose(C5413x0.m24624a(c5413x0, AbstractC8323vk.m35202m("onImpressionSuccess ", levelPlayImpressionDataListener != null ? levelPlayImpressionDataListener.getClass().getSimpleName() : null), (String) null, 2, (Object) null));
        this.f37018a.m18883b(new FA2(1, this, c12890rN0));
        this.f37018a.m24638f().m19313h().m18465a(c12890rN0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23399a(C5235p9 c5235p9, C12890rN0 c12890rN0) {
        LevelPlayImpressionDataListener levelPlayImpressionDataListener = c5235p9.f37019b;
        if (levelPlayImpressionDataListener != null) {
            levelPlayImpressionDataListener.onImpressionSuccess(c12890rN0);
        }
    }
}
