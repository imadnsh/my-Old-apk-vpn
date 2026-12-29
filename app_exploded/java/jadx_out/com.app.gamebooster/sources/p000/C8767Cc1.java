package p000;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;

/* renamed from: Cc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8767Cc1 implements InterfaceC11955lg2 {

    /* renamed from: a */
    public final /* synthetic */ int f2090a = 0;

    /* renamed from: b */
    public final InterfaceC11955lg2 f2091b;

    public C8767Cc1(InterfaceC11955lg2 interfaceC11955lg2) {
        this.f2091b = interfaceC11955lg2;
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: a */
    public final Object mo1262a(Object obj, C6709hg c6709hg, boolean z) {
        boolean z2;
        switch (this.f2090a) {
            case 0:
                if (obj == null || (((z2 = obj instanceof Dynamic)) && ((Dynamic) obj).isNull())) {
                    return null;
                }
                InterfaceC11955lg2 interfaceC11955lg2 = this.f2091b;
                return (!interfaceC11955lg2.mo57b() || z || z2) ? interfaceC11955lg2.mo1262a(obj, c6709hg, z) : obj;
            default:
                return obj instanceof Hl2 ? Hl2.f5973a : new Il2(this.f2091b.mo1262a(obj, c6709hg, false));
        }
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: b */
    public final boolean mo57b() {
        switch (this.f2090a) {
            case 0:
                return this.f2091b.mo57b();
            default:
                return false;
        }
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        switch (this.f2090a) {
            case 0:
                return new ExpectedType(new SingleType(EnumC6422dH.f43293w, new ExpectedType[]{this.f2091b.mo58c()}));
            default:
                return new ExpectedType(new SingleType(EnumC6422dH.f43294x, new ExpectedType[]{this.f2091b.mo58c()}));
        }
    }

    public C8767Cc1(C12446og2 c12446og2, InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "innerType");
        InterfaceC14176zF0 interfaceC14176zF02 = ((GF0) AbstractC8207tz.m34795Q0(interfaceC14176zF0.mo493j())).f4865b;
        if (interfaceC14176zF02 != null) {
            this.f2091b = c12446og2.mo32512a(interfaceC14176zF02);
            return;
        }
        throw new IllegalArgumentException("The ValueOrUndefined type should contain the argument type.");
    }
}
