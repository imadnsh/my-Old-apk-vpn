package p000;

/* renamed from: Wp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9872Wp0 extends AbstractC10189aq0 implements InterfaceC13776wp0 {

    /* renamed from: k */
    public final byte f17199k;

    public C9872Wp0(byte b) {
        this.f17199k = b;
        EnumC10352bq0 enumC10352bq0 = EnumC10352bq0.f22046b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9872Wp0) && this.f17199k == ((C9872Wp0) obj).f17199k;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f17199k);
    }

    public final String toString() {
        return AbstractC8323vk.m35204o(new StringBuilder("ParameterProblem(pointer="), this.f17199k, ')');
    }
}
