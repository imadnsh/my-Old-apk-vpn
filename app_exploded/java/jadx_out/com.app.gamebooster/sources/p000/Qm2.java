package p000;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import io.sentry.android.core.AbstractC6925S;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Qm2 implements GLSurfaceView.Renderer {

    /* renamed from: h */
    public static final String[] f12673h = {"y_tex", "u_tex", "v_tex"};

    /* renamed from: i */
    public static final FloatBuffer f12674i = GlUtil.createBuffer(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

    /* renamed from: a */
    public final Rm2 f12675a;

    /* renamed from: b */
    public final int[] f12676b = new int[3];

    /* renamed from: c */
    public final int[] f12677c = new int[3];

    /* renamed from: d */
    public final int[] f12678d = new int[3];

    /* renamed from: e */
    public final int[] f12679e = new int[3];

    /* renamed from: f */
    public final AtomicReference f12680f = new AtomicReference();

    /* renamed from: g */
    public GlProgram f12681g;

    public Qm2(Rm2 rm2) {
        this.f12675a = rm2;
        for (int i = 0; i < 3; i++) {
            int[] iArr = this.f12678d;
            this.f12679e[i] = -1;
            iArr[i] = -1;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        if (this.f12680f.getAndSet(null) != null) {
            throw new ClassCastException();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int[] iArr = this.f12677c;
        try {
            GlProgram glProgram = new GlProgram("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.f12681g = glProgram;
            GLES20.glVertexAttribPointer(glProgram.getAttributeArrayLocationAndEnable("in_pos"), 2, 5126, false, 0, (Buffer) f12674i);
            iArr[0] = this.f12681g.getAttributeArrayLocationAndEnable("in_tc_y");
            iArr[1] = this.f12681g.getAttributeArrayLocationAndEnable("in_tc_u");
            iArr[2] = this.f12681g.getAttributeArrayLocationAndEnable("in_tc_v");
            this.f12681g.getUniformLocation("mColorConversion");
            GlUtil.checkGlError();
            int[] iArr2 = this.f12676b;
            try {
                GLES20.glGenTextures(3, iArr2, 0);
                for (int i = 0; i < 3; i++) {
                    GLES20.glUniform1i(this.f12681g.getUniformLocation(f12673h[i]), i);
                    GLES20.glActiveTexture(33984 + i);
                    GlUtil.bindTexture(3553, iArr2[i], 9729);
                }
                GlUtil.checkGlError();
            } catch (GlUtil.GlException e) {
                AbstractC6925S.m30752i("VideoDecoderGLSV", "Failed to set up the textures", e);
            }
            GlUtil.checkGlError();
        } catch (GlUtil.GlException e2) {
            AbstractC6925S.m30752i("VideoDecoderGLSV", "Failed to set up the textures and program", e2);
        }
    }
}
