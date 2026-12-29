package p000;

import com.ironsource.C4933c7;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.p027io.FilenameUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Q01 implements InterfaceC12463om0 {

    /* renamed from: a */
    public Q01 f12144a;

    /* renamed from: b */
    public final String f12145b;

    /* renamed from: c */
    public final Map f12146c;

    /* renamed from: d */
    public final F20 f12147d;

    /* JADX WARN: Multi-variable type inference failed */
    public Q01() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: B */
    public static void m5813B(Q01 q01, String str, int i, String str2, int i2) {
        if ((i2 & 4) != 0) {
            str2 = "NORMAL";
        }
        q01.m5828E(str, str2, Integer.valueOf(i), false);
    }

    /* renamed from: C */
    public static void m5814C(Q01 q01, String str, List list, int i) {
        q01.m5828E(str, (i & 4) != 0 ? "NORMAL" : "REMOTE_FEATURE_FLAGS", list, false);
    }

    /* renamed from: D */
    public static void m5815D(Q01 q01, String str, long j) {
        q01.getClass();
        q01.m5828E(str, "NORMAL", Long.valueOf(j), false);
    }

    /* renamed from: G */
    public static void m5817G(Q01 q01, String str, Boolean bool) {
        q01.m5828E(str, "NORMAL", bool, false);
    }

    /* renamed from: H */
    public static void m5818H(C12648pt1 c12648pt1, String str, Double d) {
        c12648pt1.m5828E(str, "NORMAL", d, false);
    }

    /* renamed from: I */
    public static void m5819I(Q01 q01, String str, String str2, String str3, int i) {
        if ((i & 4) != 0) {
            str3 = "NORMAL";
        }
        q01.getClass();
        AbstractC10379bz0.m10865q(str, "name");
        q01.m5828E(str, str3, str2, false);
    }

    /* renamed from: J */
    public static void m5820J(Q01 q01, String str, String str2, int i) {
        String str3 = (i & 4) != 0 ? "NORMAL" : "HYDRATE";
        q01.getClass();
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "value");
        q01.m5828E(str, str3, str2, false);
    }

    /* renamed from: e */
    public static BigDecimal m5821e(Q01 q01, String str) {
        Object m5836m = q01.m5836m(str, null);
        BigDecimal bigDecimal = m5836m != null ? m5836m instanceof Integer ? new BigDecimal(((Number) m5836m).intValue()) : m5836m instanceof Long ? new BigDecimal(((Number) m5836m).longValue()) : m5836m instanceof Float ? new BigDecimal(((Number) m5836m).floatValue()) : m5836m instanceof Double ? new BigDecimal(((Number) m5836m).doubleValue()) : m5836m instanceof String ? new BigDecimal((String) m5836m) : (BigDecimal) m5836m : null;
        AbstractC10379bz0.m10863o(bigDecimal, "null cannot be cast to non-null type java.math.BigDecimal");
        return bigDecimal;
    }

    /* renamed from: n */
    public static Boolean m5822n(Q01 q01, String str) {
        return (Boolean) q01.m5836m(str, null);
    }

    /* renamed from: o */
    public static Double m5823o(C12648pt1 c12648pt1, String str) {
        Object m5836m = c12648pt1.m5836m(str, null);
        if (m5836m == null) {
            return null;
        }
        return m5836m instanceof Double ? (Double) m5836m : m5836m instanceof Float ? Double.valueOf(((Number) m5836m).floatValue()) : m5836m instanceof Integer ? Double.valueOf(((Number) m5836m).intValue()) : m5836m instanceof Long ? Double.valueOf(((Number) m5836m).longValue()) : (Double) m5836m;
    }

    /* renamed from: r */
    public static String m5824r(Q01 q01, String str) {
        return (String) q01.m5836m(str, null);
    }

    /* renamed from: w */
    public static void m5825w(Q01 q01, String str, Object obj, int i) {
        boolean z = (i & 8) == 0;
        AbstractC10379bz0.m10865q(obj, "value");
        q01.m5828E(str, "NORMAL", obj, z);
    }

    /* renamed from: x */
    public static void m5826x(Q01 q01, String str, BigDecimal bigDecimal) {
        q01.m5828E(str, "NORMAL", bigDecimal.toString(), false);
    }

    /* renamed from: y */
    public static void m5827y(Q01 q01, String str, boolean z, int i) {
        boolean z2 = (i & 8) == 0;
        q01.getClass();
        q01.m5828E(str, "NORMAL", Boolean.valueOf(z), z2);
    }

    /* renamed from: E */
    public final void m5828E(String str, String str2, Object obj, boolean z) {
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "tag");
        Object obj2 = this.f12146c.get(str);
        synchronized (this.f12146c) {
            try {
                if (!AbstractC10379bz0.m10859k(obj2, obj) || z) {
                    if (obj != null) {
                        this.f12146c.put(str, obj);
                    } else if (this.f12146c.containsKey(str)) {
                        this.f12146c.remove(str);
                    }
                    m5842v(str, str, str2, obj2, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: K */
    public final JSONObject m5829K() {
        JSONObject jSONObject = new JSONObject();
        synchronized (this.f12146c) {
            try {
                for (Map.Entry entry : this.f12146c.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Q01) {
                        jSONObject.put((String) entry.getKey(), ((Q01) value).m5829K());
                    } else if (value instanceof List) {
                        JSONArray jSONArray = new JSONArray();
                        for (Object obj : (List) value) {
                            if (obj instanceof Q01) {
                                jSONArray.put(((Q01) obj).m5829K());
                            } else {
                                jSONArray.put(obj);
                            }
                        }
                        jSONObject.put((String) entry.getKey(), jSONArray);
                    } else {
                        jSONObject.put((String) entry.getKey(), value);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public List mo5830a(String str, JSONArray jSONArray) {
        AbstractC10379bz0.m10865q(jSONArray, "jsonArray");
        return null;
    }

    /* renamed from: b */
    public Q01 mo5831b(String str, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "jsonObject");
        return null;
    }

    /* renamed from: c */
    public final Object m5832c(String str, InterfaceC13254te0 interfaceC13254te0) {
        Object m5836m = m5836m(str, interfaceC13254te0);
        AbstractC10379bz0.m10863o(m5836m, "null cannot be cast to non-null type kotlin.Any");
        return m5836m;
    }

    /* renamed from: f */
    public final boolean m5833f(String str, InterfaceC13254te0 interfaceC13254te0) {
        Boolean bool = (Boolean) m5836m(str, interfaceC13254te0);
        AbstractC10379bz0.m10863o(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    /* renamed from: g */
    public final int m5834g(String str, InterfaceC13254te0 interfaceC13254te0) {
        Integer m5837p = m5837p(str, interfaceC13254te0);
        AbstractC10379bz0.m10863o(m5837p, "null cannot be cast to non-null type kotlin.Int");
        return m5837p.intValue();
    }

    public final Map<String, Object> getData() {
        return this.f12146c;
    }

    public boolean getHasSubscribers() {
        return this.f12147d.m2067c();
    }

    public final String getId() {
        return m5839s("id", null);
    }

    /* renamed from: l */
    public final long m5835l(String str, InterfaceC13254te0 interfaceC13254te0) {
        Long m5838q = m5838q(str, interfaceC13254te0);
        AbstractC10379bz0.m10863o(m5838q, "null cannot be cast to non-null type kotlin.Long");
        return m5838q.longValue();
    }

    /* renamed from: m */
    public final Object m5836m(String str, InterfaceC13254te0 interfaceC13254te0) {
        Object obj;
        AbstractC10379bz0.m10865q(str, "name");
        synchronized (this.f12146c) {
            try {
                if (!this.f12146c.containsKey(str) && interfaceC13254te0 != null) {
                    obj = interfaceC13254te0.invoke();
                    this.f12146c.put(str, obj);
                }
                obj = this.f12146c.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* renamed from: p */
    public final Integer m5837p(String str, InterfaceC13254te0 interfaceC13254te0) {
        Object m5836m = m5836m(str, interfaceC13254te0);
        if (m5836m == null) {
            return null;
        }
        return m5836m instanceof Integer ? (Integer) m5836m : m5836m instanceof Long ? Integer.valueOf((int) ((Number) m5836m).longValue()) : m5836m instanceof Float ? Integer.valueOf((int) ((Number) m5836m).floatValue()) : m5836m instanceof Double ? Integer.valueOf((int) ((Number) m5836m).doubleValue()) : (Integer) m5836m;
    }

    /* renamed from: q */
    public final Long m5838q(String str, InterfaceC13254te0 interfaceC13254te0) {
        Object m5836m = m5836m(str, interfaceC13254te0);
        if (m5836m == null) {
            return null;
        }
        return m5836m instanceof Long ? (Long) m5836m : m5836m instanceof Integer ? Long.valueOf(((Number) m5836m).intValue()) : m5836m instanceof Float ? Long.valueOf((long) ((Number) m5836m).floatValue()) : m5836m instanceof Double ? Long.valueOf((long) ((Number) m5836m).doubleValue()) : (Long) m5836m;
    }

    /* renamed from: s */
    public final String m5839s(String str, InterfaceC13254te0 interfaceC13254te0) {
        String str2 = (String) m5836m(str, interfaceC13254te0);
        AbstractC10379bz0.m10863o(str2, "null cannot be cast to non-null type kotlin.String");
        return str2;
    }

    /* renamed from: t */
    public final void m5840t(JSONObject jSONObject) {
        boolean z;
        Method method;
        AbstractC10379bz0.m10865q(jSONObject, "jsonObject");
        synchronized (this.f12146c) {
            try {
                this.f12146c.clear();
                Iterator<String> keys = jSONObject.keys();
                AbstractC10379bz0.m10864p(keys, "keys(...)");
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object obj = jSONObject.get(next);
                    if (obj instanceof JSONObject) {
                        AbstractC10379bz0.m10862n(next);
                        Q01 mo5831b = mo5831b(next, (JSONObject) obj);
                        if (mo5831b != null) {
                            this.f12146c.put(next, mo5831b);
                        }
                    } else if (obj instanceof JSONArray) {
                        AbstractC10379bz0.m10862n(next);
                        List mo5830a = mo5830a(next, (JSONArray) obj);
                        if (mo5830a != null) {
                            this.f12146c.put(next, mo5830a);
                        }
                    } else {
                        Method[] methods = getClass().getMethods();
                        AbstractC10379bz0.m10864p(methods, "getMethods(...)");
                        int length = methods.length;
                        int i = 0;
                        while (true) {
                            z = true;
                            if (i >= length) {
                                method = null;
                                break;
                            }
                            method = methods[i];
                            if (!AbstractC10379bz0.m10859k(method.getReturnType(), Void.class)) {
                                if (E12.m1726m0(method.getName(), "get" + next, true)) {
                                    break;
                                }
                            }
                            i++;
                        }
                        Class<?> returnType = method != null ? method.getReturnType() : null;
                        if (AbstractC10379bz0.m10859k(returnType, Double.TYPE) ? true : AbstractC10379bz0.m10859k(returnType, Double.class)) {
                            Map map = this.f12146c;
                            AbstractC10379bz0.m10862n(next);
                            map.put(next, Double.valueOf(jSONObject.getDouble(next)));
                        } else {
                            if (AbstractC10379bz0.m10859k(returnType, Long.TYPE) ? true : AbstractC10379bz0.m10859k(returnType, Long.class)) {
                                Map map2 = this.f12146c;
                                AbstractC10379bz0.m10862n(next);
                                map2.put(next, Long.valueOf(jSONObject.getLong(next)));
                            } else {
                                if (AbstractC10379bz0.m10859k(returnType, Float.TYPE) ? true : AbstractC10379bz0.m10859k(returnType, Float.class)) {
                                    Map map3 = this.f12146c;
                                    AbstractC10379bz0.m10862n(next);
                                    map3.put(next, Float.valueOf((float) jSONObject.getDouble(next)));
                                } else {
                                    if (AbstractC10379bz0.m10859k(returnType, Integer.TYPE) ? true : AbstractC10379bz0.m10859k(returnType, Integer.class)) {
                                        Map map4 = this.f12146c;
                                        AbstractC10379bz0.m10862n(next);
                                        map4.put(next, Integer.valueOf(jSONObject.getInt(next)));
                                    } else {
                                        if (AbstractC10379bz0.m10859k(returnType, Boolean.TYPE) ? true : AbstractC10379bz0.m10859k(returnType, Boolean.class)) {
                                            Map map5 = this.f12146c;
                                            AbstractC10379bz0.m10862n(next);
                                            map5.put(next, Boolean.valueOf(jSONObject.getBoolean(next)));
                                        } else {
                                            if (!AbstractC10379bz0.m10859k(returnType, String.class)) {
                                                z = AbstractC10379bz0.m10859k(returnType, String.class);
                                            }
                                            if (z) {
                                                Map map6 = this.f12146c;
                                                AbstractC10379bz0.m10862n(next);
                                                map6.put(next, jSONObject.getString(next));
                                            } else {
                                                Map map7 = this.f12146c;
                                                AbstractC10379bz0.m10862n(next);
                                                map7.put(next, jSONObject.get(next));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: u */
    public final void m5841u(Q01 q01, String str) {
        Map m29448u0;
        AbstractC10379bz0.m10865q(q01, C4933c7.f34604B);
        synchronized (q01.f12146c) {
            m29448u0 = AbstractC10949fW0.m29448u0(q01.f12146c);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : m29448u0.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Q01) {
                ((Q01) value).f12144a = this;
                linkedHashMap.put(str2, value);
            } else {
                linkedHashMap.put(str2, value);
            }
        }
        if (str != null) {
            linkedHashMap.put("id", str);
        }
        synchronized (this.f12146c) {
            this.f12146c.clear();
            this.f12146c.putAll(linkedHashMap);
        }
    }

    /* renamed from: v */
    public final void m5842v(String str, String str2, String str3, Object obj, Object obj2) {
        this.f12147d.m2065a(new P01(new T01(this, str, str2, obj, obj2), str3));
        if (this.f12144a != null) {
            String str4 = this.f12145b + FilenameUtils.EXTENSION_SEPARATOR + str;
            Q01 q01 = this.f12144a;
            AbstractC10379bz0.m10862n(q01);
            q01.m5842v(str4, str2, str3, obj, obj2);
        }
    }

    /* renamed from: z */
    public final void m5843z(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        m5820J(this, "id", str, 12);
    }

    public Q01(Q01 q01, String str) {
        this.f12144a = q01;
        this.f12145b = str;
        Map synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        AbstractC10379bz0.m10864p(synchronizedMap, "synchronizedMap(...)");
        this.f12146c = synchronizedMap;
        this.f12147d = new F20();
        Q01 q012 = this.f12144a;
        if (q012 != null && str == null) {
            throw new Exception("If parent model is set, parent property must also be set.");
        }
        if (q012 == null && str != null) {
            throw new Exception("If parent property is set, parent model must also be set.");
        }
    }

    public /* synthetic */ Q01(Q01 q01, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : q01, (i & 2) != 0 ? null : str);
    }
}
