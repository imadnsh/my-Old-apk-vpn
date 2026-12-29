package com.ironsource;

import android.app.Activity;
import com.ironsource.C3319Be;
import com.ironsource.C3385F8;
import com.ironsource.C3690W8;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3672V8;
import com.ironsource.InterfaceC5238pc;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.controller.C5311e;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;

/* renamed from: com.ironsource.R8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3600R8 implements InterfaceC3672V8 {

    /* renamed from: j */
    public static final a f29712j = new a(null);

    /* renamed from: a */
    private final String f29713a;

    /* renamed from: b */
    private final InterfaceC5238pc f29714b;

    /* renamed from: c */
    private final InterfaceC3439I8 f29715c;

    /* renamed from: d */
    private C3636T8 f29716d;

    /* renamed from: e */
    private String f29717e;

    /* renamed from: f */
    private String f29718f;

    /* renamed from: g */
    private Long f29719g;

    /* renamed from: h */
    private InterfaceC3672V8.a f29720h;

    /* renamed from: i */
    private C3690W8 f29721i;

    /* renamed from: com.ironsource.R8$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C3600R8 m19471a() {
            String m35719e = AbstractC8432xM.m35719e("toString(...)");
            C5311e controllerManager = IronSourceNetwork.getControllerManager();
            AbstractC10379bz0.m10862n(controllerManager);
            return new C3600R8(m35719e, new C5219oc(m35719e, controllerManager, null, null, 12, null), new C3457J8());
        }

        private a() {
        }
    }

    public C3600R8(String str, InterfaceC5238pc interfaceC5238pc, InterfaceC3439I8 interfaceC3439I8) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(interfaceC5238pc, "controller");
        AbstractC10379bz0.m10865q(interfaceC3439I8, "eventTracker");
        this.f29713a = str;
        this.f29714b = interfaceC5238pc;
        this.f29715c = interfaceC3439I8;
        interfaceC5238pc.mo23338a(m19460f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final C3421H8 m19458d() {
        C3421H8 m18526a = new C3421H8().m18526a(C3597R5.f29702x, this.f29718f).m18526a(C3597R5.f29700v, this.f29717e).m18526a("producttype", C3385F8.e.NativeAd.toString()).m18526a(C3597R5.f29665I, Long.valueOf(m19462j()));
        AbstractC10379bz0.m10864p(m18526a, "addPair(...)");
        return m18526a;
    }

    /* renamed from: e */
    public static final C3600R8 m19459e() {
        return f29712j.m19471a();
    }

    /* renamed from: f */
    private final b m19460f() {
        return new b();
    }

    /* renamed from: g */
    private final c m19461g() {
        return new c();
    }

    /* renamed from: j */
    private final long m19462j() {
        Long l = this.f29719g;
        if (l == null) {
            return -1L;
        }
        return Calendar.getInstance().getTimeInMillis() - l.longValue();
    }

    /* renamed from: h */
    public final String m19469h() {
        return this.f29717e;
    }

    /* renamed from: i */
    public final String m19470i() {
        return this.f29718f;
    }

    @Override // com.ironsource.InterfaceC3672V8
    /* renamed from: b */
    public InterfaceC3672V8.a mo19467b() {
        return this.f29720h;
    }

    @Override // com.ironsource.InterfaceC3672V8
    /* renamed from: c */
    public C3636T8 mo19468c() {
        return this.f29716d;
    }

    /* renamed from: com.ironsource.R8$b */
    public static final class b implements InterfaceC5238pc.a {
        public b() {
        }

        @Override // com.ironsource.InterfaceC5238pc.a
        /* renamed from: a */
        public void mo19473a(C3636T8 c3636t8) {
            AbstractC10379bz0.m10865q(c3636t8, "adData");
            C3600R8.this.f29716d = c3636t8;
            InterfaceC3439I8 interfaceC3439I8 = C3600R8.this.f29715c;
            C3319Be.a aVar = C3319Be.f28168l;
            AbstractC10379bz0.m10864p(aVar, C5607h.f39747ai);
            HashMap<String, Object> m18527a = C3600R8.this.m19458d().m18527a();
            AbstractC10379bz0.m10864p(m18527a, "getData(...)");
            interfaceC3439I8.mo18596a(aVar, m18527a);
            InterfaceC3672V8.a mo19467b = C3600R8.this.mo19467b();
            if (mo19467b != null) {
                mo19467b.onNativeAdLoadSuccess(c3636t8);
            }
        }

        @Override // com.ironsource.InterfaceC5238pc.a
        /* renamed from: e */
        public void mo19475e() {
            InterfaceC3672V8.a mo19467b = C3600R8.this.mo19467b();
            if (mo19467b != null) {
                mo19467b.onNativeAdClicked();
            }
        }

        @Override // com.ironsource.InterfaceC5238pc.a
        /* renamed from: a */
        public void mo19474a(String str) {
            AbstractC10379bz0.m10865q(str, "reason");
            C3421H8 m18526a = C3600R8.this.m19458d().m18526a(C3597R5.f29657A, str);
            InterfaceC3439I8 interfaceC3439I8 = C3600R8.this.f29715c;
            C3319Be.a aVar = C3319Be.f28163g;
            AbstractC10379bz0.m10864p(aVar, "loadAdFailed");
            HashMap<String, Object> m18527a = m18526a.m18527a();
            AbstractC10379bz0.m10864p(m18527a, "getData(...)");
            interfaceC3439I8.mo18596a(aVar, m18527a);
            InterfaceC3672V8.a mo19467b = C3600R8.this.mo19467b();
            if (mo19467b != null) {
                mo19467b.onNativeAdLoadFailed(str);
            }
        }

        @Override // com.ironsource.InterfaceC5238pc.a
        /* renamed from: a */
        public void mo19472a() {
            InterfaceC3672V8.a mo19467b = C3600R8.this.mo19467b();
            if (mo19467b != null) {
                mo19467b.onNativeAdShown();
            }
        }
    }

    @Override // com.ironsource.InterfaceC3672V8
    /* renamed from: a */
    public void mo19465a(InterfaceC3672V8.a aVar) {
        this.f29720h = aVar;
    }

    /* renamed from: com.ironsource.R8$c */
    public static final class c implements C3690W8.a {

        /* renamed from: com.ironsource.R8$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f29724a;

            static {
                int[] iArr = new int[C3690W8.b.values().length];
                try {
                    iArr[C3690W8.b.f30130h.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f29724a = iArr;
            }
        }

        public c() {
        }

        @Override // com.ironsource.C3690W8.a
        /* renamed from: a */
        public void mo19477a(C3690W8.b bVar) {
            AbstractC10379bz0.m10865q(bVar, "viewName");
            if (a.f29724a[bVar.ordinal()] == 1) {
                C3600R8.this.f29714b.mo23341c();
                return;
            }
            JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put("viewName", bVar.m20076c());
            InterfaceC5238pc interfaceC5238pc = C3600R8.this.f29714b;
            AbstractC10379bz0.m10862n(put);
            interfaceC5238pc.mo23339a(put);
        }

        @Override // com.ironsource.C3690W8.a
        /* renamed from: a */
        public void mo19476a(C3662Ug c3662Ug) {
            AbstractC10379bz0.m10865q(c3662Ug, "viewVisibilityParams");
            C3600R8.this.f29714b.mo23336a(c3662Ug);
        }
    }

    @Override // com.ironsource.InterfaceC3672V8
    /* renamed from: a */
    public void mo19464a(Activity activity, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(jSONObject, "loadParams");
        this.f29719g = Long.valueOf(Calendar.getInstance().getTimeInMillis());
        this.f29717e = jSONObject.optString("demandSourceName");
        this.f29718f = jSONObject.optString("inAppBidding");
        InterfaceC3439I8 interfaceC3439I8 = this.f29715c;
        C3319Be.a aVar = C3319Be.f28162f;
        AbstractC10379bz0.m10864p(aVar, "loadAd");
        HashMap<String, Object> m18527a = m19458d().m18527a();
        AbstractC10379bz0.m10864p(m18527a, "getData(...)");
        interfaceC3439I8.mo18596a(aVar, m18527a);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(jSONObject.toString());
        jsonObjectInit.put(C5126m4.i.f35915B0, String.valueOf(this.f29719g));
        this.f29714b.mo23335a(activity, jsonObjectInit);
    }

    public /* synthetic */ C3600R8(String str, InterfaceC5238pc interfaceC5238pc, InterfaceC3439I8 interfaceC3439I8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, interfaceC5238pc, interfaceC3439I8);
    }

    @Override // com.ironsource.InterfaceC3672V8
    /* renamed from: a */
    public void mo19466a(C3690W8 c3690w8) {
        AbstractC10379bz0.m10865q(c3690w8, "viewHolder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, Object> m18527a = m19458d().m18527a();
        AbstractC10379bz0.m10864p(m18527a, "getData(...)");
        linkedHashMap.putAll(m18527a);
        String jSONObject = c3690w8.m20073t().toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        linkedHashMap.put(C3597R5.f29703y, jSONObject);
        InterfaceC3439I8 interfaceC3439I8 = this.f29715c;
        C3319Be.a aVar = C3319Be.f28170n;
        AbstractC10379bz0.m10864p(aVar, "registerAd");
        interfaceC3439I8.mo18596a(aVar, linkedHashMap);
        this.f29721i = c3690w8;
        c3690w8.m20050a(m19461g());
        this.f29714b.mo23337a(c3690w8);
    }

    @Override // com.ironsource.InterfaceC3672V8
    /* renamed from: a */
    public void mo19463a() {
        C3690W8 c3690w8 = this.f29721i;
        if (c3690w8 != null) {
            c3690w8.m20050a((C3690W8.a) null);
        }
        this.f29714b.mo23334a();
    }
}
