package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: m10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12016m10 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f52023i;

    /* renamed from: j */
    public final /* synthetic */ C12179n10 f52024j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12016m10(C12179n10 c12179n10, int i) {
        super(1);
        this.f52023i = i;
        this.f52024j = c12179n10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OV1 ov1;
        switch (this.f52023i) {
            case 0:
                Xd2 xd2 = (Xd2) obj;
                EnumC10549d10 enumC10549d10 = EnumC10549d10.f42979a;
                EnumC10549d10 enumC10549d102 = EnumC10549d10.f42980b;
                boolean m8231b = xd2.m8231b(enumC10549d10, enumC10549d102);
                Object obj2 = null;
                C12179n10 c12179n10 = this.f52024j;
                if (m8231b) {
                    C8068rv c8068rv = c12179n10.f52867f.f53705a.f44280c;
                    if (c8068rv != null) {
                        obj2 = c8068rv.f56549c;
                    }
                } else if (xd2.m8231b(enumC10549d102, EnumC10549d10.f42981c)) {
                    C8068rv c8068rv2 = c12179n10.f52868g.f11322a.f44280c;
                    if (c8068rv2 != null) {
                        obj2 = c8068rv2.f56549c;
                    }
                } else {
                    obj2 = AbstractC11527j10.f49711d;
                }
                return obj2 == null ? AbstractC11527j10.f49711d : obj2;
            default:
                Xd2 xd22 = (Xd2) obj;
                EnumC10549d10 enumC10549d103 = EnumC10549d10.f42979a;
                EnumC10549d10 enumC10549d104 = EnumC10549d10.f42980b;
                boolean m8231b2 = xd22.m8231b(enumC10549d103, enumC10549d104);
                C12179n10 c12179n102 = this.f52024j;
                if (m8231b2) {
                    OV1 ov12 = c12179n102.f52867f.f53705a.f44279b;
                    return ov12 != null ? ov12.f10921b : AbstractC11527j10.f49710c;
                }
                if (xd22.m8231b(enumC10549d104, EnumC10549d10.f42981c) && (ov1 = c12179n102.f52868g.f11322a.f44279b) != null) {
                    return ov1.f10921b;
                }
                return AbstractC11527j10.f49710c;
        }
    }
}
