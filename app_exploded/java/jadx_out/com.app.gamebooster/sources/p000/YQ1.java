package p000;

import com.unity3d.ads.core.configuration.AndroidManifestIntPropertyReader;
import com.unity3d.ads.core.configuration.AndroidManifestStringPropertyReader;
import com.unity3d.ads.core.configuration.GameServerIdReader;
import com.unity3d.ads.core.configuration.MediationInitBlobMetadataReader;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.datasource.CacheDataSource;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.datasource.DeveloperConsentDataSource;
import com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.ForegroundDurationReader;
import com.unity3d.ads.core.data.datasource.LegacyUserConsentDataSource;
import com.unity3d.ads.core.data.datasource.MediationDataSource;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StoreDataSource;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.domain.AndroidTestDataInfo;
import com.unity3d.ads.core.domain.GetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.GetInitializationRequestPayload;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.SharedInitializationRequestPayload;
import com.unity3d.ads.core.domain.WarmNonInitSignals;
import com.unity3d.ads.core.domain.capability.GatherQuickCapabilities;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.unity3d.services.core.p020di.ServicesRegistry;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class YQ1 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f18567a;

    /* renamed from: b */
    public final /* synthetic */ ServicesRegistry f18568b;

    public /* synthetic */ YQ1(ServicesRegistry servicesRegistry, int i) {
        this.f18567a = i;
        this.f18568b = servicesRegistry;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        MediationTraitsMetadataReader initialize$lambda$247$lambda$38;
        GatherQuickCapabilities initialize$lambda$247$lambda$39;
        SharedInitializationRequestPayload initialize$lambda$247$lambda$114;
        TcfRepository initialize$lambda$247$lambda$41;
        AndroidManifestIntPropertyReader initialize$lambda$247$lambda$42;
        AndroidManifestStringPropertyReader initialize$lambda$247$lambda$43;
        AndroidTestDataInfo initialize$lambda$247$lambda$44;
        GameServerIdReader initialize$lambda$247$lambda$45;
        StoreDataSource initialize$lambda$247$lambda$46;
        DeveloperConsentDataSource initialize$lambda$247$lambda$48;
        MediationInitBlobMetadataReader initialize$lambda$247$lambda$115;
        DynamicDeviceInfoDataSource initialize$lambda$247$lambda$49;
        LegacyUserConsentDataSource initialize$lambda$247$lambda$50;
        CurrentActivityDataSource initialize$lambda$247$lambda$52;
        ForegroundDurationReader initialize$lambda$247$lambda$54;
        CacheDataSource initialize$lambda$247$lambda$55;
        GetFileExtensionFromUrl initialize$lambda$247$lambda$57;
        GetInitializationRequestPayload initialize$lambda$247$lambda$116;
        InterfaceC1218SG initialize$lambda$247$lambda$206$lambda$205;
        MediationDataSource initialize$lambda$247$lambda$59;
        PrivacyDeviceInfoDataSource initialize$lambda$247$lambda$60;
        CacheDataSource initialize$lambda$247$lambda$61;
        StaticDeviceInfoDataSource initialize$lambda$247$lambda$62;
        InterfaceC0087BJ initialize$lambda$247$lambda$63;
        UniversalRequestDataSource initialize$lambda$247$lambda$64;
        WebviewConfigurationDataSource initialize$lambda$247$lambda$65;
        GetInitializationState initialize$lambda$247$lambda$117;
        InterfaceC1218SG initialize$lambda$247$lambda$69;
        InterfaceC1218SG initialize$lambda$247$lambda$70;
        WarmNonInitSignals initialize$lambda$247$lambda$71;
        switch (this.f18567a) {
            case 0:
                initialize$lambda$247$lambda$38 = ServiceProvider.initialize$lambda$247$lambda$38(this.f18568b);
                return initialize$lambda$247$lambda$38;
            case 1:
                initialize$lambda$247$lambda$39 = ServiceProvider.initialize$lambda$247$lambda$39(this.f18568b);
                return initialize$lambda$247$lambda$39;
            case 2:
                initialize$lambda$247$lambda$114 = ServiceProvider.initialize$lambda$247$lambda$114(this.f18568b);
                return initialize$lambda$247$lambda$114;
            case 3:
                initialize$lambda$247$lambda$41 = ServiceProvider.initialize$lambda$247$lambda$41(this.f18568b);
                return initialize$lambda$247$lambda$41;
            case 4:
                initialize$lambda$247$lambda$42 = ServiceProvider.initialize$lambda$247$lambda$42(this.f18568b);
                return initialize$lambda$247$lambda$42;
            case 5:
                initialize$lambda$247$lambda$43 = ServiceProvider.initialize$lambda$247$lambda$43(this.f18568b);
                return initialize$lambda$247$lambda$43;
            case 6:
                initialize$lambda$247$lambda$44 = ServiceProvider.initialize$lambda$247$lambda$44(this.f18568b);
                return initialize$lambda$247$lambda$44;
            case 7:
                initialize$lambda$247$lambda$45 = ServiceProvider.initialize$lambda$247$lambda$45(this.f18568b);
                return initialize$lambda$247$lambda$45;
            case 8:
                initialize$lambda$247$lambda$46 = ServiceProvider.initialize$lambda$247$lambda$46(this.f18568b);
                return initialize$lambda$247$lambda$46;
            case 9:
                initialize$lambda$247$lambda$48 = ServiceProvider.initialize$lambda$247$lambda$48(this.f18568b);
                return initialize$lambda$247$lambda$48;
            case 10:
                initialize$lambda$247$lambda$115 = ServiceProvider.initialize$lambda$247$lambda$115(this.f18568b);
                return initialize$lambda$247$lambda$115;
            case 11:
                initialize$lambda$247$lambda$49 = ServiceProvider.initialize$lambda$247$lambda$49(this.f18568b);
                return initialize$lambda$247$lambda$49;
            case 12:
                initialize$lambda$247$lambda$50 = ServiceProvider.initialize$lambda$247$lambda$50(this.f18568b);
                return initialize$lambda$247$lambda$50;
            case 13:
                initialize$lambda$247$lambda$52 = ServiceProvider.initialize$lambda$247$lambda$52(this.f18568b);
                return initialize$lambda$247$lambda$52;
            case 14:
                initialize$lambda$247$lambda$54 = ServiceProvider.initialize$lambda$247$lambda$54(this.f18568b);
                return initialize$lambda$247$lambda$54;
            case 15:
                initialize$lambda$247$lambda$55 = ServiceProvider.initialize$lambda$247$lambda$55(this.f18568b);
                return initialize$lambda$247$lambda$55;
            case 16:
                initialize$lambda$247$lambda$57 = ServiceProvider.initialize$lambda$247$lambda$57(this.f18568b);
                return initialize$lambda$247$lambda$57;
            case 17:
                initialize$lambda$247$lambda$116 = ServiceProvider.initialize$lambda$247$lambda$116(this.f18568b);
                return initialize$lambda$247$lambda$116;
            case 18:
                initialize$lambda$247$lambda$206$lambda$205 = ServiceProvider.initialize$lambda$247$lambda$206$lambda$205(this.f18568b);
                return initialize$lambda$247$lambda$206$lambda$205;
            case 19:
                initialize$lambda$247$lambda$59 = ServiceProvider.initialize$lambda$247$lambda$59(this.f18568b);
                return initialize$lambda$247$lambda$59;
            case 20:
                initialize$lambda$247$lambda$60 = ServiceProvider.initialize$lambda$247$lambda$60(this.f18568b);
                return initialize$lambda$247$lambda$60;
            case 21:
                initialize$lambda$247$lambda$61 = ServiceProvider.initialize$lambda$247$lambda$61(this.f18568b);
                return initialize$lambda$247$lambda$61;
            case 22:
                initialize$lambda$247$lambda$62 = ServiceProvider.initialize$lambda$247$lambda$62(this.f18568b);
                return initialize$lambda$247$lambda$62;
            case 23:
                initialize$lambda$247$lambda$63 = ServiceProvider.initialize$lambda$247$lambda$63(this.f18568b);
                return initialize$lambda$247$lambda$63;
            case 24:
                initialize$lambda$247$lambda$64 = ServiceProvider.initialize$lambda$247$lambda$64(this.f18568b);
                return initialize$lambda$247$lambda$64;
            case 25:
                initialize$lambda$247$lambda$65 = ServiceProvider.initialize$lambda$247$lambda$65(this.f18568b);
                return initialize$lambda$247$lambda$65;
            case 26:
                initialize$lambda$247$lambda$117 = ServiceProvider.initialize$lambda$247$lambda$117(this.f18568b);
                return initialize$lambda$247$lambda$117;
            case 27:
                initialize$lambda$247$lambda$69 = ServiceProvider.initialize$lambda$247$lambda$69(this.f18568b);
                return initialize$lambda$247$lambda$69;
            case 28:
                initialize$lambda$247$lambda$70 = ServiceProvider.initialize$lambda$247$lambda$70(this.f18568b);
                return initialize$lambda$247$lambda$70;
            default:
                initialize$lambda$247$lambda$71 = ServiceProvider.initialize$lambda$247$lambda$71(this.f18568b);
                return initialize$lambda$247$lambda$71;
        }
    }
}
