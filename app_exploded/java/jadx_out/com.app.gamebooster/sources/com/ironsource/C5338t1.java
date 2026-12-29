package com.ironsource;

import com.ironsource.C5376v1;
import com.ironsource.mediationsdk.IronSource;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.t1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5338t1 implements InterfaceC5357u1 {

    /* renamed from: a */
    private final String f37853a;

    /* renamed from: b */
    private final String f37854b;

    /* renamed from: c */
    private final IronSource.EnumC5137a f37855c;

    /* renamed from: d */
    private final boolean f37856d;

    /* renamed from: e */
    private final boolean f37857e;

    /* renamed from: f */
    private final boolean f37858f;

    /* renamed from: com.ironsource.t1$a */
    public static final class a {

        /* renamed from: a */
        public static final a f37859a = new a();

        /* renamed from: b */
        public static final int f37860b = 1;

        /* renamed from: c */
        public static final int f37861c = 1;

        /* renamed from: d */
        public static final int f37862d = 1;

        private a() {
        }
    }

    public C5338t1(String str, String str2, IronSource.EnumC5137a enumC5137a, boolean z, boolean z2, boolean z3) {
        AbstractC10379bz0.m10865q(str, "version");
        AbstractC10379bz0.m10865q(str2, "instanceId");
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        this.f37853a = str;
        this.f37854b = str2;
        this.f37855c = enumC5137a;
        this.f37856d = z;
        this.f37857e = z2;
        this.f37858f = z3;
    }

    @Override // com.ironsource.InterfaceC5357u1
    /* renamed from: a */
    public ArrayList<InterfaceC5395w1> mo24213a() {
        ArrayList<InterfaceC5395w1> arrayList = new ArrayList<>();
        arrayList.add(new C5376v1.v(this.f37853a));
        arrayList.add(new C5376v1.x(this.f37854b));
        arrayList.add(new C5376v1.a(this.f37855c));
        if (this.f37856d) {
            arrayList.add(new C5376v1.p(1));
        }
        if (this.f37857e) {
            arrayList.add(new C5376v1.e(1));
        }
        if (this.f37858f) {
            arrayList.add(new C5376v1.o(1));
        }
        return arrayList;
    }

    public /* synthetic */ C5338t1(String str, String str2, IronSource.EnumC5137a enumC5137a, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, enumC5137a, (i & 8) != 0 ? false : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? true : z3);
    }
}
