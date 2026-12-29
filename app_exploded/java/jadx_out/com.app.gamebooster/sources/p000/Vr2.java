package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.util.Arrays;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Vr2 implements InterfaceC9702Tl0 {

    /* renamed from: r */
    public static final int f16518r;

    /* renamed from: a */
    public final C9986Ys0 f16519a;

    /* renamed from: b */
    public Activity f16520b;

    /* renamed from: c */
    public final C10525ct0 f16521c;

    /* renamed from: d */
    public final InterfaceC8894Em0 f16522d;

    /* renamed from: e */
    public final InterfaceC9864Wl0 f16523e;

    /* renamed from: f */
    public final InterfaceC9110Im0 f16524f;

    /* renamed from: g */
    public final C11537j41 f16525g;

    /* renamed from: h */
    public volatile C9253Lc1 f16526h;

    /* renamed from: i */
    public volatile C13136st0 f16527i;

    /* renamed from: j */
    public String f16528j;

    /* renamed from: k */
    public volatile Integer f16529k;

    /* renamed from: l */
    public final Object f16530l;

    /* renamed from: m */
    public volatile boolean f16531m;

    /* renamed from: n */
    public boolean f16532n;

    /* renamed from: o */
    public boolean f16533o;

    /* renamed from: p */
    public volatile boolean f16534p;

    /* renamed from: q */
    public C9716Ts0 f16535q;

    /* renamed from: Vr2$a */
    public static final class C1449a {
        public /* synthetic */ C1449a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1449a() {
        }
    }

    /* renamed from: Vr2$b */
    public final class C1450b {
        public C1450b() {
        }

        /* renamed from: a */
        public final void m7764a(JSONObject jSONObject) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("body");
            AbstractC10379bz0.m10862n(jSONObject2);
            String m4380f0 = LV1.m4380f0("id", jSONObject2);
            Vr2.this.f16534p = jSONObject2.getBoolean(AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
            if (Vr2.this.f16519a.f18875k) {
                C10361bt0 c10361bt0 = new C10361bt0(jSONObject2, Vr2.this.f16524f);
                Vr2 vr2 = Vr2.this;
                ((C9594Rl0) vr2.f16522d).m2065a(new C9270Ll0(vr2.f16519a, c10361bt0));
            } else if (m4380f0 != null) {
                C10361bt0 c10361bt02 = new C10361bt0(jSONObject2, Vr2.this.f16524f);
                Vr2 vr22 = Vr2.this;
                ((C9594Rl0) vr22.f16522d).m2065a(new C9216Kl0(vr22.f16519a, c10361bt02));
            }
            if (Vr2.this.f16534p) {
                Vr2 vr23 = Vr2.this;
                vr23.getClass();
                LV1.m4384h0(new Xr2(vr23, null), false);
            }
        }

        /* renamed from: b */
        public final void m7765b(JSONObject jSONObject) {
            boolean z;
            if (Vr2.this.f16531m) {
                return;
            }
            EnumC1451c enumC1451c = EnumC1451c.FULL_SCREEN;
            try {
                if (jSONObject.has("displayLocation") && !AbstractC10379bz0.m10859k(jSONObject.get("displayLocation"), "")) {
                    String optString = jSONObject.optString("displayLocation", "FULL_SCREEN");
                    AbstractC10379bz0.m10864p(optString, "optString(...)");
                    Locale locale = Locale.getDefault();
                    AbstractC10379bz0.m10864p(locale, "getDefault(...)");
                    String upperCase = optString.toUpperCase(locale);
                    AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
                    enumC1451c = EnumC1451c.valueOf(upperCase);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            int i = -1;
            if (enumC1451c != EnumC1451c.FULL_SCREEN) {
                try {
                    Vr2 vr2 = Vr2.this;
                    Activity activity = vr2.f16520b;
                    JSONObject jSONObject2 = jSONObject.getJSONObject("pageMetaData");
                    AbstractC10379bz0.m10864p(jSONObject2, "getJSONObject(...)");
                    i = vr2.m7760f(activity, jSONObject2);
                } catch (JSONException unused) {
                }
            }
            try {
                z = jSONObject.getBoolean("dragToDismissDisabled");
            } catch (JSONException unused2) {
                z = false;
            }
            Vr2 vr22 = Vr2.this;
            C10525ct0 c10525ct0 = vr22.f16521c;
            c10525ct0.f42872e = enumC1451c;
            c10525ct0.f42874g = i;
            synchronized (vr22.f16530l) {
                if (vr22.f16531m) {
                    return;
                }
                C9253Lc1 c9253Lc1 = vr22.f16526h;
                if (c9253Lc1 == null) {
                    return;
                }
                vr22.f16529k = Integer.valueOf(vr22.f16521c.f42874g);
                AndroidUtils androidUtils = AndroidUtils.f38450a;
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) vr22.f16523e).f38468e;
                AbstractC10379bz0.m10862n(context);
                androidUtils.getClass();
                C13136st0 c13136st0 = new C13136st0(c9253Lc1, vr22.f16521c, z, AndroidUtils.m24980b(context, "com.onesignal.inAppMessageHideGrayOverlay"));
                vr22.f16527i = c13136st0;
                c13136st0.f57312s = new Zr2(vr22, vr22);
                ((ViewTreeObserverOnGlobalLayoutListenerC5477a) vr22.f16523e).m24991a(vr22);
                synchronized (vr22.f16530l) {
                    if (vr22.f16531m) {
                        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) vr22.f16523e).m24996f(vr22);
                    }
                }
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JavascriptInterface
        public final void postMessage(String str) {
            C13136st0 c13136st0;
            AbstractC10379bz0.m10865q(str, "message");
            try {
                PS0.m5634a("OSJavaScriptInterface:postMessage: ".concat(str), null);
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("type");
                if (string != null) {
                    switch (string.hashCode()) {
                        case -1484226720:
                            if (!string.equals("page_change")) {
                                break;
                            } else {
                                C11340ht0 c11340ht0 = new C11340ht0(jSONObject);
                                Vr2 vr2 = Vr2.this;
                                ((C9594Rl0) vr2.f16522d).m2065a(new C9324Ml0(vr2.f16519a, c11340ht0));
                                break;
                            }
                        case -934437708:
                            string.equals("resize");
                            break;
                        case 42998156:
                            if (string.equals("rendering_complete")) {
                                m7765b(jSONObject);
                                break;
                            }
                            break;
                        case 1851145598:
                            if (string.equals("action_taken") && (c13136st0 = Vr2.this.f16527i) != null && !c13136st0.f57309p) {
                                m7764a(jSONObject);
                                break;
                            }
                            break;
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: Vr2$c */
    public static final class EnumC1451c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC1451c[] $VALUES;
        public static final EnumC1451c BOTTOM_BANNER;
        public static final EnumC1451c CENTER_MODAL;
        public static final EnumC1451c FULL_SCREEN;
        public static final EnumC1451c TOP_BANNER;

        static {
            EnumC1451c enumC1451c = new EnumC1451c("TOP_BANNER", 0);
            TOP_BANNER = enumC1451c;
            EnumC1451c enumC1451c2 = new EnumC1451c("BOTTOM_BANNER", 1);
            BOTTOM_BANNER = enumC1451c2;
            EnumC1451c enumC1451c3 = new EnumC1451c("CENTER_MODAL", 2);
            CENTER_MODAL = enumC1451c3;
            EnumC1451c enumC1451c4 = new EnumC1451c("FULL_SCREEN", 3);
            FULL_SCREEN = enumC1451c4;
            EnumC1451c[] enumC1451cArr = {enumC1451c, enumC1451c2, enumC1451c3, enumC1451c4};
            $VALUES = enumC1451cArr;
            $ENTRIES = LV1.m4405s(enumC1451cArr);
        }

        private EnumC1451c(String str, int i) {
        }

        public static EnumC1451c valueOf(String str) {
            return (EnumC1451c) Enum.valueOf(EnumC1451c.class, str);
        }

        public static EnumC1451c[] values() {
            return (EnumC1451c[]) $VALUES.clone();
        }
    }

    static {
        new C1449a(null);
        C11493ip2.f49568a.getClass();
        f16518r = C11493ip2.m31334a(24);
    }

    public Vr2(C9986Ys0 c9986Ys0, Activity activity, C10525ct0 c10525ct0, InterfaceC8894Em0 interfaceC8894Em0, InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC9110Im0 interfaceC9110Im0) {
        AbstractC10379bz0.m10865q(c9986Ys0, "message");
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(c10525ct0, "messageContent");
        AbstractC10379bz0.m10865q(interfaceC8894Em0, "_lifecycle");
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC9110Im0, "_promptFactory");
        this.f16519a = c9986Ys0;
        this.f16520b = activity;
        this.f16521c = c10525ct0;
        this.f16522d = interfaceC8894Em0;
        this.f16523e = interfaceC9864Wl0;
        this.f16524f = interfaceC9110Im0;
        this.f16525g = new C11537j41();
        this.f16530l = new Object();
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0081, code lost:
    
        if (((com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r9).m25000j(r1) == r2) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m7755b(p000.Vr2 r8, p000.AbstractC0017AF r9) {
        /*
            r8.getClass()
            Ti2 r0 = p000.Ti2.f14964a
            boolean r1 = r9 instanceof p000.Yr2
            if (r1 == 0) goto L18
            r1 = r9
            Yr2 r1 = (p000.Yr2) r1
            int r2 = r1.f18859j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f18859j = r2
            goto L1d
        L18:
            Yr2 r1 = new Yr2
            r1.<init>(r8, r9)
        L1d:
            java.lang.Object r9 = r1.f18857h
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f18859j
            r4 = 3
            r5 = 1
            r6 = 2
            r7 = 0
            if (r3 == 0) goto L4a
            if (r3 == r5) goto L46
            if (r3 == r6) goto L40
            if (r3 != r4) goto L38
            Lc1 r8 = r1.f18856g
            Vr2 r1 = r1.f18855f
            p000.AbstractC13426uh0.m34954S(r9)
            goto Lb4
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L40:
            Vr2 r8 = r1.f18855f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L84
        L46:
            p000.AbstractC13426uh0.m34954S(r9)
            return r0
        L4a:
            p000.AbstractC13426uh0.m34954S(r9)
            st0 r9 = r8.f16527i
            boolean r3 = r8.f16531m
            if (r3 != 0) goto Lc0
            if (r9 == 0) goto Lc0
            Lc1 r3 = r8.f16526h
            if (r3 != 0) goto L5b
            goto Lc0
        L5b:
            Vr2$c r9 = r9.f57305l
            Vr2$c r3 = p000.Vr2.EnumC1451c.FULL_SCREEN
            if (r9 != r3) goto L70
            ct0 r9 = r8.f16521c
            boolean r9 = r9.f42871d
            if (r9 != 0) goto L70
            r1.f18859j = r5
            java.lang.Object r8 = r8.m7763j(r7, r1)
            if (r8 != r2) goto Lc0
            goto Lb1
        L70:
            java.lang.String r9 = "In app message new activity, calculate height and show "
            p000.PS0.m5634a(r9, r7)
            Wl0 r9 = r8.f16523e
            r1.f18855f = r8
            r1.f18859j = r6
            com.onesignal.core.internal.application.impl.a r9 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r9
            java.lang.Object r9 = r9.m25000j(r1)
            if (r9 != r2) goto L84
            goto Lb1
        L84:
            Lc1 r9 = r8.f16526h
            boolean r3 = r8.f16531m
            if (r3 != 0) goto Lc0
            if (r9 != 0) goto L8d
            goto Lc0
        L8d:
            android.app.Activity r3 = r8.f16520b
            r8.m7761h(r3, r9)
            ct0 r3 = r8.f16521c
            boolean r3 = r3.f42871d
            if (r3 == 0) goto Lb6
            r1.f18855f = r8
            r1.f18856g = r9
            r1.f18859j = r4
            AP r3 = p000.AbstractC0624JU.f7176a
            qj0 r3 = p000.AbstractC11925lV0.f51611a
            hs2 r4 = new hs2
            r4.<init>(r8, r7)
            java.lang.Object r1 = p000.AbstractC13263th0.m34711c0(r3, r4, r1)
            if (r1 != r2) goto Lae
            goto Laf
        Lae:
            r1 = r0
        Laf:
            if (r1 != r2) goto Lb2
        Lb1:
            return r2
        Lb2:
            r1 = r8
            r8 = r9
        Lb4:
            r9 = r8
            r8 = r1
        Lb6:
            Cc0 r1 = new Cc0
            r1.<init>(r8, r5)
            java.lang.String r8 = "getPageMetaData()"
            r9.evaluateJavascript(r8, r1)
        Lc0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Vr2.m7755b(Vr2, AF):java.lang.Object");
    }

    /* renamed from: c */
    public static String m7756c(String str) {
        if (str == null || str.length() == 0) {
            return "<empty>";
        }
        String m1731r0 = E12.m1731r0(E12.m1731r0(str, '\n', ' '), '\r', ' ');
        return m1731r0.length() <= 200 ? m1731r0 : AbstractC13814x12.m35625k1(200, m1731r0).concat("…");
    }

    /* renamed from: g */
    public static void m7757g(C10525ct0 c10525ct0, Activity activity) {
        AbstractC10379bz0.m10865q(c10525ct0, "content");
        AbstractC10379bz0.m10865q(activity, "activity");
        String str = c10525ct0.f42868a;
        C11493ip2.f49568a.getClass();
        int[] m31335b = C11493ip2.m31335b(activity);
        c10525ct0.f42868a = AbstractC0804Lz.m4593j(str, String.format("\n\n<script>\n    setSafeAreaInsets(%s);\n</script>", Arrays.copyOf(new Object[]{String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", Arrays.copyOf(new Object[]{Integer.valueOf(m31335b[0]), Integer.valueOf(m31335b[1]), Integer.valueOf(m31335b[2]), Integer.valueOf(m31335b[3])}, 4))}, 1)));
    }

    @Override // p000.InterfaceC9702Tl0
    /* renamed from: a */
    public final void mo77a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        String str = this.f16528j;
        this.f16520b = activity;
        this.f16528j = activity.getLocalClassName();
        PS0.m5634a("In app message activity available currentActivityName: " + this.f16528j + " lastActivityName: " + str, null);
        LV1.m4382g0(new C10850es2(str, this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7758d(p000.AbstractC0017AF r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p000.C10360bs2
            if (r0 == 0) goto L13
            r0 = r7
            bs2 r0 = (p000.C10360bs2) r0
            int r1 = r0.f22075i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22075i = r1
            goto L18
        L13:
            bs2 r0 = new bs2
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f22073g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f22075i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Vr2 r0 = r0.f22072f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L64
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r6.f16530l
            monitor-enter(r7)
            boolean r2 = r6.f16531m     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L41
            Ti2 r0 = p000.Ti2.f14964a     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r7)
            return r0
        L3f:
            r0 = move-exception
            goto L6a
        L41:
            r6.f16531m = r3     // Catch: java.lang.Throwable -> L3f
            r6.f16534p = r3     // Catch: java.lang.Throwable -> L3f
            st0 r2 = r6.f16527i     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r7)
            Em0 r7 = r6.f16522d
            Ys0 r4 = r6.f16519a
            Rl0 r7 = (p000.C9594Rl0) r7
            Pl0 r5 = new Pl0
            r5.<init>(r4)
            r7.m2065a(r5)
            if (r2 == 0) goto L63
            r0.f22072f = r6
            r0.f22075i = r3
            java.lang.Object r7 = r2.m34457e(r0)
            if (r7 != r1) goto L63
            return r1
        L63:
            r0 = r6
        L64:
            r0.m7759e()
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        L6a:
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Vr2.m7758d(AF):java.lang.Object");
    }

    /* renamed from: e */
    public final void m7759e() {
        YE1 ye1 = new YE1();
        synchronized (this.f16530l) {
            this.f16531m = true;
            this.f16534p = true;
            if (this.f16532n) {
                return;
            }
            this.f16532n = true;
            boolean z = this.f16533o;
            this.f16533o = true;
            ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f16523e).m24996f(this);
            ye1.f18428a = this.f16527i;
            this.f16527i = null;
            C9253Lc1 c9253Lc1 = this.f16526h;
            this.f16526h = null;
            C9716Ts0 c9716Ts0 = this.f16535q;
            this.f16535q = null;
            if (ye1.f18428a != null) {
                C10687ds2 c10687ds2 = new C10687ds2(ye1);
                AndroidUtils.f38450a.getClass();
                if (AbstractC10379bz0.m10859k(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                    c10687ds2.invoke();
                } else {
                    new Handler(Looper.getMainLooper()).post(new Zn2(c10687ds2));
                }
            }
            if (c9253Lc1 != null) {
                C10197as2 c10197as2 = new C10197as2(c9253Lc1);
                AndroidUtils.f38450a.getClass();
                if (AbstractC10379bz0.m10859k(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                    c10197as2.invoke();
                } else {
                    new Handler(Looper.getMainLooper()).post(new Zn2(c10197as2));
                }
            }
            if (!z) {
                ((C9594Rl0) this.f16522d).m2065a(new C9378Nl0(this.f16519a));
            }
            if (c9716Ts0 != null) {
                c9716Ts0.invoke();
            }
        }
    }

    /* renamed from: f */
    public final int m7760f(Activity activity, JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("rect");
        int optInt = optJSONObject != null ? optJSONObject.optInt("height", -1) : -1;
        if (optInt < 0) {
            PS0.m5640g("pageRectToViewHeight could not get page height (missing/invalid 'rect.height'); snippet=" + m7756c(jSONObject.toString()), null);
            return -1;
        }
        C11493ip2 c11493ip2 = C11493ip2.f49568a;
        c11493ip2.getClass();
        int m31334a = C11493ip2.m31334a(optInt);
        PS0.m5634a("getPageHeightData:pxHeight: " + m31334a, null);
        int i = this.f16521c.f42871d ? 0 : f16518r * 2;
        c11493ip2.getClass();
        int m31336c = C11493ip2.m31336c(activity) - i;
        if (m31334a <= m31336c) {
            return m31334a;
        }
        PS0.m5634a("getPageHeightData:pxHeight is over screen max: " + m31336c, null);
        return m31336c;
    }

    /* renamed from: h */
    public final void m7761h(Activity activity, C9253Lc1 c9253Lc1) {
        int width;
        C10525ct0 c10525ct0 = this.f16521c;
        boolean z = c10525ct0.f42871d;
        int i = f16518r;
        if (z) {
            C11493ip2.f49568a.getClass();
            AbstractC10379bz0.m10865q(activity, "activity");
            View decorView = activity.getWindow().getDecorView();
            AbstractC10379bz0.m10864p(decorView, "getDecorView(...)");
            width = decorView.getWidth();
        } else {
            C11493ip2.f49568a.getClass();
            AbstractC10379bz0.m10865q(activity, "activity");
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            width = rect.width() - (i * 2);
        }
        int i2 = c10525ct0.f42871d ? 0 : i * 2;
        C11493ip2.f49568a.getClass();
        c9253Lc1.layout(0, 0, width, C11493ip2.m31336c(activity) - i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7762i(android.app.Activity r8, java.lang.String r9, boolean r10, p000.AbstractC0017AF r11) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Vr2.m7762i(android.app.Activity, java.lang.String, boolean, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0111, code lost:
    
        if (r15 == r2) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:21:0x004c, B:22:0x0114, B:39:0x0061, B:41:0x00f2, B:43:0x00f6, B:46:0x00fe), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe A[Catch: all -> 0x0051, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:21:0x004c, B:22:0x0114, B:39:0x0061, B:41:0x00f2, B:43:0x00f6, B:46:0x00fe), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.Object] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7763j(java.lang.Integer r14, p000.AbstractC0017AF r15) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Vr2.m7763j(java.lang.Integer, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC9702Tl0
    public final void onActivityStopped(Activity activity) {
        C13136st0 c13136st0;
        AbstractC10379bz0.m10865q(activity, "activity");
        PS0.m5634a(AbstractC13977y12.m35973e0("\n            In app message activity stopped, cleaning views, currentActivityName: " + this.f16528j + "\n            activity: " + this.f16520b + "\n            messageView: " + this.f16527i + "\n            "), null);
        if (!AbstractC10379bz0.m10859k(activity.getLocalClassName(), this.f16528j) || (c13136st0 = this.f16527i) == null) {
            return;
        }
        c13136st0.m34460h();
    }
}
