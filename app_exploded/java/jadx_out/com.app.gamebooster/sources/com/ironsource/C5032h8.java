package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13019s81;
import p000.C10319bf0;
import p000.Fy2;
import p000.InterfaceC13254te0;

/* renamed from: com.ironsource.h8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5032h8 implements InterfaceC5447yg {

    /* renamed from: c */
    private static boolean f35162c = false;

    /* renamed from: d */
    public static final String f35163d = "deviceStatus";

    /* renamed from: e */
    public static final String f35164e = "iabTokenAPI";

    /* renamed from: f */
    public static final String f35165f = "dsSharedSignalsAPI";

    /* renamed from: g */
    public static final String f35166g = "deleteFolder";

    /* renamed from: h */
    public static final String f35167h = "deleteFile";

    /* renamed from: i */
    public static final String f35168i = "getCachedFilesMap";

    /* renamed from: j */
    public static final String f35169j = "permissionsAPI";

    /* renamed from: k */
    public static final String f35170k = "deviceDataAPI";

    /* renamed from: l */
    public static final String f35171l = "adViewAPI";

    /* renamed from: o */
    private static final HandlerThreadC5110la f35174o;

    /* renamed from: p */
    private static final HandlerThreadC5110la f35175p;

    /* renamed from: q */
    private static final HandlerThreadC5110la f35176q;

    /* renamed from: a */
    public static final C5032h8 f35160a = new C5032h8();

    /* renamed from: b */
    private static final Handler f35161b = new Handler(Looper.getMainLooper());

    /* renamed from: m */
    private static final Lazy f35172m = AbstractC13019s81.m34078U(new Fy2(5));

    /* renamed from: n */
    private static final Lazy f35173n = AbstractC13019s81.m34078U(new Fy2(6));

    /* renamed from: com.ironsource.h8$a */
    public /* synthetic */ class a extends C10319bf0 implements InterfaceC13254te0 {
        public a(Object obj) {
            super(0, 0, InterfaceC3564P7.class, obj, "shouldRunOnBackgroundThreadDeviceStatus", "shouldRunOnBackgroundThreadDeviceStatus()Z");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((InterfaceC3564P7) this.receiver).mo18096r());
        }
    }

    /* renamed from: com.ironsource.h8$b */
    public /* synthetic */ class b extends C10319bf0 implements InterfaceC13254te0 {
        public b(Object obj) {
            super(0, 0, InterfaceC3564P7.class, obj, "shouldRunOnBackgroundThreadIabToken", "shouldRunOnBackgroundThreadIabToken()Z");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((InterfaceC3564P7) this.receiver).mo18100v());
        }
    }

    /* renamed from: com.ironsource.h8$c */
    public /* synthetic */ class c extends C10319bf0 implements InterfaceC13254te0 {
        public c(Object obj) {
            super(0, 0, InterfaceC3564P7.class, obj, "shouldRunOnBackgroundThreadSharedSignals", "shouldRunOnBackgroundThreadSharedSignals()Z");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((InterfaceC3564P7) this.receiver).mo18098t());
        }
    }

    /* renamed from: com.ironsource.h8$d */
    public /* synthetic */ class d extends C10319bf0 implements InterfaceC13254te0 {
        public d(Object obj) {
            super(0, 0, InterfaceC3564P7.class, obj, "shouldRunOnBackgroundThreadDeleteFolder", "shouldRunOnBackgroundThreadDeleteFolder()Z");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((InterfaceC3564P7) this.receiver).mo18090l());
        }
    }

    /* renamed from: com.ironsource.h8$e */
    public /* synthetic */ class e extends C10319bf0 implements InterfaceC13254te0 {
        public e(Object obj) {
            super(0, 0, InterfaceC3564P7.class, obj, "shouldRunOnBackgroundThreadDeleteFile", "shouldRunOnBackgroundThreadDeleteFile()Z");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((InterfaceC3564P7) this.receiver).mo18097s());
        }
    }

    /* renamed from: com.ironsource.h8$f */
    public /* synthetic */ class f extends C10319bf0 implements InterfaceC13254te0 {
        public f(Object obj) {
            super(0, 0, InterfaceC3564P7.class, obj, "shouldRunOnBackgroundThreadCachedFiles", "shouldRunOnBackgroundThreadCachedFiles()Z");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((InterfaceC3564P7) this.receiver).mo18080b());
        }
    }

    /* renamed from: com.ironsource.h8$g */
    public /* synthetic */ class g extends C10319bf0 implements InterfaceC13254te0 {
        public g(Object obj) {
            super(0, 0, InterfaceC3564P7.class, obj, "shouldRunOnBackgroundThreadPermissions", "shouldRunOnBackgroundThreadPermissions()Z");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((InterfaceC3564P7) this.receiver).mo18074P());
        }
    }

    /* renamed from: com.ironsource.h8$h */
    public /* synthetic */ class h extends C10319bf0 implements InterfaceC13254te0 {
        public h(Object obj) {
            super(0, 0, InterfaceC3564P7.class, obj, "shouldRunOnBackgroundThreadDeviceData", "shouldRunOnBackgroundThreadDeviceData()Z");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((InterfaceC3564P7) this.receiver).mo18073O());
        }
    }

    /* renamed from: com.ironsource.h8$i */
    public /* synthetic */ class i extends C10319bf0 implements InterfaceC13254te0 {
        public i(Object obj) {
            super(0, 0, InterfaceC3564P7.class, obj, "shouldRunOnBackgroundThreadAdView", "shouldRunOnBackgroundThreadAdView()Z");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((InterfaceC3564P7) this.receiver).mo18076R());
        }
    }

    static {
        HandlerThreadC5110la handlerThreadC5110la = new HandlerThreadC5110la("isadplayer-background");
        handlerThreadC5110la.start();
        handlerThreadC5110la.m22258a();
        f35174o = handlerThreadC5110la;
        HandlerThreadC5110la handlerThreadC5110la2 = new HandlerThreadC5110la("isadplayer-publisher-callbacks");
        handlerThreadC5110la2.start();
        handlerThreadC5110la2.m22258a();
        f35175p = handlerThreadC5110la2;
        HandlerThreadC5110la handlerThreadC5110la3 = new HandlerThreadC5110la("isadplayer-release");
        handlerThreadC5110la3.start();
        handlerThreadC5110la3.m22258a();
        f35176q = handlerThreadC5110la3;
    }

    private C5032h8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Map m21883g() {
        InterfaceC3564P7 mo20259h = C4957dc.f34873x.m21537d().mo20259h();
        return AbstractC10949fW0.m29437j0(new Pair(f35163d, new a(mo20259h)), new Pair(f35164e, new b(mo20259h)), new Pair(f35165f, new c(mo20259h)), new Pair("deleteFolder", new d(mo20259h)), new Pair("deleteFile", new e(mo20259h)), new Pair(f35168i, new f(mo20259h)), new Pair(f35169j, new g(mo20259h)), new Pair(f35170k, new h(mo20259h)), new Pair(f35171l, new i(mo20259h)));
    }

    /* renamed from: a */
    public final void m21889a(boolean z) {
        f35162c = z;
    }

    /* renamed from: b */
    public final void m21891b(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        m21877a(this, runnable, 0L, 2, (Object) null);
    }

    /* renamed from: c */
    public final void m21893c(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        m21878b(this, runnable, 0L, 2, null);
    }

    /* renamed from: d */
    public final void m21895d(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        m21880c(this, runnable, 0L, 2, null);
    }

    /* renamed from: e */
    public final ThreadPoolExecutor m21897e() {
        return m21879c();
    }

    /* renamed from: f */
    public final boolean m21899f() {
        return f35162c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final C3391Fe m21876a() {
        return new C3391Fe(0, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: c */
    private final C3391Fe m21879c() {
        return (C3391Fe) f35172m.getValue();
    }

    /* renamed from: d */
    private final Map<String, InterfaceC13254te0> m21881d() {
        return (Map) f35173n.getValue();
    }

    /* renamed from: f */
    private final boolean m21882f(Runnable runnable) {
        return f35162c && m21879c().getQueue().contains(runnable);
    }

    /* renamed from: b */
    public final void m21892b(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "action");
        f35174o.m22260a(runnable, j);
    }

    /* renamed from: e */
    public final void m21898e(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        if (m21882f(runnable)) {
            m21879c().remove(runnable);
        } else {
            f35176q.m22261b(runnable);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m21878b(C5032h8 c5032h8, Runnable runnable, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        c5032h8.m21894c(runnable, j);
    }

    /* renamed from: c */
    public static /* synthetic */ void m21880c(C5032h8 c5032h8, Runnable runnable, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        c5032h8.m21896d(runnable, j);
    }

    @Override // com.ironsource.InterfaceC5447yg
    /* renamed from: a */
    public void mo21886a(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        m21880c(this, runnable, 0L, 2, null);
    }

    /* renamed from: d */
    public final void m21896d(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "action");
        f35161b.postDelayed(runnable, j);
    }

    /* renamed from: a */
    public static /* synthetic */ void m21877a(C5032h8 c5032h8, Runnable runnable, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        c5032h8.m21892b(runnable, j);
    }

    /* renamed from: b */
    public final Looper m21890b() {
        return f35174o.getLooper();
    }

    /* renamed from: c */
    public final void m21894c(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "action");
        f35175p.m22260a(runnable, j);
    }

    @Override // com.ironsource.InterfaceC5447yg
    /* renamed from: a */
    public void mo21887a(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "action");
        if (f35162c) {
            m21879c().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } else {
            f35176q.m22260a(runnable, j);
        }
    }

    /* renamed from: a */
    public final void m21888a(Runnable runnable, String str) {
        AbstractC10379bz0.m10865q(runnable, "action");
        AbstractC10379bz0.m10865q(str, "name");
        InterfaceC13254te0 interfaceC13254te0 = m21881d().get(str);
        if (interfaceC13254te0 != null ? ((Boolean) interfaceC13254te0.invoke()).booleanValue() : false) {
            m21877a(this, runnable, 0L, 2, (Object) null);
        } else {
            runnable.run();
        }
    }
}
