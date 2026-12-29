package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class G82 extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<G82> CREATOR = new C13404uZ1(2);

    /* renamed from: b */
    public final String f4792b;

    /* renamed from: c */
    public final AbstractC12315ns0 f4793c;

    public G82(String str, String str2, C11081gG1 c11081gG1) {
        super(str);
        Assertions.checkArgument(!c11081gG1.isEmpty());
        this.f4792b = str2;
        AbstractC12315ns0 m32843q = AbstractC12315ns0.m32843q(c11081gG1);
        this.f4793c = m32843q;
    }

    /* renamed from: a */
    public static ArrayList m2492a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && G82.class == obj.getClass()) {
            G82 g82 = (G82) obj;
            if (Util.areEqual(this.f2237a, g82.f2237a) && Util.areEqual(this.f4792b, g82.f4792b) && this.f4793c.equals(g82.f4793c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.f2237a);
        String str = this.f4792b;
        return this.f4793c.hashCode() + ((m34585c + (str != null ? str.hashCode() : 0)) * 31);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.media3.common.Metadata.Entry
    public final void populateMediaMetadata(MediaMetadata.Builder builder) {
        char c;
        byte b;
        Long valueOf;
        byte b2;
        String str = this.f2237a;
        str.getClass();
        byte b3 = 10;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        AbstractC12315ns0 abstractC12315ns0 = this.f4793c;
        try {
            switch (c) {
                case 0:
                case '\n':
                    builder.setAlbumTitle((CharSequence) abstractC12315ns0.get(0));
                    break;
                case 1:
                case 11:
                    builder.setComposer((CharSequence) abstractC12315ns0.get(0));
                    break;
                case 2:
                case '\r':
                    String str2 = (String) abstractC12315ns0.get(0);
                    builder.setRecordingMonth(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).setRecordingDay(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    builder.setArtist((CharSequence) abstractC12315ns0.get(0));
                    break;
                case 4:
                case 19:
                    builder.setAlbumArtist((CharSequence) abstractC12315ns0.get(0));
                    break;
                case 5:
                case 20:
                    builder.setConductor((CharSequence) abstractC12315ns0.get(0));
                    break;
                case 6:
                case 21:
                    String[] split = Util.split((String) abstractC12315ns0.get(0), "/");
                    builder.setTrackNumber(Integer.valueOf(Integer.parseInt(split[0]))).setTotalTrackCount(split.length > 1 ? Integer.valueOf(Integer.parseInt(split[1])) : null);
                    break;
                case 7:
                case 17:
                    builder.setTitle((CharSequence) abstractC12315ns0.get(0));
                    break;
                case '\b':
                case 16:
                    builder.setWriter((CharSequence) abstractC12315ns0.get(0));
                    break;
                case '\t':
                case 22:
                    builder.setRecordingYear(Integer.valueOf(Integer.parseInt((String) abstractC12315ns0.get(0))));
                    break;
                case '\f':
                    String str3 = (String) abstractC12315ns0.get(0);
                    str3.getClass();
                    if (!str3.isEmpty()) {
                        int i = str3.charAt(0) != '-' ? 0 : 1;
                        if (i != str3.length()) {
                            int i2 = i + 1;
                            char charAt = str3.charAt(i);
                            if (charAt < 128) {
                                b = UT0.f15460a[charAt];
                            } else {
                                byte[] bArr = UT0.f15460a;
                                b = -1;
                            }
                            if (b >= 0 && b < 10) {
                                long j = -b;
                                long j2 = 10;
                                long j3 = Long.MIN_VALUE / j2;
                                while (true) {
                                    if (i2 < str3.length()) {
                                        int i3 = i2 + 1;
                                        char charAt2 = str3.charAt(i2);
                                        if (charAt2 < 128) {
                                            b2 = UT0.f15460a[charAt2];
                                        } else {
                                            byte[] bArr2 = UT0.f15460a;
                                            b2 = -1;
                                        }
                                        if (b2 >= 0 && b2 < b3 && j >= j3) {
                                            long j4 = j * j2;
                                            long j5 = b2;
                                            if (j4 >= j5 - Long.MIN_VALUE) {
                                                j = j4 - j5;
                                                i2 = i3;
                                                b3 = 10;
                                            }
                                        }
                                    } else if (i != 0) {
                                        valueOf = Long.valueOf(j);
                                    } else if (j != Long.MIN_VALUE) {
                                        valueOf = Long.valueOf(-j);
                                    }
                                }
                            }
                        }
                    }
                    valueOf = null;
                    Integer valueOf2 = (valueOf == null || valueOf.longValue() != ((long) valueOf.intValue())) ? null : Integer.valueOf(valueOf.intValue());
                    if (valueOf2 != null) {
                        String m2013a = AbstractC8902Eq0.m2013a(valueOf2.intValue());
                        if (m2013a != null) {
                            builder.setGenre(m2013a);
                            break;
                        }
                    } else {
                        builder.setGenre((CharSequence) abstractC12315ns0.get(0));
                        break;
                    }
                    break;
                case 14:
                    ArrayList m2492a = m2492a((String) abstractC12315ns0.get(0));
                    int size = m2492a.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                builder.setRecordingDay((Integer) m2492a.get(2));
                            }
                        }
                        builder.setRecordingMonth((Integer) m2492a.get(1));
                    }
                    builder.setRecordingYear((Integer) m2492a.get(0));
                    break;
                case 15:
                    ArrayList m2492a2 = m2492a((String) abstractC12315ns0.get(0));
                    int size2 = m2492a2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                builder.setReleaseDay((Integer) m2492a2.get(2));
                            }
                        }
                        builder.setReleaseMonth((Integer) m2492a2.get(1));
                    }
                    builder.setReleaseYear((Integer) m2492a2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // p000.AbstractC8794Cq0
    public final String toString() {
        return this.f2237a + ": description=" + this.f4792b + ": values=" + this.f4793c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2237a);
        parcel.writeString(this.f4792b);
        parcel.writeStringArray((String[]) this.f4793c.toArray(new String[0]));
    }
}
