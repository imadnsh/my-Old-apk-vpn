package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.sdk.C2782l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.g3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2586g3 extends AbstractC2546c3 implements InterfaceC2821u1 {

    /* renamed from: A */
    private final Bundle f24160A;

    /* renamed from: B */
    private final AtomicReference f24161B;

    /* renamed from: C */
    private final AtomicBoolean f24162C;

    /* renamed from: D */
    private final AtomicBoolean f24163D;

    /* renamed from: E */
    private final AtomicBoolean f24164E;

    /* renamed from: F */
    private boolean f24165F;

    /* renamed from: G */
    private String f24166G;

    /* renamed from: H */
    private boolean f24167H;

    public C2586g3(C2566e3 c2566e3, JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        super(c2566e3, jSONObject, jSONObject2, null, c2782l);
        this.f24160A = new Bundle();
        this.f24163D = new AtomicBoolean();
        this.f24164E = new AtomicBoolean();
        this.f24161B = new AtomicReference();
        this.f24162C = new AtomicBoolean();
    }

    /* renamed from: n0 */
    private long m12342n0() {
        long m13556a = m13556a("ad_expiration_ms", -1L);
        return m13556a < 0 ? m13566b("ad_expiration_ms", ((Long) this.f25163a.m14652a(AbstractC2833v3.f26191d8)).longValue()) : m13556a;
    }

    /* renamed from: A0 */
    public boolean m12343A0() {
        return this.f24162C.get();
    }

    /* renamed from: B0 */
    public boolean m12344B0() {
        if (m13557a("schedule_ad_hidden_on_ad_dismiss", Boolean.FALSE).booleanValue()) {
            return true;
        }
        return m13567b("schedule_ad_hidden_on_ad_dismiss", (Boolean) this.f25163a.m14652a(AbstractC2833v3.f26197j8)).booleanValue();
    }

    /* renamed from: C0 */
    public boolean m12345C0() {
        if (m13557a("schedule_ad_hidden_on_single_task_app_relaunch", Boolean.FALSE).booleanValue()) {
            return true;
        }
        return m13567b("schedule_ad_hidden_on_single_task_app_relaunch", (Boolean) this.f25163a.m14652a(AbstractC2833v3.f26198k8)).booleanValue();
    }

    /* renamed from: D0 */
    public boolean m12346D0() {
        return m13557a("suaaode", (Boolean) this.f25163a.m14652a(AbstractC2833v3.f26176P8)).booleanValue();
    }

    /* renamed from: E0 */
    public boolean m12347E0() {
        return m13557a("susaode", (Boolean) this.f25163a.m14652a(AbstractC2833v3.f26184W7)).booleanValue();
    }

    /* renamed from: a */
    public void m12349a(boolean z) {
        this.f24167H = z;
    }

    @Override // com.applovin.impl.InterfaceC2821u1
    public long getTimeToLiveMillis() {
        return m12342n0() - (SystemClock.elapsedRealtime() - m11927L());
    }

    /* renamed from: j */
    public void m12350j(String str) {
        this.f24166G = str;
    }

    /* renamed from: m0 */
    public void m12351m0() {
        this.f24162C.set(true);
    }

    /* renamed from: o0 */
    public long m12352o0() {
        return m13556a("ahdm", ((Long) this.f25163a.m14652a(AbstractC2833v3.f26185X7)).longValue());
    }

    /* renamed from: p0 */
    public long m12353p0() {
        long m13556a = m13556a("ad_hidden_on_ad_dismiss_callback_delay_ms", -1L);
        return m13556a >= 0 ? m13556a : m13566b("ad_hidden_on_ad_dismiss_callback_delay_ms", ((Long) this.f25163a.m14652a(AbstractC2833v3.f26199l8)).longValue());
    }

    /* renamed from: q0 */
    public long m12354q0() {
        long m13556a = m13556a("ad_hidden_timeout_ms", -1L);
        return m13556a >= 0 ? m13556a : m13566b("ad_hidden_timeout_ms", ((Long) this.f25163a.m14652a(AbstractC2833v3.f26196i8)).longValue());
    }

    /* renamed from: r0 */
    public C2814t4 m12355r0() {
        return (C2814t4) this.f24161B.getAndSet(null);
    }

    /* renamed from: s0 */
    public long m12356s0() {
        if (m11927L() > 0) {
            return SystemClock.elapsedRealtime() - m11927L();
        }
        return -1L;
    }

    @Override // com.applovin.impl.InterfaceC2821u1
    public void setExpired() {
        this.f24165F = true;
    }

    /* renamed from: t0 */
    public Bundle m12357t0() {
        return this.f24160A;
    }

    /* renamed from: u0 */
    public long m12358u0() {
        long m13556a = m13556a("fullscreen_display_delay_ms", -1L);
        return m13556a >= 0 ? m13556a : ((Long) this.f25163a.m14652a(AbstractC2833v3.f26183V7)).longValue();
    }

    /* renamed from: v0 */
    public String m12359v0() {
        return m13569b("mcode", "");
    }

    /* renamed from: w0 */
    public AtomicBoolean m12360w0() {
        return this.f24163D;
    }

    /* renamed from: x0 */
    public String m12361x0() {
        return this.f24166G;
    }

    /* renamed from: y0 */
    public AtomicBoolean m12362y0() {
        return this.f24164E;
    }

    /* renamed from: z0 */
    public boolean m12363z0() {
        return this.f24167H;
    }

    @Override // com.applovin.impl.AbstractC2546c3
    /* renamed from: a */
    public AbstractC2546c3 mo11941a(C2683h c2683h) {
        return new C2586g3(this, c2683h);
    }

    @Override // com.applovin.impl.AbstractC2546c3
    /* renamed from: a */
    public void mo11943a(Bundle bundle) {
        Bundle bundle2;
        super.mo11943a(bundle);
        if (bundle == null || (bundle2 = bundle.getBundle("applovin_ad_view_info")) == null) {
            return;
        }
        this.f24160A.putBundle("applovin_ad_view_info", bundle2);
    }

    /* renamed from: a */
    public void m12348a(C2814t4 c2814t4) {
        this.f24161B.set(c2814t4);
    }

    private C2586g3(C2586g3 c2586g3, C2683h c2683h) {
        super(c2586g3.m11931Q(), c2586g3.m13561a(), c2586g3.m13583g(), c2683h, c2586g3.f25163a);
        this.f24160A = new Bundle();
        this.f24163D = new AtomicBoolean();
        this.f24164E = new AtomicBoolean();
        this.f24161B = c2586g3.f24161B;
        this.f24162C = c2586g3.f24162C;
        this.f24167H = c2586g3.f24167H;
    }
}
