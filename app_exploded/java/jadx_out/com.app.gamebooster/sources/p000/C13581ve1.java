package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: ve1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13581ve1 implements InterfaceC10839ep0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f59232a;

    /* renamed from: b */
    public final InterfaceC13115sm0 f59233b;

    /* renamed from: ve1$a */
    public static final class C8317a {
        public /* synthetic */ C8317a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C8317a() {
        }
    }

    static {
        new C8317a(null);
    }

    public C13581ve1(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC13115sm0 interfaceC13115sm0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "applicationService");
        AbstractC10379bz0.m10865q(interfaceC13115sm0, "featureManager");
        this.f59232a = interfaceC9864Wl0;
        this.f59233b = interfaceC13115sm0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [s00] */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* renamed from: a */
    public static final void m35181a(C13581ve1 c13581ve1, String str) {
        List list;
        c13581ve1.getClass();
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c13581ve1.f59232a).f38468e;
            AbstractC10379bz0.m10862n(context);
            String m8396C = Y51.m8396C(context);
            long currentTimeMillis = System.currentTimeMillis();
            File[] listFiles = new File(m8396C).listFiles();
            if (listFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : listFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                    }
                }
                list = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    String name = file2.getName();
                    AbstractC10379bz0.m10864p(name, "getName(...)");
                    long lastModified = file2.lastModified();
                    Long valueOf = Long.valueOf(lastModified);
                    if (lastModified <= 0) {
                        valueOf = null;
                    }
                    list.add(new C6618gH(name, valueOf, file2.length()));
                }
            } else {
                list = 0;
            }
            if (list == 0) {
                list = C12994s00.f56619a;
            }
            C7597lH.f51452a.getClass();
            PS0.m5636c(C7597lH.m32187b(str, m8396C, list, currentTimeMillis, C7597lH.f51453b), null);
        } catch (Throwable th) {
            GD0.m2539u(th, new StringBuilder("OneSignal: Crash storage inventory failed: "), th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m35182b(p000.C13581ve1 r7, p000.AbstractC0017AF r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof p000.C13744we1
            if (r0 == 0) goto L16
            r0 = r8
            we1 r0 = (p000.C13744we1) r0
            int r1 = r0.f59840j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f59840j = r1
            goto L1b
        L16:
            we1 r0 = new we1
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.f59838h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f59840j
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            oS0 r7 = r0.f59837g
            ve1 r0 = r0.f59836f
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L30
            r4 = r7
            r7 = r0
            goto L88
        L30:
            r8 = move-exception
            r4 = r7
            r7 = r0
            goto L92
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            p000.AbstractC13426uh0.m34954S(r8)
            Wl0 r8 = r7.f59232a
            com.onesignal.core.internal.application.impl.a r8 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r8
            android.content.Context r8 = r8.f38468e
            p000.AbstractC10379bz0.m10862n(r8)
            ye1 r2 = new ye1
            r2.<init>(r7)
            KS0 r8 = p000.Y51.m8429m(r8, r2)
            U9 r2 = new U9
            r2.<init>()
            Ye1 r4 = new Ye1
            xe1 r5 = new xe1
            r5.<init>(r8)
            r4.<init>(r2, r5)
            BS0 r5 = p000.BS0.f1069a
            r5.getClass()
            oS0 r4 = p000.BS0.m628a(r8, r4)
            d70 r5 = new d70     // Catch: java.lang.Throwable -> L91
            v42 r6 = r8.f7944u     // Catch: java.lang.Throwable -> L91
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L91
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L91
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L91
            SR0 r6 = new SR0     // Catch: java.lang.Throwable -> L91
            r6.<init>(r8, r4, r5, r2)     // Catch: java.lang.Throwable -> L91
            r0.f59836f = r7     // Catch: java.lang.Throwable -> L91
            r0.f59837g = r4     // Catch: java.lang.Throwable -> L91
            r0.f59840j = r3     // Catch: java.lang.Throwable -> L91
            java.lang.Object r8 = r6.m6714d(r0)     // Catch: java.lang.Throwable -> L91
            if (r8 != r1) goto L88
            return r1
        L88:
            r7.getClass()
            m35183c(r4)
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        L91:
            r8 = move-exception
        L92:
            r7.getClass()
            m35183c(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13581ve1.m35182b(ve1, AF):java.lang.Object");
    }

    /* renamed from: c */
    public static void m35183c(InterfaceC11648jn0 interfaceC11648jn0) {
        try {
            ((C12410oS0) interfaceC11648jn0).m32998f();
        } catch (Throwable th) {
            GD0.m2539u(th, new StringBuilder("OneSignal: Crash uploader telemetry failed to shut down: "), th);
        }
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        C11456id1.f47215a.getClass();
        if (C11456id1.f47216b) {
            C8663Ae1 c8663Ae1 = C8663Ae1.f381a;
            C14231ze1 c14231ze1 = new C14231ze1(this, null);
            c8663Ae1.getClass();
            C8663Ae1.m258b(c14231ze1);
        }
    }
}
