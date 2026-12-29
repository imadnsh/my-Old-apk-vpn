package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: NX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0904NX implements InterfaceC12571pQ1 {

    /* renamed from: a */
    public final /* synthetic */ int f10233a;

    /* renamed from: b */
    public final InterfaceC12571pQ1 f10234b;

    /* renamed from: c */
    public final Function1 f10235c;

    public C0904NX(InterfaceC12571pQ1 interfaceC12571pQ1, Function1 function1, int i) {
        this.f10233a = i;
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(interfaceC12571pQ1, "sequence");
                this.f10234b = interfaceC12571pQ1;
                this.f10235c = function1;
                break;
            default:
                this.f10234b = interfaceC12571pQ1;
                this.f10235c = function1;
                break;
        }
    }

    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        switch (this.f10233a) {
            case 0:
                return new C0840MX(this);
            default:
                return new C0840MX(this, (byte) 0);
        }
    }
}
