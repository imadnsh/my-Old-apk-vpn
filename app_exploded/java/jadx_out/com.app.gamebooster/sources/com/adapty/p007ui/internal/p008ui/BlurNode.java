package com.adapty.p007ui.internal.p008ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.os.Build;
import com.adapty.p007ui.internal.utils.StackBlurWorker;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC11039g11;
import p000.AbstractC1277TC;
import p000.C13697wJ0;
import p000.InterfaceC0499HW;
import p000.InterfaceC0683KE;
import p000.InterfaceC0882NC;
import p000.InterfaceC2015cR;
import p000.InterfaceC8202tu;

@Metadata(m32049d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001a\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u000f*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R+\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR+\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0017R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006."}, m32050d2 = {"Lcom/adapty/ui/internal/ui/BlurNode;", "Lg11;", "LHW;", "LNC;", "LGV;", "blurRadius", "captureExpand", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "LKE;", "", "blurPx", "", "captureExpandPx", "(LKE;F)I", "LTi2;", "drawBlurHardware", "(LKE;F)V", "drawBlurSoftware", "draw", "(LKE;)V", "onDetach", "()V", "F", "getBlurRadius-D9Ej5fM", "()F", "setBlurRadius-0680j_4", "(F)V", "getCaptureExpand-D9Ej5fM", "setCaptureExpand-0680j_4", "Landroid/graphics/RenderNode;", "renderNode", "Landroid/graphics/RenderNode;", "cachedHwBlurPx", "Landroid/graphics/Bitmap;", "cachedBitmap", "Landroid/graphics/Bitmap;", "Landroid/graphics/Canvas;", "cachedSwCanvas", "Landroid/graphics/Canvas;", "Ltu;", "cachedComposeCanvas", "Ltu;", "Lcom/adapty/ui/internal/utils/StackBlurWorker;", "blurWorker", "Lcom/adapty/ui/internal/utils/StackBlurWorker;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class BlurNode extends AbstractC11039g11 implements InterfaceC0499HW, InterfaceC0882NC {
    private float blurRadius;
    private StackBlurWorker blurWorker;
    private Bitmap cachedBitmap;
    private InterfaceC8202tu cachedComposeCanvas;
    private float cachedHwBlurPx;
    private Canvas cachedSwCanvas;
    private float captureExpand;
    private RenderNode renderNode;

    public /* synthetic */ BlurNode(float f, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2);
    }

    private final int captureExpandPx(InterfaceC0683KE interfaceC0683KE, float f) {
        return (int) Math.ceil(((C13697wJ0) interfaceC0683KE).mo1656f0(this.captureExpand) + f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004c, code lost:
    
        if (r5 != r3) goto L13;
     */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void drawBlurHardware(p000.InterfaceC0683KE r8, float r9) {
        /*
            r7 = this;
            r0 = r8
            wJ0 r0 = (p000.C13697wJ0) r0
            vu r1 = r0.f59631a
            long r1 = r1.mo3592b()
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r1 = (int) r1
            vu r2 = r0.f59631a
            long r3 = r2.mo3592b()
            HS r2 = r2.f59386b
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r3 = (int) r3
            if (r1 <= 0) goto La4
            if (r3 > 0) goto L2c
            goto La4
        L2c:
            int r8 = r7.captureExpandPx(r8, r9)
            int r4 = r8 * 2
            int r1 = r1 + r4
            int r3 = r3 + r4
            android.graphics.RenderNode r4 = r7.renderNode
            if (r4 != 0) goto L42
            android.graphics.RenderNode r4 = p000.AbstractC1932b8.m10565e()
            r7.renderNode = r4
            r5 = 2143289344(0x7fc00000, float:NaN)
            r7.cachedHwBlurPx = r5
        L42:
            int r5 = p000.AbstractC1932b8.m10561a(r4)
            if (r5 != r1) goto L4e
            int r5 = p000.AbstractC1932b8.m10582v(r4)
            if (r5 == r3) goto L51
        L4e:
            p000.BB1.m484u(r4, r1, r3)
        L51:
            float r1 = r7.cachedHwBlurPx
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 != 0) goto L58
            goto L64
        L58:
            r7.cachedHwBlurPx = r9
            p000.AbstractC6740i8.m30229d()
            android.graphics.RenderEffect r9 = p000.AbstractC6740i8.m30228c(r9, r9)
            p000.AbstractC6740i8.m30247v(r4, r9)
        L64:
            float r8 = (float) r8
            android.graphics.RecordingCanvas r9 = p000.BB1.m466c(r4)
            java.lang.String r1 = "node.beginRecording()"
            p000.AbstractC10379bz0.m10864p(r9, r1)
            p000.AbstractC1932b8.m10574n(r9, r8, r8)
            tu r1 = r2.m3155B()
            android.graphics.Canvas r3 = p000.AbstractC6476e8.f43842a
            d8 r3 = new d8
            r3.<init>()
            r3.f43164a = r9
            r2.m3169S(r3)
            r0.m35344a()
            r2.m3169S(r1)
            p000.BB1.m483t(r4)
            vu r9 = r0.f59631a
            HS r9 = r9.f59386b
            tu r9 = r9.m3155B()
            android.graphics.Canvas r9 = p000.AbstractC6476e8.m29000a(r9)
            r9.save()
            float r8 = -r8
            r9.translate(r8, r8)
            p000.BB1.m482s(r9, r4)
            r9.restore()
            return
        La4:
            r0.m35344a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.BlurNode.drawBlurHardware(KE, float):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        if (r4 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009e, code lost:
    
        if (r2 != null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void drawBlurSoftware(p000.InterfaceC0683KE r9, float r10) {
        /*
            r8 = this;
            r0 = r9
            wJ0 r0 = (p000.C13697wJ0) r0
            vu r1 = r0.f59631a
            long r1 = r1.mo3592b()
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r1 = (int) r1
            vu r2 = r0.f59631a
            long r3 = r2.mo3592b()
            HS r2 = r2.f59386b
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r3 = (int) r3
            if (r1 <= 0) goto Lc1
            if (r3 > 0) goto L2c
            goto Lc1
        L2c:
            int r9 = r8.captureExpandPx(r9, r10)
            int r4 = r9 * 2
            int r1 = r1 + r4
            int r3 = r3 + r4
            android.graphics.Bitmap r4 = r8.cachedBitmap
            r5 = 0
            if (r4 == 0) goto L50
            int r6 = r4.getWidth()
            if (r6 != r1) goto L4c
            int r6 = r4.getHeight()
            if (r6 != r3) goto L4c
            boolean r6 = r4.isRecycled()
            if (r6 != 0) goto L4c
            goto L4d
        L4c:
            r4 = r5
        L4d:
            if (r4 == 0) goto L50
            goto L6a
        L50:
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r1, r3, r4)
            r8.cachedBitmap = r4
            android.graphics.Canvas r6 = new android.graphics.Canvas
            r6.<init>(r4)
            r8.cachedSwCanvas = r6
            android.graphics.Canvas r7 = p000.AbstractC6476e8.f43842a
            d8 r7 = new d8
            r7.<init>()
            r7.f43164a = r6
            r8.cachedComposeCanvas = r7
        L6a:
            r6 = 0
            r4.eraseColor(r6)
            android.graphics.Canvas r6 = r8.cachedSwCanvas
            p000.AbstractC10379bz0.m10862n(r6)
            r6.setBitmap(r4)
            tu r6 = r8.cachedComposeCanvas
            p000.AbstractC10379bz0.m10862n(r6)
            tu r7 = r2.m3155B()
            r2.m3169S(r6)
            r6.mo28761n()
            float r9 = (float) r9
            r6.mo28753f(r9, r9)
            r0.m35344a()
            r6.mo28755h()
            r2.m3169S(r7)
            com.adapty.ui.internal.utils.StackBlurWorker r2 = r8.blurWorker
            if (r2 == 0) goto La1
            boolean r6 = r2.fits(r1, r3)
            if (r6 == 0) goto L9d
            goto L9e
        L9d:
            r2 = r5
        L9e:
            if (r2 == 0) goto La1
            goto La8
        La1:
            com.adapty.ui.internal.utils.StackBlurWorker r2 = new com.adapty.ui.internal.utils.StackBlurWorker
            r2.<init>(r1, r3)
            r8.blurWorker = r2
        La8:
            int r10 = (int) r10
            r1 = 1
            if (r10 >= r1) goto Lad
            r10 = r1
        Lad:
            r2.blur(r4, r10)
            vu r10 = r0.f59631a
            HS r10 = r10.f59386b
            tu r10 = r10.m3155B()
            android.graphics.Canvas r10 = p000.AbstractC6476e8.m29000a(r10)
            float r9 = -r9
            r10.drawBitmap(r4, r9, r9, r5)
            return
        Lc1:
            r0.m35344a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.BlurNode.drawBlurSoftware(KE, float):void");
    }

    @Override // p000.InterfaceC0499HW
    public void draw(InterfaceC0683KE interfaceC0683KE) {
        AbstractC10379bz0.m10865q(interfaceC0683KE, "<this>");
        float mo1656f0 = ((InterfaceC2015cR) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14551h)).mo1656f0(this.blurRadius);
        if (mo1656f0 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            ((C13697wJ0) interfaceC0683KE).m35344a();
        } else if (Build.VERSION.SDK_INT >= 31) {
            drawBlurHardware(interfaceC0683KE, mo1656f0);
        } else {
            drawBlurSoftware(interfaceC0683KE, mo1656f0);
        }
    }

    /* renamed from: getBlurRadius-D9Ej5fM, reason: not valid java name and from getter */
    public final float getBlurRadius() {
        return this.blurRadius;
    }

    /* renamed from: getCaptureExpand-D9Ej5fM, reason: not valid java name and from getter */
    public final float getCaptureExpand() {
        return this.captureExpand;
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onDensityChange() {
    }

    @Override // p000.AbstractC11039g11
    public void onDetach() {
        Bitmap bitmap = this.cachedBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.cachedBitmap = null;
        this.cachedSwCanvas = null;
        this.cachedComposeCanvas = null;
        this.blurWorker = null;
        this.renderNode = null;
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onLayoutDirectionChange() {
    }

    @Override // p000.InterfaceC0499HW
    public /* bridge */ /* synthetic */ void onMeasureResultChanged() {
    }

    /* renamed from: setBlurRadius-0680j_4, reason: not valid java name */
    public final void m36485setBlurRadius0680j_4(float f) {
        this.blurRadius = f;
    }

    /* renamed from: setCaptureExpand-0680j_4, reason: not valid java name */
    public final void m36486setCaptureExpand0680j_4(float f) {
        this.captureExpand = f;
    }

    private BlurNode(float f, float f2) {
        this.blurRadius = f;
        this.captureExpand = f2;
        this.cachedHwBlurPx = Float.NaN;
    }
}
