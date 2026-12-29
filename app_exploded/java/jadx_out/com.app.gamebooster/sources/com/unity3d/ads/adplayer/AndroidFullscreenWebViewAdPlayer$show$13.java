package com.unity3d.ads.adplayer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C1079QA;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.EnumC1281TG;
import p000.InterfaceC1012PA;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$13", m28806f = "AndroidFullscreenWebViewAdPlayer.kt", m28807l = {163}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidFullscreenWebViewAdPlayer$show$13 extends P32 implements Function2 {
    final /* synthetic */ int $defaultIntentFlags;
    final /* synthetic */ Intent $intent;
    final /* synthetic */ InterfaceC1012PA $listenerStarted;
    final /* synthetic */ int $selectedIntentFlags;
    final /* synthetic */ ShowOptions $showOptions;
    final /* synthetic */ Context $startContext;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidFullscreenWebViewAdPlayer$show$13(InterfaceC1012PA interfaceC1012PA, int i, int i2, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, Context context, ShowOptions showOptions, Intent intent, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$listenerStarted = interfaceC1012PA;
        this.$selectedIntentFlags = i;
        this.$defaultIntentFlags = i2;
        this.this$0 = androidFullscreenWebViewAdPlayer;
        this.$startContext = context;
        this.$showOptions = showOptions;
        this.$intent = intent;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.unity3d.ads");
        p0.startActivity(p1);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.unity3d.ads");
        p0.startActivity(p1);
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidFullscreenWebViewAdPlayer$show$13 androidFullscreenWebViewAdPlayer$show$13 = new AndroidFullscreenWebViewAdPlayer$show$13(this.$listenerStarted, this.$selectedIntentFlags, this.$defaultIntentFlags, this.this$0, this.$startContext, this.$showOptions, this.$intent, interfaceC8489yF);
        androidFullscreenWebViewAdPlayer$show$13.L$0 = obj;
        return androidFullscreenWebViewAdPlayer$show$13;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidFullscreenWebViewAdPlayer$show$13) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object m34972o;
        Object m34972o2;
        SessionRepository sessionRepository;
        CurrentActivityDataSource currentActivityDataSource;
        Object m34972o3;
        SendDiagnosticEvent sendDiagnosticEvent;
        AdObject adObject;
        Ti2 ti2 = Ti2.f14964a;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.L$0;
            InterfaceC1012PA interfaceC1012PA = this.$listenerStarted;
            this.L$0 = interfaceC1218SG;
            this.label = 1;
            if (((C1079QA) interfaceC1012PA).m32633s(this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        int i2 = this.$selectedIntentFlags;
        int i3 = this.$defaultIntentFlags;
        Intent intent = i2 != i3 ? this.this$0.getIntent(this.$startContext, (AndroidShowOptions) this.$showOptions, i3) : this.$intent;
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.$startContext, this.$intent);
            m34972o = ti2;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        int i4 = this.$selectedIntentFlags;
        int i5 = this.$defaultIntentFlags;
        Context context = this.$startContext;
        AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = this.this$0;
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            if (i4 != i5) {
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    m34972o2 = ti2;
                } catch (Throwable th2) {
                    m34972o2 = AbstractC13426uh0.m34972o(th2);
                }
            } else {
                m34972o2 = AbstractC13426uh0.m34972o(m31478a);
            }
            Throwable m31478a2 = C11574jI1.m31478a(m34972o2);
            if (m31478a2 != null) {
                sessionRepository = androidFullscreenWebViewAdPlayer.sessionRepository;
                if (!sessionRepository.getNativeConfiguration().m29732z().m28722z()) {
                    throw m31478a2;
                }
                currentActivityDataSource = androidFullscreenWebViewAdPlayer.currentActivityDataSource;
                Activity currentActivity = currentActivityDataSource.getCurrentActivity();
                if (currentActivity == null) {
                    throw m31478a2;
                }
                try {
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(currentActivity, intent);
                    m34972o3 = ti2;
                } catch (Throwable th3) {
                    m34972o3 = AbstractC13426uh0.m34972o(th3);
                }
                if (!(m34972o3 instanceof C11411iI1)) {
                    sendDiagnosticEvent = androidFullscreenWebViewAdPlayer.sendDiagnosticEvent;
                    adObject = androidFullscreenWebViewAdPlayer.getAdObject();
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_show_start_activity_retried_with_current_activity", (Double) null, (Map) null, (Map) null, adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.ABORT, (Object) null);
                }
                Throwable m31478a3 = C11574jI1.m31478a(m34972o3);
                if (m31478a3 != null) {
                    throw m31478a3;
                }
            }
        }
        return ti2;
    }
}
