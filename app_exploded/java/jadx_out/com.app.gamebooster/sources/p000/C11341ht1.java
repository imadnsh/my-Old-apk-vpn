package p000;

import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: ht1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11341ht1 {

    /* renamed from: i */
    public static final float[] f46643i = {1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f};

    /* renamed from: j */
    public static final float[] f46644j = {1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 1.0f};

    /* renamed from: k */
    public static final float[] f46645k = {0.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f};

    /* renamed from: a */
    public int f46646a;

    /* renamed from: b */
    public C1774aj f46647b;

    /* renamed from: c */
    public GlProgram f46648c;

    /* renamed from: d */
    public int f46649d;

    /* renamed from: e */
    public int f46650e;

    /* renamed from: f */
    public int f46651f;

    /* renamed from: g */
    public int f46652g;

    /* renamed from: h */
    public int f46653h;

    /* renamed from: b */
    public static boolean m30136b(C11178gt1 c11178gt1) {
        C11015ft1 c11015ft1 = c11178gt1.f45889a;
        C11015ft1 c11015ft12 = c11178gt1.f45890b;
        C1774aj[] c1774ajArr = c11015ft1.f45259a;
        if (c1774ajArr.length == 1 && c1774ajArr[0].f20283b == 0) {
            C1774aj[] c1774ajArr2 = c11015ft12.f45259a;
            if (c1774ajArr2.length == 1 && c1774ajArr2[0].f20283b == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m30137a() {
        try {
            GlProgram glProgram = new GlProgram("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f46648c = glProgram;
            this.f46649d = glProgram.getUniformLocation("uMvpMatrix");
            this.f46650e = this.f46648c.getUniformLocation("uTexMatrix");
            this.f46651f = this.f46648c.getAttributeArrayLocationAndEnable("aPosition");
            this.f46652g = this.f46648c.getAttributeArrayLocationAndEnable("aTexCoords");
            this.f46653h = this.f46648c.getUniformLocation("uTexture");
        } catch (GlUtil.GlException e) {
            AbstractC6925S.m30752i("ProjectionRenderer", "Failed to initialize the program", e);
        }
    }
}
