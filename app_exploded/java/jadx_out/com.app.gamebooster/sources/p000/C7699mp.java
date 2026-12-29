package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: mp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7699mp extends C0574Ii {

    /* renamed from: j */
    public final /* synthetic */ int f52757j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7699mp(String str, C7483je[] c7483jeArr, Function1 function1, int i) {
        super(str, c7483jeArr, function1);
        this.f52757j = i;
    }

    @Override // p000.C0574Ii
    /* renamed from: g */
    public final void mo3655g(Object[] objArr, InterfaceC11830kt1 interfaceC11830kt1, C6709hg c6709hg) {
        switch (this.f52757j) {
            case 0:
                interfaceC11830kt1.mo8865a(((Boolean) ((Function1) this.f6542i).invoke(AbstractC6707he.m30079b(this, objArr, c6709hg))).booleanValue());
                break;
            case 1:
                interfaceC11830kt1.mo8867c(((Number) ((Function1) this.f6542i).invoke(AbstractC6707he.m30079b(this, objArr, c6709hg))).doubleValue());
                break;
            case 2:
                interfaceC11830kt1.mo8868d(((Number) ((Function1) this.f6542i).invoke(AbstractC6707he.m30079b(this, objArr, c6709hg))).floatValue());
                break;
            case 3:
                interfaceC11830kt1.mo8866b(((Number) ((Function1) this.f6542i).invoke(AbstractC6707he.m30079b(this, objArr, c6709hg))).intValue());
                break;
            default:
                interfaceC11830kt1.resolve((String) ((Function1) this.f6542i).invoke(AbstractC6707he.m30079b(this, objArr, c6709hg)));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7699mp(String str, C7483je[] c7483jeArr, Function1 function1, boolean z, int i) {
        super(str, c7483jeArr, function1);
        this.f52757j = i;
    }
}
