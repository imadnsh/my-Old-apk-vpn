package com.ironsource;

import com.ironsource.C5087k6;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C11574jI1;

/* renamed from: com.ironsource.x4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5417x4 implements InterfaceC5380v5<C3565P8> {

    /* renamed from: a */
    private final InterfaceC5194n6 f38199a;

    /* renamed from: b */
    private final String f38200b;

    /* renamed from: c */
    private final InterfaceC3546O7 f38201c;

    /* renamed from: d */
    private final Function1 f38202d;

    /* renamed from: e */
    private C3565P8 f38203e;

    public C5417x4(InterfaceC5194n6 interfaceC5194n6, String str, InterfaceC3546O7 interfaceC3546O7, Function1 function1) {
        AbstractC10379bz0.m10865q(interfaceC5194n6, C5087k6.c.f35392a);
        AbstractC10379bz0.m10865q(str, "destinationPath");
        AbstractC10379bz0.m10865q(interfaceC3546O7, "downloadManager");
        AbstractC10379bz0.m10865q(function1, "onFinish");
        this.f38199a = interfaceC5194n6;
        this.f38200b = str;
        this.f38201c = interfaceC3546O7;
        this.f38202d = function1;
        this.f38203e = new C3565P8(mo21261c());
    }

    @Override // com.ironsource.InterfaceC5094kd
    /* renamed from: a */
    public void mo21258a(C3565P8 c3565p8) {
        AbstractC10379bz0.m10865q(c3565p8, "file");
        mo21263i().invoke(new C11574jI1(c3565p8));
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: b */
    public void mo21260b(C3565P8 c3565p8) {
        AbstractC10379bz0.m10865q(c3565p8, "<set-?>");
        this.f38203e = c3565p8;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: c */
    public String mo21261c() {
        return this.f38200b;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: d */
    public InterfaceC5194n6 mo21262d() {
        return this.f38199a;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: i */
    public Function1 mo21263i() {
        return this.f38202d;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: k */
    public C3565P8 mo21264k() {
        return this.f38203e;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: l */
    public InterfaceC3546O7 mo21265l() {
        return this.f38201c;
    }

    @Override // com.ironsource.InterfaceC5094kd
    /* renamed from: a */
    public void mo21259a(C3565P8 c3565p8, C3403G8 c3403g8) {
        AbstractC10379bz0.m10865q(c3403g8, "error");
        mo21263i().invoke(new C11574jI1(AbstractC13426uh0.m34972o(new Exception(AbstractC8323vk.m35202m("Unable to download mobileController.html: ", c3403g8.m18425b())))));
    }
}
