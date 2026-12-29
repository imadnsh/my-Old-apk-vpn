package expo.modules.fetch;

import com.ironsource.C5115lf;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.sharedobjects.SharedObject;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Response;
import p000.AbstractC10075a61;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC7626li;
import p000.AbstractC8272uz;
import p000.C0990Op;
import p000.C1201S;
import p000.C14153z61;
import p000.C61;
import p000.C6709hg;
import p000.D61;
import p000.EnumC10922fI1;
import p000.InterfaceC1218SG;
import p000.SB0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, m32050d2 = {"Lexpo/modules/fetch/NativeResponse;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Lokhttp3/Callback;", "expo_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NativeResponse extends SharedObject implements Callback {

    /* renamed from: c */
    public final InterfaceC1218SG f44504c;

    /* renamed from: d */
    public final C0990Op f44505d;

    /* renamed from: e */
    public EnumC10922fI1 f44506e;

    /* renamed from: f */
    public final ArrayList f44507f;

    /* renamed from: g */
    public D61 f44508g;

    /* renamed from: h */
    public Exception f44509h;

    /* renamed from: i */
    public NativeRequestRedirect f44510i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeResponse(C6709hg c6709hg, InterfaceC1218SG interfaceC1218SG) {
        super(c6709hg.f46451b);
        AbstractC10379bz0.m10865q(interfaceC1218SG, "coroutineScope");
        this.f44504c = interfaceC1218SG;
        this.f44505d = new C0990Op(7);
        this.f44506e = EnumC10922fI1.f44872b;
        this.f44507f = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050 A[Catch: IOException -> 0x0029, TryCatch #0 {IOException -> 0x0029, blocks: (B:11:0x0025, B:12:0x004b, B:18:0x0050, B:21:0x0061, B:23:0x0067, B:24:0x0036, B:27:0x0076, B:29:0x007c), top: B:10:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0048 -> B:12:0x004b). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m29226c(expo.modules.fetch.NativeResponse r6, okio.BufferedSource r7, p000.AbstractC0017AF r8) {
        /*
            boolean r0 = r8 instanceof p000.A61
            if (r0 == 0) goto L13
            r0 = r8
            A61 r0 = (p000.A61) r0
            int r1 = r0.f72i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f72i = r1
            goto L18
        L13:
            A61 r0 = new A61
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f70g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f72i
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            okio.BufferedSource r7 = r0.f69f
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.io.IOException -> L29
            goto L4b
        L29:
            r7 = move-exception
            goto L86
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p000.AbstractC13426uh0.m34954S(r8)
        L36:
            AP r8 = p000.AbstractC0624JU.f7176a     // Catch: java.io.IOException -> L29
            IO r8 = p000.ExecutorC0554IO.f6345b     // Catch: java.io.IOException -> L29
            B61 r2 = new B61     // Catch: java.io.IOException -> L29
            r4 = 0
            r2.<init>(r7, r4)     // Catch: java.io.IOException -> L29
            r0.f69f = r7     // Catch: java.io.IOException -> L29
            r0.f72i = r3     // Catch: java.io.IOException -> L29
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r8, r2, r0)     // Catch: java.io.IOException -> L29
            if (r8 != r1) goto L4b
            return r1
        L4b:
            byte[] r8 = (byte[]) r8     // Catch: java.io.IOException -> L29
            if (r8 != 0) goto L50
            goto La2
        L50:
            fI1 r2 = p000.EnumC10922fI1.f44874d     // Catch: java.io.IOException -> L29
            fI1 r4 = p000.EnumC10922fI1.f44876f     // Catch: java.io.IOException -> L29
            fI1 r5 = p000.EnumC10922fI1.f44877g     // Catch: java.io.IOException -> L29
            fI1[] r5 = new p000.EnumC10922fI1[]{r2, r4, r5}     // Catch: java.io.IOException -> L29
            boolean r5 = r6.m29229e(r5)     // Catch: java.io.IOException -> L29
            if (r5 == 0) goto L61
            goto La2
        L61:
            fI1 r5 = r6.m29228d()     // Catch: java.io.IOException -> L29
            if (r5 != r2) goto L76
            Op r2 = r6.f44505d     // Catch: java.io.IOException -> L29
            r2.getClass()     // Catch: java.io.IOException -> L29
            r2.f11155b = r3     // Catch: java.io.IOException -> L29
            java.lang.Object r2 = r2.f11156c     // Catch: java.io.IOException -> L29
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch: java.io.IOException -> L29
            r2.add(r8)     // Catch: java.io.IOException -> L29
            goto L36
        L76:
            fI1 r2 = r6.m29228d()     // Catch: java.io.IOException -> L29
            if (r2 != r4) goto La2
            java.lang.String r2 = "didReceiveResponseData"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.io.IOException -> L29
            r6.m29253b(r2, r8)     // Catch: java.io.IOException -> L29
            goto L36
        L86:
            r6.f44509h = r7
            fI1 r8 = r6.m29228d()
            fI1 r0 = p000.EnumC10922fI1.f44876f
            if (r8 != r0) goto L9d
            java.lang.String r7 = p000.AbstractC10075a61.m9194p0(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "didFailWithError"
            r6.m29253b(r8, r7)
        L9d:
            fI1 r7 = p000.EnumC10922fI1.f44878h
            r6.m29230f(r7)
        La2:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.fetch.NativeResponse.m29226c(expo.modules.fetch.NativeResponse, okio.BufferedSource, AF):java.lang.Object");
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    /* renamed from: a */
    public final void mo29227a() {
        this.f44505d.m5390e();
    }

    /* renamed from: d */
    public final EnumC10922fI1 m29228d() {
        EnumC10922fI1 enumC10922fI1;
        synchronized (this) {
            enumC10922fI1 = this.f44506e;
        }
        return enumC10922fI1;
    }

    /* renamed from: e */
    public final boolean m29229e(EnumC10922fI1... enumC10922fI1Arr) {
        if (AbstractC7626li.m32285d0(enumC10922fI1Arr, m29228d())) {
            return false;
        }
        String m32268F0 = AbstractC7626li.m32268F0(enumC10922fI1Arr, ",", null, null, new SB0(17), 30);
        AbstractC6925S.m30769z("NativeResponse", "Invalid state - currentState[" + m29228d().f44880a + "] validStates[" + m32268F0 + C5126m4.j.f36039e);
        return true;
    }

    /* renamed from: f */
    public final void m29230f(EnumC10922fI1 enumC10922fI1) {
        synchronized (this) {
            this.f44506e = enumC10922fI1;
        }
        AbstractC13263th0.m34687G(this.f44504c, null, null, new C61(this, enumC10922fI1, null), 3);
    }

    /* renamed from: g */
    public final byte[] m29231g() {
        EnumC10922fI1 enumC10922fI1 = EnumC10922fI1.f44874d;
        EnumC10922fI1 enumC10922fI12 = EnumC10922fI1.f44875e;
        if (m29229e(enumC10922fI1, enumC10922fI12)) {
            return null;
        }
        EnumC10922fI1 m29228d = m29228d();
        C0990Op c0990Op = this.f44505d;
        if (m29228d == enumC10922fI1) {
            m29230f(EnumC10922fI1.f44876f);
            m29253b("didReceiveResponseData", c0990Op.m5390e());
        } else if (m29228d() == enumC10922fI12) {
            return c0990Op.m5390e();
        }
        return null;
    }

    /* renamed from: h */
    public final void m29232h(List list, Function1 function1) {
        if (list.contains(m29228d())) {
            function1.invoke(m29228d());
        } else {
            this.f44507f.add(new C1201S(21, list, function1));
        }
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(iOException, "e");
        if (AbstractC10379bz0.m10859k(iOException.getMessage(), "Canceled")) {
            return;
        }
        EnumC10922fI1 enumC10922fI1 = EnumC10922fI1.f44873c;
        EnumC10922fI1 enumC10922fI12 = EnumC10922fI1.f44874d;
        EnumC10922fI1 enumC10922fI13 = EnumC10922fI1.f44876f;
        if (m29229e(enumC10922fI1, enumC10922fI12, enumC10922fI13, EnumC10922fI1.f44877g)) {
            return;
        }
        if (m29228d() == enumC10922fI13) {
            m29253b("didFailWithError", AbstractC10075a61.m9194p0(iOException));
        }
        this.f44509h = iOException;
        m29230f(EnumC10922fI1.f44878h);
        m29253b("readyForJSFinalization", new Object[0]);
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        if (response.isRedirect() && this.f44510i == NativeRequestRedirect.ERROR) {
            response.close();
            FetchRedirectException fetchRedirectException = new FetchRedirectException();
            this.f44509h = fetchRedirectException;
            if (m29228d() == EnumC10922fI1.f44876f) {
                m29253b("didFailWithError", AbstractC10075a61.m9194p0(fetchRedirectException));
            }
            m29230f(EnumC10922fI1.f44878h);
            m29253b("readyForJSFinalization", new Object[0]);
            return;
        }
        int code = response.code();
        String message = response.message();
        Headers headers = response.headers();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(headers, 10));
        for (Pair<? extends String, ? extends String> pair : headers) {
            arrayList.add(new Pair(pair.f51157a, pair.f51158b));
        }
        this.f44508g = new D61(arrayList, code, message, response.request().url().getUrl(), response.isRedirect());
        m29230f(EnumC10922fI1.f44874d);
        AbstractC13263th0.m34687G(this.f44504c, null, null, new C14153z61(response, this, null), 3);
    }
}
