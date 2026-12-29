package io.sentry.react;

import com.ironsource.C5115lf;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.unity3d.ads.BuildConfig;
import io.sentry.C7176g;
import io.sentry.android.replay.C7049c;
import io.sentry.rrweb.AbstractC7341b;
import io.sentry.rrweb.C7340a;
import io.sentry.rrweb.C7351l;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.react.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7333l extends C7049c {
    /* renamed from: b */
    public static String m31240b(Object obj) {
        if (!(obj instanceof List)) {
            return null;
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int min = Math.min(3, list.size() - 1); min >= 0; min--) {
            Object obj2 = list.get(min);
            if (!(obj2 instanceof Map)) {
                return null;
            }
            Map map = (Map) obj2;
            Object obj3 = map.get("name");
            Object obj4 = map.get("label");
            boolean z = obj4 instanceof String;
            if (!(obj3 instanceof String) && !z) {
                return null;
            }
            if (z) {
                sb.append(obj4);
            } else {
                sb.append(obj3);
            }
            Object obj5 = map.get("element");
            Object obj6 = map.get("file");
            boolean z2 = obj5 instanceof String;
            boolean z3 = obj6 instanceof String;
            if (z2 && z3) {
                sb.append('(');
                sb.append(obj5);
                sb.append(", ");
                sb.append(obj6);
                sb.append(')');
            } else if (z2) {
                sb.append('(');
                sb.append(obj5);
                sb.append(')');
            } else if (z3) {
                sb.append('(');
                sb.append(obj6);
                sb.append(')');
            }
            if (min > 0) {
                sb.append(" > ");
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static void m31241c(C7340a c7340a, C7176g c7176g) {
        c7340a.f49269h = c7176g.f48732i;
        Map m31120b = c7176g.m31120b();
        c7340a.f49270i = m31120b == null ? null : new ConcurrentHashMap(m31120b);
        c7340a.f49275b = c7176g.m31121c().getTime();
        c7340a.f49265d = c7176g.m31121c().getTime() / 1000.0d;
        c7340a.f49266e = BuildConfig.FLAVOR;
    }

    @Override // io.sentry.android.replay.C7049c, io.sentry.InterfaceC7428z1
    /* renamed from: a */
    public final AbstractC7341b mo30681a(C7176g c7176g) {
        HashMap hashMap;
        HashMap hashMap2;
        int intValue;
        String str = c7176g.f48730g;
        if (str != null && !"sentry.event".equals(str) && !"sentry.transaction".equals(c7176g.f48730g) && !C5614g.f40092e.equals(c7176g.f48730g)) {
            if ("touch".equals(c7176g.f48730g)) {
                C7340a c7340a = new C7340a();
                c7340a.f49267f = "ui.tap";
                c7340a.f49268g = m31240b(c7176g.f48729f.get("path"));
                m31241c(c7340a, c7176g);
                return c7340a;
            }
            if ("ui.multiClick".equals(c7176g.f48730g)) {
                if (c7176g.f48729f.get("path") instanceof List) {
                    C7340a c7340a2 = new C7340a();
                    c7340a2.f49267f = "ui.multiClick";
                    c7340a2.f49268g = m31240b(c7176g.f48729f.get("path"));
                    m31241c(c7340a2, c7176g);
                    return c7340a2;
                }
            } else {
                if ("navigation".equals(c7176g.f48730g)) {
                    C7340a c7340a3 = new C7340a();
                    c7340a3.f49267f = c7176g.f48730g;
                    m31241c(c7340a3, c7176g);
                    return c7340a3;
                }
                if ("xhr".equals(c7176g.f48730g)) {
                    Double valueOf = c7176g.f48729f.get("start_timestamp") instanceof Number ? Double.valueOf(((Number) c7176g.f48729f.get("start_timestamp")).doubleValue()) : null;
                    Double valueOf2 = c7176g.f48729f.get("end_timestamp") instanceof Number ? Double.valueOf(((Number) c7176g.f48729f.get("end_timestamp")).doubleValue()) : null;
                    String str2 = c7176g.f48729f.get("url") instanceof String ? (String) c7176g.f48729f.get("url") : null;
                    if (valueOf != null && valueOf2 != null && str2 != null) {
                        HashMap hashMap3 = new HashMap();
                        if (c7176g.f48729f.get("method") instanceof String) {
                            hashMap3.put("method", c7176g.f48729f.get("method"));
                        }
                        if ((c7176g.f48729f.get("status_code") instanceof Number) && (intValue = ((Number) c7176g.f48729f.get("status_code")).intValue()) > 0) {
                            hashMap3.put("statusCode", Integer.valueOf(intValue));
                        }
                        if (c7176g.f48729f.get("request_body_size") instanceof Number) {
                            hashMap3.put("requestBodySize", Double.valueOf(((Number) c7176g.f48729f.get("request_body_size")).doubleValue()));
                        }
                        if (c7176g.f48729f.get("response_body_size") instanceof Number) {
                            hashMap3.put("responseBodySize", Double.valueOf(((Number) c7176g.f48729f.get("response_body_size")).doubleValue()));
                        }
                        Object obj = c7176g.f48729f.get("request");
                        if (obj instanceof Map) {
                            HashMap hashMap4 = new HashMap((Map) obj);
                            hashMap4.remove("_meta");
                            hashMap = hashMap4;
                        } else {
                            hashMap = new HashMap();
                        }
                        if (!hashMap.isEmpty()) {
                            hashMap3.put("request", hashMap);
                        }
                        Object obj2 = c7176g.f48729f.get(C5115lf.f35640n);
                        if (obj2 instanceof Map) {
                            HashMap hashMap5 = new HashMap((Map) obj2);
                            hashMap5.remove("_meta");
                            hashMap2 = hashMap5;
                        } else {
                            hashMap2 = new HashMap();
                        }
                        if (!hashMap2.isEmpty()) {
                            hashMap3.put(C5115lf.f35640n, hashMap2);
                        }
                        C7351l c7351l = new C7351l();
                        c7351l.f49301d = "resource.http";
                        c7351l.f49303f = valueOf.doubleValue() / 1000.0d;
                        c7351l.f49304g = valueOf2.doubleValue() / 1000.0d;
                        c7351l.f49302e = str2;
                        c7351l.f49305h = new ConcurrentHashMap(hashMap3);
                        return c7351l;
                    }
                } else {
                    AbstractC7341b mo30681a = super.mo30681a(c7176g);
                    if (!(mo30681a instanceof C7340a) || !"navigation".equals(((C7340a) mo30681a).f49267f)) {
                        return mo30681a;
                    }
                }
            }
        }
        return null;
    }
}
