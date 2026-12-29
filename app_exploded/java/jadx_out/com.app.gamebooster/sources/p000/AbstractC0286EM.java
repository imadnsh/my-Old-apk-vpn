package p000;

import android.graphics.Bitmap;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import java.util.HashMap;

/* renamed from: EM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0286EM extends AbstractC0695KQ {

    /* renamed from: c */
    public final InterfaceC13623vs1 f3304c;

    /* renamed from: d */
    public final String f3305d;

    /* renamed from: e */
    public final InterfaceC14111ys1 f3306e;

    /* renamed from: f */
    public final C10192ar0 f3307f;

    /* renamed from: g */
    public boolean f3308g;

    /* renamed from: h */
    public final C11068gB0 f3309h;

    /* renamed from: i */
    public int f3310i;

    /* renamed from: j */
    public final /* synthetic */ C0351FM f3311j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0286EM(C0351FM c0351fm, AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1, int i) {
        super(abstractC7491jm);
        AbstractC10379bz0.m10865q(abstractC7491jm, "consumer");
        this.f3311j = c0351fm;
        this.f3304c = interfaceC13623vs1;
        this.f3305d = "ProgressiveDecoder";
        C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
        this.f3306e = c0249Dm.f2889c;
        C10192ar0 c10192ar0 = c0249Dm.f2887a.f6641g;
        AbstractC10379bz0.m10864p(c10192ar0, "getImageDecodeOptions(...)");
        this.f3307f = c10192ar0;
        this.f3309h = new C11068gB0(c0351fm.f4173b, new C0156CM(i, this, c0351fm));
        c0249Dm.m1589a(new C0223DM(this, 0));
    }

    @Override // p000.AbstractC0695KQ, p000.AbstractC7491jm
    /* renamed from: d */
    public final void mo1861d() {
        m1864p(true);
        this.f7904b.m31766c();
    }

    @Override // p000.AbstractC0695KQ, p000.AbstractC7491jm
    /* renamed from: f */
    public final void mo223f(Throwable th) {
        AbstractC10379bz0.m10865q(th, "t");
        m1864p(true);
        this.f7904b.m31767e(th);
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        F00 f00 = (F00) obj;
        AbstractC12602pe0.m33331F();
        boolean m31763a = AbstractC7491jm.m31763a(i);
        InterfaceC13623vs1 interfaceC13623vs1 = this.f3304c;
        if (m31763a) {
            AbstractC7491jm abstractC7491jm = this.f7904b;
            if (f00 == null) {
                C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
                AbstractC10379bz0.m10859k(c0249Dm.f2892f.get("cached_value_found"), Boolean.TRUE);
                c0249Dm.f2898l.f62084u.getClass();
                ExceptionWithNoStacktrace exceptionWithNoStacktrace = new ExceptionWithNoStacktrace("Encoded image is null.");
                m1864p(true);
                abstractC7491jm.m31767e(exceptionWithNoStacktrace);
                return;
            }
            if (!f00.m2052D()) {
                ExceptionWithNoStacktrace exceptionWithNoStacktrace2 = new ExceptionWithNoStacktrace("Encoded image is not valid.");
                m1864p(true);
                abstractC7491jm.m31767e(exceptionWithNoStacktrace2);
                return;
            }
        }
        if (mo159r(f00, i)) {
            boolean m31765l = AbstractC7491jm.m31765l(i, 4);
            if (m31763a || m31765l || ((C0249Dm) interfaceC13623vs1).m1591f()) {
                this.f3309h.m29745c();
            }
        }
    }

    @Override // p000.AbstractC0695KQ, p000.AbstractC7491jm
    /* renamed from: j */
    public final void mo1862j(float f) {
        super.mo1862j(f * 0.99f);
    }

    /* renamed from: m */
    public final C13133ss0 m1863m(InterfaceC1458Vy interfaceC1458Vy, long j, InterfaceC9345Mv1 interfaceC9345Mv1, boolean z, String str, String str2, String str3, String str4) {
        HashMap hashMap;
        Object obj;
        String str5 = null;
        if (!this.f3306e.mo3616j(this.f3304c, "DecodeProducer")) {
            return null;
        }
        String valueOf = String.valueOf(j);
        String valueOf2 = String.valueOf(((C13296ts0) interfaceC9345Mv1).f58036b);
        String valueOf3 = String.valueOf(z);
        if (interfaceC1458Vy != null && (hashMap = ((AbstractC6779im) interfaceC1458Vy).f47303a) != null && (obj = hashMap.get("non_fatal_decode_error")) != null) {
            str5 = obj.toString();
        }
        if (!(interfaceC1458Vy instanceof InterfaceC1654Yy)) {
            String str6 = str5;
            HashMap hashMap2 = new HashMap(7);
            hashMap2.put("queueTime", valueOf);
            hashMap2.put("hasGoodQuality", valueOf2);
            hashMap2.put("isFinal", valueOf3);
            hashMap2.put("encodedImageSize", str2);
            hashMap2.put("imageFormat", str);
            hashMap2.put("requestedImageSize", str3);
            hashMap2.put("sampleSize", str4);
            if (str6 != null) {
                hashMap2.put("non_fatal_decode_error", str6);
            }
            return new C13133ss0(hashMap2);
        }
        String str7 = str5;
        Bitmap bitmap = ((C0091BN) ((InterfaceC1654Yy) interfaceC1458Vy)).f1012e;
        AbstractC10379bz0.m10864p(bitmap, "getUnderlyingBitmap(...)");
        String str8 = bitmap.getWidth() + "x" + bitmap.getHeight();
        HashMap hashMap3 = new HashMap(8);
        hashMap3.put("bitmapSize", str8);
        hashMap3.put("queueTime", valueOf);
        hashMap3.put("hasGoodQuality", valueOf2);
        hashMap3.put("isFinal", valueOf3);
        hashMap3.put("encodedImageSize", str2);
        hashMap3.put("imageFormat", str);
        hashMap3.put("requestedImageSize", str3);
        hashMap3.put("sampleSize", str4);
        int byteCount = bitmap.getByteCount();
        StringBuilder sb = new StringBuilder();
        sb.append(byteCount);
        hashMap3.put("byteCount", sb.toString());
        if (str7 != null) {
            hashMap3.put("non_fatal_decode_error", str7);
        }
        return new C13133ss0(hashMap3);
    }

    /* renamed from: n */
    public abstract int mo157n(F00 f00);

    /* renamed from: o */
    public abstract C13296ts0 mo158o();

    /* renamed from: p */
    public final void m1864p(boolean z) {
        F00 f00;
        synchronized (this) {
            if (z) {
                if (!this.f3308g) {
                    this.f7904b.m31769i(1.0f);
                    this.f3308g = true;
                    C11068gB0 c11068gB0 = this.f3309h;
                    synchronized (c11068gB0) {
                        f00 = c11068gB0.f45420e;
                        c11068gB0.f45420e = null;
                        c11068gB0.f45421f = 0;
                    }
                    F00.m2050e(f00);
                }
            }
        }
    }

    /* renamed from: q */
    public final void m1865q(F00 f00, InterfaceC1458Vy interfaceC1458Vy, int i) {
        InterfaceC13623vs1 interfaceC13623vs1 = this.f3304c;
        f00.m2053H();
        ((C0249Dm) interfaceC13623vs1).m1593h(Integer.valueOf(f00.f3897e), "encoded_width");
        InterfaceC13623vs1 interfaceC13623vs12 = this.f3304c;
        f00.m2053H();
        ((C0249Dm) interfaceC13623vs12).m1593h(Integer.valueOf(f00.f3898f), "encoded_height");
        ((C0249Dm) this.f3304c).m1593h(Integer.valueOf(f00.m2057p()), "encoded_size");
        InterfaceC13623vs1 interfaceC13623vs13 = this.f3304c;
        f00.m2053H();
        ((C0249Dm) interfaceC13623vs13).m1593h(f00.f3902j, "image_color_space");
        if (interfaceC1458Vy instanceof InterfaceC1654Yy) {
            Bitmap.Config config = ((C0091BN) ((InterfaceC1654Yy) interfaceC1458Vy)).f1012e.getConfig();
            ((C0249Dm) this.f3304c).m1593h(String.valueOf(config), "bitmap_config");
        }
        if (interfaceC1458Vy != null) {
            ((AbstractC6779im) interfaceC1458Vy).m30385c(((C0249Dm) this.f3304c).f2892f);
        }
        ((C0249Dm) this.f3304c).m1593h(Integer.valueOf(i), "last_scan_num");
    }

    /* renamed from: r */
    public abstract boolean mo159r(F00 f00, int i);
}
