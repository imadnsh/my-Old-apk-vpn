package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Cf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3338Cf implements InterfaceC4938cc<AbstractC5409wf, C5374v> {
    @Override // com.ironsource.InterfaceC4938cc
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C5374v mo17801a(AbstractC5409wf abstractC5409wf) {
        String str;
        String str2;
        String str3;
        EnumC5051i8 enumC5051i8;
        String m19213c;
        AbstractC10379bz0.m10865q(abstractC5409wf, "input");
        EnumC3356Df mo17659b = abstractC5409wf.mo17659b();
        C3538O m24617a = abstractC5409wf.m24617a();
        if (m24617a == null || (str = m24617a.m19218h()) == null) {
            str = "0";
        }
        C3538O m24617a2 = abstractC5409wf.m24617a();
        if (m24617a2 == null || (str2 = m24617a2.m19219i()) == null) {
            str2 = "0";
        }
        C3538O m24617a3 = abstractC5409wf.m24617a();
        if (m24617a3 == null || (str3 = m24617a3.m19217g()) == null) {
            str3 = "0";
        }
        C3538O m24617a4 = abstractC5409wf.m24617a();
        if (m24617a4 == null || (enumC5051i8 = m24617a4.m19215e()) == null) {
            enumC5051i8 = EnumC5051i8.f35246c;
        }
        C3538O m24617a5 = abstractC5409wf.m24617a();
        return new C5374v(mo17659b, str, str2, str3, enumC5051i8, (m24617a5 == null || (m19213c = m24617a5.m19213c()) == null) ? "0" : m19213c);
    }
}
