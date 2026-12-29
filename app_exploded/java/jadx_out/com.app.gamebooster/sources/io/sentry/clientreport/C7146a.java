package io.sentry.clientreport;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C3597R5;
import com.ironsource.C4933c7;
import com.ironsource.C5115lf;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.C7167f;
import io.sentry.C7226j3;
import io.sentry.C7384u2;
import io.sentry.C7408v1;
import io.sentry.EnumC7236l3;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7258o1;
import io.sentry.InterfaceC7427z0;
import io.sentry.profilemeasurements.C7266a;
import io.sentry.profilemeasurements.C7267b;
import io.sentry.protocol.C7271A;
import io.sentry.protocol.C7273C;
import io.sentry.protocol.C7277G;
import io.sentry.protocol.C7282a;
import io.sentry.protocol.C7284c;
import io.sentry.protocol.C7285d;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7289h;
import io.sentry.protocol.C7290i;
import io.sentry.protocol.C7291j;
import io.sentry.protocol.C7292k;
import io.sentry.protocol.C7293l;
import io.sentry.protocol.C7294m;
import io.sentry.protocol.C7295n;
import io.sentry.protocol.C7296o;
import io.sentry.protocol.C7297p;
import io.sentry.protocol.C7301q;
import io.sentry.protocol.C7302r;
import io.sentry.protocol.C7303s;
import io.sentry.protocol.C7304t;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7306v;
import io.sentry.protocol.C7307w;
import io.sentry.protocol.C7308x;
import io.sentry.protocol.C7309y;
import io.sentry.protocol.C7310z;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.EnumC7272B;
import io.sentry.protocol.EnumC7288g;
import io.sentry.util.AbstractC7386b;
import io.sentry.vendor.gson.stream.EnumC7412b;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import p000.AbstractC8323vk;

/* renamed from: io.sentry.clientreport.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7146a implements InterfaceC7427z0 {

    /* renamed from: a */
    public final /* synthetic */ int f48644a;

    public /* synthetic */ C7146a(int i) {
        this.f48644a = i;
    }

    /* renamed from: b */
    public static C7282a m31000b(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C7282a c7282a = new C7282a();
        ConcurrentHashMap concurrentHashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            switch (nextName) {
                case "split_names":
                    List list = (List) interfaceC7258o1.mo30534c0();
                    if (list == null) {
                        break;
                    } else {
                        c7282a.f49003m = list;
                        break;
                    }
                case "device_app_hash":
                    c7282a.f48993c = interfaceC7258o1.mo30530O();
                    break;
                case "start_type":
                    c7282a.f49000j = interfaceC7258o1.mo30530O();
                    break;
                case "view_names":
                    List list2 = (List) interfaceC7258o1.mo30534c0();
                    if (list2 == null) {
                        break;
                    } else {
                        c7282a.f48999i = list2;
                        break;
                    }
                case "app_version":
                    c7282a.f48996f = interfaceC7258o1.mo30530O();
                    break;
                case "in_foreground":
                    c7282a.f49001k = interfaceC7258o1.mo30544y();
                    break;
                case "build_type":
                    c7282a.f48994d = interfaceC7258o1.mo30530O();
                    break;
                case "app_identifier":
                    c7282a.f48991a = interfaceC7258o1.mo30530O();
                    break;
                case "app_start_time":
                    c7282a.f48992b = interfaceC7258o1.mo30543w(iLogger);
                    break;
                case "permissions":
                    c7282a.f48998h = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                    break;
                case "app_name":
                    c7282a.f48995e = interfaceC7258o1.mo30530O();
                    break;
                case "app_build":
                    c7282a.f48997g = interfaceC7258o1.mo30530O();
                    break;
                case "is_split_apks":
                    c7282a.f49002l = interfaceC7258o1.mo30544y();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName);
                    break;
            }
        }
        c7282a.f49004n = concurrentHashMap;
        interfaceC7258o1.endObject();
        return c7282a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: c */
    public static C7286e m31001c(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        char c;
        boolean z;
        char c2;
        boolean z2;
        C7286e c7286e = new C7286e();
        interfaceC7258o1.beginObject();
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            String nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            int i = 11;
            switch (nextName.hashCode()) {
                case -1335157162:
                    if (nextName.equals(C5126m4.i.f35930J)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -895679987:
                    if (nextName.equals("spring")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -340323263:
                    if (nextName.equals(C5115lf.f35640n)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -309425751:
                    if (nextName.equals("profile")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -191501435:
                    if (nextName.equals("feedback")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3556:
                    if (nextName.equals(C4933c7.f34616F)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 96801:
                    if (nextName.equals(PangleCreativeInfo.f40277a)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 96867:
                    if (nextName.equals("art")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 102572:
                    if (nextName.equals("gpu")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 97513095:
                    if (nextName.equals(HandleInvocationsFromAdViewer.KEY_FLAGS)) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 110620997:
                    if (nextName.equals("trace")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 150940456:
                    if (nextName.equals("browser")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 1550962648:
                    if (nextName.equals("runtime")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            ArrayList arrayList = null;
            switch (c) {
                case 0:
                    c7286e.mo31172q(m31002d(interfaceC7258o1, iLogger));
                    break;
                case 1:
                    interfaceC7258o1.beginObject();
                    C7277G c7277g = new C7277G();
                    ConcurrentHashMap concurrentHashMap = null;
                    while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                        String nextName2 = interfaceC7258o1.nextName();
                        nextName2.getClass();
                        if (nextName2.equals("active_profiles")) {
                            List list = (List) interfaceC7258o1.mo30534c0();
                            if (list != null) {
                                String[] strArr = new String[list.size()];
                                list.toArray(strArr);
                                c7277g.f48966a = strArr;
                            }
                        } else {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName2);
                        }
                    }
                    c7277g.f48967b = concurrentHashMap;
                    interfaceC7258o1.endObject();
                    c7286e.mo31178w(c7277g);
                    break;
                case 2:
                    interfaceC7258o1.beginObject();
                    C7303s c7303s = new C7303s();
                    ConcurrentHashMap concurrentHashMap2 = null;
                    while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                        String nextName3 = interfaceC7258o1.nextName();
                        nextName3.getClass();
                        switch (nextName3.hashCode()) {
                            case -891699686:
                                if (nextName3.equals("status_code")) {
                                    z = false;
                                    break;
                                }
                                z = -1;
                                break;
                            case 3076010:
                                if (nextName3.equals("data")) {
                                    z = true;
                                    break;
                                }
                                z = -1;
                                break;
                            case 795307910:
                                if (nextName3.equals("headers")) {
                                    z = 2;
                                    break;
                                }
                                z = -1;
                                break;
                            case 952189583:
                                if (nextName3.equals("cookies")) {
                                    z = 3;
                                    break;
                                }
                                z = -1;
                                break;
                            case 1252988030:
                                if (nextName3.equals("body_size")) {
                                    z = 4;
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
                                c7303s.f49138c = interfaceC7258o1.mo30528K();
                                break;
                            case true:
                                c7303s.f49140e = interfaceC7258o1.mo30534c0();
                                break;
                            case true:
                                Map map = (Map) interfaceC7258o1.mo30534c0();
                                if (map == null) {
                                    break;
                                } else {
                                    c7303s.f49137b = AbstractC7386b.m31276q(map);
                                    break;
                                }
                            case true:
                                c7303s.f49136a = interfaceC7258o1.mo30530O();
                                break;
                            case true:
                                c7303s.f49139d = interfaceC7258o1.mo30529N();
                                break;
                            default:
                                if (concurrentHashMap2 == null) {
                                    concurrentHashMap2 = new ConcurrentHashMap();
                                }
                                interfaceC7258o1.mo30540o(iLogger, concurrentHashMap2, nextName3);
                                break;
                        }
                    }
                    c7303s.f49141f = concurrentHashMap2;
                    interfaceC7258o1.endObject();
                    c7286e.mo31176u(c7303s);
                    break;
                case 3:
                    interfaceC7258o1.beginObject();
                    C7408v1 c7408v1 = new C7408v1(C7307w.f49159b);
                    ConcurrentHashMap concurrentHashMap3 = null;
                    while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                        String nextName4 = interfaceC7258o1.nextName();
                        nextName4.getClass();
                        if (nextName4.equals("profiler_id")) {
                            C7307w c7307w = (C7307w) interfaceC7258o1.mo30527B(iLogger, new C7146a(23));
                            if (c7307w != null) {
                                c7408v1.f49441a = c7307w;
                            }
                        } else {
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap3, nextName4);
                        }
                    }
                    c7408v1.f49442b = concurrentHashMap3;
                    interfaceC7258o1.endObject();
                    c7286e.mo31167l(c7408v1, "profile");
                    break;
                case 4:
                    c7286e.mo31167l(m31003e(interfaceC7258o1, iLogger), "feedback");
                    break;
                case 5:
                    c7286e.mo31175t(m31005g(interfaceC7258o1, iLogger));
                    break;
                case 6:
                    c7286e.mo31170o(m31000b(interfaceC7258o1, iLogger));
                    break;
                case 7:
                    interfaceC7258o1.beginObject();
                    C7284c c7284c = new C7284c();
                    ConcurrentHashMap concurrentHashMap4 = null;
                    while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                        String nextName5 = interfaceC7258o1.nextName();
                        nextName5.getClass();
                        switch (nextName5.hashCode()) {
                            case -2022225094:
                                if (nextName5.equals("gc.total_time")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1944681565:
                                if (nextName5.equals("memory.free_until_gc")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1339650299:
                                if (nextName5.equals("gc.blocking_time")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -965590703:
                                if (nextName5.equals("gc.waiting_time")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -527956865:
                                if (nextName5.equals("memory.free_until_oome")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -369295337:
                                if (nextName5.equals("memory.total")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 495010806:
                                if (nextName5.equals("gc.pre_oome_count")) {
                                    c2 = 6;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1373145913:
                                if (nextName5.equals("memory.free")) {
                                    c2 = 7;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1405000663:
                                if (nextName5.equals("gc.blocking_count")) {
                                    c2 = '\b';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1720018498:
                                if (nextName5.equals("gc.total_count")) {
                                    c2 = '\t';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1983963895:
                                if (nextName5.equals("memory.max")) {
                                    c2 = '\n';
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
                                c7284c.f49006b = interfaceC7258o1.mo30542v();
                                break;
                            case 1:
                                c7284c.f49012h = interfaceC7258o1.mo30529N();
                                break;
                            case 2:
                                c7284c.f49008d = interfaceC7258o1.mo30542v();
                                break;
                            case 3:
                                c7284c.f49010f = interfaceC7258o1.mo30542v();
                                break;
                            case 4:
                                c7284c.f49013i = interfaceC7258o1.mo30529N();
                                break;
                            case 5:
                                c7284c.f49014j = interfaceC7258o1.mo30529N();
                                break;
                            case 6:
                                c7284c.f49009e = interfaceC7258o1.mo30529N();
                                break;
                            case 7:
                                c7284c.f49011g = interfaceC7258o1.mo30529N();
                                break;
                            case '\b':
                                c7284c.f49007c = interfaceC7258o1.mo30529N();
                                break;
                            case '\t':
                                c7284c.f49005a = interfaceC7258o1.mo30529N();
                                break;
                            case '\n':
                                c7284c.f49015k = interfaceC7258o1.mo30529N();
                                break;
                            default:
                                if (concurrentHashMap4 == null) {
                                    concurrentHashMap4 = new ConcurrentHashMap();
                                }
                                interfaceC7258o1.mo30540o(iLogger, concurrentHashMap4, nextName5);
                                break;
                        }
                    }
                    c7284c.f49016l = concurrentHashMap4;
                    interfaceC7258o1.endObject();
                    c7286e.mo31167l(c7284c, "art");
                    break;
                case '\b':
                    c7286e.mo31174s(m31004f(interfaceC7258o1, iLogger));
                    break;
                case '\t':
                    interfaceC7258o1.beginObject();
                    ConcurrentHashMap concurrentHashMap5 = null;
                    while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                        String nextName6 = interfaceC7258o1.nextName();
                        nextName6.getClass();
                        if (nextName6.equals(AdaptyCustomAssetTypeAdapterFactory.VALUES)) {
                            arrayList = interfaceC7258o1.mo30536f0(iLogger, new C7146a(i));
                        } else {
                            if (concurrentHashMap5 == null) {
                                concurrentHashMap5 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap5, nextName6);
                        }
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    C7291j c7291j = new C7291j(arrayList);
                    c7291j.f49064b = concurrentHashMap5;
                    interfaceC7258o1.endObject();
                    c7286e.mo31173r(c7291j);
                    break;
                case '\n':
                    c7286e.mo31179x(C7167f.m31101d(interfaceC7258o1, iLogger));
                    break;
                case 11:
                    interfaceC7258o1.beginObject();
                    C7285d c7285d = new C7285d();
                    ConcurrentHashMap concurrentHashMap6 = null;
                    while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                        String nextName7 = interfaceC7258o1.nextName();
                        nextName7.getClass();
                        if (nextName7.equals("name")) {
                            c7285d.f49017a = interfaceC7258o1.mo30530O();
                        } else if (nextName7.equals("version")) {
                            c7285d.f49018b = interfaceC7258o1.mo30530O();
                        } else {
                            if (concurrentHashMap6 == null) {
                                concurrentHashMap6 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap6, nextName7);
                        }
                    }
                    c7285d.f49019c = concurrentHashMap6;
                    interfaceC7258o1.endObject();
                    c7286e.mo31171p(c7285d);
                    break;
                case '\f':
                    interfaceC7258o1.beginObject();
                    C7309y c7309y = new C7309y();
                    ConcurrentHashMap concurrentHashMap7 = null;
                    while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                        String nextName8 = interfaceC7258o1.nextName();
                        nextName8.getClass();
                        switch (nextName8.hashCode()) {
                            case -339173787:
                                if (nextName8.equals("raw_description")) {
                                    z2 = false;
                                    break;
                                }
                                z2 = -1;
                                break;
                            case 3373707:
                                if (nextName8.equals("name")) {
                                    z2 = true;
                                    break;
                                }
                                z2 = -1;
                                break;
                            case 351608024:
                                if (nextName8.equals("version")) {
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
                                c7309y.f49166c = interfaceC7258o1.mo30530O();
                                break;
                            case true:
                                c7309y.f49164a = interfaceC7258o1.mo30530O();
                                break;
                            case true:
                                c7309y.f49165b = interfaceC7258o1.mo30530O();
                                break;
                            default:
                                if (concurrentHashMap7 == null) {
                                    concurrentHashMap7 = new ConcurrentHashMap();
                                }
                                interfaceC7258o1.mo30540o(iLogger, concurrentHashMap7, nextName8);
                                break;
                        }
                    }
                    c7309y.f49167d = concurrentHashMap7;
                    interfaceC7258o1.endObject();
                    c7286e.mo31177v(c7309y);
                    break;
                default:
                    Object mo30534c0 = interfaceC7258o1.mo30534c0();
                    if (mo30534c0 == null) {
                        break;
                    } else {
                        c7286e.mo31167l(mo30534c0, nextName);
                        break;
                    }
            }
        }
        interfaceC7258o1.endObject();
        return c7286e;
    }

    /* renamed from: d */
    public static C7289h m31002d(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        int i;
        interfaceC7258o1.beginObject();
        C7289h c7289h = new C7289h();
        ConcurrentHashMap concurrentHashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            i = 10;
            switch (nextName) {
                case "timezone":
                    c7289h.f49059z = interfaceC7258o1.mo30541r(iLogger);
                    break;
                case "boot_time":
                    if (interfaceC7258o1.peek() != EnumC7412b.STRING) {
                        break;
                    } else {
                        c7289h.f49058y = interfaceC7258o1.mo30543w(iLogger);
                        break;
                    }
                case "simulator":
                    c7289h.f49045l = interfaceC7258o1.mo30544y();
                    break;
                case "manufacturer":
                    c7289h.f49035b = interfaceC7258o1.mo30530O();
                    break;
                case "processor_count":
                    c7289h.f49029E = interfaceC7258o1.mo30528K();
                    break;
                case "orientation":
                    c7289h.f49044k = (EnumC7288g) interfaceC7258o1.mo30527B(iLogger, new C7146a(i));
                    break;
                case "battery_temperature":
                    c7289h.f49028D = interfaceC7258o1.mo30532Z();
                    break;
                case "family":
                    c7289h.f49037d = interfaceC7258o1.mo30530O();
                    break;
                case "locale":
                    c7289h.f49026B = interfaceC7258o1.mo30530O();
                    break;
                case "online":
                    c7289h.f49043j = interfaceC7258o1.mo30544y();
                    break;
                case "battery_level":
                    c7289h.f49041h = interfaceC7258o1.mo30532Z();
                    break;
                case "model_id":
                    c7289h.f49039f = interfaceC7258o1.mo30530O();
                    break;
                case "screen_density":
                    c7289h.f49056w = interfaceC7258o1.mo30532Z();
                    break;
                case "screen_dpi":
                    c7289h.f49057x = interfaceC7258o1.mo30528K();
                    break;
                case "free_memory":
                    c7289h.f49047n = interfaceC7258o1.mo30529N();
                    break;
                case "id":
                    c7289h.f49025A = interfaceC7258o1.mo30530O();
                    break;
                case "name":
                    c7289h.f49034a = interfaceC7258o1.mo30530O();
                    break;
                case "low_memory":
                    c7289h.f49049p = interfaceC7258o1.mo30544y();
                    break;
                case "archs":
                    List list = (List) interfaceC7258o1.mo30534c0();
                    if (list == null) {
                        break;
                    } else {
                        String[] strArr = new String[list.size()];
                        list.toArray(strArr);
                        c7289h.f49040g = strArr;
                        break;
                    }
                case "brand":
                    c7289h.f49036c = interfaceC7258o1.mo30530O();
                    break;
                case "model":
                    c7289h.f49038e = interfaceC7258o1.mo30530O();
                    break;
                case "cpu_description":
                    c7289h.f49031G = interfaceC7258o1.mo30530O();
                    break;
                case "processor_frequency":
                    c7289h.f49030F = interfaceC7258o1.mo30542v();
                    break;
                case "connection_type":
                    c7289h.f49027C = interfaceC7258o1.mo30530O();
                    break;
                case "chipset":
                    c7289h.f49032H = interfaceC7258o1.mo30530O();
                    break;
                case "screen_width_pixels":
                    c7289h.f49054u = interfaceC7258o1.mo30528K();
                    break;
                case "external_storage_size":
                    c7289h.f49052s = interfaceC7258o1.mo30529N();
                    break;
                case "storage_size":
                    c7289h.f49050q = interfaceC7258o1.mo30529N();
                    break;
                case "usable_memory":
                    c7289h.f49048o = interfaceC7258o1.mo30529N();
                    break;
                case "memory_size":
                    c7289h.f49046m = interfaceC7258o1.mo30529N();
                    break;
                case "charging":
                    c7289h.f49042i = interfaceC7258o1.mo30544y();
                    break;
                case "external_free_storage":
                    c7289h.f49053t = interfaceC7258o1.mo30529N();
                    break;
                case "free_storage":
                    c7289h.f49051r = interfaceC7258o1.mo30529N();
                    break;
                case "screen_height_pixels":
                    c7289h.f49055v = interfaceC7258o1.mo30528K();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName);
                    break;
            }
        }
        c7289h.f49033I = concurrentHashMap;
        interfaceC7258o1.endObject();
        return c7289h;
    }

    /* renamed from: e */
    public static C7292k m31003e(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        String str = null;
        String str2 = null;
        String str3 = null;
        C7307w c7307w = null;
        C7307w c7307w2 = null;
        String str4 = null;
        HashMap hashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            switch (nextName) {
                case "associated_event_id":
                    c7307w = new C7307w(interfaceC7258o1.nextString());
                    break;
                case "replay_id":
                    c7307w2 = new C7307w(interfaceC7258o1.nextString());
                    break;
                case "url":
                    str4 = interfaceC7258o1.mo30530O();
                    break;
                case "name":
                    str3 = interfaceC7258o1.mo30530O();
                    break;
                case "contact_email":
                    str2 = interfaceC7258o1.mo30530O();
                    break;
                case "message":
                    str = interfaceC7258o1.mo30530O();
                    break;
                default:
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    interfaceC7258o1.mo30540o(iLogger, hashMap, nextName);
                    break;
            }
        }
        interfaceC7258o1.endObject();
        if (str == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"message\"");
            iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"message\"", illegalStateException);
            throw illegalStateException;
        }
        C7292k c7292k = new C7292k(str);
        c7292k.f49066b = str2;
        c7292k.f49067c = str3;
        c7292k.f49068d = c7307w;
        c7292k.f49069e = c7307w2;
        c7292k.f49070f = str4;
        c7292k.f49071g = hashMap;
        return c7292k;
    }

    /* renamed from: f */
    public static C7294m m31004f(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C7294m c7294m = new C7294m();
        ConcurrentHashMap concurrentHashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            switch (nextName) {
                case "npot_support":
                    c7294m.f49084i = interfaceC7258o1.mo30530O();
                    break;
                case "vendor_id":
                    c7294m.f49078c = interfaceC7258o1.mo30530O();
                    break;
                case "multi_threaded_rendering":
                    c7294m.f49082g = interfaceC7258o1.mo30544y();
                    break;
                case "id":
                    c7294m.f49077b = interfaceC7258o1.mo30528K();
                    break;
                case "name":
                    c7294m.f49076a = interfaceC7258o1.mo30530O();
                    break;
                case "vendor_name":
                    c7294m.f49079d = interfaceC7258o1.mo30530O();
                    break;
                case "version":
                    c7294m.f49083h = interfaceC7258o1.mo30530O();
                    break;
                case "api_type":
                    c7294m.f49081f = interfaceC7258o1.mo30530O();
                    break;
                case "memory_size":
                    c7294m.f49080e = interfaceC7258o1.mo30528K();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName);
                    break;
            }
        }
        c7294m.f49085j = concurrentHashMap;
        interfaceC7258o1.endObject();
        return c7294m;
    }

    /* renamed from: g */
    public static C7301q m31005g(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        String nextName;
        interfaceC7258o1.beginObject();
        C7301q c7301q = new C7301q();
        ConcurrentHashMap concurrentHashMap = null;
        while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
            nextName = interfaceC7258o1.nextName();
            nextName.getClass();
            switch (nextName) {
                case "rooted":
                    c7301q.f49122f = interfaceC7258o1.mo30544y();
                    break;
                case "raw_description":
                    c7301q.f49119c = interfaceC7258o1.mo30530O();
                    break;
                case "name":
                    c7301q.f49117a = interfaceC7258o1.mo30530O();
                    break;
                case "build":
                    c7301q.f49120d = interfaceC7258o1.mo30530O();
                    break;
                case "version":
                    c7301q.f49118b = interfaceC7258o1.mo30530O();
                    break;
                case "kernel_version":
                    c7301q.f49121e = interfaceC7258o1.mo30530O();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName);
                    break;
            }
        }
        c7301q.f49123g = concurrentHashMap;
        interfaceC7258o1.endObject();
        return c7301q;
    }

    /* renamed from: h */
    public static IllegalStateException m31006h(String str, ILogger iLogger) {
        String m35203n = AbstractC8323vk.m35203n("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m35203n);
        iLogger.mo30504f(EnumC7361t2.ERROR, m35203n, illegalStateException);
        return illegalStateException;
    }

    /* renamed from: i */
    public static IllegalStateException m31007i(String str, ILogger iLogger) {
        String m35203n = AbstractC8323vk.m35203n("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m35203n);
        iLogger.mo30504f(EnumC7361t2.ERROR, m35203n, illegalStateException);
        return illegalStateException;
    }

    /* renamed from: j */
    public static IllegalStateException m31008j(String str, ILogger iLogger) {
        String m35203n = AbstractC8323vk.m35203n("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m35203n);
        iLogger.mo30504f(EnumC7361t2.ERROR, m35203n, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // io.sentry.InterfaceC7427z0
    /* renamed from: a */
    public final Object mo31009a(InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        boolean z;
        boolean z2;
        Double valueOf;
        boolean z3;
        boolean z4;
        char c;
        boolean z5;
        char c2;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        char c3;
        char c4;
        boolean z10;
        int i = 7;
        int i2 = 3;
        int i3 = 1;
        Boolean bool = null;
        switch (this.f48644a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                interfaceC7258o1.beginObject();
                Date date = null;
                HashMap hashMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName = interfaceC7258o1.nextName();
                    nextName.getClass();
                    if (nextName.equals("discarded_events")) {
                        arrayList.addAll(interfaceC7258o1.mo30536f0(iLogger, new C7146a(i3)));
                    } else if (nextName.equals("timestamp")) {
                        date = interfaceC7258o1.mo30543w(iLogger);
                    } else {
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, hashMap, nextName);
                    }
                }
                interfaceC7258o1.endObject();
                if (date == null) {
                    throw m31006h("timestamp", iLogger);
                }
                if (arrayList.isEmpty()) {
                    throw m31006h("discarded_events", iLogger);
                }
                C7147b c7147b = new C7147b(date, arrayList);
                c7147b.f48647c = hashMap;
                return c7147b;
            case 1:
                interfaceC7258o1.beginObject();
                String str = null;
                String str2 = null;
                Long l = null;
                HashMap hashMap2 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName2 = interfaceC7258o1.nextName();
                    nextName2.getClass();
                    switch (nextName2.hashCode()) {
                        case -1285004149:
                            if (nextName2.equals(FirebaseAnalytics.Param.QUANTITY)) {
                                z = false;
                                break;
                            }
                            z = -1;
                            break;
                        case -934964668:
                            if (nextName2.equals("reason")) {
                                z = true;
                                break;
                            }
                            z = -1;
                            break;
                        case 50511102:
                            if (nextName2.equals("category")) {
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
                            l = interfaceC7258o1.mo30529N();
                            break;
                        case true:
                            str = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            str2 = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (hashMap2 == null) {
                                hashMap2 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap2, nextName2);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
                if (str == null) {
                    throw m31007i("reason", iLogger);
                }
                if (str2 == null) {
                    throw m31007i("category", iLogger);
                }
                if (l == null) {
                    throw m31007i(FirebaseAnalytics.Param.QUANTITY, iLogger);
                }
                C7150e c7150e = new C7150e(str, str2, l);
                c7150e.f48653d = hashMap2;
                return c7150e;
            case 2:
                interfaceC7258o1.beginObject();
                C7266a c7266a = new C7266a("unknown", new ArrayList());
                ConcurrentHashMap concurrentHashMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName3 = interfaceC7258o1.nextName();
                    nextName3.getClass();
                    if (nextName3.equals(AdaptyCustomAssetTypeAdapterFactory.VALUES)) {
                        ArrayList mo30536f0 = interfaceC7258o1.mo30536f0(iLogger, new C7146a(i2));
                        if (mo30536f0 != null) {
                            c7266a.f48915c = mo30536f0;
                        }
                    } else if (nextName3.equals("unit")) {
                        String mo30530O = interfaceC7258o1.mo30530O();
                        if (mo30530O != null) {
                            c7266a.f48914b = mo30530O;
                        }
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, concurrentHashMap, nextName3);
                    }
                }
                c7266a.f48913a = concurrentHashMap;
                interfaceC7258o1.endObject();
                return c7266a;
            case 3:
                interfaceC7258o1.beginObject();
                C7267b c7267b = new C7267b(0L, 0, 0L);
                ConcurrentHashMap concurrentHashMap2 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName4 = interfaceC7258o1.nextName();
                    nextName4.getClass();
                    switch (nextName4.hashCode()) {
                        case -1709412534:
                            if (nextName4.equals("elapsed_since_start_ns")) {
                                z2 = false;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 55126294:
                            if (nextName4.equals("timestamp")) {
                                z2 = true;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 111972721:
                            if (nextName4.equals("value")) {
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
                            String mo30530O2 = interfaceC7258o1.mo30530O();
                            if (mo30530O2 == null) {
                                break;
                            } else {
                                c7267b.f48918c = mo30530O2;
                                break;
                            }
                        case true:
                            try {
                                valueOf = interfaceC7258o1.mo30542v();
                            } catch (NumberFormatException unused) {
                                valueOf = interfaceC7258o1.mo30543w(iLogger) != null ? Double.valueOf(r5.getTime() / 1000.0d) : null;
                            }
                            if (valueOf == null) {
                                break;
                            } else {
                                c7267b.f48917b = valueOf.doubleValue();
                                break;
                            }
                        case true:
                            Double mo30542v = interfaceC7258o1.mo30542v();
                            if (mo30542v == null) {
                                break;
                            } else {
                                c7267b.f48919d = mo30542v.doubleValue();
                                break;
                            }
                        default:
                            if (concurrentHashMap2 == null) {
                                concurrentHashMap2 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap2, nextName4);
                            break;
                    }
                }
                c7267b.f48916a = concurrentHashMap2;
                interfaceC7258o1.endObject();
                return c7267b;
            case 4:
                return m31000b(interfaceC7258o1, iLogger);
            case 5:
                interfaceC7258o1.beginObject();
                C7285d c7285d = new C7285d();
                ConcurrentHashMap concurrentHashMap3 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName5 = interfaceC7258o1.nextName();
                    nextName5.getClass();
                    if (nextName5.equals("name")) {
                        c7285d.f49017a = interfaceC7258o1.mo30530O();
                    } else if (nextName5.equals("version")) {
                        c7285d.f49018b = interfaceC7258o1.mo30530O();
                    } else {
                        if (concurrentHashMap3 == null) {
                            concurrentHashMap3 = new ConcurrentHashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, concurrentHashMap3, nextName5);
                    }
                }
                c7285d.f49019c = concurrentHashMap3;
                interfaceC7258o1.endObject();
                return c7285d;
            case 6:
                return m31001c(interfaceC7258o1, iLogger);
            case 7:
                DebugImage debugImage = new DebugImage();
                interfaceC7258o1.beginObject();
                AbstractMap abstractMap = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName6 = interfaceC7258o1.nextName();
                    nextName6.getClass();
                    switch (nextName6.hashCode()) {
                        case -1840639000:
                            if (nextName6.equals("debug_file")) {
                                z3 = false;
                                break;
                            }
                            z3 = -1;
                            break;
                        case -1443345323:
                            if (nextName6.equals("image_addr")) {
                                z3 = true;
                                break;
                            }
                            z3 = -1;
                            break;
                        case -1442803611:
                            if (nextName6.equals("image_size")) {
                                z3 = 2;
                                break;
                            }
                            z3 = -1;
                            break;
                        case -1127437170:
                            if (nextName6.equals("code_file")) {
                                z3 = 3;
                                break;
                            }
                            z3 = -1;
                            break;
                        case 3002454:
                            if (nextName6.equals("arch")) {
                                z3 = 4;
                                break;
                            }
                            z3 = -1;
                            break;
                        case 3575610:
                            if (nextName6.equals("type")) {
                                z3 = 5;
                                break;
                            }
                            z3 = -1;
                            break;
                        case 3601339:
                            if (nextName6.equals("uuid")) {
                                z3 = 6;
                                break;
                            }
                            z3 = -1;
                            break;
                        case 547804807:
                            if (nextName6.equals("debug_id")) {
                                z3 = 7;
                                break;
                            }
                            z3 = -1;
                            break;
                        case 941842605:
                            if (nextName6.equals("code_id")) {
                                z3 = 8;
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
                            debugImage.debugFile = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            debugImage.imageAddr = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            debugImage.imageSize = interfaceC7258o1.mo30529N();
                            break;
                        case true:
                            debugImage.codeFile = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            debugImage.arch = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            debugImage.type = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            debugImage.uuid = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            debugImage.debugId = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            debugImage.codeId = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (abstractMap == null) {
                                abstractMap = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, abstractMap, nextName6);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
                debugImage.setUnknown(abstractMap);
                return debugImage;
            case 8:
                C7287f c7287f = new C7287f();
                interfaceC7258o1.beginObject();
                HashMap hashMap3 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName7 = interfaceC7258o1.nextName();
                    nextName7.getClass();
                    if (nextName7.equals("images")) {
                        c7287f.f49023b = interfaceC7258o1.mo30536f0(iLogger, new C7146a(i));
                    } else if (nextName7.equals("sdk_info")) {
                        c7287f.f49022a = (C7304t) interfaceC7258o1.mo30527B(iLogger, new C7146a(20));
                    } else {
                        if (hashMap3 == null) {
                            hashMap3 = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, hashMap3, nextName7);
                    }
                }
                interfaceC7258o1.endObject();
                c7287f.f49024c = hashMap3;
                return c7287f;
            case 9:
                return m31002d(interfaceC7258o1, iLogger);
            case 10:
                return EnumC7288g.valueOf(interfaceC7258o1.nextString().toUpperCase(Locale.ROOT));
            case 11:
                interfaceC7258o1.beginObject();
                String str3 = null;
                ConcurrentHashMap concurrentHashMap4 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName8 = interfaceC7258o1.nextName();
                    nextName8.getClass();
                    if (nextName8.equals("result")) {
                        bool = interfaceC7258o1.mo30544y();
                    } else if (nextName8.equals("flag")) {
                        str3 = interfaceC7258o1.mo30530O();
                    } else {
                        if (concurrentHashMap4 == null) {
                            concurrentHashMap4 = new ConcurrentHashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, concurrentHashMap4, nextName8);
                    }
                }
                if (str3 == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"flag\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"flag\"", illegalStateException);
                    throw illegalStateException;
                }
                if (bool == null) {
                    IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"result\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"result\"", illegalStateException2);
                    throw illegalStateException2;
                }
                C7290i c7290i = new C7290i(str3, bool.booleanValue());
                c7290i.f49062c = concurrentHashMap4;
                interfaceC7258o1.endObject();
                return c7290i;
            case 12:
                return m31003e(interfaceC7258o1, iLogger);
            case 13:
                interfaceC7258o1.beginObject();
                C7293l c7293l = new C7293l();
                ConcurrentHashMap concurrentHashMap5 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName9 = interfaceC7258o1.nextName();
                    nextName9.getClass();
                    switch (nextName9.hashCode()) {
                        case -934795532:
                            if (nextName9.equals("region")) {
                                z4 = false;
                                break;
                            }
                            z4 = -1;
                            break;
                        case 3053931:
                            if (nextName9.equals("city")) {
                                z4 = true;
                                break;
                            }
                            z4 = -1;
                            break;
                        case 1481071862:
                            if (nextName9.equals("country_code")) {
                                z4 = 2;
                                break;
                            }
                            z4 = -1;
                            break;
                        default:
                            z4 = -1;
                            break;
                    }
                    switch (z4) {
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
                            if (concurrentHashMap5 == null) {
                                concurrentHashMap5 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap5, nextName9);
                            break;
                    }
                }
                c7293l.f49075d = concurrentHashMap5;
                interfaceC7258o1.endObject();
                return c7293l;
            case 14:
                return m31004f(interfaceC7258o1, iLogger);
            case 15:
                interfaceC7258o1.beginObject();
                Number number = null;
                String str4 = null;
                AbstractMap abstractMap2 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName10 = interfaceC7258o1.nextName();
                    nextName10.getClass();
                    if (nextName10.equals("unit")) {
                        str4 = interfaceC7258o1.mo30530O();
                    } else if (nextName10.equals("value")) {
                        number = (Number) interfaceC7258o1.mo30534c0();
                    } else {
                        if (abstractMap2 == null) {
                            abstractMap2 = new ConcurrentHashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, abstractMap2, nextName10);
                    }
                }
                interfaceC7258o1.endObject();
                if (number != null) {
                    C7295n c7295n = new C7295n(number, str4);
                    c7295n.f49089d = abstractMap2;
                    return c7295n;
                }
                IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"value\"");
                iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"value\"", illegalStateException3);
                throw illegalStateException3;
            case 16:
                C7296o c7296o = new C7296o();
                interfaceC7258o1.beginObject();
                HashMap hashMap4 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName11 = interfaceC7258o1.nextName();
                    nextName11.getClass();
                    switch (nextName11.hashCode()) {
                        case -1724546052:
                            if (nextName11.equals("description")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -268203253:
                            if (nextName11.equals("exception_id")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3076010:
                            if (nextName11.equals("data")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3347973:
                            if (nextName11.equals("meta")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3575610:
                            if (nextName11.equals("type")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 692803388:
                            if (nextName11.equals("handled")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case 989128517:
                            if (nextName11.equals("synthetic")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1032012154:
                            if (nextName11.equals("is_exception_group")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1297152568:
                            if (nextName11.equals("help_link")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case 2070327504:
                            if (nextName11.equals("parent_id")) {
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
                            c7296o.f49091b = interfaceC7258o1.mo30530O();
                            break;
                        case 1:
                            c7296o.f49097h = interfaceC7258o1.mo30528K();
                            break;
                        case 2:
                            c7296o.f49095f = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                            break;
                        case 3:
                            c7296o.f49094e = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                            break;
                        case 4:
                            c7296o.f49090a = interfaceC7258o1.mo30530O();
                            break;
                        case 5:
                            c7296o.f49093d = interfaceC7258o1.mo30544y();
                            break;
                        case 6:
                            c7296o.f49096g = interfaceC7258o1.mo30544y();
                            break;
                        case 7:
                            c7296o.f49099j = interfaceC7258o1.mo30544y();
                            break;
                        case '\b':
                            c7296o.f49092c = interfaceC7258o1.mo30530O();
                            break;
                        case '\t':
                            c7296o.f49098i = interfaceC7258o1.mo30528K();
                            break;
                        default:
                            if (hashMap4 == null) {
                                hashMap4 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap4, nextName11);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
                c7296o.f49100k = hashMap4;
                return c7296o;
            case 17:
                interfaceC7258o1.beginObject();
                C7297p c7297p = new C7297p();
                ConcurrentHashMap concurrentHashMap6 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName12 = interfaceC7258o1.nextName();
                    nextName12.getClass();
                    switch (nextName12.hashCode()) {
                        case -995427962:
                            if (nextName12.equals("params")) {
                                z5 = false;
                                break;
                            }
                            z5 = -1;
                            break;
                        case 954925063:
                            if (nextName12.equals("message")) {
                                z5 = true;
                                break;
                            }
                            z5 = -1;
                            break;
                        case 1811591356:
                            if (nextName12.equals("formatted")) {
                                z5 = 2;
                                break;
                            }
                            z5 = -1;
                            break;
                        default:
                            z5 = -1;
                            break;
                    }
                    switch (z5) {
                        case false:
                            List list = (List) interfaceC7258o1.mo30534c0();
                            if (list == null) {
                                break;
                            } else {
                                c7297p.f49103c = list;
                                break;
                            }
                        case true:
                            c7297p.f49102b = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            c7297p.f49101a = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (concurrentHashMap6 == null) {
                                concurrentHashMap6 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap6, nextName12);
                            break;
                    }
                }
                c7297p.f49104d = concurrentHashMap6;
                interfaceC7258o1.endObject();
                return c7297p;
            case 18:
                return m31005g(interfaceC7258o1, iLogger);
            case 19:
                interfaceC7258o1.beginObject();
                C7302r c7302r = new C7302r();
                ConcurrentHashMap concurrentHashMap7 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName13 = interfaceC7258o1.nextName();
                    nextName13.getClass();
                    switch (nextName13.hashCode()) {
                        case -1650269616:
                            if (nextName13.equals("fragment")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -1077554975:
                            if (nextName13.equals("method")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 100589:
                            if (nextName13.equals(C3597R5.f29693o)) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 116079:
                            if (nextName13.equals("url")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3076010:
                            if (nextName13.equals("data")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 106069776:
                            if (nextName13.equals(C5266r2.f37146d)) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 795307910:
                            if (nextName13.equals("headers")) {
                                c2 = 6;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 952189583:
                            if (nextName13.equals("cookies")) {
                                c2 = 7;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1252988030:
                            if (nextName13.equals("body_size")) {
                                c2 = '\b';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1595298664:
                            if (nextName13.equals("query_string")) {
                                c2 = '\t';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1980646230:
                            if (nextName13.equals("api_target")) {
                                c2 = '\n';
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
                            c7302r.f49133j = interfaceC7258o1.mo30530O();
                            break;
                        case 1:
                            c7302r.f49125b = interfaceC7258o1.mo30530O();
                            break;
                        case 2:
                            Map map = (Map) interfaceC7258o1.mo30534c0();
                            if (map == null) {
                                break;
                            } else {
                                c7302r.f49130g = AbstractC7386b.m31276q(map);
                                break;
                            }
                        case 3:
                            c7302r.f49124a = interfaceC7258o1.mo30530O();
                            break;
                        case 4:
                            c7302r.f49127d = interfaceC7258o1.mo30534c0();
                            break;
                        case 5:
                            Map map2 = (Map) interfaceC7258o1.mo30534c0();
                            if (map2 == null) {
                                break;
                            } else {
                                c7302r.f49132i = AbstractC7386b.m31276q(map2);
                                break;
                            }
                        case 6:
                            Map map3 = (Map) interfaceC7258o1.mo30534c0();
                            if (map3 == null) {
                                break;
                            } else {
                                c7302r.f49129f = AbstractC7386b.m31276q(map3);
                                break;
                            }
                        case 7:
                            c7302r.f49128e = interfaceC7258o1.mo30530O();
                            break;
                        case '\b':
                            c7302r.f49131h = interfaceC7258o1.mo30529N();
                            break;
                        case '\t':
                            c7302r.f49126c = interfaceC7258o1.mo30530O();
                            break;
                        case '\n':
                            c7302r.f49134k = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (concurrentHashMap7 == null) {
                                concurrentHashMap7 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap7, nextName13);
                            break;
                    }
                }
                c7302r.f49135l = concurrentHashMap7;
                interfaceC7258o1.endObject();
                return c7302r;
            case 20:
                C7304t c7304t = new C7304t();
                interfaceC7258o1.beginObject();
                HashMap hashMap5 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName14 = interfaceC7258o1.nextName();
                    nextName14.getClass();
                    switch (nextName14.hashCode()) {
                        case 270207856:
                            if (nextName14.equals("sdk_name")) {
                                z6 = false;
                                break;
                            }
                            z6 = -1;
                            break;
                        case 696101379:
                            if (nextName14.equals("version_patchlevel")) {
                                z6 = true;
                                break;
                            }
                            z6 = -1;
                            break;
                        case 1111241618:
                            if (nextName14.equals("version_major")) {
                                z6 = 2;
                                break;
                            }
                            z6 = -1;
                            break;
                        case 1111483790:
                            if (nextName14.equals("version_minor")) {
                                z6 = 3;
                                break;
                            }
                            z6 = -1;
                            break;
                        default:
                            z6 = -1;
                            break;
                    }
                    switch (z6) {
                        case false:
                            c7304t.f49142a = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            c7304t.f49145d = interfaceC7258o1.mo30528K();
                            break;
                        case true:
                            c7304t.f49143b = interfaceC7258o1.mo30528K();
                            break;
                        case true:
                            c7304t.f49144c = interfaceC7258o1.mo30528K();
                            break;
                        default:
                            if (hashMap5 == null) {
                                hashMap5 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap5, nextName14);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
                c7304t.f49146e = hashMap5;
                return c7304t;
            case 21:
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                interfaceC7258o1.beginObject();
                String str5 = null;
                String str6 = null;
                HashMap hashMap6 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName15 = interfaceC7258o1.nextName();
                    nextName15.getClass();
                    switch (nextName15.hashCode()) {
                        case 3373707:
                            if (nextName15.equals("name")) {
                                z7 = false;
                                break;
                            }
                            z7 = -1;
                            break;
                        case 351608024:
                            if (nextName15.equals("version")) {
                                z7 = true;
                                break;
                            }
                            z7 = -1;
                            break;
                        case 750867693:
                            if (nextName15.equals("packages")) {
                                z7 = 2;
                                break;
                            }
                            z7 = -1;
                            break;
                        case 1487029535:
                            if (nextName15.equals("integrations")) {
                                z7 = 3;
                                break;
                            }
                            z7 = -1;
                            break;
                        default:
                            z7 = -1;
                            break;
                    }
                    switch (z7) {
                        case false:
                            str5 = interfaceC7258o1.nextString();
                            break;
                        case true:
                            str6 = interfaceC7258o1.nextString();
                            break;
                        case true:
                            ArrayList mo30536f02 = interfaceC7258o1.mo30536f0(iLogger, new C7146a(24));
                            if (mo30536f02 == null) {
                                break;
                            } else {
                                arrayList2.addAll(mo30536f02);
                                break;
                            }
                        case true:
                            List list2 = (List) interfaceC7258o1.mo30534c0();
                            if (list2 == null) {
                                break;
                            } else {
                                arrayList3.addAll(list2);
                                break;
                            }
                        default:
                            if (hashMap6 == null) {
                                hashMap6 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap6, nextName15);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
                if (str5 == null) {
                    IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"name\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"name\"", illegalStateException4);
                    throw illegalStateException4;
                }
                if (str6 == null) {
                    IllegalStateException illegalStateException5 = new IllegalStateException("Missing required field \"version\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"version\"", illegalStateException5);
                    throw illegalStateException5;
                }
                C7305u c7305u = new C7305u(str5, str6);
                c7305u.f49149c = new CopyOnWriteArraySet(arrayList2);
                c7305u.f49150d = new CopyOnWriteArraySet(arrayList3);
                c7305u.f49151e = hashMap6;
                return c7305u;
            case 22:
                C7306v c7306v = new C7306v();
                interfaceC7258o1.beginObject();
                HashMap hashMap7 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName16 = interfaceC7258o1.nextName();
                    nextName16.getClass();
                    switch (nextName16.hashCode()) {
                        case -1562235024:
                            if (nextName16.equals("thread_id")) {
                                z8 = false;
                                break;
                            }
                            z8 = -1;
                            break;
                        case -1068784020:
                            if (nextName16.equals("module")) {
                                z8 = true;
                                break;
                            }
                            z8 = -1;
                            break;
                        case 3575610:
                            if (nextName16.equals("type")) {
                                z8 = 2;
                                break;
                            }
                            z8 = -1;
                            break;
                        case 111972721:
                            if (nextName16.equals("value")) {
                                z8 = 3;
                                break;
                            }
                            z8 = -1;
                            break;
                        case 1225089881:
                            if (nextName16.equals("mechanism")) {
                                z8 = 4;
                                break;
                            }
                            z8 = -1;
                            break;
                        case 2055832509:
                            if (nextName16.equals("stacktrace")) {
                                z8 = 5;
                                break;
                            }
                            z8 = -1;
                            break;
                        default:
                            z8 = -1;
                            break;
                    }
                    switch (z8) {
                        case false:
                            c7306v.f49155d = interfaceC7258o1.mo30529N();
                            break;
                        case true:
                            c7306v.f49154c = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            c7306v.f49152a = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            c7306v.f49153b = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            c7306v.f49157f = (C7296o) interfaceC7258o1.mo30527B(iLogger, new C7146a(16));
                            break;
                        case true:
                            c7306v.f49156e = (C7273C) interfaceC7258o1.mo30527B(iLogger, new C7146a(28));
                            break;
                        default:
                            if (hashMap7 == null) {
                                hashMap7 = new HashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, hashMap7, nextName16);
                            break;
                    }
                }
                interfaceC7258o1.endObject();
                c7306v.f49158g = hashMap7;
                return c7306v;
            case 23:
                return new C7307w(interfaceC7258o1.nextString());
            case 24:
                interfaceC7258o1.beginObject();
                String str7 = null;
                String str8 = null;
                HashMap hashMap8 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName17 = interfaceC7258o1.nextName();
                    nextName17.getClass();
                    if (nextName17.equals("name")) {
                        str7 = interfaceC7258o1.nextString();
                    } else if (nextName17.equals("version")) {
                        str8 = interfaceC7258o1.nextString();
                    } else {
                        if (hashMap8 == null) {
                            hashMap8 = new HashMap();
                        }
                        interfaceC7258o1.mo30540o(iLogger, hashMap8, nextName17);
                    }
                }
                interfaceC7258o1.endObject();
                if (str7 == null) {
                    IllegalStateException illegalStateException6 = new IllegalStateException("Missing required field \"name\"");
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"name\"", illegalStateException6);
                    throw illegalStateException6;
                }
                if (str8 != null) {
                    C7308x c7308x = new C7308x(str7, str8);
                    c7308x.f49163c = hashMap8;
                    return c7308x;
                }
                IllegalStateException illegalStateException7 = new IllegalStateException("Missing required field \"version\"");
                iLogger.mo30504f(EnumC7361t2.ERROR, "Missing required field \"version\"", illegalStateException7);
                throw illegalStateException7;
            case 25:
                interfaceC7258o1.beginObject();
                C7309y c7309y = new C7309y();
                ConcurrentHashMap concurrentHashMap8 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName18 = interfaceC7258o1.nextName();
                    nextName18.getClass();
                    switch (nextName18.hashCode()) {
                        case -339173787:
                            if (nextName18.equals("raw_description")) {
                                z9 = false;
                                break;
                            }
                            z9 = -1;
                            break;
                        case 3373707:
                            if (nextName18.equals("name")) {
                                z9 = true;
                                break;
                            }
                            z9 = -1;
                            break;
                        case 351608024:
                            if (nextName18.equals("version")) {
                                z9 = 2;
                                break;
                            }
                            z9 = -1;
                            break;
                        default:
                            z9 = -1;
                            break;
                    }
                    switch (z9) {
                        case false:
                            c7309y.f49166c = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            c7309y.f49164a = interfaceC7258o1.mo30530O();
                            break;
                        case true:
                            c7309y.f49165b = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (concurrentHashMap8 == null) {
                                concurrentHashMap8 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap8, nextName18);
                            break;
                    }
                }
                c7309y.f49167d = concurrentHashMap8;
                interfaceC7258o1.endObject();
                return c7309y;
            case 26:
                interfaceC7258o1.beginObject();
                ConcurrentHashMap concurrentHashMap9 = null;
                Map map4 = null;
                HashMap hashMap9 = null;
                Double d = null;
                Double d2 = null;
                C7307w c7307w = null;
                C7226j3 c7226j3 = null;
                C7226j3 c7226j32 = null;
                String str9 = null;
                String str10 = null;
                EnumC7236l3 enumC7236l3 = null;
                String str11 = null;
                Map map5 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName19 = interfaceC7258o1.nextName();
                    nextName19.getClass();
                    switch (nextName19.hashCode()) {
                        case -2011840976:
                            if (nextName19.equals("span_id")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1757797477:
                            if (nextName19.equals("parent_span_id")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1724546052:
                            if (nextName19.equals("description")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1526966919:
                            if (nextName19.equals("start_timestamp")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1008619738:
                            if (nextName19.equals("origin")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -892481550:
                            if (nextName19.equals("status")) {
                                c3 = 5;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -362243017:
                            if (nextName19.equals("measurements")) {
                                c3 = 6;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3553:
                            if (nextName19.equals("op")) {
                                c3 = 7;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3076010:
                            if (nextName19.equals("data")) {
                                c3 = '\b';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3552281:
                            if (nextName19.equals("tags")) {
                                c3 = '\t';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 55126294:
                            if (nextName19.equals("timestamp")) {
                                c3 = '\n';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1270300245:
                            if (nextName19.equals("trace_id")) {
                                c3 = 11;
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
                            c7226j3 = new C7226j3(interfaceC7258o1.nextString());
                            break;
                        case 1:
                            c7226j32 = (C7226j3) interfaceC7258o1.mo30527B(iLogger, new C7167f(23));
                            break;
                        case 2:
                            str10 = interfaceC7258o1.mo30530O();
                            break;
                        case 3:
                            try {
                                d = interfaceC7258o1.mo30542v();
                                break;
                            } catch (NumberFormatException unused2) {
                                if (interfaceC7258o1.mo30543w(iLogger) == null) {
                                    d = null;
                                    break;
                                } else {
                                    d = Double.valueOf(r7.getTime() / 1000.0d);
                                    break;
                                }
                            }
                        case 4:
                            str11 = interfaceC7258o1.mo30530O();
                            break;
                        case 5:
                            enumC7236l3 = (EnumC7236l3) interfaceC7258o1.mo30527B(iLogger, new C7167f(24));
                            break;
                        case 6:
                            hashMap9 = interfaceC7258o1.mo30531P(iLogger, new C7146a(15));
                            break;
                        case 7:
                            str9 = interfaceC7258o1.mo30530O();
                            break;
                        case '\b':
                            map5 = (Map) interfaceC7258o1.mo30534c0();
                            break;
                        case '\t':
                            map4 = (Map) interfaceC7258o1.mo30534c0();
                            break;
                        case '\n':
                            try {
                                d2 = interfaceC7258o1.mo30542v();
                                break;
                            } catch (NumberFormatException unused3) {
                                if (interfaceC7258o1.mo30543w(iLogger) == null) {
                                    d2 = null;
                                    break;
                                } else {
                                    d2 = Double.valueOf(r7.getTime() / 1000.0d);
                                    break;
                                }
                            }
                        case 11:
                            c7307w = new C7307w(interfaceC7258o1.nextString());
                            break;
                        default:
                            if (concurrentHashMap9 == null) {
                                concurrentHashMap9 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap9, nextName19);
                            break;
                    }
                }
                if (d == null) {
                    throw m31008j("start_timestamp", iLogger);
                }
                if (c7307w == null) {
                    throw m31008j("trace_id", iLogger);
                }
                if (c7226j3 == null) {
                    throw m31008j("span_id", iLogger);
                }
                if (str9 == null) {
                    throw m31008j("op", iLogger);
                }
                if (map4 == null) {
                    map4 = new HashMap();
                }
                Map map6 = map4;
                if (hashMap9 == null) {
                    hashMap9 = new HashMap();
                }
                C7310z c7310z = new C7310z(d, d2, c7307w, c7226j3, c7226j32, str9, str10, enumC7236l3, str11, map6, hashMap9, map5);
                c7310z.f49180m = concurrentHashMap9;
                interfaceC7258o1.endObject();
                return c7310z;
            case 27:
                C7271A c7271a = new C7271A();
                interfaceC7258o1.beginObject();
                ConcurrentHashMap concurrentHashMap10 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName20 = interfaceC7258o1.nextName();
                    nextName20.getClass();
                    switch (nextName20.hashCode()) {
                        case -1641491184:
                            if (nextName20.equals("post_context")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1443345323:
                            if (nextName20.equals("image_addr")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1184392185:
                            if (nextName20.equals("in_app")) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1113875953:
                            if (nextName20.equals("raw_function")) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1102671691:
                            if (nextName20.equals("lineno")) {
                                c4 = 4;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1068784020:
                            if (nextName20.equals("module")) {
                                c4 = 5;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1052618729:
                            if (nextName20.equals("native")) {
                                c4 = 6;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -887523944:
                            if (nextName20.equals("symbol")) {
                                c4 = 7;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -807062458:
                            if (nextName20.equals("package")) {
                                c4 = '\b';
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -734768633:
                            if (nextName20.equals("filename")) {
                                c4 = '\t';
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -330260936:
                            if (nextName20.equals("symbol_addr")) {
                                c4 = '\n';
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3327275:
                            if (nextName20.equals("lock")) {
                                c4 = 11;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3612204:
                            if (nextName20.equals("vars")) {
                                c4 = '\f';
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 94842689:
                            if (nextName20.equals("colno")) {
                                c4 = '\r';
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 410194178:
                            if (nextName20.equals("instruction_addr")) {
                                c4 = 14;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 822688787:
                            if (nextName20.equals("pre_context")) {
                                c4 = 15;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 868820273:
                            if (nextName20.equals("addr_mode")) {
                                c4 = 16;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1116694660:
                            if (nextName20.equals("context_line")) {
                                c4 = 17;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1380938712:
                            if (nextName20.equals("function")) {
                                c4 = 18;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1713445842:
                            if (nextName20.equals("abs_path")) {
                                c4 = 19;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1874684019:
                            if (nextName20.equals("platform")) {
                                c4 = 20;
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
                            c7271a.f48921b = (List) interfaceC7258o1.mo30534c0();
                            break;
                        case 1:
                            c7271a.f48934o = interfaceC7258o1.mo30530O();
                            break;
                        case 2:
                            c7271a.f48930k = interfaceC7258o1.mo30544y();
                            break;
                        case 3:
                            c7271a.f48940u = interfaceC7258o1.mo30530O();
                            break;
                        case 4:
                            c7271a.f48926g = interfaceC7258o1.mo30528K();
                            break;
                        case 5:
                            c7271a.f48925f = interfaceC7258o1.mo30530O();
                            break;
                        case 6:
                            c7271a.f48932m = interfaceC7258o1.mo30544y();
                            break;
                        case 7:
                            c7271a.f48938s = interfaceC7258o1.mo30530O();
                            break;
                        case '\b':
                            c7271a.f48931l = interfaceC7258o1.mo30530O();
                            break;
                        case '\t':
                            c7271a.f48923d = interfaceC7258o1.mo30530O();
                            break;
                        case '\n':
                            c7271a.f48935p = interfaceC7258o1.mo30530O();
                            break;
                        case 11:
                            c7271a.f48941v = (C7384u2) interfaceC7258o1.mo30527B(iLogger, new C7167f(12));
                            break;
                        case '\f':
                            c7271a.f48922c = (Map) interfaceC7258o1.mo30534c0();
                            break;
                        case '\r':
                            c7271a.f48927h = interfaceC7258o1.mo30528K();
                            break;
                        case 14:
                            c7271a.f48936q = interfaceC7258o1.mo30530O();
                            break;
                        case 15:
                            c7271a.f48920a = (List) interfaceC7258o1.mo30534c0();
                            break;
                        case 16:
                            c7271a.f48937r = interfaceC7258o1.mo30530O();
                            break;
                        case 17:
                            c7271a.f48929j = interfaceC7258o1.mo30530O();
                            break;
                        case 18:
                            c7271a.f48924e = interfaceC7258o1.mo30530O();
                            break;
                        case 19:
                            c7271a.f48928i = interfaceC7258o1.mo30530O();
                            break;
                        case 20:
                            c7271a.f48933n = interfaceC7258o1.mo30530O();
                            break;
                        default:
                            if (concurrentHashMap10 == null) {
                                concurrentHashMap10 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap10, nextName20);
                            break;
                    }
                }
                c7271a.f48939t = concurrentHashMap10;
                interfaceC7258o1.endObject();
                return c7271a;
            case 28:
                C7273C c7273c = new C7273C();
                interfaceC7258o1.beginObject();
                ConcurrentHashMap concurrentHashMap11 = null;
                while (interfaceC7258o1.peek() == EnumC7412b.NAME) {
                    String nextName21 = interfaceC7258o1.nextName();
                    nextName21.getClass();
                    switch (nextName21.hashCode()) {
                        case -1266514778:
                            if (nextName21.equals("frames")) {
                                z10 = false;
                                break;
                            }
                            z10 = -1;
                            break;
                        case -1010705206:
                            if (nextName21.equals("instruction_addr_adjustment")) {
                                z10 = true;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 78226992:
                            if (nextName21.equals("registers")) {
                                z10 = 2;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 284874180:
                            if (nextName21.equals("snapshot")) {
                                z10 = 3;
                                break;
                            }
                            z10 = -1;
                            break;
                        default:
                            z10 = -1;
                            break;
                    }
                    switch (z10) {
                        case false:
                            c7273c.f48942a = interfaceC7258o1.mo30536f0(iLogger, new C7146a(27));
                            break;
                        case true:
                            c7273c.f48945d = (EnumC7272B) interfaceC7258o1.mo30527B(iLogger, new C7146a(29));
                            break;
                        case true:
                            c7273c.f48943b = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                            break;
                        case true:
                            c7273c.f48944c = interfaceC7258o1.mo30544y();
                            break;
                        default:
                            if (concurrentHashMap11 == null) {
                                concurrentHashMap11 = new ConcurrentHashMap();
                            }
                            interfaceC7258o1.mo30540o(iLogger, concurrentHashMap11, nextName21);
                            break;
                    }
                }
                c7273c.f48946e = concurrentHashMap11;
                interfaceC7258o1.endObject();
                return c7273c;
            default:
                return EnumC7272B.valueOf(interfaceC7258o1.nextString().toUpperCase(Locale.ROOT));
        }
    }
}
