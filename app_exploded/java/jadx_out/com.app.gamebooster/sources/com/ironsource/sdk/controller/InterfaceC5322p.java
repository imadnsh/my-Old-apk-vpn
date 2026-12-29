package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.C3327C4;
import com.ironsource.C5126m4;
import com.ironsource.C5201nd;
import com.ironsource.C5220od;
import com.ironsource.InterfaceC5004g;
import com.ironsource.InterfaceC5023h;
import com.ironsource.sdk.controller.InterfaceC5317k;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.sdk.controller.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC5322p {

    /* renamed from: com.ironsource.sdk.controller.p$b */
    public interface b {

        /* renamed from: com.ironsource.sdk.controller.p$b$a */
        public static final class a implements b {

            /* renamed from: a */
            private final C5220od f37564a;

            /* renamed from: b */
            private final InterfaceC5004g f37565b;

            public a(C5220od c5220od, InterfaceC5004g interfaceC5004g) {
                AbstractC10379bz0.m10865q(c5220od, "configurations");
                AbstractC10379bz0.m10865q(interfaceC5004g, "intentFactory");
                this.f37564a = c5220od;
                this.f37565b = interfaceC5004g;
            }

            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, C5666h.f41167f);
                p0.startActivity(p1);
            }

            @Override // com.ironsource.sdk.controller.InterfaceC5322p.b
            /* renamed from: a */
            public c mo23900a(Context context, C5201nd c5201nd) {
                AbstractC10379bz0.m10865q(context, "context");
                AbstractC10379bz0.m10865q(c5201nd, "openUrl");
                if (TextUtils.isEmpty(c5201nd.m23156d())) {
                    return new c.a("url is empty");
                }
                Intent mo21755a = this.f37565b.mo21755a();
                mo21755a.setData(Uri.parse(c5201nd.m23156d()));
                String m23155c = c5201nd.m23155c();
                if (m23155c != null && m23155c.length() != 0) {
                    mo21755a = mo21755a.setPackage(c5201nd.m23155c());
                    AbstractC10379bz0.m10864p(mo21755a, "setPackage(...)");
                }
                if (!(context instanceof Activity)) {
                    mo21755a = mo21755a.addFlags(this.f37564a.m23346c());
                }
                AbstractC10379bz0.m10864p(mo21755a, "run(...)");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, mo21755a);
                return c.b.f37572a;
            }
        }

        /* renamed from: com.ironsource.sdk.controller.p$b$b, reason: collision with other inner class name */
        public static final class C8643b implements b {

            /* renamed from: a */
            private final String f37566a;

            public C8643b(String str) {
                AbstractC10379bz0.m10865q(str, "method");
                this.f37566a = str;
            }

            @Override // com.ironsource.sdk.controller.InterfaceC5322p.b
            /* renamed from: a */
            public c mo23900a(Context context, C5201nd c5201nd) {
                AbstractC10379bz0.m10865q(context, "context");
                AbstractC10379bz0.m10865q(c5201nd, "openUrl");
                return new c.a(AbstractC8323vk.m35203n("method ", this.f37566a, " is unsupported"));
            }
        }

        /* renamed from: com.ironsource.sdk.controller.p$b$c */
        public static final class c implements b {

            /* renamed from: a */
            private final C5220od f37567a;

            /* renamed from: b */
            private final InterfaceC5023h f37568b;

            public c(C5220od c5220od, InterfaceC5023h interfaceC5023h) {
                AbstractC10379bz0.m10865q(c5220od, "configurations");
                AbstractC10379bz0.m10865q(interfaceC5023h, "intentFactory");
                this.f37567a = c5220od;
                this.f37568b = interfaceC5023h;
            }

            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, C5666h.f41167f);
                p0.startActivity(p1);
            }

            @Override // com.ironsource.sdk.controller.InterfaceC5322p.b
            /* renamed from: a */
            public c mo23900a(Context context, C5201nd c5201nd) {
                AbstractC10379bz0.m10865q(context, "context");
                AbstractC10379bz0.m10865q(c5201nd, "openUrl");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new OpenUrlActivity.C5306e(this.f37568b).m23759a(this.f37567a.m23346c()).m23760a(c5201nd.m23156d()).m23762b(true).m23763c(true).m23758a(context));
                return c.b.f37572a;
            }
        }

        /* renamed from: com.ironsource.sdk.controller.p$b$d */
        public static final class d implements b {

            /* renamed from: a */
            private final C5220od f37569a;

            /* renamed from: b */
            private final InterfaceC5023h f37570b;

            public d(C5220od c5220od, InterfaceC5023h interfaceC5023h) {
                AbstractC10379bz0.m10865q(c5220od, "configurations");
                AbstractC10379bz0.m10865q(interfaceC5023h, "intentFactory");
                this.f37569a = c5220od;
                this.f37570b = interfaceC5023h;
            }

            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, C5666h.f41167f);
                p0.startActivity(p1);
            }

            @Override // com.ironsource.sdk.controller.InterfaceC5322p.b
            /* renamed from: a */
            public c mo23900a(Context context, C5201nd c5201nd) {
                AbstractC10379bz0.m10865q(context, "context");
                AbstractC10379bz0.m10865q(c5201nd, "openUrl");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new OpenUrlActivity.C5306e(this.f37570b).m23759a(this.f37569a.m23346c()).m23760a(c5201nd.m23156d()).m23761a(this.f37569a.m23347d()).m23762b(true).m23758a(context));
                return c.b.f37572a;
            }
        }

        /* renamed from: a */
        c mo23900a(Context context, C5201nd c5201nd);
    }

    /* renamed from: com.ironsource.sdk.controller.p$c */
    public static abstract class c {

        /* renamed from: com.ironsource.sdk.controller.p$c$a */
        public static final class a extends c {

            /* renamed from: a */
            private final String f37571a;

            /* JADX WARN: Multi-variable type inference failed */
            public a() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* renamed from: a */
            public final String m23903a() {
                return this.f37571a;
            }

            /* renamed from: b */
            public final String m23904b() {
                return this.f37571a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && AbstractC10379bz0.m10859k(this.f37571a, ((a) obj).f37571a);
            }

            public int hashCode() {
                return this.f37571a.hashCode();
            }

            public String toString() {
                return AbstractC8323vk.m35203n("Error(errorMessage=", this.f37571a, ")");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(null);
                AbstractC10379bz0.m10865q(str, "errorMessage");
                this.f37571a = str;
            }

            /* renamed from: a */
            public final a m23902a(String str) {
                AbstractC10379bz0.m10865q(str, "errorMessage");
                return new a(str);
            }

            public /* synthetic */ a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? "" : str);
            }

            /* renamed from: a */
            public static /* synthetic */ a m23901a(a aVar, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = aVar.f37571a;
                }
                return aVar.m23902a(str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.p$c$b */
        public static final class b extends c {

            /* renamed from: a */
            public static final b f37572a = new b();

            private b() {
                super(null);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* renamed from: a */
    c mo23899a(Context context, C5201nd c5201nd);

    /* renamed from: com.ironsource.sdk.controller.p$a */
    public static final class a implements InterfaceC5322p {

        /* renamed from: a */
        private b f37563a;

        public a(String str, C5220od c5220od, InterfaceC5023h interfaceC5023h, InterfaceC5004g interfaceC5004g) {
            b aVar;
            AbstractC10379bz0.m10865q(str, "method");
            AbstractC10379bz0.m10865q(c5220od, "openUrlConfigurations");
            AbstractC10379bz0.m10865q(interfaceC5023h, "activityIntentFactory");
            AbstractC10379bz0.m10865q(interfaceC5004g, "actionIntentFactory");
            int hashCode = str.hashCode();
            if (hashCode == -1455867212) {
                if (str.equals(C5126m4.i.f35936M)) {
                    aVar = new b.a(c5220od, interfaceC5004g);
                }
                aVar = new b.C8643b(str);
            } else if (hashCode != 109770977) {
                if (hashCode == 1224424441 && str.equals(C5126m4.i.f35938N)) {
                    aVar = new b.d(c5220od, interfaceC5023h);
                }
                aVar = new b.C8643b(str);
            } else {
                if (str.equals(C5126m4.i.f35951X)) {
                    aVar = new b.c(c5220od, interfaceC5023h);
                }
                aVar = new b.C8643b(str);
            }
            this.f37563a = aVar;
        }

        @Override // com.ironsource.sdk.controller.InterfaceC5322p
        /* renamed from: a */
        public c mo23899a(Context context, C5201nd c5201nd) {
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(c5201nd, "openUrl");
            try {
                return this.f37563a.mo23900a(context, c5201nd);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                String message = e.getMessage();
                String message2 = (message == null || message.length() == 0) ? "" : e.getMessage();
                AbstractC10379bz0.m10862n(message2);
                return new c.a(message2);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String str, C5220od c5220od) {
            this(str, c5220od, new InterfaceC5317k.c(), new InterfaceC5317k.a());
            AbstractC10379bz0.m10865q(str, "method");
            AbstractC10379bz0.m10865q(c5220od, "openUrlConfigurations");
        }
    }
}
