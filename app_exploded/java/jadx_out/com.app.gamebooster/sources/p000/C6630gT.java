package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: gT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6630gT implements InterfaceC12297nm0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f45612a;

    /* renamed from: gT$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        new a(null);
    }

    public C6630gT(InterfaceC9864Wl0 interfaceC9864Wl0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        this.f45612a = interfaceC9864Wl0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:8|9|10|(5:12|13|14|15|(1:(2:25|26)(1:(2:28|29)(3:30|(2:36|37)|39)))(2:18|(2:20|21)(2:22|23)))|42|13|14|15|(0)|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.EnumC11971lm0 m29774a() {
        /*
            r8 = this;
            java.lang.String r0 = "com.google.android.gms"
            Wl0 r1 = r8.f45612a
            java.lang.String r2 = "com.amazon.device.messaging.ADM"
            java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> Lc
            lm0 r0 = p000.EnumC11971lm0.Fire
            return r0
        Lc:
            java.lang.String r2 = "com.huawei.hms.api.HuaweiApiAvailability"
            r3 = 0
            java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.String r4 = "com.huawei.agconnect.config.AGConnectServicesConfig"
            java.lang.Class.forName(r4)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.String r4 = "com.huawei.hms.aaid.HmsInstanceId"
            java.lang.Class.forName(r4)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.String r4 = "getInstance"
            r5 = 0
            java.lang.reflect.Method r4 = r2.getMethod(r4, r5)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.String r6 = "isHuaweiMobileServicesAvailable"
            java.lang.Class<android.content.Context> r7 = android.content.Context.class
            java.lang.Class[] r7 = new java.lang.Class[]{r7}     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.reflect.Method r2 = r2.getMethod(r6, r7)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.Object r4 = r4.invoke(r5, r5)     // Catch: java.lang.ClassNotFoundException -> L56
            r5 = r1
            com.onesignal.core.internal.application.impl.a r5 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r5     // Catch: java.lang.ClassNotFoundException -> L56
            android.content.Context r5 = r5.f38468e     // Catch: java.lang.ClassNotFoundException -> L56
            p000.AbstractC10379bz0.m10862n(r5)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.Object r2 = r2.invoke(r4, r5)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Int"
            p000.AbstractC10379bz0.m10863o(r2, r4)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.ClassNotFoundException -> L56
            int r2 = r2.intValue()     // Catch: java.lang.ClassNotFoundException -> L56
            if (r2 != 0) goto L56
            r2 = 1
            goto L57
        L56:
            r2 = r3
        L57:
            java.lang.String r3 = com.google.firebase.messaging.FirebaseMessaging.INSTANCE_ID_SCOPE     // Catch: java.lang.ClassNotFoundException -> L5d
            boolean r3 = r8.m29775b(r0)
        L5d:
            if (r3 == 0) goto L7b
            if (r2 == 0) goto L7b
            com.onesignal.core.internal.application.impl.a r1 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r1
            android.content.Context r0 = r1.f38468e
            p000.AbstractC10379bz0.m10862n(r0)
            com.onesignal.common.AndroidUtils r1 = com.onesignal.common.AndroidUtils.f38450a
            r1.getClass()
            java.lang.String r1 = "com.onesignal.preferHMS"
            boolean r0 = com.onesignal.common.AndroidUtils.m24980b(r0, r1)
            if (r0 == 0) goto L78
            lm0 r0 = p000.EnumC11971lm0.Huawei
            goto L7a
        L78:
            lm0 r0 = p000.EnumC11971lm0.Android
        L7a:
            return r0
        L7b:
            if (r3 == 0) goto L80
            lm0 r0 = p000.EnumC11971lm0.Android
            return r0
        L80:
            if (r2 == 0) goto L85
            lm0 r0 = p000.EnumC11971lm0.Huawei
            return r0
        L85:
            boolean r0 = r8.m29775b(r0)
            if (r0 == 0) goto L8e
            lm0 r0 = p000.EnumC11971lm0.Android
            return r0
        L8e:
            java.lang.String r0 = "com.huawei.hwid"
            boolean r0 = r8.m29775b(r0)
            if (r0 == 0) goto L99
            lm0 r0 = p000.EnumC11971lm0.Huawei
            goto L9b
        L99:
            lm0 r0 = p000.EnumC11971lm0.Android
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6630gT.m29774a():lm0");
    }

    /* renamed from: b */
    public final boolean m29775b(String str) {
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f45612a).f38468e;
            AbstractC10379bz0.m10862n(context);
            return context.getPackageManager().getPackageInfo(str, 128).applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
