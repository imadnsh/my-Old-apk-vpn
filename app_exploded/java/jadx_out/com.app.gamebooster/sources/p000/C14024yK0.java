package p000;

import java.util.List;

/* renamed from: yK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14024yK0 {

    /* renamed from: a */
    public final int f61029a;

    /* renamed from: b */
    public final C13862xK0[] f61030b;

    /* renamed from: c */
    public final AK0 f61031c;

    /* renamed from: d */
    public final List f61032d;

    /* renamed from: e */
    public final int f61033e;

    /* renamed from: f */
    public final int f61034f;

    /* renamed from: g */
    public final int f61035g;

    public C14024yK0(int i, C13862xK0[] c13862xK0Arr, AK0 ak0, List list, int i2) {
        this.f61029a = i;
        this.f61030b = c13862xK0Arr;
        this.f61031c = ak0;
        this.f61032d = list;
        this.f61033e = i2;
        int i3 = 0;
        for (C13862xK0 c13862xK0 : c13862xK0Arr) {
            i3 = Math.max(i3, c13862xK0.f60289k);
        }
        this.f61034f = i3;
        int i4 = i3 + this.f61033e;
        this.f61035g = i4 >= 0 ? i4 : 0;
    }

    /* renamed from: a */
    public final C13862xK0[] m36065a(int i, int i2, int i3) {
        C13862xK0[] c13862xK0Arr = this.f61030b;
        int length = c13862xK0Arr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            C13862xK0 c13862xK0 = c13862xK0Arr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((C8994Gi0) this.f61032d.get(i5)).f5194a;
            c13862xK0.m35714b(i, this.f61031c.f168b[i6], i2, i3, this.f61029a, i6);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return c13862xK0Arr;
    }
}
