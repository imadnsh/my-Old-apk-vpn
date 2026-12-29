package p000;

import java.security.AccessControlException;
import java.util.HashMap;

/* renamed from: gD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11075gD1 implements InterfaceC12225nI0 {

    /* renamed from: i */
    public static final boolean f45437i;

    /* renamed from: j */
    public static final HashMap f45438j;

    /* renamed from: a */
    public int[] f45439a;

    /* renamed from: b */
    public String f45440b;

    /* renamed from: c */
    public int f45441c;

    /* renamed from: d */
    public String[] f45442d;

    /* renamed from: e */
    public String[] f45443e;

    /* renamed from: f */
    public String[] f45444f;

    /* renamed from: g */
    public EnumC11410iI0 f45445g;

    /* renamed from: h */
    public String[] f45446h;

    static {
        try {
            f45437i = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f45437i = false;
        }
        HashMap hashMap = new HashMap();
        f45438j = hashMap;
        hashMap.put(C10987fk0.m29592t0(new C9576Rc0("kotlin.jvm.internal.KotlinClass")), EnumC11410iI0.f47033e);
        hashMap.put(C10987fk0.m29592t0(new C9576Rc0("kotlin.jvm.internal.KotlinFileFacade")), EnumC11410iI0.f47034f);
        hashMap.put(C10987fk0.m29592t0(new C9576Rc0("kotlin.jvm.internal.KotlinMultifileClass")), EnumC11410iI0.f47036h);
        hashMap.put(C10987fk0.m29592t0(new C9576Rc0("kotlin.jvm.internal.KotlinMultifileClassPart")), EnumC11410iI0.f47037i);
        hashMap.put(C10987fk0.m29592t0(new C9576Rc0("kotlin.jvm.internal.KotlinSyntheticClass")), EnumC11410iI0.f47035g);
    }

    @Override // p000.InterfaceC12225nI0
    /* renamed from: L */
    public final InterfaceC11899lI0 mo7112L(C7576kx c7576kx, C10263bF1 c10263bF1) {
        EnumC11410iI0 enumC11410iI0;
        C9576Rc0 m32095a = c7576kx.m32095a();
        if (m32095a.equals(KC0.f7769a)) {
            return new Q71(this);
        }
        if (m32095a.equals(KC0.f7783o)) {
            return new C13893xZ1(this, 26);
        }
        if (f45437i || this.f45445g != null || (enumC11410iI0 = (EnumC11410iI0) f45438j.get(c7576kx)) == null) {
            return null;
        }
        this.f45445g = enumC11410iI0;
        return new C13132sr2(this, 26);
    }
}
