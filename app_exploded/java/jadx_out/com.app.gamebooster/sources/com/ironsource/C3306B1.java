package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.ironsource.C3385F8;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3342D1;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.Executors;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C10112aL1;
import p000.C12505p00;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

/* renamed from: com.ironsource.B1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3306B1 {

    /* renamed from: a */
    public static final b f28043a = new b(null);

    /* renamed from: b */
    private static final String f28044b = b.class.getName();

    /* renamed from: com.ironsource.B1$a */
    public static final class a {

        /* renamed from: a */
        private final String f28045a;

        /* renamed from: b */
        private final C3385F8.e f28046b;

        /* renamed from: c */
        private final String f28047c;

        /* renamed from: d */
        private final JSONObject f28048d;

        public a(String str, C3385F8.e eVar, String str2, JSONObject jSONObject) {
            AbstractC10379bz0.m10865q(str, "name");
            AbstractC10379bz0.m10865q(eVar, C5126m4.i.f35977m);
            AbstractC10379bz0.m10865q(str2, "demandSourceName");
            AbstractC10379bz0.m10865q(jSONObject, "params");
            this.f28045a = str;
            this.f28046b = eVar;
            this.f28047c = str2;
            this.f28048d = jSONObject;
        }

        /* renamed from: a */
        public final String m17705a() {
            return this.f28045a;
        }

        /* renamed from: b */
        public final C3385F8.e m17706b() {
            return this.f28046b;
        }

        /* renamed from: c */
        public final String m17707c() {
            return this.f28047c;
        }

        /* renamed from: d */
        public final JSONObject m17708d() {
            return this.f28048d;
        }

        /* renamed from: e */
        public final String m17709e() {
            return this.f28047c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            a aVar = (a) obj;
            return AbstractC10379bz0.m10859k(this.f28045a, aVar.f28045a) && this.f28046b == aVar.f28046b && AbstractC10379bz0.m10859k(this.f28047c, aVar.f28047c) && AbstractC10379bz0.m10859k(this.f28048d.toString(), aVar.f28048d.toString());
        }

        /* renamed from: f */
        public final String m17710f() {
            return this.f28045a;
        }

        /* renamed from: g */
        public final JSONObject m17711g() {
            return this.f28048d;
        }

        /* renamed from: h */
        public final C3385F8.e m17712h() {
            return this.f28046b;
        }

        public int hashCode() {
            return super.hashCode();
        }

        /* renamed from: i */
        public final JSONObject m17713i() {
            JSONObject put = IronSourceNetworkBridge.jsonObjectInit(this.f28048d.toString()).put(C5126m4.i.f35977m, this.f28046b).put("demandSourceName", this.f28047c);
            AbstractC10379bz0.m10864p(put, "put(...)");
            return put;
        }

        public String toString() {
            return "CallbackResult(name=" + this.f28045a + ", productType=" + this.f28046b + ", demandSourceName=" + this.f28047c + ", params=" + this.f28048d + ")";
        }

        /* renamed from: a */
        public final a m17704a(String str, C3385F8.e eVar, String str2, JSONObject jSONObject) {
            AbstractC10379bz0.m10865q(str, "name");
            AbstractC10379bz0.m10865q(eVar, C5126m4.i.f35977m);
            AbstractC10379bz0.m10865q(str2, "demandSourceName");
            AbstractC10379bz0.m10865q(jSONObject, "params");
            return new a(str, eVar, str2, jSONObject);
        }

        /* renamed from: a */
        public static /* synthetic */ a m17703a(a aVar, String str, C3385F8.e eVar, String str2, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.f28045a;
            }
            if ((i & 2) != 0) {
                eVar = aVar.f28046b;
            }
            if ((i & 4) != 0) {
                str2 = aVar.f28047c;
            }
            if ((i & 8) != 0) {
                jSONObject = aVar.f28048d;
            }
            return aVar.m17704a(str, eVar, str2, jSONObject);
        }
    }

    /* renamed from: com.ironsource.B1$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @InterfaceC6427dM(m28805c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionClick$1", m28806f = "AndroidSandboxJSHandler.kt", m28807l = {80}, m28808m = "invokeSuspend")
    /* renamed from: com.ironsource.B1$c */
    public static final class c extends P32 implements Function2 {

        /* renamed from: a */
        int f28049a;

        /* renamed from: c */
        final /* synthetic */ MeasurementManager f28051c;

        /* renamed from: d */
        final /* synthetic */ Uri f28052d;

        /* renamed from: e */
        final /* synthetic */ MotionEvent f28053e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.f28051c = measurementManager;
            this.f28052d = uri;
            this.f28053e = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((c) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return C3306B1.this.new c(this.f28051c, this.f28052d, this.f28053e, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.f28049a;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C3306B1 c3306b1 = C3306B1.this;
                MeasurementManager measurementManager = this.f28051c;
                Uri uri = this.f28052d;
                AbstractC10379bz0.m10862n(uri);
                MotionEvent motionEvent = this.f28053e;
                this.f28049a = 1;
                if (c3306b1.m17700a(measurementManager, uri, motionEvent, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    @InterfaceC6427dM(m28805c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionImpression$1", m28806f = "AndroidSandboxJSHandler.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
    /* renamed from: com.ironsource.B1$d */
    public static final class d extends P32 implements Function2 {

        /* renamed from: a */
        int f28054a;

        /* renamed from: c */
        final /* synthetic */ MeasurementManager f28056c;

        /* renamed from: d */
        final /* synthetic */ Uri f28057d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MeasurementManager measurementManager, Uri uri, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.f28056c = measurementManager;
            this.f28057d = uri;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((d) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return C3306B1.this.new d(this.f28056c, this.f28057d, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.f28054a;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C3306B1 c3306b1 = C3306B1.this;
                MeasurementManager measurementManager = this.f28056c;
                Uri uri = this.f28057d;
                AbstractC10379bz0.m10862n(uri);
                this.f28054a = 1;
                if (c3306b1.m17700a(measurementManager, uri, null, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    /* renamed from: a */
    public final a m17702a(Context context, InterfaceC3342D1 interfaceC3342D1) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(interfaceC3342D1, "message");
        if (interfaceC3342D1 instanceof InterfaceC3342D1.a) {
            return m17695a(context, (InterfaceC3342D1.a) interfaceC3342D1);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: a */
    private final a m17695a(Context context, InterfaceC3342D1.a aVar) {
        MeasurementManager m22222a = C5100l0.m22222a(context);
        if (m22222a == null) {
            Logger.m24169i(f28044b, "could not obtain measurement manager");
            return m17699a(aVar, "could not obtain measurement manager");
        }
        try {
            if (aVar instanceof InterfaceC3342D1.a.b) {
                return m17698a(aVar, m22222a);
            }
            if (aVar instanceof InterfaceC3342D1.a.C8624a) {
                return m17696a((InterfaceC3342D1.a.C8624a) aVar, m22222a);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return m17699a(aVar, AbstractC8323vk.m35202m("failed to handle attribution, message: ", e.getMessage()));
        }
    }

    /* renamed from: a */
    private final a m17698a(InterfaceC3342D1.a aVar, MeasurementManager measurementManager) {
        AbstractC13263th0.m34699T(C12505p00.f54523a, new d(measurementManager, Uri.parse(aVar.mo17965b()), null));
        return m17697a(aVar);
    }

    /* renamed from: a */
    private final a m17696a(InterfaceC3342D1.a.C8624a c8624a, MeasurementManager measurementManager) {
        Uri parse = Uri.parse(c8624a.mo17965b());
        long uptimeMillis = SystemClock.uptimeMillis();
        AbstractC13263th0.m34699T(C12505p00.f54523a, new c(measurementManager, parse, MotionEvent.obtain(uptimeMillis, uptimeMillis, c8624a.m17976n(), c8624a.m17977o().m17983c(), c8624a.m17977o().m17984d(), c8624a.m17978p()), null));
        return m17697a(c8624a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public final Object m17700a(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, InterfaceC8489yF interfaceC8489yF) {
        C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
        measurementManager.registerSource(uri, motionEvent, Executors.newSingleThreadExecutor(), C3324C1.m17874a(c10112aL1));
        Object m9239b = c10112aL1.m9239b();
        return m9239b == EnumC1281TG.f14601a ? m9239b : Ti2.f14964a;
    }

    /* renamed from: a */
    private final a m17697a(InterfaceC3342D1.a aVar) {
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put("params", IronSourceNetworkBridge.jsonObjectInit().put("type", aVar instanceof InterfaceC3342D1.a.C8624a ? C5192n4.f36676d : "impression"));
        String mo17961a = aVar.mo17961a();
        C3385F8.e mo17963d = aVar.mo17963d();
        String mo17964e = aVar.mo17964e();
        AbstractC10379bz0.m10862n(put);
        return new a(mo17961a, mo17963d, mo17964e, put);
    }

    /* renamed from: a */
    private final a m17699a(InterfaceC3342D1 interfaceC3342D1, String str) {
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put("reason", str).put("type", interfaceC3342D1 instanceof InterfaceC3342D1.a.C8624a ? C5192n4.f36676d : "impression");
        String mo17962c = interfaceC3342D1.mo17962c();
        C3385F8.e mo17963d = interfaceC3342D1.mo17963d();
        String mo17964e = interfaceC3342D1.mo17964e();
        JSONObject put2 = IronSourceNetworkBridge.jsonObjectInit().put("params", put);
        AbstractC10379bz0.m10864p(put2, "put(...)");
        return new a(mo17962c, mo17963d, mo17964e, put2);
    }
}
