package com.onesignal.notifications.services;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerJobBase;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C12929re1;
import p000.C8663Ae1;
import p000.EnumC1281TG;
import p000.InterfaceC13933xn0;
import p000.InterfaceC8489yF;
import p000.InterfaceC8952Fo0;
import p000.L91;
import p000.LV1;
import p000.P32;
import p000.PS0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u000eJ#\u0010\u0012\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, m32050d2 = {"Lcom/onesignal/notifications/services/ADMMessageHandlerJob;", "Lcom/amazon/device/messaging/ADMMessageHandlerJobBase;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "LTi2;", "onMessage", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "newRegistrationId", "onRegistered", "(Landroid/content/Context;Ljava/lang/String;)V", "registrationId", "onUnregistered", "error", "onRegistrationError", "com.onesignal.notifications"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ADMMessageHandlerJob extends ADMMessageHandlerJobBase {

    /* renamed from: com.onesignal.notifications.services.ADMMessageHandlerJob$a */
    public static final class C5489a extends P32 implements Function1 {

        /* renamed from: f */
        public int f38517f;

        /* renamed from: g */
        public final /* synthetic */ Context f38518g;

        /* renamed from: h */
        public final /* synthetic */ Bundle f38519h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5489a(Context context, Bundle bundle, InterfaceC8489yF interfaceC8489yF) {
            super(1, interfaceC8489yF);
            this.f38518g = context;
            this.f38519h = bundle;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
            return new C5489a(this.f38518g, this.f38519h, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C5489a) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.f38517f;
            Context context = this.f38518g;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                AbstractC10379bz0.m10864p(context, "$safeContext");
                this.f38517f = 1;
                obj = C12929re1.m33861h(context, this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Ti2 ti2 = Ti2.f14964a;
            if (!booleanValue) {
                PS0.m5640g("onMessage skipped due to failed OneSignal init", null);
                return ti2;
            }
            C12929re1.f56291a.getClass();
            InterfaceC13933xn0 interfaceC13933xn0 = (InterfaceC13933xn0) C12929re1.m33858e().mo3855a(InterfaceC13933xn0.class);
            AbstractC10379bz0.m10864p(context, "$safeContext");
            ((L91) interfaceC13933xn0).m4285a(context, this.f38519h);
            return ti2;
        }
    }

    /* renamed from: com.onesignal.notifications.services.ADMMessageHandlerJob$b */
    public static final class C5490b extends P32 implements Function1 {

        /* renamed from: f */
        public int f38520f;

        /* renamed from: g */
        public final /* synthetic */ String f38521g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5490b(String str, InterfaceC8489yF interfaceC8489yF) {
            super(1, interfaceC8489yF);
            this.f38521g = str;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
            return new C5490b(this.f38521g, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C5490b) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.f38520f;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C12929re1.f56291a.getClass();
                InterfaceC8952Fo0 interfaceC8952Fo0 = (InterfaceC8952Fo0) C12929re1.m33858e().mo3855a(InterfaceC8952Fo0.class);
                this.f38520f = 1;
                if (interfaceC8952Fo0.mo2387a(this.f38521g) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    /* renamed from: com.onesignal.notifications.services.ADMMessageHandlerJob$c */
    public static final class C5491c extends P32 implements Function1 {

        /* renamed from: f */
        public int f38522f;

        public C5491c(InterfaceC8489yF interfaceC8489yF) {
            super(1, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
            return new C5491c(interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return new C5491c((InterfaceC8489yF) obj).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.f38522f;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C12929re1.f56291a.getClass();
                InterfaceC8952Fo0 interfaceC8952Fo0 = (InterfaceC8952Fo0) C12929re1.m33858e().mo3855a(InterfaceC8952Fo0.class);
                this.f38522f = 1;
                if (interfaceC8952Fo0.mo2387a(null) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    public void onMessage(Context context, Intent intent) {
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (context == null || extras == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        C8663Ae1.f381a.getClass();
        C8663Ae1.m260d();
        LV1.m4384h0(new C5489a(applicationContext, extras, null), true);
    }

    public void onRegistered(Context context, String newRegistrationId) {
        PS0.m5636c("ADM registration ID: " + newRegistrationId, null);
        C8663Ae1.f381a.getClass();
        C8663Ae1.m260d();
        LV1.m4384h0(new C5490b(newRegistrationId, null), true);
    }

    public void onRegistrationError(Context context, String error) {
        PS0.m5636c("ADM:onRegistrationError: " + error, null);
        if ("INVALID_SENDER".equals(error)) {
            PS0.m5636c("Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.", null);
        }
        C8663Ae1.f381a.getClass();
        C8663Ae1.m260d();
        LV1.m4384h0(new C5491c(null), true);
    }

    public void onUnregistered(Context context, String registrationId) {
        PS0.m5636c("ADM:onUnregistered: " + registrationId, null);
    }
}
