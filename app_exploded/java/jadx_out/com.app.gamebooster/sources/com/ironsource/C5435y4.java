package com.ironsource;

import android.util.Log;
import com.ironsource.InterfaceC5398w4;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C10319bf0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.F70;
import p000.Ti2;

/* renamed from: com.ironsource.y4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5435y4 implements InterfaceC3456J7 {

    /* renamed from: a */
    private final C5379v4 f38276a;

    /* renamed from: b */
    private final Function1 f38277b;

    /* renamed from: c */
    private final InterfaceC3546O7 f38278c;

    /* renamed from: d */
    private final InterfaceC3363E4 f38279d;

    /* renamed from: e */
    private final String f38280e;

    /* renamed from: f */
    private C3565P8 f38281f;

    /* renamed from: g */
    private long f38282g;

    /* renamed from: h */
    private final C5444yd f38283h;

    /* renamed from: i */
    private String f38284i;

    /* renamed from: com.ironsource.y4$a */
    public /* synthetic */ class a extends C10319bf0 implements Function1 {
        public a(Object obj) {
            super(1, 0, C5435y4.class, obj, "onHtmlDownloadFinished", "onHtmlDownloadFinished(Ljava/lang/Object;)V");
        }

        /* renamed from: a */
        public final void m24801a(Object obj) {
            ((C5435y4) this.receiver).m24798b(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            m24801a(((C11574jI1) obj).f49919a);
            return Ti2.f14964a;
        }
    }

    /* renamed from: com.ironsource.y4$b */
    public /* synthetic */ class b extends C10319bf0 implements Function1 {
        public b(Object obj) {
            super(1, 0, C5435y4.class, obj, "onAbTestDownloadFinished", "onAbTestDownloadFinished(Ljava/lang/Object;)V");
        }

        /* renamed from: a */
        public final void m24802a(Object obj) {
            ((C5435y4) this.receiver).m24796a(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            m24802a(((C11574jI1) obj).f49919a);
            return Ti2.f14964a;
        }
    }

    public C5435y4(C5379v4 c5379v4, Function1 function1, InterfaceC3546O7 interfaceC3546O7, InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(c5379v4, "config");
        AbstractC10379bz0.m10865q(function1, "onFinish");
        AbstractC10379bz0.m10865q(interfaceC3546O7, "downloadManager");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        this.f38276a = c5379v4;
        this.f38277b = function1;
        this.f38278c = interfaceC3546O7;
        this.f38279d = interfaceC3363E4;
        this.f38280e = "y4";
        this.f38281f = new C3565P8(c5379v4.mo18841d(), "mobileController_0.html");
        this.f38282g = interfaceC3363E4.mo18200a();
        this.f38283h = new C5444yd(c5379v4.mo18838a());
        this.f38284i = "";
    }

    @Override // com.ironsource.InterfaceC3456J7
    /* renamed from: c */
    public C3565P8 mo18701c() {
        return this.f38281f;
    }

    /* renamed from: d */
    public final Function1 m24800d() {
        return this.f38277b;
    }

    /* renamed from: a */
    public final InterfaceC3363E4 m24799a() {
        return this.f38279d;
    }

    @Override // com.ironsource.InterfaceC3456J7
    /* renamed from: b */
    public void mo18700b() {
        this.f38282g = this.f38279d.mo18200a();
        new C4925c(new C4944d(this.f38283h), AbstractC0804Lz.m4593j(this.f38276a.mo18841d(), "/temp"), this.f38278c, new b(this)).m24508m();
    }

    @Override // com.ironsource.InterfaceC3456J7
    /* renamed from: a */
    public boolean mo18699a(C3565P8 c3565p8) {
        AbstractC10379bz0.m10865q(c3565p8, "file");
        String name = c3565p8.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        Pattern compile = Pattern.compile("mobileController(_\\d+)?\\.html");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        return compile.matcher(name).matches();
    }

    /* renamed from: a */
    private final C5417x4 m24794a(String str) {
        return new C5417x4(new C3591Qg(this.f38283h, str), AbstractC13186t92.m34592j(this.f38276a.mo18841d(), "/mobileController_", str, ".html"), this.f38278c, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m24798b(Object obj) {
        boolean z = obj instanceof C11411iI1;
        if (!z) {
            C3565P8 c3565p8 = (C3565P8) (z ? null : obj);
            if (!AbstractC10379bz0.m10859k(c3565p8 != null ? c3565p8.getAbsolutePath() : null, this.f38281f.getAbsolutePath())) {
                try {
                    IronSourceStorageUtils.deleteFile(this.f38281f);
                    AbstractC10379bz0.m10862n(c3565p8);
                    F70.m2103t0(c3565p8, this.f38281f);
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    Log.e(this.f38280e, "Unable to copy downloaded mobileController.html to cache folder: " + e.getMessage());
                }
                AbstractC10379bz0.m10862n(c3565p8);
                this.f38281f = c3565p8;
            }
            new InterfaceC5398w4.b(this.f38276a.mo18839b(), this.f38282g, this.f38279d).mo24562a();
        } else {
            new InterfaceC5398w4.a(this.f38276a.mo18839b()).mo24562a();
        }
        Function1 function1 = this.f38277b;
        if (z) {
            obj = null;
        }
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m24796a(Object obj) {
        if (obj instanceof C11411iI1) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null && !AbstractC10379bz0.m10859k(jSONObject.optString("htmlBuildNumber"), "")) {
            SDKUtils.updateControllerConfig("abTestMap", jSONObject);
            String string = jSONObject.getString("htmlBuildNumber");
            AbstractC10379bz0.m10864p(string, "getString(...)");
            this.f38284i = string;
            C5417x4 m24794a = m24794a(string);
            if (m24794a.m24507j()) {
                C3565P8 mo21264k = m24794a.mo21264k();
                this.f38281f = mo21264k;
                this.f38277b.invoke(mo21264k);
                return;
            }
            m24794a.m24508m();
            return;
        }
        m24794a("0").m24508m();
    }
}
