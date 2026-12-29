package p000;

import java.util.Arrays;

/* renamed from: o01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12340o01 extends AbstractC1188Rn {

    /* renamed from: g */
    public static final C12340o01 f53693g;

    /* renamed from: h */
    public static final C12340o01 f53694h;

    /* renamed from: f */
    public final boolean f53695f;

    static {
        C12340o01 c12340o01 = new C12340o01(new int[]{2, 2, 0}, false);
        f53693g = c12340o01;
        int i = c12340o01.f13347c;
        int i2 = c12340o01.f13346b;
        f53694h = (i2 == 1 && i == 9) ? new C12340o01(new int[]{2, 0, 0}, false) : new C12340o01(new int[]{i2, i + 1, 0}, false);
        new C12340o01(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12340o01(int[] iArr, boolean z) {
        super(Arrays.copyOf(iArr, iArr.length));
        AbstractC10379bz0.m10865q(iArr, "versionArray");
        this.f53695f = z;
    }

    /* renamed from: b */
    public final boolean m32891b(C12340o01 c12340o01) {
        AbstractC10379bz0.m10865q(c12340o01, "metadataVersionFromLanguageVersion");
        C12340o01 c12340o012 = this.f53695f ? f53693g : f53694h;
        int i = c12340o012.f13346b;
        int i2 = c12340o01.f13346b;
        if (i > i2 || (i >= i2 && c12340o012.f13347c > c12340o01.f13347c)) {
            c12340o01 = c12340o012;
        }
        int i3 = this.f13347c;
        boolean z = false;
        int i4 = this.f13346b;
        if ((i4 == 1 && i3 == 0) || i4 == 0) {
            return false;
        }
        int i5 = c12340o01.f13346b;
        if (i4 > i5 || (i4 >= i5 && i3 > c12340o01.f13347c)) {
            z = true;
        }
        return !z;
    }
}
