package io.sentry.android.core;

import android.content.Context;
import android.content.Intent;
import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.protocol.C7301q;
import io.sentry.util.C7385a;
import p000.C0990Op;
import p000.C13535vJ1;

/* renamed from: io.sentry.android.core.Y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6931Y {

    /* renamed from: i */
    public static volatile C6931Y f47844i;

    /* renamed from: j */
    public static final C7385a f47845j = new C7385a();

    /* renamed from: a */
    public final Context f47846a;

    /* renamed from: b */
    public final SentryAndroidOptions f47847b;

    /* renamed from: c */
    public final C6926T f47848c;

    /* renamed from: d */
    public final Boolean f47849d;

    /* renamed from: e */
    public final C13535vJ1 f47850e;

    /* renamed from: f */
    public final C0990Op f47851f;

    /* renamed from: g */
    public final C7301q f47852g;

    /* renamed from: h */
    public final Long f47853h;

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0119, code lost:
    
        if (r6 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x011c, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a1  */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C6931Y(android.content.Context r17, io.sentry.android.core.SentryAndroidOptions r18) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C6931Y.<init>(android.content.Context, io.sentry.android.core.SentryAndroidOptions):void");
    }

    /* renamed from: b */
    public static Float m30790b(Intent intent, C6864U2 c6864u2) {
        try {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Throwable th) {
            c6864u2.getLogger().mo30504f(EnumC7361t2.ERROR, "Error getting device battery level.", th);
            return null;
        }
    }

    /* renamed from: c */
    public static C6931Y m30791c(Context context, SentryAndroidOptions sentryAndroidOptions) {
        if (f47844i == null) {
            C7385a c7385a = f47845j;
            c7385a.m31259c();
            try {
                if (f47844i == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    f47844i = new C6931Y(context, sentryAndroidOptions);
                }
                c7385a.close();
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return f47844i;
    }

    /* renamed from: d */
    public static Boolean m30792d(Intent intent, C6864U2 c6864u2) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z = true;
            if (intExtra != 1 && intExtra != 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Throwable th) {
            c6864u2.getLogger().mo30504f(EnumC7361t2.ERROR, "Error getting device charging state.", th);
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:0|1|(1:3)|4|5|6|(1:(22:9|(3:144|145|146)|11|(1:13)|14|15|16|(1:18)|19|20|21|(2:23|(2:25|(10:27|28|(3:131|132|133)|30|(1:32)|33|(1:35)|36|(12:40|(1:42)(1:128)|(6:44|45|46|(2:48|49)|51|49)|54|(1:(1:57)(1:126))(1:127)|58|(1:61)|62|(7:64|65|66|67|68|69|70)|(7:78|79|80|(4:(1:83)(1:120)|84|(3:86|(1:(1:114)(2:117|96))(2:88|89)|90)|118)(1:121)|119|113|(6:100|101|102|103|104|105))|123|(1:125))|129)))|137|28|(0)|30|(0)|33|(0)|36|(13:38|40|(0)(0)|(0)|54|(0)(0)|58|(1:61)|62|(0)|(0)|123|(0))|129)(1:150))(1:152)|151|(0)|11|(0)|14|15|16|(0)|19|20|21|(0)|137|28|(0)|30|(0)|33|(0)|36|(0)|129|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x00dd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x00de, code lost:
    
        r8.getLogger().mo30503d(io.sentry.EnumC7361t2.ERROR, r0, "Error getting the device's boot time.", new java.lang.Object[0]);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x00a3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x00a4, code lost:
    
        r4.mo30504f(io.sentry.EnumC7361t2.ERROR, "Error getting DisplayMetrics.", r0);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0289, code lost:
    
        r15 = new android.os.StatFs(r4.getPath());
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0248  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.protocol.C7289h m30793a(boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C6931Y.m30793a(boolean, boolean):io.sentry.protocol.h");
    }
}
