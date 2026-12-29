package com.applovin.impl;

import android.text.TextUtils;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adjust.sdk.Constants;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.C2587g4;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import java.net.MalformedURLException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;
import p000.AbstractC8323vk;
import p000.InterfaceC0082BE;

/* renamed from: com.applovin.impl.r0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2737r0 {

    /* renamed from: f */
    private static final List f25344f = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");

    /* renamed from: a */
    private final C2782l f25345a;

    /* renamed from: b */
    private final C2803p f25346b;

    /* renamed from: c */
    private final C2587g4 f25347c;

    /* renamed from: d */
    private d f25348d;

    /* renamed from: e */
    private final Set f25349e = Collections.synchronizedSet(new HashSet());

    /* renamed from: com.applovin.impl.r0$b */
    public static class b {

        /* renamed from: a */
        private long f25350a;

        /* renamed from: b */
        private long f25351b;

        /* renamed from: a */
        public long m13923a() {
            return this.f25350a;
        }

        /* renamed from: b */
        public long m13924b() {
            return this.f25351b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m13919a(long j) {
            this.f25350a = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m13921b(long j) {
            this.f25351b = j;
        }
    }

    /* renamed from: com.applovin.impl.r0$c */
    public class c implements InterfaceC0082BE {

        /* renamed from: a */
        private final String f25352a;

        /* renamed from: b */
        private final C2797a f25353b;

        /* renamed from: c */
        private final String f25354c;

        /* renamed from: d */
        private final Object f25355d;

        /* renamed from: e */
        private final boolean f25356e;

        /* renamed from: f */
        private final b f25357f;

        /* renamed from: g */
        private final e f25358g;

        /* JADX WARN: Not initialized variable reg: 8, insn: 0x004f: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:76:0x004e */
        @Override // p000.InterfaceC0082BE
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C2587g4.d dVar) {
            MalformedURLException malformedURLException;
            int i;
            int i2;
            long m12399e = dVar.m12399e();
            Object obj = null;
            try {
                try {
                    i = dVar.m12397c();
                    try {
                        if (i > 0) {
                            try {
                                if (i < 200 || i >= 400) {
                                    this.f25358g.mo11565a(this.f25352a, i, null, null);
                                    return;
                                }
                                try {
                                    b bVar = this.f25357f;
                                    if (bVar != null) {
                                        bVar.m13919a(m12399e);
                                    }
                                    C2737r0.this.m13911a(this.f25354c, this.f25352a, i, m12399e);
                                    byte[] m12398d = dVar.m12398d();
                                    if (AbstractC2817t7.m15233h(C2782l.m14609p()) && (!this.f25356e || AbstractC2870z4.m15866b(m12398d) != AbstractC2870z4.a.V2)) {
                                        C2737r0.this.f25345a.m14709u().m14552a(m12398d != null ? new String(dVar.m12398d(), Charset.forName(Constants.ENCODING)) : "", this.f25352a, this.f25353b.m14892b() != null ? this.f25353b.m14892b().toString() : "");
                                    }
                                    if (m12398d == null) {
                                        this.f25358g.mo11567a(this.f25352a, this.f25355d, i);
                                        return;
                                    }
                                    String str = new String(dVar.m12398d(), Charset.forName(Constants.ENCODING));
                                    b bVar2 = this.f25357f;
                                    if (bVar2 != null) {
                                        bVar2.m13921b(m12398d.length);
                                        if (this.f25353b.m14910r()) {
                                            C2737r0.this.f25348d = new d(this.f25353b.m14898f(), m12398d.length, m12399e);
                                        }
                                    }
                                    if (this.f25356e) {
                                        String m15868b = AbstractC2870z4.m15868b(m12398d, C2737r0.this.f25345a);
                                        if (m15868b == null) {
                                            HashMap<String, String> hashMap = CollectionUtils.hashMap("url", StringUtils.getHostAndPath(this.f25352a));
                                            if (((Boolean) C2737r0.this.f25345a.m14652a(C2548c5.f23580T5)).booleanValue()) {
                                                CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, str, hashMap);
                                            }
                                            C2737r0.this.f25345a.m14617E().m12568d(C2595h2.f24334q1, hashMap);
                                        }
                                        str = m15868b;
                                    }
                                    try {
                                        this.f25358g.mo11567a(this.f25352a, C2737r0.this.m13908a(str, this.f25355d), i);
                                        return;
                                    } catch (Throwable th) {
                                        String str2 = "Unable to parse response from " + StringUtils.getHostAndPath(this.f25352a) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                                        C2803p unused = C2737r0.this.f25346b;
                                        if (C2803p.m15039a()) {
                                            C2737r0.this.f25346b.m15051a("ConnectionManager", str2, th);
                                        }
                                        C2737r0.this.f25345a.m14617E().m14053a("ConnectionManager", "failedToParseResponse", th, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(this.f25352a)));
                                        this.f25358g.mo11565a(this.f25352a, AppLovinErrorCodes.INVALID_RESPONSE, str2, null);
                                        return;
                                    }
                                } catch (MalformedURLException e) {
                                    e = e;
                                }
                            } catch (MalformedURLException e2) {
                                malformedURLException = e2;
                                i = i2;
                            }
                        } else {
                            try {
                                C2737r0.this.m13912a(this.f25354c, this.f25352a, i, m12399e, (Throwable) null);
                                this.f25358g.mo11565a(this.f25352a, i, null, null);
                                return;
                            } catch (MalformedURLException e3) {
                                e = e3;
                                i = i;
                            }
                        }
                    } catch (MalformedURLException e4) {
                        e = e4;
                    }
                    malformedURLException = e;
                } catch (Throwable th2) {
                    int m12396b = dVar.m12396b();
                    try {
                        byte[] m12400f = dVar.m12400f();
                        String str3 = new String(m12400f);
                        if (m12400f != null) {
                            if (this.f25356e) {
                                str3 = AbstractC2870z4.m15868b(m12400f, C2737r0.this.f25345a);
                            }
                            obj = C2737r0.this.m13908a(str3, this.f25355d);
                        }
                    } catch (Throwable unused2) {
                    }
                    C2737r0.this.m13912a(this.f25354c, this.f25352a, m12396b, m12399e, th2);
                    this.f25358g.mo11565a(this.f25352a, m12396b, th2.getMessage(), obj);
                    return;
                }
            } catch (MalformedURLException e5) {
                malformedURLException = e5;
                i = 0;
            }
            MalformedURLException malformedURLException2 = malformedURLException;
            if (this.f25355d != null) {
                C2737r0.this.m13912a(this.f25354c, this.f25352a, i, m12399e, malformedURLException2);
                this.f25358g.mo11565a(this.f25352a, -901, malformedURLException2.getMessage(), null);
            } else {
                C2737r0.this.m13911a(this.f25354c, this.f25352a, i, m12399e);
                this.f25358g.mo11567a(this.f25352a, this.f25355d, -901);
            }
        }

        private c(String str, C2797a c2797a, String str2, Object obj, boolean z, b bVar, e eVar) {
            this.f25352a = str;
            this.f25353b = c2797a;
            this.f25354c = str2;
            this.f25355d = obj;
            this.f25356e = z;
            this.f25357f = bVar;
            this.f25358g = eVar;
        }
    }

    /* renamed from: com.applovin.impl.r0$d */
    public static class d {

        /* renamed from: a */
        private final long f25360a = System.currentTimeMillis();

        /* renamed from: b */
        private final String f25361b;

        /* renamed from: c */
        private final long f25362c;

        /* renamed from: d */
        private final long f25363d;

        public d(String str, long j, long j2) {
            this.f25361b = str;
            this.f25362c = j;
            this.f25363d = j2;
        }

        /* renamed from: a */
        public boolean m13927a(Object obj) {
            return obj instanceof d;
        }

        /* renamed from: b */
        public long m13928b() {
            return this.f25362c;
        }

        /* renamed from: c */
        public long m13929c() {
            return this.f25360a;
        }

        /* renamed from: d */
        public String m13930d() {
            return this.f25361b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!dVar.m13927a(this) || m13929c() != dVar.m13929c() || m13928b() != dVar.m13928b() || m13926a() != dVar.m13926a()) {
                return false;
            }
            String m13930d = m13930d();
            String m13930d2 = dVar.m13930d();
            return m13930d != null ? m13930d.equals(m13930d2) : m13930d2 == null;
        }

        public int hashCode() {
            long m13929c = m13929c();
            long m13928b = m13928b();
            int i = ((((int) (m13929c ^ (m13929c >>> 32))) + 59) * 59) + ((int) (m13928b ^ (m13928b >>> 32)));
            long m13926a = m13926a();
            String m13930d = m13930d();
            return (((i * 59) + ((int) ((m13926a >>> 32) ^ m13926a))) * 59) + (m13930d == null ? 43 : m13930d.hashCode());
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + m13929c() + ", urlHostAndPathString=" + m13930d() + ", responseSizeBytes=" + m13928b() + ", connectionTimeMillis=" + m13926a() + ")";
        }

        /* renamed from: a */
        public long m13926a() {
            return this.f25363d;
        }
    }

    /* renamed from: com.applovin.impl.r0$e */
    public interface e {
        /* renamed from: a */
        void mo11565a(String str, int i, String str2, Object obj);

        /* renamed from: a */
        void mo11567a(String str, Object obj, int i);
    }

    public C2737r0(C2782l c2782l) {
        this.f25345a = c2782l;
        this.f25346b = c2782l.m14635Q();
        C2587g4 c2587g4 = new C2587g4(c2782l);
        this.f25347c = c2587g4;
        c2587g4.m12364a();
    }

    /* renamed from: c */
    private String m13914c(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }

    /* renamed from: b */
    public void m13918b(String str) {
        if (((Boolean) this.f25345a.m14652a(C2548c5.f23434B3)).booleanValue()) {
            String hostAndPath = StringUtils.getHostAndPath(str);
            if (TextUtils.isEmpty(hostAndPath)) {
                return;
            }
            this.f25349e.add(hostAndPath);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01fe A[Catch: all -> 0x0134, TRY_LEAVE, TryCatch #2 {all -> 0x0134, blocks: (B:97:0x00fb, B:100:0x0124, B:40:0x0162, B:42:0x0172, B:46:0x0194, B:49:0x01e4, B:52:0x01f3, B:54:0x01fe, B:55:0x0198, B:58:0x01a0, B:64:0x01b7, B:66:0x01bd, B:67:0x01d2, B:72:0x0181, B:75:0x0207, B:77:0x021f, B:78:0x022d, B:101:0x0120, B:61:0x01b1), top: B:96:0x00fb, inners: #3 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m13916a(com.applovin.impl.sdk.network.C2797a r18, com.applovin.impl.C2737r0.b r19, com.applovin.impl.C2737r0.e r20) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2737r0.m13916a(com.applovin.impl.sdk.network.a, com.applovin.impl.r0$b, com.applovin.impl.r0$e):void");
    }

    /* renamed from: a */
    public boolean m13917a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f25349e.contains(str);
    }

    /* renamed from: a */
    public d m13915a() {
        return this.f25348d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Object m13908a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        if (str != null && str.length() >= 3) {
            if (obj instanceof JSONObject) {
                return new JSONObject(str);
            }
            if (obj instanceof C2818t8) {
                return C2828u8.m15369a(str, this.f25345a);
            }
            if (obj instanceof String) {
                return str;
            }
            if (C2803p.m15039a()) {
                this.f25346b.m15053b("ConnectionManager", "Failed to process response of type '" + obj.getClass().getName() + "'");
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13911a(String str, String str2, int i, long j) {
        if (C2803p.m15039a()) {
            C2803p c2803p = this.f25346b;
            StringBuilder m35206q = AbstractC8323vk.m35206q("Successful ", str, " returned ", i, " in ");
            m35206q.append(j / 1000.0f);
            m35206q.append(" s over ");
            m35206q.append(AbstractC2747s0.m14047g(this.f25345a));
            m35206q.append(" to ");
            m35206q.append(m13914c(str2));
            c2803p.m15054d("ConnectionManager", m35206q.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13912a(String str, String str2, int i, long j, Throwable th) {
        if (C2803p.m15039a()) {
            C2803p c2803p = this.f25346b;
            StringBuilder m35206q = AbstractC8323vk.m35206q("Failed ", str, " returned ", i, " in ");
            m35206q.append(j / 1000.0f);
            m35206q.append(" s over ");
            m35206q.append(AbstractC2747s0.m14047g(this.f25345a));
            m35206q.append(" to ");
            m35206q.append(m13914c(str2));
            c2803p.m15051a("ConnectionManager", m35206q.toString(), th);
        }
    }
}
