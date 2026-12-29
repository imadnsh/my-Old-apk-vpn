package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.location.Location;
import android.preference.PreferenceManager;
import com.safedk.android.internal.C5651d;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.inject.Provider;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Dz2 implements W01, InterfaceC1687ZT {

    /* renamed from: c */
    public static volatile Dz2 f3086c;

    /* renamed from: a */
    public final /* synthetic */ int f3087a;

    /* renamed from: b */
    public Context f3088b;

    public /* synthetic */ Dz2(int i) {
        this.f3087a = i;
    }

    /* renamed from: h */
    public static synchronized Dz2 m1692h(Context context) {
        Dz2 dz2;
        synchronized (Dz2.class) {
            try {
                if (f3086c == null) {
                    Dz2 dz22 = new Dz2(0);
                    dz22.f3088b = context.getApplicationContext();
                    f3086c = dz22;
                }
                dz2 = f3086c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dz2;
    }

    /* renamed from: j */
    public static JSONObject m1693j(Dz2 dz2, JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        JSONArray jSONArray;
        JSONObject jSONObject3;
        String str33;
        JSONObject jSONObject4;
        String str34 = "CallBlockNR";
        String str35 = "CallBlockLTE";
        String str36 = "CallBlock3G";
        String str37 = "CallBlockGSM";
        String str38 = "BadMos_Num_Lte";
        String str39 = "BadMos_Num_3g";
        String str40 = "BadMos_Num_gsm";
        String str41 = "CDr_Num_lte";
        String str42 = "CDr_Num_3g";
        String str43 = "CDr_Num_gsm";
        String str44 = "Camped_lte_tot";
        String str45 = "Volte_ava";
        String str46 = "MOC_Dur";
        String str47 = "MTC_Dur";
        String str48 = "MOC_Num";
        String str49 = "MTC_Num";
        String str50 = "power_off_state_tim";
        String str51 = "SimOperator";
        String str52 = "emerg_only_state_tim";
        String str53 = "in_serv_state_tim";
        String str54 = "out_of_serv_state_tim";
        String str55 = "out_of_serv_state_num";
        String str56 = "CellList";
        String str57 = "PS_Unknown";
        String str58 = "PS_Suspended";
        String str59 = "PS_Disconnected";
        String str60 = "PS_Connecting";
        String str61 = "PS_Connected";
        String str62 = "Roaming";
        String str63 = "PhoneType";
        String str64 = "SimCountryIso";
        JSONObject jSONObject5 = new JSONObject();
        try {
            if (jSONObject.has("Subscriptions")) {
                JSONObject jSONObject6 = jSONObject5;
                JSONObject jSONObject7 = jSONObject.getJSONObject("Subscriptions");
                str = "Subscriptions";
                JSONArray names = jSONObject7.names();
                int i = 0;
                String str65 = "NetworkCountryIso";
                while (i < names.length()) {
                    String string = names.getString(i);
                    int i2 = i;
                    if (string.startsWith(PState.SUB_PREFIX_STR)) {
                        JSONObject jSONObject8 = jSONObject7.getJSONObject(string);
                        jSONArray = names;
                        JSONObject jSONObject9 = new JSONObject();
                        if (jSONObject8.has("MCC")) {
                            jSONObject3 = jSONObject7;
                            jSONObject9.put("MCC", jSONObject8.getInt("MCC"));
                        } else {
                            jSONObject3 = jSONObject7;
                        }
                        if (jSONObject8.has("MNC")) {
                            jSONObject9.put("MNC", jSONObject8.getInt("MNC"));
                        }
                        if (jSONObject8.has("LAC")) {
                            jSONObject9.put("LAC", jSONObject8.getInt("LAC"));
                        }
                        if (jSONObject8.has("TAC")) {
                            jSONObject9.put("TAC", jSONObject8.getInt("TAC"));
                        }
                        if (jSONObject8.has("CellID")) {
                            jSONObject9.put("CellID", jSONObject8.getInt("CellID"));
                        }
                        if (jSONObject8.has("NetworkType")) {
                            jSONObject9.put("NetworkType", jSONObject8.getString("NetworkType"));
                        }
                        if (jSONObject8.has("CellBandwidths")) {
                            jSONObject9.put("CellBandwidths", jSONObject8.getString("CellBandwidths"));
                        }
                        if (jSONObject8.has("ActiveConnType")) {
                            jSONObject9.put("ActiveConnType", jSONObject8.getString("ActiveConnType"));
                        }
                        if (jSONObject8.has("ChNumber")) {
                            jSONObject9.put("ChNumber", jSONObject8.getInt("ChNumber"));
                        }
                        if (jSONObject8.has("NetworkOperator")) {
                            jSONObject9.put("NetworkOperator", jSONObject8.getString("NetworkOperator"));
                        }
                        if (jSONObject8.has("NetworkOperatorName")) {
                            jSONObject9.put("NetworkOperatorName", jSONObject8.getString("NetworkOperatorName"));
                        }
                        if (jSONObject8.has(str51)) {
                            jSONObject9.put(str51, jSONObject8.getString(str51));
                        }
                        String str66 = str65;
                        if (jSONObject8.has(str66)) {
                            str2 = str51;
                            jSONObject9.put(str66, jSONObject8.getString(str66));
                        } else {
                            str2 = str51;
                        }
                        String str67 = str64;
                        if (jSONObject8.has(str67)) {
                            str32 = str66;
                            jSONObject9.put(str67, jSONObject8.getString(str67));
                        } else {
                            str32 = str66;
                        }
                        String str68 = str63;
                        if (jSONObject8.has(str68)) {
                            str31 = str67;
                            jSONObject9.put(str68, jSONObject8.getString(str68));
                        } else {
                            str31 = str67;
                        }
                        String str69 = str62;
                        if (jSONObject8.has(str69)) {
                            str30 = str68;
                            jSONObject9.put(str69, jSONObject8.getBoolean(str69));
                        } else {
                            str30 = str68;
                        }
                        String str70 = str61;
                        if (jSONObject8.has(str70)) {
                            str29 = str69;
                            jSONObject9.put(str70, jSONObject8.getInt(str70));
                        } else {
                            str29 = str69;
                        }
                        String str71 = str60;
                        if (jSONObject8.has(str71)) {
                            str28 = str70;
                            jSONObject9.put(str71, jSONObject8.getInt(str71));
                        } else {
                            str28 = str70;
                        }
                        String str72 = str59;
                        if (jSONObject8.has(str72)) {
                            str27 = str71;
                            jSONObject9.put(str72, jSONObject8.getInt(str72));
                        } else {
                            str27 = str71;
                        }
                        String str73 = str58;
                        if (jSONObject8.has(str73)) {
                            str26 = str72;
                            jSONObject9.put(str73, jSONObject8.getInt(str73));
                        } else {
                            str26 = str72;
                        }
                        String str74 = str57;
                        if (jSONObject8.has(str74)) {
                            str25 = str73;
                            jSONObject9.put(str74, jSONObject8.getInt(str74));
                        } else {
                            str25 = str73;
                        }
                        String str75 = str56;
                        if (jSONObject8.has(str75)) {
                            str24 = str74;
                            jSONObject9.put(str75, jSONObject8.getJSONObject(str75));
                        } else {
                            str24 = str74;
                        }
                        String str76 = str55;
                        if (jSONObject8.has(str76)) {
                            str23 = str75;
                            jSONObject9.put(str76, jSONObject8.getInt(str76));
                        } else {
                            str23 = str75;
                        }
                        String str77 = str54;
                        if (jSONObject8.has(str77)) {
                            str22 = str76;
                            jSONObject9.put(str77, jSONObject8.getInt(str77));
                        } else {
                            str22 = str76;
                        }
                        String str78 = str53;
                        if (jSONObject8.has(str78)) {
                            str21 = str77;
                            jSONObject9.put(str78, jSONObject8.getInt(str78));
                        } else {
                            str21 = str77;
                        }
                        String str79 = str52;
                        if (jSONObject8.has(str79)) {
                            str20 = str78;
                            jSONObject9.put(str79, jSONObject8.getInt(str79));
                        } else {
                            str20 = str78;
                        }
                        String str80 = str50;
                        if (jSONObject8.has(str80)) {
                            str19 = str79;
                            jSONObject9.put(str80, jSONObject8.getInt(str80));
                        } else {
                            str19 = str79;
                        }
                        String str81 = str49;
                        if (jSONObject8.has(str81)) {
                            str18 = str80;
                            jSONObject9.put(str81, jSONObject8.getInt(str81));
                        } else {
                            str18 = str80;
                        }
                        String str82 = str48;
                        if (jSONObject8.has(str82)) {
                            str17 = str81;
                            jSONObject9.put(str82, jSONObject8.getInt(str82));
                        } else {
                            str17 = str81;
                        }
                        String str83 = str47;
                        if (jSONObject8.has(str83)) {
                            str16 = str82;
                            jSONObject9.put(str83, jSONObject8.getInt(str83));
                        } else {
                            str16 = str82;
                        }
                        String str84 = str46;
                        if (jSONObject8.has(str84)) {
                            str15 = str83;
                            jSONObject9.put(str84, jSONObject8.getInt(str84));
                        } else {
                            str15 = str83;
                        }
                        String str85 = str45;
                        if (jSONObject8.has(str85)) {
                            str14 = str84;
                            jSONObject9.put(str85, jSONObject8.getInt(str85));
                        } else {
                            str14 = str84;
                        }
                        String str86 = str44;
                        if (jSONObject8.has(str86)) {
                            str13 = str85;
                            jSONObject9.put(str86, jSONObject8.getInt(str86));
                        } else {
                            str13 = str85;
                        }
                        String str87 = str43;
                        if (jSONObject8.has(str87)) {
                            str12 = str86;
                            jSONObject9.put(str87, jSONObject8.getInt(str87));
                        } else {
                            str12 = str86;
                        }
                        String str88 = str42;
                        if (jSONObject8.has(str88)) {
                            str11 = str87;
                            jSONObject9.put(str88, jSONObject8.getInt(str88));
                        } else {
                            str11 = str87;
                        }
                        String str89 = str41;
                        if (jSONObject8.has(str89)) {
                            str10 = str88;
                            jSONObject9.put(str89, jSONObject8.getInt(str89));
                        } else {
                            str10 = str88;
                        }
                        String str90 = str40;
                        if (jSONObject8.has(str90)) {
                            str9 = str89;
                            jSONObject9.put(str90, jSONObject8.getInt(str90));
                        } else {
                            str9 = str89;
                        }
                        String str91 = str39;
                        if (jSONObject8.has(str91)) {
                            str8 = str90;
                            jSONObject9.put(str91, jSONObject8.getInt(str91));
                        } else {
                            str8 = str90;
                        }
                        String str92 = str38;
                        if (jSONObject8.has(str92)) {
                            str7 = str91;
                            jSONObject9.put(str92, jSONObject8.getInt(str92));
                        } else {
                            str7 = str91;
                        }
                        String str93 = str37;
                        if (jSONObject8.has(str93)) {
                            str6 = str92;
                            jSONObject9.put(str93, jSONObject8.getInt(str93));
                        } else {
                            str6 = str92;
                        }
                        String str94 = str36;
                        if (jSONObject8.has(str94)) {
                            str5 = str93;
                            jSONObject9.put(str94, jSONObject8.getInt(str94));
                        } else {
                            str5 = str93;
                        }
                        str3 = str35;
                        if (jSONObject8.has(str3)) {
                            str4 = str94;
                            jSONObject9.put(str3, jSONObject8.getInt(str3));
                        } else {
                            str4 = str94;
                        }
                        str33 = str34;
                        if (jSONObject8.has(str33)) {
                            jSONObject9.put(str33, jSONObject8.getInt(str33));
                        }
                        if (jSONObject9.length() > 0) {
                            jSONObject4 = jSONObject6;
                            jSONObject4.put(string, jSONObject9);
                            String str95 = str4;
                            str35 = str3;
                            str51 = str2;
                            str65 = str32;
                            str64 = str31;
                            str63 = str30;
                            str62 = str29;
                            str61 = str28;
                            str60 = str27;
                            str59 = str26;
                            str58 = str25;
                            str57 = str24;
                            str56 = str23;
                            str55 = str22;
                            str54 = str21;
                            str53 = str20;
                            str52 = str19;
                            str50 = str18;
                            str49 = str17;
                            str48 = str16;
                            str47 = str15;
                            str46 = str14;
                            str45 = str13;
                            str44 = str12;
                            str43 = str11;
                            str42 = str10;
                            str41 = str9;
                            str40 = str8;
                            str39 = str7;
                            str38 = str6;
                            str37 = str5;
                            str36 = str95;
                            jSONObject6 = jSONObject4;
                            i = i2 + 1;
                            str34 = str33;
                            names = jSONArray;
                            jSONObject7 = jSONObject3;
                        }
                    } else {
                        String str96 = str65;
                        str2 = str51;
                        str3 = str35;
                        str4 = str36;
                        str5 = str37;
                        str6 = str38;
                        str7 = str39;
                        str8 = str40;
                        str9 = str41;
                        str10 = str42;
                        str11 = str43;
                        str12 = str44;
                        str13 = str45;
                        str14 = str46;
                        str15 = str47;
                        str16 = str48;
                        str17 = str49;
                        str18 = str50;
                        str19 = str52;
                        str20 = str53;
                        str21 = str54;
                        str22 = str55;
                        str23 = str56;
                        str24 = str57;
                        str25 = str58;
                        str26 = str59;
                        str27 = str60;
                        str28 = str61;
                        str29 = str62;
                        str30 = str63;
                        str31 = str64;
                        str32 = str96;
                        jSONArray = names;
                        jSONObject3 = jSONObject7;
                        str33 = str34;
                    }
                    jSONObject4 = jSONObject6;
                    String str952 = str4;
                    str35 = str3;
                    str51 = str2;
                    str65 = str32;
                    str64 = str31;
                    str63 = str30;
                    str62 = str29;
                    str61 = str28;
                    str60 = str27;
                    str59 = str26;
                    str58 = str25;
                    str57 = str24;
                    str56 = str23;
                    str55 = str22;
                    str54 = str21;
                    str53 = str20;
                    str52 = str19;
                    str50 = str18;
                    str49 = str17;
                    str48 = str16;
                    str47 = str15;
                    str46 = str14;
                    str45 = str13;
                    str44 = str12;
                    str43 = str11;
                    str42 = str10;
                    str41 = str9;
                    str40 = str8;
                    str39 = str7;
                    str38 = str6;
                    str37 = str5;
                    str36 = str952;
                    jSONObject6 = jSONObject4;
                    i = i2 + 1;
                    str34 = str33;
                    names = jSONArray;
                    jSONObject7 = jSONObject3;
                }
                jSONObject2 = jSONObject6;
            } else {
                str = "Subscriptions";
                jSONObject2 = jSONObject5;
            }
            JSONObject jSONObject10 = new JSONObject();
            if (jSONObject2.length() > 0) {
                if (jSONObject.has("StartTimestamp")) {
                    jSONObject10.put("StartTimestamp", jSONObject.getLong("StartTimestamp"));
                }
                if (jSONObject.has("FinishTimestamp")) {
                    jSONObject10.put("FinishTimestamp", jSONObject.getLong("FinishTimestamp"));
                }
                jSONObject10.put(str, jSONObject2);
            }
            return jSONObject10;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return new JSONObject();
        }
    }

    /* renamed from: l */
    public static void m1694l(Throwable th) {
        EDebug.m27041l(th, "@ PreferencesUtils -> " + th.getMessage());
    }

    /* renamed from: A */
    public HashMap m1695A() {
        try {
            String m1701i = m1701i("SPROBE_GRID_START_LOCATION_POINT_KEY", "");
            if (m1701i.isEmpty()) {
                EDebug.m27038l("PREF:getMapOfStartLocationPoints:jsonStr.isEmpty()");
                return null;
            }
            return (HashMap) new C9696Ti0().m7075e(m1701i, new C12338nz2().getType());
        } catch (Throwable th) {
            m1694l(th);
            return null;
        }
    }

    /* renamed from: B */
    public Config m1696B() {
        try {
            String m1701i = m1701i("SPROBE_GEOFENCE_CONFIG_KEY", "");
            if (!m1701i.isEmpty()) {
                return (Config) new C9696Ti0().m7074d(m1701i, Config.class);
            }
            EDebug.m27038l("PREF:getGeofenceConfig:jsonStr.isEmpty()");
            return null;
        } catch (Throwable th) {
            m1694l(th);
            return null;
        }
    }

    /* renamed from: C */
    public Map m1697C() {
        try {
            String m1701i = m1701i("SPROBE_GEOFENCE_ACTION_LIST_KEY", "");
            if (m1701i.isEmpty()) {
                EDebug.m27038l("PREF:getMapGeofenceActions:jsonStr.isEmpty()");
                return null;
            }
            return (Map) new C9696Ti0().m7075e(m1701i, new C12993rz2().getType());
        } catch (Throwable th) {
            m1694l(th);
            return null;
        }
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        switch (this.f3087a) {
            case 2:
                return new C8587zi(this.f3088b, this);
            default:
                return new C8587zi(this.f3088b, c1320Ts.m7115Q(Integer.class, AssetFileDescriptor.class));
        }
    }

    @Override // p000.InterfaceC1687ZT
    /* renamed from: a */
    public Class mo454a() {
        return AssetFileDescriptor.class;
    }

    @Override // p000.InterfaceC1687ZT
    /* renamed from: b */
    public void mo455b(Object obj) {
        ((AssetFileDescriptor) obj).close();
    }

    @Override // p000.InterfaceC1687ZT
    /* renamed from: c */
    public Object mo456c(int i, Resources.Theme theme, Resources resources) {
        return resources.openRawResourceFd(i);
    }

    /* renamed from: d */
    public int m1698d() {
        return PreferenceManager.getDefaultSharedPreferences(this.f3088b).getInt("LOCATION_HELPER_MIN_VALID_ACCURACY", C5651d.f40912a);
    }

    /* renamed from: e */
    public float m1699e(String str) {
        return PreferenceManager.getDefaultSharedPreferences(this.f3088b).getFloat(str, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: f */
    public long m1700f(String str, long j) {
        return PreferenceManager.getDefaultSharedPreferences(this.f3088b).getLong(str, j);
    }

    /* renamed from: i */
    public String m1701i(String str, String str2) {
        return PreferenceManager.getDefaultSharedPreferences(this.f3088b).getString(str, str2);
    }

    /* renamed from: k */
    public void m1702k(Location location) {
        if (location == null) {
            return;
        }
        try {
            m1707q("SPROBE_LOCATION_LAT_KEY", String.valueOf(location.getLatitude()));
            m1707q("SPROBE_LOCATION_LON_KEY", String.valueOf(location.getLongitude()));
            m1707q("SPROBE_LOCATION_ACC_KEY", String.valueOf(location.getAccuracy()));
            m1707q("SPROBE_LOCATION_PROVIDER_KEY", location.getProvider());
            m1707q("SPROBE_LOCATION_TIME_KEY", String.valueOf(location.getTime()));
        } catch (Throwable th) {
            m1694l(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0103 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fb  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1703m(java.lang.String r17, int r18) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Dz2.m1703m(java.lang.String, int):boolean");
    }

    /* renamed from: n */
    public void m1704n(String str, float f) {
        PreferenceManager.getDefaultSharedPreferences(this.f3088b).edit().putFloat(str, f).apply();
    }

    /* renamed from: o */
    public void m1705o(String str, int i) {
        PreferenceManager.getDefaultSharedPreferences(this.f3088b).edit().putInt(str, i).apply();
    }

    /* renamed from: p */
    public void m1706p(String str, long j) {
        PreferenceManager.getDefaultSharedPreferences(this.f3088b).edit().putLong(str, j).apply();
    }

    /* renamed from: q */
    public void m1707q(String str, String str2) {
        PreferenceManager.getDefaultSharedPreferences(this.f3088b).edit().putString(str, str2).apply();
    }

    /* renamed from: r */
    public void m1708r(String str, boolean z) {
        PreferenceManager.getDefaultSharedPreferences(this.f3088b).edit().putBoolean(str, z).apply();
    }

    /* renamed from: s */
    public C6487eJ m1709s() {
        Context context = this.f3088b;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        C6487eJ c6487eJ = new C6487eJ();
        c6487eJ.f44007a = C8306vV.m35141a(AbstractC12586pY0.f54871b);
        C0332F4 c0332f4 = new C0332F4(context);
        c6487eJ.f44008b = c0332f4;
        c6487eJ.f44009c = C8306vV.m35141a(new C11197gz2(23, c0332f4, new C13132sr2(c0332f4, 11)));
        C0332F4 c0332f42 = c6487eJ.f44008b;
        c6487eJ.f44010d = new C13132sr2(c0332f42, 29);
        Provider m35141a = C8306vV.m35141a(new Ow2(c0332f42));
        c6487eJ.f44011e = m35141a;
        Provider m35141a2 = C8306vV.m35141a(new C10251bA2(c6487eJ.f44010d, m35141a));
        c6487eJ.f44012f = m35141a2;
        C9523Qc1 c9523Qc1 = new C9523Qc1(4);
        C0332F4 c0332f43 = c6487eJ.f44008b;
        C12555pI1 c12555pI1 = new C12555pI1(c0332f43, m35141a2, c9523Qc1, 2);
        Provider provider = c6487eJ.f44007a;
        Provider provider2 = c6487eJ.f44009c;
        O02 o02 = new O02(provider, provider2, c12555pI1, m35141a2, m35141a2);
        C0983Ok c0983Ok = new C0983Ok();
        c0983Ok.f11080a = c0332f43;
        c0983Ok.f11081b = provider2;
        c0983Ok.f11082c = m35141a2;
        c0983Ok.f11083d = c12555pI1;
        c0983Ok.f11084e = provider;
        c0983Ok.f11085f = m35141a2;
        c0983Ok.f11086g = m35141a2;
        c6487eJ.f44013g = C8306vV.m35141a(new C12555pI1(o02, c0983Ok, new RQ1(provider, m35141a2, c12555pI1, m35141a2), 8));
        return c6487eJ;
    }

    /* renamed from: t */
    public String m1710t() {
        EDebug.m27038l("PREF:getCustomerTag");
        return PreferenceManager.getDefaultSharedPreferences(this.f3088b).getString("SPROBE_CUSTOMER_TAG_KEY", "");
    }

    /* renamed from: u */
    public String m1711u() {
        return PreferenceManager.getDefaultSharedPreferences(this.f3088b).getString("SPROBE_MSISDN_KEY", "");
    }

    /* renamed from: v */
    public String m1712v() {
        return PreferenceManager.getDefaultSharedPreferences(this.f3088b).getString("SPROBE_USERID_STRING_KEY", "");
    }

    /* renamed from: w */
    public String m1713w() {
        EDebug.m27038l("PREF:getCustomerID");
        return PreferenceManager.getDefaultSharedPreferences(this.f3088b).getString("SPROBE_CUSTOMER_ID_KEY", "");
    }

    /* renamed from: x */
    public Integer m1714x() {
        int i = -1;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f3088b);
        if (defaultSharedPreferences.contains("SPROBE_user_id")) {
            try {
                i = Integer.valueOf(defaultSharedPreferences.getInt("SPROBE_user_id", -1));
            } catch (Exception e) {
                EDebug.m27041l(e, "getUserId");
                try {
                    String string = defaultSharedPreferences.getString("SPROBE_user_id", null);
                    if (string != null) {
                        int parseInt = Integer.parseInt(string);
                        i = Integer.valueOf(parseInt);
                        EDebug.m27039l("setUserId:%d", i);
                        m1705o("SPROBE_user_id", parseInt);
                    }
                } catch (Exception e2) {
                    EDebug.m27041l(e2, "getUserId");
                }
            }
        }
        EDebug.m27039l("getUserId:%d", i);
        return i;
    }

    /* renamed from: y */
    public String m1715y() {
        String str = "";
        try {
            String string = PreferenceManager.getDefaultSharedPreferences(this.f3088b).getString("SPROBE_UniqueID", "");
            if (!string.isEmpty()) {
                return string;
            }
            str = UUID.randomUUID().toString();
            EDebug.m27039l("setUniqueID:%s", str);
            m1707q("SPROBE_UniqueID", str);
            EDebug.m27039l("PREF:UniqueID:%s", str);
            return str;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return str;
        }
    }

    /* renamed from: z */
    public boolean m1716z() {
        return PreferenceManager.getDefaultSharedPreferences(this.f3088b).getBoolean("SPROBE_BACKGROUND_NETWORK_TESTS_KEY", true);
    }

    public /* synthetic */ Dz2(Context context, int i) {
        this.f3087a = i;
        this.f3088b = context;
    }
}
