package com.vungle.ads.internal.signals;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.AbstractC9028Gz0;

/* renamed from: com.vungle.ads.internal.signals.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6262c {
    public static final C6261b Companion = new C6261b();

    /* renamed from: a */
    public final int f42535a;

    /* renamed from: b */
    public final String f42536b;

    /* renamed from: c */
    public long f42537c;

    /* renamed from: d */
    public List f42538d;

    /* renamed from: e */
    public long f42539e;

    /* renamed from: f */
    public int f42540f;

    /* renamed from: g */
    public List f42541g;

    /* renamed from: h */
    public int f42542h;

    /* renamed from: i */
    public int f42543i;

    /* renamed from: j */
    public int f42544j;

    /* renamed from: k */
    public int f42545k;

    /* renamed from: l */
    public int f42546l;

    public C6262c(int i) {
        this.f42535a = i;
        this.f42536b = AbstractC8432xM.m35719e("randomUUID().toString()");
        this.f42537c = System.currentTimeMillis() / 1000;
        this.f42538d = new ArrayList();
        this.f42541g = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x002f, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(r0, r1) == false) goto L7;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28331a(com.vungle.ads.internal.signals.C6262c r6, p000.InterfaceC7592lC r7, p000.C9009Gp1 r8) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.signals.C6262c.m28331a(com.vungle.ads.internal.signals.c, lC, Gp1):void");
    }

    /* renamed from: b */
    public final List m28335b() {
        return this.f42538d;
    }

    /* renamed from: c */
    public final List m28337c() {
        return this.f42541g;
    }

    /* renamed from: d */
    public final void m28339d(int i) {
        this.f42545k = i;
    }

    /* renamed from: e */
    public final void m28340e(int i) {
        this.f42543i = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6262c) && this.f42535a == ((C6262c) obj).f42535a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f42535a);
    }

    public final String toString() {
        return AbstractC8323vk.m35204o(AbstractC3251l.m17298a("SessionData(sessionCount="), this.f42535a, ')');
    }

    /* renamed from: b */
    public final void m28336b(int i) {
        this.f42546l = i;
    }

    /* renamed from: c */
    public final void m28338c(int i) {
        this.f42544j = i;
    }

    /* renamed from: a */
    public final String m28332a() {
        return this.f42536b;
    }

    /* renamed from: a */
    public final void m28334a(ArrayList arrayList) {
        AbstractC10379bz0.m10865q(arrayList, "<set-?>");
        this.f42541g = arrayList;
    }

    public /* synthetic */ C6262c(int i, int i2, String str, long j, List list, long j2, int i3, List list2, int i4, int i5, int i6, int i7, int i8) {
        if (1 != (i & 1)) {
            AbstractC9028Gz0.m2870a0(i, 1, C6260a.f42533a.getDescriptor());
            throw null;
        }
        this.f42535a = i2;
        if ((i & 2) == 0) {
            this.f42536b = AbstractC8432xM.m35719e("randomUUID().toString()");
        } else {
            this.f42536b = str;
        }
        if ((i & 4) == 0) {
            this.f42537c = System.currentTimeMillis() / 1000;
        } else {
            this.f42537c = j;
        }
        if ((i & 8) == 0) {
            this.f42538d = new ArrayList();
        } else {
            this.f42538d = list;
        }
        if ((i & 16) == 0) {
            this.f42539e = 0L;
        } else {
            this.f42539e = j2;
        }
        if ((i & 32) == 0) {
            this.f42540f = 0;
        } else {
            this.f42540f = i3;
        }
        if ((i & 64) == 0) {
            this.f42541g = new ArrayList();
        } else {
            this.f42541g = list2;
        }
        if ((i & 128) == 0) {
            this.f42542h = 0;
        } else {
            this.f42542h = i4;
        }
        if ((i & 256) == 0) {
            this.f42543i = 0;
        } else {
            this.f42543i = i5;
        }
        if ((i & 512) == 0) {
            this.f42544j = 0;
        } else {
            this.f42544j = i6;
        }
        if ((i & 1024) == 0) {
            this.f42545k = 0;
        } else {
            this.f42545k = i7;
        }
        if ((i & 2048) == 0) {
            this.f42546l = 0;
        } else {
            this.f42546l = i8;
        }
    }

    /* renamed from: a */
    public final void m28333a(int i) {
        this.f42542h = i;
    }
}
