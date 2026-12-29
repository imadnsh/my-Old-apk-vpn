package p000;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;

/* renamed from: e01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10710e01 {

    /* renamed from: a */
    public static final C10710e01 f43747a = new C10710e01();

    /* renamed from: a */
    public final EU1 m28992a(Format format) {
        String str = format.sampleMimeType;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new C7973qg();
                case "application/x-icy":
                    return new C13779wq0();
                case "application/id3":
                    return new C8740Bq0(null);
                case "application/x-emsg":
                    return new C14140z20();
                case "application/x-scte35":
                    return new C13565vY1();
            }
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35202m("Attempted to create decoder for unsupported MIME type: ", str));
    }

    /* renamed from: b */
    public final boolean m28993b(Format format) {
        String str = format.sampleMimeType;
        return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || MimeTypes.APPLICATION_AIT.equals(str);
    }
}
