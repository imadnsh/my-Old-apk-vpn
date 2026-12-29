package p000;

import java.util.Arrays;
import kotlinx.serialization.SerializationException;

/* renamed from: z10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14137z10 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public final Enum[] f61597a;

    /* renamed from: b */
    public final C13497v42 f61598b;

    public C14137z10(String str, Enum[] enumArr) {
        this.f61597a = enumArr;
        this.f61598b = AbstractC13019s81.m34078U(new C1401V9(11, this, str));
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        int mo2178B = interfaceC0415GM.mo2178B(getDescriptor());
        Enum[] enumArr = this.f61597a;
        if (mo2178B >= 0 && mo2178B < enumArr.length) {
            return enumArr[mo2178B];
        }
        throw new SerializationException(mo2178B + " is not among valid " + getDescriptor().mo113i() + " enum values, values size is " + enumArr.length);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return (AQ1) this.f61598b.getValue();
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        Enum r5 = (Enum) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(r5, "value");
        Enum[] enumArr = this.f61597a;
        int m32264B0 = AbstractC7626li.m32264B0(enumArr, r5);
        if (m32264B0 != -1) {
            i00.mo3401n(getDescriptor(), m32264B0);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r5);
        sb.append(" is not a valid enum ");
        sb.append(getDescriptor().mo113i());
        sb.append(", must be one of ");
        String arrays = Arrays.toString(enumArr);
        AbstractC10379bz0.m10864p(arrays, "toString(...)");
        sb.append(arrays);
        throw new SerializationException(sb.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().mo113i() + '>';
    }
}
