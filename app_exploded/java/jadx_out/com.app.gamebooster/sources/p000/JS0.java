package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JS0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ EnumC10941fS0 f7165i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JS0(EnumC10941fS0 enumC10941fS0) {
        super(1);
        this.f7165i = enumC10941fS0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EnumC10941fS0 enumC10941fS0 = (EnumC10941fS0) obj;
        AbstractC10379bz0.m10865q(enumC10941fS0, "level");
        EnumC10941fS0 enumC10941fS02 = EnumC10941fS0.NONE;
        EnumC10941fS0 enumC10941fS03 = this.f7165i;
        return Boolean.valueOf(enumC10941fS03 != enumC10941fS02 && enumC10941fS0.compareTo(enumC10941fS03) <= 0);
    }
}
