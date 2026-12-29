package p000;

import com.ironsource.C3335Cc;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* renamed from: tl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13275tl0 implements InterfaceC14092ym0 {

    /* renamed from: g */
    public static final /* synthetic */ int f57972g = 0;

    /* renamed from: a */
    public final InterfaceC14254zm0 f57973a;

    /* renamed from: b */
    public final InterfaceC8790Co0 f57974b;

    /* renamed from: c */
    public final C7875pD f57975c;

    /* renamed from: d */
    public final InterfaceC9434Om0 f57976d;

    /* renamed from: e */
    public final InterfaceC13278tm0 f57977e;

    /* renamed from: f */
    public long f57978f;

    /* renamed from: tl0$a */
    public static final class C8193a {
        public /* synthetic */ C8193a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C8193a() {
        }
    }

    static {
        new C8193a(null);
    }

    public C13275tl0(InterfaceC14254zm0 interfaceC14254zm0, InterfaceC8790Co0 interfaceC8790Co0, C7875pD c7875pD, InterfaceC11817kp0 interfaceC11817kp0, InterfaceC9434Om0 interfaceC9434Om0, InterfaceC13278tm0 interfaceC13278tm0) {
        AbstractC10379bz0.m10865q(interfaceC14254zm0, "_connectionFactory");
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "_prefs");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        AbstractC10379bz0.m10865q(interfaceC9434Om0, "_installIdService");
        AbstractC10379bz0.m10865q(interfaceC13278tm0, "_fidEnv");
        this.f57973a = interfaceC14254zm0;
        this.f57974b = interfaceC8790Co0;
        this.f57975c = c7875pD;
        this.f57976d = interfaceC9434Om0;
        this.f57977e = interfaceC13278tm0;
    }

    /* renamed from: a */
    public static final void m34739a(C13275tl0 c13275tl0, String str, URL url, JSONObject jSONObject, Map map) {
        String str2;
        c13275tl0.getClass();
        String m34802X0 = AbstractC8207tz.m34802X0(map.entrySet(), null, null, null, null, 63);
        if (str == null) {
            str = C3335Cc.f28222a;
        }
        if (jSONObject != null) {
            C9406Nz0.f10562a.getClass();
            str2 = C9406Nz0.m5085g(jSONObject);
        } else {
            str2 = null;
        }
        PS0.m5634a("HttpClient: Request Sent = " + str + ' ' + url + " - Body: " + str2 + " - Headers: " + m34802X0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m34740b(p000.C13275tl0 r13, java.lang.String r14, java.lang.String r15, org.json.JSONObject r16, int r17, p000.C8667Ag1 r18, p000.AbstractC0017AF r19) {
        /*
            r0 = r19
            r13.getClass()
            boolean r1 = r0 instanceof p000.C13764wl0
            if (r1 == 0) goto L18
            r1 = r0
            wl0 r1 = (p000.C13764wl0) r1
            int r2 = r1.f59940i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f59940i = r2
            goto L1d
        L18:
            wl0 r1 = new wl0
            r1.<init>(r13, r0)
        L1d:
            java.lang.Object r0 = r1.f59938g
            TG r11 = p000.EnumC1281TG.f14601a
            int r2 = r1.f59940i
            r12 = 1
            if (r2 == 0) goto L36
            if (r2 != r12) goto L2e
            YE1 r1 = r1.f59937f
            p000.AbstractC13426uh0.m34954S(r0)
            goto L5d
        L2e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L36:
            p000.AbstractC13426uh0.m34954S(r0)
            YE1 r9 = new YE1
            r9.<init>()
            xl0 r2 = new xl0
            r10 = 0
            r3 = r13
            r4 = r14
            r7 = r15
            r6 = r16
            r5 = r17
            r8 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            zZ1 r0 = p000.LV1.m4356L(r2)
            r1.f59937f = r9
            r1.f59940i = r12
            java.lang.Object r0 = r0.mo8850C(r1)
            if (r0 != r11) goto L5c
            return r11
        L5c:
            r1 = r9
        L5d:
            java.lang.Object r0 = r1.f18428a
            p000.AbstractC10379bz0.m10862n(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13275tl0.m34740b(tl0, java.lang.String, java.lang.String, org.json.JSONObject, int, Ag1, AF):java.lang.Object");
    }

    /* renamed from: c */
    public static final Integer m34741c(C13275tl0 c13275tl0, HttpURLConnection httpURLConnection) {
        C7875pD c7875pD = c13275tl0.f57975c;
        String headerField = httpURLConnection.getHeaderField(CommonGatewayClient.HEADER_RETRY_AFTER);
        if (headerField != null) {
            PS0.m5634a("HttpClient: Response Retry-After: ".concat(headerField), null);
            Integer m1736w0 = E12.m1736w0(headerField);
            return Integer.valueOf(m1736w0 != null ? m1736w0.intValue() : ((C7791oD) c7875pD.m32482a()).getHttpRetryAfterParseFailFallback());
        }
        if (httpURLConnection.getResponseCode() == 429) {
            return Integer.valueOf(((C7791oD) c7875pD.m32482a()).getHttpRetryAfterParseFailFallback());
        }
        return null;
    }

    /* renamed from: d */
    public final Object m34742d(String str, C8667Ag1 c8667Ag1, AbstractC0017AF abstractC0017AF) {
        return m34743e(str, null, null, ((C7791oD) this.f57975c.m32482a()).getHttpGetTimeout(), c8667Ag1, abstractC0017AF);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0110 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m34743e(java.lang.String r22, java.lang.String r23, org.json.JSONObject r24, int r25, p000.C8667Ag1 r26, p000.AbstractC0017AF r27) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13275tl0.m34743e(java.lang.String, java.lang.String, org.json.JSONObject, int, Ag1, AF):java.lang.Object");
    }

    /* renamed from: f */
    public final Object m34744f(String str, JSONObject jSONObject, C8667Ag1 c8667Ag1, AbstractC0017AF abstractC0017AF) {
        return m34743e(str, "PATCH", jSONObject, ((C7791oD) this.f57975c.m32482a()).getHttpTimeout(), c8667Ag1, abstractC0017AF);
    }

    /* renamed from: g */
    public final Object m34745g(String str, JSONObject jSONObject, C8667Ag1 c8667Ag1, AbstractC0017AF abstractC0017AF) {
        return m34743e(str, "POST", jSONObject, ((C7791oD) this.f57975c.m32482a()).getHttpTimeout(), c8667Ag1, abstractC0017AF);
    }
}
