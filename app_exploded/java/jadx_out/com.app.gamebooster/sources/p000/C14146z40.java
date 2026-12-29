package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeRequestInit;
import expo.modules.fetch.NativeResponse;
import expo.modules.kotlin.exception.Exceptions$ReactContextLost;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lz40;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "expo_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: z40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14146z40 extends AbstractC12180n11 {

    /* renamed from: g */
    public static final /* synthetic */ int f61614g = 0;

    /* renamed from: c */
    public final C13497v42 f61615c;

    /* renamed from: d */
    public final C13497v42 f61616d;

    /* renamed from: e */
    public final C13497v42 f61617e;

    /* renamed from: f */
    public final C13497v42 f61618f;

    public C14146z40() {
        final int i = 0;
        this.f61615c = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: v40

            /* renamed from: b */
            public final /* synthetic */ C14146z40 f58832b;

            {
                this.f58832b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                int i2 = i;
                C14146z40 c14146z40 = this.f58832b;
                switch (i2) {
                    case 0:
                        return AbstractC8877Ed1.m1931a(c14146z40.m36271d()).newBuilder().addInterceptor(new C8931Fd1(c14146z40.m36271d())).build();
                    case 1:
                        c14146z40.m36271d();
                        return new C8820Dc0();
                    case 2:
                        CookieJar cookieJar = ((OkHttpClient) c14146z40.f61615c.getValue()).cookieJar();
                        AbstractC10379bz0.m10863o(cookieJar, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
                        return (InterfaceC0684KF) cookieJar;
                    default:
                        return AbstractC1676ZI.m8923b(c14146z40.m32571b().f46455f.f58306a.plus(new C0952OG("expo.modules.fetch.CoroutineScope")));
                }
            }
        });
        final int i2 = 1;
        this.f61616d = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: v40

            /* renamed from: b */
            public final /* synthetic */ C14146z40 f58832b;

            {
                this.f58832b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                int i22 = i2;
                C14146z40 c14146z40 = this.f58832b;
                switch (i22) {
                    case 0:
                        return AbstractC8877Ed1.m1931a(c14146z40.m36271d()).newBuilder().addInterceptor(new C8931Fd1(c14146z40.m36271d())).build();
                    case 1:
                        c14146z40.m36271d();
                        return new C8820Dc0();
                    case 2:
                        CookieJar cookieJar = ((OkHttpClient) c14146z40.f61615c.getValue()).cookieJar();
                        AbstractC10379bz0.m10863o(cookieJar, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
                        return (InterfaceC0684KF) cookieJar;
                    default:
                        return AbstractC1676ZI.m8923b(c14146z40.m32571b().f46455f.f58306a.plus(new C0952OG("expo.modules.fetch.CoroutineScope")));
                }
            }
        });
        final int i3 = 2;
        this.f61617e = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: v40

            /* renamed from: b */
            public final /* synthetic */ C14146z40 f58832b;

            {
                this.f58832b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                int i22 = i3;
                C14146z40 c14146z40 = this.f58832b;
                switch (i22) {
                    case 0:
                        return AbstractC8877Ed1.m1931a(c14146z40.m36271d()).newBuilder().addInterceptor(new C8931Fd1(c14146z40.m36271d())).build();
                    case 1:
                        c14146z40.m36271d();
                        return new C8820Dc0();
                    case 2:
                        CookieJar cookieJar = ((OkHttpClient) c14146z40.f61615c.getValue()).cookieJar();
                        AbstractC10379bz0.m10863o(cookieJar, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
                        return (InterfaceC0684KF) cookieJar;
                    default:
                        return AbstractC1676ZI.m8923b(c14146z40.m32571b().f46455f.f58306a.plus(new C0952OG("expo.modules.fetch.CoroutineScope")));
                }
            }
        });
        final int i4 = 3;
        this.f61618f = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: v40

            /* renamed from: b */
            public final /* synthetic */ C14146z40 f58832b;

            {
                this.f58832b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                int i22 = i4;
                C14146z40 c14146z40 = this.f58832b;
                switch (i22) {
                    case 0:
                        return AbstractC8877Ed1.m1931a(c14146z40.m36271d()).newBuilder().addInterceptor(new C8931Fd1(c14146z40.m36271d())).build();
                    case 1:
                        c14146z40.m36271d();
                        return new C8820Dc0();
                    case 2:
                        CookieJar cookieJar = ((OkHttpClient) c14146z40.f61615c.getValue()).cookieJar();
                        AbstractC10379bz0.m10863o(cookieJar, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
                        return (InterfaceC0684KF) cookieJar;
                    default:
                        return AbstractC1676ZI.m8923b(c14146z40.m32571b().f46455f.f58306a.plus(new C0952OG("expo.modules.fetch.CoroutineScope")));
                }
            }
        });
    }

    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    public final C12672q11 mo438a() {
        String str;
        AbstractC12180n11 abstractC12180n11;
        C7483je c7483je;
        Class cls;
        C1585Xw c1585Xw;
        Class cls2;
        C0574Ii c0574Ii;
        Object obj;
        Class cls3;
        AbstractC6518em c7699mp;
        Class cls4;
        C1585Xw c1585Xw2;
        ArrayList arrayList;
        C0574Ii c7699mp2;
        AbstractC13263th0.m34717h("[ExpoModulesCore] " + (C14146z40.class + ".ModuleDefinition"));
        try {
            C1585Xw c1585Xw3 = new C1585Xw(this);
            ArrayList arrayList2 = c1585Xw3.f18126l;
            AbstractC12180n11 abstractC12180n112 = (AbstractC12180n11) c1585Xw3.f18127m;
            LinkedHashMap linkedHashMap = (LinkedHashMap) c1585Xw3.f18129o;
            c1585Xw3.f18125k = "ExpoFetchModule";
            A20 a20 = A20.f14a;
            linkedHashMap.put(a20, new C1510Wm(a20, new C13821x40(this, 0)));
            A20 a202 = A20.f15b;
            linkedHashMap.put(a202, new C1510Wm(a202, new C13821x40(this, 1)));
            XD0 m3436a = IF1.m3436a(NativeResponse.class);
            if (abstractC12180n112 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C6709hg m32571b = abstractC12180n112.m32571b();
            String simpleName = AbstractC13019s81.m34065H(m3436a).getSimpleName();
            GV0 gv0 = AbstractC7688me.f52619a;
            XD0 m3436a2 = IF1.m3436a(NativeResponse.class);
            Boolean bool = Boolean.FALSE;
            C7483je c7483je2 = (C7483je) AbstractC7688me.m32500a().get(new Pair(m3436a2, bool));
            if (c7483je2 == null) {
                abstractC12180n11 = abstractC12180n112;
                str = "Required value was null.";
                c7483je = new C7483je(new C12723qL0(IF1.m3436a(NativeResponse.class), false, C0757LH.f8576h), null);
            } else {
                str = "Required value was null.";
                abstractC12180n11 = abstractC12180n112;
                c7483je = c7483je2;
            }
            C1585Xw c1585Xw4 = new C1585Xw(m32571b, simpleName, m3436a, c7483je, c1585Xw3.m8311g());
            C7483je[] c7483jeArr = new C7483je[0];
            C13370uI1 c13370uI1 = (C13370uI1) AbstractC13533vI1.m35109a().get(IF1.m3436a(Object.class));
            if (c13370uI1 == null) {
                c13370uI1 = new C13370uI1(IF1.m3436a(Object.class));
                cls = NativeRequest.class;
                AbstractC13533vI1.m35109a().put(IF1.m3436a(Object.class), c13370uI1);
            } else {
                cls = NativeRequest.class;
            }
            c1585Xw4.f18129o = new C12845r42("constructor", c7483jeArr, c13370uI1, new C13984y40(this, 0));
            if (AbstractC10379bz0.m10859k(NativeResponse.class, InterfaceC11830kt1.class)) {
                c0574Ii = new C0574Ii("startStreaming", new C7483je[0], new C0529I(15));
                c1585Xw = c1585Xw4;
                cls2 = NativeResponse.class;
            } else {
                InterfaceC12118mg2 m8311g = c1585Xw4.m8311g();
                C7483je c7483je3 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(NativeResponse.class), bool));
                if (c7483je3 == null) {
                    c1585Xw = c1585Xw4;
                    cls2 = NativeResponse.class;
                    c7483je3 = new C7483je(new C12723qL0(IF1.m3436a(NativeResponse.class), false, C0757LH.f8578j), m8311g);
                } else {
                    c1585Xw = c1585Xw4;
                    cls2 = NativeResponse.class;
                }
                c0574Ii = new C0574Ii("startStreaming", new C7483je[]{c7483je3}, new C0824MH(6));
            }
            c1585Xw.m8310f().put("startStreaming", c0574Ii);
            String str2 = "cancelStreaming";
            InterfaceC12118mg2 m8311g2 = c1585Xw.m8311g();
            C7483je c7483je4 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(cls2), bool));
            if (c7483je4 == null) {
                c7483je4 = new C7483je(new C12723qL0(IF1.m3436a(cls2), false, C0757LH.f8579k), m8311g2);
            }
            C7483je c7483je5 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(String.class), bool));
            if (c7483je5 == null) {
                obj = InterfaceC11830kt1.class;
                c7483je5 = new C7483je(new C12723qL0(IF1.m3436a(String.class), false, C0757LH.f8580l), m8311g2);
            } else {
                obj = InterfaceC11830kt1.class;
            }
            C7483je[] c7483jeArr2 = {c7483je4, c7483je5};
            C0824MH c0824mh = new C0824MH(7);
            Class cls5 = Integer.TYPE;
            boolean m10859k = AbstractC10379bz0.m10859k(Ti2.class, cls5);
            Class cls6 = Float.TYPE;
            Class cls7 = Double.TYPE;
            Class cls8 = Boolean.TYPE;
            if (m10859k) {
                cls3 = cls5;
                c7699mp = new C7699mp(str2, c7483jeArr2, c0824mh, 3);
            } else {
                cls3 = cls5;
                c7699mp = AbstractC10379bz0.m10859k(Ti2.class, cls8) ? new C7699mp(str2, c7483jeArr2, c0824mh, 0) : AbstractC10379bz0.m10859k(Ti2.class, cls7) ? new C7699mp(str2, c7483jeArr2, c0824mh, 1) : AbstractC10379bz0.m10859k(Ti2.class, cls6) ? new C7699mp(str2, c7483jeArr2, c0824mh, 2) : AbstractC10379bz0.m10859k(Ti2.class, String.class) ? new C7699mp(str2, c7483jeArr2, c0824mh, 4) : new C0574Ii("cancelStreaming", c7483jeArr2, c0824mh);
            }
            c1585Xw.m8310f().put("cancelStreaming", c7699mp);
            C14114yt1 c14114yt1 = new C14114yt1(c1585Xw.m8312h().m31639a(), "bodyUsed");
            C7483je[] c7483jeArr3 = {new C7483je(c14114yt1.m36225b())};
            C13370uI1 c13370uI12 = (C13370uI1) AbstractC13533vI1.m35109a().get(IF1.m3436a(Boolean.class));
            if (c13370uI12 == null) {
                c13370uI12 = new C13370uI1(IF1.m3436a(Boolean.class));
                cls4 = cls6;
                AbstractC13533vI1.m35109a().put(IF1.m3436a(Boolean.class), c13370uI12);
            } else {
                cls4 = cls6;
            }
            C12845r42 c12845r42 = new C12845r42("get", c7483jeArr3, c13370uI12, new C0824MH(8));
            c12845r42.m30083f(c14114yt1.m36225b());
            c12845r42.m30082e();
            c14114yt1.m35890a(c12845r42);
            c1585Xw.m8313i().put("bodyUsed", c14114yt1);
            C14114yt1 c14114yt12 = new C14114yt1(c1585Xw.m8312h().m31639a(), "_rawHeaders");
            C7483je[] c7483jeArr4 = {new C7483je(c14114yt12.m36225b())};
            C13370uI1 c13370uI13 = (C13370uI1) AbstractC13533vI1.m35109a().get(IF1.m3436a(List.class));
            if (c13370uI13 == null) {
                c13370uI13 = new C13370uI1(IF1.m3436a(List.class));
                AbstractC13533vI1.m35109a().put(IF1.m3436a(List.class), c13370uI13);
            }
            C12845r42 c12845r422 = new C12845r42("get", c7483jeArr4, c13370uI13, new C0824MH(9));
            c12845r422.m30083f(c14114yt12.m36225b());
            c12845r422.m30082e();
            c14114yt12.m35890a(c12845r422);
            c1585Xw.m8313i().put("_rawHeaders", c14114yt12);
            C14114yt1 c14114yt13 = new C14114yt1(c1585Xw.m8312h().m31639a(), "status");
            C7483je[] c7483jeArr5 = {new C7483je(c14114yt13.m36225b())};
            C13370uI1 c13370uI14 = (C13370uI1) AbstractC13533vI1.m35109a().get(IF1.m3436a(Integer.class));
            if (c13370uI14 == null) {
                c13370uI14 = new C13370uI1(IF1.m3436a(Integer.class));
                AbstractC13533vI1.m35109a().put(IF1.m3436a(Integer.class), c13370uI14);
            }
            C12845r42 c12845r423 = new C12845r42("get", c7483jeArr5, c13370uI14, new C0824MH(10));
            c12845r423.m30083f(c14114yt13.m36225b());
            c12845r423.m30082e();
            c14114yt13.m35890a(c12845r423);
            c1585Xw.m8313i().put("status", c14114yt13);
            C14114yt1 c14114yt14 = new C14114yt1(c1585Xw.m8312h().m31639a(), "statusText");
            C7483je[] c7483jeArr6 = {new C7483je(c14114yt14.m36225b())};
            C13370uI1 c13370uI15 = (C13370uI1) AbstractC13533vI1.m35109a().get(IF1.m3436a(String.class));
            if (c13370uI15 == null) {
                c13370uI15 = new C13370uI1(IF1.m3436a(String.class));
                AbstractC13533vI1.m35109a().put(IF1.m3436a(String.class), c13370uI15);
            }
            C12845r42 c12845r424 = new C12845r42("get", c7483jeArr6, c13370uI15, new C0824MH(11));
            c12845r424.m30083f(c14114yt14.m36225b());
            c12845r424.m30082e();
            c14114yt14.m35890a(c12845r424);
            c1585Xw.m8313i().put("statusText", c14114yt14);
            C14114yt1 c14114yt15 = new C14114yt1(c1585Xw.m8312h().m31639a(), "url");
            C7483je[] c7483jeArr7 = {new C7483je(c14114yt15.m36225b())};
            C13370uI1 c13370uI16 = (C13370uI1) AbstractC13533vI1.m35109a().get(IF1.m3436a(String.class));
            if (c13370uI16 == null) {
                c13370uI16 = new C13370uI1(IF1.m3436a(String.class));
                AbstractC13533vI1.m35109a().put(IF1.m3436a(String.class), c13370uI16);
            }
            C12845r42 c12845r425 = new C12845r42("get", c7483jeArr7, c13370uI16, new C0824MH(12));
            c12845r425.m30083f(c14114yt15.m36225b());
            c12845r425.m30082e();
            c14114yt15.m35890a(c12845r425);
            c1585Xw.m8313i().put("url", c14114yt15);
            C14114yt1 c14114yt16 = new C14114yt1(c1585Xw.m8312h().m31639a(), "redirected");
            C7483je[] c7483jeArr8 = {new C7483je(c14114yt16.m36225b())};
            C13370uI1 c13370uI17 = (C13370uI1) AbstractC13533vI1.m35109a().get(IF1.m3436a(Boolean.class));
            if (c13370uI17 == null) {
                c13370uI17 = new C13370uI1(IF1.m3436a(Boolean.class));
                AbstractC13533vI1.m35109a().put(IF1.m3436a(Boolean.class), c13370uI17);
            }
            C12845r42 c12845r426 = new C12845r42("get", c7483jeArr8, c13370uI17, new C0824MH(13));
            c12845r426.m30083f(c14114yt16.m36225b());
            c12845r426.m30082e();
            c14114yt16.m35890a(c12845r426);
            c1585Xw.m8313i().put("redirected", c14114yt16);
            InterfaceC12118mg2 m8311g3 = c1585Xw.m8311g();
            C7483je c7483je6 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(cls2), bool));
            if (c7483je6 == null) {
                c7483je6 = new C7483je(new C12723qL0(IF1.m3436a(cls2), false, C0757LH.f8581m), m8311g3);
            }
            c1585Xw.m8310f().put("arrayBuffer", new C0574Ii("arrayBuffer", new C7483je[]{c7483je6}, new C0529I(16)));
            InterfaceC12118mg2 m8311g4 = c1585Xw.m8311g();
            C7483je c7483je7 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(cls2), bool));
            if (c7483je7 == null) {
                c7483je7 = new C7483je(new C12723qL0(IF1.m3436a(cls2), false, C0757LH.f8582n), m8311g4);
            }
            c1585Xw.m8310f().put("text", new C0574Ii("text", new C7483je[]{c7483je7}, new C0529I(17)));
            arrayList2.add(c1585Xw.m8307c());
            XD0 m3436a3 = IF1.m3436a(cls);
            if (abstractC12180n11 == null) {
                throw new IllegalArgumentException(str);
            }
            C6709hg m32571b2 = abstractC12180n11.m32571b();
            String simpleName2 = AbstractC13019s81.m34065H(m3436a3).getSimpleName();
            C7483je c7483je8 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(cls), bool));
            C1585Xw c1585Xw5 = new C1585Xw(m32571b2, simpleName2, m3436a3, c7483je8 == null ? new C7483je(new C12723qL0(IF1.m3436a(cls), false, C0757LH.f8577i), null) : c7483je8, c1585Xw3.m8311g());
            InterfaceC12118mg2 m8311g5 = c1585Xw5.m8311g();
            C7483je c7483je9 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(cls2), bool));
            if (c7483je9 == null) {
                c7483je9 = new C7483je(new C12723qL0(IF1.m3436a(cls2), false, C0757LH.f8588t), m8311g5);
            }
            C7483je[] c7483jeArr9 = {c7483je9};
            C13370uI1 c13370uI18 = (C13370uI1) AbstractC13533vI1.m35109a().get(IF1.m3436a(Object.class));
            if (c13370uI18 == null) {
                c13370uI18 = new C13370uI1(IF1.m3436a(Object.class));
                AbstractC13533vI1.m35109a().put(IF1.m3436a(Object.class), c13370uI18);
            }
            c1585Xw5.f18129o = new C12845r42("constructor", c7483jeArr9, c13370uI18, new C13984y40(this, 1));
            InterfaceC12118mg2 m8311g6 = c1585Xw5.m8311g();
            C7483je c7483je10 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(cls), bool));
            if (c7483je10 == null) {
                c7483je10 = new C7483je(new C12723qL0(IF1.m3436a(cls), false, C0757LH.f8584p), m8311g6);
            }
            C7483je c7483je11 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(URL.class), bool));
            if (c7483je11 == null) {
                c1585Xw2 = c1585Xw5;
                c7483je11 = new C7483je(new C12723qL0(IF1.m3436a(URL.class), false, C0757LH.f8585q), m8311g6);
            } else {
                c1585Xw2 = c1585Xw5;
            }
            C7483je c7483je12 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(NativeRequestInit.class), bool));
            if (c7483je12 == null) {
                arrayList = arrayList2;
                c7483je12 = new C7483je(new C12723qL0(IF1.m3436a(NativeRequestInit.class), false, C0757LH.f8586r), m8311g6);
            } else {
                arrayList = arrayList2;
            }
            C7483je c7483je13 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(byte[].class), Boolean.TRUE));
            if (c7483je13 == null) {
                c7483je13 = new C7483je(new C12723qL0(IF1.m3436a(byte[].class), true, C0757LH.f8587s), m8311g6);
            }
            c1585Xw2.m8310f().put("start", new C0574Ii("start", new C7483je[]{c7483je10, c7483je11, c7483je12, c7483je13}, new C6645gh(this, 5)));
            String str3 = "cancel";
            Class cls9 = cls;
            if (AbstractC10379bz0.m10859k(cls9, obj)) {
                c7699mp2 = new C0574Ii("cancel", new C7483je[0], new C0529I(18));
            } else {
                InterfaceC12118mg2 m8311g7 = c1585Xw2.m8311g();
                C7483je c7483je14 = (C7483je) AbstractC7688me.m32500a().get(new Pair(IF1.m3436a(cls9), bool));
                if (c7483je14 == null) {
                    c7483je14 = new C7483je(new C12723qL0(IF1.m3436a(cls9), false, C0757LH.f8583o), m8311g7);
                }
                C7483je[] c7483jeArr10 = {c7483je14};
                C0824MH c0824mh2 = new C0824MH(14);
                c7699mp2 = AbstractC10379bz0.m10859k(Ti2.class, cls3) ? new C7699mp(str3, c7483jeArr10, c0824mh2, 3) : AbstractC10379bz0.m10859k(Ti2.class, cls8) ? new C7699mp(str3, c7483jeArr10, c0824mh2, 0) : AbstractC10379bz0.m10859k(Ti2.class, cls7) ? new C7699mp(str3, c7483jeArr10, c0824mh2, 1) : AbstractC10379bz0.m10859k(Ti2.class, cls4) ? new C7699mp(str3, c7483jeArr10, c0824mh2, 2) : AbstractC10379bz0.m10859k(Ti2.class, String.class) ? new C7699mp(str3, c7483jeArr10, c0824mh2, 4) : new C0574Ii("cancel", c7483jeArr10, c0824mh2);
            }
            c1585Xw2.m8310f().put("cancel", c7699mp2);
            arrayList.add(c1585Xw2.m8307c());
            C12672q11 m8308d = c1585Xw3.m8308d();
            AbstractC13263th0.m34726s();
            return m8308d;
        } catch (Throwable th) {
            AbstractC13263th0.m34726s();
            throw th;
        }
    }

    /* renamed from: d */
    public final ReactContext m36271d() {
        ReactApplicationContext m30095b = m32571b().m30095b();
        if (m30095b == null) {
            m30095b = null;
        }
        if (m30095b != null) {
            return m30095b;
        }
        throw new Exceptions$ReactContextLost();
    }
}
