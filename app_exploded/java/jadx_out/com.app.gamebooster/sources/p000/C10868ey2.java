package p000;

import android.content.ContentResolver;
import android.os.Bundle;
import android.provider.Settings;
import com.applovin.impl.C2648m5;
import com.applovin.impl.C2703o3;
import com.applovin.impl.C2842w3;
import com.applovin.impl.C2860y3;
import com.applovin.impl.sdk.C2783m;
import com.vungle.ads.internal.util.AbstractC6357p;
import com.vungle.ads.internal.util.InterfaceC6356o;
import java.io.InputStream;
import java.io.ObjectInputStream;

/* renamed from: ey2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10868ey2 implements C2783m.d, InterfaceC9418Oe0, InterfaceC6356o, C2842w3.b {

    /* renamed from: a */
    public final /* synthetic */ int f44535a;

    public /* synthetic */ C10868ey2(int i) {
        this.f44535a = i;
    }

    @Override // com.vungle.ads.internal.util.InterfaceC6356o
    /* renamed from: a */
    public ObjectInputStream mo28539a(InputStream inputStream) {
        return AbstractC6357p.m28540a(inputStream);
    }

    @Override // p000.InterfaceC9418Oe0
    public Object apply(Object obj) {
        Bundle m13550a;
        m13550a = C2703o3.m13550a((C2648m5) obj);
        return m13550a;
    }

    @Override // com.applovin.impl.C2842w3.b
    /* renamed from: a */
    public Object mo15501a(Object obj) {
        Long m15776a;
        m15776a = C2860y3.m15776a((Long) obj);
        return m15776a;
    }

    @Override // com.applovin.impl.sdk.C2783m.d
    /* renamed from: a */
    public String mo14810a(ContentResolver contentResolver, String str) {
        switch (this.f44535a) {
            case 1:
                return Settings.System.getString(contentResolver, str);
            case 2:
                return Settings.Secure.getString(contentResolver, str);
            default:
                return Settings.Global.getString(contentResolver, str);
        }
    }
}
