package com.unity3d.ads.core.data.datasource;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10216az0;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC14273zs1;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.LV1;
import p000.P32;
import p000.Ti2;
import p000.UE1;
import p000.WE1;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1", m28806f = "AndroidDynamicDeviceInfoDataSource.kt", m28807l = {698}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lzs1;", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "LTi2;", "<anonymous>", "(Lzs1;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidDynamicDeviceInfoDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1(AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidDynamicDeviceInfoDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invokeSuspend$lambda$0(AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource, C5739x3feaa35d c5739x3feaa35d) {
        ApplicationContextProvider applicationContextProvider;
        ContentResolver contentResolver;
        applicationContextProvider = androidDynamicDeviceInfoDataSource.contextProvider;
        Context applicationContext = applicationContextProvider.getApplicationContext();
        if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
            contentResolver.unregisterContentObserver(c5739x3feaa35d);
        }
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1 androidDynamicDeviceInfoDataSource$volumeSettingsChange$1 = new AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1(this.this$0, interfaceC8489yF);
        androidDynamicDeviceInfoDataSource$volumeSettingsChange$1.L$0 = obj;
        return androidDynamicDeviceInfoDataSource$volumeSettingsChange$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC14273zs1 interfaceC14273zs1, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1) create(interfaceC14273zs1, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.database.ContentObserver, com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        double streamVolume;
        ApplicationContextProvider applicationContextProvider;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            final InterfaceC14273zs1 interfaceC14273zs1 = (InterfaceC14273zs1) this.L$0;
            final UE1 ue1 = new UE1();
            streamVolume = this.this$0.getStreamVolume(3);
            ue1.f15299a = streamVolume;
            AbstractC10216az0.m10503K(interfaceC14273zs1, new VolumeSettingsChange.VolumeChange(streamVolume));
            final WE1 we1 = new WE1();
            int ringerMode = this.this$0.getRingerMode();
            we1.f16818a = ringerMode;
            AbstractC10216az0.m10503K(interfaceC14273zs1, new VolumeSettingsChange.MuteChange(ringerMode == 0));
            final AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource = this.this$0;
            final ?? r4 = new ContentObserver() { // from class: com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean selfChange) {
                    double streamVolume2;
                    super.onChange(selfChange);
                    streamVolume2 = AndroidDynamicDeviceInfoDataSource.this.getStreamVolume(3);
                    UE1 ue12 = ue1;
                    if (streamVolume2 != ue12.f15299a) {
                        ue12.f15299a = streamVolume2;
                        AbstractC10216az0.m10503K(interfaceC14273zs1, new VolumeSettingsChange.VolumeChange(streamVolume2));
                    }
                    int ringerMode2 = AndroidDynamicDeviceInfoDataSource.this.getRingerMode();
                    WE1 we12 = we1;
                    if (ringerMode2 != we12.f16818a) {
                        we12.f16818a = ringerMode2;
                        AbstractC10216az0.m10503K(interfaceC14273zs1, new VolumeSettingsChange.MuteChange(ringerMode2 == 0));
                    }
                }
            };
            applicationContextProvider = this.this$0.contextProvider;
            Context applicationContext = applicationContextProvider.getApplicationContext();
            ContentResolver contentResolver = applicationContext != null ? applicationContext.getContentResolver() : 0;
            if (contentResolver != 0) {
                contentResolver.registerContentObserver(Settings.System.CONTENT_URI, true, r4);
            }
            final AndroidDynamicDeviceInfoDataSource androidDynamicDeviceInfoDataSource2 = this.this$0;
            InterfaceC13254te0 interfaceC13254te0 = new InterfaceC13254te0() { // from class: com.unity3d.ads.core.data.datasource.a
                @Override // p000.InterfaceC13254te0
                public final Object invoke() {
                    Ti2 invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1.invokeSuspend$lambda$0(AndroidDynamicDeviceInfoDataSource.this, r4);
                    return invokeSuspend$lambda$0;
                }
            };
            this.label = 1;
            if (LV1.m4387j(interfaceC14273zs1, interfaceC13254te0, this) == enumC1281TG) {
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
