package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.browser.customtabs.CustomTabsIntent;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p000.AbstractC0411GI;
import p000.AbstractC8323vk;
import p000.AbstractC8560zI;
import p000.AbstractServiceConnectionC1087QI;
import p000.C0954OI;
import p000.C11156gm0;
import p000.C1155RI;
import p000.RunnableC12808qs1;
import p000.RunnableC1397V5;

/* renamed from: com.applovin.impl.g1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2584g1 {

    /* renamed from: a */
    private final C2782l f24151a;

    /* renamed from: b */
    private AbstractC0411GI f24152b;

    /* renamed from: com.applovin.impl.g1$a */
    public class a extends AbstractServiceConnectionC1087QI {
        public a() {
        }

        @Override // p000.AbstractServiceConnectionC1087QI
        public void onCustomTabsServiceConnected(ComponentName componentName, AbstractC0411GI abstractC0411GI) {
            C2584g1.this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                C2584g1.this.f24151a.m14635Q().m15050a("CustomTabsManager", "Connection successful: " + componentName);
            }
            C2584g1.this.f24152b = abstractC0411GI;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C2584g1.this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                C2584g1.this.f24151a.m14635Q().m15050a("CustomTabsManager", "Service disconnected: " + componentName);
            }
            C2584g1.this.f24152b = null;
        }
    }

    /* renamed from: com.applovin.impl.g1$b */
    public class b extends AbstractC8560zI {

        /* renamed from: a */
        private final WeakReference f24154a;

        public b(C2508a c2508a) {
            this.f24154a = new WeakReference(c2508a);
        }

        @Override // p000.AbstractC8560zI
        public void onNavigationEvent(int i, Bundle bundle) {
            C2508a c2508a = (C2508a) this.f24154a.get();
            if (c2508a == null) {
                C2584g1.this.f24151a.m14635Q();
                if (C2803p.m15039a()) {
                    C2584g1.this.f24151a.m14635Q().m15053b("CustomTabsManager", "Unable to track navigation event (" + i + "). Controller is null.");
                }
                return;
            }
            AbstractC2770b m11698g = c2508a.m11698g();
            if (m11698g == null) {
                C2584g1.this.f24151a.m14635Q();
                if (C2803p.m15039a()) {
                    C2584g1.this.f24151a.m14635Q().m15053b("CustomTabsManager", "Unable to track navigation event (" + i + "). No ad specified.");
                    return;
                }
                return;
            }
            switch (i) {
                case 1:
                    if (m11698g.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackCustomTabsNavigationStarted(m11698g);
                        break;
                    }
                    break;
                case 2:
                    if (m11698g.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackCustomTabsNavigationFinished(m11698g);
                        break;
                    }
                    break;
                case 3:
                    if (m11698g.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackCustomTabsNavigationFailed(m11698g);
                        break;
                    }
                    break;
                case 4:
                    if (m11698g.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackCustomTabsNavigationAborted(m11698g);
                        break;
                    }
                    break;
                case 5:
                    if (m11698g.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackCustomTabsTabShown(m11698g);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_shown"), null);
                    AbstractC2850x2.m15604c(c2508a.m11696e(), m11698g, c2508a.m11700i());
                    break;
                case 6:
                    if (m11698g.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackCustomTabsTabHidden(m11698g);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_hidden"), null);
                    AbstractC2850x2.m15536a(c2508a.m11696e(), m11698g, c2508a.m11700i());
                    break;
                default:
                    C2584g1.this.f24151a.m14635Q();
                    if (C2803p.m15039a()) {
                        C2584g1.this.f24151a.m14635Q().m15050a("CustomTabsManager", "Unknown navigation event: " + i);
                        break;
                    }
                    break;
            }
        }

        @Override // p000.AbstractC8560zI
        public void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
            C2584g1.this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                C2803p m14635Q = C2584g1.this.f24151a.m14635Q();
                StringBuilder sb = new StringBuilder("Validation ");
                AbstractC8323vk.m35208s(i, z ? "succeeded" : "failed", " for session-URL relation(", "), requestedOrigin(", sb);
                sb.append(uri);
                sb.append(")");
                m14635Q.m15050a("CustomTabsManager", sb.toString());
            }
        }
    }

    /* renamed from: com.applovin.impl.g1$c */
    public class c extends AbstractC8560zI {

        /* renamed from: a */
        private final WeakReference f24156a;

        public c(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.f24156a = new WeakReference(appLovinNativeAdImpl);
        }

        @Override // p000.AbstractC8560zI
        public void onNavigationEvent(int i, Bundle bundle) {
            AppLovinNativeAdImpl appLovinNativeAdImpl = (AppLovinNativeAdImpl) this.f24156a.get();
            if (appLovinNativeAdImpl == null) {
                C2584g1.this.f24151a.m14635Q();
                if (C2803p.m15039a()) {
                    C2584g1.this.f24151a.m14635Q().m15053b("CustomTabsManager", "Unable to track navigation event (" + i + "). Native ad is null.");
                }
                return;
            }
            switch (i) {
                case 1:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackNativeAdCustomTabsNavigationStarted(appLovinNativeAdImpl);
                        break;
                    }
                    break;
                case 2:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackNativeAdCustomTabsNavigationFinished(appLovinNativeAdImpl);
                        break;
                    }
                    break;
                case 3:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackNativeAdCustomTabsNavigationFailed(appLovinNativeAdImpl);
                        break;
                    }
                    break;
                case 4:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackNativeAdCustomTabsNavigationAborted(appLovinNativeAdImpl);
                        break;
                    }
                    break;
                case 5:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackNativeAdCustomTabsTabShown(appLovinNativeAdImpl);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_shown"), null);
                    break;
                case 6:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        C2584g1.this.f24151a.m14693l().trackNativeAdCustomTabsTabHidden(appLovinNativeAdImpl);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_hidden"), null);
                    break;
                default:
                    C2584g1.this.f24151a.m14635Q();
                    if (C2803p.m15039a()) {
                        C2584g1.this.f24151a.m14635Q().m15050a("CustomTabsManager", "Unknown navigation event: " + i);
                        break;
                    }
                    break;
            }
        }

        @Override // p000.AbstractC8560zI
        public void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
            C2584g1.this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                C2803p m14635Q = C2584g1.this.f24151a.m14635Q();
                StringBuilder sb = new StringBuilder("Validation ");
                AbstractC8323vk.m35208s(i, z ? "succeeded" : "failed", " for session-URL relation(", "), requestedOrigin(", sb);
                sb.append(uri);
                sb.append(")");
                m14635Q.m15050a("CustomTabsManager", sb.toString());
            }
        }
    }

    public C2584g1(C2782l c2782l) {
        this.f24151a = c2782l;
    }

    /* renamed from: safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91 */
    public static void m12331x5025ccdc(CustomTabsIntent p0, Context p1, Uri p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V");
        if (p2 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p2, C5666h.f41162a);
        p0.launchUrl(p1, p2);
    }

    /* renamed from: b */
    public void m12337b(List list, C1155RI c1155ri) {
        if (list.isEmpty()) {
            return;
        }
        if (c1155ri != null) {
            m12326a("warmup urls", new RunnableC12808qs1(this, list, c1155ri, 17));
            return;
        }
        this.f24151a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24151a.m14635Q().m15050a("CustomTabsManager", "Custom Tabs session is null, cannot warmup urls");
        }
    }

    /* renamed from: a */
    public void m12334a() {
        if (((Boolean) this.f24151a.m14652a(C2548c5.f23771p7)).booleanValue() && this.f24152b == null) {
            String m2545b = AbstractC0411GI.m2545b(C2782l.m14609p(), this.f24151a.m14674c(C2548c5.f23780q7), true);
            String m2545b2 = AbstractC0411GI.m2545b(C2782l.m14609p(), null, false);
            LinkedList linkedList = new LinkedList();
            if (((Boolean) this.f24151a.m14652a(C2548c5.f23789r7)).booleanValue()) {
                CollectionUtils.addUniqueObjectIfExists(m2545b2, linkedList);
                CollectionUtils.addUniqueObjectIfExists(m2545b, linkedList);
            } else {
                CollectionUtils.addUniqueObjectIfExists(m2545b, linkedList);
                CollectionUtils.addUniqueObjectIfExists(m2545b2, linkedList);
            }
            if (linkedList.isEmpty()) {
                this.f24151a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24151a.m14635Q().m15053b("CustomTabsManager", "Unable to find a supported Custom Tabs package name");
                    return;
                }
                return;
            }
            m12324a(linkedList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12328b(C2594h1 c2594h1, C1155RI c1155ri) {
        this.f24152b.m2547d();
        if (c2594h1 == null) {
            return;
        }
        Integer m12475e = c2594h1.m12475e();
        String m12472b = c2594h1.m12472b();
        if (m12475e == null || TextUtils.isEmpty(m12472b)) {
            return;
        }
        if (c1155ri == null) {
            this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24151a.m14635Q().m15053b("CustomTabsManager", "Cannot validate session-URL relation because the session is null");
                return;
            }
            return;
        }
        this.f24151a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24151a.m14635Q().m15050a("CustomTabsManager", "Validating session-URL relation: " + m12475e + " with digital asset link: " + m12472b);
        }
        int intValue = m12475e.intValue();
        Uri parse = Uri.parse(m12472b);
        if (intValue < 1 || intValue > 2) {
            return;
        }
        try {
            ((C11156gm0) c1155ri.f13022b).m29836k(c1155ri.f13023c, intValue, parse, new Bundle());
        } catch (RemoteException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (com.applovin.impl.sdk.C2803p.m15039a() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007f, code lost:
    
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m12324a(java.util.LinkedList r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Retrying with next package name..."
            java.lang.String r1 = "CustomTabsManager"
            r2 = 0
            android.content.Context r3 = com.applovin.impl.sdk.C2782l.m14609p()     // Catch: java.lang.Throwable -> L31
            java.lang.Object r4 = r7.poll()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L31
            com.applovin.impl.g1$a r5 = new com.applovin.impl.g1$a     // Catch: java.lang.Throwable -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L31
            boolean r2 = p000.AbstractC0411GI.m2544a(r3, r4, r5)     // Catch: java.lang.Throwable -> L31
            if (r2 != 0) goto L33
            com.applovin.impl.sdk.l r3 = r6.f24151a     // Catch: java.lang.Throwable -> L31
            r3.m14635Q()     // Catch: java.lang.Throwable -> L31
            boolean r3 = com.applovin.impl.sdk.C2803p.m15039a()     // Catch: java.lang.Throwable -> L31
            if (r3 == 0) goto L33
            com.applovin.impl.sdk.l r3 = r6.f24151a     // Catch: java.lang.Throwable -> L31
            com.applovin.impl.sdk.p r3 = r3.m14635Q()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = "Custom Tabs service not available"
            r3.m15053b(r1, r4)     // Catch: java.lang.Throwable -> L31
            goto L33
        L31:
            r3 = move-exception
            goto L47
        L33:
            if (r2 != 0) goto L7f
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L7f
            com.applovin.impl.sdk.l r2 = r6.f24151a
            r2.m14635Q()
            boolean r2 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r2 == 0) goto L7c
            goto L73
        L47:
            com.applovin.impl.sdk.l r4 = r6.f24151a     // Catch: java.lang.Throwable -> L5e
            r4.m14635Q()     // Catch: java.lang.Throwable -> L5e
            boolean r4 = com.applovin.impl.sdk.C2803p.m15039a()     // Catch: java.lang.Throwable -> L5e
            if (r4 == 0) goto L60
            com.applovin.impl.sdk.l r4 = r6.f24151a     // Catch: java.lang.Throwable -> L5e
            com.applovin.impl.sdk.p r4 = r4.m14635Q()     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = "Failed to bind to service"
            r4.m15051a(r1, r5, r3)     // Catch: java.lang.Throwable -> L5e
            goto L60
        L5e:
            r3 = move-exception
            goto L80
        L60:
            if (r2 != 0) goto L7f
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L7f
            com.applovin.impl.sdk.l r2 = r6.f24151a
            r2.m14635Q()
            boolean r2 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r2 == 0) goto L7c
        L73:
            com.applovin.impl.sdk.l r2 = r6.f24151a
            com.applovin.impl.sdk.p r2 = r2.m14635Q()
            r2.m15050a(r1, r0)
        L7c:
            r6.m12324a(r7)
        L7f:
            return
        L80:
            if (r2 != 0) goto L9f
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L9f
            com.applovin.impl.sdk.l r2 = r6.f24151a
            r2.m14635Q()
            boolean r2 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r2 == 0) goto L9c
            com.applovin.impl.sdk.l r2 = r6.f24151a
            com.applovin.impl.sdk.p r2 = r2.m14635Q()
            r2.m15050a(r1, r0)
        L9c:
            r6.m12324a(r7)
        L9f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2584g1.m12324a(java.util.LinkedList):void");
    }

    /* renamed from: a */
    public C1155RI m12332a(C2508a c2508a) {
        if (this.f24152b == null) {
            this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24151a.m14635Q().m15050a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
            }
            return null;
        }
        this.f24151a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24151a.m14635Q().m15050a("CustomTabsManager", "Starting Custom Tabs session");
        }
        try {
            C1155RI m2546c = this.f24152b.m2546c(new b(c2508a));
            m12317a(m2546c, c2508a.m11698g());
            return m2546c;
        } catch (Exception e) {
            this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24151a.m14635Q().m15051a("CustomTabsManager", "Failed to create Custom Tabs session", e);
            }
            return null;
        }
    }

    /* renamed from: a */
    public C1155RI m12333a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (this.f24152b == null) {
            this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24151a.m14635Q().m15050a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
            }
            return null;
        }
        this.f24151a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24151a.m14635Q().m15050a("CustomTabsManager", "Starting Custom Tabs session");
        }
        try {
            C1155RI m2546c = this.f24152b.m2546c(new c(appLovinNativeAdImpl));
            m12318a(m2546c, appLovinNativeAdImpl);
            return m2546c;
        } catch (Exception e) {
            this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24151a.m14635Q().m15051a("CustomTabsManager", "Failed to create Custom Tabs session", e);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12325a(List list, C1155RI c1155ri) {
        this.f24151a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24151a.m14635Q().m15050a("CustomTabsManager", "Warming up URLs: " + list);
        }
        String str = (String) list.remove(0);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.customtabs.otherurls.URL", Uri.parse(str2));
            arrayList.add(bundle);
        }
        boolean m6323a = c1155ri.m6323a(Uri.parse(str), arrayList);
        this.f24151a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24151a.m14635Q().m15050a("CustomTabsManager", "Warmup for URLs ".concat(m6323a ? "succeeded" : "failed"));
        }
    }

    /* renamed from: a */
    public void m12335a(Uri uri, C2508a c2508a, Activity activity) {
        if (c2508a.m11699h() == null) {
            this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24151a.m14635Q().m15053b("CustomTabsManager", "Unable to launch URL in Custom Tabs. No Custom Tabs session found.");
            }
            m12319a(uri, activity);
            return;
        }
        if (m12326a("launch uri", new RunnableC1397V5(this, (Object) c2508a, activity, uri, 26))) {
            this.f24151a.m14699o0().pauseForClick();
            return;
        }
        this.f24151a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24151a.m14635Q().m15053b("CustomTabsManager", "Opening in Custom Tabs failed: " + uri);
        }
        m12319a(uri, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12320a(C2508a c2508a, Activity activity, Uri uri) {
        m12331x5025ccdc(m12313a(c2508a, activity), activity, uri);
    }

    /* renamed from: a */
    public boolean m12336a(Uri uri, AppLovinNativeAdImpl appLovinNativeAdImpl, Activity activity) {
        if (appLovinNativeAdImpl.getCustomTabsSession() == null) {
            this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24151a.m14635Q().m15053b("CustomTabsManager", "Unable to launch URL in Custom Tabs. No Custom Tabs session found.");
            }
            m12319a(uri, activity);
            return false;
        }
        boolean m12326a = m12326a("launch uri", new RunnableC1397V5(this, (Object) appLovinNativeAdImpl, activity, uri, 25));
        if (m12326a) {
            this.f24151a.m14699o0().pauseForClick();
            return m12326a;
        }
        this.f24151a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24151a.m14635Q().m15053b("CustomTabsManager", "Opening in Custom Tabs failed: " + uri);
        }
        m12319a(uri, activity);
        return m12326a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12323a(AppLovinNativeAdImpl appLovinNativeAdImpl, Activity activity, Uri uri) {
        m12331x5025ccdc(m12315a(appLovinNativeAdImpl, activity), activity, uri);
    }

    /* renamed from: a */
    private void m12317a(C1155RI c1155ri, AbstractC2770b abstractC2770b) {
        if (abstractC2770b == null || !abstractC2770b.isCustomTabsClientWarmupEnabled()) {
            return;
        }
        m12322a(abstractC2770b.getCustomTabsSettings(), c1155ri);
    }

    /* renamed from: a */
    private void m12318a(C1155RI c1155ri, AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (appLovinNativeAdImpl == null || !appLovinNativeAdImpl.isCustomTabsClientWarmupEnabled()) {
            return;
        }
        m12322a(appLovinNativeAdImpl.getCustomTabsSettings(), c1155ri);
    }

    /* renamed from: a */
    private void m12322a(C2594h1 c2594h1, C1155RI c1155ri) {
        m12326a("client warmup", new RunnableC12808qs1(this, c2594h1, c1155ri, 16));
    }

    /* renamed from: a */
    private CustomTabsIntent m12313a(C2508a c2508a, Activity activity) {
        AbstractC2770b m11698g = c2508a.m11698g();
        return m12314a(m11698g != null ? m11698g.getCustomTabsSettings() : null, m11698g != null ? m11698g.getCustomTabsHeaders() : Bundle.EMPTY, c2508a.m11699h(), activity);
    }

    /* renamed from: a */
    private CustomTabsIntent m12315a(AppLovinNativeAdImpl appLovinNativeAdImpl, Activity activity) {
        return m12314a(appLovinNativeAdImpl.getCustomTabsSettings(), appLovinNativeAdImpl.getCustomTabsHeaders(), appLovinNativeAdImpl.getCustomTabsSession(), activity);
    }

    /* renamed from: a */
    private CustomTabsIntent m12314a(C2594h1 c2594h1, Bundle bundle, C1155RI c1155ri, Activity activity) {
        this.f24151a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24151a.m14635Q().m15050a("CustomTabsManager", "Creating Custom Tabs intent");
        }
        C0954OI c0954oi = new C0954OI(c1155ri);
        boolean booleanValue = ((Boolean) this.f24151a.m14652a(C2548c5.f23798s7)).booleanValue();
        Intent intent = c0954oi.f10801a;
        if (booleanValue) {
            c0954oi.f10803c = ActivityOptions.makeCustomAnimation(activity, C2912R.anim.applovin_slide_up_animation, C2912R.anim.applovin_slide_down_animation);
            intent.putExtra(CustomTabsIntent.EXTRA_EXIT_ANIMATION_BUNDLE, ActivityOptions.makeCustomAnimation(activity, C2912R.anim.applovin_slide_up_animation, C2912R.anim.applovin_slide_down_animation).toBundle());
        }
        if (c2594h1 != null) {
            Integer m12478h = c2594h1.m12478h();
            if (m12478h != null) {
                int intValue = m12478h.intValue() | (-16777216);
                Bundle bundle2 = new Bundle();
                bundle2.putInt(CustomTabsIntent.EXTRA_TOOLBAR_COLOR, intValue);
                c0954oi.f10805e = bundle2;
            }
            Integer m12471a = c2594h1.m12471a();
            if (m12471a != null) {
                int intValue2 = m12471a.intValue() | (-16777216);
                if (c0954oi.f10804d == null) {
                    c0954oi.f10804d = new SparseArray();
                }
                SparseArray sparseArray = c0954oi.f10804d;
                Bundle bundle3 = new Bundle();
                bundle3.putInt(CustomTabsIntent.EXTRA_TOOLBAR_COLOR, intValue2);
                sparseArray.put(2, bundle3);
            }
            Boolean m12479i = c2594h1.m12479i();
            if (m12479i != null) {
                intent.putExtra(CustomTabsIntent.EXTRA_ENABLE_URLBAR_HIDING, m12479i.booleanValue());
            }
            Boolean m12477g = c2594h1.m12477g();
            if (m12477g != null) {
                intent.putExtra(CustomTabsIntent.EXTRA_TITLE_VISIBILITY_STATE, m12477g.booleanValue() ? 1 : 0);
            }
            Boolean m12473c = c2594h1.m12473c();
            if (m12473c != null) {
                c0954oi.f10807g = m12473c.booleanValue();
            }
            Integer m12476f = c2594h1.m12476f();
            if (m12476f != null) {
                c0954oi.m5192b(m12476f.intValue());
            }
        }
        CustomTabsIntent m5191a = c0954oi.m5191a();
        if (c2594h1 != null) {
            String m12474d = c2594h1.m12474d();
            if (m12474d != null) {
                m5191a.intent.putExtra("android.intent.extra.REFERRER", Uri.parse(m12474d));
            }
            if (!bundle.isEmpty()) {
                m5191a.intent.putExtra("com.android.browser.headers", bundle);
            }
        }
        return m5191a;
    }

    /* renamed from: a */
    private void m12319a(Uri uri, Activity activity) {
        if (((Boolean) this.f24151a.m14652a(C2548c5.f23807t7)).booleanValue()) {
            AbstractC2734q7.m13870a(uri, activity, this.f24151a);
        }
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_failure"), CollectionUtils.map("url", uri));
    }

    /* renamed from: a */
    private boolean m12326a(String str, Runnable runnable) {
        try {
            this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24151a.m14635Q().m15050a("CustomTabsManager", "Running operation: " + str);
            }
            runnable.run();
            this.f24151a.m14635Q();
            if (!C2803p.m15039a()) {
                return true;
            }
            this.f24151a.m14635Q().m15050a("CustomTabsManager", "Finished operation: " + str);
            return true;
        } catch (Throwable th) {
            this.f24151a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24151a.m14635Q().m15051a("CustomTabsManager", "Failed to run operation: " + str, th);
            }
            this.f24151a.m14617E().m14049a("CustomTabsManager", str, th);
            return false;
        }
    }
}
