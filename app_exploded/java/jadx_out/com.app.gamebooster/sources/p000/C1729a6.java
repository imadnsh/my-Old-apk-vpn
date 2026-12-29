package p000;

import android.app.Activity;
import com.adapty.internal.crossplatform.ActivityProvider;
import com.adapty.internal.crossplatform.FileLocationTransformer;
import com.adapty.react.AdaptyReactModule;
import com.adapty.utils.FileLocation;

/* renamed from: a6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1729a6 implements FileLocationTransformer, ActivityProvider {

    /* renamed from: a */
    public final /* synthetic */ AdaptyReactModule f19807a;

    public /* synthetic */ C1729a6(AdaptyReactModule adaptyReactModule) {
        this.f19807a = adaptyReactModule;
    }

    @Override // com.adapty.internal.crossplatform.ActivityProvider
    public Activity invoke() {
        Activity initialize$lambda$3;
        initialize$lambda$3 = AdaptyReactModule.initialize$lambda$3(this.f19807a);
        return initialize$lambda$3;
    }

    @Override // com.adapty.internal.crossplatform.FileLocationTransformer
    public FileLocation invoke(String str) {
        FileLocation initialize$lambda$2;
        initialize$lambda$2 = AdaptyReactModule.initialize$lambda$2(this.f19807a, str);
        return initialize$lambda$2;
    }
}
