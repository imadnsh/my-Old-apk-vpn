package p000;

import android.net.Uri;
import android.os.Build;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;

/* renamed from: Ir0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C9120Ir0 {

    /* renamed from: a */
    public final EnumC9012Gr0 f6635a;

    /* renamed from: b */
    public final Uri f6636b;

    /* renamed from: c */
    public final int f6637c;

    /* renamed from: d */
    public File f6638d;

    /* renamed from: e */
    public final boolean f6639e;

    /* renamed from: f */
    public final boolean f6640f;

    /* renamed from: g */
    public final C10192ar0 f6641g;

    /* renamed from: h */
    public final FH1 f6642h;

    /* renamed from: i */
    public final LJ1 f6643i;

    /* renamed from: j */
    public final C8464xs f6644j;

    /* renamed from: k */
    public final EnumC10039Zr1 f6645k;

    /* renamed from: l */
    public final EnumC9066Hr0 f6646l;

    /* renamed from: m */
    public final int f6647m;

    /* renamed from: n */
    public final boolean f6648n;

    /* renamed from: o */
    public final boolean f6649o;

    /* renamed from: p */
    public final InterfaceC8849Dq1 f6650p;

    /* renamed from: q */
    public final EnumC0099BV f6651q;

    public C9120Ir0(C9174Jr0 c9174Jr0) {
        this.f6635a = c9174Jr0.f7464g;
        Uri uri = c9174Jr0.f7458a;
        this.f6636b = uri;
        int i = -1;
        if (uri != null) {
            if (Ck2.m1381c(uri)) {
                i = 0;
            } else if (uri.getPath() != null && "file".equals(Ck2.m1380b(uri))) {
                String m4148a = KY0.m4148a(uri.getPath());
                i = m4148a != null ? E12.m1735v0(m4148a, "video/", false) : false ? 2 : 3;
            } else if ("content".equals(Ck2.m1380b(uri))) {
                i = 4;
            } else if ("asset".equals(Ck2.m1380b(uri))) {
                i = 5;
            } else if ("res".equals(Ck2.m1380b(uri))) {
                i = 6;
            } else if ("data".equals(uri.getScheme())) {
                i = 7;
            } else if ("android.resource".equals(Ck2.m1380b(uri))) {
                i = 8;
            }
        }
        this.f6637c = i;
        this.f6639e = c9174Jr0.f7465h;
        this.f6640f = c9174Jr0.f7466i;
        this.f6641g = c9174Jr0.f7463f;
        this.f6642h = c9174Jr0.f7461d;
        LJ1 lj1 = c9174Jr0.f7462e;
        this.f6643i = lj1 == null ? LJ1.f8622b : lj1;
        this.f6644j = c9174Jr0.f7469l;
        this.f6645k = c9174Jr0.f7467j;
        this.f6646l = c9174Jr0.f7459b;
        boolean z = (c9174Jr0.f7460c & 48) == 0 && (Ck2.m1381c(c9174Jr0.f7458a) || C9174Jr0.m3915c(c9174Jr0.f7458a));
        this.f6648n = z;
        int i2 = c9174Jr0.f7460c;
        this.f6647m = !z ? i2 | 48 : i2;
        this.f6649o = (i2 & 15) == 0;
        this.f6650p = c9174Jr0.f7468k;
        this.f6651q = c9174Jr0.f7470m;
    }

    /* renamed from: a */
    public final boolean m3682a() {
        return Build.VERSION.SDK_INT >= 29 && this.f6640f;
    }

    /* renamed from: b */
    public final synchronized File m3683b() {
        try {
            if (this.f6638d == null) {
                this.f6636b.getPath().getClass();
                this.f6638d = new File(this.f6636b.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f6638d;
    }

    /* renamed from: c */
    public final boolean m3684c(int i) {
        return (i & this.f6647m) == 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9120Ir0)) {
            return false;
        }
        C9120Ir0 c9120Ir0 = (C9120Ir0) obj;
        c9120Ir0.getClass();
        if (this.f6648n != c9120Ir0.f6648n || this.f6649o != c9120Ir0.f6649o || !C90.m1112y(this.f6636b, c9120Ir0.f6636b) || !C90.m1112y(this.f6635a, c9120Ir0.f6635a)) {
            return false;
        }
        if (!C90.m1112y(null, null) || !C90.m1112y(this.f6638d, c9120Ir0.f6638d) || !C90.m1112y(this.f6644j, c9120Ir0.f6644j) || !C90.m1112y(this.f6641g, c9120Ir0.f6641g) || !C90.m1112y(this.f6642h, c9120Ir0.f6642h) || !C90.m1112y(this.f6645k, c9120Ir0.f6645k) || !C90.m1112y(this.f6646l, c9120Ir0.f6646l) || !C90.m1112y(Integer.valueOf(this.f6647m), Integer.valueOf(c9120Ir0.f6647m)) || !C90.m1112y(null, null) || !C90.m1112y(null, null) || !C90.m1112y(this.f6651q, c9120Ir0.f6651q) || !C90.m1112y(this.f6643i, c9120Ir0.f6643i) || this.f6640f != c9120Ir0.f6640f) {
            return false;
        }
        InterfaceC8849Dq1 interfaceC8849Dq1 = this.f6650p;
        InterfaceC0993Os mo1388b = interfaceC8849Dq1 != null ? interfaceC8849Dq1.mo1388b() : null;
        InterfaceC8849Dq1 interfaceC8849Dq12 = c9120Ir0.f6650p;
        return C90.m1112y(mo1388b, interfaceC8849Dq12 != null ? interfaceC8849Dq12.mo1388b() : null);
    }

    public final int hashCode() {
        InterfaceC8849Dq1 interfaceC8849Dq1 = this.f6650p;
        return AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(AbstractC13263th0.m34727t(0, this.f6635a), this.f6636b), Boolean.FALSE), this.f6644j), this.f6645k), this.f6646l), Integer.valueOf(this.f6647m)), Boolean.valueOf(this.f6648n)), Boolean.valueOf(this.f6649o)), this.f6641g), null), this.f6642h), this.f6643i), interfaceC8849Dq1 != null ? interfaceC8849Dq1.mo1388b() : null), null), this.f6651q), 0), Boolean.valueOf(this.f6640f));
    }

    public final String toString() {
        C7473jU m1094j0 = C90.m1094j0(this);
        m1094j0.m31524f(this.f6636b, "uri");
        m1094j0.m31524f(this.f6635a, "cacheChoice");
        m1094j0.m31524f(this.f6641g, "decodeOptions");
        m1094j0.m31524f(this.f6650p, "postprocessor");
        m1094j0.m31524f(this.f6645k, HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        m1094j0.m31524f(this.f6642h, "resizeOptions");
        m1094j0.m31524f(this.f6643i, "rotationOptions");
        m1094j0.m31524f(this.f6644j, "bytesRange");
        m1094j0.m31524f(null, "resizingAllowedOverride");
        m1094j0.m31524f(this.f6651q, "downsampleOverride");
        m1094j0.m31523e("progressiveRenderingEnabled", this.f6639e);
        m1094j0.m31523e("localThumbnailPreviewsEnabled", false);
        m1094j0.m31523e("loadThumbnailOnly", this.f6640f);
        m1094j0.m31524f(this.f6646l, "lowestPermittedRequestLevel");
        m1094j0.m31522d(this.f6647m, "cachesDisabled");
        m1094j0.m31523e("isDiskCacheEnabled", this.f6648n);
        m1094j0.m31523e("isMemoryCacheEnabled", this.f6649o);
        m1094j0.m31524f(null, "decodePrefetches");
        m1094j0.m31522d(0, "delayMs");
        return m1094j0.toString();
    }
}
