package p000;

import java.io.File;

/* renamed from: PN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1025PN {

    /* renamed from: a */
    public final String f11528a;

    /* renamed from: b */
    public final P60 f11529b;

    /* renamed from: c */
    public long f11530c;

    /* renamed from: d */
    public long f11531d;

    public C1025PN(File file, String str) {
        str.getClass();
        this.f11528a = str;
        this.f11529b = new P60(file);
        this.f11530c = -1L;
        this.f11531d = -1L;
    }

    /* renamed from: a */
    public final long m5606a() {
        if (this.f11531d < 0) {
            this.f11531d = this.f11529b.f11344a.lastModified();
        }
        return this.f11531d;
    }
}
