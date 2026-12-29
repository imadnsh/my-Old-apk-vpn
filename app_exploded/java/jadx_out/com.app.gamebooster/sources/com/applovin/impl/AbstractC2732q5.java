package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.C2553d0;
import com.applovin.impl.C2563e0;
import com.applovin.impl.C2869z3;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2784n;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.FA2;

/* renamed from: com.applovin.impl.q5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2732q5 extends AbstractRunnableC2695n5 implements C2869z3.a, AppLovinBroadcastManager.Receiver {

    /* renamed from: g */
    protected final AbstractC2770b f25313g;

    /* renamed from: h */
    private AppLovinAdLoadListener f25314h;

    /* renamed from: i */
    protected final String f25315i;

    /* renamed from: j */
    private final C2784n f25316j;

    /* renamed from: k */
    private final Collection f25317k;

    /* renamed from: l */
    private volatile boolean f25318l;

    /* renamed from: m */
    private final Object f25319m;

    /* renamed from: n */
    protected ExecutorService f25320n;

    /* renamed from: o */
    protected ExecutorService f25321o;

    /* renamed from: p */
    protected List f25322p;

    /* renamed from: q */
    private C2553d0 f25323q;

    /* renamed from: com.applovin.impl.q5$a */
    public class a implements C2563e0.a {

        /* renamed from: a */
        final /* synthetic */ C2563e0.a f25324a;

        public a(C2563e0.a aVar) {
            this.f25324a = aVar;
        }

        @Override // com.applovin.impl.C2563e0.a
        /* renamed from: a */
        public void mo12047a(Uri uri) {
            if (uri == null) {
                C2803p c2803p = AbstractC2732q5.this.f25140c;
                if (C2803p.m15039a()) {
                    AbstractC2732q5 abstractC2732q5 = AbstractC2732q5.this;
                    abstractC2732q5.f25140c.m15053b(abstractC2732q5.f25139b, "Failed to cache video");
                }
                AbstractC2732q5.this.mo13846a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
                Bundle bundle = new Bundle();
                bundle.putLong(CreativeInfo.f40174c, AbstractC2732q5.this.f25313g.getAdIdNumber());
                AbstractC2732q5.this.f25138a.m14709u().m14547a(bundle, "video_caching_failed");
                return;
            }
            C2803p c2803p2 = AbstractC2732q5.this.f25140c;
            if (C2803p.m15039a()) {
                AbstractC2732q5 abstractC2732q52 = AbstractC2732q5.this;
                abstractC2732q52.f25140c.m15050a(abstractC2732q52.f25139b, "Finish caching video for ad #" + AbstractC2732q5.this.f25313g.getAdIdNumber() + ". Updating ad with cachedVideoURL = " + uri);
            }
            this.f25324a.mo12047a(uri);
        }
    }

    /* renamed from: com.applovin.impl.q5$b */
    public class b implements C2553d0.d {

        /* renamed from: a */
        final /* synthetic */ c f25326a;

        public b(c cVar) {
            this.f25326a = cVar;
        }

        @Override // com.applovin.impl.C2553d0.d
        /* renamed from: a */
        public void mo12048a(String str, boolean z) {
            if (z) {
                AbstractC2732q5.this.mo13846a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                return;
            }
            c cVar = this.f25326a;
            if (cVar != null) {
                cVar.mo13856a(str);
            }
        }
    }

    /* renamed from: com.applovin.impl.q5$c */
    public interface c {
        /* renamed from: a */
        void mo13856a(String str);
    }

    public AbstractC2732q5(String str, AbstractC2770b abstractC2770b, C2782l c2782l, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, c2782l);
        this.f25315i = UUID.randomUUID().toString();
        this.f25319m = new Object();
        if (abstractC2770b == null) {
            throw new IllegalArgumentException("No ad specified.");
        }
        this.f25313g = abstractC2770b;
        this.f25314h = appLovinAdLoadListener;
        this.f25316j = c2782l.m14624I();
        this.f25317k = m13839g();
        if (((Boolean) c2782l.m14652a(C2548c5.f23495J0)).booleanValue()) {
            if (c2782l.m14706s0().m12651e()) {
                this.f25320n = c2782l.m14706s0().m12639a();
                this.f25321o = c2782l.m14706s0().m12650d();
            } else {
                String mediationServeId = StringUtils.isValidString(abstractC2770b.getMediationServeId()) ? abstractC2770b.getMediationServeId() : UUID.randomUUID().toString();
                this.f25320n = c2782l.m14706s0().m12640a(AbstractC8323vk.m35202m("com.applovin.sdk.caching.", mediationServeId), ((Integer) c2782l.m14652a(C2548c5.f23511L0)).intValue());
                this.f25321o = c2782l.m14706s0().m12640a(AbstractC8323vk.m35202m("com.applovin.sdk.caching.html.", mediationServeId), ((Integer) c2782l.m14652a(C2548c5.f23519M0)).intValue());
            }
        }
    }

    /* renamed from: g */
    private Collection m13839g() {
        HashSet hashSet = new HashSet();
        for (char c2 : ((String) this.f25138a.m14652a(C2548c5.f23455E0)).toCharArray()) {
            hashSet.add(Character.valueOf(c2));
        }
        hashSet.add('\"');
        return hashSet;
    }

    @Override // com.applovin.impl.C2869z3.a
    /* renamed from: a */
    public void mo13847a(AbstractC2546c3 abstractC2546c3) {
        if (abstractC2546c3.m11934T().equalsIgnoreCase(this.f25313g.getMediationServeId())) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Updating flag for timeout...");
            }
            m13853f();
        }
        this.f25138a.m14673b0().m15851b(this);
    }

    /* renamed from: b */
    public Uri m13849b(String str) {
        return m13850b(str, this.f25313g.m14338V(), true);
    }

    /* renamed from: c */
    public String m13851c(String str, List list, boolean z) {
        try {
            InputStream m14837a = this.f25316j.m14837a(str, (String) null, list, z, AbstractC2615j2.m12719a((AppLovinAdImpl) this.f25313g));
            if (m14837a == null) {
                if (m14837a == null) {
                    return null;
                }
                m14837a.close();
                return null;
            }
            try {
                String m14840a = this.f25316j.m14840a(m14837a);
                m14837a.close();
                return m14840a;
            } finally {
            }
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25140c.m15051a(this.f25139b, "Unknown failure to read input stream.", th);
            }
            this.f25140c.m15052a(this.f25139b, th);
            this.f25138a.m14617E().m14049a(this.f25139b, "readInputStreamAsString", th);
            return null;
        }
    }

    /* renamed from: f */
    public void m13853f() {
        C2547c4 m14246i1;
        this.f25318l = true;
        AbstractC2770b abstractC2770b = this.f25313g;
        if ((abstractC2770b instanceof C2769a) && (m14246i1 = ((C2769a) abstractC2770b).m14246i1()) != null) {
            m14246i1.m11983c();
        }
        List list = this.f25322p;
        if (list != null && !list.isEmpty()) {
            Iterator it = this.f25322p.iterator();
            while (it.hasNext()) {
                ((AbstractCallableC2543c0) it.next()).m11867a(true);
            }
        }
        if (this.f25138a.m14706s0().m12651e()) {
            C2553d0 c2553d0 = this.f25323q;
            if (c2553d0 != null) {
                c2553d0.m12046c();
                return;
            }
            return;
        }
        ExecutorService executorService = this.f25320n;
        if (executorService != null) {
            executorService.shutdown();
            this.f25320n = null;
        }
        ExecutorService executorService2 = this.f25321o;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.f25321o = null;
        }
    }

    /* renamed from: h */
    public void m13854h() {
        this.f25138a.m14673b0().m15851b(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
        if (!this.f25138a.m14706s0().m12651e()) {
            ExecutorService executorService = this.f25320n;
            if (executorService != null) {
                executorService.shutdown();
                this.f25320n = null;
            }
            ExecutorService executorService2 = this.f25321o;
            if (executorService2 != null) {
                executorService2.shutdown();
                this.f25321o = null;
            }
        }
        MaxAdFormat m15265d = this.f25313g.getAdZone().m15265d();
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23648c1)).booleanValue() && m15265d != null && m15265d.isFullscreenAd()) {
            this.f25138a.m14687i().m14478b(this.f25313g);
        }
        this.f25138a.m14682f0().m12499a(this.f25315i);
    }

    /* renamed from: i */
    public boolean m13855i() {
        return this.f25318l;
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        if (map != null && map.get("ad") == this.f25313g) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Updating flag for ad dismissal...");
            }
            m13853f();
            AppLovinBroadcastManager.unregisterReceiver(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f25313g.m14361b1()) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Subscribing to timeout events...");
            }
            this.f25138a.m14673b0().m15850a(this);
        }
        AbstractC2770b abstractC2770b = this.f25313g;
        if (!(abstractC2770b instanceof C2769a) || ((C2769a) abstractC2770b).m14246i1() == null) {
            return;
        }
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.sdk.ad_did_dismiss"));
    }

    /* renamed from: b */
    public Uri m13850b(String str, List list, boolean z) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Caching video " + str + "...");
        }
        int m14835a = this.f25138a.m14624I().m14835a(str, this.f25313g);
        Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) this.f25313g);
        String m14838a = this.f25316j.m14838a(m13514a(), str, this.f25313g.getCachePrefix(), list, z, m14835a, this.f25315i, m12719a);
        if (!StringUtils.isValidString(m14838a)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Failed to cache video: " + str);
            }
            m13848a(str, "cacheVideo", m12719a);
            mo13846a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            return null;
        }
        File m14836a = this.f25316j.m14836a(m14838a, m13514a());
        if (m14836a == null) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to retrieve File from cached video filename = " + m14838a);
            }
            m13848a(m14838a, "retrieveVideoFile", m12719a);
            return null;
        }
        Uri fromFile = Uri.fromFile(m14836a);
        if (fromFile == null) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to create URI from cached video file = " + m14836a);
            }
            m13848a(m14838a, "extractUriFromVideoFile", m12719a);
            return null;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Finish caching video for ad #" + this.f25313g.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + m14838a);
        }
        return fromFile;
    }

    /* renamed from: e */
    public void mo13852e() {
        synchronized (this.f25319m) {
            try {
                if (this.f25314h == null) {
                    return;
                }
                if (C2803p.m15039a()) {
                    this.f25140c.m15050a(this.f25139b, "Rendered new ad:" + this.f25313g);
                }
                AppLovinAdLoadListener appLovinAdLoadListener = this.f25314h;
                this.f25314h = null;
                AppLovinSdkUtils.runOnUiThread(new FA2(3, this, appLovinAdLoadListener));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public List m13845a(List list) {
        this.f25322p = list;
        return this.f25138a.m14706s0().m12637a(list, this.f25320n);
    }

    /* renamed from: a */
    public C2563e0 m13842a(String str, C2563e0.a aVar) {
        return m13843a(str, this.f25313g.m14338V(), true, aVar);
    }

    /* renamed from: a */
    public C2563e0 m13843a(String str, List list, boolean z, C2563e0.a aVar) {
        if (TextUtils.isEmpty(str)) {
            if (!C2803p.m15039a()) {
                return null;
            }
            this.f25140c.m15050a(this.f25139b, "No video to cache, skipping...");
            return null;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Caching video " + str + "...");
        }
        return new C2563e0(str, this.f25313g, list, z, this.f25315i, this.f25138a, new a(aVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x003e, code lost:
    
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m13837c(java.lang.String r13, java.util.List r14, com.applovin.impl.sdk.p011ad.AbstractC2770b r15) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.AbstractC2732q5.m13837c(java.lang.String, java.util.List, com.applovin.impl.sdk.ad.b):java.lang.String");
    }

    /* renamed from: a */
    public C2553d0 m13841a(String str, List list, c cVar) {
        C2553d0 c2553d0 = new C2553d0(str, this.f25313g, list, this.f25321o, this.f25315i, this.f25138a, new b(cVar));
        this.f25323q = c2553d0;
        return c2553d0;
    }

    /* renamed from: a */
    public Uri m13840a(String str, List list, boolean z) {
        try {
            int m14835a = this.f25138a.m14624I().m14835a(str, this.f25313g);
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) this.f25313g);
            String m14838a = this.f25316j.m14838a(m13514a(), str, this.f25313g.getCachePrefix(), list, z, m14835a, this.f25315i, m12719a);
            if (StringUtils.isValidString(m14838a)) {
                File m14836a = this.f25316j.m14836a(m14838a, m13514a());
                if (m14836a != null) {
                    Uri fromFile = Uri.fromFile(m14836a);
                    if (fromFile != null) {
                        return fromFile;
                    }
                    if (C2803p.m15039a()) {
                        this.f25140c.m15053b(this.f25139b, "Unable to extract Uri from image file");
                    }
                    m13848a(m14838a, "extractUriFromImageFile", m12719a);
                    return null;
                }
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "Unable to retrieve File from cached image filename = " + m14838a);
                }
                m13848a(m14838a, "retrieveImageFile", m12719a);
                return null;
            }
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Failed to cache image: " + str);
            }
            m13848a(str, "cacheImageResource", m12719a);
            return null;
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25140c.m15051a(this.f25139b, "Failed to cache image at url = " + str, th);
            }
            Map m12719a2 = AbstractC2615j2.m12719a((AppLovinAdImpl) this.f25313g);
            CollectionUtils.putStringIfValid("url", str, m12719a2);
            this.f25138a.m14617E().m14053a(this.f25139b, "cacheImageResource", th, m12719a2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0039, code lost:
    
        continue;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m13836b(java.lang.String r12, java.util.List r13, com.applovin.impl.sdk.p011ad.AbstractC2770b r14) {
        /*
            r11 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 == 0) goto L8
            goto Lfd
        L8:
            com.applovin.impl.sdk.l r0 = r11.f25138a
            com.applovin.impl.c5 r1 = com.applovin.impl.C2548c5.f23463F0
            java.lang.Object r0 = r0.m14652a(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L28
            boolean r13 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r13 == 0) goto Lfd
            com.applovin.impl.sdk.p r13 = r11.f25140c
            java.lang.String r14 = r11.f25139b
            java.lang.String r0 = "Resource caching is disabled, skipping cache..."
            r13.m15050a(r14, r0)
            return r12
        L28:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            java.util.List r1 = r14.m14332S()
            java.util.List r2 = r14.m14315J()
            java.util.Iterator r13 = r13.iterator()
        L39:
            boolean r3 = r13.hasNext()
            if (r3 == 0) goto Lfe
            java.lang.Object r3 = r13.next()
            java.lang.String r3 = (java.lang.String) r3
            r4 = 0
            r5 = r4
        L47:
            int r6 = r0.length()
            if (r4 >= r6) goto L39
            boolean r4 = r11.m13855i()
            if (r4 == 0) goto L55
            goto Lfd
        L55:
            int r4 = r0.indexOf(r3, r5)
            r5 = -1
            if (r4 != r5) goto L5d
            goto L39
        L5d:
            int r5 = r0.length()
            r6 = r4
        L62:
            java.util.Collection r7 = r11.f25317k
            char r8 = r0.charAt(r6)
            java.lang.Character r8 = java.lang.Character.valueOf(r8)
            boolean r7 = r7.contains(r8)
            if (r7 != 0) goto L77
            if (r6 >= r5) goto L77
            int r6 = r6 + 1
            goto L62
        L77:
            if (r6 <= r4) goto Lee
            if (r6 == r5) goto Lee
            int r5 = r3.length()
            int r5 = r5 + r4
            java.lang.String r5 = r0.substring(r5, r6)
            java.lang.String r7 = p000.AbstractC0804Lz.m4593j(r3, r5)
            boolean r8 = com.applovin.impl.sdk.utils.StringUtils.isValidString(r5)
            if (r8 == 0) goto Ldc
            boolean r8 = r2.contains(r7)
            if (r8 != 0) goto Ldc
            android.net.Uri r5 = r11.m13834a(r3, r5)
            if (r5 == 0) goto La9
            java.lang.String r8 = r5.toString()
            r0.replace(r4, r6, r8)
            java.lang.String r5 = r5.toString()
            r14.m14353a(r5, r7)
            goto Leb
        La9:
            boolean r5 = r1.contains(r7)
            if (r5 == 0) goto Lb7
            r5 = -203(0xffffffffffffff35, float:NaN)
            r11.mo13846a(r5)
            r5 = 1
            r11.f25318l = r5
        Lb7:
            boolean r5 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r5 == 0) goto Ld2
            com.applovin.impl.sdk.p r5 = r11.f25140c
            java.lang.String r8 = r11.f25139b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Failed to cache HTML Resource: "
            r9.<init>(r10)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            r5.m15053b(r8, r9)
        Ld2:
            java.util.Map r5 = com.applovin.impl.AbstractC2615j2.m12719a(r14)
            java.lang.String r8 = "cacheHtmlResource"
            r11.m13848a(r7, r8, r5)
            goto Leb
        Ldc:
            boolean r7 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r7 == 0) goto Leb
            com.applovin.impl.sdk.p r7 = r11.f25140c
            java.lang.String r8 = r11.f25139b
            java.lang.String r9 = "Skip caching of optional or non-resource: "
            p000.AbstractC13186t92.m34600r(r9, r5, r7, r8)
        Leb:
            r5 = r6
            goto L47
        Lee:
            boolean r13 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r13 == 0) goto Lfd
            com.applovin.impl.sdk.p r13 = r11.f25140c
            java.lang.String r14 = r11.f25139b
            java.lang.String r0 = "Unable to cache resource; ad HTML is invalid."
            r13.m15053b(r14, r0)
        Lfd:
            return r12
        Lfe:
            java.lang.String r12 = r0.toString()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.AbstractC2732q5.m13836b(java.lang.String, java.util.List, com.applovin.impl.sdk.ad.b):java.lang.String");
    }

    /* renamed from: a */
    public String m13844a(String str, List list, AbstractC2770b abstractC2770b) {
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23623Z0)).booleanValue()) {
            return m13837c(str, list, abstractC2770b);
        }
        return m13836b(str, list, abstractC2770b);
    }

    /* renamed from: a */
    private Uri m13834a(String str, String str2) {
        File m14836a = this.f25316j.m14836a(AbstractC2817t7.m15152a(Uri.parse(str2), this.f25313g.getCachePrefix(), this.f25138a), C2782l.m14609p());
        if (m14836a == null) {
            return null;
        }
        String m4593j = AbstractC0804Lz.m4593j(str, str2);
        if (!this.f25316j.m14845a(m14836a, m4593j, (String) null, Arrays.asList(str), this.f25138a.m14624I().m14835a(m4593j, this.f25313g), this.f25315i, AbstractC2615j2.m12719a((AppLovinAdImpl) this.f25313g))) {
            return null;
        }
        return Uri.parse("file://" + m14836a.getAbsolutePath());
    }

    /* renamed from: a */
    public void mo13846a(int i) {
        synchronized (this.f25319m) {
            try {
                if (this.f25314h == null) {
                    return;
                }
                if (C2803p.m15039a()) {
                    this.f25140c.m15050a(this.f25139b, "Calling back ad load failed with error code: " + i);
                }
                AppLovinAdLoadListener appLovinAdLoadListener = this.f25314h;
                this.f25314h = null;
                appLovinAdLoadListener.failedToReceiveAd(i);
                m13853f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13835a(AppLovinAdLoadListener appLovinAdLoadListener) {
        appLovinAdLoadListener.adReceived(this.f25313g);
    }

    /* renamed from: a */
    public void m13848a(String str, String str2, Map map) {
        HashMap hashMap = new HashMap(map);
        CollectionUtils.putStringIfValid("url", str, hashMap);
        this.f25138a.m14617E().m12564a(C2595h2.f24283Y0, str2, hashMap);
    }
}
