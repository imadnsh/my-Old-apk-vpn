package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* renamed from: Wb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9844Wb1 implements InterfaceC9544Qn0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f17038a;

    /* renamed from: b */
    public final InterfaceC8842Dn0 f17039b;

    /* renamed from: c */
    public final InterfaceC9490Pn0 f17040c;

    /* renamed from: d */
    public final InterfaceC10026Zl0 f17041d;

    /* renamed from: Wb1$a */
    public static final class C1499a {
        public /* synthetic */ C1499a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1499a() {
        }
    }

    static {
        new C1499a(null);
    }

    public C9844Wb1(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC8842Dn0 interfaceC8842Dn0, InterfaceC9490Pn0 interfaceC9490Pn0, InterfaceC10026Zl0 interfaceC10026Zl0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC8842Dn0, "_workManager");
        AbstractC10379bz0.m10865q(interfaceC9490Pn0, "_dataController");
        AbstractC10379bz0.m10865q(interfaceC10026Zl0, "_badgeCountUpdater");
        this.f17038a = interfaceC9864Wl0;
        this.f17039b = interfaceC8842Dn0;
        this.f17040c = interfaceC9490Pn0;
        this.f17041d = interfaceC10026Zl0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(11:5|6|7|(1:(1:(8:11|12|13|(3:16|(2:18|19)(1:21)|14)|22|23|24|25)(2:27|28))(2:29|30))(5:32|33|(1:35)(3:40|(1:42)|43)|36|(2:38|19)(1:39))|31|13|(1:14)|22|23|24|25))|46|6|7|(0)(0)|31|13|(1:14)|22|23|24|25) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x002e, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b4, code lost:
    
        p000.PS0.m5640g("Error restoring notification records! ", r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0095 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:12:0x002a, B:14:0x008f, B:16:0x0095, B:23:0x00ac, B:30:0x003b, B:31:0x0087, B:33:0x0048, B:36:0x0077, B:40:0x005e, B:42:0x0067), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7971a(p000.AbstractC0017AF r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof p000.C9898Xb1
            if (r0 == 0) goto L13
            r0 = r9
            Xb1 r0 = (p000.C9898Xb1) r0
            int r1 = r0.f17788j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17788j = r1
            goto L18
        L13:
            Xb1 r0 = new Xb1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f17786h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f17788j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.util.Iterator r2 = r0.f17785g
            Wb1 r4 = r0.f17784f
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L2e
            goto L8f
        L2e:
            r9 = move-exception
            goto Lb4
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L39:
            Wb1 r2 = r0.f17784f
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L2e
            goto L87
        L3f:
            p000.AbstractC13426uh0.m34954S(r9)
            java.lang.String r9 = "Restoring notifications"
            r2 = 0
            p000.PS0.m5636c(r9, r2)
            ta1 r9 = p000.C13243ta1.f57823a     // Catch: java.lang.Throwable -> L2e
            Wl0 r5 = r8.f17038a     // Catch: java.lang.Throwable -> L2e
            com.onesignal.core.internal.application.impl.a r5 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r5     // Catch: java.lang.Throwable -> L2e
            android.content.Context r5 = r5.f38468e     // Catch: java.lang.Throwable -> L2e
            p000.AbstractC10379bz0.m10862n(r5)     // Catch: java.lang.Throwable -> L2e
            r9.getClass()     // Catch: java.lang.Throwable -> L2e
            android.service.notification.StatusBarNotification[] r9 = p000.C13243ta1.m34656c(r5)     // Catch: java.lang.Throwable -> L2e
            int r5 = r9.length     // Catch: java.lang.Throwable -> L2e
            if (r5 != 0) goto L5e
            goto L77
        L5e:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2e
            r2.<init>()     // Catch: java.lang.Throwable -> L2e
            int r5 = r9.length     // Catch: java.lang.Throwable -> L2e
            r6 = 0
        L65:
            if (r6 >= r5) goto L77
            r7 = r9[r6]     // Catch: java.lang.Throwable -> L2e
            int r7 = r7.getId()     // Catch: java.lang.Throwable -> L2e
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L2e
            r2.add(r7)     // Catch: java.lang.Throwable -> L2e
            int r6 = r6 + 1
            goto L65
        L77:
            Pn0 r9 = r8.f17040c     // Catch: java.lang.Throwable -> L2e
            r0.f17784f = r8     // Catch: java.lang.Throwable -> L2e
            r0.f17788j = r4     // Catch: java.lang.Throwable -> L2e
            rb1 r9 = (p000.C12920rb1) r9     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r9.m33846g(r2, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L86
            goto Lab
        L86:
            r2 = r8
        L87:
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Throwable -> L2e
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L2e
            r4 = r2
            r2 = r9
        L8f:
            boolean r9 = r2.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto Lac
            java.lang.Object r9 = r2.next()     // Catch: java.lang.Throwable -> L2e
            On0 r9 = (p000.C9436On0) r9     // Catch: java.lang.Throwable -> L2e
            Yb1 r5 = p000.EnumC9952Yb1.SHADE_RESTORE     // Catch: java.lang.Throwable -> L2e
            r0.f17784f = r4     // Catch: java.lang.Throwable -> L2e
            r0.f17785g = r2     // Catch: java.lang.Throwable -> L2e
            r0.f17788j = r3     // Catch: java.lang.Throwable -> L2e
            r6 = 200(0xc8, float:2.8E-43)
            java.lang.Object r9 = r4.m7972b(r9, r5, r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L8f
        Lab:
            return r1
        Lac:
            Zl0 r9 = r4.f17041d     // Catch: java.lang.Throwable -> L2e
            Ml r9 = (p000.C0854Ml) r9     // Catch: java.lang.Throwable -> L2e
            r9.m4776b()     // Catch: java.lang.Throwable -> L2e
            goto Lb9
        Lb4:
            java.lang.String r0 = "Error restoring notification records! "
            p000.PS0.m5640g(r0, r9)
        Lb9:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9844Wb1.m7971a(AF):java.lang.Object");
    }

    /* renamed from: b */
    public final Object m7972b(C9436On0 c9436On0, EnumC9952Yb1 enumC9952Yb1, int i, AbstractC0017AF abstractC0017AF) {
        Object m2152Y;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f17038a).f38468e;
        AbstractC10379bz0.m10862n(context);
        ((NotificationGenerationWorkManager) this.f17039b).m25003a(context, c9436On0.f11130b, c9436On0.f11129a, new JSONObject(c9436On0.f11131c), c9436On0.f11132d, enumC9952Yb1);
        return (i <= 0 || (m2152Y = FB1.m2152Y((long) i, abstractC0017AF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : m2152Y;
    }
}
