package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.os.Bundle;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ג */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4149 extends AbstractC4362 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4740 f31940;

    /* renamed from: ﾒ */
    public final /* synthetic */ ArrayList f31941;

    public C4149(C4740 c4740, ArrayList arrayList) {
        this.f31940 = c4740;
        this.f31941 = arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (C4740.m21005(this.f31940, activity, this.f31941)) {
            m20683(StringFog.decrypt("eEIxTWaLeQhjVTNcd4N7BHM=\n", "FyxwLhLiD2E=\n"), Arrays.asList(activity, bundle));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (C4740.m21005(this.f31940, activity, this.f31941)) {
            m20683(StringFog.decrypt("adWsxFsvPSZywqnCXDI5IH/eiQ==\n", "Brvtpy9GS08=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (C4740.m21005(this.f31940, activity, this.f31941)) {
            m20683(StringFog.decrypt("bPEEPQVMPwB35hU/BFYsDQ==\n", "A59FXnElSWk=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (C4740.m21005(this.f31940, activity, this.f31941)) {
            m20683(StringFog.decrypt("Dfh8AKQG9oQW728GoxrtiAY=\n", "YpY9Y9BvgO0=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        if (C4740.m21005(this.f31940, activity, this.f31941)) {
            m20683(StringFog.decrypt("kgf1SImQCa2JEOdKi5w2qo4d1UWenCywnB3R\n", "/Wm0K/35f8Q=\n"), Arrays.asList(activity, bundle));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (C4740.m21005(this.f31940, activity, this.f31941)) {
            m20683(StringFog.decrypt("cwTtCtOp3FhoE/8dxrLeVHg=\n", "HGqsaafAqjE=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (C4740.m21005(this.f31940, activity, this.f31941)) {
            m20683(StringFog.decrypt("caWI0PMKaF1qsprH6BNuUXo=\n", "HsvJs4djHjQ=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4190
    /* renamed from: ﾇ */
    public final void mo20601(Activity activity) {
        m20683(StringFog.decrypt("1tLK2GDgwibMzuXNdObIFNbO7s9i3dI83Q==\n", "ubyLqBCyp1I=\n"), Collections.singletonList(activity));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4190
    /* renamed from: ﾒ */
    public final void mo20602(Activity activity) {
        m20683(StringFog.decrypt("AK0cTNcBAXkblzJ+xjEPcB2sKFLD\n", "b8NdPKdSZBc=\n"), Collections.singletonList(activity));
    }

    /* renamed from: ﾒ */
    public final void m20683(String str, List list) {
        C4740.m21004(this.f31940, MA2.m4662k("EMy2be4PE9sdxqRh+x8EzjSB\n", "Ua/CBJhmZ6I=\n", str), true, false, list);
        AbstractC3865n.m20533(new C4153(this, str, list));
    }
}
