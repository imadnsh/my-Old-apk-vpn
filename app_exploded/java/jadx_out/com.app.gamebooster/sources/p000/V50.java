package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V50 extends K70 {

    /* renamed from: c */
    public String f16026c;

    /* renamed from: d */
    public float f16027d;

    /* renamed from: e */
    public float f16028e;

    @Override // p000.K70
    /* renamed from: i */
    public final Bitmap mo3976i(HashMap hashMap, Bitmap bitmap) {
        Bitmap m3975k = K70.m3975k(hashMap, bitmap, this.f16026c);
        Context context = getContext();
        float max = Math.max(this.f16027d, this.f16028e) * 2.0f;
        if (max <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return m3975k;
        }
        float min = Math.min(max, 25.0f);
        Bitmap createBitmap = Bitmap.createBitmap(m3975k);
        RenderScript create = RenderScript.create(context);
        ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
        Allocation createFromBitmap = Allocation.createFromBitmap(create, m3975k);
        Allocation createFromBitmap2 = Allocation.createFromBitmap(create, createBitmap);
        create2.setRadius(min);
        create2.setInput(createFromBitmap);
        create2.forEach(createFromBitmap2);
        createFromBitmap2.copyTo(createBitmap);
        createFromBitmap.destroy();
        createFromBitmap2.destroy();
        create.destroy();
        return Bitmap.createScaledBitmap(createBitmap, m3975k.getWidth(), m3975k.getHeight(), false);
    }
}
