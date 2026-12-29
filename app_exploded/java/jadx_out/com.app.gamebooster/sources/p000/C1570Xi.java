package p000;

import androidx.media3.common.util.ParsableByteArray;

/* renamed from: Xi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1570Xi {

    /* renamed from: a */
    public final int f17909a;

    /* renamed from: b */
    public int f17910b;

    /* renamed from: c */
    public int f17911c;

    /* renamed from: d */
    public long f17912d;

    /* renamed from: e */
    public final boolean f17913e;

    /* renamed from: f */
    public final ParsableByteArray f17914f;

    /* renamed from: g */
    public final ParsableByteArray f17915g;

    /* renamed from: h */
    public int f17916h;

    /* renamed from: i */
    public int f17917i;

    public C1570Xi(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
        this.f17915g = parsableByteArray;
        this.f17914f = parsableByteArray2;
        this.f17913e = z;
        parsableByteArray2.setPosition(12);
        this.f17909a = parsableByteArray2.readUnsignedIntToInt();
        parsableByteArray.setPosition(12);
        this.f17917i = parsableByteArray.readUnsignedIntToInt();
        AbstractC10075a61.m9205v("first_chunk must be 1", parsableByteArray.readInt() == 1);
        this.f17910b = -1;
    }

    /* renamed from: a */
    public final boolean m8235a() {
        int i = this.f17910b + 1;
        this.f17910b = i;
        if (i == this.f17909a) {
            return false;
        }
        boolean z = this.f17913e;
        ParsableByteArray parsableByteArray = this.f17914f;
        this.f17912d = z ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
        if (this.f17910b == this.f17916h) {
            ParsableByteArray parsableByteArray2 = this.f17915g;
            this.f17911c = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray2.skipBytes(4);
            int i2 = this.f17917i - 1;
            this.f17917i = i2;
            this.f17916h = i2 > 0 ? parsableByteArray2.readUnsignedIntToInt() - 1 : -1;
        }
        return true;
    }
}
