package p000;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: cd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC10477cd1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC10477cd1[] $VALUES;
    public static final EnumC10477cd1 DEVICE_GESTURE;
    private final String eventName;
    private final Z50 flag;
    private final P80 flagEffect;

    static {
        EnumC10477cd1 enumC10477cd1 = new EnumC10477cd1("DEVICE_GESTURE", 0, "sdk.device_gesture", Z50.SDK_EVENT_DEVICE_GESTURE, null, 4, null);
        DEVICE_GESTURE = enumC10477cd1;
        EnumC10477cd1[] enumC10477cd1Arr = {enumC10477cd1};
        $VALUES = enumC10477cd1Arr;
        $ENTRIES = LV1.m4405s(enumC10477cd1Arr);
    }

    private EnumC10477cd1(String str, int i, String str2, Z50 z50, P80 p80) {
        this.eventName = str2;
        this.flag = z50;
        this.flagEffect = p80;
    }

    public static EnumC10477cd1 valueOf(String str) {
        return (EnumC10477cd1) Enum.valueOf(EnumC10477cd1.class, str);
    }

    public static EnumC10477cd1[] values() {
        return (EnumC10477cd1[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final boolean m11070a(InterfaceC12626pm0 interfaceC12626pm0) {
        AbstractC10379bz0.m10865q(interfaceC12626pm0, HandleInvocationsFromAdViewer.KEY_FLAGS);
        P80 p80 = this.flagEffect;
        Z50 z50 = this.flag;
        p80.getClass();
        if (z50 != null) {
            InterfaceC13115sm0 interfaceC13115sm0 = (InterfaceC13115sm0) ((C7647m) interfaceC12626pm0).f52007b;
            AbstractC10379bz0.m10865q(interfaceC13115sm0, "$featureManager");
            if (((C12357o60) interfaceC13115sm0).m32942a(z50) != (p80 == P80.ENABLES)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final String m11071b() {
        P80 p80 = this.flagEffect;
        Z50 z50 = this.flag;
        p80.getClass();
        if (z50 == null) {
            return "nothing";
        }
        if (p80 == P80.ENABLES) {
            return z50.m8814c() + " is off";
        }
        return z50.m8814c() + " is on";
    }

    /* renamed from: c */
    public final String m11072c() {
        return this.eventName;
    }

    public /* synthetic */ EnumC10477cd1(String str, int i, String str2, Z50 z50, P80 p80, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, (i2 & 2) != 0 ? null : z50, (i2 & 4) != 0 ? P80.ENABLES : p80);
    }
}
