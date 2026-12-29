package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: tS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC8172tS {

    /* renamed from: a */
    public static final /* synthetic */ EnumC8172tS[] f57701a;

    static {
        EnumC8172tS[] enumC8172tSArr = {new EnumC8172tS("BUNDLE", 0, "bundle"), new EnumC8172tS("MAP", 1, AdaptyImmutableMapTypeAdapterFactory.MAP)};
        f57701a = enumC8172tSArr;
        LV1.m4405s(enumC8172tSArr);
    }

    public EnumC8172tS(String str, int i, String str2) {
    }

    public static EnumC8172tS valueOf(String str) {
        return (EnumC8172tS) Enum.valueOf(EnumC8172tS.class, str);
    }

    public static EnumC8172tS[] values() {
        return (EnumC8172tS[]) f57701a.clone();
    }
}
