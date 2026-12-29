package com.ironsource;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.C5126m4;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C11411iI1;
import p000.C11574jI1;

/* renamed from: com.ironsource.T8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3636T8 {

    /* renamed from: a */
    private final String f29893a;

    /* renamed from: b */
    private final String f29894b;

    /* renamed from: c */
    private final String f29895c;

    /* renamed from: d */
    private final String f29896d;

    /* renamed from: e */
    private final Drawable f29897e;

    /* renamed from: f */
    private final WebView f29898f;

    /* renamed from: g */
    private final View f29899g;

    /* renamed from: com.ironsource.T8$b */
    public static final class b {

        /* renamed from: a */
        private final a f29902a;

        /* renamed from: com.ironsource.T8$b$a */
        public static final class a {

            /* renamed from: a */
            private final String f29903a;

            /* renamed from: b */
            private final String f29904b;

            /* renamed from: c */
            private final String f29905c;

            /* renamed from: d */
            private final String f29906d;

            /* renamed from: e */
            private final C11574jI1 f29907e;

            /* renamed from: f */
            private final C11574jI1 f29908f;

            /* renamed from: g */
            private final View f29909g;

            public a(String str, String str2, String str3, String str4, C11574jI1 c11574jI1, C11574jI1 c11574jI12, View view) {
                AbstractC10379bz0.m10865q(view, C5126m4.i.f35937M0);
                this.f29903a = str;
                this.f29904b = str2;
                this.f29905c = str3;
                this.f29906d = str4;
                this.f29907e = c11574jI1;
                this.f29908f = c11574jI12;
                this.f29909g = view;
            }

            /* renamed from: a */
            public final String m19706a() {
                return this.f29903a;
            }

            /* renamed from: b */
            public final String m19707b() {
                return this.f29904b;
            }

            /* renamed from: c */
            public final String m19708c() {
                return this.f29905c;
            }

            /* renamed from: d */
            public final String m19709d() {
                return this.f29906d;
            }

            /* renamed from: e */
            public final C11574jI1 m19710e() {
                return this.f29907e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return AbstractC10379bz0.m10859k(this.f29903a, aVar.f29903a) && AbstractC10379bz0.m10859k(this.f29904b, aVar.f29904b) && AbstractC10379bz0.m10859k(this.f29905c, aVar.f29905c) && AbstractC10379bz0.m10859k(this.f29906d, aVar.f29906d) && AbstractC10379bz0.m10859k(this.f29907e, aVar.f29907e) && AbstractC10379bz0.m10859k(this.f29908f, aVar.f29908f) && AbstractC10379bz0.m10859k(this.f29909g, aVar.f29909g);
            }

            /* renamed from: f */
            public final C11574jI1 m19711f() {
                return this.f29908f;
            }

            /* renamed from: g */
            public final View m19712g() {
                return this.f29909g;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: h */
            public final C3636T8 m19713h() {
                Drawable drawable;
                String str = this.f29903a;
                String str2 = this.f29904b;
                String str3 = this.f29905c;
                String str4 = this.f29906d;
                C11574jI1 c11574jI1 = this.f29907e;
                if (c11574jI1 != null) {
                    Object obj = c11574jI1.f49919a;
                    if (obj instanceof C11411iI1) {
                        obj = null;
                    }
                    drawable = (Drawable) obj;
                } else {
                    drawable = null;
                }
                C11574jI1 c11574jI12 = this.f29908f;
                if (c11574jI12 != null) {
                    Object obj2 = c11574jI12.f49919a;
                    r6 = obj2 instanceof C11411iI1 ? null : obj2;
                }
                return new C3636T8(str, str2, str3, str4, drawable, r6, this.f29909g);
            }

            public int hashCode() {
                Object obj;
                Object obj2;
                String str = this.f29903a;
                int i = 0;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f29904b;
                int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f29905c;
                int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.f29906d;
                int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                C11574jI1 c11574jI1 = this.f29907e;
                int hashCode5 = (hashCode4 + ((c11574jI1 == null || (obj = c11574jI1.f49919a) == null) ? 0 : obj.hashCode())) * 31;
                C11574jI1 c11574jI12 = this.f29908f;
                if (c11574jI12 != null && (obj2 = c11574jI12.f49919a) != null) {
                    i = obj2.hashCode();
                }
                return this.f29909g.hashCode() + ((hashCode5 + i) * 31);
            }

            /* renamed from: i */
            public final String m19714i() {
                return this.f29904b;
            }

            /* renamed from: j */
            public final String m19715j() {
                return this.f29905c;
            }

            /* renamed from: k */
            public final String m19716k() {
                return this.f29906d;
            }

            /* renamed from: l */
            public final C11574jI1 m19717l() {
                return this.f29907e;
            }

            /* renamed from: m */
            public final C11574jI1 m19718m() {
                return this.f29908f;
            }

            /* renamed from: n */
            public final View m19719n() {
                return this.f29909g;
            }

            /* renamed from: o */
            public final String m19720o() {
                return this.f29903a;
            }

            public String toString() {
                String str = this.f29903a;
                String str2 = this.f29904b;
                String str3 = this.f29905c;
                String str4 = this.f29906d;
                C11574jI1 c11574jI1 = this.f29907e;
                C11574jI1 c11574jI12 = this.f29908f;
                View view = this.f29909g;
                StringBuilder m34593k = AbstractC13186t92.m34593k("Data(title=", str, ", advertiser=", str2, ", body=");
                AbstractC8323vk.m35210u(m34593k, str3, ", cta=", str4, ", icon=");
                m34593k.append(c11574jI1);
                m34593k.append(", media=");
                m34593k.append(c11574jI12);
                m34593k.append(", privacyIcon=");
                m34593k.append(view);
                m34593k.append(")");
                return m34593k.toString();
            }

            /* renamed from: a */
            public final a m19705a(String str, String str2, String str3, String str4, C11574jI1 c11574jI1, C11574jI1 c11574jI12, View view) {
                AbstractC10379bz0.m10865q(view, C5126m4.i.f35937M0);
                return new a(str, str2, str3, str4, c11574jI1, c11574jI12, view);
            }

            /* renamed from: a */
            public static /* synthetic */ a m19704a(a aVar, String str, String str2, String str3, String str4, C11574jI1 c11574jI1, C11574jI1 c11574jI12, View view, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = aVar.f29903a;
                }
                if ((i & 2) != 0) {
                    str2 = aVar.f29904b;
                }
                if ((i & 4) != 0) {
                    str3 = aVar.f29905c;
                }
                if ((i & 8) != 0) {
                    str4 = aVar.f29906d;
                }
                if ((i & 16) != 0) {
                    c11574jI1 = aVar.f29907e;
                }
                if ((i & 32) != 0) {
                    c11574jI12 = aVar.f29908f;
                }
                if ((i & 64) != 0) {
                    view = aVar.f29909g;
                }
                C11574jI1 c11574jI13 = c11574jI12;
                View view2 = view;
                C11574jI1 c11574jI14 = c11574jI1;
                String str5 = str3;
                return aVar.m19705a(str, str2, str5, str4, c11574jI14, c11574jI13, view2);
            }
        }

        public b(a aVar) {
            AbstractC10379bz0.m10865q(aVar, "data");
            this.f29902a = aVar;
        }

        /* renamed from: a */
        public final a m19702a() {
            return this.f29902a;
        }

        /* renamed from: b */
        public final JSONObject m19703b() {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            if (this.f29902a.m19720o() != null) {
                m19700a(jsonObjectInit, C5126m4.i.f35925G0);
            }
            if (this.f29902a.m19714i() != null) {
                m19700a(jsonObjectInit, C5126m4.i.f35929I0);
            }
            if (this.f29902a.m19715j() != null) {
                m19700a(jsonObjectInit, "body");
            }
            if (this.f29902a.m19716k() != null) {
                m19700a(jsonObjectInit, C5126m4.i.f35931J0);
            }
            C11574jI1 m19717l = this.f29902a.m19717l();
            if (m19717l != null) {
                m19701a(jsonObjectInit, C5126m4.i.f35933K0, m19717l.f49919a);
            }
            C11574jI1 m19718m = this.f29902a.m19718m();
            if (m19718m != null) {
                m19701a(jsonObjectInit, C5126m4.i.f35935L0, m19718m.f49919a);
            }
            return jsonObjectInit;
        }

        /* renamed from: a */
        private static final void m19700a(JSONObject jSONObject, String str) {
            jSONObject.put(str, IronSourceNetworkBridge.jsonObjectInit().put("success", true));
        }

        /* renamed from: a */
        private static final <T> void m19701a(JSONObject jSONObject, String str, Object obj) {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit.put("success", !(obj instanceof C11411iI1));
            Throwable m31478a = C11574jI1.m31478a(obj);
            if (m31478a != null) {
                String message = m31478a.getMessage();
                if (message == null) {
                    message = "unknown reason";
                }
                jsonObjectInit.put("reason", message);
            }
            jSONObject.put(str, jsonObjectInit);
        }
    }

    public C3636T8(String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view) {
        AbstractC10379bz0.m10865q(view, C5126m4.i.f35937M0);
        this.f29893a = str;
        this.f29894b = str2;
        this.f29895c = str3;
        this.f29896d = str4;
        this.f29897e = drawable;
        this.f29898f = webView;
        this.f29899g = view;
    }

    /* renamed from: a */
    public final String m19683a() {
        return this.f29893a;
    }

    /* renamed from: b */
    public final String m19684b() {
        return this.f29894b;
    }

    /* renamed from: c */
    public final String m19685c() {
        return this.f29895c;
    }

    /* renamed from: d */
    public final String m19686d() {
        return this.f29896d;
    }

    /* renamed from: e */
    public final Drawable m19687e() {
        return this.f29897e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3636T8)) {
            return false;
        }
        C3636T8 c3636t8 = (C3636T8) obj;
        return AbstractC10379bz0.m10859k(this.f29893a, c3636t8.f29893a) && AbstractC10379bz0.m10859k(this.f29894b, c3636t8.f29894b) && AbstractC10379bz0.m10859k(this.f29895c, c3636t8.f29895c) && AbstractC10379bz0.m10859k(this.f29896d, c3636t8.f29896d) && AbstractC10379bz0.m10859k(this.f29897e, c3636t8.f29897e) && AbstractC10379bz0.m10859k(this.f29898f, c3636t8.f29898f) && AbstractC10379bz0.m10859k(this.f29899g, c3636t8.f29899g);
    }

    /* renamed from: f */
    public final WebView m19688f() {
        return this.f29898f;
    }

    /* renamed from: g */
    public final View m19689g() {
        return this.f29899g;
    }

    /* renamed from: h */
    public final String m19690h() {
        return this.f29894b;
    }

    public int hashCode() {
        String str = this.f29893a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f29894b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f29895c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f29896d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Drawable drawable = this.f29897e;
        int hashCode5 = (hashCode4 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        WebView webView = this.f29898f;
        return this.f29899g.hashCode() + ((hashCode5 + (webView != null ? webView.hashCode() : 0)) * 31);
    }

    /* renamed from: i */
    public final String m19691i() {
        return this.f29895c;
    }

    /* renamed from: j */
    public final String m19692j() {
        return this.f29896d;
    }

    /* renamed from: k */
    public final Drawable m19693k() {
        return this.f29897e;
    }

    /* renamed from: l */
    public final WebView m19694l() {
        return this.f29898f;
    }

    /* renamed from: m */
    public final View m19695m() {
        return this.f29899g;
    }

    /* renamed from: n */
    public final String m19696n() {
        return this.f29893a;
    }

    public String toString() {
        String str = this.f29893a;
        String str2 = this.f29894b;
        String str3 = this.f29895c;
        String str4 = this.f29896d;
        Drawable drawable = this.f29897e;
        WebView webView = this.f29898f;
        View view = this.f29899g;
        StringBuilder m34593k = AbstractC13186t92.m34593k("ISNNativeAdData(title=", str, ", advertiser=", str2, ", body=");
        AbstractC8323vk.m35210u(m34593k, str3, ", cta=", str4, ", icon=");
        m34593k.append(drawable);
        m34593k.append(", mediaView=");
        m34593k.append(webView);
        m34593k.append(", privacyIcon=");
        m34593k.append(view);
        m34593k.append(")");
        return m34593k.toString();
    }

    /* renamed from: a */
    public final C3636T8 m19682a(String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view) {
        AbstractC10379bz0.m10865q(view, C5126m4.i.f35937M0);
        return new C3636T8(str, str2, str3, str4, drawable, webView, view);
    }

    /* renamed from: a */
    public static /* synthetic */ C3636T8 m19681a(C3636T8 c3636t8, String str, String str2, String str3, String str4, Drawable drawable, WebView webView, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3636t8.f29893a;
        }
        if ((i & 2) != 0) {
            str2 = c3636t8.f29894b;
        }
        if ((i & 4) != 0) {
            str3 = c3636t8.f29895c;
        }
        if ((i & 8) != 0) {
            str4 = c3636t8.f29896d;
        }
        if ((i & 16) != 0) {
            drawable = c3636t8.f29897e;
        }
        if ((i & 32) != 0) {
            webView = c3636t8.f29898f;
        }
        if ((i & 64) != 0) {
            view = c3636t8.f29899g;
        }
        WebView webView2 = webView;
        View view2 = view;
        Drawable drawable2 = drawable;
        String str5 = str3;
        return c3636t8.m19682a(str, str2, str5, str4, drawable2, webView2, view2);
    }

    /* renamed from: com.ironsource.T8$a */
    public static final class a {

        /* renamed from: a */
        private final InterfaceC5131m9 f29900a;

        /* renamed from: b */
        private final InterfaceC5063j1 f29901b;

        public a(InterfaceC5131m9 interfaceC5131m9, InterfaceC5063j1 interfaceC5063j1) {
            AbstractC10379bz0.m10865q(interfaceC5131m9, "imageLoader");
            AbstractC10379bz0.m10865q(interfaceC5063j1, "adViewManagement");
            this.f29900a = interfaceC5131m9;
            this.f29901b = interfaceC5063j1;
        }

        /* renamed from: b */
        private final C11574jI1 m19698b(String str) {
            if (str == null) {
                return null;
            }
            return new C11574jI1(this.f29900a.mo22256a(str));
        }

        /* renamed from: a */
        public final b m19699a(Context context, JSONObject jSONObject) {
            String str;
            String str2;
            String str3;
            String str4;
            String m19847b;
            String m19847b2;
            String m19847b3;
            String m19847b4;
            AbstractC10379bz0.m10865q(context, "activityContext");
            AbstractC10379bz0.m10865q(jSONObject, "json");
            JSONObject optJSONObject = jSONObject.optJSONObject(C5126m4.i.f35925G0);
            if (optJSONObject != null) {
                m19847b4 = C3654U8.m19847b(optJSONObject, "text");
                str = m19847b4;
            } else {
                str = null;
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject(C5126m4.i.f35929I0);
            if (optJSONObject2 != null) {
                m19847b3 = C3654U8.m19847b(optJSONObject2, "text");
                str2 = m19847b3;
            } else {
                str2 = null;
            }
            JSONObject optJSONObject3 = jSONObject.optJSONObject("body");
            if (optJSONObject3 != null) {
                m19847b2 = C3654U8.m19847b(optJSONObject3, "text");
                str3 = m19847b2;
            } else {
                str3 = null;
            }
            JSONObject optJSONObject4 = jSONObject.optJSONObject(C5126m4.i.f35931J0);
            if (optJSONObject4 != null) {
                m19847b = C3654U8.m19847b(optJSONObject4, "text");
                str4 = m19847b;
            } else {
                str4 = null;
            }
            JSONObject optJSONObject5 = jSONObject.optJSONObject(C5126m4.i.f35933K0);
            String m19847b5 = optJSONObject5 != null ? C3654U8.m19847b(optJSONObject5, "url") : null;
            JSONObject optJSONObject6 = jSONObject.optJSONObject(C5126m4.i.f35935L0);
            String m19847b6 = optJSONObject6 != null ? C3654U8.m19847b(optJSONObject6, "adViewId") : null;
            JSONObject optJSONObject7 = jSONObject.optJSONObject(C5126m4.i.f35937M0);
            return new b(new b.a(str, str2, str3, str4, m19698b(m19847b5), m19697a(m19847b6), C3695Wd.f30141a.m20085a(context, optJSONObject7 != null ? C3654U8.m19847b(optJSONObject7, "url") : null, this.f29900a)));
        }

        /* renamed from: a */
        private final C11574jI1 m19697a(String str) {
            if (str == null) {
                return null;
            }
            InterfaceC3708X8 mo17903a = this.f29901b.mo17903a(str);
            WebView presentingView = mo17903a != null ? mo17903a.getPresentingView() : null;
            if (presentingView == null) {
                return new C11574jI1(AbstractC13426uh0.m34972o(new Exception(AbstractC8323vk.m35203n("missing adview for id: '", str, "'"))));
            }
            return new C11574jI1(presentingView);
        }
    }
}
