package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Bl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8730Bl0 {

    /* renamed from: a */
    public final int f1271a;

    /* renamed from: b */
    public final String f1272b;

    /* renamed from: c */
    public final Integer f1273c;

    /* renamed from: d */
    public final Integer f1274d;

    public C8730Bl0(int i, String str, Throwable th, Integer num, Integer num2) {
        this.f1271a = i;
        this.f1272b = str;
        this.f1273c = num;
        this.f1274d = num2;
    }

    /* renamed from: a */
    public final boolean m835a() {
        int i = this.f1271a;
        return i == 200 || i == 202 || i == 304 || i == 201;
    }

    public /* synthetic */ C8730Bl0(int i, String str, Throwable th, Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : th, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2);
    }
}
