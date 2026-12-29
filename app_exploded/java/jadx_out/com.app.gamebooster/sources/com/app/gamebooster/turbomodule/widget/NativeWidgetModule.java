package com.app.gamebooster.turbomodule.widget;

import android.content.Context;
import com.app.gamebooster.turbomodule.NativeWidgetSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC1676ZI;
import p000.AbstractC8207tz;
import p000.C0027AP;
import p000.C11411iI1;
import p000.C13157t00;
import p000.ExecutorC0554IO;
import p000.GV0;
import p000.Js2;
import p000.Ns2;
import p000.T61;
import p000.V61;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;", "Lcom/app/gamebooster/turbomodule/NativeWidgetSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "stringsJson", "", "parseStrings", "(Ljava/lang/String;)Ljava/util/Map;", "Landroid/content/Context;", "context", "LTi2;", "refreshAllWidgets", "(Landroid/content/Context;LyF;)Ljava/lang/Object;", "Lcom/facebook/react/bridge/ReadableMap;", "data", "updateWidgetData", "(Lcom/facebook/react/bridge/ReadableMap;)V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "getInstalledWidgets", "(Lcom/facebook/react/bridge/Promise;)V", "baseUrl", "authToken", "globalPropsJson", "persistWidgetEventContext", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "clearWidgetEventContext", "()V", "Companion", "T61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class NativeWidgetModule extends NativeWidgetSpec {
    public static final int $stable = 8;
    public static final T61 Companion = new T61();
    public static final String NAME = "NativeWidget";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeWidgetModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [iI1] */
    private final Map<String, String> parseStrings(String stringsJson) {
        Map map;
        Map map2 = C13157t00.f57499a;
        if (stringsJson == null || AbstractC13814x12.m35599K0(stringsJson)) {
            return map2;
        }
        try {
            JSONObject jSONObject = new JSONObject(stringsJson);
            GV0 gv0 = new GV0();
            Iterator<String> keys = jSONObject.keys();
            AbstractC10379bz0.m10864p(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                gv0.put(next, jSONObject.getString(next));
            }
            map = gv0.m2639b();
        } catch (Throwable th) {
            map = AbstractC13426uh0.m34972o(th);
        }
        if (!(map instanceof C11411iI1)) {
            map2 = map;
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008f, code lost:
    
        if (p000.AbstractC0677K8.m4008D0(r9, r8, r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
    
        if (p000.AbstractC0677K8.m4008D0(r9, r8, r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        if (p000.AbstractC0677K8.m4008D0(r9, r8, r0) != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
    
        if (p000.AbstractC0677K8.m4008D0(r9, r8, r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshAllWidgets(android.content.Context r8, p000.InterfaceC8489yF r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.U61
            if (r0 == 0) goto L13
            r0 = r9
            U61 r0 = (p000.U61) r0
            int r1 = r0.f15200i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15200i = r1
            goto L18
        L13:
            U61 r0 = new U61
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f15198g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f15200i
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L4a
            if (r2 == r6) goto L44
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            p000.AbstractC13426uh0.m34954S(r9)
            goto L92
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            android.content.Context r8 = r0.f15197f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L80
        L3e:
            android.content.Context r8 = r0.f15197f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L6f
        L44:
            android.content.Context r8 = r0.f15197f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L5e
        L4a:
            p000.AbstractC13426uh0.m34954S(r9)
            uf0 r9 = new uf0
            r2 = 1
            r9.<init>(r2)
            r0.f15197f = r8
            r0.f15200i = r6
            java.lang.Object r9 = p000.AbstractC0677K8.m4008D0(r9, r8, r0)
            if (r9 != r1) goto L5e
            goto L91
        L5e:
            uf0 r9 = new uf0
            r2 = 0
            r9.<init>(r2)
            r0.f15197f = r8
            r0.f15200i = r5
            java.lang.Object r9 = p000.AbstractC0677K8.m4008D0(r9, r8, r0)
            if (r9 != r1) goto L6f
            goto L91
        L6f:
            hJ r9 = new hJ
            r2 = 1
            r9.<init>(r2)
            r0.f15197f = r8
            r0.f15200i = r4
            java.lang.Object r9 = p000.AbstractC0677K8.m4008D0(r9, r8, r0)
            if (r9 != r1) goto L80
            goto L91
        L80:
            hJ r9 = new hJ
            r2 = 0
            r9.<init>(r2)
            r2 = 0
            r0.f15197f = r2
            r0.f15200i = r3
            java.lang.Object r8 = p000.AbstractC0677K8.m4008D0(r9, r8, r0)
            if (r8 != r1) goto L92
        L91:
            return r1
        L92:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.app.gamebooster.turbomodule.widget.NativeWidgetModule.refreshAllWidgets(android.content.Context, yF):java.lang.Object");
    }

    @Override // com.app.gamebooster.turbomodule.NativeWidgetSpec
    public void clearWidgetEventContext() {
        Context applicationContext = getReactApplicationContext().getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        applicationContext.getSharedPreferences("app_widget_event_ctx", 0).edit().remove("base_url").remove("auth_token").remove("global_props_json").apply();
    }

    @Override // com.app.gamebooster.turbomodule.NativeWidgetSpec
    public void getInstalledWidgets(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        promise.resolve(Arguments.createArray());
    }

    @Override // com.app.gamebooster.turbomodule.NativeWidgetSpec
    public void persistWidgetEventContext(String baseUrl, String authToken, String globalPropsJson) {
        AbstractC10379bz0.m10865q(baseUrl, "baseUrl");
        AbstractC10379bz0.m10865q(authToken, "authToken");
        AbstractC10379bz0.m10865q(globalPropsJson, "globalPropsJson");
        Context applicationContext = getReactApplicationContext().getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        applicationContext.getSharedPreferences("app_widget_event_ctx", 0).edit().putString("base_url", baseUrl).putString("auth_token", authToken).putString("global_props_json", globalPropsJson).apply();
    }

    @Override // com.app.gamebooster.turbomodule.NativeWidgetSpec
    public void updateWidgetData(ReadableMap data) {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z2;
        boolean z3;
        String str5;
        String str6;
        String str7;
        String string;
        int i;
        boolean z4;
        String str8;
        AbstractC10379bz0.m10865q(data, "data");
        Context applicationContext = getReactApplicationContext().getApplicationContext();
        boolean z5 = data.hasKey("enabled") ? data.getBoolean("enabled") : true;
        boolean z6 = data.getBoolean("isLoggedIn");
        int i2 = data.getInt("dailyGGStreak");
        int i3 = data.getInt("dailyGGMaxStreak");
        String str9 = "dailyGGTodayMinutes";
        int i4 = data.hasKey("dailyGGTodayMinutes") ? (int) data.getDouble("dailyGGTodayMinutes") : 0;
        ReadableArray array = data.getArray("recentGames");
        ArrayList arrayList = new ArrayList();
        if (array != null) {
            int size = array.size();
            z = z5;
            int i5 = 0;
            while (i5 < size) {
                int i6 = size;
                ReadableMap map = array.getMap(i5);
                if (map == null) {
                    i = i5;
                    z4 = z6;
                    str8 = str9;
                } else {
                    i = i5;
                    String string2 = map.getString("packageName");
                    z4 = z6;
                    String str10 = string2 == null ? "" : string2;
                    String string3 = map.getString("name");
                    str8 = str9;
                    String str11 = string3 == null ? "" : string3;
                    String string4 = map.getString("logoUrl");
                    if (string4 == null) {
                        string4 = "";
                    }
                    arrayList.add(new Ns2(str10, str11, string4));
                }
                i5 = i + 1;
                size = i6;
                z6 = z4;
                str9 = str8;
            }
        } else {
            z = z5;
        }
        boolean z7 = z6;
        String str12 = str9;
        Map<String, String> parseStrings = parseStrings(data.hasKey("stringsJson") ? data.getString("stringsJson") : null);
        List<Ns2> m34820p1 = AbstractC8207tz.m34820p1(arrayList, 5);
        if (!data.hasKey("dailyGGDate") || (str = data.getString("dailyGGDate")) == null) {
            str = "";
        }
        if (!data.hasKey("dailyGGCompletedDate") || (string = data.getString("dailyGGCompletedDate")) == null) {
            str2 = "dailyGGDate";
            str3 = "recentGames";
            str4 = "";
            z2 = z;
            z3 = z7;
            str5 = str12;
            str6 = "dailyGGCompletedDate";
            str7 = "dailyGGMaxStreak";
        } else {
            str4 = string;
            str3 = "recentGames";
            str6 = "dailyGGCompletedDate";
            str2 = "dailyGGDate";
            str7 = "dailyGGMaxStreak";
            z2 = z;
            z3 = z7;
            str5 = str12;
        }
        Js2 js2 = new Js2(z2, z3, m34820p1, i2, i3, i4, str, str4, parseStrings);
        AbstractC10379bz0.m10862n(applicationContext);
        JSONArray jSONArray = new JSONArray();
        for (Ns2 ns2 : m34820p1) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("packageName", ns2.f10501a);
            jSONObject.put("name", ns2.f10502b);
            jSONObject.put("logoUrl", ns2.f10503c);
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : js2.f7489i.entrySet()) {
            jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("enabled", js2.f7481a);
        jSONObject3.put("isLoggedIn", js2.f7482b);
        jSONObject3.put(str3, jSONArray);
        jSONObject3.put("dailyGGStreak", js2.f7484d);
        jSONObject3.put(str7, js2.f7485e);
        jSONObject3.put(str5, js2.f7486f);
        jSONObject3.put(str2, js2.f7487g);
        jSONObject3.put(str6, js2.f7488h);
        jSONObject3.put("strings", jSONObject2);
        applicationContext.getSharedPreferences("app_widget_prefs", 0).edit().putString("widget_data", jSONObject3.toString()).apply();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(ExecutorC0554IO.f6345b), null, null, new V61(this, applicationContext, js2, null), 3);
    }
}
