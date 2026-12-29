package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC12315ns0;
import p000.C0658Jr;
import p000.C11081gG1;
import p000.C11500is0;
import p000.C11663js0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class CueGroup {

    @UnstableApi
    public static final CueGroup EMPTY_TIME_ZERO;
    private static final String FIELD_CUES;
    private static final String FIELD_PRESENTATION_TIME_US;
    public final AbstractC12315ns0 cues;

    @UnstableApi
    public final long presentationTimeUs;

    static {
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        EMPTY_TIME_ZERO = new CueGroup(C11081gG1.f45491e, 0L);
        FIELD_CUES = Util.intToStringMaxRadix(0);
        FIELD_PRESENTATION_TIME_US = Util.intToStringMaxRadix(1);
    }

    @UnstableApi
    public CueGroup(List<Cue> list, long j) {
        this.cues = AbstractC12315ns0.m32843q(list);
        this.presentationTimeUs = j;
    }

    private static AbstractC12315ns0 filterOutBitmapCues(List<Cue> list) {
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).bitmap == null) {
                m32841n.m29208a(list.get(i));
            }
        }
        return m32841n.m31341g();
    }

    @UnstableApi
    public static CueGroup fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_CUES);
        return new CueGroup(parcelableArrayList == null ? C11081gG1.f45491e : BundleCollectionUtil.fromBundleList(new C0658Jr(2), parcelableArrayList), bundle.getLong(FIELD_PRESENTATION_TIME_US));
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(FIELD_CUES, BundleCollectionUtil.toBundleArrayList(filterOutBitmapCues(this.cues), new C0658Jr(3)));
        bundle.putLong(FIELD_PRESENTATION_TIME_US, this.presentationTimeUs);
        return bundle;
    }
}
