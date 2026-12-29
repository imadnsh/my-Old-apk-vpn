package p000;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: g10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11038g10 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f45337i;

    /* renamed from: j */
    public final /* synthetic */ C12342o10 f45338j;

    /* renamed from: k */
    public final /* synthetic */ P30 f45339k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11038g10(C12342o10 c12342o10, P30 p30, int i) {
        super(1);
        this.f45337i = i;
        this.f45338j = c12342o10;
        this.f45339k = p30;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC10896f80 interfaceC10896f80;
        InterfaceC10896f80 interfaceC10896f802;
        switch (this.f45337i) {
            case 0:
                Xd2 xd2 = (Xd2) obj;
                EnumC10549d10 enumC10549d10 = EnumC10549d10.f42979a;
                EnumC10549d10 enumC10549d102 = EnumC10549d10.f42980b;
                if (xd2.m8231b(enumC10549d10, enumC10549d102)) {
                    J50 j50 = this.f45338j.f53705a.f44278a;
                    return (j50 == null || (interfaceC10896f802 = j50.f6835b) == null) ? AbstractC11527j10.f49709b : interfaceC10896f802;
                }
                if (!xd2.m8231b(enumC10549d102, EnumC10549d10.f42981c)) {
                    return AbstractC11527j10.f49709b;
                }
                J50 j502 = this.f45339k.f11322a.f44278a;
                return (j502 == null || (interfaceC10896f80 = j502.f6835b) == null) ? AbstractC11527j10.f49709b : interfaceC10896f80;
            case 1:
                int ordinal = ((EnumC10549d10) obj).ordinal();
                float f = 1.0f;
                if (ordinal == 0) {
                    J50 j503 = this.f45338j.f53705a.f44278a;
                    if (j503 != null) {
                        f = j503.f6834a;
                    }
                } else if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    J50 j504 = this.f45339k.f11322a.f44278a;
                    if (j504 != null) {
                        f = j504.f6834a;
                    }
                }
                return Float.valueOf(f);
            case 2:
                Xd2 xd22 = (Xd2) obj;
                EnumC10549d10 enumC10549d103 = EnumC10549d10.f42979a;
                EnumC10549d10 enumC10549d104 = EnumC10549d10.f42980b;
                if (!xd22.m8231b(enumC10549d103, enumC10549d104) && xd22.m8231b(enumC10549d104, EnumC10549d10.f42981c)) {
                    C10808ee2 c10808ee2 = this.f45339k.f11322a;
                    return AbstractC11527j10.f49709b;
                }
                return AbstractC11527j10.f49709b;
            default:
                int ordinal2 = ((EnumC10549d10) obj).ordinal();
                if (ordinal2 != 0 && ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    C10808ee2 c10808ee22 = this.f45339k.f11322a;
                }
                return Float.valueOf(1.0f);
        }
    }
}
