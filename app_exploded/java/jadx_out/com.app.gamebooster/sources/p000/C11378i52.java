package p000;

import android.graphics.drawable.ColorDrawable;

/* renamed from: i52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11378i52 extends AbstractC11619jd1 {

    /* renamed from: b */
    public final /* synthetic */ int f46913b;

    /* renamed from: c */
    public final /* synthetic */ ViewOnLayoutChangeListenerC11541j52 f46914c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11378i52(ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52, int i, boolean z) {
        super(null);
        this.f46913b = i;
        this.f46914c = viewOnLayoutChangeListenerC11541j52;
    }

    @Override // p000.AbstractC11619jd1
    /* renamed from: a */
    public final void mo29488a(InterfaceC12711qF0 interfaceC12711qF0, Object obj, Object obj2) {
        switch (this.f46913b) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (Float) obj, (Float) obj2);
                break;
            case 1:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (String) obj, (String) obj2);
                break;
            case 2:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (String) obj, (String) obj2);
                break;
            case 3:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (Integer) obj, (Integer) obj2);
                break;
            case 4:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (String) obj, (String) obj2);
                break;
            case 5:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Boolean bool = (Boolean) obj2;
                Boolean bool2 = (Boolean) obj;
                if (bool.booleanValue() != bool2.booleanValue()) {
                    ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52 = this.f46914c;
                    viewOnLayoutChangeListenerC11541j52.m31442f(null);
                    ViewOnLayoutChangeListenerC11541j52.m31439c(viewOnLayoutChangeListenerC11541j52, bool2, bool);
                    break;
                }
                break;
            case 6:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Integer num = (Integer) obj2;
                if (!AbstractC10379bz0.m10859k(num, (Integer) obj)) {
                    this.f46914c.setBackground(num != null ? new ColorDrawable(num.intValue()) : null);
                    break;
                }
                break;
            case 7:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (Integer) obj, (Integer) obj2);
                break;
            case 8:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (Integer) obj, (Integer) obj2);
                break;
            case 9:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Boolean bool3 = (Boolean) obj2;
                bool3.booleanValue();
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, bool4, bool3);
                break;
            case 10:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (Integer) obj, (Integer) obj2);
                break;
            case 11:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (String) obj, (String) obj2);
                break;
            case 12:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (Integer) obj, (Integer) obj2);
                break;
            case 13:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (Integer) obj, (Integer) obj2);
                break;
            case 14:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (Integer) obj, (Integer) obj2);
                break;
            default:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                ViewOnLayoutChangeListenerC11541j52.m31439c(this.f46914c, (Float) obj, (Float) obj2);
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C11378i52(p000.ViewOnLayoutChangeListenerC11541j52 r1, int r2) {
        /*
            r0 = this;
            r0.f46913b = r2
            switch(r2) {
                case 9: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.f46914c = r1
            r0.<init>(r2)
            return
        Ld:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.f46914c = r1
            r0.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11378i52.<init>(j52, int):void");
    }
}
