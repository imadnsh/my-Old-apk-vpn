package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: e9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6477e9 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f43853i;

    /* renamed from: j */
    public final /* synthetic */ DialogC0293ET f43854j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6477e9(DialogC0293ET dialogC0293ET, int i) {
        super(1);
        this.f43853i = i;
        this.f43854j = dialogC0293ET;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f43853i) {
            case 0:
                DialogC0293ET dialogC0293ET = this.f43854j;
                dialogC0293ET.show();
                return new C0747L8(dialogC0293ET, 1);
            default:
                DialogC0293ET dialogC0293ET2 = this.f43854j;
                if (dialogC0293ET2.f3408e.f1912a) {
                    dialogC0293ET2.f3407d.invoke();
                }
                return Ti2.f14964a;
        }
    }
}
