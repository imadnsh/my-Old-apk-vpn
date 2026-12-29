package p000;

import java.util.Arrays;

/* renamed from: dw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6463dw extends AbstractC9294Lx0 {
    @Override // p000.AbstractC0682KD
    /* renamed from: a */
    public final AbstractC13206tI0 mo269a(InterfaceC12998s11 interfaceC12998s11) {
        AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
        AbstractC11247hI0 mo3720e = interfaceC12998s11.mo3720e();
        mo3720e.getClass();
        return mo3720e.m30021t(EnumC9931Xr1.f18026g);
    }

    @Override // p000.AbstractC0682KD
    public final String toString() {
        String str;
        Object obj = this.f7786a;
        Integer valueOf = Integer.valueOf(((Character) obj).charValue());
        char charValue = ((Character) obj).charValue();
        switch (charValue) {
            case '\b':
                str = "\\b";
                break;
            case '\t':
                str = "\\t";
                break;
            case '\n':
                str = "\\n";
                break;
            case 11:
            default:
                byte type = (byte) Character.getType(charValue);
                if (type != 0 && type != 13 && type != 14 && type != 15 && type != 16 && type != 18 && type != 19) {
                    str = String.valueOf(charValue);
                    break;
                } else {
                    str = "?";
                    break;
                }
            case '\f':
                str = "\\f";
                break;
            case '\r':
                str = "\\r";
                break;
        }
        return String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{valueOf, str}, 2));
    }
}
