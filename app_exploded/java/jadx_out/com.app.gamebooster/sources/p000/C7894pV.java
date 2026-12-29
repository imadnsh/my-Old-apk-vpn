package p000;

import android.text.TextUtils;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: pV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7894pV implements InterfaceC1693ZZ {

    /* renamed from: a */
    public final /* synthetic */ int f54851a;

    /* renamed from: b */
    public final String f54852b;

    public /* synthetic */ C7894pV(String str, int i) {
        this.f54851a = i;
        this.f54852b = str;
    }

    /* renamed from: a */
    public static C7894pV m33247a(ParsableByteArray parsableByteArray) {
        String str;
        parsableByteArray.skipBytes(2);
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int i = readUnsignedByte >> 1;
        int readUnsignedByte2 = ((parsableByteArray.readUnsignedByte() >> 3) & 31) | ((readUnsignedByte & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        return new C7894pV(AbstractC13186t92.m34591i(readUnsignedByte2, readUnsignedByte2 >= 10 ? "." : ".0", sb), 0);
    }

    @Override // p000.InterfaceC1693ZZ
    /* renamed from: c */
    public boolean mo3353c(CharSequence charSequence, int i, int i2, C11306hh2 c11306hh2) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.f54852b)) {
            return true;
        }
        c11306hh2.f46510c = (c11306hh2.f46510c & 3) | 4;
        return false;
    }

    @Override // p000.InterfaceC1693ZZ
    public Object getResult() {
        return this;
    }

    public String toString() {
        switch (this.f54851a) {
            case 2:
                return GD0.m2531m(new StringBuilder("<"), this.f54852b, '>');
            default:
                return super.toString();
        }
    }
}
