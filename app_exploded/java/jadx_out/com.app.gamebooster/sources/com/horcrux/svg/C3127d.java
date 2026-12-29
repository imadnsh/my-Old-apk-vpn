package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.regex.Pattern;
import p000.K70;

/* renamed from: com.horcrux.svg.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3127d extends K70 {

    /* renamed from: e */
    public static final Pattern f27508e = Pattern.compile("[0-9.-]+");

    /* renamed from: c */
    public ReadableArray f27509c;

    /* renamed from: d */
    public float f27510d;

    @Override // p000.K70
    /* renamed from: i */
    public final Bitmap mo3976i(HashMap hashMap, Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setFlags(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        paint.setStyle(Paint.Style.FILL);
        float f = this.f27510d;
        ReadableArray readableArray = this.f27509c;
        if (readableArray.getInt(0) == 0) {
            if (readableArray.size() == 2) {
                paint.setColor((Math.round((r2 >>> 24) * f) << 24) | ((readableArray.getType(1) == ReadableType.Map ? ColorPropConverter.getColor(readableArray.getMap(1), getContext()).intValue() : readableArray.getInt(1)) & 16777215));
            } else {
                paint.setARGB((int) (readableArray.size() > 4 ? readableArray.getDouble(4) * f * 255.0d : f * 255.0f), (int) (readableArray.getDouble(1) * 255.0d), (int) (readableArray.getDouble(2) * 255.0d), (int) (readableArray.getDouble(3) * 255.0d));
            }
        }
        canvas.drawPaint(paint);
        return createBitmap;
    }

    /* renamed from: l */
    public final void m16833l(ReadableMap readableMap) {
        if (readableMap == null) {
            this.f27509c = null;
            invalidate();
            return;
        }
        int i = readableMap.getInt("type");
        if (i == 0) {
            ReadableType type = readableMap.getType(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
            if (type.equals(ReadableType.Number)) {
                this.f27509c = JavaOnlyArray.m16149of(0, Integer.valueOf(readableMap.getInt(HandleInvocationsFromAdViewer.KEY_PAYLOAD)));
            } else if (type.equals(ReadableType.Map)) {
                this.f27509c = JavaOnlyArray.m16149of(0, readableMap.getMap(HandleInvocationsFromAdViewer.KEY_PAYLOAD));
            }
        } else if (i == 1) {
            this.f27509c = JavaOnlyArray.m16149of(1, readableMap.getString("brushRef"));
        } else {
            this.f27509c = JavaOnlyArray.m16149of(Integer.valueOf(i));
        }
        invalidate();
    }
}
