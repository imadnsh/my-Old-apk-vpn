package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.ShortcutBadgeException;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Ml */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0854Ml implements InterfaceC10026Zl0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f9607a;

    /* renamed from: b */
    public final InterfaceC9328Mn0 f9608b;

    /* renamed from: c */
    public final InterfaceC11808km0 f9609c;

    /* renamed from: d */
    public final int f9610d;

    /* renamed from: e */
    public int f9611e;

    /* renamed from: Ml$a */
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

    public /* synthetic */ C0854Ml(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC9328Mn0 interfaceC9328Mn0, InterfaceC11808km0 interfaceC11808km0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC9864Wl0, interfaceC9328Mn0, interfaceC11808km0, i);
    }

    /* renamed from: a */
    public final boolean m4775a() {
        InterfaceC9864Wl0 interfaceC9864Wl0 = this.f9607a;
        int i = this.f9611e;
        if (i != -1) {
            return i == 1;
        }
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
            AbstractC10379bz0.m10862n(context);
            PackageManager packageManager = context.getPackageManager();
            Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
            AbstractC10379bz0.m10862n(context2);
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context2.getPackageName(), 128);
            AbstractC10379bz0.m10864p(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                this.f9611e = !"DISABLE".equals(bundle.getString("com.onesignal.BadgeCount")) ? 1 : 0;
            } else {
                this.f9611e = 1;
            }
        } catch (PackageManager.NameNotFoundException e) {
            this.f9611e = 0;
            PS0.m5635b("Error reading meta-data tag 'com.onesignal.BadgeCount'. Disabling badge setting.", e);
        }
        return this.f9611e == 1;
    }

    /* renamed from: b */
    public final void m4776b() {
        int i;
        if (m4775a()) {
            C13243ta1 c13243ta1 = C13243ta1.f57823a;
            ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f9607a;
            Context context = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
            AbstractC10379bz0.m10862n(context);
            c13243ta1.getClass();
            if (!C13243ta1.m34654a(context, null) || (i = this.f9610d) >= 26) {
                return;
            }
            if (i < 23) {
                WE1 we1 = new WE1();
                C8875Ec1 m4331a = ((C0760LK) this.f9609c).m4331a();
                String sb = ((C12594pb1) this.f9608b).m33316a().toString();
                C9004Gn0.f5239a.getClass();
                R81.m6217O(m4331a, "notification", null, sb, null, null, String.valueOf(C9004Gn0.f5240b), new C0919Nl(we1), Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
                m4777c(we1.f16818a);
                return;
            }
            Context context2 = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
            AbstractC10379bz0.m10862n(context2);
            int i2 = 0;
            for (StatusBarNotification statusBarNotification : C13243ta1.m34656c(context2)) {
                C13243ta1.f57823a.getClass();
                if (!C13243ta1.m34660g(statusBarNotification)) {
                    i2++;
                }
            }
            m4777c(i2);
        }
    }

    /* renamed from: c */
    public final void m4777c(int i) {
        if (m4775a() && this.f9610d < 26) {
            try {
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f9607a).f38468e;
                AbstractC10379bz0.m10862n(context);
                TT1.m7004a(i, context);
            } catch (ShortcutBadgeException unused) {
            }
        }
    }

    private C0854Ml(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC9328Mn0 interfaceC9328Mn0, InterfaceC11808km0 interfaceC11808km0, int i) {
        this.f9607a = interfaceC9864Wl0;
        this.f9608b = interfaceC9328Mn0;
        this.f9609c = interfaceC11808km0;
        this.f9610d = i;
        this.f9611e = -1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0854Ml(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC9328Mn0 interfaceC9328Mn0, InterfaceC11808km0 interfaceC11808km0) {
        this(interfaceC9864Wl0, interfaceC9328Mn0, interfaceC11808km0, Build.VERSION.SDK_INT);
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "applicationService");
        AbstractC10379bz0.m10865q(interfaceC9328Mn0, "queryHelper");
        AbstractC10379bz0.m10865q(interfaceC11808km0, "databaseProvider");
    }
}
