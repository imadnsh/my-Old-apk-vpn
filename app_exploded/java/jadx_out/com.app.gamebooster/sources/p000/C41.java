package p000;

import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C41 extends B41 {

    /* renamed from: b */
    public final /* synthetic */ int f1580b = 0;

    /* renamed from: c */
    public final /* synthetic */ int f1581c;

    /* renamed from: d */
    public final /* synthetic */ Object f1582d;

    /* renamed from: e */
    public final /* synthetic */ Object f1583e;

    public C41(int i, String str, ReadableMap readableMap) {
        this.f1581c = i;
        this.f1582d = str;
        this.f1583e = readableMap;
    }

    @Override // p000.B41
    /* renamed from: a */
    public final void mo439a(L41 l41) {
        switch (this.f1580b) {
            case 0:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4242a(this.f1581c, (String) this.f1582d, (ReadableMap) this.f1583e);
                return;
            default:
                ReadableArray readableArray = (ReadableArray) this.f1583e;
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                NativeAnimatedModule nativeAnimatedModule = (NativeAnimatedModule) this.f1582d;
                nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
                int i = 0;
                while (i < this.f1581c) {
                    C8364wN c8364wN = EnumC13985y41.f60894a;
                    int i2 = i + 1;
                    int i3 = readableArray.getInt(i);
                    c8364wN.getClass();
                    EnumC13985y41[] enumC13985y41Arr = EnumC13985y41.f60895b;
                    if (enumC13985y41Arr == null) {
                        enumC13985y41Arr = EnumC13985y41.values();
                    }
                    if (EnumC13985y41.f60895b == null) {
                        EnumC13985y41.f60895b = enumC13985y41Arr;
                    }
                    switch (enumC13985y41Arr[i3 - 1].ordinal()) {
                        case 0:
                            int i4 = i + 2;
                            int i5 = readableArray.getInt(i2);
                            i += 3;
                            ReadableMap map = readableArray.getMap(i4);
                            if (map == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            l41.m4245d(i5, map);
                            break;
                        case 1:
                            int i6 = i + 2;
                            int i7 = readableArray.getInt(i2);
                            i += 3;
                            ReadableMap map2 = readableArray.getMap(i6);
                            if (map2 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            l41.m4263v(i7, map2);
                            break;
                        case 2:
                            i += 2;
                            l41.m4251j(readableArray.getInt(i2), null);
                            break;
                        case 3:
                            i += 2;
                            int i8 = readableArray.getInt(i2);
                            l41.m4259r(i8, new C13659w41(nativeAnimatedModule, i8, 1));
                            break;
                        case 4:
                            i += 2;
                            l41.m4262u(readableArray.getInt(i2));
                            break;
                        case 5:
                            int i9 = i + 2;
                            i += 3;
                            l41.m4244c(readableArray.getInt(i2), readableArray.getInt(i9));
                            break;
                        case 6:
                            int i10 = i + 2;
                            i += 3;
                            l41.m4247f(readableArray.getInt(i2), readableArray.getInt(i10));
                            break;
                        case 7:
                            int i11 = readableArray.getInt(i2);
                            int i12 = i + 3;
                            int i13 = readableArray.getInt(i + 2);
                            i += 4;
                            ReadableMap map3 = readableArray.getMap(i12);
                            if (map3 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            l41.m4258q(i11, map3, null, i13);
                            break;
                        case 8:
                            i += 2;
                            l41.m4260s(readableArray.getInt(i2));
                            break;
                        case 9:
                            int i14 = i + 2;
                            i += 3;
                            l41.m4257p(readableArray.getInt(i2), readableArray.getDouble(i14));
                            break;
                        case 10:
                            int i15 = i + 2;
                            i += 3;
                            l41.m4256o(readableArray.getInt(i2), readableArray.getDouble(i15));
                            break;
                        case 11:
                            i += 2;
                            l41.m4249h(readableArray.getInt(i2));
                            break;
                        case 12:
                            i += 2;
                            l41.m4248g(readableArray.getInt(i2));
                            break;
                        case 13:
                            int i16 = i + 2;
                            i += 3;
                            l41.m4243b(readableArray.getInt(i2), readableArray.getInt(i16));
                            break;
                        case 14:
                            int i17 = i + 2;
                            int i18 = readableArray.getInt(i2);
                            i += 3;
                            int i19 = readableArray.getInt(i17);
                            nativeAnimatedModule.decrementInFlightAnimationsForViewTag(i19);
                            l41.m4246e(i18, i19);
                            break;
                        case 15:
                            i += 2;
                            l41.m4254m(readableArray.getInt(i2));
                            break;
                        case 16:
                            i += 2;
                            int i20 = readableArray.getInt(i2);
                            l41.f8412b.remove(i20);
                            l41.f8414d.remove(i20);
                            break;
                        case 17:
                            int i21 = readableArray.getInt(i2);
                            int i22 = i + 3;
                            String string = readableArray.getString(i + 2);
                            if (string == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            i += 4;
                            ReadableMap map4 = readableArray.getMap(i22);
                            if (map4 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            l41.m4242a(i21, string, map4);
                            break;
                        case 18:
                            int i23 = readableArray.getInt(i2);
                            nativeAnimatedModule.decrementInFlightAnimationsForViewTag(i23);
                            int i24 = i + 3;
                            String string2 = readableArray.getString(i + 2);
                            if (string2 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            i += 4;
                            l41.m4253l(i23, readableArray.getInt(i24), string2);
                            break;
                        case 19:
                        case 20:
                            i += 2;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                return;
        }
    }

    public C41(NativeAnimatedModule nativeAnimatedModule, int i, ReadableArray readableArray) {
        this.f1582d = nativeAnimatedModule;
        this.f1581c = i;
        this.f1583e = readableArray;
    }
}
