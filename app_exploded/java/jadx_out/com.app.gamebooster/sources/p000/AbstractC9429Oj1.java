package p000;

import android.graphics.RenderNode;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfo;
import android.telephony.CellInfoNr;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthTdscdma;
import android.view.SurfaceControl;

/* renamed from: Oj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract /* synthetic */ class AbstractC9429Oj1 {
    /* renamed from: C */
    public static /* bridge */ /* synthetic */ boolean m5323C(CellSignalStrength cellSignalStrength) {
        return cellSignalStrength instanceof CellSignalStrengthTdscdma;
    }

    /* renamed from: d */
    public static /* synthetic */ RenderNode m5328d() {
        return new RenderNode("RNLiquidGlassView");
    }

    /* renamed from: h */
    public static /* bridge */ /* synthetic */ CellIdentityNr m5332h(Object obj) {
        return (CellIdentityNr) obj;
    }

    /* renamed from: i */
    public static /* bridge */ /* synthetic */ CellInfoNr m5333i(CellInfo cellInfo) {
        return (CellInfoNr) cellInfo;
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ CellSignalStrengthTdscdma m5336l(CellSignalStrength cellSignalStrength) {
        return (CellSignalStrengthTdscdma) cellSignalStrength;
    }

    /* renamed from: m */
    public static /* synthetic */ SurfaceControl.Transaction m5337m() {
        return new SurfaceControl.Transaction();
    }

    /* renamed from: v */
    public static /* bridge */ /* synthetic */ boolean m5346v(CellInfo cellInfo) {
        return cellInfo instanceof CellInfoNr;
    }

    /* renamed from: w */
    public static /* bridge */ /* synthetic */ boolean m5347w(CellSignalStrength cellSignalStrength) {
        return cellSignalStrength instanceof CellSignalStrengthNr;
    }

    /* renamed from: x */
    public static /* bridge */ /* synthetic */ boolean m5348x(Object obj) {
        return obj instanceof CellIdentityNr;
    }
}
