package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: ci0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10491ci0 {

    /* renamed from: d */
    public static final /* synthetic */ int f22716d = 0;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f22717a;

    /* renamed from: b */
    public final InterfaceC12297nm0 f22718b;

    /* renamed from: c */
    public final C7875pD f22719c;

    /* renamed from: ci0$a */
    public static final class C2036a {
        public /* synthetic */ C2036a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C2036a() {
        }
    }

    static {
        new C2036a(null);
    }

    public C10491ci0(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC12297nm0 interfaceC12297nm0, C7875pD c7875pD) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        this.f22717a = interfaceC9864Wl0;
        this.f22718b = interfaceC12297nm0;
        this.f22719c = c7875pD;
    }

    /* renamed from: a */
    public final Object m11128a(C13143sv1 c13143sv1) {
        boolean z;
        EnumC11971lm0 m29774a = ((C6630gT) this.f22718b).m29774a();
        EnumC11971lm0 enumC11971lm0 = EnumC11971lm0.Android;
        Ti2 ti2 = Ti2.f14964a;
        if (m29774a == enumC11971lm0) {
            try {
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f22717a).f38468e;
                AbstractC10379bz0.m10862n(context);
                PackageManager packageManager = context.getPackageManager();
                CharSequence loadLabel = packageManager.getPackageInfo("com.google.android.gms", 128).applicationInfo.loadLabel(packageManager);
                AbstractC10379bz0.m10863o(loadLabel, "null cannot be cast to non-null type kotlin.String");
                z = !((String) loadLabel).equals("Market");
            } catch (PackageManager.NameNotFoundException unused) {
                z = false;
            }
            if (z) {
                C7875pD c7875pD = this.f22719c;
                if (!((C7791oD) c7875pD.m32482a()).getDisableGMSMissingPrompt() && !((C7791oD) c7875pD.m32482a()).getUserRejectedGMSUpdate()) {
                    C0027AP c0027ap = AbstractC0624JU.f7176a;
                    Object m34711c0 = AbstractC13263th0.m34711c0(AbstractC11925lV0.f51611a, new C10818ei0(this, null), c13143sv1);
                    if (m34711c0 == EnumC1281TG.f14601a) {
                        return m34711c0;
                    }
                }
            }
        }
        return ti2;
    }
}
