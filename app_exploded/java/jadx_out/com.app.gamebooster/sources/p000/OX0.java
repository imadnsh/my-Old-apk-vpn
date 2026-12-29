package p000;

import android.graphics.RenderNode;
import android.media.MediaCodecInfo;
import android.telephony.CellInfo;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthNr;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract /* synthetic */ class OX0 {
    /* renamed from: i */
    public static /* synthetic */ RenderNode m5241i() {
        return new RenderNode("OffscreenLayer.main");
    }

    /* renamed from: j */
    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint m5242j(int i, int i2, int i3) {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, i3);
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ CellInfoTdscdma m5244l(CellInfo cellInfo) {
        return (CellInfoTdscdma) cellInfo;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ CellSignalStrengthNr m5245m(CellSignalStrength cellSignalStrength) {
        return (CellSignalStrengthNr) cellSignalStrength;
    }

    /* renamed from: r */
    public static /* bridge */ /* synthetic */ boolean m5250r(CellInfo cellInfo) {
        return cellInfo instanceof CellInfoTdscdma;
    }

    /* renamed from: u */
    public static /* synthetic */ RenderNode m5253u() {
        return new RenderNode("OffscreenLayer.shadow");
    }
}
