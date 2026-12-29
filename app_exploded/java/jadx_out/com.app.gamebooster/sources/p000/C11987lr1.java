package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: lr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11987lr1 implements InterfaceC8790Co0, InterfaceC10839ep0 {

    /* renamed from: f */
    public static final /* synthetic */ int f51903f = 0;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f51904a;

    /* renamed from: b */
    public final InterfaceC11817kp0 f51905b;

    /* renamed from: c */
    public final Object f51906c;

    /* renamed from: d */
    public final Sq2 f51907d;

    /* renamed from: e */
    public volatile boolean f51908e;

    /* renamed from: lr1$a */
    public static final class C7636a {
        public /* synthetic */ C7636a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7636a() {
        }
    }

    static {
        new C7636a(null);
    }

    public C11987lr1(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f51904a = interfaceC9864Wl0;
        this.f51905b = interfaceC11817kp0;
        this.f51906c = AbstractC10949fW0.m29437j0(new Pair("OneSignal", new LinkedHashMap()), new Pair("GTPlayerPurchases", new LinkedHashMap()));
        this.f51907d = new Sq2();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public final Object m32325a(String str, String str2, Class cls, Object obj) {
        SharedPreferences sharedPreferences;
        if (!this.f51906c.containsKey(str)) {
            throw new Exception("Store not found: ".concat(str));
        }
        Object obj2 = this.f51906c.get(str);
        AbstractC10379bz0.m10862n(obj2);
        Map map = (Map) obj2;
        synchronized (map) {
            Object obj3 = map.get(str2);
            if (obj3 == null) {
                if (!map.containsKey(str2)) {
                    synchronized (this) {
                        try {
                            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f51904a).f38468e;
                            AbstractC10379bz0.m10862n(context);
                            sharedPreferences = context.getSharedPreferences(str, 0);
                        } catch (Throwable unused) {
                            sharedPreferences = null;
                        }
                    }
                    if (sharedPreferences != null) {
                        try {
                            if (AbstractC10379bz0.m10859k(cls, String.class)) {
                                return sharedPreferences.getString(str2, (String) obj);
                            }
                            if (AbstractC10379bz0.m10859k(cls, Boolean.TYPE)) {
                                Boolean bool = (Boolean) obj;
                                return Boolean.valueOf(sharedPreferences.getBoolean(str2, bool != null ? bool.booleanValue() : false));
                            }
                            if (AbstractC10379bz0.m10859k(cls, Integer.TYPE)) {
                                Integer num = (Integer) obj;
                                return Integer.valueOf(sharedPreferences.getInt(str2, num != null ? num.intValue() : 0));
                            }
                            if (AbstractC10379bz0.m10859k(cls, Long.TYPE)) {
                                Long l = (Long) obj;
                                return Long.valueOf(sharedPreferences.getLong(str2, l != null ? l.longValue() : 0L));
                            }
                            if (AbstractC10379bz0.m10859k(cls, Set.class)) {
                                return sharedPreferences.getStringSet(str2, (Set) obj);
                            }
                            return null;
                        } catch (Exception unused2) {
                        }
                    }
                    if (AbstractC10379bz0.m10859k(cls, String.class)) {
                        return (String) obj;
                    }
                    if (AbstractC10379bz0.m10859k(cls, Boolean.TYPE)) {
                        Boolean bool2 = (Boolean) obj;
                        return Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                    }
                    if (AbstractC10379bz0.m10859k(cls, Integer.TYPE)) {
                        Integer num2 = (Integer) obj;
                        return Integer.valueOf(num2 != null ? num2.intValue() : 0);
                    }
                    if (AbstractC10379bz0.m10859k(cls, Long.TYPE)) {
                        Long l2 = (Long) obj;
                        return Long.valueOf(l2 != null ? l2.longValue() : 0L);
                    }
                    if (AbstractC10379bz0.m10859k(cls, Set.class)) {
                        return (Set) obj;
                    }
                    return null;
                }
            }
            return obj3;
        }
    }

    /* renamed from: b */
    public final Boolean m32326b(String str, String str2, Boolean bool) {
        AbstractC10379bz0.m10865q(str2, "key");
        return (Boolean) m32325a(str, str2, Boolean.TYPE, bool);
    }

    /* renamed from: c */
    public final String m32327c(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str2, "key");
        return (String) m32325a(str, str2, String.class, str3);
    }

    /* renamed from: d */
    public final Set m32328d(String str) {
        return (Set) m32325a("OneSignal", str, Set.class, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    /* renamed from: e */
    public final void m32329e(Object obj, String str, String str2) {
        if (!this.f51906c.containsKey(str)) {
            throw new Exception("Store not found: ".concat(str));
        }
        Object obj2 = this.f51906c.get(str);
        AbstractC10379bz0.m10862n(obj2);
        Map map = (Map) obj2;
        synchronized (map) {
            map.put(str2, obj);
        }
        PS0.m5634a("OneSignal: PreferencesService queued write for store=" + str + " key=" + str2, null);
        this.f51907d.m6792a();
    }

    /* renamed from: f */
    public final void m32330f(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str2, "key");
        m32329e(str3, str, str2);
    }

    /* renamed from: g */
    public final void m32331g(String str, Set set) {
        m32329e(set, "OneSignal", str);
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        PS0.m5634a("OneSignal: PreferencesService starting async write loop", null);
        LV1.m4356L(new C12150mr1(this, null));
    }
}
