package p000;

import com.adapty.internal.utils.HashingHelper;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.time.Instant;
import java.util.function.Supplier;

/* renamed from: x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C8403x implements Supplier {

    /* renamed from: a */
    public final /* synthetic */ int f60062a;

    public /* synthetic */ C8403x(int i) {
        this.f60062a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = 5;
        int i2 = 1;
        int i3 = 2;
        int i4 = 0;
        switch (this.f60062a) {
            case 0:
                return Instant.now();
            case 1:
                return new C1612YL(i3, new C1547XL());
            case 2:
                C9410Oa2 c9410Oa2 = new C9410Oa2(0);
                c9410Oa2.f10981d = 2;
                c9410Oa2.f10982e = null;
                return new C9842Wa2(c9410Oa2);
            case 3:
                int i5 = C1612YL.f18497j;
                C1547XL c1547xl = new C1547XL();
                c1547xl.f4718c = new C6757iP(2);
                return new C1612YL(i3, c1547xl);
            case 4:
                return new C13620vr1(i, new C13457ur1(0), i4);
            case 5:
                return new C13620vr1(i, new C13457ur1(0), i2);
            case 6:
                return new QT1(0);
            case 7:
                return new QT1(1);
            case 8:
                int i6 = C1612YL.f18497j;
                C1547XL c1547xl2 = new C1547XL();
                c1547xl2.f4718c = new C6757iP(1);
                return new C1612YL(i3, c1547xl2);
            case 9:
                int i7 = C1612YL.f18497j;
                C1547XL c1547xl3 = new C1547XL();
                c1547xl3.f4718c = new C11030fy1();
                return new C1612YL(i3, c1547xl3);
            case 10:
                return new C1612YL(new C1547XL());
            case 11:
                int i8 = C1612YL.f18497j;
                C1547XL c1547xl4 = new C1547XL();
                c1547xl4.f4718c = new C6757iP(2);
                return new C1612YL(c1547xl4);
            case 12:
                C10704dy1 c10704dy1 = new C10704dy1(0);
                c10704dy1.f1b = new C13893xZ1(2);
                return new C10867ey1(5, c10704dy1);
            case 13:
                int i9 = C1612YL.f18497j;
                C1547XL c1547xl5 = new C1547XL();
                c1547xl5.f4718c = new C6757iP(1);
                return new C1612YL(c1547xl5);
            case 14:
                int i10 = C1612YL.f18497j;
                C1547XL c1547xl6 = new C1547XL();
                c1547xl6.f4718c = new C11030fy1();
                return new C1612YL(c1547xl6);
            case 15:
                return new C12518p41(4, HashingHelper.MD5);
            case 16:
                return new C10867ey1(5, new C10704dy1(0));
            case 17:
                return new C12518p41(6, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            case 18:
                return new C1612YL(new C1547XL(), (byte) 0);
            case 19:
                int i11 = C1612YL.f18497j;
                C1547XL c1547xl7 = new C1547XL();
                c1547xl7.f4718c = new C6757iP(2);
                return new C1612YL(c1547xl7, (byte) 0);
            case 20:
                int i12 = C1612YL.f18497j;
                C1547XL c1547xl8 = new C1547XL();
                c1547xl8.f4718c = new C6757iP(1);
                return new C1612YL(c1547xl8, (byte) 0);
            case 21:
                int i13 = C1612YL.f18497j;
                C1547XL c1547xl9 = new C1547XL();
                c1547xl9.f4718c = new C11030fy1();
                return new C1612YL(c1547xl9, (byte) 0);
            case 22:
                return new C9842Wa2(new C9410Oa2(0));
            case 23:
                C9410Oa2 c9410Oa22 = new C9410Oa2(0);
                c9410Oa22.f1b = new C13893xZ1(2);
                return new C9842Wa2(c9410Oa22);
            default:
                C9410Oa2 c9410Oa23 = new C9410Oa2(0);
                c9410Oa23.f10981d = 1;
                c9410Oa23.f10982e = null;
                return new C9842Wa2(c9410Oa23);
        }
    }
}
