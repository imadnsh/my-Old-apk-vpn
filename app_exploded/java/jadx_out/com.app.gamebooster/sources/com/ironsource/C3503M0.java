package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.ironsource.M0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3503M0 {

    /* renamed from: p */
    private static final int f28909p = -1;

    /* renamed from: a */
    private final IronSource.EnumC5137a f28910a;

    /* renamed from: b */
    private final b f28911b;

    /* renamed from: c */
    private InterfaceC3485L0 f28912c;

    /* renamed from: d */
    private final AbstractC3308B3 f28913d;

    /* renamed from: e */
    public C5254q9 f28914e;

    /* renamed from: f */
    public C3568Pb f28915f;

    /* renamed from: g */
    public C3339Cg f28916g;

    /* renamed from: h */
    public C5064j2 f28917h;

    /* renamed from: i */
    public C3520N f28918i;

    /* renamed from: j */
    public C3411Gg f28919j;

    /* renamed from: k */
    public C5239pd f28920k;

    /* renamed from: l */
    private Map<EnumC3449J0, a> f28921l;

    /* renamed from: m */
    private Map<EnumC3449J0, a> f28922m;

    /* renamed from: n */
    private Map<EnumC3449J0, a> f28923n;

    /* renamed from: o */
    private Map<EnumC3449J0, a> f28924o;

    /* renamed from: com.ironsource.M0$a */
    public static class a {

        /* renamed from: a */
        private final int f28925a;

        /* renamed from: b */
        private final int f28926b;

        public a(EnumC3544O5 enumC3544O5, EnumC3544O5 enumC3544O52) {
            if (enumC3544O5 != null) {
                this.f28925a = enumC3544O5.m19232c();
            } else {
                this.f28925a = -1;
            }
            if (enumC3544O52 != null) {
                this.f28926b = enumC3544O52.m19232c();
            } else {
                this.f28926b = -1;
            }
        }

        /* renamed from: a */
        public int m18991a(b bVar) {
            return b.MEDIATION.equals(bVar) ? this.f28925a : this.f28926b;
        }
    }

    /* renamed from: com.ironsource.M0$b */
    public enum b {
        MEDIATION,
        PROVIDER
    }

    public C3503M0(IronSource.EnumC5137a enumC5137a, b bVar, InterfaceC3485L0 interfaceC3485L0) {
        this(enumC5137a, bVar, interfaceC3485L0, m18982a(enumC5137a));
    }

    /* renamed from: a */
    private static AbstractC3308B3 m18982a(IronSource.EnumC5137a enumC5137a) {
        return enumC5137a.equals(IronSource.EnumC5137a.REWARDED_VIDEO) ? C3301Ae.m17652i() : C3745Z9.m20353i();
    }

    /* renamed from: d */
    private void m18983d() {
        HashMap hashMap = new HashMap();
        this.f28924o = hashMap;
        hashMap.put(EnumC3449J0.INIT_STARTED, new a(EnumC3544O5.f29218R6, null));
        this.f28924o.put(EnumC3449J0.INIT_ENDED, new a(EnumC3544O5.f29226S6, null));
        this.f28924o.put(EnumC3449J0.PLACEMENT_CAPPED, new a(EnumC3544O5.f29494y3, null));
        this.f28924o.put(EnumC3449J0.AUCTION_REQUEST, new a(EnumC3544O5.f29502z3, null));
        this.f28924o.put(EnumC3449J0.AUCTION_SUCCESS, new a(EnumC3544O5.f29087B3, null));
        Map<EnumC3449J0, a> map = this.f28924o;
        EnumC3449J0 enumC3449J0 = EnumC3449J0.AUCTION_FAILED;
        EnumC3544O5 enumC3544O5 = EnumC3544O5.f29079A3;
        map.put(enumC3449J0, new a(enumC3544O5, null));
        this.f28924o.put(EnumC3449J0.AUCTION_FAILED_NO_CANDIDATES, new a(enumC3544O5, null));
        this.f28924o.put(EnumC3449J0.AUCTION_REQUEST_WATERFALL, new a(EnumC3544O5.f29103D3, null));
        this.f28924o.put(EnumC3449J0.AUCTION_RESULT_WATERFALL, new a(EnumC3544O5.f29111E3, null));
        this.f28924o.put(EnumC3449J0.INIT_SUCCESS, new a(null, null));
        this.f28924o.put(EnumC3449J0.INIT_FAILED, new a(null, null));
        this.f28924o.put(EnumC3449J0.AD_OPENED, new a(EnumC3544O5.f29462u3, EnumC3544O5.f29385l3));
        this.f28924o.put(EnumC3449J0.AD_CLICKED, new a(EnumC3544O5.f29454t3, EnumC3544O5.f29376k3));
        this.f28924o.put(EnumC3449J0.LOAD_AD, new a(EnumC3544O5.f29340g3, EnumC3544O5.f29349h3));
        this.f28924o.put(EnumC3449J0.LOAD_AD_SUCCESS, new a(EnumC3544O5.f29438r3, EnumC3544O5.f29358i3));
        this.f28924o.put(EnumC3449J0.LOAD_AD_FAILED_WITH_REASON, new a(EnumC3544O5.f29446s3, EnumC3544O5.f29470v3));
        this.f28924o.put(EnumC3449J0.LOAD_AD_NO_FILL, new a(null, EnumC3544O5.f29486x3));
        this.f28924o.put(EnumC3449J0.AD_FORMAT_CAPPED, new a(EnumC3544O5.f29095C3, null));
        Map<EnumC3449J0, a> map2 = this.f28924o;
        EnumC3449J0 enumC3449J02 = EnumC3449J0.COLLECT_TOKEN;
        EnumC3544O5 enumC3544O52 = EnumC3544O5.f29119F3;
        EnumC3544O5 enumC3544O53 = EnumC3544O5.f29394m3;
        map2.put(enumC3449J02, new a(enumC3544O52, enumC3544O53));
        this.f28924o.put(EnumC3449J0.COLLECT_TOKENS_COMPLETED, new a(EnumC3544O5.f29127G3, null));
        this.f28924o.put(EnumC3449J0.COLLECT_TOKENS_FAILED, new a(EnumC3544O5.f29135H3, null));
        this.f28924o.put(EnumC3449J0.INSTANCE_COLLECT_TOKEN, new a(enumC3544O53, null));
        Map<EnumC3449J0, a> map3 = this.f28924o;
        EnumC3449J0 enumC3449J03 = EnumC3449J0.INSTANCE_COLLECT_TOKEN_SUCCESS;
        EnumC3544O5 enumC3544O54 = EnumC3544O5.f29403n3;
        map3.put(enumC3449J03, new a(enumC3544O54, enumC3544O54));
        Map<EnumC3449J0, a> map4 = this.f28924o;
        EnumC3449J0 enumC3449J04 = EnumC3449J0.INSTANCE_COLLECT_TOKEN_FAILED;
        EnumC3544O5 enumC3544O55 = EnumC3544O5.f29412o3;
        map4.put(enumC3449J04, new a(enumC3544O55, enumC3544O55));
        Map<EnumC3449J0, a> map5 = this.f28924o;
        EnumC3449J0 enumC3449J05 = EnumC3449J0.INSTANCE_COLLECT_TOKEN_TIMED_OUT;
        EnumC3544O5 enumC3544O56 = EnumC3544O5.f29421p3;
        map5.put(enumC3449J05, new a(enumC3544O56, enumC3544O56));
        this.f28924o.put(EnumC3449J0.DESTROY_AD, new a(EnumC3544O5.f29430q3, EnumC3544O5.f29478w3));
        this.f28924o.put(EnumC3449J0.TROUBLESHOOT_ILR_REVENUE, new a(EnumC3544O5.f29122F6, null));
        Map<EnumC3449J0, a> map6 = this.f28924o;
        EnumC3449J0 enumC3449J06 = EnumC3449J0.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING;
        EnumC3544O5 enumC3544O57 = EnumC3544O5.f29130G6;
        map6.put(enumC3449J06, new a(enumC3544O57, enumC3544O57));
        Map<EnumC3449J0, a> map7 = this.f28924o;
        EnumC3449J0 enumC3449J07 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS;
        EnumC3544O5 enumC3544O58 = EnumC3544O5.f29146I6;
        map7.put(enumC3449J07, new a(enumC3544O58, enumC3544O58));
        Map<EnumC3449J0, a> map8 = this.f28924o;
        EnumC3449J0 enumC3449J08 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_FAILED;
        EnumC3544O5 enumC3544O59 = EnumC3544O5.f29154J6;
        map8.put(enumC3449J08, new a(enumC3544O59, enumC3544O59));
        Map<EnumC3449J0, a> map9 = this.f28924o;
        EnumC3449J0 enumC3449J09 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS;
        EnumC3544O5 enumC3544O510 = EnumC3544O5.f29162K6;
        map9.put(enumC3449J09, new a(enumC3544O510, enumC3544O510));
        Map<EnumC3449J0, a> map10 = this.f28924o;
        EnumC3449J0 enumC3449J010 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED;
        EnumC3544O5 enumC3544O511 = EnumC3544O5.f29170L6;
        map10.put(enumC3449J010, new a(enumC3544O511, enumC3544O511));
        Map<EnumC3449J0, a> map11 = this.f28924o;
        EnumC3449J0 enumC3449J011 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS;
        EnumC3544O5 enumC3544O512 = EnumC3544O5.f29178M6;
        map11.put(enumC3449J011, new a(enumC3544O512, enumC3544O512));
        Map<EnumC3449J0, a> map12 = this.f28924o;
        EnumC3449J0 enumC3449J012 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED;
        EnumC3544O5 enumC3544O513 = EnumC3544O5.f29186N6;
        map12.put(enumC3449J012, new a(enumC3544O513, enumC3544O513));
        Map<EnumC3449J0, a> map13 = this.f28924o;
        EnumC3449J0 enumC3449J013 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_TIMEOUT;
        EnumC3544O5 enumC3544O514 = EnumC3544O5.f29202P6;
        map13.put(enumC3449J013, new a(enumC3544O514, enumC3544O514));
        Map<EnumC3449J0, a> map14 = this.f28924o;
        EnumC3449J0 enumC3449J014 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_OPENED;
        EnumC3544O5 enumC3544O515 = EnumC3544O5.f29210Q6;
        map14.put(enumC3449J014, new a(enumC3544O515, enumC3544O515));
        Map<EnumC3449J0, a> map15 = this.f28924o;
        EnumC3449J0 enumC3449J015 = EnumC3449J0.TROUBLESHOOT_INTERNAL_ERROR;
        EnumC3544O5 enumC3544O516 = EnumC3544O5.f29194O6;
        map15.put(enumC3449J015, new a(enumC3544O516, enumC3544O516));
        Map<EnumC3449J0, a> map16 = this.f28924o;
        EnumC3449J0 enumC3449J016 = EnumC3449J0.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR;
        EnumC3544O5 enumC3544O517 = EnumC3544O5.f29250V6;
        map16.put(enumC3449J016, new a(enumC3544O517, enumC3544O517));
        Map<EnumC3449J0, a> map17 = this.f28924o;
        EnumC3449J0 enumC3449J017 = EnumC3449J0.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR;
        EnumC3544O5 enumC3544O518 = EnumC3544O5.f29258W6;
        map17.put(enumC3449J017, new a(enumC3544O518, enumC3544O518));
        this.f28924o.put(EnumC3449J0.TROUBLESHOOT_NOTIFICATION_ERROR, new a(EnumC3544O5.f29242U6, null));
    }

    /* renamed from: b */
    public void m18987b() {
        m18988c();
        m18989e();
        m18984a();
        m18983d();
    }

    /* renamed from: c */
    public void m18988c() {
        HashMap hashMap = new HashMap();
        this.f28921l = hashMap;
        hashMap.put(EnumC3449J0.INIT_STARTED, new a(EnumC3544O5.f29113E5, null));
        this.f28921l.put(EnumC3449J0.INIT_ENDED, new a(EnumC3544O5.f29121F5, null));
        this.f28921l.put(EnumC3449J0.SESSION_CAPPED, new a(null, EnumC3544O5.f29245V1));
        this.f28921l.put(EnumC3449J0.PLACEMENT_CAPPED, new a(EnumC3544O5.f29237U1, null));
        this.f28921l.put(EnumC3449J0.CHECK_PLACEMENT_CAPPED, new a(EnumC3544O5.f29468v1, null));
        this.f28921l.put(EnumC3449J0.AUCTION_REQUEST, new a(EnumC3544O5.f29329f1, null));
        this.f28921l.put(EnumC3449J0.AUCTION_SUCCESS, new a(EnumC3544O5.f29173M1, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_AUCTION_ROUND_ENDED, new a(EnumC3544O5.f29185N5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_AUCTION_ROUND_INVALID, new a(EnumC3544O5.f29193O5, null));
        Map<EnumC3449J0, a> map = this.f28921l;
        EnumC3449J0 enumC3449J0 = EnumC3449J0.AUCTION_FAILED;
        EnumC3544O5 enumC3544O5 = EnumC3544O5.f29165L1;
        map.put(enumC3449J0, new a(enumC3544O5, null));
        this.f28921l.put(EnumC3449J0.AUCTION_FAILED_NO_CANDIDATES, new a(enumC3544O5, null));
        this.f28921l.put(EnumC3449J0.AUCTION_REQUEST_WATERFALL, new a(EnumC3544O5.f29197P1, null));
        this.f28921l.put(EnumC3449J0.AUCTION_RESULT_WATERFALL, new a(EnumC3544O5.f29205Q1, null));
        this.f28921l.put(EnumC3449J0.INIT_SUCCESS, new a(null, null));
        this.f28921l.put(EnumC3449J0.INIT_FAILED, new a(null, null));
        this.f28921l.put(EnumC3449J0.AD_OPENED, new a(null, EnumC3544O5.f29374k1));
        this.f28921l.put(EnumC3449J0.AD_CLOSED, new a(EnumC3544O5.f29492y1, EnumC3544O5.f29109E1));
        this.f28921l.put(EnumC3449J0.AD_CLICKED, new a(EnumC3544O5.f29500z1, EnumC3544O5.f29383l1));
        this.f28921l.put(EnumC3449J0.AD_INFO_CHANGED, new a(EnumC3544O5.f29077A1, null));
        this.f28921l.put(EnumC3449J0.LOAD_AD, new a(EnumC3544O5.f29338g1, EnumC3544O5.f29347h1));
        this.f28921l.put(EnumC3449J0.LOAD_AD_SUCCESS, new a(EnumC3544O5.f29365j1, EnumC3544O5.f29356i1));
        this.f28921l.put(EnumC3449J0.LOAD_AD_FAILED_WITH_REASON, new a(EnumC3544O5.f29476w1, EnumC3544O5.f29085B1));
        this.f28921l.put(EnumC3449J0.LOAD_AD_NO_FILL, new a(null, EnumC3544O5.f29157K1));
        this.f28921l.put(EnumC3449J0.SHOW_AD, new a(EnumC3544O5.f29436r1, EnumC3544O5.f29093C1));
        this.f28921l.put(EnumC3449J0.SHOW_AD_FAILED, new a(EnumC3544O5.f29484x1, EnumC3544O5.f29101D1));
        this.f28921l.put(EnumC3449J0.AD_FORMAT_CAPPED, new a(EnumC3544O5.f29181N1, null));
        this.f28921l.put(EnumC3449J0.AD_UNIT_CAPPED, new a(EnumC3544O5.f29189O1, null));
        this.f28921l.put(EnumC3449J0.COLLECT_TOKEN, new a(EnumC3544O5.f29213R1, null));
        this.f28921l.put(EnumC3449J0.COLLECT_TOKENS_COMPLETED, new a(EnumC3544O5.f29221S1, null));
        this.f28921l.put(EnumC3449J0.COLLECT_TOKENS_FAILED, new a(EnumC3544O5.f29229T1, null));
        this.f28921l.put(EnumC3449J0.INSTANCE_COLLECT_TOKEN, new a(EnumC3544O5.f29392m1, null));
        this.f28921l.put(EnumC3449J0.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(EnumC3544O5.f29401n1, null));
        this.f28921l.put(EnumC3449J0.INSTANCE_COLLECT_TOKEN_FAILED, new a(EnumC3544O5.f29410o1, null));
        this.f28921l.put(EnumC3449J0.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(EnumC3544O5.f29419p1, null));
        this.f28921l.put(EnumC3449J0.AD_READY_TRUE, new a(EnumC3544O5.f29444s1, null));
        this.f28921l.put(EnumC3449J0.AD_READY_FALSE, new a(EnumC3544O5.f29452t1, null));
        this.f28921l.put(EnumC3449J0.OPERATIONAL_LOAD_AD, new a(EnumC3544O5.f29277Z1, null));
        this.f28921l.put(EnumC3449J0.OPERATIONAL_LOAD_SUCCESS, new a(EnumC3544O5.f29285a2, null));
        this.f28921l.put(EnumC3449J0.OPERATIONAL_LOAD_FAILED, new a(EnumC3544O5.f29294b2, null));
        this.f28921l.put(EnumC3449J0.OPERATIONAL_SET_CONFIGURATIONS, new a(EnumC3544O5.f29428q1, null));
        this.f28921l.put(EnumC3449J0.PRELOAD_ADUNIT_INITIATED, new a(EnumC3544O5.f29303c2, null));
        this.f28921l.put(EnumC3449J0.PRELOAD_ADUNIT_FAILED, new a(EnumC3544O5.f29312d2, null));
        this.f28921l.put(EnumC3449J0.PRELOAD_ADUNIT_LOAD_SUCCESS, new a(EnumC3544O5.f29321e2, null));
        Map<EnumC3449J0, a> map2 = this.f28921l;
        EnumC3449J0 enumC3449J02 = EnumC3449J0.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING;
        EnumC3544O5 enumC3544O52 = EnumC3544O5.f29351h5;
        map2.put(enumC3449J02, new a(enumC3544O52, enumC3544O52));
        Map<EnumC3449J0, a> map3 = this.f28921l;
        EnumC3449J0 enumC3449J03 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS;
        EnumC3544O5 enumC3544O53 = EnumC3544O5.f29369j5;
        map3.put(enumC3449J03, new a(enumC3544O53, enumC3544O53));
        Map<EnumC3449J0, a> map4 = this.f28921l;
        EnumC3449J0 enumC3449J04 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_FAILED;
        EnumC3544O5 enumC3544O54 = EnumC3544O5.f29378k5;
        map4.put(enumC3449J04, new a(enumC3544O54, enumC3544O54));
        Map<EnumC3449J0, a> map5 = this.f28921l;
        EnumC3449J0 enumC3449J05 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS;
        EnumC3544O5 enumC3544O55 = EnumC3544O5.f29387l5;
        map5.put(enumC3449J05, new a(enumC3544O55, enumC3544O55));
        Map<EnumC3449J0, a> map6 = this.f28921l;
        EnumC3449J0 enumC3449J06 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED;
        EnumC3544O5 enumC3544O56 = EnumC3544O5.f29396m5;
        map6.put(enumC3449J06, new a(enumC3544O56, enumC3544O56));
        Map<EnumC3449J0, a> map7 = this.f28921l;
        EnumC3449J0 enumC3449J07 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS;
        EnumC3544O5 enumC3544O57 = EnumC3544O5.f29405n5;
        map7.put(enumC3449J07, new a(enumC3544O57, enumC3544O57));
        Map<EnumC3449J0, a> map8 = this.f28921l;
        EnumC3449J0 enumC3449J08 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED;
        EnumC3544O5 enumC3544O58 = EnumC3544O5.f29414o5;
        map8.put(enumC3449J08, new a(enumC3544O58, enumC3544O58));
        Map<EnumC3449J0, a> map9 = this.f28921l;
        EnumC3449J0 enumC3449J09 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED;
        EnumC3544O5 enumC3544O59 = EnumC3544O5.f29440r5;
        map9.put(enumC3449J09, new a(enumC3544O59, enumC3544O59));
        Map<EnumC3449J0, a> map10 = this.f28921l;
        EnumC3449J0 enumC3449J010 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_CLOSED;
        EnumC3544O5 enumC3544O510 = EnumC3544O5.f29448s5;
        map10.put(enumC3449J010, new a(enumC3544O510, enumC3544O510));
        Map<EnumC3449J0, a> map11 = this.f28921l;
        EnumC3449J0 enumC3449J011 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_TIMEOUT;
        EnumC3544O5 enumC3544O511 = EnumC3544O5.f29432q5;
        map11.put(enumC3449J011, new a(enumC3544O511, enumC3544O511));
        Map<EnumC3449J0, a> map12 = this.f28921l;
        EnumC3449J0 enumC3449J012 = EnumC3449J0.TROUBLESHOOT_INTERNAL_ERROR;
        EnumC3544O5 enumC3544O512 = EnumC3544O5.f29423p5;
        map12.put(enumC3449J012, new a(enumC3544O512, enumC3544O512));
        Map<EnumC3449J0, a> map13 = this.f28921l;
        EnumC3449J0 enumC3449J013 = EnumC3449J0.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR;
        EnumC3544O5 enumC3544O513 = EnumC3544O5.f29250V6;
        map13.put(enumC3449J013, new a(enumC3544O513, enumC3544O513));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_LOAD_GRACE_RESOLVED, new a(EnumC3544O5.f29389l7, null));
        Map<EnumC3449J0, a> map14 = this.f28921l;
        EnumC3449J0 enumC3449J014 = EnumC3449J0.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR;
        EnumC3544O5 enumC3544O514 = EnumC3544O5.f29258W6;
        map14.put(enumC3449J014, new a(enumC3544O514, enumC3544O514));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_NOTIFICATION_ERROR, new a(EnumC3544O5.f29137H5, null));
        Map<EnumC3449J0, a> map15 = this.f28921l;
        EnumC3449J0 enumC3449J015 = EnumC3449J0.TROUBLESHOOT_AD_EXPIRED;
        EnumC3544O5 enumC3544O515 = EnumC3544O5.f29161K5;
        map15.put(enumC3449J015, new a(enumC3544O515, enumC3544O515));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_LOAD, new a(EnumC3544O5.f29264X4, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_LOAD_WHILE_LOADED, new a(EnumC3544O5.f29472v5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_LOAD_SUCCESS, new a(EnumC3544O5.f29288a5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_LOAD_FAILED, new a(EnumC3544O5.f29488x5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_SHOW, new a(EnumC3544O5.f29456t5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_SHOW_SUCCESS, new a(EnumC3544O5.f29504z5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_SHOW_FAILED, new a(EnumC3544O5.f29081A5, null));
        Map<EnumC3449J0, a> map16 = this.f28921l;
        EnumC3449J0 enumC3449J016 = EnumC3449J0.TROUBLESHOOT_ILLEGAL_STATE;
        EnumC3544O5 enumC3544O516 = EnumC3544O5.f29496y5;
        map16.put(enumC3449J016, new a(enumC3544O516, enumC3544O516));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_AD_INFO_CHANGED, new a(EnumC3544O5.f29480w5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_DESTROY_INSTANCES_READY_TO_SHOW, new a(EnumC3544O5.f29297b5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_ILR_REVENUE, new a(EnumC3544O5.f29315d5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_SHOW_RECOVERY_INITIATED, new a(EnumC3544O5.f29306c5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_ILR_SUBSCRIBE, new a(EnumC3544O5.f29324e5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_ILR_UNSUBSCRIBE, new a(EnumC3544O5.f29333f5, null));
        this.f28921l.put(EnumC3449J0.TROUBLESHOOT_ILR_REVENUE_INSTANCE, new a(EnumC3544O5.f29342g5, null));
    }

    /* renamed from: e */
    public void m18989e() {
        HashMap hashMap = new HashMap();
        this.f28922m = hashMap;
        hashMap.put(EnumC3449J0.INIT_STARTED, new a(EnumC3544O5.f29120F4, null));
        this.f28922m.put(EnumC3449J0.INIT_ENDED, new a(EnumC3544O5.f29128G4, null));
        this.f28922m.put(EnumC3449J0.SESSION_CAPPED, new a(null, EnumC3544O5.f29236U0));
        this.f28922m.put(EnumC3449J0.PLACEMENT_CAPPED, new a(EnumC3544O5.f29228T0, null));
        this.f28922m.put(EnumC3449J0.CHECK_PLACEMENT_CAPPED, new a(EnumC3544O5.f29391m0, null));
        this.f28922m.put(EnumC3449J0.AUCTION_REQUEST, new a(EnumC3544O5.f29156K0, null));
        this.f28922m.put(EnumC3449J0.AUCTION_SUCCESS, new a(EnumC3544O5.f29172M0, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_AUCTION_ROUND_ENDED, new a(EnumC3544O5.f29248V4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_AUCTION_ROUND_INVALID, new a(EnumC3544O5.f29256W4, null));
        Map<EnumC3449J0, a> map = this.f28922m;
        EnumC3449J0 enumC3449J0 = EnumC3449J0.AUCTION_FAILED;
        EnumC3544O5 enumC3544O5 = EnumC3544O5.f29164L0;
        map.put(enumC3449J0, new a(enumC3544O5, null));
        this.f28922m.put(EnumC3449J0.AUCTION_FAILED_NO_CANDIDATES, new a(enumC3544O5, null));
        this.f28922m.put(EnumC3449J0.AUCTION_REQUEST_WATERFALL, new a(EnumC3544O5.f29188O0, null));
        this.f28922m.put(EnumC3449J0.AUCTION_RESULT_WATERFALL, new a(EnumC3544O5.f29196P0, null));
        this.f28922m.put(EnumC3449J0.INIT_SUCCESS, new a(null, null));
        this.f28922m.put(EnumC3449J0.INIT_FAILED, new a(null, null));
        this.f28922m.put(EnumC3449J0.AD_VISIBLE, new a(null, EnumC3544O5.f29084B0));
        this.f28922m.put(EnumC3449J0.AD_OPENED, new a(null, EnumC3544O5.f29292b0));
        this.f28922m.put(EnumC3449J0.AD_CLOSED, new a(null, EnumC3544O5.f29491y0));
        this.f28922m.put(EnumC3449J0.AD_STARTED, new a(null, EnumC3544O5.f29499z0));
        this.f28922m.put(EnumC3449J0.AD_ENDED, new a(null, EnumC3544O5.f29076A0));
        this.f28922m.put(EnumC3449J0.AD_CLICKED, new a(EnumC3544O5.f29435r0, EnumC3544O5.f29301c0));
        this.f28922m.put(EnumC3449J0.AD_INFO_CHANGED, new a(EnumC3544O5.f29443s0, null));
        this.f28922m.put(EnumC3449J0.AD_REWARDED, new a(null, EnumC3544O5.f29310d0));
        this.f28922m.put(EnumC3449J0.AD_AVAILABILITY_CHANGED_TRUE, new a(EnumC3544O5.f29409o0, EnumC3544O5.f29092C0));
        this.f28922m.put(EnumC3449J0.AD_AVAILABILITY_CHANGED_FALSE, new a(EnumC3544O5.f29418p0, EnumC3544O5.f29100D0));
        this.f28922m.put(EnumC3449J0.LOAD_AD, new a(EnumC3544O5.f29259X, EnumC3544O5.f29267Y));
        this.f28922m.put(EnumC3449J0.LOAD_AD_SUCCESS, new a(EnumC3544O5.f29283a0, EnumC3544O5.f29275Z));
        this.f28922m.put(EnumC3449J0.LOAD_AD_FAILED, new a(null, EnumC3544O5.f29467v0));
        this.f28922m.put(EnumC3449J0.LOAD_AD_FAILED_WITH_REASON, new a(EnumC3544O5.f29148J0, EnumC3544O5.f29132H0));
        this.f28922m.put(EnumC3449J0.LOAD_AD_NO_FILL, new a(null, EnumC3544O5.f29140I0));
        this.f28922m.put(EnumC3449J0.SHOW_AD, new a(EnumC3544O5.f29364j0, EnumC3544O5.f29475w0));
        this.f28922m.put(EnumC3449J0.SHOW_AD_CHANCE, new a(null, EnumC3544O5.f29108E0));
        this.f28922m.put(EnumC3449J0.SHOW_AD_FAILED, new a(EnumC3544O5.f29427q0, EnumC3544O5.f29483x0));
        this.f28922m.put(EnumC3449J0.AD_FORMAT_CAPPED, new a(EnumC3544O5.f29180N0, null));
        this.f28922m.put(EnumC3449J0.COLLECT_TOKEN, new a(EnumC3544O5.f29204Q0, null));
        this.f28922m.put(EnumC3449J0.COLLECT_TOKENS_COMPLETED, new a(EnumC3544O5.f29212R0, null));
        this.f28922m.put(EnumC3449J0.COLLECT_TOKENS_FAILED, new a(EnumC3544O5.f29220S0, null));
        this.f28922m.put(EnumC3449J0.INSTANCE_COLLECT_TOKEN, new a(EnumC3544O5.f29319e0, null));
        Map<EnumC3449J0, a> map2 = this.f28922m;
        EnumC3449J0 enumC3449J02 = EnumC3449J0.INSTANCE_COLLECT_TOKEN_SUCCESS;
        EnumC3544O5 enumC3544O52 = EnumC3544O5.f29328f0;
        map2.put(enumC3449J02, new a(enumC3544O52, enumC3544O52));
        Map<EnumC3449J0, a> map3 = this.f28922m;
        EnumC3449J0 enumC3449J03 = EnumC3449J0.INSTANCE_COLLECT_TOKEN_FAILED;
        EnumC3544O5 enumC3544O53 = EnumC3544O5.f29337g0;
        map3.put(enumC3449J03, new a(enumC3544O53, enumC3544O53));
        Map<EnumC3449J0, a> map4 = this.f28922m;
        EnumC3449J0 enumC3449J04 = EnumC3449J0.INSTANCE_COLLECT_TOKEN_TIMED_OUT;
        EnumC3544O5 enumC3544O54 = EnumC3544O5.f29346h0;
        map4.put(enumC3449J04, new a(enumC3544O54, enumC3544O54));
        this.f28922m.put(EnumC3449J0.AD_READY_TRUE, new a(EnumC3544O5.f29451t0, null));
        this.f28922m.put(EnumC3449J0.AD_READY_FALSE, new a(EnumC3544O5.f29459u0, null));
        this.f28922m.put(EnumC3449J0.OPERATIONAL_LOAD_AD, new a(EnumC3544O5.f29268Y0, null));
        this.f28922m.put(EnumC3449J0.OPERATIONAL_LOAD_SUCCESS, new a(EnumC3544O5.f29276Z0, null));
        this.f28922m.put(EnumC3449J0.OPERATIONAL_LOAD_FAILED, new a(EnumC3544O5.f29284a1, null));
        this.f28922m.put(EnumC3449J0.OPERATIONAL_SET_CONFIGURATIONS, new a(EnumC3544O5.f29355i0, null));
        this.f28922m.put(EnumC3449J0.OPERATIONAL_GET_REWARD, new a(EnumC3544O5.f29293b1, null));
        this.f28922m.put(EnumC3449J0.PRELOAD_ADUNIT_INITIATED, new a(EnumC3544O5.f29302c1, null));
        this.f28922m.put(EnumC3449J0.PRELOAD_ADUNIT_FAILED, new a(EnumC3544O5.f29311d1, null));
        this.f28922m.put(EnumC3449J0.PRELOAD_ADUNIT_LOAD_SUCCESS, new a(EnumC3544O5.f29320e1, null));
        Map<EnumC3449J0, a> map5 = this.f28922m;
        EnumC3449J0 enumC3449J05 = EnumC3449J0.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING;
        EnumC3544O5 enumC3544O55 = EnumC3544O5.f29377k4;
        map5.put(enumC3449J05, new a(enumC3544O55, enumC3544O55));
        Map<EnumC3449J0, a> map6 = this.f28922m;
        EnumC3449J0 enumC3449J06 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS;
        EnumC3544O5 enumC3544O56 = EnumC3544O5.f29395m4;
        map6.put(enumC3449J06, new a(enumC3544O56, enumC3544O56));
        Map<EnumC3449J0, a> map7 = this.f28922m;
        EnumC3449J0 enumC3449J07 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_FAILED;
        EnumC3544O5 enumC3544O57 = EnumC3544O5.f29404n4;
        map7.put(enumC3449J07, new a(enumC3544O57, enumC3544O57));
        Map<EnumC3449J0, a> map8 = this.f28922m;
        EnumC3449J0 enumC3449J08 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS;
        EnumC3544O5 enumC3544O58 = EnumC3544O5.f29413o4;
        map8.put(enumC3449J08, new a(enumC3544O58, enumC3544O58));
        Map<EnumC3449J0, a> map9 = this.f28922m;
        EnumC3449J0 enumC3449J09 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED;
        EnumC3544O5 enumC3544O59 = EnumC3544O5.f29422p4;
        map9.put(enumC3449J09, new a(enumC3544O59, enumC3544O59));
        Map<EnumC3449J0, a> map10 = this.f28922m;
        EnumC3449J0 enumC3449J010 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS;
        EnumC3544O5 enumC3544O510 = EnumC3544O5.f29431q4;
        map10.put(enumC3449J010, new a(enumC3544O510, enumC3544O510));
        Map<EnumC3449J0, a> map11 = this.f28922m;
        EnumC3449J0 enumC3449J011 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED;
        EnumC3544O5 enumC3544O511 = EnumC3544O5.f29439r4;
        map11.put(enumC3449J011, new a(enumC3544O511, enumC3544O511));
        Map<EnumC3449J0, a> map12 = this.f28922m;
        EnumC3449J0 enumC3449J012 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED;
        EnumC3544O5 enumC3544O512 = EnumC3544O5.f29463u4;
        map12.put(enumC3449J012, new a(enumC3544O512, enumC3544O512));
        Map<EnumC3449J0, a> map13 = this.f28922m;
        EnumC3449J0 enumC3449J013 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_TIMEOUT;
        EnumC3544O5 enumC3544O513 = EnumC3544O5.f29455t4;
        map13.put(enumC3449J013, new a(enumC3544O513, enumC3544O513));
        Map<EnumC3449J0, a> map14 = this.f28922m;
        EnumC3449J0 enumC3449J014 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_CLOSED;
        EnumC3544O5 enumC3544O514 = EnumC3544O5.f29471v4;
        map14.put(enumC3449J014, new a(enumC3544O514, enumC3544O514));
        Map<EnumC3449J0, a> map15 = this.f28922m;
        EnumC3449J0 enumC3449J015 = EnumC3449J0.TROUBLESHOOT_LOAD_FAILED;
        EnumC3544O5 enumC3544O515 = EnumC3544O5.f29279Z3;
        map15.put(enumC3449J015, new a(enumC3544O515, enumC3544O515));
        Map<EnumC3449J0, a> map16 = this.f28922m;
        EnumC3449J0 enumC3449J016 = EnumC3449J0.TROUBLESHOOT_INTERNAL_ERROR;
        EnumC3544O5 enumC3544O516 = EnumC3544O5.f29447s4;
        map16.put(enumC3449J016, new a(enumC3544O516, enumC3544O516));
        Map<EnumC3449J0, a> map17 = this.f28922m;
        EnumC3449J0 enumC3449J017 = EnumC3449J0.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR;
        EnumC3544O5 enumC3544O517 = EnumC3544O5.f29250V6;
        map17.put(enumC3449J017, new a(enumC3544O517, enumC3544O517));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_LOAD_GRACE_RESOLVED, new a(EnumC3544O5.f29389l7, null));
        Map<EnumC3449J0, a> map18 = this.f28922m;
        EnumC3449J0 enumC3449J018 = EnumC3449J0.TROUBLESHOOT_WATERFALL_OVERHEAD;
        EnumC3544O5 enumC3544O518 = EnumC3544O5.f29168L4;
        map18.put(enumC3449J018, new a(enumC3544O518, enumC3544O518));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_NOTIFICATION_ERROR, new a(EnumC3544O5.f29160K4, null));
        Map<EnumC3449J0, a> map19 = this.f28922m;
        EnumC3449J0 enumC3449J019 = EnumC3449J0.TROUBLESHOOT_AD_EXPIRED;
        EnumC3544O5 enumC3544O519 = EnumC3544O5.f29208Q4;
        map19.put(enumC3449J019, new a(enumC3544O519, enumC3544O519));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_LOAD, new a(EnumC3544O5.f29271Y3, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_LOAD_WHILE_LOADED, new a(EnumC3544O5.f29495y4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_LOAD_SUCCESS, new a(EnumC3544O5.f29479w4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_SHOW, new a(EnumC3544O5.f29088B4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_SHOW_SUCCESS, new a(EnumC3544O5.f29314d4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_SHOW_FAILED, new a(EnumC3544O5.f29503z4, null));
        Map<EnumC3449J0, a> map20 = this.f28922m;
        EnumC3449J0 enumC3449J020 = EnumC3449J0.TROUBLESHOOT_ILLEGAL_STATE;
        EnumC3544O5 enumC3544O520 = EnumC3544O5.f29305c4;
        map20.put(enumC3449J020, new a(enumC3544O520, enumC3544O520));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_AD_INFO_CHANGED, new a(EnumC3544O5.f29080A4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_DESTROY_INSTANCES_READY_TO_SHOW, new a(EnumC3544O5.f29323e4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_ILR_REVENUE, new a(EnumC3544O5.f29341g4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_SHOW_RECOVERY_INITIATED, new a(EnumC3544O5.f29332f4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_ILR_SUBSCRIBE, new a(EnumC3544O5.f29350h4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_ILR_UNSUBSCRIBE, new a(EnumC3544O5.f29359i4, null));
        this.f28922m.put(EnumC3449J0.TROUBLESHOOT_ILR_REVENUE_INSTANCE, new a(EnumC3544O5.f29368j4, null));
    }

    /* renamed from: f */
    public void m18990f() {
        this.f28912c = null;
        this.f28916g = null;
        this.f28917h = null;
        this.f28914e = null;
        this.f28915f = null;
        this.f28918i = null;
        this.f28919j = null;
        this.f28920k = null;
    }

    public C3503M0(IronSource.EnumC5137a enumC5137a, b bVar, InterfaceC3485L0 interfaceC3485L0, AbstractC3308B3 abstractC3308B3) {
        this.f28910a = enumC5137a;
        this.f28911b = bVar;
        this.f28912c = interfaceC3485L0;
        this.f28913d = abstractC3308B3 == null ? m18982a(enumC5137a) : abstractC3308B3;
        m18987b();
        this.f28914e = new C5254q9(this);
        this.f28915f = new C3568Pb(this);
        this.f28916g = new C3339Cg(this);
        this.f28917h = new C5064j2(this);
        this.f28918i = new C3520N(this);
        this.f28919j = new C3411Gg(this);
        this.f28920k = new C5239pd(this);
    }

    /* renamed from: a */
    public void m18985a(EnumC3449J0 enumC3449J0, Map<String, Object> map) {
        m18986a(enumC3449J0, map, Calendar.getInstance().getTimeInMillis());
    }

    /* renamed from: a */
    public void m18986a(EnumC3449J0 enumC3449J0, Map<String, Object> map, long j) {
        int m18981a = m18981a(enumC3449J0);
        if (-1 == m18981a) {
            return;
        }
        HashMap hashMap = new HashMap();
        InterfaceC3485L0 interfaceC3485L0 = this.f28912c;
        if (interfaceC3485L0 != null) {
            hashMap.putAll(interfaceC3485L0.mo17867a(enumC3449J0));
        }
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.f28913d.mo17760a(new C3526N5(m18981a, j, new JSONObject(hashMap)));
    }

    /* renamed from: a */
    private int m18981a(EnumC3449J0 enumC3449J0) {
        try {
            if (IronSource.EnumC5137a.INTERSTITIAL.equals(this.f28910a) && this.f28921l.containsKey(enumC3449J0)) {
                return this.f28921l.get(enumC3449J0).m18991a(this.f28911b);
            }
            if (IronSource.EnumC5137a.REWARDED_VIDEO.equals(this.f28910a) && this.f28922m.containsKey(enumC3449J0)) {
                return this.f28922m.get(enumC3449J0).m18991a(this.f28911b);
            }
            if (IronSource.EnumC5137a.BANNER.equals(this.f28910a) && this.f28923n.containsKey(enumC3449J0)) {
                return this.f28923n.get(enumC3449J0).m18991a(this.f28911b);
            }
            if (IronSource.EnumC5137a.NATIVE_AD.equals(this.f28910a) && this.f28924o.containsKey(enumC3449J0)) {
                return this.f28924o.get(enumC3449J0).m18991a(this.f28911b);
            }
            return -1;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return -1;
        }
    }

    /* renamed from: a */
    public void m18984a() {
        HashMap hashMap = new HashMap();
        this.f28923n = hashMap;
        hashMap.put(EnumC3449J0.INIT_STARTED, new a(EnumC3544O5.f29473v6, null));
        this.f28923n.put(EnumC3449J0.INIT_ENDED, new a(EnumC3544O5.f29481w6, null));
        this.f28923n.put(EnumC3449J0.PLACEMENT_CAPPED, new a(EnumC3544O5.f29238U2, null));
        this.f28923n.put(EnumC3449J0.AUCTION_REQUEST, new a(EnumC3544O5.f29246V2, null));
        this.f28923n.put(EnumC3449J0.AUCTION_SUCCESS, new a(EnumC3544O5.f29262X2, null));
        Map<EnumC3449J0, a> map = this.f28923n;
        EnumC3449J0 enumC3449J0 = EnumC3449J0.AUCTION_FAILED;
        EnumC3544O5 enumC3544O5 = EnumC3544O5.f29254W2;
        map.put(enumC3449J0, new a(enumC3544O5, null));
        this.f28923n.put(EnumC3449J0.AUCTION_FAILED_NO_CANDIDATES, new a(enumC3544O5, null));
        this.f28923n.put(EnumC3449J0.AUCTION_REQUEST_WATERFALL, new a(EnumC3544O5.f29295b3, null));
        this.f28923n.put(EnumC3449J0.AUCTION_RESULT_WATERFALL, new a(EnumC3544O5.f29304c3, null));
        this.f28923n.put(EnumC3449J0.INIT_SUCCESS, new a(null, null));
        this.f28923n.put(EnumC3449J0.INIT_FAILED, new a(null, null));
        this.f28923n.put(EnumC3449J0.AD_OPENED, new a(EnumC3544O5.f29126G2, EnumC3544O5.f29375k2));
        this.f28923n.put(EnumC3449J0.SHOW_AD_FAILED, new a(EnumC3544O5.f29134H2, EnumC3544O5.f29384l2));
        this.f28923n.put(EnumC3449J0.AD_CLICKED, new a(EnumC3544O5.f29086B2, EnumC3544O5.f29366j2));
        this.f28923n.put(EnumC3449J0.LOAD_AD, new a(EnumC3544O5.f29330f2, EnumC3544O5.f29339g2));
        this.f28923n.put(EnumC3449J0.RELOAD_AD, new a(EnumC3544O5.f29393m2, EnumC3544O5.f29402n2));
        this.f28923n.put(EnumC3449J0.LOAD_AD_SUCCESS, new a(EnumC3544O5.f29501z2, EnumC3544O5.f29348h2));
        this.f28923n.put(EnumC3449J0.RELOAD_AD_SUCCESS, new a(EnumC3544O5.f29118F2, EnumC3544O5.f29411o2));
        this.f28923n.put(EnumC3449J0.LOAD_AD_FAILED_WITH_REASON, new a(EnumC3544O5.f29078A2, EnumC3544O5.f29166L2));
        this.f28923n.put(EnumC3449J0.RELOAD_AD_FAILED_WITH_REASON, new a(EnumC3544O5.f29150J2, EnumC3544O5.f29174M2));
        this.f28923n.put(EnumC3449J0.LOAD_AD_NO_FILL, new a(null, EnumC3544O5.f29214R2));
        this.f28923n.put(EnumC3449J0.RELOAD_AD_NO_FILL, new a(null, EnumC3544O5.f29222S2));
        this.f28923n.put(EnumC3449J0.AD_FORMAT_CAPPED, new a(EnumC3544O5.f29278Z2, null));
        this.f28923n.put(EnumC3449J0.COLLECT_TOKEN, new a(EnumC3544O5.f29313d3, null));
        this.f28923n.put(EnumC3449J0.COLLECT_TOKENS_COMPLETED, new a(EnumC3544O5.f29322e3, null));
        this.f28923n.put(EnumC3449J0.COLLECT_TOKENS_FAILED, new a(EnumC3544O5.f29331f3, null));
        this.f28923n.put(EnumC3449J0.INSTANCE_COLLECT_TOKEN, new a(EnumC3544O5.f29429q2, null));
        Map<EnumC3449J0, a> map2 = this.f28923n;
        EnumC3449J0 enumC3449J02 = EnumC3449J0.INSTANCE_COLLECT_TOKEN_SUCCESS;
        EnumC3544O5 enumC3544O52 = EnumC3544O5.f29437r2;
        map2.put(enumC3449J02, new a(enumC3544O52, enumC3544O52));
        Map<EnumC3449J0, a> map3 = this.f28923n;
        EnumC3449J0 enumC3449J03 = EnumC3449J0.INSTANCE_COLLECT_TOKEN_FAILED;
        EnumC3544O5 enumC3544O53 = EnumC3544O5.f29445s2;
        map3.put(enumC3449J03, new a(enumC3544O53, enumC3544O53));
        Map<EnumC3449J0, a> map4 = this.f28923n;
        EnumC3449J0 enumC3449J04 = EnumC3449J0.INSTANCE_COLLECT_TOKEN_TIMED_OUT;
        EnumC3544O5 enumC3544O54 = EnumC3544O5.f29453t2;
        map4.put(enumC3449J04, new a(enumC3544O54, enumC3544O54));
        this.f28923n.put(EnumC3449J0.DESTROY_AD, new a(EnumC3544O5.f29485x2, EnumC3544O5.f29206Q2));
        this.f28923n.put(EnumC3449J0.SKIP_RELOAD_AD, new a(EnumC3544O5.f29142I2, null));
        this.f28923n.put(EnumC3449J0.AD_LEFT_APPLICATION, new a(EnumC3544O5.f29110E2, EnumC3544O5.f29198P2));
        this.f28923n.put(EnumC3449J0.AD_PRESENT_SCREEN, new a(EnumC3544O5.f29094C2, EnumC3544O5.f29182N2));
        this.f28923n.put(EnumC3449J0.AD_DISMISS_SCREEN, new a(EnumC3544O5.f29102D2, EnumC3544O5.f29190O2));
        this.f28923n.put(EnumC3449J0.AD_VIEW_BOUND, new a(EnumC3544O5.f29158K2, EnumC3544O5.f29230T2));
        this.f28923n.put(EnumC3449J0.PAUSE_AD, new a(EnumC3544O5.f29469v2, null));
        this.f28923n.put(EnumC3449J0.RESUME_AD, new a(EnumC3544O5.f29477w2, null));
        this.f28923n.put(EnumC3449J0.OPERATIONAL_SET_CONFIGURATIONS, new a(EnumC3544O5.f29461u2, null));
        Map<EnumC3449J0, a> map5 = this.f28923n;
        EnumC3449J0 enumC3449J05 = EnumC3449J0.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING;
        EnumC3544O5 enumC3544O55 = EnumC3544O5.f29298b6;
        map5.put(enumC3449J05, new a(enumC3544O55, enumC3544O55));
        Map<EnumC3449J0, a> map6 = this.f28923n;
        EnumC3449J0 enumC3449J06 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS;
        EnumC3544O5 enumC3544O56 = EnumC3544O5.f29316d6;
        map6.put(enumC3449J06, new a(enumC3544O56, enumC3544O56));
        Map<EnumC3449J0, a> map7 = this.f28923n;
        EnumC3449J0 enumC3449J07 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_INIT_FAILED;
        EnumC3544O5 enumC3544O57 = EnumC3544O5.f29325e6;
        map7.put(enumC3449J07, new a(enumC3544O57, enumC3544O57));
        Map<EnumC3449J0, a> map8 = this.f28923n;
        EnumC3449J0 enumC3449J08 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS;
        EnumC3544O5 enumC3544O58 = EnumC3544O5.f29334f6;
        map8.put(enumC3449J08, new a(enumC3544O58, enumC3544O58));
        Map<EnumC3449J0, a> map9 = this.f28923n;
        EnumC3449J0 enumC3449J09 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED;
        EnumC3544O5 enumC3544O59 = EnumC3544O5.f29343g6;
        map9.put(enumC3449J09, new a(enumC3544O59, enumC3544O59));
        Map<EnumC3449J0, a> map10 = this.f28923n;
        EnumC3449J0 enumC3449J010 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS;
        EnumC3544O5 enumC3544O510 = EnumC3544O5.f29352h6;
        map10.put(enumC3449J010, new a(enumC3544O510, enumC3544O510));
        Map<EnumC3449J0, a> map11 = this.f28923n;
        EnumC3449J0 enumC3449J011 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED;
        EnumC3544O5 enumC3544O511 = EnumC3544O5.f29361i6;
        map11.put(enumC3449J011, new a(enumC3544O511, enumC3544O511));
        Map<EnumC3449J0, a> map12 = this.f28923n;
        EnumC3449J0 enumC3449J012 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_RELOAD_SUCCESS;
        EnumC3544O5 enumC3544O512 = EnumC3544O5.f29388l6;
        map12.put(enumC3449J012, new a(enumC3544O512, enumC3544O512));
        Map<EnumC3449J0, a> map13 = this.f28923n;
        EnumC3449J0 enumC3449J013 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_RELOAD_FAILED;
        EnumC3544O5 enumC3544O513 = EnumC3544O5.f29397m6;
        map13.put(enumC3449J013, new a(enumC3544O513, enumC3544O513));
        Map<EnumC3449J0, a> map14 = this.f28923n;
        EnumC3449J0 enumC3449J014 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_TIMEOUT;
        EnumC3544O5 enumC3544O514 = EnumC3544O5.f29379k6;
        map14.put(enumC3449J014, new a(enumC3544O514, enumC3544O514));
        Map<EnumC3449J0, a> map15 = this.f28923n;
        EnumC3449J0 enumC3449J015 = EnumC3449J0.TROUBLESHOOT_UNEXPECTED_OPENED;
        EnumC3544O5 enumC3544O515 = EnumC3544O5.f29406n6;
        map15.put(enumC3449J015, new a(enumC3544O515, enumC3544O515));
        Map<EnumC3449J0, a> map16 = this.f28923n;
        EnumC3449J0 enumC3449J016 = EnumC3449J0.TROUBLESHOOT_INTERNAL_ERROR;
        EnumC3544O5 enumC3544O516 = EnumC3544O5.f29370j6;
        map16.put(enumC3449J016, new a(enumC3544O516, enumC3544O516));
        Map<EnumC3449J0, a> map17 = this.f28923n;
        EnumC3449J0 enumC3449J017 = EnumC3449J0.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR;
        EnumC3544O5 enumC3544O517 = EnumC3544O5.f29250V6;
        map17.put(enumC3449J017, new a(enumC3544O517, enumC3544O517));
        Map<EnumC3449J0, a> map18 = this.f28923n;
        EnumC3449J0 enumC3449J018 = EnumC3449J0.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR;
        EnumC3544O5 enumC3544O518 = EnumC3544O5.f29258W6;
        map18.put(enumC3449J018, new a(enumC3544O518, enumC3544O518));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_NOTIFICATION_ERROR, new a(EnumC3544O5.f29082A6, null));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_BN_RELOAD_EXCEPTION, new a(EnumC3544O5.f29114E6, null));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_IMPRESSION_TIMEOUT, new a(EnumC3544O5.f29415o6, null));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_PAUSE, new a(EnumC3544O5.f29424p6, null));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_RESUME, new a(EnumC3544O5.f29433q6, null));
        Map<EnumC3449J0, a> map19 = this.f28923n;
        EnumC3449J0 enumC3449J019 = EnumC3449J0.TROUBLESHOOT_BANNER_REFRESH_TRANSITION;
        EnumC3544O5 enumC3544O519 = EnumC3544O5.f29441r6;
        map19.put(enumC3449J019, new a(enumC3544O519, enumC3544O519));
        Map<EnumC3449J0, a> map20 = this.f28923n;
        EnumC3449J0 enumC3449J020 = EnumC3449J0.TROUBLESHOOT_BANNER_REFRESH_ANIMATED;
        EnumC3544O5 enumC3544O520 = EnumC3544O5.f29449s6;
        map20.put(enumC3449J020, new a(enumC3544O520, enumC3544O520));
        Map<EnumC3449J0, a> map21 = this.f28923n;
        EnumC3449J0 enumC3449J021 = EnumC3449J0.TROUBLESHOOT_ILLEGAL_STATE;
        EnumC3544O5 enumC3544O521 = EnumC3544O5.f29098C6;
        map21.put(enumC3449J021, new a(enumC3544O521, enumC3544O521));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_RELOAD, new a(EnumC3544O5.f29465u6, null));
        Map<EnumC3449J0, a> map22 = this.f28923n;
        EnumC3449J0 enumC3449J022 = EnumC3449J0.TROUBLESHOOT_LOAD_SKIPPED;
        EnumC3544O5 enumC3544O522 = EnumC3544O5.f29457t6;
        map22.put(enumC3449J022, new a(enumC3544O522, enumC3544O522));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_ILR_REVENUE, new a(EnumC3544O5.f29249V5, null));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_ILR_SUBSCRIBE, new a(EnumC3544O5.f29273Y5, null));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_ILR_UNSUBSCRIBE, new a(EnumC3544O5.f29281Z5, null));
        this.f28923n.put(EnumC3449J0.TROUBLESHOOT_ILR_REVENUE_INSTANCE, new a(EnumC3544O5.f29289a6, null));
    }
}
