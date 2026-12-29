package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: Bb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8711Bb2 extends AbstractC13402uY1 {
    public static final Parcelable.Creator<C8711Bb2> CREATOR = new C13404uZ1(3);

    /* renamed from: a */
    public final long f1170a;

    /* renamed from: b */
    public final long f1171b;

    public C8711Bb2(long j, long j2) {
        this.f1170a = j;
        this.f1171b = j2;
    }

    /* renamed from: a */
    public static long m693a(long j, ParsableByteArray parsableByteArray) {
        long readUnsignedByte = parsableByteArray.readUnsignedByte();
        return (128 & readUnsignedByte) != 0 ? 8589934591L & ((((readUnsignedByte & 1) << 32) | parsableByteArray.readUnsignedInt()) + j) : C1848C.TIME_UNSET;
    }

    @Override // p000.AbstractC13402uY1
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        sb.append(this.f1170a);
        sb.append(", playbackPositionUs= ");
        return GD0.m2527i(this.f1171b, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f1170a);
        parcel.writeLong(this.f1171b);
    }
}
