package com.applovin.impl.sdk;

import android.os.SystemClock;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2827u7;
import com.applovin.impl.C2854x6;
import com.applovin.impl.InterfaceC2834v4;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdType;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
import p000.RunnableC12808qs1;
import p000.RunnableC1397V5;

/* renamed from: com.applovin.impl.sdk.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2774d {

    /* renamed from: b */
    private static final File f25628b = new File(C2782l.m14609p().getFilesDir(), "al/persisted-ads");

    /* renamed from: a */
    private final C2782l f25629a;

    /* renamed from: com.applovin.impl.sdk.d$a */
    public static class a implements InterfaceC2834v4 {

        /* renamed from: a */
        private final String f25630a;

        /* renamed from: b */
        private final AppLovinAdType f25631b;

        /* renamed from: c */
        private final boolean f25632c;

        /* renamed from: d */
        private final long f25633d;

        /* renamed from: e */
        private final long f25634e;

        public a(String str, AppLovinAdType appLovinAdType, boolean z, long j, long j2) {
            this.f25630a = str;
            this.f25631b = appLovinAdType;
            this.f25632c = z;
            this.f25633d = j;
            this.f25634e = j2;
        }

        /* renamed from: a */
        public boolean m14450a(Object obj) {
            return obj instanceof a;
        }

        /* renamed from: b */
        public long m14451b() {
            return this.f25634e;
        }

        /* renamed from: c */
        public long m14452c() {
            return this.f25633d;
        }

        /* renamed from: d */
        public String m14453d() {
            return this.f25630a + "_" + this.f25631b;
        }

        /* renamed from: e */
        public String m14454e() {
            return this.f25630a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.m14450a(this)) {
                return false;
            }
            String m14454e = m14454e();
            String m14454e2 = aVar.m14454e();
            if (m14454e != null ? !m14454e.equals(m14454e2) : m14454e2 != null) {
                return false;
            }
            AppLovinAdType m14455f = m14455f();
            AppLovinAdType m14455f2 = aVar.m14455f();
            return m14455f != null ? m14455f.equals(m14455f2) : m14455f2 == null;
        }

        /* renamed from: f */
        public AppLovinAdType m14455f() {
            return this.f25631b;
        }

        /* renamed from: g */
        public boolean m14456g() {
            return this.f25632c;
        }

        public int hashCode() {
            String m14454e = m14454e();
            int hashCode = m14454e == null ? 43 : m14454e.hashCode();
            AppLovinAdType m14455f = m14455f();
            return ((hashCode + 59) * 59) + (m14455f != null ? m14455f.hashCode() : 43);
        }

        public String toString() {
            return "AdPersistenceFileService.PersistedAdFilePath(id=" + m14454e() + ", type=" + m14455f() + ", isAdServerAd=" + m14456g() + ", expiryTimeMillis=" + m14452c() + ", appLaunchTimestamp=" + m14451b() + ")";
        }

        /* renamed from: a */
        public static a m14447a(AbstractC2770b abstractC2770b) {
            return m14448a(abstractC2770b, 0L, 0L);
        }

        /* renamed from: a */
        public static a m14448a(AbstractC2770b abstractC2770b, long j, long j2) {
            if (abstractC2770b == null) {
                return null;
            }
            return new a(StringUtils.isValidString(abstractC2770b.getMediationServeId()) ? abstractC2770b.getMediationServeId() : UUID.randomUUID().toString(), abstractC2770b.getType(), abstractC2770b instanceof C2769a, SystemClock.elapsedRealtime() + j, j2);
        }

        /* renamed from: a */
        public static a m14449a(JSONObject jSONObject, C2782l c2782l) {
            String string = JsonUtils.getString(jSONObject, "id", "");
            String string2 = JsonUtils.getString(jSONObject, "type", "");
            Boolean bool = JsonUtils.getBoolean(jSONObject, "is_ad_server_ad", null);
            long j = JsonUtils.getLong(jSONObject, "expiry_time_millis", 0L);
            long j2 = JsonUtils.getLong(jSONObject, "app_launch_timestamp", 0L);
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || bool == null) {
                return null;
            }
            return new a(string, AppLovinAdType.fromString(string2), bool.booleanValue(), j, j2);
        }

        @Override // com.applovin.impl.InterfaceC2834v4
        /* renamed from: a */
        public JSONObject mo11577a() {
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "id", this.f25630a);
            JsonUtils.putString(jSONObject, "type", this.f25631b.toString());
            JsonUtils.putBoolean(jSONObject, "is_ad_server_ad", this.f25632c);
            JsonUtils.putLong(jSONObject, "expiry_time_millis", this.f25633d);
            JsonUtils.putLong(jSONObject, "app_launch_timestamp", this.f25634e);
            return jSONObject;
        }
    }

    /* renamed from: com.applovin.impl.sdk.d$b */
    public interface b {
        /* renamed from: a */
        void mo11149a(a aVar);
    }

    /* renamed from: com.applovin.impl.sdk.d$c */
    public interface c {
        /* renamed from: a */
        void mo1847a(AbstractC2770b abstractC2770b, String str);
    }

    public C2774d(C2782l c2782l) {
        this.f25629a = c2782l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14435a(AbstractC2770b abstractC2770b, b bVar) {
        a m14448a = a.m14448a(abstractC2770b, ((Long) this.f25629a.m14652a(C2548c5.f23666e1)).longValue(), C2782l.m14608o());
        File m14434a = m14434a(m14448a);
        if (m14434a == null) {
            m14439a("Could not persist incompatible ad", abstractC2770b, bVar);
            return;
        }
        try {
            JSONObject mo11577a = abstractC2770b.mo11577a();
            if (mo11577a == null) {
                m14439a("Could not serialize ad for persistence", abstractC2770b, bVar);
                return;
            }
            if (this.f25629a.m14624I().m14846a((InputStream) new ByteArrayInputStream(mo11577a.toString().getBytes(Constants.ENCODING)), m14434a, true)) {
                m14436a(m14448a, abstractC2770b, bVar);
            } else {
                m14439a("Failed to write persisted ad to disk", abstractC2770b, bVar);
            }
        } catch (Throwable th) {
            m14439a("Ad could not be persisted", abstractC2770b, bVar);
            this.f25629a.m14617E().m14055a("AdPersistenceFileService", th, CollectionUtils.map("error_message", "Ad could not be persisted"));
        }
    }

    /* renamed from: b */
    public void m14445b(AbstractC2770b abstractC2770b, b bVar) {
        if (m14441b()) {
            this.f25629a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25629a, "persistAd", new RunnableC12808qs1(this, abstractC2770b, bVar, 15)), C2609i6.b.CACHING);
        } else {
            m14439a("Ad Persistence directory could not be created", abstractC2770b, bVar);
        }
    }

    /* renamed from: b */
    private boolean m14441b() {
        File file = f25628b;
        if (file.exists()) {
            return true;
        }
        return file.mkdir();
    }

    /* renamed from: b */
    public void m14446b(a aVar) {
        File m14434a = m14434a(aVar);
        if (m14434a != null) {
            m14434a.delete();
        }
    }

    /* renamed from: a */
    public void m14443a(a aVar, c cVar) {
        File m14434a = m14434a(aVar);
        if (m14434a != null && m14434a.exists()) {
            this.f25629a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25629a, "retrievePersistedAd", new RunnableC1397V5(this, m14434a, cVar, aVar, 24)), C2609i6.b.OTHER);
        } else {
            cVar.mo1847a(null, "Persisted ad could not be retrieved: Retrieval failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14438a(File file, c cVar, a aVar) {
        AbstractC2770b m15300a;
        String m14855f = this.f25629a.m14624I().m14855f(file);
        if (m14855f == null) {
            cVar.mo1847a(null, "Persisted ad could not be retrieved: Read failed");
            return;
        }
        try {
            JSONObject jsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(m14855f, new JSONObject());
            JsonUtils.putBoolean(JsonUtils.getJSONObject(jsonObjectFromJsonString, "full_response", new JSONObject()), "is_persisted_ad", true);
            if (aVar.m14456g()) {
                m15300a = C2769a.m14231a(jsonObjectFromJsonString, this.f25629a);
            } else {
                m15300a = C2827u7.m15300a(jsonObjectFromJsonString, this.f25629a);
            }
            if (m15300a == null) {
                cVar.mo1847a(null, "Persisted ad could not be retrieved: Deserialization failed");
            } else {
                cVar.mo1847a(m15300a, null);
            }
        } catch (Throwable th) {
            cVar.mo1847a(null, "Persisted ad could not be retrieved: Deserialization failed");
            this.f25629a.m14617E().m14055a("AdPersistenceFileService", th, CollectionUtils.map("error_message", "Persisted ad could not be retrieved: Deserialization failed"));
        }
    }

    /* renamed from: a */
    private File m14434a(a aVar) {
        if (aVar == null) {
            return null;
        }
        return new File(f25628b.getAbsolutePath() + "/" + aVar.m14453d());
    }

    /* renamed from: a */
    private void m14436a(a aVar, AbstractC2770b abstractC2770b, b bVar) {
        if (bVar == null) {
            return;
        }
        this.f25629a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25629a.m14635Q().m15050a("AdPersistenceFileService", "Ad was persisted successfully");
        }
        bVar.mo11149a(aVar);
        this.f25629a.m14683g().m12182a(C2595h2.f24282Y, abstractC2770b);
    }

    /* renamed from: a */
    private void m14439a(String str, AbstractC2770b abstractC2770b, b bVar) {
        if (bVar == null) {
            return;
        }
        this.f25629a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25629a.m14635Q().m15050a("AdPersistenceFileService", str);
        }
        bVar.mo11149a(null);
        Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b);
        CollectionUtils.putStringIfValid("error_message", str, m12719a);
        this.f25629a.m14683g().m12568d(C2595h2.f24284Z, m12719a);
    }

    /* renamed from: a */
    public void m14444a(List list) {
        File[] listFiles = f25628b.listFiles();
        if (listFiles == null) {
            return;
        }
        boolean z = false;
        for (File file : listFiles) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((a) it.next()).m14453d().equals(file.getName())) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z) {
                file.delete();
            }
        }
    }

    /* renamed from: a */
    public void m14442a() {
        File[] listFiles;
        File file = f25628b;
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                file2.delete();
            }
        }
    }
}
