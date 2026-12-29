package com.adapty.p007ui.internal.utils;

import android.graphics.Bitmap;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/StackBlurWorker;", "", "", "maxW", "maxH", "<init>", "(II)V", "w", "h", "", "fits", "(II)Z", "Landroid/graphics/Bitmap;", "bitmap", "radius", "LTi2;", "blur", "(Landroid/graphics/Bitmap;I)V", "I", "maxWh", "", "pixels", "[I", AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, "g", FutureC5932b.f41786b, "a", "vmin", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class StackBlurWorker {
    private int[] a;
    private int[] b;
    private int[] g;
    private int maxH;
    private int maxW;
    private final int maxWh;
    private int[] pixels;
    private int[] r;
    private int[] vmin;

    public StackBlurWorker(int i, int i2) {
        this.maxW = i;
        this.maxH = i2;
        int i3 = i * i2;
        this.maxWh = i3;
        this.pixels = new int[i3];
        this.r = new int[i3];
        this.g = new int[i3];
        this.b = new int[i3];
        this.a = new int[i3];
        this.vmin = new int[Math.max(i, i2)];
    }

    public final void blur(Bitmap bitmap, int radius) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int[][] iArr;
        char c;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26 = radius;
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        boolean z = true;
        if (i26 < 1) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i27 = 0;
        bitmap.getPixels(this.pixels, 0, width, 0, 0, width, height);
        int i28 = width - 1;
        int i29 = height - 1;
        int i30 = width * height;
        for (int i31 = 0; i31 < i30; i31++) {
            int[] iArr2 = this.pixels;
            int i32 = iArr2[i31];
            int i33 = (i32 >>> 24) & 255;
            if (i33 == 0) {
                iArr2[i31] = 0;
            } else if (i33 < 255) {
                iArr2[i31] = (i33 << 24) | (((((i32 >> 16) & 255) * i33) / 255) << 16) | (((((i32 >> 8) & 255) * i33) / 255) << 8) | (((i32 & 255) * i33) / 255);
            }
        }
        int i34 = i26 + i26;
        int i35 = i34 + 1;
        char c2 = 2;
        int i36 = (i34 + 2) >> 1;
        int i37 = i36 * i36;
        int i38 = i37 * 256;
        int[] iArr3 = new int[i38];
        for (int i39 = 0; i39 < i38; i39++) {
            iArr3[i39] = i39 / i37;
        }
        int[][] iArr4 = new int[i35][];
        for (int i40 = 0; i40 < i35; i40++) {
            iArr4[i40] = new int[4];
        }
        int i41 = i26 + 1;
        int i42 = 0;
        int i43 = 0;
        int i44 = 0;
        while (i42 < height) {
            boolean z2 = z;
            int i45 = -i26;
            if (i45 <= i26) {
                i14 = i27;
                i15 = i14;
                i16 = i15;
                i17 = i16;
                i18 = i17;
                i19 = i18;
                i20 = i19;
                i21 = i20;
                i22 = i21;
                i23 = i22;
                i24 = i23;
                i25 = i24;
                c = c2;
                while (true) {
                    int i46 = this.pixels[Math.min(i28, Math.max(i45, i27)) + i43];
                    int[] iArr5 = iArr4[i45 + i26];
                    i13 = i27;
                    iArr = iArr4;
                    iArr5[i13] = (i46 >> 16) & 255;
                    iArr5[z2 ? 1 : 0] = (i46 >> 8) & 255;
                    iArr5[c] = i46 & 255;
                    iArr5[3] = (i46 >>> 24) & 255;
                    int abs = i41 - Math.abs(i45);
                    int i47 = iArr5[i13];
                    i14 = (i47 * abs) + i14;
                    int i48 = iArr5[z2 ? 1 : 0];
                    i15 = (i48 * abs) + i15;
                    int i49 = iArr5[c];
                    i16 = (i49 * abs) + i16;
                    int i50 = iArr5[3];
                    i17 = (abs * i50) + i17;
                    if (i45 > 0) {
                        i22 += i47;
                        i23 += i48;
                        i24 += i49;
                        i25 += i50;
                    } else {
                        i18 += i47;
                        i19 += i48;
                        i20 += i49;
                        i21 += i50;
                    }
                    if (i45 == i26) {
                        break;
                    }
                    i45++;
                    i27 = i13;
                    iArr4 = iArr;
                }
            } else {
                i13 = i27;
                iArr = iArr4;
                c = c2;
                i14 = i13;
                i15 = i14;
                i16 = i15;
                i17 = i16;
                i18 = i17;
                i19 = i18;
                i20 = i19;
                i21 = i20;
                i22 = i21;
                i23 = i22;
                i24 = i23;
                i25 = i24;
            }
            int i51 = i26;
            int i52 = i13;
            while (i52 < width) {
                this.r[i43] = iArr3[i14];
                this.g[i43] = iArr3[i15];
                this.b[i43] = iArr3[i16];
                this.a[i43] = iArr3[i17];
                int i53 = i14 - i18;
                int i54 = i15 - i19;
                int i55 = i16 - i20;
                int i56 = i17 - i21;
                int[] iArr6 = iArr[((i51 - i26) + i35) % i35];
                int i57 = i18 - iArr6[i13];
                int i58 = i19 - iArr6[z2 ? 1 : 0];
                int i59 = i20 - iArr6[c];
                int i60 = i21 - iArr6[3];
                if (i42 == 0) {
                    this.vmin[i52] = Math.min(i52 + i26 + 1, i28);
                }
                int i61 = this.pixels[i44 + this.vmin[i52]];
                int i62 = i52;
                int i63 = (i61 >> 16) & 255;
                iArr6[i13] = i63;
                int i64 = i28;
                int i65 = (i61 >> 8) & 255;
                iArr6[z2 ? 1 : 0] = i65;
                int i66 = i61 & 255;
                iArr6[c] = i66;
                int i67 = (i61 >>> 24) & 255;
                iArr6[3] = i67;
                int i68 = i22 + i63;
                int i69 = i23 + i65;
                int i70 = i24 + i66;
                int i71 = i25 + i67;
                i14 = i53 + i68;
                i15 = i54 + i69;
                i16 = i55 + i70;
                i17 = i56 + i71;
                i51 = (i51 + 1) % i35;
                int[] iArr7 = iArr[i51 % i35];
                int i72 = iArr7[i13];
                i18 = i57 + i72;
                int i73 = iArr7[z2 ? 1 : 0];
                i19 = i58 + i73;
                int i74 = iArr7[c];
                i20 = i59 + i74;
                int i75 = iArr7[3];
                i21 = i60 + i75;
                i22 = i68 - i72;
                i23 = i69 - i73;
                i24 = i70 - i74;
                i25 = i71 - i75;
                i43++;
                i52 = i62 + 1;
                i28 = i64;
            }
            i44 += width;
            i42++;
            z = z2 ? 1 : 0;
            c2 = c;
            i27 = i13;
            iArr4 = iArr;
        }
        boolean z3 = z;
        int i76 = i27;
        int[][] iArr8 = iArr4;
        char c3 = c2;
        int i77 = i76;
        while (i77 < width) {
            int i78 = -i26;
            int i79 = i78 * width;
            int i80 = i77;
            if (i78 <= i26) {
                int i81 = i76;
                i = i81;
                i2 = i;
                i3 = i2;
                i4 = i3;
                i5 = i4;
                i6 = i5;
                i7 = i6;
                i8 = i7;
                i9 = i8;
                i10 = i9;
                i11 = i10;
                i12 = i11;
                while (true) {
                    int max = Math.max(i81, i79) + i80;
                    int[] iArr9 = iArr8[i78 + i26];
                    iArr9[i81] = this.r[max];
                    iArr9[z3 ? 1 : 0] = this.g[max];
                    iArr9[c3] = this.b[max];
                    iArr9[3] = this.a[max];
                    int abs2 = i41 - Math.abs(i78);
                    i += this.r[max] * abs2;
                    i2 += this.g[max] * abs2;
                    i3 += this.b[max] * abs2;
                    i4 += this.a[max] * abs2;
                    if (i78 > 0) {
                        i9 += iArr9[0];
                        i10 += iArr9[z3 ? 1 : 0];
                        i11 += iArr9[c3];
                        i12 += iArr9[3];
                    } else {
                        i5 += iArr9[0];
                        i6 += iArr9[z3 ? 1 : 0];
                        i7 += iArr9[c3];
                        i8 += iArr9[3];
                    }
                    if (i78 < i29) {
                        i79 += width;
                    }
                    if (i78 == i26) {
                        break;
                    }
                    i78++;
                    i81 = 0;
                }
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i8 = 0;
                i9 = 0;
                i10 = 0;
                i11 = 0;
                i12 = 0;
            }
            int i82 = i26;
            int i83 = i80;
            for (int i84 = 0; i84 < height; i84++) {
                this.pixels[i83] = (iArr3[i4] << 24) | (iArr3[i] << 16) | (iArr3[i2] << 8) | iArr3[i3];
                int i85 = i - i5;
                int i86 = i2 - i6;
                int i87 = i3 - i7;
                int i88 = i4 - i8;
                int[] iArr10 = iArr8[((i82 - radius) + i35) % i35];
                int i89 = i5 - iArr10[0];
                int i90 = i6 - iArr10[z3 ? 1 : 0];
                int i91 = i7 - iArr10[c3];
                int i92 = i8 - iArr10[3];
                if (i80 == 0) {
                    this.vmin[i84] = Math.min(i84 + i41, i29) * width;
                }
                int i93 = i80 + this.vmin[i84];
                int i94 = this.r[i93];
                iArr10[0] = i94;
                int i95 = this.g[i93];
                iArr10[z3 ? 1 : 0] = i95;
                int i96 = this.b[i93];
                iArr10[c3] = i96;
                int i97 = this.a[i93];
                iArr10[3] = i97;
                int i98 = i9 + i94;
                int i99 = i10 + i95;
                int i100 = i11 + i96;
                int i101 = i12 + i97;
                i = i85 + i98;
                i2 = i86 + i99;
                i3 = i87 + i100;
                i4 = i88 + i101;
                i82 = (i82 + 1) % i35;
                int[] iArr11 = iArr8[i82];
                int i102 = iArr11[0];
                i5 = i89 + i102;
                int i103 = iArr11[z3 ? 1 : 0];
                i6 = i90 + i103;
                int i104 = iArr11[c3];
                i7 = i91 + i104;
                int i105 = iArr11[3];
                i8 = i92 + i105;
                i9 = i98 - i102;
                i10 = i99 - i103;
                i11 = i100 - i104;
                i12 = i101 - i105;
                i83 += width;
            }
            i77 = i80 + 1;
            i26 = radius;
            i76 = 0;
        }
        for (int i106 = 0; i106 < i30; i106++) {
            int[] iArr12 = this.pixels;
            int i107 = iArr12[i106];
            int i108 = (i107 >>> 24) & 255;
            if (i108 == 0) {
                iArr12[i106] = 0;
            } else if (i108 < 255) {
                this.pixels[i106] = (Math.min(255, (((i107 >> 16) & 255) * 255) / i108) << 16) | (i108 << 24) | (Math.min(255, (((i107 >> 8) & 255) * 255) / i108) << 8) | Math.min(255, ((i107 & 255) * 255) / i108);
            }
        }
        bitmap.setPixels(this.pixels, 0, width, 0, 0, width, height);
    }

    public final boolean fits(int w, int h) {
        return w <= this.maxW && h <= this.maxH && w * h <= this.maxWh;
    }
}
