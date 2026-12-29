package p000;

import java.util.Collections;
import java.util.Map;
import kotlin.Pair;

/* renamed from: gW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC11112gW0 extends AbstractC13032sC2 {
    /* renamed from: e0 */
    public static int m29786e0(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: f0 */
    public static Map m29787f0(Pair pair) {
        AbstractC10379bz0.m10865q(pair, "pair");
        Map singletonMap = Collections.singletonMap(pair.f51157a, pair.f51158b);
        AbstractC10379bz0.m10864p(singletonMap, "singletonMap(...)");
        return singletonMap;
    }

    /* renamed from: g0 */
    public static final Map m29788g0(Map map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        AbstractC10379bz0.m10864p(singletonMap, "with(...)");
        return singletonMap;
    }
}
