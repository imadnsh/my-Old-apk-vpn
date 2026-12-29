package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.MotionEvent;
import androidx.activity.ComponentActivity;
import com.android.billingclient.BuildConfig;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.internal.play_billing.zzie;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import p000.AbstractC0810M4;
import p000.AbstractC10379bz0;
import p000.C0204D4;
import p000.C0673K4;
import p000.C9564Qx0;
import p000.InterfaceC0268E4;

@UsedByReflection("PlatformActivityProxy")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ProxyBillingActivityV2 extends ComponentActivity {
    private AbstractC0810M4 zza;
    private AbstractC0810M4 zzb;
    private AbstractC0810M4 zzc;
    private ResultReceiver zzd;
    private ResultReceiver zze;
    private ResultReceiver zzf;

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, BuildConfig.APPLICATION_ID, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zza = registerForActivityResult(new C0673K4(3), new InterfaceC0268E4() { // from class: com.android.billingclient.api.zzct
            @Override // p000.InterfaceC0268E4
            public final void onActivityResult(Object obj) {
                ProxyBillingActivityV2.this.zza((C0204D4) obj);
            }
        });
        this.zzb = registerForActivityResult(new C0673K4(3), new InterfaceC0268E4() { // from class: com.android.billingclient.api.zzcu
            @Override // p000.InterfaceC0268E4
            public final void onActivityResult(Object obj) {
                ProxyBillingActivityV2.this.zzb((C0204D4) obj);
            }
        });
        this.zzc = registerForActivityResult(new C0673K4(3), new InterfaceC0268E4() { // from class: com.android.billingclient.api.zzcv
            @Override // p000.InterfaceC0268E4
            public final void onActivityResult(Object obj) {
                ProxyBillingActivityV2.this.zzc((C0204D4) obj);
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.zzd = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.zze = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.zzf = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.zzc.zzm("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.zzd = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            AbstractC0810M4 abstractC0810M4 = this.zza;
            AbstractC10379bz0.m10865q(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
            IntentSender intentSender = pendingIntent.getIntentSender();
            AbstractC10379bz0.m10864p(intentSender, "pendingIntent.intentSender");
            abstractC0810M4.mo4619a(new C9564Qx0(intentSender, null, 0, 0));
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.zze = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            AbstractC0810M4 abstractC0810M42 = this.zzb;
            AbstractC10379bz0.m10865q(pendingIntent2, BaseGmsClient.KEY_PENDING_INTENT);
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            AbstractC10379bz0.m10864p(intentSender2, "pendingIntent.intentSender");
            abstractC0810M42.mo4619a(new C9564Qx0(intentSender2, null, 0, 0));
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.zzf = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            AbstractC0810M4 abstractC0810M43 = this.zzc;
            AbstractC10379bz0.m10865q(pendingIntent3, BaseGmsClient.KEY_PENDING_INTENT);
            IntentSender intentSender3 = pendingIntent3.getIntentSender();
            AbstractC10379bz0.m10864p(intentSender3, "pendingIntent.intentSender");
            abstractC0810M43.mo4619a(new C9564Qx0(intentSender3, null, 0, 0));
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.zzd;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.zze;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.zzf;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
    }

    public final void zza(C0204D4 c0204d4) {
        Intent intent = c0204d4.f2412b;
        int responseCode = com.google.android.gms.internal.play_billing.zzc.zzh(intent, "ProxyBillingActivityV2").getResponseCode();
        ResultReceiver resultReceiver = this.zzd;
        if (resultReceiver != null) {
            resultReceiver.send(responseCode, intent == null ? null : intent.getExtras());
        }
        int i = c0204d4.f2411a;
        if (i != -1 || responseCode != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzn("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i + " and billing's responseCode: " + responseCode);
        }
        finish();
    }

    public final void zzb(C0204D4 c0204d4) {
        Intent intent = c0204d4.f2412b;
        int responseCode = com.google.android.gms.internal.play_billing.zzc.zzh(intent, "ProxyBillingActivityV2").getResponseCode();
        ResultReceiver resultReceiver = this.zze;
        if (resultReceiver != null) {
            resultReceiver.send(responseCode, intent == null ? null : intent.getExtras());
        }
        int i = c0204d4.f2411a;
        if (i != -1 || responseCode != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzn("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i + " and billing's responseCode: " + responseCode);
        }
        finish();
    }

    public final void zzc(C0204D4 c0204d4) {
        Intent intent = c0204d4.f2412b;
        int i = c0204d4.f2411a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            com.google.android.gms.internal.play_billing.zzc.zzn("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", zzie.ERROR_IN_ACTIVITY_RESULT.zza());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int responseCode = com.google.android.gms.internal.play_billing.zzc.zzh(intent, "ProxyBillingActivityV2").getResponseCode();
        ResultReceiver resultReceiver = this.zzf;
        if (resultReceiver != null) {
            resultReceiver.send(responseCode, extras);
        } else {
            com.google.android.gms.internal.play_billing.zzc.zzn("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (responseCode != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzn("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + responseCode);
        }
        finish();
    }
}
