package p000;

import android.content.Context;
import com.ironsource.C4918bb;
import com.ironsource.C5084k3;
import com.ironsource.C5085k4;
import com.ironsource.C5336t;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.unity3d.ads.core.domain.work.WorkManagerFallback;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class Yt2 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f18886a;

    public /* synthetic */ Yt2(int i) {
        this.f18886a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean _init_$lambda$1;
        Ti2 m21204a;
        C5084k3.a m22149a;
        String m22159a;
        C5336t.b m24197b;
        C5336t.b m24196a;
        switch (this.f18886a) {
            case 0:
                return ((Xt2) obj).f18076c;
            case 1:
                _init_$lambda$1 = WorkManagerFallback._init_$lambda$1((Context) obj);
                return Boolean.valueOf(_init_$lambda$1);
            case 2:
                m21204a = C4918bb.m21204a((C4918bb) obj);
                return m21204a;
            case 3:
                m22149a = C5084k3.m22149a((JSONObject) obj);
                return m22149a;
            case 4:
                m22159a = C5085k4.m22159a((AdapterBaseWrapper) obj);
                return m22159a;
            case 5:
                m24197b = C5336t.m24197b((JSONObject) obj);
                return m24197b;
            default:
                m24196a = C5336t.m24196a((JSONObject) obj);
                return m24196a;
        }
    }
}
