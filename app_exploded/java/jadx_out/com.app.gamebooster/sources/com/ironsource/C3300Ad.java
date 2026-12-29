package com.ironsource;

import java.util.Arrays;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.GD0;

/* renamed from: com.ironsource.Ad */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3300Ad {

    /* renamed from: a */
    private boolean f28013a;

    /* renamed from: b */
    private String f28014b;

    /* renamed from: c */
    private boolean f28015c;

    /* renamed from: d */
    private int f28016d;

    /* renamed from: e */
    private int[] f28017e;

    /* renamed from: f */
    private int[] f28018f;

    public C3300Ad() {
        this(false, null, false, 0, null, null, 63, null);
    }

    /* renamed from: a */
    public final boolean m17638a() {
        return this.f28013a;
    }

    /* renamed from: b */
    public final String m17639b() {
        return this.f28014b;
    }

    /* renamed from: c */
    public final boolean m17642c() {
        return this.f28015c;
    }

    /* renamed from: d */
    public final int m17643d() {
        return this.f28016d;
    }

    /* renamed from: e */
    public final int[] m17644e() {
        return this.f28017e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3300Ad)) {
            return false;
        }
        C3300Ad c3300Ad = (C3300Ad) obj;
        return this.f28013a == c3300Ad.f28013a && AbstractC10379bz0.m10859k(this.f28014b, c3300Ad.f28014b) && this.f28015c == c3300Ad.f28015c && this.f28016d == c3300Ad.f28016d && AbstractC10379bz0.m10859k(this.f28017e, c3300Ad.f28017e) && AbstractC10379bz0.m10859k(this.f28018f, c3300Ad.f28018f);
    }

    /* renamed from: f */
    public final int[] m17645f() {
        return this.f28018f;
    }

    /* renamed from: g */
    public final boolean m17646g() {
        return this.f28015c;
    }

    /* renamed from: h */
    public final int m17647h() {
        return this.f28016d;
    }

    public int hashCode() {
        int m2519a = GD0.m2519a(this.f28016d, AbstractC13186t92.m34587e(AbstractC13186t92.m34585c(Boolean.hashCode(this.f28013a) * 31, 31, this.f28014b), 31, this.f28015c), 31);
        int[] iArr = this.f28017e;
        int hashCode = (m2519a + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        int[] iArr2 = this.f28018f;
        return hashCode + (iArr2 != null ? Arrays.hashCode(iArr2) : 0);
    }

    /* renamed from: i */
    public final boolean m17648i() {
        return this.f28013a;
    }

    /* renamed from: j */
    public final String m17649j() {
        return this.f28014b;
    }

    /* renamed from: k */
    public final int[] m17650k() {
        return this.f28018f;
    }

    /* renamed from: l */
    public final int[] m17651l() {
        return this.f28017e;
    }

    public String toString() {
        boolean z = this.f28013a;
        String str = this.f28014b;
        boolean z2 = this.f28015c;
        int i = this.f28016d;
        String arrays = Arrays.toString(this.f28017e);
        String arrays2 = Arrays.toString(this.f28018f);
        StringBuilder sb = new StringBuilder("PixelSettings(pixelEventsEnabled=");
        sb.append(z);
        sb.append(", pixelEventsUrl=");
        sb.append(str);
        sb.append(", pixelEventsCompression=");
        sb.append(z2);
        sb.append(", pixelEventsCompressionLevel=");
        sb.append(i);
        sb.append(", pixelOptOut=");
        return AbstractC8432xM.m35722h(sb, arrays, ", pixelOptIn=", arrays2, ")");
    }

    public C3300Ad(boolean z, String str, boolean z2, int i, int[] iArr, int[] iArr2) {
        AbstractC10379bz0.m10865q(str, "pixelEventsUrl");
        this.f28013a = z;
        this.f28014b = str;
        this.f28015c = z2;
        this.f28016d = i;
        this.f28017e = iArr;
        this.f28018f = iArr2;
    }

    /* renamed from: a */
    public final C3300Ad m17633a(boolean z, String str, boolean z2, int i, int[] iArr, int[] iArr2) {
        AbstractC10379bz0.m10865q(str, "pixelEventsUrl");
        return new C3300Ad(z, str, z2, i, iArr, iArr2);
    }

    /* renamed from: b */
    public final void m17640b(boolean z) {
        this.f28013a = z;
    }

    /* renamed from: a */
    public static /* synthetic */ C3300Ad m17632a(C3300Ad c3300Ad, boolean z, String str, boolean z2, int i, int[] iArr, int[] iArr2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = c3300Ad.f28013a;
        }
        if ((i2 & 2) != 0) {
            str = c3300Ad.f28014b;
        }
        if ((i2 & 4) != 0) {
            z2 = c3300Ad.f28015c;
        }
        if ((i2 & 8) != 0) {
            i = c3300Ad.f28016d;
        }
        if ((i2 & 16) != 0) {
            iArr = c3300Ad.f28017e;
        }
        if ((i2 & 32) != 0) {
            iArr2 = c3300Ad.f28018f;
        }
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        return c3300Ad.m17633a(z, str, z2, i, iArr3, iArr4);
    }

    /* renamed from: b */
    public final void m17641b(int[] iArr) {
        this.f28017e = iArr;
    }

    /* renamed from: a */
    public final void m17635a(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f28014b = str;
    }

    /* renamed from: a */
    public final void m17636a(boolean z) {
        this.f28015c = z;
    }

    /* renamed from: a */
    public final void m17634a(int i) {
        this.f28016d = i;
    }

    /* renamed from: a */
    public final void m17637a(int[] iArr) {
        this.f28018f = iArr;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ C3300Ad(boolean r2, java.lang.String r3, boolean r4, int r5, int[] r6, int[] r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L5
            r2 = 1
        L5:
            r9 = r8 & 2
            if (r9 == 0) goto Lb
            java.lang.String r3 = "https://o-sdk.mediation.unity3d.com/mediation?adUnit=3"
        Lb:
            r9 = r8 & 4
            if (r9 == 0) goto L10
            r4 = 0
        L10:
            r9 = r8 & 8
            if (r9 == 0) goto L15
            r5 = -1
        L15:
            r9 = r8 & 16
            r0 = 0
            if (r9 == 0) goto L1b
            r6 = r0
        L1b:
            r8 = r8 & 32
            if (r8 == 0) goto L27
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2e
        L27:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2e:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3300Ad.<init>(boolean, java.lang.String, boolean, int, int[], int[], int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
