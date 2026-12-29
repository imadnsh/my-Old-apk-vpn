package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10369bv2;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.C7770nu;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$2", m28806f = "AndroidInstallReferrerDataSource.kt", m28807l = {148}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Law0;", "<anonymous>", "(LSG;)Law0;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidInstallReferrerDataSource$fetch$2 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AndroidInstallReferrerDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidInstallReferrerDataSource$fetch$2(AndroidInstallReferrerDataSource androidInstallReferrerDataSource, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidInstallReferrerDataSource;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidInstallReferrerDataSource$fetch$2 androidInstallReferrerDataSource$fetch$2 = new AndroidInstallReferrerDataSource$fetch$2(this.this$0, interfaceC8489yF);
        androidInstallReferrerDataSource$fetch$2.L$0 = obj;
        return androidInstallReferrerDataSource$fetch$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidInstallReferrerDataSource$fetch$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ApplicationContextProvider applicationContextProvider;
        final InstallReferrerClient build;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.L$0;
        final AndroidInstallReferrerDataSource androidInstallReferrerDataSource = this.this$0;
        this.L$0 = interfaceC1218SG;
        this.L$1 = androidInstallReferrerDataSource;
        this.label = 1;
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(this));
        c7770nu.m32863t();
        try {
            applicationContextProvider = androidInstallReferrerDataSource.contextProvider;
            Context applicationContext = applicationContextProvider.getApplicationContext();
            if (applicationContext == null || (build = InstallReferrerClient.newBuilder(applicationContext).build()) == null) {
                androidInstallReferrerDataSource.onError(c7770nu);
            } else {
                build.startConnection(new InstallReferrerStateListener() { // from class: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$2$1$1
                    @Override // com.android.installreferrer.api.InstallReferrerStateListener
                    public void onInstallReferrerServiceDisconnected() {
                        AndroidInstallReferrerDataSource.this.onError(c7770nu);
                    }

                    @Override // com.android.installreferrer.api.InstallReferrerStateListener
                    public void onInstallReferrerSetupFinished(int responseCode) {
                        InterfaceC1218SG interfaceC1218SG2;
                        if (responseCode != 0) {
                            try {
                                build.endConnection();
                            } catch (Throwable unused) {
                            }
                            AndroidInstallReferrerDataSource.this.onError(c7770nu);
                            return;
                        }
                        interfaceC1218SG2 = AndroidInstallReferrerDataSource.this.scope;
                        if (AbstractC13263th0.m34687G(interfaceC1218SG2, null, null, new C5741x928402d0(build, AndroidInstallReferrerDataSource.this, c7770nu, null), 3).isActive()) {
                            return;
                        }
                        try {
                            build.endConnection();
                        } catch (Throwable unused2) {
                        }
                        AndroidInstallReferrerDataSource.this.onError(c7770nu);
                    }
                });
            }
        } catch (Throwable unused) {
            androidInstallReferrerDataSource.onError(c7770nu);
        }
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
        return m32862s == enumC1281TG ? enumC1281TG : m32862s;
    }
}
