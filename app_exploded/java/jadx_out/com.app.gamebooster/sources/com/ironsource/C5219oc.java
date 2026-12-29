package com.ironsource;

import android.app.Activity;
import com.ironsource.C3636T8;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC5238pc;
import com.ironsource.sdk.controller.C5311e;
import com.ironsource.sdk.controller.InterfaceC5312f;
import com.ironsource.sdk.controller.InterfaceC5318l;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.CA2;
import p000.DA2;
import p000.Hy2;

/* renamed from: com.ironsource.oc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5219oc implements InterfaceC5238pc {

    /* renamed from: a */
    private final String f36949a;

    /* renamed from: b */
    private final C5311e f36950b;

    /* renamed from: c */
    private final InterfaceC5131m9 f36951c;

    /* renamed from: d */
    private final InterfaceC5063j1 f36952d;

    /* renamed from: e */
    private final String f36953e;

    /* renamed from: f */
    private InterfaceC5238pc.a f36954f;

    /* renamed from: com.ironsource.oc$a */
    public static final class a {

        /* renamed from: a */
        public static final a f36955a = new a();

        /* renamed from: b */
        public static final String f36956b = "nativeAd.load";

        /* renamed from: c */
        public static final String f36957c = "nativeAd.loadReport";

        /* renamed from: d */
        public static final String f36958d = "nativeAd.register";

        /* renamed from: e */
        public static final String f36959e = "nativeAd.click";

        /* renamed from: f */
        public static final String f36960f = "nativeAd.privacyClick";

        /* renamed from: g */
        public static final String f36961g = "nativeAd.visibilityChanged";

        /* renamed from: h */
        public static final String f36962h = "nativeAd.destroy";

        private a() {
        }
    }

    public C5219oc(String str, C5311e c5311e, InterfaceC5131m9 interfaceC5131m9, InterfaceC5063j1 interfaceC5063j1) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(c5311e, "controllerManager");
        AbstractC10379bz0.m10865q(interfaceC5131m9, "imageLoader");
        AbstractC10379bz0.m10865q(interfaceC5063j1, "adViewManagement");
        this.f36949a = str;
        this.f36950b = c5311e;
        this.f36951c = interfaceC5131m9;
        this.f36952d = interfaceC5063j1;
        this.f36953e = "oc";
        c5311e.m23834a(str, m23329d());
    }

    @Override // com.ironsource.InterfaceC5238pc
    /* renamed from: a */
    public void mo23338a(InterfaceC5238pc.a aVar) {
        this.f36954f = aVar;
    }

    /* renamed from: d */
    private final InterfaceC5318l.b m23329d() {
        return new Hy2(this, 1);
    }

    /* renamed from: e */
    private final JSONObject m23331e() {
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put(InterfaceC5312f.b.f37475g, a.f36959e).put("sdkCallback", C5126m4.h.f35875U);
        AbstractC10379bz0.m10864p(put, "put(...)");
        return put;
    }

    @Override // com.ironsource.InterfaceC5238pc
    /* renamed from: a */
    public void mo23335a(Activity activity, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(jSONObject, "loadParams");
        this.f36950b.mo23826a(activity);
        this.f36950b.mo23831a(new InterfaceC5312f.c(this.f36949a, a.f36956b, jSONObject), new DA2(this, activity, 0));
    }

    @Override // com.ironsource.InterfaceC5238pc
    /* renamed from: b */
    public InterfaceC5238pc.a mo23340b() {
        return this.f36954f;
    }

    @Override // com.ironsource.InterfaceC5238pc
    /* renamed from: c */
    public void mo23341c() {
        this.f36950b.mo23831a(new InterfaceC5312f.c(this.f36949a, a.f36960f, IronSourceNetworkBridge.jsonObjectInit()), (InterfaceC5318l.a) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m23326b(C5219oc c5219oc, InterfaceC5312f.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "it");
        c5219oc.m23327b(aVar);
    }

    /* renamed from: b */
    private final void m23327b(InterfaceC5312f.a aVar) {
        if (aVar.m23859d() == null) {
            Logger.m24169i(this.f36953e, "failed to handle show on native ad: missing params");
            return;
        }
        if (!aVar.m23859d().optBoolean("success", false)) {
            String optString = aVar.m23859d().optString("reason", "unexpected error");
            Logger.m24169i(this.f36953e, "failed to handle show on native ad: " + optString);
            return;
        }
        InterfaceC5238pc.a mo23340b = mo23340b();
        if (mo23340b != null) {
            mo23340b.mo19472a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23320a(C5219oc c5219oc, Activity activity, InterfaceC5312f.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "it");
        c5219oc.m23316a(activity, aVar);
    }

    /* renamed from: a */
    private final void m23316a(Activity activity, InterfaceC5312f.a aVar) {
        if (aVar.m23859d() == null) {
            InterfaceC5238pc.a mo23340b = mo23340b();
            if (mo23340b != null) {
                mo23340b.mo19474a("failed to load native ad: missing params");
                return;
            }
            return;
        }
        if (!aVar.m23859d().optBoolean("success", false)) {
            String optString = aVar.m23859d().optString("reason", "failed to load native ad: unexpected error");
            InterfaceC5238pc.a mo23340b2 = mo23340b();
            if (mo23340b2 != null) {
                AbstractC10379bz0.m10862n(optString);
                mo23340b2.mo19474a(optString);
                return;
            }
            return;
        }
        C3636T8.b m19699a = new C3636T8.a(this.f36951c, this.f36952d).m19699a(activity, aVar.m23859d());
        m23317a(m19699a, m19699a.m19702a().m19713h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C5219oc(String str, C5311e c5311e, InterfaceC5131m9 interfaceC5131m9, InterfaceC5063j1 interfaceC5063j1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, c5311e, (i & 4) != 0 ? new C5109l9(null, 1, 0 == true ? 1 : 0) : interfaceC5131m9, (i & 8) != 0 ? C3331C8.m17898a() : interfaceC5063j1);
    }

    /* renamed from: a */
    private final void m23317a(C3636T8.b bVar, C3636T8 c3636t8) {
        this.f36950b.mo23831a(new InterfaceC5312f.c(this.f36949a, AbstractC8323vk.m35202m("nativeAd.loadReport.", this.f36949a), bVar.m19703b()), new DA2(this, c3636t8, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23321a(C5219oc c5219oc, C3636T8 c3636t8, InterfaceC5312f.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "it");
        c5219oc.m23318a(c3636t8, aVar);
    }

    /* renamed from: a */
    private final void m23318a(C3636T8 c3636t8, InterfaceC5312f.a aVar) {
        if (aVar.m23859d() == null) {
            InterfaceC5238pc.a mo23340b = mo23340b();
            if (mo23340b != null) {
                mo23340b.mo19474a("failed to load native ad: missing report params");
                return;
            }
            return;
        }
        if (!aVar.m23859d().optBoolean("success", false)) {
            String optString = aVar.m23859d().optString("reason", "failed to load native ad: unexpected error");
            InterfaceC5238pc.a mo23340b2 = mo23340b();
            if (mo23340b2 != null) {
                AbstractC10379bz0.m10862n(optString);
                mo23340b2.mo19474a(optString);
                return;
            }
            return;
        }
        InterfaceC5238pc.a mo23340b3 = mo23340b();
        if (mo23340b3 != null) {
            mo23340b3.mo19473a(c3636t8);
        }
    }

    @Override // com.ironsource.InterfaceC5238pc
    /* renamed from: a */
    public void mo23334a() {
        this.f36950b.mo23831a(new InterfaceC5312f.c(this.f36949a, a.f36962h, IronSourceNetworkBridge.jsonObjectInit()), (InterfaceC5318l.a) null);
    }

    @Override // com.ironsource.InterfaceC5238pc
    /* renamed from: a */
    public void mo23337a(C3690W8 c3690w8) {
        AbstractC10379bz0.m10865q(c3690w8, "viewHolder");
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put("assetViews", c3690w8.m20073t()).put("adViewClickCommand", m23331e());
        String str = this.f36949a;
        AbstractC10379bz0.m10862n(put);
        this.f36950b.mo23831a(new InterfaceC5312f.c(str, a.f36958d, put), (InterfaceC5318l.a) null);
    }

    @Override // com.ironsource.InterfaceC5238pc
    /* renamed from: a */
    public void mo23336a(C3662Ug c3662Ug) {
        AbstractC10379bz0.m10865q(c3662Ug, "viewVisibilityParams");
        this.f36950b.mo23831a(new InterfaceC5312f.c(this.f36949a, a.f36961g, c3662Ug.m19873g()), new CA2(this, 0));
    }

    @Override // com.ironsource.InterfaceC5238pc
    /* renamed from: a */
    public void mo23339a(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "clickParams");
        this.f36950b.mo23831a(new InterfaceC5312f.c(this.f36949a, a.f36959e, jSONObject), new CA2(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23323a(C5219oc c5219oc, InterfaceC5312f.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "it");
        c5219oc.m23324a(aVar);
    }

    /* renamed from: a */
    private final void m23324a(InterfaceC5312f.a aVar) {
        if (aVar.m23859d() == null) {
            Logger.m24169i(this.f36953e, "failed to handle click on native ad: missing params");
            return;
        }
        if (!aVar.m23859d().optBoolean("success", false)) {
            String optString = aVar.m23859d().optString("reason", "unexpected error");
            Logger.m24169i(this.f36953e, "failed to handle click on native ad: " + optString);
            return;
        }
        InterfaceC5238pc.a mo23340b = mo23340b();
        if (mo23340b != null) {
            mo23340b.mo19475e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23322a(C5219oc c5219oc, C5017gc c5017gc) {
        AbstractC10379bz0.m10865q(c5017gc, "msg");
        if (AbstractC10379bz0.m10859k(c5017gc.m21835e(), a.f36959e)) {
            c5219oc.m23319a(c5017gc);
        }
    }

    /* renamed from: a */
    private final void m23319a(C5017gc c5017gc) {
        if (c5017gc.m21836f() == null) {
            Logger.m24169i(this.f36953e, "failed to handle click on native ad: missing params");
            return;
        }
        if (!c5017gc.m21836f().optBoolean("success", false)) {
            String optString = c5017gc.m21836f().optString("reason", "unexpected error");
            Logger.m24169i(this.f36953e, "failed to handle click on native ad: " + optString);
            return;
        }
        InterfaceC5238pc.a mo23340b = mo23340b();
        if (mo23340b != null) {
            mo23340b.mo19475e();
        }
    }
}
