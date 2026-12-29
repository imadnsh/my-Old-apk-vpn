package p000;

import java.io.Serializable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ph2 extends AbstractC10657di2 {

    /* renamed from: b */
    public final /* synthetic */ int f11796b = 1;

    /* renamed from: c */
    public final /* synthetic */ C10820ei2 f11797c;

    /* renamed from: d */
    public final Object f11798d;

    /* renamed from: e */
    public final Serializable f11799e;

    /* renamed from: f */
    public final Object f11800f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ph2(C10820ei2 c10820ei2, S92 s92, int i, String str, C11398iC1 c11398iC1) {
        super(i);
        this.f11797c = c10820ei2;
        this.f11798d = s92;
        this.f11799e = str;
        this.f11800f = c11398iC1;
        AbstractC13263th0.m34716g("createView", i);
    }

    @Override // p000.InterfaceC10167ai2
    public final void execute() {
        switch (this.f11796b) {
            case 0:
                int i = this.f43547a;
                AbstractC13263th0.m34725r("createView", i);
                this.f11797c.f44313b.createView((S92) this.f11798d, i, (String) this.f11799e, (C11398iC1) this.f11800f);
                break;
            default:
                this.f11797c.f44313b.manageChildren(this.f43547a, (int[]) this.f11798d, (C11487in2[]) this.f11799e, (int[]) this.f11800f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Ph2(C10820ei2 c10820ei2, int i, int[] iArr, C11487in2[] c11487in2Arr, int[] iArr2) {
        super(i);
        this.f11797c = c10820ei2;
        this.f11798d = iArr;
        this.f11799e = c11487in2Arr;
        this.f11800f = iArr2;
    }
}
