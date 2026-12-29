package p000;

import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Log;

/* renamed from: c40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10394c40 {

    /* renamed from: a */
    public final TrackGroup f22246a;

    /* renamed from: b */
    public final int[] f22247b;

    public C10394c40(int i, TrackGroup trackGroup, int[] iArr) {
        if (iArr.length == 0) {
            Log.m10129e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f22246a = trackGroup;
        this.f22247b = iArr;
    }
}
