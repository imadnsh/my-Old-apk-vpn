package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.DrmInitData;
import java.util.List;
import java.util.Map;

/* renamed from: yk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14086yk0 extends AbstractC8836Dk0 {

    /* renamed from: d */
    public final int f61352d;

    /* renamed from: e */
    public final long f61353e;

    /* renamed from: f */
    public final boolean f61354f;

    /* renamed from: g */
    public final boolean f61355g;

    /* renamed from: h */
    public final long f61356h;

    /* renamed from: i */
    public final boolean f61357i;

    /* renamed from: j */
    public final int f61358j;

    /* renamed from: k */
    public final long f61359k;

    /* renamed from: l */
    public final int f61360l;

    /* renamed from: m */
    public final long f61361m;

    /* renamed from: n */
    public final long f61362n;

    /* renamed from: o */
    public final boolean f61363o;

    /* renamed from: p */
    public final boolean f61364p;

    /* renamed from: q */
    public final DrmInitData f61365q;

    /* renamed from: r */
    public final AbstractC12315ns0 f61366r;

    /* renamed from: s */
    public final AbstractC12315ns0 f61367s;

    /* renamed from: t */
    public final AbstractC12970rs0 f61368t;

    /* renamed from: u */
    public final long f61369u;

    /* renamed from: v */
    public final C13924xk0 f61370v;

    public C14086yk0(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, DrmInitData drmInitData, List list2, List list3, C13924xk0 c13924xk0, Map map) {
        super(str, list, z3);
        this.f61352d = i;
        this.f61356h = j2;
        this.f61355g = z;
        this.f61357i = z2;
        this.f61358j = i2;
        this.f61359k = j3;
        this.f61360l = i3;
        this.f61361m = j4;
        this.f61362n = j5;
        this.f61363o = z4;
        this.f61364p = z5;
        this.f61365q = drmInitData;
        this.f61366r = AbstractC12315ns0.m32843q(list2);
        this.f61367s = AbstractC12315ns0.m32843q(list3);
        this.f61368t = AbstractC12970rs0.m33976b(map);
        if (!list3.isEmpty()) {
            C13272tk0 c13272tk0 = (C13272tk0) AbstractC13032sC2.m34149C(list3);
            this.f61369u = c13272tk0.f59921e + c13272tk0.f59919c;
        } else if (list2.isEmpty()) {
            this.f61369u = 0L;
        } else {
            C13598vk0 c13598vk0 = (C13598vk0) AbstractC13032sC2.m34149C(list2);
            this.f61369u = c13598vk0.f59921e + c13598vk0.f59919c;
        }
        this.f61353e = j != C1848C.TIME_UNSET ? j >= 0 ? Math.min(this.f61369u, j) : Math.max(0L, this.f61369u + j) : C1848C.TIME_UNSET;
        this.f61354f = j >= 0;
        this.f61370v = c13924xk0;
    }

    @Override // p000.AbstractC8836Dk0
    /* renamed from: a */
    public final Object mo1378a(List list) {
        return this;
    }
}
