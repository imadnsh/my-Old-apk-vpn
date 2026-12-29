package com.unity3d.ads.core.data.datasource;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.ReferrerDetails;
import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C10046Zv0;
import p000.C10207aw0;
import p000.C11411iI1;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC7640lu;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$2$1$1$onInstallReferrerSetupFinished$job$1", m28806f = "AndroidInstallReferrerDataSource.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* renamed from: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$2$1$1$onInstallReferrerSetupFinished$job$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5741x928402d0 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC7640lu $continuation;
    final /* synthetic */ InstallReferrerClient $referrerClient;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidInstallReferrerDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5741x928402d0(InstallReferrerClient installReferrerClient, AndroidInstallReferrerDataSource androidInstallReferrerDataSource, InterfaceC7640lu interfaceC7640lu, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$referrerClient = installReferrerClient;
        this.this$0 = androidInstallReferrerDataSource;
        this.$continuation = interfaceC7640lu;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C5741x928402d0 c5741x928402d0 = new C5741x928402d0(this.$referrerClient, this.this$0, this.$continuation, interfaceC8489yF);
        c5741x928402d0.L$0 = obj;
        return c5741x928402d0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((C5741x928402d0) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object m34972o;
        SendDiagnosticEvent sendDiagnosticEvent;
        Object obj2 = Ti2.f14964a;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        try {
            try {
                try {
                    try {
                        ReferrerDetails installReferrer = this.$referrerClient.getInstallReferrer();
                        InterfaceC7640lu interfaceC7640lu = this.$continuation;
                        try {
                            C10046Zv0 m10490i = C10207aw0.m10490i();
                            AbstractC10379bz0.m10864p(m10490i, "newBuilder(...)");
                            String installReferrer2 = installReferrer.getInstallReferrer();
                            if (installReferrer2 != null) {
                                m10490i.m9101e(installReferrer2);
                            }
                            m10490i.m9098b(installReferrer.getReferrerClickTimestampSeconds());
                            m10490i.m9099c(installReferrer.getInstallBeginTimestampServerSeconds());
                            m10490i.m9100d(installReferrer.getGooglePlayInstantParam());
                            AbstractC3086e build = m10490i.build();
                            AbstractC10379bz0.m10864p(build, "build(...)");
                            interfaceC7640lu.resumeWith((C10207aw0) build);
                            m34972o = obj2;
                        } catch (Throwable th) {
                            m34972o = AbstractC13426uh0.m34972o(th);
                        }
                        if (!(m34972o instanceof C11411iI1)) {
                            sendDiagnosticEvent = this.this$0.sendDiagnosticEvent;
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "install_referral_fetch_completed", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.DONT, (Object) null);
                        }
                    } catch (CancellationException e) {
                        throw e;
                    }
                } catch (Throwable unused) {
                    this.this$0.onError(this.$continuation);
                }
            } catch (RemoteException unused2) {
                this.this$0.onError(this.$continuation);
            }
            try {
                this.$referrerClient.endConnection();
            } catch (Throwable unused3) {
            }
            return obj2;
        } finally {
        }
    }
}
