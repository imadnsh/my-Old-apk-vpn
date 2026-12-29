package p000;

import androidx.media3.common.Format;

/* renamed from: fQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6562fQ implements Comparable {

    /* renamed from: a */
    public final boolean f44963a;

    /* renamed from: b */
    public final boolean f44964b;

    public C6562fQ(Format format, int i) {
        this.f44963a = (format.selectionFlags & 1) != 0;
        this.f44964b = UG1.m7297a(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C6562fQ c6562fQ = (C6562fQ) obj;
        return AbstractC0817MA.f9205a.mo4081c(this.f44964b, c6562fQ.f44964b).mo4081c(this.f44963a, c6562fQ.f44963a).mo4083e();
    }
}
