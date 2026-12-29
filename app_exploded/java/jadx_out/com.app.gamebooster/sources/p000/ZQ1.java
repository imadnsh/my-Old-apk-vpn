package p000;

import com.ironsource.C3627T;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ads.core.data.datasource.AnalyticsDataSource;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.datasource.TcfDataSource;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.AdRevenueRepository;
import com.unity3d.ads.core.data.repository.OperativeEventRepository;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetAssetFileName;
import com.unity3d.ads.core.domain.GetByteStringId;
import com.unity3d.ads.core.domain.GetCacheDirectory;
import com.unity3d.ads.core.domain.MediationProviderParser;
import com.unity3d.ads.core.domain.RemoveUrlQuery;
import com.unity3d.ads.core.domain.events.GetAdRevenueEventData;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventBatchRequest;
import com.unity3d.ads.core.domain.events.HandleGatewayEventResponse;
import com.unity3d.ads.core.domain.events.UniversalRequestTtlValidator;
import com.unity3d.ads.core.domain.privacy.FlattenerRulesUseCase;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.unity3d.services.core.properties.ApplicationContextProvider;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class ZQ1 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f19267a;

    public /* synthetic */ ZQ1(int i) {
        this.f19267a = i;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        TcfDataSource initialize$lambda$247$lambda$40;
        AnalyticsDataSource initialize$lambda$247$lambda$47;
        LifecycleDataSource initialize$lambda$247$lambda$51;
        CreateFile initialize$lambda$247$lambda$56;
        RemoveUrlQuery initialize$lambda$247$lambda$58;
        OmidManager initialize$lambda$247$lambda$66;
        SDKPropertiesManager initialize$lambda$247$lambda$67;
        StorageManager initialize$lambda$247$lambda$68;
        AdRepository initialize$lambda$247$lambda$76;
        GetCacheDirectory initialize$lambda$247$lambda$78;
        GetAssetFileName initialize$lambda$247$lambda$79;
        MediationProviderParser initialize$lambda$247$lambda$85;
        TransactionEventRepository initialize$lambda$247$lambda$90;
        AdRevenueRepository initialize$lambda$247$lambda$91;
        OperativeEventRepository initialize$lambda$247$lambda$92;
        GetByteStringId initialize$lambda$247$lambda$94;
        ApplicationContextProvider initialize$lambda$247$lambda$0;
        GetAdRevenueEventData initialize$lambda$247$lambda$158;
        GetDiagnosticEventBatchRequest initialize$lambda$247$lambda$160;
        HandleGatewayEventResponse initialize$lambda$247$lambda$165;
        UniversalRequestTtlValidator initialize$lambda$247$lambda$174;
        FlattenerRulesUseCase initialize$lambda$247$lambda$186;
        FlattenerRulesUseCase initialize$lambda$247$lambda$187;
        IronSourceError m19639b;
        IronSourceError m19640c;
        IronSourceError m19641d;
        IronSourceError m19642e;
        IronSourceError m19643f;
        IronSourceError m19644g;
        switch (this.f19267a) {
            case 0:
                initialize$lambda$247$lambda$40 = ServiceProvider.initialize$lambda$247$lambda$40();
                return initialize$lambda$247$lambda$40;
            case 1:
                initialize$lambda$247$lambda$47 = ServiceProvider.initialize$lambda$247$lambda$47();
                return initialize$lambda$247$lambda$47;
            case 2:
                initialize$lambda$247$lambda$51 = ServiceProvider.initialize$lambda$247$lambda$51();
                return initialize$lambda$247$lambda$51;
            case 3:
                initialize$lambda$247$lambda$56 = ServiceProvider.initialize$lambda$247$lambda$56();
                return initialize$lambda$247$lambda$56;
            case 4:
                initialize$lambda$247$lambda$58 = ServiceProvider.initialize$lambda$247$lambda$58();
                return initialize$lambda$247$lambda$58;
            case 5:
                initialize$lambda$247$lambda$66 = ServiceProvider.initialize$lambda$247$lambda$66();
                return initialize$lambda$247$lambda$66;
            case 6:
                initialize$lambda$247$lambda$67 = ServiceProvider.initialize$lambda$247$lambda$67();
                return initialize$lambda$247$lambda$67;
            case 7:
                initialize$lambda$247$lambda$68 = ServiceProvider.initialize$lambda$247$lambda$68();
                return initialize$lambda$247$lambda$68;
            case 8:
                initialize$lambda$247$lambda$76 = ServiceProvider.initialize$lambda$247$lambda$76();
                return initialize$lambda$247$lambda$76;
            case 9:
                initialize$lambda$247$lambda$78 = ServiceProvider.initialize$lambda$247$lambda$78();
                return initialize$lambda$247$lambda$78;
            case 10:
                initialize$lambda$247$lambda$79 = ServiceProvider.initialize$lambda$247$lambda$79();
                return initialize$lambda$247$lambda$79;
            case 11:
                initialize$lambda$247$lambda$85 = ServiceProvider.initialize$lambda$247$lambda$85();
                return initialize$lambda$247$lambda$85;
            case 12:
                initialize$lambda$247$lambda$90 = ServiceProvider.initialize$lambda$247$lambda$90();
                return initialize$lambda$247$lambda$90;
            case 13:
                initialize$lambda$247$lambda$91 = ServiceProvider.initialize$lambda$247$lambda$91();
                return initialize$lambda$247$lambda$91;
            case 14:
                initialize$lambda$247$lambda$92 = ServiceProvider.initialize$lambda$247$lambda$92();
                return initialize$lambda$247$lambda$92;
            case 15:
                initialize$lambda$247$lambda$94 = ServiceProvider.initialize$lambda$247$lambda$94();
                return initialize$lambda$247$lambda$94;
            case 16:
                initialize$lambda$247$lambda$0 = ServiceProvider.initialize$lambda$247$lambda$0();
                return initialize$lambda$247$lambda$0;
            case 17:
                initialize$lambda$247$lambda$158 = ServiceProvider.initialize$lambda$247$lambda$158();
                return initialize$lambda$247$lambda$158;
            case 18:
                initialize$lambda$247$lambda$160 = ServiceProvider.initialize$lambda$247$lambda$160();
                return initialize$lambda$247$lambda$160;
            case 19:
                initialize$lambda$247$lambda$165 = ServiceProvider.initialize$lambda$247$lambda$165();
                return initialize$lambda$247$lambda$165;
            case 20:
                initialize$lambda$247$lambda$174 = ServiceProvider.initialize$lambda$247$lambda$174();
                return initialize$lambda$247$lambda$174;
            case 21:
                initialize$lambda$247$lambda$186 = ServiceProvider.initialize$lambda$247$lambda$186();
                return initialize$lambda$247$lambda$186;
            case 22:
                initialize$lambda$247$lambda$187 = ServiceProvider.initialize$lambda$247$lambda$187();
                return initialize$lambda$247$lambda$187;
            case 23:
                m19639b = C3627T.m19639b();
                return m19639b;
            case 24:
                m19640c = C3627T.m19640c();
                return m19640c;
            case 25:
                m19641d = C3627T.m19641d();
                return m19641d;
            case 26:
                m19642e = C3627T.m19642e();
                return m19642e;
            case 27:
                m19643f = C3627T.m19643f();
                return m19643f;
            case 28:
                m19644g = C3627T.m19644g();
                return m19644g;
            default:
                C1602YC c1602yc = AbstractC12362o72.f53768a;
                return null;
        }
    }
}
