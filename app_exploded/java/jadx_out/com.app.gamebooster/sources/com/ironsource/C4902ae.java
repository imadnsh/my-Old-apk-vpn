package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC8272uz;
import p000.C10987fk0;
import p000.C12994s00;
import p000.C8700Ax0;
import p000.C8754Bx0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.ae */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4902ae {

    /* renamed from: a */
    private final Map<EnumC12072mN0, a> f34508a;

    /* renamed from: com.ironsource.ae$a */
    public static final class a {

        /* renamed from: c */
        public static final C8629a f34509c = new C8629a(null);

        /* renamed from: d */
        private static final String f34510d = "adUnitId";

        /* renamed from: e */
        private static final String f34511e = "instances";

        /* renamed from: a */
        private final Map<String, b> f34512a;

        /* renamed from: b */
        private final List<c> f34513b;

        /* renamed from: com.ironsource.ae$a$a, reason: collision with other inner class name */
        public static final class C8629a {
            public /* synthetic */ C8629a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C8629a() {
            }
        }

        public a(JSONObject jSONObject) {
            AbstractC10379bz0.m10865q(jSONObject, "adFormatProviderOrder");
            Iterable m17845b = C3315Ba.m17845b(jSONObject.names());
            m17845b = m17845b == null ? C12994s00.f56619a : m17845b;
            ArrayList arrayList = new ArrayList();
            for (Object obj : m17845b) {
                if (!AbstractC10379bz0.m10859k((String) obj, "preload")) {
                    arrayList.add(obj);
                }
            }
            int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(arrayList, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                JSONArray optJSONArray = jSONObject.optJSONArray((String) next);
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                linkedHashMap.put(next, new b(optJSONArray));
            }
            this.f34512a = linkedHashMap;
            this.f34513b = m21114b(jSONObject);
        }

        /* renamed from: a */
        public final Map<String, b> m21115a() {
            return this.f34512a;
        }

        /* renamed from: b */
        public final List<c> m21116b() {
            return this.f34513b;
        }

        /* renamed from: a */
        private final c m21113a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String optString = jSONObject.has("adUnitId") ? jSONObject.optString("adUnitId") : null;
            JSONArray optJSONArray = jSONObject.optJSONArray("instances");
            return new c(optString, optJSONArray != null ? C3315Ba.m17845b(optJSONArray) : null);
        }

        /* renamed from: b */
        private final List<c> m21114b(JSONObject jSONObject) {
            JSONArray optJSONArray = jSONObject.optJSONArray("preload");
            if (optJSONArray == null) {
                return C12994s00.f56619a;
            }
            C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8700Ax0 it = m29598w0.iterator();
            while (it.f700c) {
                c m21113a = m21113a(optJSONArray.optJSONObject(it.nextInt()));
                if (m21113a != null) {
                    arrayList.add(m21113a);
                }
            }
            return arrayList;
        }
    }

    /* renamed from: com.ironsource.ae$b */
    public static final class b {

        /* renamed from: a */
        private final List<String> f34514a;

        public b(JSONArray jSONArray) {
            AbstractC10379bz0.m10865q(jSONArray, C3624Se.f29846a);
            List<String> m17845b = C3315Ba.m17845b(jSONArray);
            AbstractC10379bz0.m10864p(m17845b, "jsonArrayToStringList(...)");
            this.f34514a = m17845b;
        }

        /* renamed from: a */
        public final List<String> m21117a() {
            return this.f34514a;
        }
    }

    /* renamed from: com.ironsource.ae$c */
    public static final class c {

        /* renamed from: a */
        private final String f34515a;

        /* renamed from: b */
        private final List<String> f34516b;

        public c(String str, List<String> list) {
            this.f34515a = str;
            this.f34516b = list;
        }

        /* renamed from: a */
        public final String m21120a() {
            return this.f34515a;
        }

        /* renamed from: b */
        public final List<String> m21121b() {
            return this.f34516b;
        }

        /* renamed from: c */
        public final String m21122c() {
            return this.f34515a;
        }

        /* renamed from: d */
        public final List<String> m21123d() {
            return this.f34516b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return AbstractC10379bz0.m10859k(this.f34515a, cVar.f34515a) && AbstractC10379bz0.m10859k(this.f34516b, cVar.f34516b);
        }

        public int hashCode() {
            String str = this.f34515a;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.f34516b;
            return hashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "AdUnitPreloadConfig(adUnitId=" + this.f34515a + ", instanceIds=" + this.f34516b + ")";
        }

        /* renamed from: a */
        public final c m21119a(String str, List<String> list) {
            return new c(str, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ c m21118a(c cVar, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cVar.f34515a;
            }
            if ((i & 2) != 0) {
                list = cVar.f34516b;
            }
            return cVar.m21119a(str, list);
        }
    }

    public C4902ae(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, C3624Se.f29846a);
        EnumC12072mN0[] values = EnumC12072mN0.values();
        int m29786e0 = AbstractC11112gW0.m29786e0(values.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        for (EnumC12072mN0 enumC12072mN0 : values) {
            JSONObject optJSONObject = jSONObject.optJSONObject(C3751Zf.m20365a(enumC12072mN0));
            if (optJSONObject == null) {
                optJSONObject = IronSourceNetworkBridge.jsonObjectInit();
            }
            linkedHashMap.put(enumC12072mN0, new a(optJSONObject));
        }
        this.f34508a = linkedHashMap;
    }

    /* renamed from: a */
    public final Map<EnumC12072mN0, a> m21112a() {
        return this.f34508a;
    }

    /* renamed from: a */
    public final List<c> m21111a(EnumC12072mN0 enumC12072mN0) {
        List<c> m21116b;
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        a aVar = this.f34508a.get(enumC12072mN0);
        return (aVar == null || (m21116b = aVar.m21116b()) == null) ? C12994s00.f56619a : m21116b;
    }
}
