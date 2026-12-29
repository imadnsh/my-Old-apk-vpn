package p000;

import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Wl2 extends AbstractC13114sl2 {

    /* renamed from: b */
    public final C9210Ki0 f17166b;

    /* renamed from: c */
    public String f17167c;

    /* renamed from: d */
    public boolean f17168d;

    /* renamed from: e */
    public final C0362FW f17169e;

    /* renamed from: f */
    public EI0 f17170f;

    /* renamed from: g */
    public final C9433Ol1 f17171g;

    /* renamed from: h */
    public C1054Po f17172h;

    /* renamed from: i */
    public final C9433Ol1 f17173i;

    /* renamed from: j */
    public long f17174j;

    /* renamed from: k */
    public float f17175k;

    /* renamed from: l */
    public float f17176l;

    /* renamed from: m */
    public final Vl2 f17177m;

    public Wl2(C9210Ki0 c9210Ki0) {
        this.f17166b = c9210Ki0;
        c9210Ki0.f8128i = new Vl2(this, 0);
        this.f17167c = "";
        this.f17168d = true;
        this.f17169e = new C0362FW();
        this.f17170f = C11972lm1.f51806s;
        this.f17171g = AbstractC11621je0.m31648I(null);
        this.f17173i = AbstractC11621je0.m31648I(new C12417oV1(0L));
        this.f17174j = 9205357640488583168L;
        this.f17175k = 1.0f;
        this.f17176l = 1.0f;
        this.f17177m = new Vl2(this, 1);
    }

    @Override // p000.AbstractC13114sl2
    /* renamed from: a */
    public final void mo4163a(InterfaceC0562IW interfaceC0562IW) {
        m8013e(interfaceC0562IW, 1.0f, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r3 != (r8 == null ? r8.m2493a() : 0)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0113, code lost:
    
        if (r9.f4287b == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0080  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8013e(p000.InterfaceC0562IW r31, float r32, p000.AbstractC0262Dz r33) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Wl2.m8013e(IW, float, Dz):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.f17167c);
        sb.append("\n\tviewportWidth: ");
        C9433Ol1 c9433Ol1 = this.f17173i;
        sb.append(Float.intBitsToFloat((int) (((C12417oV1) c9433Ol1.getValue()).f54032a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((C12417oV1) c9433Ol1.getValue()).f54032a & 4294967295L)));
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}
