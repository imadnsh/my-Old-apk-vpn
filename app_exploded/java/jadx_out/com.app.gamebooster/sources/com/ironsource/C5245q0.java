package com.ironsource;

import android.content.Context;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3363E4;
import com.ironsource.InterfaceC5438y7;
import com.ironsource.lifecycle.C5120b;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.q0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5245q0 implements InterfaceC5438y7, InterfaceC5438y7.a {

    /* renamed from: l */
    private static final a f37042l = new a(null);

    /* renamed from: m */
    @Deprecated
    public static final long f37043m = 1000;

    /* renamed from: a */
    private final InterfaceC5283s0 f37044a;

    /* renamed from: b */
    private final InterfaceC3363E4 f37045b;

    /* renamed from: c */
    private final C5122m0 f37046c;

    /* renamed from: d */
    private final InterfaceC3363E4 f37047d;

    /* renamed from: e */
    private final C5120b f37048e;

    /* renamed from: f */
    private final C3478Kb f37049f;

    /* renamed from: g */
    private Context f37050g;

    /* renamed from: h */
    private C5226p0 f37051h;

    /* renamed from: i */
    private boolean f37052i;

    /* renamed from: j */
    private Long f37053j;

    /* renamed from: k */
    private boolean f37054k;

    /* renamed from: com.ironsource.q0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C5245q0() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* renamed from: f */
    private final long m23421f() {
        Long l = this.f37053j;
        if (l == null) {
            return this.f37051h.m23379m();
        }
        return (this.f37047d.mo18200a() - l.longValue()) + this.f37051h.m23379m();
    }

    /* renamed from: g */
    private final void m23422g() {
        this.f37051h = C5226p0.m23365a(this.f37051h, null, 0L, m23421f(), null, null, null, null, null, null, 507, null);
        this.f37053j = null;
    }

    /* renamed from: h */
    private final void m23423h() {
        Context context = this.f37050g;
        if (context == null) {
            IronLog.INTERNAL.verbose("Ad signals service has no context, state not saved");
            return;
        }
        try {
            this.f37044a.mo23604a(context, this.f37051h);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: i */
    private final void m23424i() {
        this.f37053j = Long.valueOf(this.f37047d.mo18200a());
    }

    /* renamed from: j */
    private final void m23425j() {
        if (this.f37048e.m22383f()) {
            m23424i();
        } else {
            IronLog.INTERNAL.verbose("Ad signals play time not started, app is not in foreground");
        }
    }

    @Override // com.ironsource.InterfaceC5438y7.a
    /* renamed from: a */
    public void mo23427a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        if (this.f37054k) {
            IronLog.INTERNAL.verbose("Ad signals service already started");
            return;
        }
        this.f37050g = context;
        this.f37051h = m23420b(context);
        this.f37048e.m22376a(new C5188n0(this, this.f37049f));
        m23425j();
        this.f37054k = true;
    }

    @Override // com.ironsource.InterfaceC5438y7
    /* renamed from: b */
    public C5264r0 mo23429b() {
        long floorDiv = Math.floorDiv(this.f37045b.mo18200a(), 1000L);
        Long m23377k = this.f37051h.m23377k();
        long m23383q = this.f37051h.m23383q();
        long m23421f = m23421f() / 1000;
        boolean z = this.f37052i;
        Long m23376j = this.f37051h.m23376j();
        Long m23384r = this.f37051h.m23384r();
        Long m23378l = this.f37051h.m23378l();
        Long valueOf = m23378l != null ? Long.valueOf(m23378l.longValue() / 1000) : null;
        Long m23380n = this.f37051h.m23380n();
        Long m23382p = this.f37051h.m23382p();
        Long m23381o = this.f37051h.m23381o();
        return new C5264r0(floorDiv, m23377k, m23383q, m23421f, z, m23376j, m23384r, valueOf, m23380n, m23382p, m23381o != null ? Long.valueOf(m23381o.longValue() / 1000) : null, null, 2048, null);
    }

    @Override // com.ironsource.InterfaceC5438y7.a
    /* renamed from: c */
    public void mo23430c() {
        if (!this.f37054k) {
            IronLog.INTERNAL.verbose("Ad signals service not started, impression end not recorded");
        } else if (this.f37052i) {
            this.f37052i = false;
            m23425j();
        } else {
            IronLog.INTERNAL.verbose("Ad signals impression ended while no ad is showing");
            this.f37046c.m22386a();
        }
    }

    @Override // com.ironsource.InterfaceC5438y7.a
    /* renamed from: d */
    public void mo23431d() {
        if (!this.f37054k) {
            IronLog.INTERNAL.verbose("Ad signals service not started, app foreground ignored");
            return;
        }
        if (this.f37052i) {
            IronLog.INTERNAL.verbose("Ad signals play time not started, an ad is showing");
        } else if (this.f37053j != null) {
            IronLog.INTERNAL.verbose("Ad signals play time already counting");
        } else {
            m23424i();
        }
    }

    @Override // com.ironsource.InterfaceC5438y7.a
    /* renamed from: e */
    public void mo23432e() {
        if (!this.f37054k) {
            IronLog.INTERNAL.verbose("Ad signals service not started, app background ignored");
        } else if (this.f37053j == null) {
            IronLog.INTERNAL.verbose("Ad signals play time not counting, nothing to save");
        } else {
            m23422g();
            m23423h();
        }
    }

    public C5245q0(InterfaceC5283s0 interfaceC5283s0, InterfaceC3363E4 interfaceC3363E4, C5122m0 c5122m0, InterfaceC3363E4 interfaceC3363E42, C5120b c5120b, C3478Kb c3478Kb) {
        AbstractC10379bz0.m10865q(interfaceC5283s0, C5126m4.a.f35770k);
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        AbstractC10379bz0.m10865q(c5122m0, "eventReporter");
        AbstractC10379bz0.m10865q(interfaceC3363E42, "elapsedTimeProvider");
        AbstractC10379bz0.m10865q(c5120b, "lifecycleManager");
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        this.f37044a = interfaceC5283s0;
        this.f37045b = interfaceC3363E4;
        this.f37046c = c5122m0;
        this.f37047d = interfaceC3363E42;
        this.f37048e = c5120b;
        this.f37049f = c3478Kb;
        this.f37051h = new C5226p0(null, 0L, 0L, null, null, null, null, null, null, 511, null);
    }

    @Override // com.ironsource.InterfaceC5438y7.a
    /* renamed from: a */
    public void mo23428a(C5264r0 c5264r0) {
        AbstractC10379bz0.m10865q(c5264r0, "snapshot");
        if (!this.f37054k) {
            IronLog.INTERNAL.verbose("Ad signals service not started, auction request not counted");
        } else {
            this.f37051h = C5226p0.m23365a(this.f37051h, Long.valueOf(c5264r0.m23516p()), 1 + this.f37051h.m23383q(), 0L, null, null, null, null, null, null, IronSourceError.ERROR_CODE_INIT_FAILED, null);
            m23423h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C5245q0(InterfaceC5283s0 interfaceC5283s0, InterfaceC3363E4 interfaceC3363E4, C5122m0 c5122m0, InterfaceC3363E4 interfaceC3363E42, C5120b c5120b, C3478Kb c3478Kb, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C5337t0() : interfaceC5283s0, (i & 2) != 0 ? new InterfaceC3363E4.a() : interfaceC3363E4, (i & 4) != 0 ? new C5122m0(null, 1, 0 == true ? 1 : 0) : c5122m0, (i & 8) != 0 ? new InterfaceC3363E4.b() : interfaceC3363E42, (i & 16) != 0 ? C5120b.m22366d() : c5120b, (i & 32) != 0 ? new C3478Kb() : c3478Kb);
    }

    @Override // com.ironsource.InterfaceC5438y7.a
    /* renamed from: a */
    public void mo23426a() {
        if (!this.f37054k) {
            IronLog.INTERNAL.verbose("Ad signals service not started, impression start not recorded");
            return;
        }
        if (this.f37052i) {
            IronLog.INTERNAL.verbose("Ad signals impression started while an ad is showing");
            this.f37046c.m22387b();
        }
        C5226p0 c5226p0 = this.f37051h;
        this.f37051h = C5226p0.m23365a(c5226p0, null, 0L, 0L, Long.valueOf(Math.floorDiv(this.f37045b.mo18200a(), 1000L)), Long.valueOf(this.f37051h.m23383q()), Long.valueOf(m23421f()), c5226p0.m23376j(), this.f37051h.m23384r(), this.f37051h.m23378l(), 7, null);
        m23422g();
        this.f37052i = true;
        m23423h();
    }

    /* renamed from: b */
    private final C5226p0 m23420b(Context context) {
        try {
            return this.f37044a.mo23603a(context);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return new C5226p0(null, 0L, 0L, null, null, null, null, null, null, 511, null);
        }
    }
}
