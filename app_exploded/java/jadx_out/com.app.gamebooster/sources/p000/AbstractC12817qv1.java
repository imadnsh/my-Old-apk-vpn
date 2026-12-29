package p000;

import com.google.firebase.messaging.FirebaseMessaging;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: qv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC12817qv1 implements InterfaceC8898Eo0, InterfaceC8952Fo0 {

    /* renamed from: d */
    public static final /* synthetic */ int f55854d = 0;

    /* renamed from: a */
    public final InterfaceC12297nm0 f55855a;

    /* renamed from: b */
    public final C7875pD f55856b;

    /* renamed from: c */
    public final C10491ci0 f55857c;

    /* renamed from: qv1$a */
    public static final class C7991a {
        public /* synthetic */ C7991a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7991a() {
        }
    }

    static {
        new C7991a(null);
    }

    public AbstractC12817qv1(InterfaceC12297nm0 interfaceC12297nm0, C7875pD c7875pD, C10491ci0 c10491ci0) {
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(c10491ci0, "_upgradePrompt");
        this.f55855a = interfaceC12297nm0;
        this.f55856b = c7875pD;
        this.f55857c = c10491ci0;
    }

    @Override // p000.InterfaceC8952Fo0
    /* renamed from: a */
    public final Object mo2387a(String str) {
        throw new Exception("Google has no callback mechanism for push registration!");
    }

    @Override // p000.InterfaceC8898Eo0
    /* renamed from: b */
    public final Object mo2006b(InterfaceC8489yF interfaceC8489yF) {
        C7875pD c7875pD = this.f55856b;
        if (!((C7791oD) c7875pD.m32482a()).isInitializedWithRemote()) {
            return new C8844Do0(null, K22.FIREBASE_FCM_INIT_ERROR);
        }
        try {
            String str = FirebaseMessaging.INSTANCE_ID_SCOPE;
            String googleProjectNumber = ((C7791oD) c7875pD.m32482a()).getGoogleProjectNumber();
            try {
                AbstractC10379bz0.m10862n(googleProjectNumber);
                Float.parseFloat(googleProjectNumber);
                String googleProjectNumber2 = ((C7791oD) c7875pD.m32482a()).getGoogleProjectNumber();
                AbstractC10379bz0.m10862n(googleProjectNumber2);
                return m33728e(googleProjectNumber2, (AbstractC0017AF) interfaceC8489yF);
            } catch (Throwable unused) {
                PS0.m5640g("Missing Google Project number!\nPlease enter a Google Project number / Sender ID on under App Settings > Android > Configuration on the OneSignal dashboard.", null);
                return new C8844Do0(null, K22.INVALID_FCM_SENDER_ID);
            }
        } catch (ClassNotFoundException unused2) {
            PS0.m5640g("The Firebase FCM library is missing! Please make sure to include it in your project.", null);
            return new C8844Do0(null, K22.MISSING_FIREBASE_FCM_LIBRARY);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33726c(java.lang.String r7, int r8, p000.AbstractC0017AF r9) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12817qv1.m33726c(java.lang.String, int, AF):java.lang.Object");
    }

    /* renamed from: d */
    public abstract String mo33727d(String str);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33728e(java.lang.String r7, p000.AbstractC0017AF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.C13143sv1
            if (r0 == 0) goto L13
            r0 = r8
            sv1 r0 = (p000.C13143sv1) r0
            int r1 = r0.f57365i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57365i = r1
            goto L18
        L13:
            sv1 r0 = new sv1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f57363g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f57365i
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 == r3) goto L37
            if (r2 != r4) goto L2f
            qv1 r7 = r0.f57362f
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L2d
            goto L6c
        L2d:
            r8 = move-exception
            goto L7d
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            qv1 r7 = r0.f57362f
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L2d
            goto L58
        L3d:
            p000.AbstractC13426uh0.m34954S(r8)
            nm0 r8 = r6.f55855a     // Catch: java.lang.Throwable -> L5b
            gT r8 = (p000.C6630gT) r8     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "com.google.android.gms"
            boolean r8 = r8.m29775b(r2)     // Catch: java.lang.Throwable -> L7b
            if (r8 == 0) goto L5e
            r0.f57362f = r6     // Catch: java.lang.Throwable -> L5b
            r0.f57365i = r3     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r8 = r6.m33729f(r7, r0)     // Catch: java.lang.Throwable -> L5b
            if (r8 != r1) goto L57
            goto L6a
        L57:
            r7 = r6
        L58:
            Do0 r8 = (p000.C8844Do0) r8     // Catch: java.lang.Throwable -> L2d
            return r8
        L5b:
            r8 = move-exception
        L5c:
            r7 = r6
            goto L7d
        L5e:
            ci0 r7 = r6.f55857c     // Catch: java.lang.Throwable -> L5b
            r0.f57362f = r6     // Catch: java.lang.Throwable -> L5b
            r0.f57365i = r4     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r7 = r7.m11128a(r0)     // Catch: java.lang.Throwable -> L5b
            if (r7 != r1) goto L6b
        L6a:
            return r1
        L6b:
            r7 = r6
        L6c:
            java.lang.String r8 = "'Google Play services' app not installed or disabled on the device."
            p000.PS0.m5640g(r8, r5)     // Catch: java.lang.Throwable -> L2d
            Do0 r8 = new Do0     // Catch: java.lang.Throwable -> L2d
            K22 r0 = p000.K22.OUTDATED_GOOGLE_PLAY_SERVICES_APP     // Catch: java.lang.Throwable -> L2d
            r8.<init>(r5, r0)     // Catch: java.lang.Throwable -> L2d
            return r8
        L79:
            r8 = r7
            goto L5c
        L7b:
            r7 = move-exception
            goto L79
        L7d:
            r7.getClass()
            java.lang.String r7 = "Could not register with FCM due to an issue with your AndroidManifest.xml or with 'Google Play services'."
            p000.PS0.m5640g(r7, r8)
            Do0 r7 = new Do0
            K22 r8 = p000.K22.FIREBASE_FCM_INIT_ERROR
            r7.<init>(r5, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12817qv1.m33728e(java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        if (p000.FB1.m2152Y((r10 + 1) * 10000, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0074 -> B:11:0x0077). Please report as a decompilation issue!!! */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33729f(java.lang.String r10, p000.AbstractC0017AF r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof p000.C13306tv1
            if (r0 == 0) goto L13
            r0 = r11
            tv1 r0 = (p000.C13306tv1) r0
            int r1 = r0.f58078k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f58078k = r1
            goto L18
        L13:
            tv1 r0 = new tv1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f58076i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f58078k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            int r10 = r0.f58075h
            java.lang.String r2 = r0.f58074g
            qv1 r5 = r0.f58073f
            p000.AbstractC13426uh0.m34954S(r11)
            goto L77
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            int r10 = r0.f58075h
            java.lang.String r2 = r0.f58074g
            qv1 r5 = r0.f58073f
            p000.AbstractC13426uh0.m34954S(r11)
            goto L5e
        L42:
            p000.AbstractC13426uh0.m34954S(r11)
            r11 = 0
            r2 = r9
        L47:
            r5 = 5
            if (r11 >= r5) goto L7c
            r0.f58073f = r2
            r0.f58074g = r10
            r0.f58075h = r11
            r0.f58078k = r4
            java.lang.Object r5 = r2.m33726c(r10, r11, r0)
            if (r5 != r1) goto L59
            goto L76
        L59:
            r8 = r2
            r2 = r10
            r10 = r11
            r11 = r5
            r5 = r8
        L5e:
            Do0 r11 = (p000.C8844Do0) r11
            if (r11 == 0) goto L63
            return r11
        L63:
            int r11 = r10 + 1
            int r11 = r11 * 10000
            long r6 = (long) r11
            r0.f58073f = r5
            r0.f58074g = r2
            r0.f58075h = r10
            r0.f58078k = r3
            java.lang.Object r11 = p000.FB1.m2152Y(r6, r0)
            if (r11 != r1) goto L77
        L76:
            return r1
        L77:
            int r11 = r10 + 1
            r10 = r2
            r2 = r5
            goto L47
        L7c:
            Do0 r10 = new Do0
            r11 = 0
            K22 r0 = p000.K22.FIREBASE_FCM_INIT_ERROR
            r10.<init>(r11, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12817qv1.m33729f(java.lang.String, AF):java.lang.Object");
    }
}
