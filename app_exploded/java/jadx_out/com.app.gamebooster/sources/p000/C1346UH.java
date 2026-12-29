package p000;

import androidx.media3.common.C1848C;
import java.util.List;

/* renamed from: UH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1346UH {

    /* renamed from: a */
    public final AbstractC12315ns0 f15307a;

    /* renamed from: b */
    public final long f15308b;

    /* renamed from: c */
    public final long f15309c;

    /* renamed from: d */
    public final long f15310d;

    public C1346UH(List list, long j, long j2) {
        this.f15307a = AbstractC12315ns0.m32843q(list);
        this.f15308b = j;
        this.f15309c = j2;
        long j3 = C1848C.TIME_UNSET;
        if (j != C1848C.TIME_UNSET && j2 != C1848C.TIME_UNSET) {
            j3 = j + j2;
        }
        this.f15310d = j3;
    }
}
