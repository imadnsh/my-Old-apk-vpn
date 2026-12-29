package com.onesignal.notifications.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.messaging.Constants;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C12929re1;
import p000.EnumC1281TG;
import p000.InterfaceC13933xn0;
import p000.InterfaceC8489yF;
import p000.L91;
import p000.P32;
import p000.PS0;
import p000.Ti2;

/* renamed from: com.onesignal.notifications.receivers.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5485a extends P32 implements Function1 {

    /* renamed from: f */
    public int f38505f;

    /* renamed from: g */
    public final /* synthetic */ Context f38506g;

    /* renamed from: h */
    public final /* synthetic */ BroadcastReceiver.PendingResult f38507h;

    /* renamed from: i */
    public final /* synthetic */ Intent f38508i;

    /* renamed from: j */
    public final /* synthetic */ FCMBroadcastReceiver f38509j;

    /* renamed from: k */
    public final /* synthetic */ Bundle f38510k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5485a(Context context, BroadcastReceiver.PendingResult pendingResult, Intent intent, FCMBroadcastReceiver fCMBroadcastReceiver, Bundle bundle, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f38506g = context;
        this.f38507h = pendingResult;
        this.f38508i = intent;
        this.f38509j = fCMBroadcastReceiver;
        this.f38510k = bundle;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C5485a(this.f38506g, this.f38507h, this.f38508i, this.f38509j, this.f38510k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C5485a) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        String stringExtra;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f38505f;
        Context context = this.f38506g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Context applicationContext = context.getApplicationContext();
            AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
            this.f38505f = 1;
            obj = C12929re1.m33861h(applicationContext, this);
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
        BroadcastReceiver.PendingResult pendingResult = this.f38507h;
        if (booleanValue) {
            C12929re1.f56291a.getClass();
            InterfaceC13933xn0 interfaceC13933xn0 = (InterfaceC13933xn0) C12929re1.m33858e().mo3855a(InterfaceC13933xn0.class);
            FCMBroadcastReceiver.f38504a.getClass();
            Intent intent = this.f38508i;
            boolean equals = "com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction());
            FCMBroadcastReceiver fCMBroadcastReceiver = this.f38509j;
            if (!equals || ((stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MESSAGE_TYPE)) != null && !Constants.MessageTypes.MESSAGE.equals(stringExtra))) {
                if (fCMBroadcastReceiver.isOrderedBroadcast()) {
                    fCMBroadcastReceiver.setResultCode(-1);
                }
                if (pendingResult != null) {
                    pendingResult.finish();
                }
            } else if (((L91) interfaceC13933xn0).m4285a(context, this.f38510k).f59967a) {
                if (fCMBroadcastReceiver.isOrderedBroadcast()) {
                    fCMBroadcastReceiver.abortBroadcast();
                    fCMBroadcastReceiver.setResultCode(-1);
                }
                if (pendingResult != null) {
                    pendingResult.finish();
                    return ti2;
                }
            } else {
                if (fCMBroadcastReceiver.isOrderedBroadcast()) {
                    fCMBroadcastReceiver.setResultCode(-1);
                }
                if (pendingResult != null) {
                    pendingResult.finish();
                    return ti2;
                }
            }
        } else {
            PS0.m5640g("FCMBroadcastReceiver skipped due to failed OneSignal init", null);
            if (pendingResult != null) {
                pendingResult.finish();
                return ti2;
            }
        }
        return ti2;
    }
}
