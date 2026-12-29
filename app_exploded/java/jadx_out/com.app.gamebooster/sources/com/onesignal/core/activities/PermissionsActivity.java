package com.onesignal.core.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.activity.ComponentActivity;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC6490eM;
import p000.AbstractC8161tH;
import p000.C11037g02;
import p000.C11160gn1;
import p000.C11323hn1;
import p000.C11486in1;
import p000.C12301nn1;
import p000.C12630pn1;
import p000.C12634po2;
import p000.C13286to2;
import p000.C90;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC12960ro2;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/onesignal/core/activities/PermissionsActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "com.onesignal.core"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PermissionsActivity extends ComponentActivity {

    /* renamed from: c */
    public static final /* synthetic */ int f38456c = 0;

    /* renamed from: b */
    public final C12634po2 f38457b = new C12634po2(IF1.f6249a.mo3768b(C12301nn1.class), new C5475b(this), new C5474a(this), new C5476c(null, this));

    /* renamed from: com.onesignal.core.activities.PermissionsActivity$a */
    public static final class C5474a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public final /* synthetic */ ComponentActivity f38458i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5474a(ComponentActivity componentActivity) {
            super(0);
            this.f38458i = componentActivity;
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            InterfaceC12960ro2 defaultViewModelProviderFactory = this.f38458i.getDefaultViewModelProviderFactory();
            AbstractC10379bz0.m10864p(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* renamed from: com.onesignal.core.activities.PermissionsActivity$b */
    public static final class C5475b extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public final /* synthetic */ ComponentActivity f38459i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5475b(ComponentActivity componentActivity) {
            super(0);
            this.f38459i = componentActivity;
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            C13286to2 viewModelStore = this.f38459i.getViewModelStore();
            AbstractC10379bz0.m10864p(viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    /* renamed from: com.onesignal.core.activities.PermissionsActivity$c */
    public static final class C5476c extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public final /* synthetic */ InterfaceC13254te0 f38460i;

        /* renamed from: j */
        public final /* synthetic */ ComponentActivity f38461j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5476c(InterfaceC13254te0 interfaceC13254te0, ComponentActivity componentActivity) {
            super(0);
            this.f38460i = interfaceC13254te0;
            this.f38461j = componentActivity;
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            AbstractC8161tH abstractC8161tH;
            InterfaceC13254te0 interfaceC13254te0 = this.f38460i;
            if (interfaceC13254te0 != null && (abstractC8161tH = (AbstractC8161tH) interfaceC13254te0.invoke()) != null) {
                return abstractC8161tH;
            }
            AbstractC8161tH defaultViewModelCreationExtras = this.f38461j.getDefaultViewModelCreationExtras();
            AbstractC10379bz0.m10864p(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m24989e(com.onesignal.core.activities.PermissionsActivity r5, android.os.Bundle r6, p000.AbstractC0017AF r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof p000.C10834en1
            if (r0 == 0) goto L16
            r0 = r7
            en1 r0 = (p000.C10834en1) r0
            int r1 = r0.f44406j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f44406j = r1
            goto L1b
        L16:
            en1 r0 = new en1
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f44404h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f44406j
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.String r5 = r0.f44403g
            com.onesignal.core.activities.PermissionsActivity r6 = r0.f44402f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L64
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            p000.AbstractC13426uh0.m34954S(r7)
            if (r6 == 0) goto Lbb
            java.lang.String r7 = "INTENT_EXTRA_CALLBACK_CLASS"
            java.lang.String r7 = r6.getString(r7)
            java.lang.Class.forName(r7)     // Catch: java.lang.ClassNotFoundException -> Laf
            java.lang.String r7 = "INTENT_EXTRA_PERMISSION_TYPE"
            java.lang.String r7 = r6.getString(r7)
            java.lang.String r2 = "INTENT_EXTRA_ANDROID_PERMISSION_STRING"
            java.lang.String r6 = r6.getString(r2)
            nn1 r2 = r5.m24990f()
            r0.f44402f = r5
            r0.f44403g = r6
            r0.f44406j = r3
            java.lang.Object r7 = r2.m32812b(r5, r7, r6, r0)
            if (r7 != r1) goto L61
            return r1
        L61:
            r4 = r6
            r6 = r5
            r5 = r4
        L64:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L79
            r6.finish()
            r5 = 2130772035(0x7f010043, float:1.7147177E38)
            r7 = 2130772036(0x7f010044, float:1.714718E38)
            r6.overridePendingTransition(r5, r7)
            goto Lbb
        L79:
            if (r5 == 0) goto Lbb
            nn1 r7 = r6.m24990f()
            g02 r7 = r7.f53451e
            java.lang.Object r0 = r7.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8e
            goto Lbb
        L8e:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1 = 0
            r7.m29682k(r1, r0)
            nn1 r7 = r6.m24990f()
            boolean r0 = p000.AbstractC6490eM.m29077n0(r6, r5)
            v42 r7 = r7.f53447a
            java.lang.Object r7 = r7.getValue()
            zH1 r7 = (p000.C14181zH1) r7
            r7.f61760c = r0
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r7 = 2
            p000.AbstractC6490eM.m29073l0(r6, r5, r7)
            goto Lbb
        Laf:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Could not find callback class for PermissionActivity: "
            java.lang.String r6 = p000.AbstractC8323vk.m35202m(r6, r7)
            r5.<init>(r6)
            throw r5
        Lbb:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.activities.PermissionsActivity.m24989e(com.onesignal.core.activities.PermissionsActivity, android.os.Bundle, AF):java.lang.Object");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, "com.onesignal", me);
        return super.dispatchTouchEvent(me);
    }

    /* renamed from: f */
    public final C12301nn1 m24990f() {
        return (C12301nn1) this.f38457b.getValue();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras() == null) {
            finish();
            overridePendingTransition(2130772035, 2130772036);
        } else {
            AbstractC13263th0.m34687G(C90.m1062N(this), null, null, new C11160gn1(this, null), 3);
            AbstractC13263th0.m34687G(C90.m1062N(this), null, null, new C11323hn1(this, null), 3);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC10379bz0.m10865q(intent, "intent");
        super.onNewIntent(intent);
        AbstractC13263th0.m34687G(C90.m1062N(this), null, null, new C11486in1(this, intent, null), 3);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        C11037g02 c11037g02 = m24990f().f53451e;
        Boolean bool = Boolean.FALSE;
        c11037g02.getClass();
        c11037g02.m29682k(null, bool);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        AbstractC10379bz0.m10865q(strArr, "permissions");
        AbstractC10379bz0.m10865q(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 2) {
            boolean m29077n0 = strArr.length != 0 ? AbstractC6490eM.m29077n0(this, strArr[0]) : false;
            C12301nn1 m24990f = m24990f();
            C11037g02 c11037g02 = m24990f.f53451e;
            Boolean bool = Boolean.FALSE;
            c11037g02.getClass();
            c11037g02.m29682k(null, bool);
            AbstractC13263th0.m34687G(AbstractC13426uh0.m34981z(m24990f), null, null, new C12630pn1(strArr, iArr, m24990f, m29077n0, null), 3);
        }
    }
}
