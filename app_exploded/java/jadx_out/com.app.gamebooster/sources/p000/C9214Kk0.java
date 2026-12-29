package p000;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import java.util.Map;

/* renamed from: Kk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9214Kk0 extends C12232nL1 {

    /* renamed from: H */
    public final Map f8156H;

    /* renamed from: I */
    public DrmInitData f8157I;

    public C9214Kk0(C1091QM c1091qm, InterfaceC8308vX interfaceC8308vX, C8030rX c8030rX, Map map) {
        super(c1091qm, interfaceC8308vX, c8030rX);
        this.f8156H = map;
    }

    @Override // p000.C12232nL1
    /* renamed from: j */
    public final Format mo4170j(Format format) {
        DrmInitData drmInitData;
        DrmInitData drmInitData2 = this.f8157I;
        if (drmInitData2 == null) {
            drmInitData2 = format.drmInitData;
        }
        if (drmInitData2 != null && (drmInitData = (DrmInitData) this.f8156H.get(drmInitData2.schemeType)) != null) {
            drmInitData2 = drmInitData;
        }
        Metadata metadata = format.metadata;
        if (metadata != null) {
            int length = metadata.length();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                Metadata.Entry entry = metadata.get(i2);
                if ((entry instanceof C11012fs1) && "com.apple.streaming.transportStreamTimestamp".equals(((C11012fs1) entry).f45248b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    Metadata.Entry[] entryArr = new Metadata.Entry[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            entryArr[i < i2 ? i : i - 1] = metadata.get(i);
                        }
                        i++;
                    }
                    metadata = new Metadata(entryArr);
                }
            }
            if (drmInitData2 == format.drmInitData || metadata != format.metadata) {
                format = format.buildUpon().setDrmInitData(drmInitData2).setMetadata(metadata).build();
            }
            return super.mo4170j(format);
        }
        metadata = null;
        if (drmInitData2 == format.drmInitData) {
        }
        format = format.buildUpon().setDrmInitData(drmInitData2).setMetadata(metadata).build();
        return super.mo4170j(format);
    }
}
