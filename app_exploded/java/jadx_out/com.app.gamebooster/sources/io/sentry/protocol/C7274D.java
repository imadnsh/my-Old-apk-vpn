package io.sentry.protocol;

import com.applovin.sdk.AppLovinEventParameters;
import com.google.android.gms.common.Scopes;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.C7167f;
import io.sentry.C7417w2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7258o1;
import io.sentry.InterfaceC7427z0;
import io.sentry.clientreport.C7146a;
import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.profiling.C7298a;
import io.sentry.protocol.profiling.C7299b;
import io.sentry.protocol.profiling.C7300c;
import io.sentry.rrweb.C7340a;
import io.sentry.rrweb.C7346g;
import io.sentry.rrweb.C7347h;
import io.sentry.rrweb.C7348i;
import io.sentry.rrweb.C7349j;
import io.sentry.rrweb.C7351l;
import io.sentry.rrweb.C7352m;
import io.sentry.rrweb.EnumC7342c;
import io.sentry.rrweb.EnumC7343d;
import io.sentry.rrweb.EnumC7345f;
import io.sentry.util.AbstractC7386b;
import io.sentry.vendor.gson.stream.EnumC7412b;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.D */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7274D implements InterfaceC7427z0 {

    /* renamed from: a */
    public final /* synthetic */ int f48947a;

    public /* synthetic */ C7274D(int i) {
        this.f48947a = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public static C7279I m31210b(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        char c;
        boolean z;
        interfaceC7258o1.beginObject();
        C7279I c7279i = new C7279I();
        ConcurrentHashMap concurrentHashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            String nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case -265713450:
                    if (nextName.equals(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3355:
                    if (nextName.equals("id")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 102225:
                    if (nextName.equals("geo")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3076010:
                    if (nextName.equals("data")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3373707:
                    if (nextName.equals("name")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 96619420:
                    if (nextName.equals(Scopes.EMAIL)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1480014044:
                    if (nextName.equals("ip_address")) {
                        c = 6;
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
                    c7279i.f48970c = interfaceC7258o1.mo30530O();
                    break;
                case 1:
                    c7279i.f48969b = interfaceC7258o1.mo30530O();
                    break;
                case 2:
                    interfaceC7258o1.beginObject();
                    C7293l c7293l = new C7293l();
                    ConcurrentHashMap concurrentHashMap2 = null;
                    while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                        String nextName2 = interfaceC7258o1.nextName();
                        nextName2.getClass();
                        switch (nextName2.hashCode()) {
                            case -934795532:
                                if (nextName2.equals("region")) {
                                    z = false;
                                    break;
                                }
                                z = -1;
                                break;
                            case 3053931:
                                if (nextName2.equals("city")) {
                                    z = true;
                                    break;
                                }
                                z = -1;
                                break;
                            case 1481071862:
                                if (nextName2.equals("country_code")) {
                                    z = 2;
                                    break;
                                }
                                z = -1;
                                break;
                            default:
                                z = -1;
                                break;
                        }
                        switch (z) {
                            case false:
                                c7293l.f49074c = interfaceC7258o1.mo30530O();
                                break;
                            case true:
                                c7293l.f49072a = interfaceC7258o1.mo30530O();
                                break;
                            case true:
                                c7293l.f49073b = interfaceC7258o1.mo30530O();
                                break;
                            default:
                                if (concurrentHashMap2 == null) {
                                    concurrentHashMap2 = new ConcurrentHashMap();
                                }
                                interfaceC7258o1.mo30540o(iLogger, concurrentHashMap2, nextName2);
                                break;
                        }
                    }
                    c7293l.f49075d = concurrentHashMap2;
                    interfaceC7258o1.endObject();
                    c7279i.f48973f = c7293l;
                    break;
                case 3:
                    c7279i.f48974g = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                    break;
                case 4:
                    c7279i.f48972e = interfaceC7258o1.mo30530O();
                    break;
                case 5:
                    c7279i.f48968a = interfaceC7258o1.mo30530O();
                    break;
                case 6:
                    c7279i.f48971d = interfaceC7258o1.mo30530O();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName);
                    break;
            }
        }
        c7279i.f48975h = concurrentHashMap;
        interfaceC7258o1.endObject();
        return c7279i;
    }

    /* renamed from: c */
    public static C7340a m31211c(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C7340a c7340a = new C7340a();
        HashMap hashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            String nextName2 = interfaceC7258o1.nextName();
            nextName2.getClass();
            if (nextName2.equals("data")) {
                interfaceC7258o1.beginObject();
                ConcurrentHashMap concurrentHashMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName3 = interfaceC7258o1.nextName();
                    nextName3.getClass();
                    if (nextName3.equals(HandleInvocationsFromAdViewer.KEY_PAYLOAD)) {
                        interfaceC7258o1.beginObject();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                            nextName = interfaceC7258o1.nextName();
                            nextName.getClass();
                            switch (nextName) {
                                case "data":
                                    ConcurrentHashMap m31276q = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                                    if (m31276q == null) {
                                        break;
                                    } else {
                                        c7340a.f49270i = m31276q;
                                        break;
                                    }
                                case "type":
                                    c7340a.f49266e = interfaceC7258o1.mo30530O();
                                    break;
                                case "category":
                                    c7340a.f49267f = interfaceC7258o1.mo30530O();
                                    break;
                                case "timestamp":
                                    c7340a.f49265d = interfaceC7258o1.nextDouble();
                                    break;
                                case "level":
                                    try {
                                        c7340a.f49269h = EnumC7361t2.valueOf(interfaceC7258o1.nextString().toUpperCase(Locale.ROOT));
                                        break;
                                    } catch (Exception e) {
                                        iLogger.mo30503d(EnumC7361t2.DEBUG, e, "Error when deserializing SentryLevel", new Object[0]);
                                        break;
                                    }
                                case "message":
                                    c7340a.f49268g = interfaceC7258o1.mo30530O();
                                    break;
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap2, nextName);
                                    break;
                            }
                        }
                        c7340a.f49272k = concurrentHashMap2;
                        interfaceC7258o1.endObject();
                    } else if (nextName3.equals("tag")) {
                        String mo30530O = interfaceC7258o1.mo30530O();
                        if (mo30530O == null) {
                            mo30530O = "";
                        }
                        c7340a.f49264c = mo30530O;
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName3);
                    }
                }
                c7340a.f49273l = concurrentHashMap;
                interfaceC7258o1.endObject();
            } else if (nextName2.equals("type")) {
                EnumC7342c enumC7342c = (EnumC7342c) interfaceC7258o1.mo30527B(iLogger, new C7274D(10));
                AbstractC7386b.m31279t(enumC7342c, "");
                c7340a.f49274a = enumC7342c;
            } else if (nextName2.equals("timestamp")) {
                c7340a.f49275b = interfaceC7258o1.nextLong();
            } else {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                interfaceC7258o1.mo30540o(iLogger, hashMap, nextName2);
            }
        }
        c7340a.f49271j = hashMap;
        interfaceC7258o1.endObject();
        return c7340a;
    }

    /* renamed from: d */
    public static C7346g m31212d(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C7346g c7346g = new C7346g();
        HashMap hashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            String nextName2 = interfaceC7258o1.nextName();
            nextName2.getClass();
            if (nextName2.equals("data")) {
                interfaceC7258o1.beginObject();
                HashMap hashMap2 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    nextName = interfaceC7258o1.nextName();
                    nextName.getClass();
                    switch (nextName) {
                        case "x":
                            c7346g.f49279f = interfaceC7258o1.nextFloat();
                            break;
                        case "y":
                            c7346g.f49280g = interfaceC7258o1.nextFloat();
                            break;
                        case "id":
                            c7346g.f49278e = interfaceC7258o1.nextInt();
                            break;
                        case "type":
                            c7346g.f49277d = (EnumC7345f) interfaceC7258o1.mo30527B(iLogger, new C7274D(13));
                            break;
                        case "pointerType":
                            c7346g.f49281h = interfaceC7258o1.nextInt();
                            break;
                        case "pointerId":
                            c7346g.f49282i = interfaceC7258o1.nextInt();
                            break;
                        default:
                            if (!nextName.equals("source")) {
                                if (hashMap2 == null) {
                                    hashMap2 = new HashMap();
                                }
                                interfaceC7258o1.mo30540o(iLogger, hashMap2, nextName);
                                break;
                            } else {
                                EnumC7343d enumC7343d = (EnumC7343d) interfaceC7258o1.mo30527B(iLogger, new C7274D(11));
                                AbstractC7386b.m31279t(enumC7343d, "");
                                c7346g.f49276c = enumC7343d;
                                break;
                            }
                    }
                }
                c7346g.f49284k = hashMap2;
                interfaceC7258o1.endObject();
            } else if (nextName2.equals("type")) {
                EnumC7342c enumC7342c = (EnumC7342c) interfaceC7258o1.mo30527B(iLogger, new C7274D(10));
                AbstractC7386b.m31279t(enumC7342c, "");
                c7346g.f49274a = enumC7342c;
            } else if (nextName2.equals("timestamp")) {
                c7346g.f49275b = interfaceC7258o1.nextLong();
            } else {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                interfaceC7258o1.mo30540o(iLogger, hashMap, nextName2);
            }
        }
        c7346g.f49283j = hashMap;
        interfaceC7258o1.endObject();
        return c7346g;
    }

    /* renamed from: e */
    public static C7348i m31213e(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        interfaceC7258o1.beginObject();
        C7348i c7348i = new C7348i();
        HashMap hashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            String nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            if (nextName.equals("data")) {
                interfaceC7258o1.beginObject();
                HashMap hashMap2 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName2 = interfaceC7258o1.nextName();
                    nextName2.getClass();
                    if (nextName2.equals("pointerId")) {
                        c7348i.f49290d = interfaceC7258o1.nextInt();
                    } else if (nextName2.equals("positions")) {
                        c7348i.f49291e = interfaceC7258o1.mo30536f0(iLogger, new C7274D(15));
                    } else if (nextName2.equals("source")) {
                        EnumC7343d enumC7343d = (EnumC7343d) interfaceC7258o1.mo30527B(iLogger, new C7274D(11));
                        AbstractC7386b.m31279t(enumC7343d, "");
                        c7348i.f49276c = enumC7343d;
                    } else {
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, hashMap2, nextName2);
                    }
                }
                c7348i.f49293g = hashMap2;
                interfaceC7258o1.endObject();
            } else if (nextName.equals("type")) {
                EnumC7342c enumC7342c = (EnumC7342c) interfaceC7258o1.mo30527B(iLogger, new C7274D(10));
                AbstractC7386b.m31279t(enumC7342c, "");
                c7348i.f49274a = enumC7342c;
            } else if (nextName.equals("timestamp")) {
                c7348i.f49275b = interfaceC7258o1.nextLong();
            } else {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                interfaceC7258o1.mo30540o(iLogger, hashMap, nextName);
            }
        }
        c7348i.f49292f = hashMap;
        interfaceC7258o1.endObject();
        return c7348i;
    }

    /* renamed from: f */
    public static C7349j m31214f(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C7349j c7349j = new C7349j();
        HashMap hashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            String nextName2 = interfaceC7258o1.nextName();
            nextName2.getClass();
            if (nextName2.equals("data")) {
                interfaceC7258o1.beginObject();
                AbstractMap abstractMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    nextName = interfaceC7258o1.nextName();
                    nextName.getClass();
                    switch (nextName) {
                        case "height":
                            Integer mo30528K = interfaceC7258o1.mo30528K();
                            c7349j.f49295d = mo30528K != null ? mo30528K.intValue() : 0;
                            break;
                        case "href":
                            String mo30530O = interfaceC7258o1.mo30530O();
                            if (mo30530O == null) {
                                mo30530O = "";
                            }
                            c7349j.f49294c = mo30530O;
                            break;
                        case "width":
                            Integer mo30528K2 = interfaceC7258o1.mo30528K();
                            c7349j.f49296e = mo30528K2 != null ? mo30528K2.intValue() : 0;
                            break;
                        default:
                            if (abstractMap == null) {
                                abstractMap = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, abstractMap, nextName);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
            } else if (nextName2.equals("type")) {
                EnumC7342c enumC7342c = (EnumC7342c) interfaceC7258o1.mo30527B(iLogger, new C7274D(10));
                AbstractC7386b.m31279t(enumC7342c, "");
                c7349j.f49274a = enumC7342c;
            } else if (nextName2.equals("timestamp")) {
                c7349j.f49275b = interfaceC7258o1.nextLong();
            } else {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                interfaceC7258o1.mo30540o(iLogger, hashMap, nextName2);
            }
        }
        c7349j.f49297f = hashMap;
        interfaceC7258o1.endObject();
        return c7349j;
    }

    /* renamed from: g */
    public static C7351l m31215g(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C7351l c7351l = new C7351l();
        HashMap hashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            String nextName2 = interfaceC7258o1.nextName();
            nextName2.getClass();
            if (nextName2.equals("data")) {
                interfaceC7258o1.beginObject();
                ConcurrentHashMap concurrentHashMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName3 = interfaceC7258o1.nextName();
                    nextName3.getClass();
                    if (nextName3.equals(HandleInvocationsFromAdViewer.KEY_PAYLOAD)) {
                        interfaceC7258o1.beginObject();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                            nextName = interfaceC7258o1.nextName();
                            nextName.getClass();
                            switch (nextName) {
                                case "description":
                                    c7351l.f49302e = interfaceC7258o1.mo30530O();
                                    break;
                                case "endTimestamp":
                                    c7351l.f49304g = interfaceC7258o1.nextDouble();
                                    break;
                                case "startTimestamp":
                                    c7351l.f49303f = interfaceC7258o1.nextDouble();
                                    break;
                                case "op":
                                    c7351l.f49301d = interfaceC7258o1.mo30530O();
                                    break;
                                case "data":
                                    ConcurrentHashMap m31276q = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                                    if (m31276q == null) {
                                        break;
                                    } else {
                                        c7351l.f49305h = m31276q;
                                        break;
                                    }
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap2, nextName);
                                    break;
                            }
                        }
                        c7351l.f49307j = concurrentHashMap2;
                        interfaceC7258o1.endObject();
                    } else if (nextName3.equals("tag")) {
                        String mo30530O = interfaceC7258o1.mo30530O();
                        if (mo30530O == null) {
                            mo30530O = "";
                        }
                        c7351l.f49300c = mo30530O;
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName3);
                    }
                }
                c7351l.f49308k = concurrentHashMap;
                interfaceC7258o1.endObject();
            } else if (nextName2.equals("type")) {
                EnumC7342c enumC7342c = (EnumC7342c) interfaceC7258o1.mo30527B(iLogger, new C7274D(10));
                AbstractC7386b.m31279t(enumC7342c, "");
                c7351l.f49274a = enumC7342c;
            } else if (nextName2.equals("timestamp")) {
                c7351l.f49275b = interfaceC7258o1.nextLong();
            } else {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                interfaceC7258o1.mo30540o(iLogger, hashMap, nextName2);
            }
        }
        c7351l.f49306i = hashMap;
        interfaceC7258o1.endObject();
        return c7351l;
    }

    /* renamed from: h */
    public static C7352m m31216h(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C7352m c7352m = new C7352m();
        HashMap hashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            String nextName2 = interfaceC7258o1.nextName();
            nextName2.getClass();
            int i = 10;
            if (nextName2.equals("data")) {
                interfaceC7258o1.beginObject();
                ConcurrentHashMap concurrentHashMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName3 = interfaceC7258o1.nextName();
                    nextName3.getClass();
                    if (nextName3.equals(HandleInvocationsFromAdViewer.KEY_PAYLOAD)) {
                        interfaceC7258o1.beginObject();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                            nextName = interfaceC7258o1.nextName();
                            nextName.getClass();
                            switch (nextName) {
                                case "duration":
                                    c7352m.f49312f = interfaceC7258o1.nextLong();
                                    break;
                                case "segmentId":
                                    c7352m.f49310d = interfaceC7258o1.nextInt();
                                    break;
                                case "height":
                                    Integer mo30528K = interfaceC7258o1.mo30528K();
                                    c7352m.f49315i = mo30528K != null ? mo30528K.intValue() : 0;
                                    break;
                                case "container":
                                    String mo30530O = interfaceC7258o1.mo30530O();
                                    if (mo30530O == null) {
                                        mo30530O = "";
                                    }
                                    c7352m.f49314h = mo30530O;
                                    break;
                                case "frameCount":
                                    Integer mo30528K2 = interfaceC7258o1.mo30528K();
                                    c7352m.f49317k = mo30528K2 != null ? mo30528K2.intValue() : 0;
                                    break;
                                case "top":
                                    Integer mo30528K3 = interfaceC7258o1.mo30528K();
                                    c7352m.f49321o = mo30528K3 != null ? mo30528K3.intValue() : 0;
                                    break;
                                case "left":
                                    Integer mo30528K4 = interfaceC7258o1.mo30528K();
                                    c7352m.f49320n = mo30528K4 != null ? mo30528K4.intValue() : 0;
                                    break;
                                case "size":
                                    Long mo30529N = interfaceC7258o1.mo30529N();
                                    c7352m.f49311e = mo30529N == null ? 0L : mo30529N.longValue();
                                    break;
                                case "width":
                                    Integer mo30528K5 = interfaceC7258o1.mo30528K();
                                    c7352m.f49316j = mo30528K5 != null ? mo30528K5.intValue() : 0;
                                    break;
                                case "frameRate":
                                    Integer mo30528K6 = interfaceC7258o1.mo30528K();
                                    c7352m.f49319m = mo30528K6 != null ? mo30528K6.intValue() : 0;
                                    break;
                                case "encoding":
                                    String mo30530O2 = interfaceC7258o1.mo30530O();
                                    if (mo30530O2 == null) {
                                        mo30530O2 = "";
                                    }
                                    c7352m.f49313g = mo30530O2;
                                    break;
                                case "frameRateType":
                                    String mo30530O3 = interfaceC7258o1.mo30530O();
                                    if (mo30530O3 == null) {
                                        mo30530O3 = "";
                                    }
                                    c7352m.f49318l = mo30530O3;
                                    break;
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap2, nextName);
                                    break;
                            }
                        }
                        c7352m.f49323q = concurrentHashMap2;
                        interfaceC7258o1.endObject();
                    } else if (nextName3.equals("tag")) {
                        String mo30530O4 = interfaceC7258o1.mo30530O();
                        if (mo30530O4 == null) {
                            mo30530O4 = "";
                        }
                        c7352m.f49309c = mo30530O4;
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName3);
                    }
                }
                c7352m.f49324r = concurrentHashMap;
                interfaceC7258o1.endObject();
            } else if (nextName2.equals("type")) {
                EnumC7342c enumC7342c = (EnumC7342c) interfaceC7258o1.mo30527B(iLogger, new C7274D(i));
                AbstractC7386b.m31279t(enumC7342c, "");
                c7352m.f49274a = enumC7342c;
            } else if (nextName2.equals("timestamp")) {
                c7352m.f49275b = interfaceC7258o1.nextLong();
            } else {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                interfaceC7258o1.mo30540o(iLogger, hashMap, nextName2);
            }
        }
        c7352m.f49322p = hashMap;
        interfaceC7258o1.endObject();
        return c7352m;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // io.sentry.InterfaceC7427z0
    /* renamed from: a */
    public final Object mo31009a(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        char c;
        char c2;
        char c3;
        boolean z;
        boolean z2;
        boolean z3;
        int i = 7;
        int i2 = 8;
        int i3 = 6;
        switch (this.f48947a) {
            case 0:
                C7275E c7275e = new C7275E();
                interfaceC7258o1.beginObject();
                ConcurrentHashMap concurrentHashMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName = interfaceC7258o1.nextName();
                    nextName.getClass();
                    switch (nextName.hashCode()) {
                        case -1339353468:
                            if (nextName.equals("daemon")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1165461084:
                            if (nextName.equals(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY)) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -502917346:
                            if (nextName.equals("held_locks")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3355:
                            if (nextName.equals("id")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3343801:
                            if (nextName.equals(C5126m4.i.f35958c0)) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3373707:
                            if (nextName.equals("name")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case 109757585:
                            if (nextName.equals("state")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1025385094:
                            if (nextName.equals("crashed")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1126940025:
                            if (nextName.equals("current")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case 2055832509:
                            if (nextName.equals("stacktrace")) {
                                c = '\t';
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
                            c7275e.f48954g = interfaceC7258o1.mo30544y();
                            break;
                        case 1:
                            c7275e.f48949b = interfaceC7258o1.mo30528K();
                            break;
                        case 2:
                            HashMap mo30531P = interfaceC7258o1.mo30531P(iLogger, new C7167f(12));
                            if (mo30531P == null) {
                                break;
                            } else {
                                c7275e.f48957j = new HashMap(mo30531P);
                                break;
                            }
                        case 3:
                            c7275e.f48948a = interfaceC7258o1.mo30529N();
                            break;
                        case 4:
                            c7275e.f48955h = interfaceC7258o1.mo30544y();
                            break;
                        case 5:
                            c7275e.f48950c = interfaceC7258o1.mo30530O();
                            break;
                        case 6:
                            c7275e.f48951d = interfaceC7258o1.mo30530O();
                            break;
                        case 7:
                            c7275e.f48952e = interfaceC7258o1.mo30544y();
                            break;
                        case '\b':
                            c7275e.f48953f = interfaceC7258o1.mo30544y();
                            break;
                        case '\t':
                            c7275e.f48956i = (C7273C) interfaceC7258o1.mo30527B(iLogger, new C7146a(28));
                            break;
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName);
                            break;
                    }
                }
                c7275e.f48958k = concurrentHashMap;
                interfaceC7258o1.endObject();
                return c7275e;
            case 1:
                interfaceC7258o1.beginObject();
                C7276F c7276f = new C7276F(new ArrayList(), new HashMap(), new C7417w2(EnumC7278H.CUSTOM.apiName(), 1));
                ConcurrentHashMap concurrentHashMap2 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName2 = interfaceC7258o1.nextName();
                    nextName2.getClass();
                    switch (nextName2.hashCode()) {
                        case -1526966919:
                            if (nextName2.equals("start_timestamp")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -362243017:
                            if (nextName2.equals("measurements")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3575610:
                            if (nextName2.equals("type")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 55126294:
                            if (nextName2.equals("timestamp")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 109638249:
                            if (nextName2.equals("spans")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 508716399:
                            if (nextName2.equals("transaction_info")) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 2141246174:
                            if (nextName2.equals("transaction")) {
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
                            try {
                                Double mo30542v = interfaceC7258o1.mo30542v();
                                if (mo30542v == null) {
                                    break;
                                } else {
                                    c7276f.f48960q = mo30542v;
                                    break;
                                }
                            } catch (NumberFormatException unused) {
                                if (interfaceC7258o1.mo30543w(iLogger) == null) {
                                    break;
                                } else {
                                    c7276f.f48960q = Double.valueOf(r8.getTime() / 1000.0d);
                                    break;
                                }
                            }
                        case 1:
                            HashMap mo30531P2 = interfaceC7258o1.mo30531P(iLogger, new C7146a(15));
                            if (mo30531P2 == null) {
                                break;
                            } else {
                                c7276f.f48963t.putAll(mo30531P2);
                                break;
                            }
                        case 2:
                            interfaceC7258o1.nextString();
                            break;
                        case 3:
                            try {
                                Double mo30542v2 = interfaceC7258o1.mo30542v();
                                if (mo30542v2 == null) {
                                    break;
                                } else {
                                    c7276f.f48961r = mo30542v2;
                                    break;
                                }
                            } catch (NumberFormatException unused2) {
                                if (interfaceC7258o1.mo30543w(iLogger) == null) {
                                    break;
                                } else {
                                    c7276f.f48961r = Double.valueOf(r8.getTime() / 1000.0d);
                                    break;
                                }
                            }
                        case 4:
                            ArrayList mo30536f0 = interfaceC7258o1.mo30536f0(iLogger, new C7146a(26));
                            if (mo30536f0 == null) {
                                break;
                            } else {
                                c7276f.f48962s.addAll(mo30536f0);
                                break;
                            }
                        case 5:
                            interfaceC7258o1.beginObject();
                            String str = null;
                            AbstractMap abstractMap = null;
                            while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                                String nextName3 = interfaceC7258o1.nextName();
                                nextName3.getClass();
                                if (nextName3.equals("source")) {
                                    str = interfaceC7258o1.mo30530O();
                                } else {
                                    if (abstractMap == null) {
                                        abstractMap = new ConcurrentHashMap();
                                    }
                                    interfaceC7258o1.mo30540o(iLogger, abstractMap, nextName3);
                                }
                            }
                            C7417w2 c7417w2 = new C7417w2(str, 1);
                            c7417w2.f49481c = abstractMap;
                            interfaceC7258o1.endObject();
                            c7276f.f48964u = c7417w2;
                            break;
                        case 6:
                            c7276f.f48959p = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (!AbstractC7152a.m31043m(c7276f, nextName2, interfaceC7258o1, iLogger)) {
                                if (concurrentHashMap2 == null) {
                                    concurrentHashMap2 = new ConcurrentHashMap();
                                }
                                interfaceC7258o1.mo30540o(iLogger, concurrentHashMap2, nextName2);
                                break;
                            } else {
                                break;
                            }
                    }
                }
                c7276f.f48965v = concurrentHashMap2;
                interfaceC7258o1.endObject();
                return c7276f;
            case 2:
                return m31210b(interfaceC7258o1, iLogger);
            case 3:
                interfaceC7258o1.beginObject();
                String str2 = null;
                ArrayList arrayList = null;
                HashMap hashMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName4 = interfaceC7258o1.nextName();
                    nextName4.getClass();
                    if (nextName4.equals("rendering_system")) {
                        str2 = interfaceC7258o1.mo30530O();
                    } else if (nextName4.equals("windows")) {
                        arrayList = interfaceC7258o1.mo30536f0(iLogger, new C7274D(4));
                    } else {
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, hashMap, nextName4);
                    }
                }
                interfaceC7258o1.endObject();
                C7280J c7280j = new C7280J(str2, arrayList);
                c7280j.f48978c = hashMap;
                return c7280j;
            case 4:
                C7281K c7281k = new C7281K();
                interfaceC7258o1.beginObject();
                HashMap hashMap2 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName5 = interfaceC7258o1.nextName();
                    nextName5.getClass();
                    switch (nextName5.hashCode()) {
                        case -1784982718:
                            if (nextName5.equals("rendering_system")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1618432855:
                            if (nextName5.equals("identifier")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1221029593:
                            if (nextName5.equals("height")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 120:
                            if (nextName5.equals("x")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case TPAT_ERROR_VALUE:
                            if (nextName5.equals("y")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 114586:
                            if (nextName5.equals("tag")) {
                                c3 = 5;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3575610:
                            if (nextName5.equals("type")) {
                                c3 = 6;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 92909918:
                            if (nextName5.equals("alpha")) {
                                c3 = 7;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 113126854:
                            if (nextName5.equals("width")) {
                                c3 = '\b';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1659526655:
                            if (nextName5.equals("children")) {
                                c3 = '\t';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1941332754:
                            if (nextName5.equals("visibility")) {
                                c3 = '\n';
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
                            c7281k.f48979a = interfaceC7258o1.mo30530O();
                            break;
                        case 1:
                            c7281k.f48981c = interfaceC7258o1.mo30530O();
                            break;
                        case 2:
                            c7281k.f48984f = interfaceC7258o1.mo30542v();
                            break;
                        case 3:
                            c7281k.f48985g = interfaceC7258o1.mo30542v();
                            break;
                        case 4:
                            c7281k.f48986h = interfaceC7258o1.mo30542v();
                            break;
                        case 5:
                            c7281k.f48982d = interfaceC7258o1.mo30530O();
                            break;
                        case 6:
                            c7281k.f48980b = interfaceC7258o1.mo30530O();
                            break;
                        case 7:
                            c7281k.f48988j = interfaceC7258o1.mo30542v();
                            break;
                        case '\b':
                            c7281k.f48983e = interfaceC7258o1.mo30542v();
                            break;
                        case '\t':
                            c7281k.f48989k = interfaceC7258o1.mo30536f0(iLogger, this);
                            break;
                        case '\n':
                            c7281k.f48987i = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (hashMap2 == null) {
                                hashMap2 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap2, nextName5);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
                c7281k.f48990l = hashMap2;
                return c7281k;
            case 5:
                interfaceC7258o1.beginObject();
                C7298a c7298a = new C7298a();
                ConcurrentHashMap concurrentHashMap3 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName6 = interfaceC7258o1.nextName();
                    nextName6.getClass();
                    switch (nextName6.hashCode()) {
                        case -1266514778:
                            if (nextName6.equals("frames")) {
                                z = false;
                                break;
                            }
                            z = -1;
                            break;
                        case -892498197:
                            if (nextName6.equals("stacks")) {
                                z = true;
                                break;
                            }
                            z = -1;
                            break;
                        case 1864843273:
                            if (nextName6.equals("samples")) {
                                z = 2;
                                break;
                            }
                            z = -1;
                            break;
                        case 2061486532:
                            if (nextName6.equals("thread_metadata")) {
                                z = 3;
                                break;
                            }
                            z = -1;
                            break;
                        default:
                            z = -1;
                            break;
                    }
                    switch (z) {
                        case false:
                            ArrayList mo30536f02 = interfaceC7258o1.mo30536f0(iLogger, new C7146a(27));
                            if (mo30536f02 == null) {
                                break;
                            } else {
                                c7298a.f49107c = mo30536f02;
                                break;
                            }
                        case true:
                            List list = (List) interfaceC7258o1.mo30527B(iLogger, new C7274D(i3));
                            if (list == null) {
                                break;
                            } else {
                                c7298a.f49106b = list;
                                break;
                            }
                        case true:
                            ArrayList mo30536f03 = interfaceC7258o1.mo30536f0(iLogger, new C7274D(i));
                            if (mo30536f03 == null) {
                                break;
                            } else {
                                c7298a.f49105a = mo30536f03;
                                break;
                            }
                        case true:
                            HashMap mo30531P3 = interfaceC7258o1.mo30531P(iLogger, new C7274D(i2));
                            if (mo30531P3 == null) {
                                break;
                            } else {
                                c7298a.f49108d = mo30531P3;
                                break;
                            }
                        default:
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap3, nextName6);
                            break;
                    }
                }
                c7298a.f49109e = concurrentHashMap3;
                interfaceC7258o1.endObject();
                return c7298a;
            case 6:
                ArrayList arrayList2 = new ArrayList();
                interfaceC7258o1.beginArray();
                while (interfaceC7258o1.hasNext()) {
                    ArrayList arrayList3 = new ArrayList();
                    interfaceC7258o1.beginArray();
                    while (interfaceC7258o1.hasNext()) {
                        arrayList3.add(Integer.valueOf(interfaceC7258o1.nextInt()));
                    }
                    interfaceC7258o1.endArray();
                    arrayList2.add(arrayList3);
                }
                interfaceC7258o1.endArray();
                return arrayList2;
            case 7:
                interfaceC7258o1.beginObject();
                C7299b c7299b = new C7299b();
                AbstractMap abstractMap2 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName7 = interfaceC7258o1.nextName();
                    nextName7.getClass();
                    switch (nextName7.hashCode()) {
                        case -1562235024:
                            if (nextName7.equals("thread_id")) {
                                z2 = false;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 55126294:
                            if (nextName7.equals("timestamp")) {
                                z2 = true;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 1302676018:
                            if (nextName7.equals("stack_id")) {
                                z2 = 2;
                                break;
                            }
                            z2 = -1;
                            break;
                        default:
                            z2 = -1;
                            break;
                    }
                    switch (z2) {
                        case false:
                            c7299b.f49112c = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            c7299b.f49110a = interfaceC7258o1.nextDouble();
                            break;
                        case true:
                            c7299b.f49111b = interfaceC7258o1.nextInt();
                            break;
                        default:
                            if (abstractMap2 == null) {
                                abstractMap2 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, abstractMap2, nextName7);
                            break;
                    }
                }
                c7299b.f49113d = abstractMap2;
                interfaceC7258o1.endObject();
                return c7299b;
            case 8:
                interfaceC7258o1.beginObject();
                C7300c c7300c = new C7300c();
                HashMap hashMap3 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName8 = interfaceC7258o1.nextName();
                    nextName8.getClass();
                    if (nextName8.equals(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY)) {
                        c7300c.f49115b = interfaceC7258o1.nextInt();
                    } else if (nextName8.equals("name")) {
                        c7300c.f49114a = interfaceC7258o1.mo30530O();
                    } else {
                        if (hashMap3 == null) {
                            hashMap3 = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, hashMap3, nextName8);
                    }
                }
                c7300c.f49116c = hashMap3;
                interfaceC7258o1.endObject();
                return c7300c;
            case 9:
                return m31211c(interfaceC7258o1, iLogger);
            case 10:
                return EnumC7342c.values()[interfaceC7258o1.nextInt()];
            case 11:
                return EnumC7343d.values()[interfaceC7258o1.nextInt()];
            case 12:
                return m31212d(interfaceC7258o1, iLogger);
            case 13:
                return EnumC7345f.values()[interfaceC7258o1.nextInt()];
            case 14:
                return m31213e(interfaceC7258o1, iLogger);
            case 15:
                interfaceC7258o1.beginObject();
                C7347h c7347h = new C7347h();
                HashMap hashMap4 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName9 = interfaceC7258o1.nextName();
                    nextName9.getClass();
                    switch (nextName9.hashCode()) {
                        case 120:
                            if (nextName9.equals("x")) {
                                z3 = false;
                                break;
                            }
                            z3 = -1;
                            break;
                        case TPAT_ERROR_VALUE:
                            if (nextName9.equals("y")) {
                                z3 = true;
                                break;
                            }
                            z3 = -1;
                            break;
                        case 3355:
                            if (nextName9.equals("id")) {
                                z3 = 2;
                                break;
                            }
                            z3 = -1;
                            break;
                        case 665490880:
                            if (nextName9.equals("timeOffset")) {
                                z3 = 3;
                                break;
                            }
                            z3 = -1;
                            break;
                        default:
                            z3 = -1;
                            break;
                    }
                    switch (z3) {
                        case false:
                            c7347h.f49286b = interfaceC7258o1.nextFloat();
                            break;
                        case true:
                            c7347h.f49287c = interfaceC7258o1.nextFloat();
                            break;
                        case true:
                            c7347h.f49285a = interfaceC7258o1.nextInt();
                            break;
                        case true:
                            c7347h.f49288d = interfaceC7258o1.nextLong();
                            break;
                        default:
                            if (hashMap4 == null) {
                                hashMap4 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap4, nextName9);
                            break;
                    }
                }
                c7347h.f49289e = hashMap4;
                interfaceC7258o1.endObject();
                return c7347h;
            case 16:
                return m31214f(interfaceC7258o1, iLogger);
            case 17:
                return m31215g(interfaceC7258o1, iLogger);
            default:
                return m31216h(interfaceC7258o1, iLogger);
        }
    }
}
