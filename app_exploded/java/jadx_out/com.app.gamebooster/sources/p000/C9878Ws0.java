package p000;

import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.unity3d.ads.BuildConfig;
import java.util.List;
import java.util.Map;

/* renamed from: Ws0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9878Ws0 {

    /* renamed from: a */
    public static final C9878Ws0 f17219a = new C9878Ws0();

    /* renamed from: b */
    public static final List f17220b = Uv2.m7484S("android", PangleCreativeInfo.f40277a, "all");

    private C9878Ws0() {
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static String m8019a(C9986Ys0 c9986Ys0, InterfaceC9974Ym0 interfaceC9974Ym0) {
        AbstractC10379bz0.m10865q(c9986Ys0, "message");
        ?? r3 = c9986Ys0.f18866b;
        String m2548a = ((GI0) interfaceC9974Ym0).m2548a();
        for (String str : f17220b) {
            if (r3.containsKey(str)) {
                Object obj = r3.get(str);
                AbstractC10379bz0.m10862n(obj);
                Map map = (Map) obj;
                if (!map.containsKey(m2548a)) {
                    m2548a = BuildConfig.FLAVOR;
                }
                return (String) map.get(m2548a);
            }
        }
        return null;
    }
}
