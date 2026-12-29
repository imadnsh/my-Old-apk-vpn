package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import com.ironsource.C3306B1;
import com.ironsource.C3319Be;
import com.ironsource.C3327C4;
import com.ironsource.C3385F8;
import com.ironsource.C3403G8;
import com.ironsource.C3421H8;
import com.ironsource.C3461Jc;
import com.ironsource.C3489L4;
import com.ironsource.C3502M;
import com.ironsource.C3507M4;
import com.ironsource.C3511M8;
import com.ironsource.C3529N8;
import com.ironsource.C3597R5;
import com.ironsource.C3758a4;
import com.ironsource.C4957dc;
import com.ironsource.C5017gc;
import com.ironsource.C5032h8;
import com.ironsource.C5048i5;
import com.ironsource.C5055ic;
import com.ironsource.C5067j5;
import com.ironsource.C5126m4;
import com.ironsource.C5128m6;
import com.ironsource.C5230p4;
import com.ironsource.C5354th;
import com.ironsource.C5361u5;
import com.ironsource.EnumC5195n7;
import com.ironsource.HandlerC5106l6;
import com.ironsource.InterfaceC3417H4;
import com.ironsource.InterfaceC3435I4;
import com.ironsource.InterfaceC3453J4;
import com.ironsource.InterfaceC5107l7;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.controller.C5311e;
import com.ironsource.sdk.controller.InterfaceC5312f;
import com.ironsource.sdk.controller.InterfaceC5318l;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p000.CA2;
import p000.Hy2;

/* renamed from: com.ironsource.sdk.controller.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5311e implements InterfaceC5309c, InterfaceC5318l {

    /* renamed from: b */
    private InterfaceC5318l f37401b;

    /* renamed from: d */
    private CountDownTimer f37403d;

    /* renamed from: g */
    private final C5032h8 f37406g;

    /* renamed from: h */
    private final C5354th f37407h;

    /* renamed from: k */
    private final C3461Jc f37410k;

    /* renamed from: a */
    private final String f37400a = "e";

    /* renamed from: c */
    private C3385F8.b f37402c = C3385F8.b.None;

    /* renamed from: e */
    private final C3758a4 f37404e = new C3758a4("NativeCommandExecutor");

    /* renamed from: f */
    private final C3758a4 f37405f = new C3758a4("ControllerCommandsExecutor");

    /* renamed from: i */
    private final Map<String, InterfaceC5318l.a> f37408i = new HashMap();

    /* renamed from: j */
    private final Map<String, InterfaceC5318l.b> f37409j = new HashMap();

    /* renamed from: com.ironsource.sdk.controller.e$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f37411a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC3435I4 f37412b;

        public a(JSONObject jSONObject, InterfaceC3435I4 interfaceC3435I4) {
            this.f37411a = jSONObject;
            this.f37412b = interfaceC3435I4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23840a(this.f37411a, this.f37412b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C5048i5 f37414a;

        /* renamed from: b */
        final /* synthetic */ Map f37415b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC3435I4 f37416c;

        public b(C5048i5 c5048i5, Map map, InterfaceC3435I4 interfaceC3435I4) {
            this.f37414a = c5048i5;
            this.f37415b = map;
            this.f37416c = interfaceC3435I4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23830a(this.f37414a, this.f37415b, this.f37416c);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37418a;

        /* renamed from: b */
        final /* synthetic */ String f37419b;

        /* renamed from: c */
        final /* synthetic */ C5048i5 f37420c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC3417H4 f37421d;

        public c(String str, String str2, C5048i5 c5048i5, InterfaceC3417H4 interfaceC3417H4) {
            this.f37418a = str;
            this.f37419b = str2;
            this.f37420c = c5048i5;
            this.f37421d = interfaceC3417H4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23835a(this.f37418a, this.f37419b, this.f37420c, this.f37421d);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f37423a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC3417H4 f37424b;

        public d(JSONObject jSONObject, InterfaceC3417H4 interfaceC3417H4) {
            this.f37423a = jSONObject;
            this.f37424b = interfaceC3417H4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23839a(this.f37423a, this.f37424b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C5048i5 f37426a;

        public e(C5048i5 c5048i5) {
            this.f37426a = c5048i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23828a(this.f37426a);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C5048i5 f37428a;

        public f(C5048i5 c5048i5) {
            this.f37428a = c5048i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23845b(this.f37428a);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C5048i5 f37430a;

        /* renamed from: b */
        final /* synthetic */ Map f37431b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC3417H4 f37432c;

        public g(C5048i5 c5048i5, Map map, InterfaceC3417H4 interfaceC3417H4) {
            this.f37430a = c5048i5;
            this.f37431b = map;
            this.f37432c = interfaceC3417H4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23829a(this.f37430a, this.f37431b, this.f37432c);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$h */
    public class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC5318l.a f37434a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC5312f.c f37435b;

        public h(InterfaceC5318l.a aVar, InterfaceC5312f.c cVar) {
            this.f37434a = aVar;
            this.f37435b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5311e c5311e = C5311e.this;
            if (c5311e.f37401b != null) {
                if (this.f37434a != null) {
                    c5311e.f37408i.put(this.f37435b.m23869f(), this.f37434a);
                }
                C5311e.this.f37401b.mo23831a(this.f37435b, this.f37434a);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$i */
    public class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f37437a;

        public i(JSONObject jSONObject) {
            this.f37437a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23847b(this.f37437a);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$j */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23825a();
                C5311e.this.f37401b = null;
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$k */
    public class k extends CountDownTimer {
        public k(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.m24169i(C5311e.this.f37400a, "Global Controller Timer Finish");
            C5311e.this.m23812d(C5126m4.c.f35803k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$l */
    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5311e.this.mo23775d();
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$m */
    public class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37442a;

        /* renamed from: b */
        final /* synthetic */ String f37443b;

        public m(String str, String str2) {
            this.f37442a = str;
            this.f37443b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C5311e c5311e = C5311e.this;
                c5311e.f37401b = c5311e.m23806b(c5311e.f37407h.m24318b(), C5311e.this.f37407h.m24320d(), C5311e.this.f37407h.m24322f(), C5311e.this.f37407h.m24321e(), C5311e.this.f37407h.m24323g(), C5311e.this.f37407h.m24319c(), this.f37442a, this.f37443b);
                C5311e.this.f37401b.mo23843b();
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                C5311e.this.m23812d(Log.getStackTraceString(th));
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$n */
    public class n extends CountDownTimer {
        public n(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.m24169i(C5311e.this.f37400a, "Recovered Controller | Global Controller Timer Finish");
            C5311e.this.m23812d(C5126m4.c.f35803k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$o */
    public class o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37446a;

        /* renamed from: b */
        final /* synthetic */ String f37447b;

        /* renamed from: c */
        final /* synthetic */ C5048i5 f37448c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC3453J4 f37449d;

        public o(String str, String str2, C5048i5 c5048i5, InterfaceC3453J4 interfaceC3453J4) {
            this.f37446a = str;
            this.f37447b = str2;
            this.f37448c = c5048i5;
            this.f37449d = interfaceC3453J4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23837a(this.f37446a, this.f37447b, this.f37448c, this.f37449d);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$p */
    public class p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f37451a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC3453J4 f37452b;

        public p(JSONObject jSONObject, InterfaceC3453J4 interfaceC3453J4) {
            this.f37451a = jSONObject;
            this.f37452b = interfaceC3453J4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23841a(this.f37451a, this.f37452b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$q */
    public class q implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37454a;

        /* renamed from: b */
        final /* synthetic */ String f37455b;

        /* renamed from: c */
        final /* synthetic */ C5048i5 f37456c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC3435I4 f37457d;

        public q(String str, String str2, C5048i5 c5048i5, InterfaceC3435I4 interfaceC3435I4) {
            this.f37454a = str;
            this.f37455b = str2;
            this.f37456c = c5048i5;
            this.f37457d = interfaceC3435I4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23836a(this.f37454a, this.f37455b, this.f37456c, this.f37457d);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$r */
    public class r implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37459a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC3435I4 f37460b;

        public r(String str, InterfaceC3435I4 interfaceC3435I4) {
            this.f37459a = str;
            this.f37460b = interfaceC3435I4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23833a(this.f37459a, this.f37460b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$s */
    public class s implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C5048i5 f37462a;

        /* renamed from: b */
        final /* synthetic */ Map f37463b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC3435I4 f37464c;

        public s(C5048i5 c5048i5, Map map, InterfaceC3435I4 interfaceC3435I4) {
            this.f37462a = c5048i5;
            this.f37463b = map;
            this.f37464c = interfaceC3435I4;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3511M8.m19033a(C3319Be.f28166j, new C3421H8().m18526a(C3597R5.f29700v, this.f37462a.m22011f()).m18526a("producttype", C3529N8.m19176a(this.f37462a, C3385F8.e.Interstitial)).m18526a(C3597R5.f29702x, Boolean.valueOf(C3529N8.m19180a(this.f37462a))).m18526a(C3597R5.f29665I, Long.valueOf(C3502M.f28907a.m18979b(this.f37462a.m22013h()))).m18527a());
            InterfaceC5318l interfaceC5318l = C5311e.this.f37401b;
            if (interfaceC5318l != null) {
                interfaceC5318l.mo23846b(this.f37462a, this.f37463b, this.f37464c);
            }
        }
    }

    public C5311e(Context context, C5230p4 c5230p4, C5067j5 c5067j5, C5032h8 c5032h8, int i2, JSONObject jSONObject, String str, String str2, C3461Jc c3461Jc) {
        this.f37410k = c3461Jc;
        this.f37406g = c5032h8;
        String networkStorageDir = IronSourceStorageUtils.getNetworkStorageDir(context);
        C5361u5 m24346a = C5361u5.m24346a(networkStorageDir, c5032h8, jSONObject);
        this.f37407h = new C5354th(context, c5230p4, c5067j5, i2, m24346a, networkStorageDir);
        m23800a(context, c5230p4, c5067j5, i2, m24346a, networkStorageDir, str, str2);
    }

    /* renamed from: l */
    private void m23822l() {
        Logger.m24169i(this.f37400a, "handleReadyState");
        this.f37402c = C3385F8.b.Ready;
        CountDownTimer countDownTimer = this.f37403d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m23824n();
        this.f37405f.m20413c();
        this.f37405f.m20410a();
        InterfaceC5318l interfaceC5318l = this.f37401b;
        if (interfaceC5318l != null) {
            interfaceC5318l.mo23849f();
        }
    }

    /* renamed from: m */
    private boolean m23823m() {
        return C3385F8.b.Ready.equals(this.f37402c);
    }

    /* renamed from: n */
    private void m23824n() {
        this.f37407h.m24316a(true);
        InterfaceC5318l interfaceC5318l = this.f37401b;
        if (interfaceC5318l != null) {
            interfaceC5318l.mo23838a(this.f37407h.m24324i());
        }
    }

    /* renamed from: k */
    public InterfaceC5318l m23852k() {
        return this.f37401b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m23809c(Context context, C5230p4 c5230p4, C5067j5 c5067j5, int i2, C5361u5 c5361u5, String str, String str2, String str3) {
        try {
            try {
                this.f37403d = new k(200000L, 1000L).start();
                C5328v m23806b = m23806b(context, c5230p4, c5067j5, i2, c5361u5, str, str2, str3);
                this.f37401b = m23806b;
                m23806b.mo23843b();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                C3327C4.m17884d().m17887a(th2);
                m23812d(Log.getStackTraceString(th2));
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m23812d(String str) {
        C3511M8.m19033a(C3319Be.f28160d, new C3421H8().m18526a(C3597R5.f29657A, str).m18527a());
        this.f37402c = C3385F8.b.Loading;
        this.f37401b = new C5320n(str, this.f37406g);
        this.f37404e.m20413c();
        this.f37404e.m20410a();
        C5032h8 c5032h8 = this.f37406g;
        if (c5032h8 != null) {
            c5032h8.m21893c(new l());
        }
    }

    /* renamed from: e */
    private void m23814e(String str) {
        IronSourceNetwork.updateInitFailed(new C3403G8(1001, str));
    }

    /* renamed from: i */
    private InterfaceC5318l.a m23818i() {
        return new CA2(this, 2);
    }

    /* renamed from: j */
    private InterfaceC5318l.b m23820j() {
        return new Hy2(this, 0);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23838a(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23843b() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    @Deprecated
    /* renamed from: f */
    public void mo23849f() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: g */
    public void mo23850g() {
        InterfaceC5318l interfaceC5318l;
        if (!m23823m() || (interfaceC5318l = this.f37401b) == null) {
            return;
        }
        interfaceC5318l.mo23850g();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: h */
    public C3385F8.c mo23851h() {
        InterfaceC5318l interfaceC5318l = this.f37401b;
        return interfaceC5318l != null ? interfaceC5318l.mo23851h() : C3385F8.c.None;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m23804a(InterfaceC5312f.a aVar) {
        InterfaceC5318l.a remove = this.f37408i.remove(aVar.m23858c());
        if (remove != null) {
            remove.mo1120a(aVar);
        }
    }

    /* renamed from: b */
    private void m23808b(Runnable runnable) {
        m23805a(runnable, 0L);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: e */
    public void mo23848e() {
        InterfaceC5318l interfaceC5318l;
        if (!m23823m() || (interfaceC5318l = this.f37401b) == null) {
            return;
        }
        interfaceC5318l.mo23848e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public C5328v m23806b(Context context, C5230p4 c5230p4, C5067j5 c5067j5, int i2, C5361u5 c5361u5, String str, String str2, String str3) throws Throwable {
        C3511M8.m19033a(C3319Be.f28159c, new C3421H8().m18526a(C3597R5.f29703y, "thread-" + Thread.currentThread().getName()).m18527a());
        C5328v c5328v = new C5328v(context, c5067j5, c5230p4, this, this.f37406g, i2, c5361u5, str, m23818i(), m23820j(), str2, str3);
        C5128m6 c5128m6 = new C5128m6(context, c5361u5, new HandlerC5106l6(this.f37406g.m21890b()), new C5055ic(c5361u5.m24350a()));
        c5328v.m24072a(new C5327u(context));
        c5328v.m24070a(new C5321o(context));
        c5328v.m24071a(new C5323q(context));
        c5328v.m24068a(new C5315i(context));
        c5328v.m24067a(new C5307a(context));
        c5328v.m24069a(new C5316j(c5361u5.m24350a(), c5128m6));
        c5328v.m24061a(new C3306B1());
        c5328v.m24063a(new C3507M4(context, new C3489L4()));
        return c5328v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m23802a(C5017gc c5017gc) {
        InterfaceC5318l.b bVar = this.f37409j.get(c5017gc.m21834d());
        if (bVar != null) {
            bVar.mo3391a(c5017gc);
        }
    }

    /* renamed from: a */
    private void m23805a(Runnable runnable, long j2) {
        C5032h8 c5032h8 = this.f37406g;
        if (c5032h8 != null) {
            c5032h8.m21896d(runnable, j2);
        } else {
            Logger.m24167e(this.f37400a, "mThreadManager = null");
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5309c
    /* renamed from: c */
    public void mo23773c() {
        Logger.m24169i(this.f37400a, "handleControllerLoaded");
        this.f37402c = C3385F8.b.Loaded;
        this.f37404e.m20413c();
        this.f37404e.m20410a();
    }

    /* renamed from: a */
    private void m23800a(final Context context, final C5230p4 c5230p4, final C5067j5 c5067j5, final int i2, final C5361u5 c5361u5, final String str, final String str2, final String str3) {
        int mo18069K = C4957dc.m21521o0().mo20259h().mo18069K();
        if (mo18069K > 0) {
            C3511M8.m19033a(C3319Be.f28155B, new C3421H8().m18526a(C3597R5.f29703y, String.valueOf(mo18069K)).m18527a());
        }
        Runnable runnable = new Runnable() { // from class: Gy2
            @Override // java.lang.Runnable
            public final void run() {
                C5311e.this.m23809c(context, c5230p4, c5067j5, i2, c5361u5, str, str2, str3);
            }
        };
        if (C4957dc.m21521o0().mo20259h().mo18101w()) {
            this.f37406g.m21892b(runnable, mo18069K);
        } else {
            m23805a(runnable, mo18069K);
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5309c
    /* renamed from: d */
    public void mo23775d() {
        Logger.m24169i(this.f37400a, "handleControllerReady ");
        this.f37410k.m18712a(mo23851h());
        if (C3385F8.c.Web.equals(mo23851h())) {
            C3511M8.m19033a(C3319Be.f28161e, new C3421H8().m18526a(C3597R5.f29703y, String.valueOf(this.f37407h.m24325l())).m18527a());
            IronSourceNetwork.updateInitSucceeded();
        }
        m23822l();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5309c
    /* renamed from: c */
    public void mo23774c(String str) {
        Logger.m24169i(this.f37400a, "handleControllerFailed ");
        C3421H8 c3421h8 = new C3421H8();
        c3421h8.m18526a(C3597R5.f29657A, str);
        c3421h8.m18526a(C3597R5.f29703y, String.valueOf(this.f37407h.m24325l()));
        C3511M8.m19033a(C3319Be.f28171o, c3421h8.m18527a());
        this.f37407h.m24316a(false);
        m23814e(str);
        if (this.f37403d != null) {
            Logger.m24169i(this.f37400a, "cancel timer mControllerReadyTimer");
            this.f37403d.cancel();
        }
        m23812d(str);
    }

    /* renamed from: a */
    public void m23832a(Runnable runnable) {
        this.f37404e.m20411a(runnable);
    }

    @Override // com.ironsource.InterfaceC5233p7
    /* renamed from: a */
    public void mo5182a(InterfaceC5107l7 interfaceC5107l7) {
        EnumC5195n7 mo22251b = interfaceC5107l7.mo22251b();
        if (mo22251b == EnumC5195n7.f36692c) {
            C3511M8.m19033a(C3319Be.f28154A, new C3421H8().m18526a(C3597R5.f29703y, interfaceC5107l7.mo22250a() + " : strategy: " + mo22251b).m18527a());
            return;
        }
        if (mo22251b == EnumC5195n7.f36693d) {
            C5320n c5320n = new C5320n(interfaceC5107l7.mo22250a(), this.f37406g);
            this.f37401b = c5320n;
            this.f37410k.m18712a(c5320n.mo23851h());
            C3511M8.m19033a(C3319Be.f28160d, new C3421H8().m18526a(C3597R5.f29657A, interfaceC5107l7.mo22250a() + " : strategy: " + mo22251b).m18527a());
            C3511M8.m19033a(C3319Be.f28154A, new C3421H8().m18526a(C3597R5.f29703y, interfaceC5107l7.mo22250a() + " : strategy: " + mo22251b).m18527a());
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5309c
    /* renamed from: b */
    public void mo23772b(String str) {
        C3511M8.m19033a(C3319Be.f28181y, new C3421H8().m18526a(C3597R5.f29703y, str).m18527a());
        CountDownTimer countDownTimer = this.f37403d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m23812d(str);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23846b(C5048i5 c5048i5, Map<String, String> map, InterfaceC3435I4 interfaceC3435I4) {
        this.f37405f.m20411a(new s(c5048i5, map, interfaceC3435I4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23845b(C5048i5 c5048i5) {
        this.f37405f.m20411a(new f(c5048i5));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23847b(JSONObject jSONObject) {
        this.f37405f.m20411a(new i(jSONObject));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23844b(Context context) {
        InterfaceC5318l interfaceC5318l;
        if (!m23823m() || (interfaceC5318l = this.f37401b) == null) {
            return;
        }
        interfaceC5318l.mo23844b(context);
    }

    /* renamed from: a */
    private void m23801a(C3385F8.e eVar, C5048i5 c5048i5, String str, String str2) {
        Logger.m24169i(this.f37400a, "recoverWebController for product: " + eVar.toString());
        C3421H8 c3421h8 = new C3421H8();
        c3421h8.m18526a("producttype", eVar.toString());
        c3421h8.m18526a(C3597R5.f29700v, c5048i5.m22011f());
        C3511M8.m19033a(C3319Be.f28158b, c3421h8.m18527a());
        this.f37407h.m24327n();
        mo23825a();
        m mVar = new m(str, str2);
        if (C4957dc.m21521o0().mo20259h().mo18101w()) {
            this.f37406g.m21891b(mVar);
        } else {
            m23808b(mVar);
        }
        this.f37403d = new n(200000L, 1000L).start();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23837a(String str, String str2, C5048i5 c5048i5, InterfaceC3453J4 interfaceC3453J4) {
        if (this.f37407h.m24317a(mo23851h(), this.f37402c)) {
            m23801a(C3385F8.e.RewardedVideo, c5048i5, str, str2);
        }
        this.f37405f.m20411a(new o(str, str2, c5048i5, interfaceC3453J4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23841a(JSONObject jSONObject, InterfaceC3453J4 interfaceC3453J4) {
        this.f37405f.m20411a(new p(jSONObject, interfaceC3453J4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23836a(String str, String str2, C5048i5 c5048i5, InterfaceC3435I4 interfaceC3435I4) {
        if (this.f37407h.m24317a(mo23851h(), this.f37402c)) {
            m23801a(C3385F8.e.Interstitial, c5048i5, str, str2);
        }
        this.f37405f.m20411a(new q(str, str2, c5048i5, interfaceC3435I4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23833a(String str, InterfaceC3435I4 interfaceC3435I4) {
        Logger.m24169i(this.f37400a, "load interstitial");
        this.f37405f.m20411a(new r(str, interfaceC3435I4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23840a(JSONObject jSONObject, InterfaceC3435I4 interfaceC3435I4) {
        this.f37405f.m20411a(new a(jSONObject, interfaceC3435I4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23830a(C5048i5 c5048i5, Map<String, String> map, InterfaceC3435I4 interfaceC3435I4) {
        this.f37405f.m20411a(new b(c5048i5, map, interfaceC3435I4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public boolean mo23842a(String str) {
        if (this.f37401b == null || !m23823m()) {
            return false;
        }
        return this.f37401b.mo23842a(str);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23835a(String str, String str2, C5048i5 c5048i5, InterfaceC3417H4 interfaceC3417H4) {
        if (this.f37407h.m24317a(mo23851h(), this.f37402c)) {
            m23801a(C3385F8.e.Banner, c5048i5, str, str2);
        }
        this.f37405f.m20411a(new c(str, str2, c5048i5, interfaceC3417H4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23839a(JSONObject jSONObject, InterfaceC3417H4 interfaceC3417H4) {
        this.f37405f.m20411a(new d(jSONObject, interfaceC3417H4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23828a(C5048i5 c5048i5) {
        this.f37405f.m20411a(new e(c5048i5));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23829a(C5048i5 c5048i5, Map<String, String> map, InterfaceC3417H4 interfaceC3417H4) {
        this.f37405f.m20411a(new g(c5048i5, map, interfaceC3417H4));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23831a(InterfaceC5312f.c cVar, InterfaceC5318l.a aVar) {
        this.f37405f.m20411a(new h(aVar, cVar));
    }

    /* renamed from: a */
    public void m23834a(String str, InterfaceC5318l.b bVar) {
        this.f37409j.put(str, bVar);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23827a(Context context) {
        InterfaceC5318l interfaceC5318l;
        if (!m23823m() || (interfaceC5318l = this.f37401b) == null) {
            return;
        }
        interfaceC5318l.mo23827a(context);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23825a() {
        Logger.m24169i(this.f37400a, "destroy controller");
        CountDownTimer countDownTimer = this.f37403d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        C3758a4 c3758a4 = this.f37405f;
        if (c3758a4 != null) {
            c3758a4.m20412b();
        }
        this.f37403d = null;
        m23808b(new j());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23826a(Activity activity) {
        this.f37401b.mo23826a(activity);
    }
}
