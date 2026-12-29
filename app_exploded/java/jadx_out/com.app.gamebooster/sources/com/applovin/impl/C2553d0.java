package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.C2563e0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.d0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2553d0 extends AbstractCallableC2543c0 {

    /* renamed from: f */
    private final String f23889f;

    /* renamed from: g */
    private final AbstractC2770b f23890g;

    /* renamed from: h */
    private final List f23891h;

    /* renamed from: i */
    private final d f23892i;

    /* renamed from: j */
    private StringBuffer f23893j;

    /* renamed from: k */
    private final Object f23894k;

    /* renamed from: l */
    private final ExecutorService f23895l;

    /* renamed from: m */
    private final String f23896m;

    /* renamed from: n */
    private List f23897n;

    /* renamed from: o */
    private List f23898o;

    /* renamed from: com.applovin.impl.d0$a */
    public class a implements C2563e0.a {

        /* renamed from: a */
        final /* synthetic */ String f23899a;

        public a(String str) {
            this.f23899a = str;
        }

        @Override // com.applovin.impl.C2563e0.a
        /* renamed from: a */
        public void mo12047a(Uri uri) {
            if (uri != null) {
                if (((Boolean) C2553d0.this.f23371a.m14652a(C2548c5.f23583U0)).booleanValue()) {
                    synchronized (C2553d0.this.f23894k) {
                        StringUtils.replaceAll(C2553d0.this.f23893j, this.f23899a, uri.toString());
                    }
                } else {
                    StringUtils.replaceAll(C2553d0.this.f23893j, this.f23899a, uri.toString());
                }
                C2553d0.this.f23890g.m14353a(uri.toString(), this.f23899a);
                return;
            }
            C2803p c2803p = C2553d0.this.f23373c;
            if (C2803p.m15039a()) {
                C2553d0 c2553d0 = C2553d0.this;
                AbstractC13186t92.m34601s(new StringBuilder("Failed to cache JavaScript resource "), this.f23899a, c2553d0.f23373c, c2553d0.f23372b);
            }
            if (C2553d0.this.f23892i != null) {
                C2553d0.this.f23892i.mo12048a(C2553d0.this.f23889f, true);
            }
        }
    }

    /* renamed from: com.applovin.impl.d0$b */
    public class b implements C2563e0.a {

        /* renamed from: a */
        final /* synthetic */ String f23901a;

        /* renamed from: b */
        final /* synthetic */ String f23902b;

        /* renamed from: c */
        final /* synthetic */ String f23903c;

        public b(String str, String str2, String str3) {
            this.f23901a = str;
            this.f23902b = str2;
            this.f23903c = str3;
        }

        @Override // com.applovin.impl.C2563e0.a
        /* renamed from: a */
        public void mo12047a(Uri uri) {
            if (uri != null) {
                if (((Boolean) C2553d0.this.f23371a.m14652a(C2548c5.f23583U0)).booleanValue()) {
                    synchronized (C2553d0.this.f23894k) {
                        StringUtils.replaceAll(C2553d0.this.f23893j, this.f23901a, uri.toString());
                    }
                } else {
                    StringUtils.replaceAll(C2553d0.this.f23893j, this.f23901a, uri.toString());
                }
                C2553d0.this.f23890g.m14353a(uri.toString(), this.f23901a);
                return;
            }
            if (!C2553d0.this.f23890g.m14332S().contains(this.f23902b + this.f23903c) || C2553d0.this.f23892i == null) {
                return;
            }
            C2553d0.this.f23892i.mo12048a(C2553d0.this.f23889f, true);
        }
    }

    /* renamed from: com.applovin.impl.d0$c */
    public class c implements C2563e0.a {

        /* renamed from: a */
        final /* synthetic */ String f23905a;

        public c(String str) {
            this.f23905a = str;
        }

        @Override // com.applovin.impl.C2563e0.a
        /* renamed from: a */
        public void mo12047a(Uri uri) {
            if (uri == null) {
                if (C2553d0.this.f23892i != null) {
                    C2553d0.this.f23892i.mo12048a(C2553d0.this.f23889f, true);
                }
            } else {
                if (((Boolean) C2553d0.this.f23371a.m14652a(C2548c5.f23583U0)).booleanValue()) {
                    synchronized (C2553d0.this.f23894k) {
                        StringUtils.replaceAll(C2553d0.this.f23893j, this.f23905a, uri.toString());
                    }
                } else {
                    StringUtils.replaceAll(C2553d0.this.f23893j, this.f23905a, uri.toString());
                }
                C2553d0.this.f23890g.m14353a(uri.toString(), this.f23905a);
            }
        }
    }

    /* renamed from: com.applovin.impl.d0$d */
    public interface d {
        /* renamed from: a */
        void mo12048a(String str, boolean z);
    }

    public C2553d0(String str, AbstractC2770b abstractC2770b, List list, ExecutorService executorService, String str2, C2782l c2782l, d dVar) {
        super("AsyncTaskCacheHTMLResources", c2782l);
        this.f23889f = str;
        this.f23890g = abstractC2770b;
        this.f23891h = list;
        this.f23895l = executorService;
        this.f23896m = str2;
        this.f23892i = dVar;
        this.f23893j = new StringBuffer(str);
        this.f23894k = new Object();
    }

    /* renamed from: f */
    private HashSet m12043f() {
        HashSet hashSet = new HashSet();
        for (String str : StringUtils.getRegexMatches(StringUtils.match(this.f23889f, (String) this.f23371a.m14652a(C2548c5.f23787r5)), 1)) {
            if (this.f23375e.get()) {
                return null;
            }
            if (StringUtils.isValidString(str)) {
                hashSet.add(new C2563e0(str, this.f23890g, Collections.EMPTY_LIST, false, this.f23896m, this.f23371a, new a(str)));
            } else if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Skip caching of non-resource ", str, this.f23373c, this.f23372b);
            }
        }
        return hashSet;
    }

    /* renamed from: g */
    private Collection m12044g() {
        HashSet hashSet = new HashSet();
        for (char c2 : ((String) this.f23371a.m14652a(C2548c5.f23455E0)).toCharArray()) {
            hashSet.add(Character.valueOf(c2));
        }
        hashSet.add('\"');
        return hashSet;
    }

    /* renamed from: a */
    private void m12036a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f23895l.submit((C2563e0) it.next()));
        }
        this.f23898o = arrayList;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                ((Future) it2.next()).get();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0017, code lost:
    
        continue;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.HashSet m12040d() {
        /*
            r18 = this;
            r0 = r18
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            com.applovin.impl.sdk.ad.b r2 = r0.f23890g
            java.util.List r2 = r2.m14315J()
            java.util.Collection r3 = r0.m12044g()
            java.util.List r4 = r0.f23891h
            java.util.Iterator r4 = r4.iterator()
        L17:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lbf
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            r6 = 0
            r7 = r6
        L25:
            java.lang.String r8 = r0.f23889f
            int r8 = r8.length()
            if (r6 >= r8) goto L17
            java.util.concurrent.atomic.AtomicBoolean r6 = r0.f23375e
            boolean r6 = r6.get()
            r8 = 0
            if (r6 == 0) goto L37
            return r8
        L37:
            java.lang.String r6 = r0.f23889f
            int r6 = r6.indexOf(r5, r7)
            r7 = -1
            if (r6 != r7) goto L41
            goto L17
        L41:
            java.lang.String r7 = r0.f23889f
            int r7 = r7.length()
            r9 = r6
        L48:
            java.lang.String r10 = r0.f23889f
            char r10 = r10.charAt(r9)
            java.lang.Character r10 = java.lang.Character.valueOf(r10)
            boolean r10 = r3.contains(r10)
            if (r10 != 0) goto L5d
            if (r9 >= r7) goto L5d
            int r9 = r9 + 1
            goto L48
        L5d:
            if (r9 <= r6) goto Laf
            if (r9 == r7) goto Laf
            java.lang.String r7 = r0.f23889f
            int r8 = r5.length()
            int r8 = r8 + r6
            java.lang.String r7 = r7.substring(r8, r9)
            java.lang.String r11 = p000.AbstractC0804Lz.m4593j(r5, r7)
            boolean r8 = com.applovin.impl.sdk.utils.StringUtils.isValidString(r7)
            if (r8 == 0) goto L9d
            boolean r8 = r2.contains(r11)
            if (r8 != 0) goto L9d
            com.applovin.impl.e0 r10 = new com.applovin.impl.e0
            com.applovin.impl.sdk.ad.b r12 = r0.f23890g
            java.lang.String[] r8 = new java.lang.String[]{r5}
            java.util.List r13 = java.util.Arrays.asList(r8)
            java.lang.String r15 = r0.f23896m
            com.applovin.impl.sdk.l r8 = r0.f23371a
            com.applovin.impl.d0$b r14 = new com.applovin.impl.d0$b
            r14.<init>(r11, r5, r7)
            r17 = r14
            r14 = 1
            r16 = r8
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            r1.add(r10)
            goto Lac
        L9d:
            boolean r8 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r8 == 0) goto Lac
            com.applovin.impl.sdk.p r8 = r0.f23373c
            java.lang.String r10 = r0.f23372b
            java.lang.String r11 = "Skip caching of optional or non-resource "
            p000.AbstractC13186t92.m34600r(r11, r7, r8, r10)
        Lac:
            r7 = r9
            goto L25
        Laf:
            boolean r1 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r1 == 0) goto Lbe
            com.applovin.impl.sdk.p r1 = r0.f23373c
            java.lang.String r2 = r0.f23372b
            java.lang.String r3 = "Unable to cache resource; ad HTML is invalid."
            r1.m15053b(r2, r3)
        Lbe:
            return r8
        Lbf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2553d0.m12040d():java.util.HashSet");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0022, code lost:
    
        continue;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.HashSet m12042e() {
        /*
            r21 = this;
            r0 = r21
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            com.applovin.impl.sdk.ad.b r2 = r0.f23890g
            java.util.List r2 = r2.m14332S()
            com.applovin.impl.sdk.ad.b r3 = r0.f23890g
            java.util.List r3 = r3.m14315J()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Collection r5 = r0.m12044g()
            java.util.List r6 = r0.f23891h
            java.util.Iterator r6 = r6.iterator()
        L22:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lee
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            r8 = 0
            r9 = r8
        L30:
            java.lang.String r10 = r0.f23889f
            int r10 = r10.length()
            if (r8 >= r10) goto L22
            java.util.concurrent.atomic.AtomicBoolean r8 = r0.f23375e
            boolean r8 = r8.get()
            r10 = 0
            if (r8 == 0) goto L42
            return r10
        L42:
            java.lang.String r8 = r0.f23889f
            int r8 = r8.indexOf(r7, r9)
            r9 = -1
            if (r8 != r9) goto L4c
            goto L22
        L4c:
            java.lang.String r9 = r0.f23889f
            int r9 = r9.length()
            r11 = r8
        L53:
            java.lang.String r12 = r0.f23889f
            char r12 = r12.charAt(r11)
            java.lang.Character r12 = java.lang.Character.valueOf(r12)
            boolean r12 = r5.contains(r12)
            if (r12 != 0) goto L68
            if (r11 >= r9) goto L68
            int r11 = r11 + 1
            goto L53
        L68:
            if (r11 <= r8) goto Lde
            if (r11 == r9) goto Lde
            java.lang.String r9 = r0.f23889f
            int r10 = r7.length()
            int r10 = r10 + r8
            java.lang.String r9 = r9.substring(r10, r11)
            java.lang.String r13 = p000.AbstractC0804Lz.m4593j(r7, r9)
            boolean r10 = com.applovin.impl.sdk.utils.StringUtils.isValidString(r9)
            if (r10 == 0) goto Lc8
            boolean r10 = r3.contains(r13)
            if (r10 != 0) goto Lc8
            boolean r10 = r2.contains(r13)
            if (r10 == 0) goto Lb3
            com.applovin.impl.e0 r12 = new com.applovin.impl.e0
            com.applovin.impl.sdk.ad.b r14 = r0.f23890g
            java.lang.String[] r9 = new java.lang.String[]{r7}
            java.util.List r15 = java.util.Arrays.asList(r9)
            java.lang.String r9 = r0.f23896m
            com.applovin.impl.sdk.l r10 = r0.f23371a
            r20 = r2
            com.applovin.impl.d0$c r2 = new com.applovin.impl.d0$c
            r2.<init>(r13)
            r16 = 1
            r19 = r2
            r17 = r9
            r18 = r10
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r1.add(r12)
            goto Ld9
        Lb3:
            r20 = r2
            boolean r2 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r2 == 0) goto Lc4
            com.applovin.impl.sdk.p r2 = r0.f23373c
            java.lang.String r10 = r0.f23372b
            java.lang.String r12 = "Skip caching of uncategorized resource: "
            p000.AbstractC13186t92.m34600r(r12, r9, r2, r10)
        Lc4:
            r4.add(r13)
            goto Ld9
        Lc8:
            r20 = r2
            boolean r2 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r2 == 0) goto Ld9
            com.applovin.impl.sdk.p r2 = r0.f23373c
            java.lang.String r10 = r0.f23372b
            java.lang.String r12 = "Skip caching of optional or non-resource "
            p000.AbstractC13186t92.m34600r(r12, r9, r2, r10)
        Ld9:
            r9 = r11
            r2 = r20
            goto L30
        Lde:
            boolean r1 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r1 == 0) goto Led
            com.applovin.impl.sdk.p r1 = r0.f23373c
            java.lang.String r2 = r0.f23372b
            java.lang.String r3 = "Unable to cache resource; ad HTML is invalid."
            r1.m15053b(r2, r3)
        Led:
            return r10
        Lee:
            com.applovin.impl.sdk.ad.b r2 = r0.f23890g
            r2.m14354a(r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2553d0.m12042e():java.util.HashSet");
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean call() {
        HashSet m12043f;
        if (this.f23375e.get()) {
            return Boolean.FALSE;
        }
        if (TextUtils.isEmpty(this.f23889f)) {
            m12035a(this.f23889f);
            return Boolean.FALSE;
        }
        if (!((Boolean) this.f23371a.m14652a(C2548c5.f23463F0)).booleanValue()) {
            if (C2803p.m15039a()) {
                this.f23373c.m15050a(this.f23372b, "Resource caching is disabled, skipping cache...");
            }
            m12035a(this.f23889f);
            return Boolean.FALSE;
        }
        HashSet hashSet = new HashSet();
        HashSet m12042e = ((Boolean) this.f23371a.m14652a(C2548c5.f23623Z0)).booleanValue() ? m12042e() : m12040d();
        if (m12042e != null) {
            hashSet.addAll(m12042e);
        }
        if (((Boolean) this.f23371a.m14652a(C2548c5.f23778q5)).booleanValue() && (m12043f = m12043f()) != null) {
            hashSet.addAll(m12043f);
        }
        this.f23897n = new ArrayList(hashSet);
        if (this.f23375e.get()) {
            return Boolean.FALSE;
        }
        List list = this.f23897n;
        if (list == null || list.isEmpty()) {
            m12035a(this.f23889f);
            return Boolean.FALSE;
        }
        if (C2803p.m15039a()) {
            this.f23373c.m15050a(this.f23372b, "Executing " + this.f23897n.size() + " caching operations...");
        }
        if (this.f23371a.m14706s0().m12651e()) {
            m12036a(this.f23897n);
        } else {
            this.f23895l.invokeAll(this.f23897n);
        }
        if (((Boolean) this.f23371a.m14652a(C2548c5.f23583U0)).booleanValue()) {
            synchronized (this.f23894k) {
                m12035a(this.f23893j.toString());
            }
        } else {
            m12035a(this.f23893j.toString());
        }
        return Boolean.TRUE;
    }

    /* renamed from: c */
    public void m12046c() {
        List list = this.f23897n;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C2563e0) it.next()).m11867a(true);
            }
        }
        List<Future> list2 = this.f23898o;
        if (list2 != null) {
            for (Future future : list2) {
                if (!future.isDone()) {
                    future.cancel(true);
                }
            }
        }
    }

    /* renamed from: a */
    private void m12035a(String str) {
        d dVar;
        if (this.f23375e.get() || (dVar = this.f23892i) == null) {
            return;
        }
        dVar.mo12048a(str, false);
    }
}
