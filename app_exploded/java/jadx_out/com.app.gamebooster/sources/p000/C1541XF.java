package p000;

import com.swmansion.reanimated.ReanimatedPackage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: XF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1541XF implements InterfaceC14003yA1 {

    /* renamed from: a */
    public final /* synthetic */ int f17534a;

    /* renamed from: b */
    public final /* synthetic */ HashMap f17535b;

    public /* synthetic */ C1541XF(int i, HashMap hashMap) {
        this.f17534a = i;
        this.f17535b = hashMap;
    }

    @Override // p000.InterfaceC14003yA1
    /* renamed from: a */
    public final Map mo1277a() {
        Map lambda$getReactModuleInfoProvider$0;
        switch (this.f17534a) {
            case 0:
                return this.f17535b;
            case 1:
                lambda$getReactModuleInfoProvider$0 = ReanimatedPackage.lambda$getReactModuleInfoProvider$0(this.f17535b);
                return lambda$getReactModuleInfoProvider$0;
            default:
                return (LinkedHashMap) this.f17535b;
        }
    }
}
