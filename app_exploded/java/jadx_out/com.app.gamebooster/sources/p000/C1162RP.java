package p000;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import java.util.Objects;

/* renamed from: RP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1162RP {

    /* renamed from: b */
    public static final C1162RP f13097b = new C1162RP(1);

    /* renamed from: a */
    public final /* synthetic */ int f13098a;

    public /* synthetic */ C1162RP(int i) {
        this.f13098a = i;
    }

    /* renamed from: a */
    public final X22 m6376a(Format format) {
        X22 c7616lY;
        switch (this.f13098a) {
            case 0:
                String str = format.sampleMimeType;
                if (str != null) {
                    switch (str) {
                        case "application/dvbsubs":
                            c7616lY = new C7616lY(format.initializationData);
                            break;
                        case "application/pgs":
                            return new C1320Ts(22);
                        case "application/x-mp4-vtt":
                            return new A21();
                        case "text/vtt":
                            return new C11250hJ1(7);
                        case "application/x-quicktime-tx3g":
                            c7616lY = new C12443of2(format.initializationData);
                            break;
                        case "text/x-ssa":
                            c7616lY = new UY1(format.initializationData);
                            break;
                        case "application/x-subrip":
                            return new C10554d22();
                        case "application/ttml+xml":
                            return new C10974ff2();
                    }
                    return c7616lY;
                }
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unsupported MIME type: ", str));
            default:
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
        }
    }

    /* renamed from: b */
    public final int m6377b(Format format) {
        switch (this.f13098a) {
            case 0:
                String str = format.sampleMimeType;
                if (str != null) {
                    switch (str) {
                        case "application/dvbsubs":
                        case "application/pgs":
                        case "application/x-mp4-vtt":
                        case "application/x-quicktime-tx3g":
                            return 2;
                        case "text/vtt":
                        case "text/x-ssa":
                        case "application/x-subrip":
                        case "application/ttml+xml":
                            return 1;
                    }
                }
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unsupported MIME type: ", str));
            default:
                return 1;
        }
    }

    /* renamed from: c */
    public final boolean m6378c(Format format) {
        switch (this.f13098a) {
            case 0:
                String str = format.sampleMimeType;
                return Objects.equals(str, MimeTypes.TEXT_SSA) || Objects.equals(str, MimeTypes.TEXT_VTT) || Objects.equals(str, MimeTypes.APPLICATION_MP4VTT) || Objects.equals(str, MimeTypes.APPLICATION_SUBRIP) || Objects.equals(str, MimeTypes.APPLICATION_TX3G) || Objects.equals(str, MimeTypes.APPLICATION_PGS) || Objects.equals(str, MimeTypes.APPLICATION_DVBSUBS) || Objects.equals(str, MimeTypes.APPLICATION_TTML);
            default:
                return false;
        }
    }
}
