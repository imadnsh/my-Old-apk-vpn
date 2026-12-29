package p000;

import android.net.Uri;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: Jr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9174Jr0 {

    /* renamed from: n */
    public static final HashSet f7457n = new HashSet();

    /* renamed from: a */
    public Uri f7458a;

    /* renamed from: b */
    public EnumC9066Hr0 f7459b;

    /* renamed from: c */
    public int f7460c;

    /* renamed from: d */
    public FH1 f7461d;

    /* renamed from: e */
    public LJ1 f7462e;

    /* renamed from: f */
    public C10192ar0 f7463f;

    /* renamed from: g */
    public EnumC9012Gr0 f7464g;

    /* renamed from: h */
    public boolean f7465h;

    /* renamed from: i */
    public boolean f7466i;

    /* renamed from: j */
    public EnumC10039Zr1 f7467j;

    /* renamed from: k */
    public InterfaceC8849Dq1 f7468k;

    /* renamed from: l */
    public C8464xs f7469l;

    /* renamed from: m */
    public EnumC0099BV f7470m;

    /* renamed from: b */
    public static C9174Jr0 m3914b(C9120Ir0 c9120Ir0) {
        C9174Jr0 m3916d = m3916d(c9120Ir0.f6636b);
        m3916d.f7463f = c9120Ir0.f6641g;
        m3916d.f7469l = c9120Ir0.f6644j;
        m3916d.f7464g = c9120Ir0.f6635a;
        m3916d.f7466i = c9120Ir0.m3682a();
        m3916d.f7459b = c9120Ir0.f6646l;
        m3916d.f7460c = c9120Ir0.f6647m;
        m3916d.f7468k = c9120Ir0.f6650p;
        m3916d.f7465h = c9120Ir0.f6639e;
        m3916d.f7467j = c9120Ir0.f6645k;
        m3916d.f7461d = c9120Ir0.f6642h;
        m3916d.f7462e = c9120Ir0.f6643i;
        m3916d.f7470m = c9120Ir0.f6651q;
        return m3916d;
    }

    /* renamed from: c */
    public static boolean m3915c(Uri uri) {
        HashSet hashSet = f7457n;
        if (hashSet == null || uri == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(uri.getScheme())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static C9174Jr0 m3916d(Uri uri) {
        C9174Jr0 c9174Jr0 = new C9174Jr0();
        c9174Jr0.f7458a = null;
        c9174Jr0.f7459b = EnumC9066Hr0.FULL_FETCH;
        c9174Jr0.f7460c = 0;
        c9174Jr0.f7461d = null;
        c9174Jr0.f7462e = null;
        c9174Jr0.f7463f = C10192ar0.f21545c;
        c9174Jr0.f7464g = EnumC9012Gr0.f5310b;
        c9174Jr0.f7465h = false;
        c9174Jr0.f7466i = false;
        c9174Jr0.f7467j = EnumC10039Zr1.f19652d;
        c9174Jr0.f7468k = null;
        c9174Jr0.f7469l = null;
        c9174Jr0.f7470m = null;
        uri.getClass();
        c9174Jr0.f7458a = uri;
        return c9174Jr0;
    }

    /* renamed from: a */
    public final C9120Ir0 m3917a() {
        Uri uri = this.f7458a;
        if (uri == null) {
            final String str = "Source must be set!";
            throw new RuntimeException(str) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                {
                    super("Invalid request builder: ".concat(str));
                }
            };
        }
        if ("res".equals(Ck2.m1380b(uri))) {
            if (!this.f7458a.isAbsolute()) {
                final String str2 = "Resource URI path must be absolute.";
                throw new RuntimeException(str2) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super("Invalid request builder: ".concat(str2));
                    }
                };
            }
            if (this.f7458a.getPath().isEmpty()) {
                final String str3 = "Resource URI must not be empty";
                throw new RuntimeException(str3) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super("Invalid request builder: ".concat(str3));
                    }
                };
            }
            try {
                Integer.parseInt(this.f7458a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                final String str4 = "Resource URI path must be a resource id.";
                throw new RuntimeException(str4) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super("Invalid request builder: ".concat(str4));
                    }
                };
            }
        }
        if (!"asset".equals(Ck2.m1380b(this.f7458a)) || this.f7458a.isAbsolute()) {
            return new C9120Ir0(this);
        }
        final String str5 = "Asset URI path must be absolute.";
        throw new RuntimeException(str5) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
            {
                super("Invalid request builder: ".concat(str5));
            }
        };
    }
}
