package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import androidx.media3.common.C1848C;
import com.ironsource.C5126m4;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KS0 implements InterfaceC11974ln0 {

    /* renamed from: z */
    public static final long f7923z;

    /* renamed from: a */
    public final InterfaceC13254te0 f7924a;

    /* renamed from: b */
    public final String f7925b;

    /* renamed from: c */
    public final String f7926c;

    /* renamed from: d */
    public final Context f7927d;

    /* renamed from: e */
    public final InterfaceC13254te0 f7928e;

    /* renamed from: f */
    public final CS0 f7929f;

    /* renamed from: g */
    public final String f7930g;

    /* renamed from: h */
    public final String f7931h;

    /* renamed from: i */
    public final String f7932i;

    /* renamed from: j */
    public final String f7933j;

    /* renamed from: k */
    public final String f7934k;

    /* renamed from: l */
    public final String f7935l;

    /* renamed from: m */
    public final String f7936m;

    /* renamed from: n */
    public final String f7937n;

    /* renamed from: o */
    public final String f7938o;

    /* renamed from: p */
    public final String f7939p;

    /* renamed from: q */
    public final Map f7940q;

    /* renamed from: r */
    public final C13497v42 f7941r;

    /* renamed from: s */
    public final C13497v42 f7942s;

    /* renamed from: t */
    public final C13497v42 f7943t;

    /* renamed from: u */
    public final C13497v42 f7944u;

    /* renamed from: v */
    public final long f7945v;

    /* renamed from: w */
    public final C13497v42 f7946w;

    /* renamed from: x */
    public final C13497v42 f7947x;

    /* renamed from: y */
    public final String f7948y;

    /* renamed from: KS0$a */
    public static final class C0698a {
        public /* synthetic */ C0698a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0698a() {
        }
    }

    /* renamed from: KS0$b */
    public static final class C0699b extends EI0 implements InterfaceC13254te0 {
        public C0699b() {
            super(0);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x002d A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #0 {Exception -> 0x0032, blocks: (B:3:0x0008, B:7:0x002d, B:12:0x0010, B:14:0x001c), top: B:2:0x0008 }] */
        @Override // p000.InterfaceC13254te0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invoke() {
            /*
                r5 = this;
                KS0 r0 = p000.KS0.this
                CS0 r0 = r0.f7929f
                r0.getClass()
                r1 = 0
                org.json.JSONObject r2 = r0.m1187b()     // Catch: java.lang.Exception -> L32
                if (r2 != 0) goto L10
            Le:
                r3 = r1
                goto L2b
            L10:
                DS0 r3 = new p000.L31() { // from class: DS0
                    static {
                        /*
                            DS0 r0 = new DS0
                            r0.<init>()
                            
                            // error: 0x0005: SPUT (r0 I:DS0) DS0.b DS0
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.DS0.<clinit>():void");
                    }

                    {
                        /*
                            r4 = this;
                            java.lang.String r0 = "getAppId()Ljava/lang/String;"
                            r1 = 0
                            java.lang.Class<oD> r2 = p000.C7791oD.class
                            java.lang.String r3 = "appId"
                            r4.<init>(r2, r3, r0, r1)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.DS0.<init>():void");
                    }

                    @Override // p000.L31, p000.IE0
                    /* renamed from: e */
                    public final void mo1513e(java.lang.Object r3, java.lang.Object r4) {
                        /*
                            r2 = this;
                            oD r3 = (p000.C7791oD) r3
                            java.lang.String r4 = (java.lang.String) r4
                            java.lang.String r0 = "appId"
                            r1 = 12
                            p000.Q01.m5820J(r3, r0, r4, r1)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.DS0.mo1513e(java.lang.Object, java.lang.Object):void");
                    }

                    @Override // p000.L31, p000.InterfaceC11241hF0
                    public final java.lang.Object get(java.lang.Object r1) {
                        /*
                            r0 = this;
                            oD r1 = (p000.C7791oD) r1
                            java.lang.String r1 = r1.getAppId()
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.DS0.get(java.lang.Object):java.lang.Object");
                    }
                }     // Catch: java.lang.Exception -> L32
                java.lang.String r4 = r3.getName()     // Catch: java.lang.Exception -> L32
                boolean r4 = r2.has(r4)     // Catch: java.lang.Exception -> L32
                if (r4 == 0) goto Le
                java.lang.String r3 = r3.getName()     // Catch: java.lang.Exception -> L32
                java.lang.String r3 = r2.getString(r3)     // Catch: java.lang.Exception -> L32
                int r4 = r3.length()     // Catch: java.lang.Exception -> L32
                if (r4 != 0) goto L2b
                goto Le
            L2b:
                if (r3 != 0) goto L34
                java.lang.String r0 = r0.m1188c(r2)     // Catch: java.lang.Exception -> L32
                return r0
            L32:
                r0 = move-exception
                goto L35
            L34:
                return r3
            L35:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Trying resolve the app Id"
                r2.<init>(r3)
                java.lang.String r0 = r0.getMessage()
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                p000.PS0.m5635b(r0, r1)
                java.lang.String r0 = "00000000-0000-4000-a000-000000000000"
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.KS0.C0699b.invoke():java.lang.Object");
        }
    }

    /* renamed from: KS0$c */
    public static final class C0700c extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public final /* synthetic */ LS0 f7950i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0700c(LS0 ls0) {
            super(0);
            this.f7950i = ls0;
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            String str = this.f7950i.f8690a;
            PS0.m5636c("OneSignal: Crash logs stored at: " + str, null);
            return str;
        }
    }

    /* renamed from: KS0$d */
    public static final class C0701d extends EI0 implements InterfaceC13254te0 {
        public C0701d() {
            super(0);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[Catch: Exception -> 0x0053, TryCatch #0 {Exception -> 0x0053, blocks: (B:3:0x0008, B:11:0x0028, B:13:0x0032, B:14:0x0036, B:16:0x0046, B:19:0x004e, B:23:0x0011, B:25:0x001d), top: B:2:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
        @Override // p000.InterfaceC13254te0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invoke() {
            /*
                r6 = this;
                KS0 r0 = p000.KS0.this
                CS0 r0 = r0.f7929f
                r0.getClass()
                r1 = 0
                org.json.JSONObject r0 = r0.m1187b()     // Catch: java.lang.Exception -> L53
                r2 = 0
                if (r0 != 0) goto L11
            Lf:
                r0 = r2
                goto L25
            L11:
                ES0 r3 = p000.ES0.f3405b     // Catch: java.lang.Exception -> L53
                java.lang.String r4 = r3.getName()     // Catch: java.lang.Exception -> L53
                boolean r4 = r0.has(r4)     // Catch: java.lang.Exception -> L53
                if (r4 == 0) goto Lf
                java.lang.String r3 = r3.getName()     // Catch: java.lang.Exception -> L53
                org.json.JSONObject r0 = r0.getJSONObject(r3)     // Catch: java.lang.Exception -> L53
            L25:
                if (r0 != 0) goto L28
                goto L53
            L28:
                fS0$a r3 = p000.EnumC10941fS0.Companion     // Catch: java.lang.Exception -> L53
                java.lang.String r4 = "logLevel"
                boolean r5 = r0.has(r4)     // Catch: java.lang.Exception -> L53
                if (r5 == 0) goto L36
                java.lang.String r2 = r0.getString(r4)     // Catch: java.lang.Exception -> L53
            L36:
                r3.getClass()     // Catch: java.lang.Exception -> L53
                fS0 r2 = p000.EnumC10941fS0.C6565a.m29428a(r2)     // Catch: java.lang.Exception -> L53
                java.lang.String r3 = "isEnabled"
                boolean r4 = r0.has(r3)     // Catch: java.lang.Exception -> L53
                r5 = 1
                if (r4 == 0) goto L4c
                boolean r0 = r0.optBoolean(r3, r5)     // Catch: java.lang.Exception -> L53
                if (r0 == 0) goto L53
            L4c:
                if (r2 == 0) goto L53
                fS0 r0 = p000.EnumC10941fS0.NONE     // Catch: java.lang.Exception -> L53
                if (r2 == r0) goto L53
                r1 = r5
            L53:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.KS0.C0701d.invoke():java.lang.Object");
        }
    }

    /* renamed from: KS0$e */
    public static final class C0702e extends EI0 implements InterfaceC13254te0 {
        public C0702e() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            CS0 cs0 = KS0.this.f7929f;
            cs0.getClass();
            try {
                SharedPreferences m1186a = cs0.m1186a();
                String string = m1186a != null ? m1186a.getString("MODEL_STORE_identity", null) : null;
                if (string != null && string.length() > 0) {
                    JSONArray jSONArray = new JSONArray(string);
                    if (jSONArray.length() > 0) {
                        JSONObject jSONObject = jSONArray.getJSONObject(0);
                        if (jSONObject.has("onesignal_id")) {
                            String string2 = jSONObject.getString("onesignal_id");
                            AbstractC10379bz0.m10862n(string2);
                            if (string2.length() > 0) {
                                C11645jm0.f50358a.getClass();
                                if (!C11645jm0.m31772b(string2)) {
                                    return string2;
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return null;
        }
    }

    /* renamed from: KS0$f */
    public static final class C0703f extends EI0 implements InterfaceC13254te0 {
        public C0703f() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            CS0 cs0 = KS0.this.f7929f;
            cs0.getClass();
            try {
                JSONObject m1187b = cs0.m1187b();
                FS0 fs0 = new L31() { // from class: FS0
                    @Override // p000.L31, p000.IE0
                    /* renamed from: e */
                    public final void mo1513e(Object obj, Object obj2) {
                        ((C7791oD) obj).m32955L((String) obj2);
                    }

                    @Override // p000.L31, p000.InterfaceC11241hF0
                    public final Object get(Object obj) {
                        return ((C7791oD) obj).getPushSubscriptionId();
                    }
                };
                if (m1187b == null || !m1187b.has(fs0.getName())) {
                    return null;
                }
                String string = m1187b.getString(fs0.getName());
                AbstractC10379bz0.m10862n(string);
                if (string.length() <= 0) {
                    return null;
                }
                C11645jm0.f50358a.getClass();
                if (C11645jm0.m31772b(string)) {
                    return null;
                }
                return string;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* renamed from: KS0$g */
    public static final class C0704g extends EI0 implements InterfaceC13254te0 {
        public C0704g() {
            super(0);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[Catch: Exception -> 0x0045, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0045, blocks: (B:3:0x0001, B:14:0x0041), top: B:2:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:5:0x0008, B:9:0x0026, B:11:0x0030, B:12:0x0036, B:22:0x0010, B:24:0x001c), top: B:4:0x0008 }] */
        @Override // p000.InterfaceC13254te0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invoke() {
            /*
                r5 = this;
                r0 = 0
                KS0 r1 = p000.KS0.this     // Catch: java.lang.Exception -> L45
                CS0 r1 = r1.f7929f     // Catch: java.lang.Exception -> L45
                r1.getClass()     // Catch: java.lang.Exception -> L45
                org.json.JSONObject r1 = r1.m1187b()     // Catch: java.lang.Exception -> L3e
                if (r1 != 0) goto L10
            Le:
                r1 = r0
                goto L24
            L10:
                ES0 r2 = p000.ES0.f3405b     // Catch: java.lang.Exception -> L3e
                java.lang.String r3 = r2.getName()     // Catch: java.lang.Exception -> L3e
                boolean r3 = r1.has(r3)     // Catch: java.lang.Exception -> L3e
                if (r3 == 0) goto Le
                java.lang.String r2 = r2.getName()     // Catch: java.lang.Exception -> L3e
                org.json.JSONObject r1 = r1.getJSONObject(r2)     // Catch: java.lang.Exception -> L3e
            L24:
                if (r1 == 0) goto L3e
                fS0$a r2 = p000.EnumC10941fS0.Companion     // Catch: java.lang.Exception -> L3e
                java.lang.String r3 = "logLevel"
                boolean r4 = r1.has(r3)     // Catch: java.lang.Exception -> L3e
                if (r4 == 0) goto L35
                java.lang.String r1 = r1.getString(r3)     // Catch: java.lang.Exception -> L3e
                goto L36
            L35:
                r1 = r0
            L36:
                r2.getClass()     // Catch: java.lang.Exception -> L3e
                fS0 r1 = p000.EnumC10941fS0.C6565a.m29428a(r1)     // Catch: java.lang.Exception -> L3e
                goto L3f
            L3e:
                r1 = r0
            L3f:
                if (r1 == 0) goto L45
                java.lang.String r0 = r1.name()     // Catch: java.lang.Exception -> L45
            L45:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.KS0.C0704g.invoke():java.lang.Object");
        }
    }

    static {
        new C0698a(null);
        f7923z = SystemClock.uptimeMillis();
    }

    public KS0(LS0 ls0, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(ls0, "config");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "featureManagerProvider");
        this.f7924a = interfaceC13254te0;
        this.f7925b = ls0.f8691b;
        this.f7926c = ls0.f8692c;
        Context context = ls0.f8693d;
        this.f7927d = context;
        this.f7928e = ls0.f8694e;
        this.f7929f = new CS0(context);
        this.f7930g = "android";
        C10157af1.f20200a.getClass();
        this.f7931h = C10157af1.m9308a();
        String str = Build.MANUFACTURER;
        AbstractC10379bz0.m10864p(str, "MANUFACTURER");
        this.f7932i = str;
        String str2 = Build.MODEL;
        AbstractC10379bz0.m10864p(str2, "MODEL");
        this.f7933j = str2;
        this.f7934k = C5126m4.f35738d;
        String str3 = Build.VERSION.RELEASE;
        AbstractC10379bz0.m10864p(str3, "RELEASE");
        this.f7935l = str3;
        String str4 = Build.ID;
        AbstractC10379bz0.m10864p(str4, "ID");
        this.f7936m = str4;
        this.f7937n = C10320bf1.f21917a;
        this.f7938o = C10320bf1.f21918b;
        this.f7939p = AI0.f141e.toString();
        this.f7940q = AbstractC0804Lz.m4599p("android_api_level", String.valueOf(Build.VERSION.SDK_INT));
        this.f7941r = AbstractC13019s81.m34078U(new C0699b());
        this.f7942s = AbstractC13019s81.m34078U(new C0702e());
        this.f7943t = AbstractC13019s81.m34078U(new C0703f());
        this.f7944u = AbstractC13019s81.m34078U(new C0700c(ls0));
        this.f7945v = C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS;
        this.f7946w = AbstractC13019s81.m34078U(new C0701d());
        this.f7947x = AbstractC13019s81.m34078U(new C0704g());
        this.f7948y = "https://api.onesignal.com/";
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r5.intValue() == 200) goto L42;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m4125a() {
        /*
            r8 = this;
            java.lang.String r0 = "unknown"
            te0 r1 = r8.f7928e     // Catch: java.lang.Exception -> L7b
            java.lang.String r2 = "background"
            java.lang.String r3 = "foreground"
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Exception -> L7b
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L7b
            if (r1 == 0) goto L1b
            boolean r0 = r1.booleanValue()     // Catch: java.lang.Exception -> L7b
            if (r0 == 0) goto L7a
            r2 = r3
            goto L7a
        L1b:
            android.content.Context r1 = r8.f7927d     // Catch: java.lang.Exception -> L7b
            if (r1 == 0) goto L7b
            java.lang.String r4 = "activity"
            java.lang.Object r1 = r1.getSystemService(r4)     // Catch: java.lang.Exception -> L7b
            boolean r4 = r1 instanceof android.app.ActivityManager     // Catch: java.lang.Exception -> L7b
            r5 = 0
            if (r4 == 0) goto L2d
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Exception -> L7b
            goto L2e
        L2d:
            r1 = r5
        L2e:
            if (r1 == 0) goto L35
            java.util.List r1 = r1.getRunningAppProcesses()     // Catch: java.lang.Exception -> L7b
            goto L36
        L35:
            r1 = r5
        L36:
            if (r1 == 0) goto L58
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Exception -> L7b
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L7b
        L3e:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Exception -> L7b
            if (r4 == 0) goto L54
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Exception -> L7b
            r6 = r4
            android.app.ActivityManager$RunningAppProcessInfo r6 = (android.app.ActivityManager.RunningAppProcessInfo) r6     // Catch: java.lang.Exception -> L7b
            int r6 = r6.pid     // Catch: java.lang.Exception -> L7b
            int r7 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L7b
            if (r6 != r7) goto L3e
            goto L55
        L54:
            r4 = r5
        L55:
            android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4     // Catch: java.lang.Exception -> L7b
            goto L59
        L58:
            r4 = r5
        L59:
            if (r4 == 0) goto L61
            int r1 = r4.importance     // Catch: java.lang.Exception -> L7b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L7b
        L61:
            if (r5 != 0) goto L64
            goto L6d
        L64:
            int r1 = r5.intValue()     // Catch: java.lang.Exception -> L7b
            r4 = 100
            if (r1 != r4) goto L6d
            goto L78
        L6d:
            if (r5 != 0) goto L70
            goto L7a
        L70:
            int r0 = r5.intValue()     // Catch: java.lang.Exception -> L7b
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L7a
        L78:
            r0 = r3
            goto L7b
        L7a:
            r0 = r2
        L7b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.KS0.m4125a():java.lang.String");
    }
}
