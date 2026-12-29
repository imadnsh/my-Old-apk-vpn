package p000;

import androidx.datastore.preferences.protobuf.AbstractC1790a;
import androidx.datastore.preferences.protobuf.AbstractC1794e;

/* renamed from: ky1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11845ky1 {

    /* renamed from: a */
    public final AbstractC1790a f51285a;

    /* renamed from: b */
    public final String f51286b;

    /* renamed from: c */
    public final Object[] f51287c;

    /* renamed from: d */
    public final int f51288d;

    public C11845ky1(AbstractC1794e abstractC1794e, String str, Object[] objArr) {
        this.f51285a = abstractC1794e;
        this.f51286b = str;
        this.f51287c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f51288d = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char charAt2 = str.charAt(i3);
            if (charAt2 < 55296) {
                this.f51288d = i | (charAt2 << i2);
                return;
            } else {
                i |= (charAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    /* renamed from: a */
    public final int m32116a() {
        int i = this.f51288d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}
