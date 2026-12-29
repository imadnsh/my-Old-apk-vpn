package p000;

import androidx.media3.common.TrackGroup;

/* renamed from: eQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6494eQ extends AbstractC7674mQ implements Comparable {

    /* renamed from: e */
    public final int f44087e;

    /* renamed from: f */
    public final int f44088f;

    public C6494eQ(int i, TrackGroup trackGroup, int i2, C6693hQ c6693hQ, int i3) {
        super(i, trackGroup, i2);
        this.f44087e = UG1.m7297a(i3, c6693hQ.f46289f) ? 1 : 0;
        this.f44088f = this.f52464d.getPixelCount();
    }

    @Override // p000.AbstractC7674mQ
    /* renamed from: a */
    public final int mo28815a() {
        return this.f44087e;
    }

    @Override // p000.AbstractC7674mQ
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ boolean mo28816b(AbstractC7674mQ abstractC7674mQ) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f44088f, ((C6494eQ) obj).f44088f);
    }
}
