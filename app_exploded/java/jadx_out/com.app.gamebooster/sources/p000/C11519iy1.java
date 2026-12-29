package p000;

import androidx.glance.appwidget.protobuf.AbstractC1834a;
import androidx.glance.appwidget.protobuf.AbstractC1838e;

/* renamed from: iy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11519iy1 {

    /* renamed from: a */
    public final AbstractC1834a f49660a;

    /* renamed from: b */
    public final String f49661b;

    /* renamed from: c */
    public final Object[] f49662c;

    /* renamed from: d */
    public final int f49663d;

    public C11519iy1(AbstractC1838e abstractC1838e, String str, Object[] objArr) {
        this.f49660a = abstractC1838e;
        this.f49661b = str;
        this.f49662c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f49663d = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char charAt2 = str.charAt(i3);
            if (charAt2 < 55296) {
                this.f49663d = i | (charAt2 << i2);
                return;
            } else {
                i |= (charAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }
}
