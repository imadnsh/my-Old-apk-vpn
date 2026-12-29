package p000;

import p000.AbstractC10151ad1;

/* renamed from: bd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10314bd1 {

    /* renamed from: a */
    public static final C10314bd1 f21897a = new C10314bd1();

    private C10314bd1() {
    }

    /* renamed from: a */
    public static AbstractC10151ad1 m10678a(C10009Zc1 c10009Zc1, C10009Zc1 c10009Zc12) {
        EnumC10941fS0 enumC10941fS0;
        EnumC10941fS0 enumC10941fS02 = c10009Zc12.f19435b;
        boolean z = false;
        if (c10009Zc1 != null && c10009Zc1.f19434a) {
            z = true;
        }
        boolean z2 = c10009Zc12.f19434a;
        if (!z && z2) {
            if (enumC10941fS02 == null) {
                enumC10941fS02 = EnumC10941fS0.ERROR;
            }
            return new AbstractC10151ad1.C1765b(enumC10941fS02);
        }
        if (z && !z2) {
            return AbstractC10151ad1.C1764a.f20183a;
        }
        if (z && z2) {
            if ((c10009Zc1 != null ? c10009Zc1.f19435b : null) != enumC10941fS02) {
                if (c10009Zc1 == null || (enumC10941fS0 = c10009Zc1.f19435b) == null) {
                    enumC10941fS0 = EnumC10941fS0.ERROR;
                }
                if (enumC10941fS02 == null) {
                    enumC10941fS02 = EnumC10941fS0.ERROR;
                }
                return new AbstractC10151ad1.C1767d(enumC10941fS0, enumC10941fS02);
            }
        }
        return AbstractC10151ad1.C1766c.f20185a;
    }
}
