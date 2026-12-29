package expo.modules.adapters.react;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import expo.modules.core.BasePackage;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import p000.C11856l20;
import p000.C12138mn1;
import p000.Kh2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ReactAdapterPackage extends BasePackage {
    @Override // expo.modules.core.BasePackage, p000.InterfaceC9699Tj1
    /* renamed from: e */
    public final List mo7087e(Context context) {
        ReactContext reactContext = (ReactContext) context;
        Kh2 kh2 = new Kh2();
        kh2.f8120b = new WeakHashMap();
        new WeakHashMap();
        kh2.f8119a = reactContext;
        return Arrays.asList(kh2, new C11856l20(), new C12138mn1(reactContext));
    }
}
