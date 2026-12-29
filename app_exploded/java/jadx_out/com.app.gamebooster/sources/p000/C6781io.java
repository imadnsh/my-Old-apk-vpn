package p000;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;

/* renamed from: io */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6781io implements IX0 {

    /* renamed from: a */
    public final Context f47334a;

    public C6781io(Context context) {
        this.f47334a = context;
    }

    @Override // p000.IX0
    /* renamed from: d */
    public JX0 mo3600d(HX0 hx0) {
        Context context;
        int i = Util.SDK_INT;
        if (i < 23 || (i < 31 && ((context = this.f47334a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))) {
            return new C9523Qc1(7).mo3600d(hx0);
        }
        int trackType = MimeTypes.getTrackType(hx0.f5838c.sampleMimeType);
        Log.m10130i("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + Util.getTrackTypeString(trackType));
        return new C11197gz2(trackType).mo3600d(hx0);
    }

    public C6781io(ContextWrapper contextWrapper) {
        this.f47334a = contextWrapper.getApplicationContext();
    }
}
