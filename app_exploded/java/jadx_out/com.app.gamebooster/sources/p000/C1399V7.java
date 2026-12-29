package p000;

import android.adservices.measurement.MeasurementManager;
import androidx.work.WorkManager;
import com.ironsource.C5126m4;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.core.data.datasource.AndroidAdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import com.unity3d.ads.core.data.datasource.AndroidUnityBootConfigDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.AndroidMediationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidGetClientInfo;
import com.unity3d.ads.core.domain.AndroidGetInitModuleListeners;
import com.unity3d.ads.core.domain.AndroidGetIsAdActivity;
import com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.adquality.AndroidInitializeAdQuality;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.capability.AndroidGatherQuickCapabilities;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import java.io.BufferedOutputStream;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.koin.androidx.scope.RetainedScopeActivity;
import org.koin.androidx.scope.ScopeActivity;

/* renamed from: V7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1399V7 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f16044a;

    /* renamed from: b */
    public final /* synthetic */ Object f16045b;

    public /* synthetic */ C1399V7(Object obj, int i) {
        this.f16044a = i;
        this.f16045b = obj;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        String cachedVersion_delegate$lambda$4$lambda$1;
        String cachedVersion_delegate$lambda$4$lambda$2;
        String cachedVersion_delegate$lambda$4$lambda$3;
        String cachedVersion_delegate$lambda$4;
        MeasurementManager measurementManager_delegate$lambda$0;
        Ti2 configure$lambda$9;
        AdObject adObject_delegate$lambda$1;
        C10697dw0 capabilities_delegate$lambda$2;
        C1325Tx baseClientInfo_delegate$lambda$2;
        List discover;
        List activities_delegate$lambda$1;
        String googleAppId_delegate$lambda$3;
        String reportLoadFailure$lambda$4;
        EnumC1388Ux _get_mediationProvider_$lambda$0;
        Map bootConfig_delegate$lambda$3;
        InterfaceC11955lg2 mo32512a;
        WorkManager workManager_delegate$lambda$0;
        Ti2 ti2;
        int headerBiddingTokenCounter;
        switch (this.f16044a) {
            case 0:
                cachedVersion_delegate$lambda$4$lambda$1 = AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$1((NoClassDefFoundError) this.f16045b);
                return cachedVersion_delegate$lambda$4$lambda$1;
            case 1:
                cachedVersion_delegate$lambda$4$lambda$2 = AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$2((ClassNotFoundException) this.f16045b);
                return cachedVersion_delegate$lambda$4$lambda$2;
            case 2:
                cachedVersion_delegate$lambda$4$lambda$3 = AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$3((NoSuchMethodError) this.f16045b);
                return cachedVersion_delegate$lambda$4$lambda$3;
            case 3:
                cachedVersion_delegate$lambda$4 = AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4((AndroidAdQualityVersionDataSource) this.f16045b);
                return cachedVersion_delegate$lambda$4;
            case 4:
                measurementManager_delegate$lambda$0 = AndroidAttribution.measurementManager_delegate$lambda$0((AndroidAttribution) this.f16045b);
                return measurementManager_delegate$lambda$0;
            case 5:
                configure$lambda$9 = AndroidDiagnosticEventRepository.configure$lambda$9((AndroidDiagnosticEventRepository) this.f16045b);
                return configure$lambda$9;
            case 6:
                adObject_delegate$lambda$1 = AndroidFullscreenWebViewAdPlayer.adObject_delegate$lambda$1((AndroidFullscreenWebViewAdPlayer) this.f16045b);
                return adObject_delegate$lambda$1;
            case 7:
                capabilities_delegate$lambda$2 = AndroidGatherQuickCapabilities.capabilities_delegate$lambda$2((AndroidGatherQuickCapabilities) this.f16045b);
                return capabilities_delegate$lambda$2;
            case 8:
                baseClientInfo_delegate$lambda$2 = AndroidGetClientInfo.baseClientInfo_delegate$lambda$2((AndroidGetClientInfo) this.f16045b);
                return baseClientInfo_delegate$lambda$2;
            case 9:
                discover = ((AndroidGetInitModuleListeners) this.f16045b).discover();
                return discover;
            case 10:
                activities_delegate$lambda$1 = AndroidGetIsAdActivity.activities_delegate$lambda$1((AndroidGetIsAdActivity) this.f16045b);
                return activities_delegate$lambda$1;
            case 11:
                googleAppId_delegate$lambda$3 = AndroidGoogleAppIdDataSource.googleAppId_delegate$lambda$3((AndroidGoogleAppIdDataSource) this.f16045b);
                return googleAppId_delegate$lambda$3;
            case 12:
                reportLoadFailure$lambda$4 = AndroidInitializeAdQuality.reportLoadFailure$lambda$4((Throwable) this.f16045b);
                return reportLoadFailure$lambda$4;
            case 13:
                _get_mediationProvider_$lambda$0 = AndroidMediationRepository._get_mediationProvider_$lambda$0((AndroidMediationRepository) this.f16045b);
                return _get_mediationProvider_$lambda$0;
            case 14:
                ((C0237Da) this.f16045b).f2759j.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return Ti2.f14964a;
            case 15:
                AbstractC10216az0.m10525u((C0300Ea) this.f16045b);
                return Ti2.f14964a;
            case 16:
                return ((InterfaceC10405c72) this.f16045b).mo10994x();
            case 17:
                bootConfig_delegate$lambda$3 = AndroidUnityBootConfigDataSource.bootConfig_delegate$lambda$3((AndroidUnityBootConfigDataSource) this.f16045b);
                return bootConfig_delegate$lambda$3;
            case 18:
                C7483je c7483je = (C7483je) this.f16045b;
                InterfaceC12118mg2 interfaceC12118mg2 = c7483je.f50163b;
                InterfaceC14176zF0 interfaceC14176zF0 = c7483je.f50162a;
                return (interfaceC12118mg2 == null || (mo32512a = interfaceC12118mg2.mo32512a(interfaceC14176zF0)) == null) ? C12446og2.f54202a.mo32512a(interfaceC14176zF0) : mo32512a;
            case 19:
                return AbstractC12586pY0.m33297y((Object[]) this.f16045b);
            case 20:
                workManager_delegate$lambda$0 = BackgroundWorker.workManager_delegate$lambda$0((BackgroundWorker) this.f16045b);
                return workManager_delegate$lambda$0;
            case 21:
                return (C8380wd) this.f16045b;
            case 22:
                return (C11403iE1) this.f16045b;
            case 23:
                ((BufferedOutputStream) this.f16045b).flush();
                return Ti2.f14964a;
            case 24:
                File file = new File(((C8071ry) this.f16045b).m34044f().getCacheDir(), ".clipboard");
                file.mkdirs();
                return file;
            case 25:
                return ((Iterable) this.f16045b).iterator();
            case 26:
                ti2 = CommonInitAwaitingGetHeaderBiddingToken.tokenFailure$lambda$5((CommonInitAwaitingGetHeaderBiddingToken) this.f16045b);
                return ti2;
            case 27:
                headerBiddingTokenCounter = ((SessionRepository) this.f16045b).getHeaderBiddingTokenCounter();
                return Integer.valueOf(headerBiddingTokenCounter);
            case 28:
                ScopeActivity scopeActivity = (ScopeActivity) this.f16045b;
                C7473jU m33387z = AbstractC12602pe0.m33387z(scopeActivity);
                String m3141y = AbstractC0492HP.m3141y(scopeActivity);
                AbstractC10379bz0.m10865q(m3141y, "scopeId");
                C1320Ts c1320Ts = (C1320Ts) m33387z.f50020b;
                c1320Ts.getClass();
                C13052sM1 c13052sM1 = (C13052sM1) ((ConcurrentHashMap) c1320Ts.f15040d).get(m3141y);
                if (c13052sM1 != null) {
                    return c13052sM1;
                }
                C13052sM1 m31527i = AbstractC12602pe0.m33387z(scopeActivity).m31527i(AbstractC0492HP.m3141y(scopeActivity), new Jg2(IF1.f6249a.mo3768b(scopeActivity.getClass())), scopeActivity);
                m31527i.f56934g.add(new C7518kB());
                scopeActivity.getLifecycle().mo3078a(new C7591lB(m31527i));
                return m31527i;
            default:
                RetainedScopeActivity retainedScopeActivity = (RetainedScopeActivity) this.f16045b;
                JF1 jf1 = IF1.f6249a;
                XD0 mo3768b = jf1.mo3768b(C13378uM1.class);
                C13286to2 viewModelStore = retainedScopeActivity.getViewModelStore();
                InterfaceC12960ro2 defaultViewModelProviderFactory = retainedScopeActivity.getDefaultViewModelProviderFactory();
                AbstractC8161tH defaultViewModelCreationExtras = retainedScopeActivity.getDefaultViewModelCreationExtras();
                AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
                AbstractC10379bz0.m10865q(defaultViewModelProviderFactory, "factory");
                AbstractC10379bz0.m10865q(defaultViewModelCreationExtras, HandleInvocationsFromAdViewer.KEY_EXTRAS);
                RQ1 rq1 = new RQ1(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
                String mo8167h = mo3768b.mo8167h();
                if (mo8167h == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                C13378uM1 c13378uM1 = (C13378uM1) rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), mo3768b);
                if (c13378uM1.f58389a == null) {
                    c13378uM1.f58389a = AbstractC12602pe0.m33387z(retainedScopeActivity).m31527i(AbstractC0492HP.m3141y(retainedScopeActivity), new Jg2(jf1.mo3768b(retainedScopeActivity.getClass())), null);
                }
                C13052sM1 c13052sM12 = c13378uM1.f58389a;
                AbstractC10379bz0.m10862n(c13052sM12);
                return c13052sM12;
        }
    }
}
