package com.applovin.impl;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.ironsource.C3447Ig;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p000.AbstractC13186t92;
import p000.Yz2;

/* renamed from: com.applovin.impl.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2612j implements AppLovinCommunicatorSubscriber {

    /* renamed from: a */
    private final C2782l f24510a;

    /* renamed from: b */
    private final Object f24511b = new Object();

    /* renamed from: c */
    private final LinkedHashMap f24512c = new a();

    /* renamed from: d */
    private final Set f24513d = Collections.synchronizedSet(new HashSet());

    /* renamed from: com.applovin.impl.j$a */
    public class a extends LinkedHashMap {
        public a() {
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > 16;
        }
    }

    /* renamed from: com.applovin.impl.j$b */
    public interface b {
        void onCreativeIdGenerated(String str, String str2);
    }

    public C2612j(C2782l c2782l) {
        this.f24510a = c2782l;
        if (m12677c()) {
            AppLovinCommunicator.getInstance(C2782l.m14609p()).subscribe(this, "safedk_ad_info");
        }
    }

    /* renamed from: b */
    public void m12680b(b bVar) {
        this.f24513d.remove(bVar);
    }

    /* renamed from: c */
    public void m12681c(String str) {
        this.f24510a.m14635Q();
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Removing ad info for serve id: ", str, this.f24510a.m14635Q(), "AdReviewManager");
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f24511b) {
            this.f24512c.remove(str);
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "j";
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("safedk_ad_info".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle bundle = appLovinCommunicatorMessage.getMessageData().getBundle("public");
            if (bundle == null) {
                this.f24510a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24510a.m14635Q().m15057k("AdReviewManager", "Received SafeDK ad info without public data");
                    return;
                }
                return;
            }
            Bundle bundle2 = appLovinCommunicatorMessage.getMessageData().getBundle("private");
            if (bundle2 == null) {
                this.f24510a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24510a.m14635Q().m15057k("AdReviewManager", "Received SafeDK ad info without private data");
                    return;
                }
                return;
            }
            if (MaxAdFormat.formatFromString(bundle2.getString("ad_format")) == null) {
                this.f24510a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24510a.m14635Q().m15057k("AdReviewManager", "Received SafeDK ad info without ad format");
                    return;
                }
                return;
            }
            String string = bundle2.getString("id");
            if (TextUtils.isEmpty(string)) {
                this.f24510a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24510a.m14635Q().m15057k("AdReviewManager", "Received SafeDK ad info without serve id");
                    return;
                }
                return;
            }
            synchronized (this.f24511b) {
                try {
                    this.f24510a.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f24510a.m14635Q().m15050a("AdReviewManager", "Storing current SafeDK ad info for serve id: " + string + ", public data: " + bundle);
                    }
                    this.f24512c.put(string, bundle);
                } catch (Throwable th) {
                    throw th;
                }
            }
            String string2 = bundle.getString("ad_review_creative_id");
            this.f24510a.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Received SafeDK ad info with Ad Review creative id: ", string2, this.f24510a.m14635Q(), "AdReviewManager");
            }
            if (!StringUtils.isValidString(string2) || this.f24513d.isEmpty()) {
                return;
            }
            HashSet hashSet = new HashSet(this.f24513d);
            this.f24510a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24510a.m14635Q().m15050a("AdReviewManager", "Notifying listeners: " + this.f24513d);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                this.f24510a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f24510a, "creativeIdGenerated", new Yz2(this, (b) it.next(), string, string2, 0)), C2609i6.b.OTHER);
            }
        }
    }

    /* renamed from: b */
    public static String m12675b() {
        return m12676b(C3447Ig.f28626b);
    }

    /* renamed from: a */
    public Bundle m12678a(String str) {
        Bundle bundle;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f24511b) {
            bundle = (Bundle) this.f24512c.get(str);
        }
        this.f24510a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24510a.m14635Q().m15050a("AdReviewManager", "Retrieved ad info (" + bundle + ") for serve id: " + str);
        }
        return bundle;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Try blocks wrapping queue limit reached! Please report as an issue!
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:95)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* renamed from: b */
    private static java.lang.String m12676b(java.lang.String r2) {
        /*
            java.lang.Class<com.applovin.quality.AppLovinQualityService> r0 = com.applovin.quality.AppLovinQualityService.class
            goto L9
        L3:
            java.lang.String r0 = "com.safedk.android.SafeDK"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L15
        L9:
            r1 = 0
            java.lang.reflect.Method r2 = r0.getMethod(r2, r1)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = r2.invoke(r1, r1)     // Catch: java.lang.Throwable -> L15
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L15
            return r2
        L15:
            java.lang.String r2 = ""
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2612j.m12676b(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public void m12679a(b bVar) {
        this.f24513d.add(bVar);
    }

    /* renamed from: a */
    public static String m12672a() {
        return m12676b("getSdkKey");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12673a(b bVar, String str, String str2) {
        this.f24510a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24510a.m14635Q().m15050a("AdReviewManager", "Notifying Ad Review creative id generated for listener: " + bVar);
        }
        bVar.onCreativeIdGenerated(str, str2);
    }

    /* renamed from: c */
    public static boolean m12677c() {
        return StringUtils.isValidString(m12675b());
    }
}
