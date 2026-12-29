package io.sentry;

import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.internal.SafeDKWebAppInterface;
import io.sentry.clientreport.C7146a;
import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7274D;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7295n;
import io.sentry.protocol.C7297p;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import io.sentry.protocol.profiling.C7298a;
import io.sentry.rrweb.EnumC7342c;
import io.sentry.rrweb.EnumC7343d;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7401q;
import io.sentry.util.C7393i;
import io.sentry.vendor.gson.stream.EnumC7412b;
import java.io.File;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC8323vk;
import p000.CallableC7767nr;

/* renamed from: io.sentry.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7167f implements InterfaceC7427z0 {

    /* renamed from: a */
    public final /* synthetic */ int f48692a;

    public /* synthetic */ C7167f(int i) {
        this.f48692a = i;
    }

    /* renamed from: b */
    public static C7176g m31099b(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        Date date = new Date();
        String str = null;
        String str2 = null;
        ConcurrentHashMap concurrentHashMap = null;
        String str3 = null;
        String str4 = null;
        EnumC7361t2 enumC7361t2 = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            switch (nextName) {
                case "origin":
                    str4 = interfaceC7258o1.mo30530O();
                    break;
                case "data":
                    ConcurrentHashMap m31276q = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                    if (m31276q != null && !m31276q.isEmpty()) {
                        concurrentHashMap = m31276q;
                        break;
                    }
                    break;
                case "type":
                    str2 = interfaceC7258o1.mo30530O();
                    break;
                case "category":
                    str3 = interfaceC7258o1.mo30530O();
                    break;
                case "timestamp":
                    Date mo30543w = interfaceC7258o1.mo30543w(iLogger);
                    if (mo30543w == null) {
                        break;
                    } else {
                        date = mo30543w;
                        break;
                    }
                case "level":
                    try {
                        enumC7361t2 = EnumC7361t2.valueOf(interfaceC7258o1.nextString().toUpperCase(Locale.ROOT));
                        break;
                    } catch (Exception e) {
                        iLogger.mo30503d(EnumC7361t2.ERROR, e, "Error when deserializing SentryLevel", new Object[0]);
                        break;
                    }
                case "message":
                    str = interfaceC7258o1.mo30530O();
                    break;
                default:
                    if (concurrentHashMap2 == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }
                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap2, nextName);
                    break;
            }
        }
        C7176g c7176g = new C7176g(date);
        c7176g.f48727d = str;
        c7176g.f48728e = str2;
        if (concurrentHashMap != null) {
            c7176g.f48729f = concurrentHashMap;
        }
        c7176g.f48730g = str3;
        c7176g.f48731h = str4;
        c7176g.f48732i = enumC7361t2;
        c7176g.f48733j = concurrentHashMap2;
        interfaceC7258o1.endObject();
        return c7176g;
    }

    /* renamed from: c */
    public static C6859T1 m31100c(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C6859T1 c6859t1 = new C6859T1();
        c6859t1.f47544c = false;
        ConcurrentHashMap concurrentHashMap = null;
        c6859t1.f47545d = null;
        c6859t1.f47542a = false;
        c6859t1.f47543b = null;
        c6859t1.f47550i = false;
        c6859t1.f47546e = null;
        c6859t1.f47547f = false;
        c6859t1.f47548g = false;
        c6859t1.f47554m = EnumC7416w1.MANUAL;
        c6859t1.f47549h = 0;
        c6859t1.f47551j = true;
        c6859t1.f47552k = false;
        c6859t1.f47553l = true;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            switch (nextName) {
                case "is_enable_app_start_profiling":
                    Boolean mo30544y = interfaceC7258o1.mo30544y();
                    if (mo30544y == null) {
                        break;
                    } else {
                        c6859t1.f47551j = mo30544y.booleanValue();
                        break;
                    }
                case "trace_sampled":
                    Boolean mo30544y2 = interfaceC7258o1.mo30544y();
                    if (mo30544y2 == null) {
                        break;
                    } else {
                        c6859t1.f47544c = mo30544y2.booleanValue();
                        break;
                    }
                case "profiling_traces_dir_path":
                    String mo30530O = interfaceC7258o1.mo30530O();
                    if (mo30530O == null) {
                        break;
                    } else {
                        c6859t1.f47546e = mo30530O;
                        break;
                    }
                case "is_continuous_profiling_enabled":
                    Boolean mo30544y3 = interfaceC7258o1.mo30544y();
                    if (mo30544y3 == null) {
                        break;
                    } else {
                        c6859t1.f47548g = mo30544y3.booleanValue();
                        break;
                    }
                case "is_profiling_enabled":
                    Boolean mo30544y4 = interfaceC7258o1.mo30544y();
                    if (mo30544y4 == null) {
                        break;
                    } else {
                        c6859t1.f47547f = mo30544y4.booleanValue();
                        break;
                    }
                case "is_start_profiler_on_app_start":
                    Boolean mo30544y5 = interfaceC7258o1.mo30544y();
                    if (mo30544y5 == null) {
                        break;
                    } else {
                        c6859t1.f47552k = mo30544y5.booleanValue();
                        break;
                    }
                case "profile_sampled":
                    Boolean mo30544y6 = interfaceC7258o1.mo30544y();
                    if (mo30544y6 == null) {
                        break;
                    } else {
                        c6859t1.f47542a = mo30544y6.booleanValue();
                        break;
                    }
                case "profile_lifecycle":
                    String mo30530O2 = interfaceC7258o1.mo30530O();
                    if (mo30530O2 == null) {
                        break;
                    } else {
                        try {
                            c6859t1.f47554m = EnumC7416w1.valueOf(mo30530O2);
                            break;
                        } catch (IllegalArgumentException unused) {
                            iLogger.mo30505i(EnumC7361t2.ERROR, "Error when deserializing ProfileLifecycle: ".concat(mo30530O2), new Object[0]);
                            break;
                        }
                    }
                case "continuous_profile_sampled":
                    Boolean mo30544y7 = interfaceC7258o1.mo30544y();
                    if (mo30544y7 == null) {
                        break;
                    } else {
                        c6859t1.f47550i = mo30544y7.booleanValue();
                        break;
                    }
                case "profiling_traces_hz":
                    Integer mo30528K = interfaceC7258o1.mo30528K();
                    if (mo30528K == null) {
                        break;
                    } else {
                        c6859t1.f47549h = mo30528K.intValue();
                        break;
                    }
                case "trace_sample_rate":
                    Double mo30542v = interfaceC7258o1.mo30542v();
                    if (mo30542v == null) {
                        break;
                    } else {
                        c6859t1.f47545d = mo30542v;
                        break;
                    }
                case "enable_legacy_profiling":
                    Boolean mo30544y8 = interfaceC7258o1.mo30544y();
                    if (mo30544y8 == null) {
                        break;
                    } else {
                        c6859t1.f47553l = mo30544y8.booleanValue();
                        break;
                    }
                case "profile_sample_rate":
                    Double mo30542v2 = interfaceC7258o1.mo30542v();
                    if (mo30542v2 == null) {
                        break;
                    } else {
                        c6859t1.f47543b = mo30542v2;
                        break;
                    }
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName);
                    break;
            }
        }
        c6859t1.f47555n = concurrentHashMap;
        interfaceC7258o1.endObject();
        return c6859t1;
    }

    /* renamed from: d */
    public static C7185h3 m31101d(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C7307w c7307w = null;
        C7226j3 c7226j3 = null;
        String str = null;
        ConcurrentHashMap concurrentHashMap = null;
        C7226j3 c7226j32 = null;
        String str2 = null;
        EnumC7236l3 enumC7236l3 = null;
        String str3 = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        Map map = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            switch (nextName) {
                case "span_id":
                    c7226j3 = new C7226j3(interfaceC7258o1.nextString());
                    break;
                case "parent_span_id":
                    c7226j32 = (C7226j3) interfaceC7258o1.mo30527B(iLogger, new C7167f(23));
                    break;
                case "description":
                    str2 = interfaceC7258o1.nextString();
                    break;
                case "origin":
                    str3 = interfaceC7258o1.nextString();
                    break;
                case "status":
                    enumC7236l3 = (EnumC7236l3) interfaceC7258o1.mo30527B(iLogger, new C7167f(24));
                    break;
                case "op":
                    str = interfaceC7258o1.nextString();
                    break;
                case "data":
                    map = (Map) interfaceC7258o1.mo30534c0();
                    break;
                case "tags":
                    concurrentHashMap2 = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                    break;
                case "trace_id":
                    c7307w = new C7307w(interfaceC7258o1.nextString());
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName);
                    break;
            }
        }
        if (c7307w == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
            iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"trace_id\"", illegalStateException);
            throw illegalStateException;
        }
        if (c7226j3 == null) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"span_id\"");
            iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"span_id\"", illegalStateException2);
            throw illegalStateException2;
        }
        if (str == null) {
            str = "";
        }
        C7185h3 c7185h3 = new C7185h3(c7307w, c7226j3, str, c7226j32);
        c7185h3.f48764f = str2;
        c7185h3.f48765g = enumC7236l3;
        c7185h3.f48767i = str3;
        if (concurrentHashMap2 != null) {
            c7185h3.f48766h = concurrentHashMap2;
        }
        if (map != null) {
            c7185h3.f48768j = map;
        }
        c7185h3.f48769k = concurrentHashMap;
        interfaceC7258o1.endObject();
        return c7185h3;
    }

    /* renamed from: e */
    public static IllegalStateException m31102e(String str, ILogger iLogger) {
        String m35203n = AbstractC8323vk.m35203n("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m35203n);
        iLogger.mo30504f(EnumC7361t2.ERROR, m35203n, illegalStateException);
        return illegalStateException;
    }

    /* renamed from: f */
    public static IllegalStateException m31103f(String str, ILogger iLogger) {
        String m35203n = AbstractC8323vk.m35203n("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m35203n);
        iLogger.mo30504f(EnumC7361t2.ERROR, m35203n, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // io.sentry.InterfaceC7427z0
    /* renamed from: a */
    public final Object mo31009a(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        int i;
        char c;
        char c2;
        ArrayList arrayList;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        int i2 = 17;
        int i3 = 11;
        int i4 = 10;
        switch (this.f48692a) {
            case 0:
                return m31099b(interfaceC7258o1, iLogger);
            case 1:
                interfaceC7258o1.beginObject();
                C7307w c7307w = C7307w.f49159b;
                C7383u1 c7383u1 = new C7383u1(c7307w, c7307w, null, new HashMap(), Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), "android", C6864U2.empty());
                ConcurrentHashMap concurrentHashMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName = interfaceC7258o1.nextName();
                    nextName.getClass();
                    switch (nextName.hashCode()) {
                        case -1840434063:
                            if (nextName.equals("debug_meta")) {
                                i = 0;
                                break;
                            }
                            i = -1;
                            break;
                        case -362243017:
                            if (nextName.equals("measurements")) {
                                i = 1;
                                break;
                            }
                            i = -1;
                            break;
                        case -309425751:
                            if (nextName.equals("profile")) {
                                i = 2;
                                break;
                            }
                            i = -1;
                            break;
                        case -85904877:
                            if (nextName.equals("environment")) {
                                i = 3;
                                break;
                            }
                            i = -1;
                            break;
                        case 55126294:
                            if (nextName.equals("timestamp")) {
                                i = 4;
                                break;
                            }
                            i = -1;
                            break;
                        case 178573617:
                            if (nextName.equals("profiler_id")) {
                                i = 5;
                                break;
                            }
                            i = -1;
                            break;
                        case 351608024:
                            if (nextName.equals("version")) {
                                i = 6;
                                break;
                            }
                            i = -1;
                            break;
                        case 831846208:
                            if (nextName.equals(FirebaseAnalytics.Param.CONTENT_TYPE)) {
                                i = 7;
                                break;
                            }
                            i = -1;
                            break;
                        case 1090594823:
                            if (nextName.equals("release")) {
                                i = 8;
                                break;
                            }
                            i = -1;
                            break;
                        case 1102774726:
                            if (nextName.equals("client_sdk")) {
                                i = 9;
                                break;
                            }
                            i = -1;
                            break;
                        case 1874684019:
                            if (nextName.equals("platform")) {
                                i = 10;
                                break;
                            }
                            i = -1;
                            break;
                        case 1953158756:
                            if (nextName.equals("sampled_profile")) {
                                i = i3;
                                break;
                            }
                            i = -1;
                            break;
                        case 2005113901:
                            if (nextName.equals("chunk_id")) {
                                i = 12;
                                break;
                            }
                            i = -1;
                            break;
                        default:
                            i = -1;
                            break;
                    }
                    switch (i) {
                        case 0:
                            C7287f c7287f = (C7287f) interfaceC7258o1.mo30527B(iLogger, new C7146a(8));
                            if (c7287f != null) {
                                c7383u1.f49391a = c7287f;
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            HashMap mo30531P = interfaceC7258o1.mo30531P(iLogger, new C7146a(2));
                            if (mo30531P != null) {
                                c7383u1.f49395e.putAll(mo30531P);
                            }
                            break;
                        case 2:
                            C7298a c7298a = (C7298a) interfaceC7258o1.mo30527B(iLogger, new C7274D(5));
                            if (c7298a != null) {
                                c7383u1.f49404n = c7298a;
                            }
                            break;
                        case 3:
                            String mo30530O = interfaceC7258o1.mo30530O();
                            if (mo30530O != null) {
                                c7383u1.f49398h = mo30530O;
                            }
                            break;
                        case 4:
                            Double mo30542v = interfaceC7258o1.mo30542v();
                            if (mo30542v != null) {
                                c7383u1.f49400j = mo30542v.doubleValue();
                            }
                            break;
                        case 5:
                            C7307w c7307w2 = (C7307w) interfaceC7258o1.mo30527B(iLogger, new C7146a(23));
                            if (c7307w2 != null) {
                                c7383u1.f49392b = c7307w2;
                            }
                            break;
                        case 6:
                            String mo30530O2 = interfaceC7258o1.mo30530O();
                            if (mo30530O2 != null) {
                                c7383u1.f49399i = mo30530O2;
                            }
                            break;
                        case 7:
                            String mo30530O3 = interfaceC7258o1.mo30530O();
                            if (mo30530O3 != null) {
                                c7383u1.f49401k = mo30530O3;
                            }
                            break;
                        case 8:
                            String mo30530O4 = interfaceC7258o1.mo30530O();
                            if (mo30530O4 != null) {
                                c7383u1.f49397g = mo30530O4;
                            }
                            break;
                        case 9:
                            C7305u c7305u = (C7305u) interfaceC7258o1.mo30527B(iLogger, new C7146a(21));
                            if (c7305u != null) {
                                c7383u1.f49394d = c7305u;
                            }
                            break;
                        case 10:
                            String mo30530O5 = interfaceC7258o1.mo30530O();
                            if (mo30530O5 != null) {
                                c7383u1.f49396f = mo30530O5;
                            }
                            break;
                        case 11:
                            String mo30530O6 = interfaceC7258o1.mo30530O();
                            if (mo30530O6 != null) {
                                c7383u1.f49403m = mo30530O6;
                            }
                            break;
                        case 12:
                            C7307w c7307w3 = (C7307w) interfaceC7258o1.mo30527B(iLogger, new C7146a(23));
                            if (c7307w3 != null) {
                                c7383u1.f49393c = c7307w3;
                            }
                            break;
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName);
                            break;
                    }
                    i3 = 11;
                }
                c7383u1.f49405o = concurrentHashMap;
                interfaceC7258o1.endObject();
                return c7383u1;
            case 2:
                interfaceC7258o1.beginObject();
                C7408v1 c7408v1 = new C7408v1(C7307w.f49159b);
                ConcurrentHashMap concurrentHashMap2 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName2 = interfaceC7258o1.nextName();
                    nextName2.getClass();
                    if (nextName2.equals("profiler_id")) {
                        C7307w c7307w4 = (C7307w) interfaceC7258o1.mo30527B(iLogger, new C7146a(23));
                        if (c7307w4 != null) {
                            c7408v1.f49441a = c7307w4;
                        }
                    } else {
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap2 = new ConcurrentHashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, concurrentHashMap2, nextName2);
                    }
                }
                c7408v1.f49442b = concurrentHashMap2;
                interfaceC7258o1.endObject();
                return c7408v1;
            case 3:
                interfaceC7258o1.beginObject();
                File file = new File("dummy");
                Date date = new Date();
                ArrayList arrayList2 = new ArrayList();
                C7307w c7307w5 = C7307w.f49159b;
                C7420x1 c7420x1 = new C7420x1(file, date, arrayList2, "", c7307w5.m31222a(), new C7185h3(c7307w5, C7226j3.f48839b, "op", null).f48759a.m31222a(), "0", 0, "", new CallableC6830M(1), null, null, null, null, null, null, null, null, Constants.NORMAL, new HashMap());
                ConcurrentHashMap concurrentHashMap3 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName3 = interfaceC7258o1.nextName();
                    nextName3.getClass();
                    switch (nextName3.hashCode()) {
                        case -2133529830:
                            if (nextName3.equals("device_manufacturer")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1981468849:
                            if (nextName3.equals("android_api_level")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1430655860:
                            if (nextName3.equals("build_id")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1172160413:
                            if (nextName3.equals("device_locale")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1102636175:
                            if (nextName3.equals(AnalyticsEventTypeAdapter.PROFILE_ID)) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case -716656436:
                            if (nextName3.equals("device_os_build_number")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -591076352:
                            if (nextName3.equals("device_model")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case -512511455:
                            if (nextName3.equals("device_is_emulator")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case -478065584:
                            if (nextName3.equals("duration_ns")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case -362243017:
                            if (nextName3.equals("measurements")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case -332426004:
                            if (nextName3.equals("device_physical_memory_bytes")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case -212264198:
                            if (nextName3.equals("device_cpu_frequencies")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case -102985484:
                            if (nextName3.equals("version_code")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case -102670958:
                            if (nextName3.equals("version_name")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case -85904877:
                            if (nextName3.equals("environment")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        case 55126294:
                            if (nextName3.equals("timestamp")) {
                                c = 15;
                                break;
                            }
                            c = 65535;
                            break;
                        case 508853068:
                            if (nextName3.equals("transaction_name")) {
                                c = 16;
                                break;
                            }
                            c = 65535;
                            break;
                        case 796476189:
                            if (nextName3.equals("device_os_name")) {
                                c = 17;
                                break;
                            }
                            c = 65535;
                            break;
                        case 839674195:
                            if (nextName3.equals("architecture")) {
                                c = 18;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1010584092:
                            if (nextName3.equals("transaction_id")) {
                                c = 19;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1052553990:
                            if (nextName3.equals("device_os_version")) {
                                c = 20;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1163928186:
                            if (nextName3.equals("truncation_reason")) {
                                c = 21;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1270300245:
                            if (nextName3.equals("trace_id")) {
                                c = 22;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1874684019:
                            if (nextName3.equals("platform")) {
                                c = 23;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1953158756:
                            if (nextName3.equals("sampled_profile")) {
                                c = 24;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1954122069:
                            if (nextName3.equals("transactions")) {
                                c = 25;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            String mo30530O7 = interfaceC7258o1.mo30530O();
                            if (mo30530O7 != null) {
                                c7420x1.f49491e = mo30530O7;
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            Integer mo30528K = interfaceC7258o1.mo30528K();
                            if (mo30528K != null) {
                                c7420x1.f49489c = mo30528K.intValue();
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            String mo30530O8 = interfaceC7258o1.mo30530O();
                            if (mo30530O8 != null) {
                                c7420x1.f49501o = mo30530O8;
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            String mo30530O9 = interfaceC7258o1.mo30530O();
                            if (mo30530O9 != null) {
                                c7420x1.f49490d = mo30530O9;
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            String mo30530O10 = interfaceC7258o1.mo30530O();
                            if (mo30530O10 != null) {
                                c7420x1.f49509w = mo30530O10;
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            String mo30530O11 = interfaceC7258o1.mo30530O();
                            if (mo30530O11 != null) {
                                c7420x1.f49493g = mo30530O11;
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            String mo30530O12 = interfaceC7258o1.mo30530O();
                            if (mo30530O12 != null) {
                                c7420x1.f49492f = mo30530O12;
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            Boolean mo30544y = interfaceC7258o1.mo30544y();
                            if (mo30544y != null) {
                                c7420x1.f49496j = mo30544y.booleanValue();
                                break;
                            } else {
                                break;
                            }
                        case '\b':
                            String mo30530O13 = interfaceC7258o1.mo30530O();
                            if (mo30530O13 != null) {
                                c7420x1.f49504r = mo30530O13;
                                break;
                            } else {
                                break;
                            }
                        case '\t':
                            HashMap mo30531P2 = interfaceC7258o1.mo30531P(iLogger, new C7146a(2));
                            if (mo30531P2 != null) {
                                c7420x1.f49484A.putAll(mo30531P2);
                                break;
                            } else {
                                break;
                            }
                        case '\n':
                            String mo30530O14 = interfaceC7258o1.mo30530O();
                            if (mo30530O14 != null) {
                                c7420x1.f49499m = mo30530O14;
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            List list = (List) interfaceC7258o1.mo30534c0();
                            if (list != null) {
                                c7420x1.f49498l = list;
                                break;
                            } else {
                                break;
                            }
                        case '\f':
                            String mo30530O15 = interfaceC7258o1.mo30530O();
                            if (mo30530O15 != null) {
                                c7420x1.f49505s = mo30530O15;
                                break;
                            } else {
                                break;
                            }
                        case '\r':
                            String mo30530O16 = interfaceC7258o1.mo30530O();
                            if (mo30530O16 != null) {
                                c7420x1.f49506t = mo30530O16;
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            String mo30530O17 = interfaceC7258o1.mo30530O();
                            if (mo30530O17 != null) {
                                c7420x1.f49510x = mo30530O17;
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            Date mo30543w = interfaceC7258o1.mo30543w(iLogger);
                            if (mo30543w != null) {
                                c7420x1.f49512z = mo30543w;
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            String mo30530O18 = interfaceC7258o1.mo30530O();
                            if (mo30530O18 != null) {
                                c7420x1.f49503q = mo30530O18;
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            String mo30530O19 = interfaceC7258o1.mo30530O();
                            if (mo30530O19 != null) {
                                c7420x1.f49494h = mo30530O19;
                                break;
                            } else {
                                break;
                            }
                        case 18:
                            String mo30530O20 = interfaceC7258o1.mo30530O();
                            if (mo30530O20 != null) {
                                c7420x1.f49497k = mo30530O20;
                                break;
                            } else {
                                break;
                            }
                        case 19:
                            String mo30530O21 = interfaceC7258o1.mo30530O();
                            if (mo30530O21 != null) {
                                c7420x1.f49507u = mo30530O21;
                                break;
                            } else {
                                break;
                            }
                        case 20:
                            String mo30530O22 = interfaceC7258o1.mo30530O();
                            if (mo30530O22 != null) {
                                c7420x1.f49495i = mo30530O22;
                                break;
                            } else {
                                break;
                            }
                        case 21:
                            String mo30530O23 = interfaceC7258o1.mo30530O();
                            if (mo30530O23 != null) {
                                c7420x1.f49511y = mo30530O23;
                                break;
                            } else {
                                break;
                            }
                        case 22:
                            String mo30530O24 = interfaceC7258o1.mo30530O();
                            if (mo30530O24 != null) {
                                c7420x1.f49508v = mo30530O24;
                                break;
                            } else {
                                break;
                            }
                        case 23:
                            String mo30530O25 = interfaceC7258o1.mo30530O();
                            if (mo30530O25 != null) {
                                c7420x1.f49500n = mo30530O25;
                                break;
                            } else {
                                break;
                            }
                        case 24:
                            String mo30530O26 = interfaceC7258o1.mo30530O();
                            if (mo30530O26 != null) {
                                c7420x1.f49485B = mo30530O26;
                                break;
                            } else {
                                break;
                            }
                        case 25:
                            ArrayList mo30536f0 = interfaceC7258o1.mo30536f0(iLogger, new C7167f(4));
                            if (mo30536f0 != null) {
                                c7420x1.f49502p.addAll(mo30536f0);
                                break;
                            } else {
                                break;
                            }
                        default:
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap3, nextName3);
                            break;
                    }
                }
                c7420x1.f49486C = concurrentHashMap3;
                interfaceC7258o1.endObject();
                return c7420x1;
            case 4:
                interfaceC7258o1.beginObject();
                C7424y1 c7424y1 = new C7424y1(C7234l1.f48862a, 0L, 0L);
                ConcurrentHashMap concurrentHashMap4 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName4 = interfaceC7258o1.nextName();
                    nextName4.getClass();
                    switch (nextName4.hashCode()) {
                        case -112372011:
                            if (nextName4.equals("relative_start_ns")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -84607876:
                            if (nextName4.equals("relative_end_ns")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3355:
                            if (nextName4.equals("id")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3373707:
                            if (nextName4.equals("name")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1270300245:
                            if (nextName4.equals("trace_id")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1566648660:
                            if (nextName4.equals("relative_cpu_end_ms")) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1902256621:
                            if (nextName4.equals("relative_cpu_start_ms")) {
                                c2 = 6;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            Long mo30529N = interfaceC7258o1.mo30529N();
                            if (mo30529N != null) {
                                c7424y1.f49524d = mo30529N;
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            Long mo30529N2 = interfaceC7258o1.mo30529N();
                            if (mo30529N2 != null) {
                                c7424y1.f49525e = mo30529N2;
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            String mo30530O27 = interfaceC7258o1.mo30530O();
                            if (mo30530O27 != null) {
                                c7424y1.f49521a = mo30530O27;
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            String mo30530O28 = interfaceC7258o1.mo30530O();
                            if (mo30530O28 != null) {
                                c7424y1.f49523c = mo30530O28;
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            String mo30530O29 = interfaceC7258o1.mo30530O();
                            if (mo30530O29 != null) {
                                c7424y1.f49522b = mo30530O29;
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            Long mo30529N3 = interfaceC7258o1.mo30529N();
                            if (mo30529N3 != null) {
                                c7424y1.f49527g = mo30529N3;
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            Long mo30529N4 = interfaceC7258o1.mo30529N();
                            if (mo30529N4 != null) {
                                c7424y1.f49526f = mo30529N4;
                                break;
                            } else {
                                break;
                            }
                        default:
                            if (concurrentHashMap4 == null) {
                                concurrentHashMap4 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap4, nextName4);
                            break;
                    }
                }
                c7424y1.f49528h = concurrentHashMap4;
                interfaceC7258o1.endObject();
                return c7424y1;
            case 5:
                C6792C1 c6792c1 = new C6792C1();
                interfaceC7258o1.beginObject();
                HashMap hashMap = null;
                Integer num = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName5 = interfaceC7258o1.nextName();
                    nextName5.getClass();
                    if (nextName5.equals("segment_id")) {
                        num = interfaceC7258o1.mo30528K();
                    } else {
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, hashMap, nextName5);
                    }
                }
                interfaceC7258o1.endObject();
                interfaceC7258o1.setLenient(true);
                List list2 = (List) interfaceC7258o1.mo30534c0();
                interfaceC7258o1.setLenient(false);
                if (list2 != null) {
                    arrayList = new ArrayList(list2.size());
                    for (Object obj : list2) {
                        if (obj instanceof Map) {
                            Map map = (Map) obj;
                            C7393i c7393i = new C7393i(map);
                            for (Map.Entry entry : map.entrySet()) {
                                String str = (String) entry.getKey();
                                Object value = entry.getValue();
                                if (str.equals("type")) {
                                    EnumC7342c enumC7342c = EnumC7342c.values()[((Integer) value).intValue()];
                                    int i5 = AbstractC6788B1.f47349b[enumC7342c.ordinal()];
                                    if (i5 == 1) {
                                        Map map2 = (Map) map.get("data");
                                        if (map2 == null) {
                                            map2 = Collections.EMPTY_MAP;
                                        }
                                        Integer num2 = (Integer) map2.get("source");
                                        if (num2 != null) {
                                            EnumC7343d enumC7343d = EnumC7343d.values()[num2.intValue()];
                                            int i6 = AbstractC6788B1.f47348a[enumC7343d.ordinal()];
                                            if (i6 == 1) {
                                                arrayList.add(C7274D.m31212d(c7393i, iLogger));
                                            } else if (i6 != 2) {
                                                iLogger.mo30505i(EnumC7361t2.DEBUG, "Unsupported rrweb incremental snapshot type %s", enumC7343d);
                                            } else {
                                                arrayList.add(C7274D.m31213e(c7393i, iLogger));
                                            }
                                        }
                                    } else if (i5 == 2) {
                                        arrayList.add(C7274D.m31214f(c7393i, iLogger));
                                    } else if (i5 != 3) {
                                        iLogger.mo30505i(EnumC7361t2.DEBUG, "Unsupported rrweb event type %s", enumC7342c);
                                    } else {
                                        Map map3 = (Map) map.get("data");
                                        if (map3 == null) {
                                            map3 = Collections.EMPTY_MAP;
                                        }
                                        String str2 = (String) map3.get("tag");
                                        if (str2 != null) {
                                            switch (str2.hashCode()) {
                                                case -226040934:
                                                    if (str2.equals("performanceSpan")) {
                                                        c3 = 0;
                                                        break;
                                                    }
                                                    c3 = 65535;
                                                    break;
                                                case 112202875:
                                                    if (str2.equals("video")) {
                                                        c3 = 1;
                                                        break;
                                                    }
                                                    c3 = 65535;
                                                    break;
                                                case 1106718723:
                                                    if (str2.equals("breadcrumb")) {
                                                        c3 = 2;
                                                        break;
                                                    }
                                                    c3 = 65535;
                                                    break;
                                                default:
                                                    c3 = 65535;
                                                    break;
                                            }
                                            switch (c3) {
                                                case 0:
                                                    arrayList.add(C7274D.m31215g(c7393i, iLogger));
                                                    break;
                                                case 1:
                                                    arrayList.add(C7274D.m31216h(c7393i, iLogger));
                                                    break;
                                                case 2:
                                                    arrayList.add(C7274D.m31211c(c7393i, iLogger));
                                                    break;
                                                default:
                                                    iLogger.mo30505i(EnumC7361t2.DEBUG, "Unsupported rrweb event type %s", enumC7342c);
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    arrayList = null;
                }
                c6792c1.f47358a = num;
                c6792c1.f47359b = arrayList;
                c6792c1.f47360c = hashMap;
                return c6792c1;
            case 6:
                return m31100c(interfaceC7258o1, iLogger);
            case 7:
                interfaceC7258o1.beginObject();
                C7305u c7305u2 = null;
                C7254n3 c7254n3 = null;
                Date date2 = null;
                HashMap hashMap2 = null;
                C7307w c7307w6 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName6 = interfaceC7258o1.nextName();
                    nextName6.getClass();
                    switch (nextName6.hashCode()) {
                        case 113722:
                            if (nextName6.equals("sdk")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 110620997:
                            if (nextName6.equals("trace")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 278118624:
                            if (nextName6.equals("event_id")) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1980389946:
                            if (nextName6.equals("sent_at")) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        default:
                            c4 = 65535;
                            break;
                    }
                    switch (c4) {
                        case 0:
                            c7305u2 = (C7305u) interfaceC7258o1.mo30527B(iLogger, new C7146a(21));
                            break;
                        case 1:
                            c7254n3 = (C7254n3) interfaceC7258o1.mo30527B(iLogger, new C7167f(25));
                            break;
                        case 2:
                            c7307w6 = (C7307w) interfaceC7258o1.mo30527B(iLogger, new C7146a(23));
                            break;
                        case 3:
                            date2 = interfaceC7258o1.mo30543w(iLogger);
                            break;
                        default:
                            if (hashMap2 == null) {
                                hashMap2 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap2, nextName6);
                            break;
                    }
                }
                C7160d2 c7160d2 = new C7160d2(c7307w6, c7305u2, c7254n3);
                c7160d2.f48664d = date2;
                c7160d2.f48665e = hashMap2;
                interfaceC7258o1.endObject();
                return c7160d2;
            case 8:
                interfaceC7258o1.beginObject();
                Integer num3 = null;
                HashMap hashMap3 = null;
                EnumC7356s2 enumC7356s2 = null;
                int i7 = 0;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                Integer num4 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName7 = interfaceC7258o1.nextName();
                    nextName7.getClass();
                    switch (nextName7.hashCode()) {
                        case -1966910237:
                            if (nextName7.equals("item_count")) {
                                c5 = 0;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case -1322499488:
                            if (nextName7.equals("meta_length")) {
                                c5 = 1;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case -1106363674:
                            if (nextName7.equals("length")) {
                                c5 = 2;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case -734768633:
                            if (nextName7.equals("filename")) {
                                c5 = 3;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case -672977706:
                            if (nextName7.equals("attachment_type")) {
                                c5 = 4;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case 3575610:
                            if (nextName7.equals("type")) {
                                c5 = 5;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case 831846208:
                            if (nextName7.equals(FirebaseAnalytics.Param.CONTENT_TYPE)) {
                                c5 = 6;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case 1874684019:
                            if (nextName7.equals("platform")) {
                                c5 = 7;
                                break;
                            }
                            c5 = 65535;
                            break;
                        default:
                            c5 = 65535;
                            break;
                    }
                    switch (c5) {
                        case 0:
                            num4 = interfaceC7258o1.mo30528K();
                            break;
                        case 1:
                            num3 = interfaceC7258o1.mo30528K();
                            break;
                        case 2:
                            i7 = interfaceC7258o1.nextInt();
                            break;
                        case 3:
                            str4 = interfaceC7258o1.mo30530O();
                            break;
                        case 4:
                            str5 = interfaceC7258o1.mo30530O();
                            break;
                        case 5:
                            enumC7356s2 = (EnumC7356s2) interfaceC7258o1.mo30527B(iLogger, new C7167f(i4));
                            break;
                        case 6:
                            str3 = interfaceC7258o1.mo30530O();
                            break;
                        case 7:
                            str6 = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (hashMap3 == null) {
                                hashMap3 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap3, nextName7);
                            break;
                    }
                }
                if (enumC7356s2 == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"type\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"type\"", illegalStateException);
                    throw illegalStateException;
                }
                C7225j2 c7225j2 = new C7225j2(enumC7356s2, i7, null, str3, str4, str5, str6, num4, num3 != null ? new CallableC7767nr(num3, 12) : null);
                c7225j2.f48838j = hashMap3;
                interfaceC7258o1.endObject();
                return c7225j2;
            case 9:
                interfaceC7258o1.beginObject();
                C7230k2 c7230k2 = new C7230k2();
                ConcurrentHashMap concurrentHashMap5 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName8 = interfaceC7258o1.nextName();
                    nextName8.getClass();
                    switch (nextName8.hashCode()) {
                        case -1375934236:
                            if (nextName8.equals(FileUploadManager.f38892c)) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1337936983:
                            if (nextName8.equals("threads")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1097337456:
                            if (nextName8.equals("logger")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 55126294:
                            if (nextName8.equals("timestamp")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 102865796:
                            if (nextName8.equals("level")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 954925063:
                            if (nextName8.equals("message")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1227433863:
                            if (nextName8.equals("modules")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1481625679:
                            if (nextName8.equals("exception")) {
                                c6 = 7;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 2141246174:
                            if (nextName8.equals("transaction")) {
                                c6 = '\b';
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                            List list3 = (List) interfaceC7258o1.mo30534c0();
                            if (list3 != null) {
                                c7230k2.f48851w = list3;
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            interfaceC7258o1.beginObject();
                            interfaceC7258o1.nextName();
                            c7230k2.f48847s = new C6819J0(interfaceC7258o1.mo30536f0(iLogger, new C7274D(0)));
                            interfaceC7258o1.endObject();
                            break;
                        case 2:
                            c7230k2.f48846r = interfaceC7258o1.mo30530O();
                            break;
                        case 3:
                            Date mo30543w2 = interfaceC7258o1.mo30543w(iLogger);
                            if (mo30543w2 != null) {
                                c7230k2.f48844p = mo30543w2;
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            c7230k2.f48849u = (EnumC7361t2) interfaceC7258o1.mo30527B(iLogger, new C7167f(i3));
                            break;
                        case 5:
                            c7230k2.f48845q = (C7297p) interfaceC7258o1.mo30527B(iLogger, new C7146a(i2));
                            break;
                        case 6:
                            c7230k2.f48853y = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                            break;
                        case 7:
                            interfaceC7258o1.beginObject();
                            interfaceC7258o1.nextName();
                            c7230k2.f48848t = new C6819J0(interfaceC7258o1.mo30536f0(iLogger, new C7146a(22)));
                            interfaceC7258o1.endObject();
                            break;
                        case '\b':
                            c7230k2.f48850v = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (AbstractC7152a.m31043m(c7230k2, nextName8, interfaceC7258o1, iLogger)) {
                                break;
                            } else {
                                if (concurrentHashMap5 == null) {
                                    concurrentHashMap5 = new ConcurrentHashMap();
                                }
                                interfaceC7258o1.mo30540o(iLogger, concurrentHashMap5, nextName8);
                                break;
                            }
                    }
                }
                c7230k2.f48852x = concurrentHashMap5;
                interfaceC7258o1.endObject();
                return c7230k2;
            case 10:
                return EnumC7356s2.valueOfLabel(interfaceC7258o1.nextString().toLowerCase(Locale.ROOT));
            case 11:
                return EnumC7361t2.valueOf(interfaceC7258o1.nextString().toUpperCase(Locale.ROOT));
            case 12:
                C7384u2 c7384u2 = new C7384u2();
                interfaceC7258o1.beginObject();
                ConcurrentHashMap concurrentHashMap6 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName9 = interfaceC7258o1.nextName();
                    nextName9.getClass();
                    switch (nextName9.hashCode()) {
                        case -1877165340:
                            if (nextName9.equals(C5126m4.i.f35952Y)) {
                                c7 = 0;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -1562235024:
                            if (nextName9.equals("thread_id")) {
                                c7 = 1;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -1147692044:
                            if (nextName9.equals(SafeDKWebAppInterface.f40850j)) {
                                c7 = 2;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -290474766:
                            if (nextName9.equals("class_name")) {
                                c7 = 3;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 3575610:
                            if (nextName9.equals("type")) {
                                c7 = 4;
                                break;
                            }
                            c7 = 65535;
                            break;
                        default:
                            c7 = 65535;
                            break;
                    }
                    switch (c7) {
                        case 0:
                            c7384u2.f49408c = interfaceC7258o1.mo30530O();
                            break;
                        case 1:
                            c7384u2.f49410e = interfaceC7258o1.mo30529N();
                            break;
                        case 2:
                            c7384u2.f49407b = interfaceC7258o1.mo30530O();
                            break;
                        case 3:
                            c7384u2.f49409d = interfaceC7258o1.mo30530O();
                            break;
                        case 4:
                            c7384u2.f49406a = interfaceC7258o1.nextInt();
                            break;
                        default:
                            if (concurrentHashMap6 == null) {
                                concurrentHashMap6 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap6, nextName9);
                            break;
                    }
                }
                c7384u2.f49411f = concurrentHashMap6;
                interfaceC7258o1.endObject();
                return c7384u2;
            case 13:
                interfaceC7258o1.beginObject();
                Double d = null;
                String str7 = null;
                HashMap hashMap4 = null;
                EnumC7421x2 enumC7421x2 = null;
                HashMap hashMap5 = null;
                Integer num5 = null;
                C7226j3 c7226j3 = null;
                C7307w c7307w7 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName10 = interfaceC7258o1.nextName();
                    nextName10.getClass();
                    switch (nextName10.hashCode()) {
                        case -2011840976:
                            if (nextName10.equals("span_id")) {
                                c8 = 0;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case -1615012149:
                            if (nextName10.equals("severity_number")) {
                                c8 = 1;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case 3029410:
                            if (nextName10.equals("body")) {
                                c8 = 2;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case 55126294:
                            if (nextName10.equals("timestamp")) {
                                c8 = 3;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case 102865796:
                            if (nextName10.equals("level")) {
                                c8 = 4;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case 405645655:
                            if (nextName10.equals("attributes")) {
                                c8 = 5;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case 1270300245:
                            if (nextName10.equals("trace_id")) {
                                c8 = 6;
                                break;
                            }
                            c8 = 65535;
                            break;
                        default:
                            c8 = 65535;
                            break;
                    }
                    switch (c8) {
                        case 0:
                            c7226j3 = (C7226j3) interfaceC7258o1.mo30527B(iLogger, new C7167f(23));
                            break;
                        case 1:
                            num5 = interfaceC7258o1.mo30528K();
                            break;
                        case 2:
                            str7 = interfaceC7258o1.mo30530O();
                            break;
                        case 3:
                            d = interfaceC7258o1.mo30542v();
                            break;
                        case 4:
                            enumC7421x2 = (EnumC7421x2) interfaceC7258o1.mo30527B(iLogger, new C7167f(16));
                            break;
                        case 5:
                            hashMap5 = interfaceC7258o1.mo30531P(iLogger, new C7167f(14));
                            break;
                        case 6:
                            c7307w7 = (C7307w) interfaceC7258o1.mo30527B(iLogger, new C7146a(23));
                            break;
                        default:
                            if (hashMap4 == null) {
                                hashMap4 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap4, nextName10);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
                if (c7307w7 == null) {
                    IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"trace_id\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"trace_id\"", illegalStateException2);
                    throw illegalStateException2;
                }
                if (d == null) {
                    IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"timestamp\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"timestamp\"", illegalStateException3);
                    throw illegalStateException3;
                }
                if (str7 == null) {
                    IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"body\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"body\"", illegalStateException4);
                    throw illegalStateException4;
                }
                if (enumC7421x2 == null) {
                    IllegalStateException illegalStateException5 = new IllegalStateException("Missing required field \"level\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"level\"", illegalStateException5);
                    throw illegalStateException5;
                }
                C7409v2 c7409v2 = new C7409v2(c7307w7, d, str7, enumC7421x2);
                c7409v2.f49449g = hashMap5;
                c7409v2.f49448f = num5;
                c7409v2.f49444b = c7226j3;
                c7409v2.f49450h = hashMap4;
                return c7409v2;
            case 14:
                interfaceC7258o1.beginObject();
                Object obj2 = null;
                AbstractMap abstractMap = null;
                String str8 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName11 = interfaceC7258o1.nextName();
                    nextName11.getClass();
                    if (nextName11.equals("type")) {
                        str8 = interfaceC7258o1.mo30530O();
                    } else if (nextName11.equals("value")) {
                        obj2 = interfaceC7258o1.mo30534c0();
                    } else {
                        if (abstractMap == null) {
                            abstractMap = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, abstractMap, nextName11);
                    }
                }
                interfaceC7258o1.endObject();
                if (str8 != null) {
                    C7295n c7295n = new C7295n(str8, obj2);
                    c7295n.f49089d = abstractMap;
                    return c7295n;
                }
                IllegalStateException illegalStateException6 = new IllegalStateException("Missing required field \"type\"");
                iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"type\"", illegalStateException6);
                throw illegalStateException6;
            case 15:
                interfaceC7258o1.beginObject();
                AbstractMap abstractMap2 = null;
                ArrayList arrayList3 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName12 = interfaceC7258o1.nextName();
                    nextName12.getClass();
                    if (nextName12.equals("items")) {
                        arrayList3 = interfaceC7258o1.mo30536f0(iLogger, new C7167f(13));
                    } else {
                        if (abstractMap2 == null) {
                            abstractMap2 = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, abstractMap2, nextName12);
                    }
                }
                interfaceC7258o1.endObject();
                if (arrayList3 != null) {
                    C7417w2 c7417w2 = new C7417w2(arrayList3, 0);
                    c7417w2.f49481c = abstractMap2;
                    return c7417w2;
                }
                IllegalStateException illegalStateException7 = new IllegalStateException("Missing required field \"items\"");
                iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"items\"", illegalStateException7);
                throw illegalStateException7;
            case 16:
                return EnumC7421x2.valueOf(interfaceC7258o1.nextString().toUpperCase(Locale.ROOT));
            case 17:
                interfaceC7258o1.beginObject();
                Double d2 = null;
                String str9 = null;
                HashMap hashMap6 = null;
                String str10 = null;
                Double d3 = null;
                HashMap hashMap7 = null;
                C7226j3 c7226j32 = null;
                String str11 = null;
                C7307w c7307w8 = null;
                while (true) {
                    HashMap hashMap8 = hashMap6;
                    if (interfaceC7258o1.peek() != EnumC7412b.NAME) {
                        interfaceC7258o1.endObject();
                        if (c7307w8 == null) {
                            IllegalStateException illegalStateException8 = new IllegalStateException("Missing required field \"trace_id\"");
                            iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"trace_id\"", illegalStateException8);
                            throw illegalStateException8;
                        }
                        if (d2 == null) {
                            IllegalStateException illegalStateException9 = new IllegalStateException("Missing required field \"timestamp\"");
                            iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"timestamp\"", illegalStateException9);
                            throw illegalStateException9;
                        }
                        if (str9 == null) {
                            IllegalStateException illegalStateException10 = new IllegalStateException("Missing required field \"type\"");
                            iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"type\"", illegalStateException10);
                            throw illegalStateException10;
                        }
                        if (str10 == null) {
                            IllegalStateException illegalStateException11 = new IllegalStateException("Missing required field \"name\"");
                            iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"name\"", illegalStateException11);
                            throw illegalStateException11;
                        }
                        if (d3 == null) {
                            IllegalStateException illegalStateException12 = new IllegalStateException("Missing required field \"value\"");
                            iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"value\"", illegalStateException12);
                            throw illegalStateException12;
                        }
                        C6785A2 c6785a2 = new C6785A2();
                        c6785a2.f47338a = c7307w8;
                        c6785a2.f47340c = d2;
                        c6785a2.f47341d = str10;
                        c6785a2.f47343f = str9;
                        c6785a2.f47344g = d3;
                        c6785a2.f47345h = hashMap7;
                        c6785a2.f47339b = c7226j32;
                        c6785a2.f47342e = str11;
                        c6785a2.f47346i = hashMap8;
                        return c6785a2;
                    }
                    String nextName13 = interfaceC7258o1.nextName();
                    nextName13.getClass();
                    switch (nextName13.hashCode()) {
                        case -2011840976:
                            if (nextName13.equals("span_id")) {
                                c9 = 0;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 3373707:
                            if (nextName13.equals("name")) {
                                c9 = 1;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 3575610:
                            if (nextName13.equals("type")) {
                                c9 = 2;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 3594628:
                            if (nextName13.equals("unit")) {
                                c9 = 3;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 55126294:
                            if (nextName13.equals("timestamp")) {
                                c9 = 4;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 111972721:
                            if (nextName13.equals("value")) {
                                c9 = 5;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 405645655:
                            if (nextName13.equals("attributes")) {
                                c9 = 6;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 1270300245:
                            if (nextName13.equals("trace_id")) {
                                c9 = 7;
                                break;
                            }
                            c9 = 65535;
                            break;
                        default:
                            c9 = 65535;
                            break;
                    }
                    switch (c9) {
                        case 0:
                            c7226j32 = (C7226j3) interfaceC7258o1.mo30527B(iLogger, new C7167f(23));
                            break;
                        case 1:
                            str10 = interfaceC7258o1.mo30530O();
                            break;
                        case 2:
                            str9 = interfaceC7258o1.mo30530O();
                            break;
                        case 3:
                            str11 = interfaceC7258o1.mo30530O();
                            break;
                        case 4:
                            d2 = interfaceC7258o1.mo30542v();
                            break;
                        case 5:
                            d3 = interfaceC7258o1.mo30542v();
                            break;
                        case 6:
                            hashMap7 = interfaceC7258o1.mo30531P(iLogger, new C7167f(14));
                            break;
                        case 7:
                            c7307w8 = (C7307w) interfaceC7258o1.mo30527B(iLogger, new C7146a(23));
                            break;
                        default:
                            HashMap hashMap9 = hashMap8 == null ? new HashMap() : hashMap8;
                            interfaceC7258o1.mo30540o(iLogger, hashMap9, nextName13);
                            hashMap6 = hashMap9;
                            continue;
                    }
                    hashMap6 = hashMap8;
                }
            case 18:
                interfaceC7258o1.beginObject();
                HashMap hashMap10 = null;
                ArrayList arrayList4 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName14 = interfaceC7258o1.nextName();
                    nextName14.getClass();
                    if (nextName14.equals("items")) {
                        arrayList4 = interfaceC7258o1.mo30536f0(iLogger, new C7167f(i2));
                    } else {
                        if (hashMap10 == null) {
                            hashMap10 = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, hashMap10, nextName14);
                    }
                }
                interfaceC7258o1.endObject();
                if (arrayList4 != null) {
                    C6789B2 c6789b2 = new C6789B2(arrayList4);
                    c6789b2.f47351b = hashMap10;
                    return c6789b2;
                }
                IllegalStateException illegalStateException13 = new IllegalStateException("Missing required field \"items\"");
                iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"items\"", illegalStateException13);
                throw illegalStateException13;
            case 19:
                C6872W2 c6872w2 = new C6872W2();
                interfaceC7258o1.beginObject();
                EnumC6868V2 enumC6868V2 = null;
                Date date3 = null;
                HashMap hashMap11 = null;
                C7307w c7307w9 = null;
                Date date4 = null;
                List list4 = null;
                List list5 = null;
                List list6 = null;
                String str12 = null;
                List list7 = null;
                Integer num6 = null;
                while (true) {
                    HashMap hashMap12 = hashMap11;
                    if (interfaceC7258o1.peek() != EnumC7412b.NAME) {
                        interfaceC7258o1.endObject();
                        if (str12 != null) {
                            c6872w2.f47569q = str12;
                        }
                        if (enumC6868V2 != null) {
                            c6872w2.f47570r = enumC6868V2;
                        }
                        if (num6 != null) {
                            c6872w2.f47572t = num6.intValue();
                        }
                        if (date3 != null) {
                            c6872w2.f47573u = date3;
                        }
                        c6872w2.f47571s = c7307w9;
                        c6872w2.f47574v = date4;
                        c6872w2.f47575w = list4;
                        c6872w2.f47576x = list5;
                        c6872w2.f47577y = list6;
                        c6872w2.f47578z = list7;
                        c6872w2.f47567A = hashMap12;
                        return c6872w2;
                    }
                    String nextName15 = interfaceC7258o1.nextName();
                    nextName15.getClass();
                    switch (nextName15.hashCode()) {
                        case -609786052:
                            if (nextName15.equals("segment_names")) {
                                c10 = 0;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -454767501:
                            if (nextName15.equals("replay_id")) {
                                c10 = 1;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -264026847:
                            if (nextName15.equals("replay_start_timestamp")) {
                                c10 = 2;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3575610:
                            if (nextName15.equals("type")) {
                                c10 = 3;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3598564:
                            if (nextName15.equals("urls")) {
                                c10 = 4;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 55126294:
                            if (nextName15.equals("timestamp")) {
                                c10 = 5;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 329864193:
                            if (nextName15.equals("error_ids")) {
                                c10 = 6;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 724602046:
                            if (nextName15.equals("trace_ids")) {
                                c10 = 7;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1055447186:
                            if (nextName15.equals("replay_type")) {
                                c10 = '\b';
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1077649831:
                            if (nextName15.equals("segment_id")) {
                                c10 = '\t';
                                break;
                            }
                            c10 = 65535;
                            break;
                        default:
                            c10 = 65535;
                            break;
                    }
                    switch (c10) {
                        case 0:
                            list7 = (List) interfaceC7258o1.mo30534c0();
                            hashMap11 = hashMap12;
                            break;
                        case 1:
                            c7307w9 = (C7307w) interfaceC7258o1.mo30527B(iLogger, new C7146a(23));
                            hashMap11 = hashMap12;
                            break;
                        case 2:
                            date4 = interfaceC7258o1.mo30543w(iLogger);
                            hashMap11 = hashMap12;
                            break;
                        case 3:
                            str12 = interfaceC7258o1.mo30530O();
                            hashMap11 = hashMap12;
                            break;
                        case 4:
                            list4 = (List) interfaceC7258o1.mo30534c0();
                            hashMap11 = hashMap12;
                            break;
                        case 5:
                            date3 = interfaceC7258o1.mo30543w(iLogger);
                            hashMap11 = hashMap12;
                            break;
                        case 6:
                            list5 = (List) interfaceC7258o1.mo30534c0();
                            hashMap11 = hashMap12;
                            break;
                        case 7:
                            list6 = (List) interfaceC7258o1.mo30534c0();
                            hashMap11 = hashMap12;
                            break;
                        case '\b':
                            enumC6868V2 = (EnumC6868V2) interfaceC7258o1.mo30527B(iLogger, new C7167f(20));
                            hashMap11 = hashMap12;
                            break;
                        case '\t':
                            num6 = interfaceC7258o1.mo30528K();
                            hashMap11 = hashMap12;
                            break;
                        default:
                            if (AbstractC7152a.m31043m(c6872w2, nextName15, interfaceC7258o1, iLogger)) {
                                hashMap11 = hashMap12;
                                break;
                            } else {
                                HashMap hashMap13 = hashMap12 == null ? new HashMap() : hashMap12;
                                interfaceC7258o1.mo30540o(iLogger, hashMap13, nextName15);
                                hashMap11 = hashMap13;
                                break;
                            }
                    }
                }
            case 20:
                return EnumC6868V2.valueOf(interfaceC7258o1.nextString().toUpperCase(Locale.ROOT));
            case 21:
                interfaceC7258o1.beginObject();
                ConcurrentHashMap concurrentHashMap7 = null;
                boolean z = false;
                Integer num7 = null;
                EnumC7166e3 enumC7166e3 = null;
                Date date5 = null;
                Date date6 = null;
                String str13 = null;
                String str14 = null;
                Boolean bool = null;
                Long l = null;
                Double d4 = null;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                String str19 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName16 = interfaceC7258o1.nextName();
                    nextName16.getClass();
                    switch (nextName16.hashCode()) {
                        case -1992012396:
                            if (nextName16.equals("duration")) {
                                c11 = 0;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case -1897185151:
                            if (nextName16.equals(C5126m4.i.f35966g0)) {
                                c11 = 1;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case -1294635157:
                            if (nextName16.equals(BackendInternalErrorDeserializer.ERRORS)) {
                                c11 = 2;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case -892481550:
                            if (nextName16.equals("status")) {
                                c11 = 3;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 99455:
                            if (nextName16.equals("did")) {
                                c11 = 4;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 113759:
                            if (nextName16.equals("seq")) {
                                c11 = 5;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 113870:
                            if (nextName16.equals(C4933c7.f34731s1)) {
                                c11 = 6;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 3237136:
                            if (nextName16.equals("init")) {
                                c11 = 7;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 55126294:
                            if (nextName16.equals("timestamp")) {
                                c11 = '\b';
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 93152418:
                            if (nextName16.equals("attrs")) {
                                c11 = '\t';
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 213717026:
                            if (nextName16.equals("abnormal_mechanism")) {
                                c11 = '\n';
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 1680630649:
                            if (nextName16.equals("non_terminating_unhandled_error")) {
                                c11 = 11;
                                break;
                            }
                            c11 = 65535;
                            break;
                        default:
                            c11 = 65535;
                            break;
                    }
                    switch (c11) {
                        case 0:
                            d4 = interfaceC7258o1.mo30542v();
                            break;
                        case 1:
                            date5 = interfaceC7258o1.mo30543w(iLogger);
                            break;
                        case 2:
                            num7 = interfaceC7258o1.mo30528K();
                            break;
                        case 3:
                            String m31306b = AbstractC7401q.m31306b(interfaceC7258o1.mo30530O());
                            if (m31306b != null) {
                                enumC7166e3 = EnumC7166e3.valueOf(m31306b);
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            str13 = interfaceC7258o1.mo30530O();
                            break;
                        case 5:
                            l = interfaceC7258o1.mo30529N();
                            break;
                        case 6:
                            String mo30530O30 = interfaceC7258o1.mo30530O();
                            if (mo30530O30 == null || (mo30530O30.length() != 36 && mo30530O30.length() != 32)) {
                                iLogger.mo30505i(EnumC7361t2.ERROR, "%s sid is not valid.", mo30530O30);
                                break;
                            } else {
                                str14 = mo30530O30;
                                break;
                            }
                            break;
                        case 7:
                            bool = interfaceC7258o1.mo30544y();
                            break;
                        case '\b':
                            date6 = interfaceC7258o1.mo30543w(iLogger);
                            break;
                        case '\t':
                            interfaceC7258o1.beginObject();
                            while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                                String nextName17 = interfaceC7258o1.nextName();
                                nextName17.getClass();
                                switch (nextName17.hashCode()) {
                                    case -85904877:
                                        if (nextName17.equals("environment")) {
                                            c12 = 0;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1090594823:
                                        if (nextName17.equals("release")) {
                                            c12 = 1;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1480014044:
                                        if (nextName17.equals("ip_address")) {
                                            c12 = 2;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    case 1917799825:
                                        if (nextName17.equals("user_agent")) {
                                            c12 = 3;
                                            break;
                                        }
                                        c12 = 65535;
                                        break;
                                    default:
                                        c12 = 65535;
                                        break;
                                }
                                switch (c12) {
                                    case 0:
                                        str17 = interfaceC7258o1.mo30530O();
                                        break;
                                    case 1:
                                        str18 = interfaceC7258o1.mo30530O();
                                        break;
                                    case 2:
                                        str15 = interfaceC7258o1.mo30530O();
                                        break;
                                    case 3:
                                        str16 = interfaceC7258o1.mo30530O();
                                        break;
                                    default:
                                        interfaceC7258o1.skipValue();
                                        break;
                                }
                            }
                            interfaceC7258o1.endObject();
                            break;
                        case '\n':
                            str19 = interfaceC7258o1.mo30530O();
                            break;
                        case 11:
                            Boolean mo30544y2 = interfaceC7258o1.mo30544y();
                            if (mo30544y2 == null || !mo30544y2.booleanValue()) {
                                z = false;
                                break;
                            } else {
                                z = true;
                                break;
                            }
                            break;
                        default:
                            if (concurrentHashMap7 == null) {
                                concurrentHashMap7 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap7, nextName16);
                            break;
                    }
                }
                if (enumC7166e3 == null) {
                    throw m31102e("status", iLogger);
                }
                if (date5 == null) {
                    throw m31102e(C5126m4.i.f35966g0, iLogger);
                }
                if (num7 == null) {
                    throw m31102e(BackendInternalErrorDeserializer.ERRORS, iLogger);
                }
                if (str18 == null) {
                    throw m31102e("release", iLogger);
                }
                C7171f3 c7171f3 = new C7171f3(enumC7166e3, date5, date6, num7.intValue(), str13, str14, bool, l, d4, str15, str16, str17, str18, str19);
                c7171f3.f48713o = z;
                c7171f3.f48715q = concurrentHashMap7;
                interfaceC7258o1.endObject();
                return c7171f3;
            case 22:
                return m31101d(interfaceC7258o1, iLogger);
            case 23:
                return new C7226j3(interfaceC7258o1.nextString());
            case 24:
                return EnumC7236l3.valueOf(interfaceC7258o1.nextString().toUpperCase(Locale.ROOT));
            case 25:
                interfaceC7258o1.beginObject();
                String str20 = null;
                String str21 = null;
                ConcurrentHashMap concurrentHashMap8 = null;
                C7307w c7307w10 = null;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                C7307w c7307w11 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName18 = interfaceC7258o1.nextName();
                    nextName18.getClass();
                    switch (nextName18.hashCode()) {
                        case -454767501:
                            if (nextName18.equals("replay_id")) {
                                c13 = 0;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case -147132913:
                            if (nextName18.equals("user_id")) {
                                c13 = 1;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case -85904877:
                            if (nextName18.equals("environment")) {
                                c13 = 2;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 153192858:
                            if (nextName18.equals("sample_rand")) {
                                c13 = 3;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 153193045:
                            if (nextName18.equals("sample_rate")) {
                                c13 = 4;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 1090594823:
                            if (nextName18.equals("release")) {
                                c13 = 5;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 1270300245:
                            if (nextName18.equals("trace_id")) {
                                c13 = 6;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 1864843258:
                            if (nextName18.equals("sampled")) {
                                c13 = 7;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 1904812937:
                            if (nextName18.equals("public_key")) {
                                c13 = '\b';
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 2141246174:
                            if (nextName18.equals("transaction")) {
                                c13 = '\t';
                                break;
                            }
                            c13 = 65535;
                            break;
                        default:
                            c13 = 65535;
                            break;
                    }
                    switch (c13) {
                        case 0:
                            c7307w11 = new C7307w(interfaceC7258o1.nextString());
                            break;
                        case 1:
                            str22 = interfaceC7258o1.mo30530O();
                            break;
                        case 2:
                            str20 = interfaceC7258o1.mo30530O();
                            break;
                        case 3:
                            str25 = interfaceC7258o1.mo30530O();
                            break;
                        case 4:
                            str21 = interfaceC7258o1.mo30530O();
                            break;
                        case 5:
                            str26 = interfaceC7258o1.mo30530O();
                            break;
                        case 6:
                            c7307w10 = new C7307w(interfaceC7258o1.nextString());
                            break;
                        case 7:
                            str24 = interfaceC7258o1.mo30530O();
                            break;
                        case '\b':
                            str27 = interfaceC7258o1.nextString();
                            break;
                        case '\t':
                            str23 = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (concurrentHashMap8 == null) {
                                concurrentHashMap8 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap8, nextName18);
                            break;
                    }
                }
                if (c7307w10 == null) {
                    throw m31103f("trace_id", iLogger);
                }
                if (str27 == null) {
                    throw m31103f("public_key", iLogger);
                }
                ConcurrentHashMap concurrentHashMap9 = concurrentHashMap8;
                C7254n3 c7254n32 = new C7254n3(c7307w10, str27, str26, str20, str22, str23, str21, str24, c7307w11, str25);
                c7254n32.f48896k = concurrentHashMap9;
                interfaceC7258o1.endObject();
                return c7254n32;
            default:
                interfaceC7258o1.beginObject();
                C7307w c7307w12 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                HashMap hashMap14 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName19 = interfaceC7258o1.nextName();
                    nextName19.getClass();
                    switch (nextName19.hashCode()) {
                        case -602415628:
                            if (nextName19.equals("comments")) {
                                c14 = 0;
                                break;
                            }
                            c14 = 65535;
                            break;
                        case 3373707:
                            if (nextName19.equals("name")) {
                                c14 = 1;
                                break;
                            }
                            c14 = 65535;
                            break;
                        case 96619420:
                            if (nextName19.equals(Scopes.EMAIL)) {
                                c14 = 2;
                                break;
                            }
                            c14 = 65535;
                            break;
                        case 278118624:
                            if (nextName19.equals("event_id")) {
                                c14 = 3;
                                break;
                            }
                            c14 = 65535;
                            break;
                        default:
                            c14 = 65535;
                            break;
                    }
                    switch (c14) {
                        case 0:
                            str30 = interfaceC7258o1.mo30530O();
                            break;
                        case 1:
                            str28 = interfaceC7258o1.mo30530O();
                            break;
                        case 2:
                            str29 = interfaceC7258o1.mo30530O();
                            break;
                        case 3:
                            c7307w12 = new C7307w(interfaceC7258o1.nextString());
                            break;
                        default:
                            if (hashMap14 == null) {
                                hashMap14 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap14, nextName19);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
                if (c7307w12 != null) {
                    C7357s3 c7357s3 = new C7357s3(c7307w12, str28, str29, str30);
                    c7357s3.f49334e = hashMap14;
                    return c7357s3;
                }
                IllegalStateException illegalStateException14 = new IllegalStateException("Missing required field \"event_id\"");
                iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"event_id\"", illegalStateException14);
                throw illegalStateException14;
        }
    }
}
