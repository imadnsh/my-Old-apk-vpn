package p000;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.ironsource.C5126m4;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.unity3d.services.UnityAdsConstants;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: kx1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11842kx1 extends AbstractC0000A {

    /* renamed from: c */
    public final /* synthetic */ int f51279c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11842kx1(BaseViewManager baseViewManager, int i) {
        super(baseViewManager);
        this.f51279c = i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F0 */
    private final void m32101F0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1567958285:
                if (str.equals("vbHeight")) {
                    c = 0;
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c = 1;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 2;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 3;
                    break;
                }
                break;
            case -1008621499:
                if (str.equals("orient")) {
                    c = 4;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 5;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 6;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 7;
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = '\b';
                    break;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    c = '\t';
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = '\n';
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = 11;
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = '\f';
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = '\r';
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = 14;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 15;
                    break;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    c = 16;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 17;
                    break;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    c = 18;
                    break;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    c = 19;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 20;
                    break;
                }
                break;
            case 3496485:
                if (str.equals("refX")) {
                    c = 21;
                    break;
                }
                break;
            case 3496486:
                if (str.equals("refY")) {
                    c = 22;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 23;
                    break;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    c = 24;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 25;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 26;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 27;
                    break;
                }
                break;
            case 218785621:
                if (str.equals("markerUnits")) {
                    c = 28;
                    break;
                }
                break;
            case 220478892:
                if (str.equals("markerWidth")) {
                    c = 29;
                    break;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    c = 30;
                    break;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    c = 31;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = ' ';
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = '!';
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = '\"';
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = '#';
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = '$';
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = '%';
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = '&';
                    break;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    c = '\'';
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = '(';
                    break;
                }
                break;
            case 2106883585:
                if (str.equals("markerHeight")) {
                    c = ')';
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                InterfaceC14288zx1 interfaceC14288zx1 = (InterfaceC14288zx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC14288zx1.setVbHeight(view, f);
                break;
            case 1:
                ((InterfaceC14288zx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 3:
                ((InterfaceC14288zx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((InterfaceC14288zx1) baseViewManager).setOrient(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((InterfaceC14288zx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 6:
                ((InterfaceC14288zx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((InterfaceC14288zx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case '\b':
                ((InterfaceC14288zx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case '\t':
                ((InterfaceC14288zx1) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case '\n':
                ((InterfaceC14288zx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 11:
                ((InterfaceC14288zx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\f':
                ((InterfaceC14288zx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case '\r':
                ((InterfaceC14288zx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 14:
                InterfaceC14288zx1 interfaceC14288zx12 = (InterfaceC14288zx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC14288zx12.setStrokeDashoffset(view, f);
                break;
            case 15:
                ((InterfaceC14288zx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 16:
                ((InterfaceC14288zx1) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 17:
                ((InterfaceC14288zx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 18:
                InterfaceC14288zx1 interfaceC14288zx13 = (InterfaceC14288zx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC14288zx13.setMinX(view, f);
                break;
            case 19:
                InterfaceC14288zx1 interfaceC14288zx14 = (InterfaceC14288zx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC14288zx14.setMinY(view, f);
                break;
            case 20:
                ((InterfaceC14288zx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 21:
                ((InterfaceC14288zx1) baseViewManager).setRefX(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((InterfaceC14288zx1) baseViewManager).setRefY(view, new DynamicFromObject(obj));
                break;
            case 23:
                InterfaceC14288zx1 interfaceC14288zx15 = (InterfaceC14288zx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC14288zx15.setStrokeMiterlimit(view, f);
                break;
            case 24:
                ((InterfaceC14288zx1) baseViewManager).setAlign(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((InterfaceC14288zx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 26:
                ((InterfaceC14288zx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 27:
                ((InterfaceC14288zx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 28:
                ((InterfaceC14288zx1) baseViewManager).setMarkerUnits(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((InterfaceC14288zx1) baseViewManager).setMarkerWidth(view, new DynamicFromObject(obj));
                break;
            case 30:
                InterfaceC14288zx1 interfaceC14288zx16 = (InterfaceC14288zx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC14288zx16.setVbWidth(view, f);
                break;
            case 31:
                ((InterfaceC14288zx1) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case ' ':
                ((InterfaceC14288zx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case '!':
                ((InterfaceC14288zx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case '\"':
                ((InterfaceC14288zx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '#':
                ((InterfaceC14288zx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '$':
                ((InterfaceC14288zx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case '%':
                ((InterfaceC14288zx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '&':
                ((InterfaceC14288zx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\'':
                ((InterfaceC14288zx1) baseViewManager).setMeetOrSlice(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                ((InterfaceC14288zx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                ((InterfaceC14288zx1) baseViewManager).setMarkerHeight(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G0 */
    private final void m32102G0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    c = 0;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 1;
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c = 2;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 3;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 4;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 5;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 6;
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = 7;
                    break;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    c = '\b';
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = '\t';
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = '\n';
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = 11;
                    break;
                }
                break;
            case -61221917:
                if (str.equals("maskUnits")) {
                    c = '\f';
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = '\r';
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = 14;
                    break;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    c = 15;
                    break;
                }
                break;
            case TPAT_ERROR_VALUE:
                if (str.equals("y")) {
                    c = 16;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 17;
                    break;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    c = 18;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 19;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 20;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 21;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 22;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 23;
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    c = 24;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 25;
                    break;
                }
                break;
            case 275100742:
                if (str.equals("maskType")) {
                    c = 26;
                    break;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    c = 27;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = 28;
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = 29;
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = 30;
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = 31;
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = ' ';
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = '!';
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = '\"';
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = '#';
                    break;
                }
                break;
            case 2037673858:
                if (str.equals("maskContentUnits")) {
                    c = '$';
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC8755Bx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((InterfaceC8755Bx1) baseViewManager).setHeight(view, new DynamicFromObject(obj));
                break;
            case 3:
                ((InterfaceC8755Bx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((InterfaceC8755Bx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 5:
                ((InterfaceC8755Bx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC8755Bx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((InterfaceC8755Bx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case '\b':
                ((InterfaceC8755Bx1) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case '\t':
                ((InterfaceC8755Bx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case '\n':
                ((InterfaceC8755Bx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                ((InterfaceC8755Bx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case '\f':
                ((InterfaceC8755Bx1) baseViewManager).setMaskUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '\r':
                ((InterfaceC8755Bx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 14:
                InterfaceC8755Bx1 interfaceC8755Bx1 = (InterfaceC8755Bx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8755Bx1.setStrokeDashoffset(view, f);
                break;
            case 15:
                ((InterfaceC8755Bx1) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 16:
                ((InterfaceC8755Bx1) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 17:
                ((InterfaceC8755Bx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((InterfaceC8755Bx1) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((InterfaceC8755Bx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 20:
                ((InterfaceC8755Bx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 21:
                InterfaceC8755Bx1 interfaceC8755Bx12 = (InterfaceC8755Bx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8755Bx12.setStrokeMiterlimit(view, f);
                break;
            case 22:
                ((InterfaceC8755Bx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 23:
                ((InterfaceC8755Bx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 24:
                ((InterfaceC8755Bx1) baseViewManager).setWidth(view, new DynamicFromObject(obj));
                break;
            case 25:
                ((InterfaceC8755Bx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 26:
                ((InterfaceC8755Bx1) baseViewManager).setMaskType(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 27:
                ((InterfaceC8755Bx1) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 28:
                ((InterfaceC8755Bx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 29:
                ((InterfaceC8755Bx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 30:
                ((InterfaceC8755Bx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 31:
                ((InterfaceC8755Bx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case ' ':
                ((InterfaceC8755Bx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case '!':
                ((InterfaceC8755Bx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '\"':
                ((InterfaceC8755Bx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '#':
                ((InterfaceC8755Bx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            case '$':
                ((InterfaceC8755Bx1) baseViewManager).setMaskContentUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H0 */
    private final void m32103H0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    c = 0;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 1;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 2;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 3;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 4;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 5;
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = 6;
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = 7;
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = '\b';
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = '\t';
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = '\n';
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = 11;
                    break;
                }
                break;
            case 100:
                if (str.equals("d")) {
                    c = '\f';
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = '\r';
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 14;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 15;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 16;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 17;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 18;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 19;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = 20;
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = 21;
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = 22;
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = 23;
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = 24;
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = 25;
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = 26;
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = 27;
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC8809Cx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((InterfaceC8809Cx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 3:
                ((InterfaceC8809Cx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 4:
                ((InterfaceC8809Cx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((InterfaceC8809Cx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC8809Cx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((InterfaceC8809Cx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case '\b':
                ((InterfaceC8809Cx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\t':
                ((InterfaceC8809Cx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case '\n':
                ((InterfaceC8809Cx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                InterfaceC8809Cx1 interfaceC8809Cx1 = (InterfaceC8809Cx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8809Cx1.setStrokeDashoffset(view, f);
                break;
            case '\f':
                ((InterfaceC8809Cx1) baseViewManager).setD(view, obj != null ? (String) obj : null);
                break;
            case '\r':
                ((InterfaceC8809Cx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((InterfaceC8809Cx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((InterfaceC8809Cx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 16:
                InterfaceC8809Cx1 interfaceC8809Cx12 = (InterfaceC8809Cx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8809Cx12.setStrokeMiterlimit(view, f);
                break;
            case 17:
                ((InterfaceC8809Cx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 18:
                ((InterfaceC8809Cx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 19:
                ((InterfaceC8809Cx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 20:
                ((InterfaceC8809Cx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((InterfaceC8809Cx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((InterfaceC8809Cx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 23:
                ((InterfaceC8809Cx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 24:
                ((InterfaceC8809Cx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((InterfaceC8809Cx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 26:
                ((InterfaceC8809Cx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 27:
                ((InterfaceC8809Cx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I0 */
    private final void m32104I0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1567958285:
                if (str.equals("vbHeight")) {
                    c = 0;
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c = 1;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 2;
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c = 3;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 4;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 5;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 6;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 7;
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = '\b';
                    break;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    c = '\t';
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = '\n';
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = 11;
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = '\f';
                    break;
                }
                break;
            case -207800897:
                if (str.equals("patternUnits")) {
                    c = '\r';
                    break;
                }
                break;
            case -128680410:
                if (str.equals("patternContentUnits")) {
                    c = 14;
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = 15;
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = 16;
                    break;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    c = 17;
                    break;
                }
                break;
            case TPAT_ERROR_VALUE:
                if (str.equals("y")) {
                    c = 18;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 19;
                    break;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    c = 20;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 21;
                    break;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    c = 22;
                    break;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    c = 23;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 24;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 25;
                    break;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    c = 26;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 27;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 28;
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    c = 29;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 30;
                    break;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    c = 31;
                    break;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    c = ' ';
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = '!';
                    break;
                }
                break;
            case 746561980:
                if (str.equals("patternTransform")) {
                    c = '\"';
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = '#';
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = '$';
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = '%';
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = '&';
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = '\'';
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = '(';
                    break;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    c = ')';
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = '*';
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                InterfaceC8863Dx1 interfaceC8863Dx1 = (InterfaceC8863Dx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8863Dx1.setVbHeight(view, f);
                break;
            case 1:
                ((InterfaceC8863Dx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 3:
                ((InterfaceC8863Dx1) baseViewManager).setHeight(view, new DynamicFromObject(obj));
                break;
            case 4:
                ((InterfaceC8863Dx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 5:
                ((InterfaceC8863Dx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 6:
                ((InterfaceC8863Dx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((InterfaceC8863Dx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case '\b':
                ((InterfaceC8863Dx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case '\t':
                ((InterfaceC8863Dx1) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case '\n':
                ((InterfaceC8863Dx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 11:
                ((InterfaceC8863Dx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\f':
                ((InterfaceC8863Dx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case '\r':
                ((InterfaceC8863Dx1) baseViewManager).setPatternUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 14:
                ((InterfaceC8863Dx1) baseViewManager).setPatternContentUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 15:
                ((InterfaceC8863Dx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 16:
                InterfaceC8863Dx1 interfaceC8863Dx12 = (InterfaceC8863Dx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8863Dx12.setStrokeDashoffset(view, f);
                break;
            case 17:
                ((InterfaceC8863Dx1) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((InterfaceC8863Dx1) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((InterfaceC8863Dx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 20:
                ((InterfaceC8863Dx1) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((InterfaceC8863Dx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 22:
                InterfaceC8863Dx1 interfaceC8863Dx13 = (InterfaceC8863Dx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8863Dx13.setMinX(view, f);
                break;
            case 23:
                InterfaceC8863Dx1 interfaceC8863Dx14 = (InterfaceC8863Dx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8863Dx14.setMinY(view, f);
                break;
            case 24:
                ((InterfaceC8863Dx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 25:
                InterfaceC8863Dx1 interfaceC8863Dx15 = (InterfaceC8863Dx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8863Dx15.setStrokeMiterlimit(view, f);
                break;
            case 26:
                ((InterfaceC8863Dx1) baseViewManager).setAlign(view, obj != null ? (String) obj : null);
                break;
            case 27:
                ((InterfaceC8863Dx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 28:
                ((InterfaceC8863Dx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 29:
                ((InterfaceC8863Dx1) baseViewManager).setWidth(view, new DynamicFromObject(obj));
                break;
            case 30:
                ((InterfaceC8863Dx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 31:
                InterfaceC8863Dx1 interfaceC8863Dx16 = (InterfaceC8863Dx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8863Dx16.setVbWidth(view, f);
                break;
            case ' ':
                ((InterfaceC8863Dx1) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case '!':
                ((InterfaceC8863Dx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case '\"':
                ((InterfaceC8863Dx1) baseViewManager).setPatternTransform(view, (ReadableArray) obj);
                break;
            case '#':
                ((InterfaceC8863Dx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case '$':
                ((InterfaceC8863Dx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '%':
                ((InterfaceC8863Dx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '&':
                ((InterfaceC8863Dx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case '\'':
                ((InterfaceC8863Dx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                ((InterfaceC8863Dx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                ((InterfaceC8863Dx1) baseViewManager).setMeetOrSlice(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '*':
                ((InterfaceC8863Dx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J0 */
    private final void m32105J0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1932235233:
                if (str.equals("gradientUnits")) {
                    c = 0;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 1;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 2;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 3;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 4;
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = 5;
                    break;
                }
                break;
            case 3189:
                if (str.equals("cx")) {
                    c = 6;
                    break;
                }
                break;
            case 3190:
                if (str.equals("cy")) {
                    c = 7;
                    break;
                }
                break;
            case 3282:
                if (str.equals("fx")) {
                    c = '\b';
                    break;
                }
                break;
            case 3283:
                if (str.equals("fy")) {
                    c = '\t';
                    break;
                }
                break;
            case 3654:
                if (str.equals("rx")) {
                    c = '\n';
                    break;
                }
                break;
            case 3655:
                if (str.equals("ry")) {
                    c = 11;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = '\f';
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = '\r';
                    break;
                }
                break;
            case 89650992:
                if (str.equals("gradient")) {
                    c = 14;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 15;
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = 16;
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = 17;
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = 18;
                    break;
                }
                break;
            case 1822665244:
                if (str.equals("gradientTransform")) {
                    c = 19;
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = 20;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                ((InterfaceC8917Ex1) baseViewManager).setGradientUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case 2:
                ((InterfaceC8917Ex1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 3:
                ((InterfaceC8917Ex1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((InterfaceC8917Ex1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((InterfaceC8917Ex1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC8917Ex1) baseViewManager).setCx(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((InterfaceC8917Ex1) baseViewManager).setCy(view, new DynamicFromObject(obj));
                break;
            case '\b':
                ((InterfaceC8917Ex1) baseViewManager).setFx(view, new DynamicFromObject(obj));
                break;
            case '\t':
                ((InterfaceC8917Ex1) baseViewManager).setFy(view, new DynamicFromObject(obj));
                break;
            case '\n':
                ((InterfaceC8917Ex1) baseViewManager).setRx(view, new DynamicFromObject(obj));
                break;
            case 11:
                ((InterfaceC8917Ex1) baseViewManager).setRy(view, new DynamicFromObject(obj));
                break;
            case '\f':
                ((InterfaceC8917Ex1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case '\r':
                ((InterfaceC8917Ex1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 14:
                ((InterfaceC8917Ex1) baseViewManager).setGradient(view, (ReadableArray) obj);
                break;
            case 15:
                ((InterfaceC8917Ex1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 16:
                ((InterfaceC8917Ex1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((InterfaceC8917Ex1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 18:
                ((InterfaceC8917Ex1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((InterfaceC8917Ex1) baseViewManager).setGradientTransform(view, (ReadableArray) obj);
                break;
            case 20:
                ((InterfaceC8917Ex1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K0 */
    private final void m32106K0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    c = 0;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 1;
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c = 2;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 3;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 4;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 5;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 6;
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = 7;
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = '\b';
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = '\t';
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = '\n';
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = 11;
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = '\f';
                    break;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    c = '\r';
                    break;
                }
                break;
            case TPAT_ERROR_VALUE:
                if (str.equals("y")) {
                    c = 14;
                    break;
                }
                break;
            case 3654:
                if (str.equals("rx")) {
                    c = 15;
                    break;
                }
                break;
            case 3655:
                if (str.equals("ry")) {
                    c = 16;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 17;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 18;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 19;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 20;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 21;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 22;
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    c = 23;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 24;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = 25;
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = 26;
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = 27;
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = 28;
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = 29;
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = 30;
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = 31;
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = ' ';
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC8971Fx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((InterfaceC8971Fx1) baseViewManager).setHeight(view, new DynamicFromObject(obj));
                break;
            case 3:
                ((InterfaceC8971Fx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((InterfaceC8971Fx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 5:
                ((InterfaceC8971Fx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC8971Fx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((InterfaceC8971Fx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case '\b':
                ((InterfaceC8971Fx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case '\t':
                ((InterfaceC8971Fx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\n':
                ((InterfaceC8971Fx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((InterfaceC8971Fx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\f':
                InterfaceC8971Fx1 interfaceC8971Fx1 = (InterfaceC8971Fx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8971Fx1.setStrokeDashoffset(view, f);
                break;
            case '\r':
                ((InterfaceC8971Fx1) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((InterfaceC8971Fx1) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((InterfaceC8971Fx1) baseViewManager).setRx(view, new DynamicFromObject(obj));
                break;
            case 16:
                ((InterfaceC8971Fx1) baseViewManager).setRy(view, new DynamicFromObject(obj));
                break;
            case 17:
                ((InterfaceC8971Fx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((InterfaceC8971Fx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((InterfaceC8971Fx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 20:
                InterfaceC8971Fx1 interfaceC8971Fx12 = (InterfaceC8971Fx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC8971Fx12.setStrokeMiterlimit(view, f);
                break;
            case 21:
                ((InterfaceC8971Fx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 22:
                ((InterfaceC8971Fx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 23:
                ((InterfaceC8971Fx1) baseViewManager).setWidth(view, new DynamicFromObject(obj));
                break;
            case 24:
                ((InterfaceC8971Fx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((InterfaceC8971Fx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 26:
                ((InterfaceC8971Fx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 27:
                ((InterfaceC8971Fx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((InterfaceC8971Fx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 29:
                ((InterfaceC8971Fx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 30:
                ((InterfaceC8971Fx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 31:
                ((InterfaceC8971Fx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case ' ':
                ((InterfaceC8971Fx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L0 */
    private final void m32107L0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2064426617:
                if (str.equals("bbHeight")) {
                    c = 0;
                    break;
                }
                break;
            case -1989576717:
                if (str.equals("borderRightColor")) {
                    c = 1;
                    break;
                }
                break;
            case -1697814026:
                if (str.equals("backfaceVisibility")) {
                    c = 2;
                    break;
                }
                break;
            case -1567958285:
                if (str.equals("vbHeight")) {
                    c = 3;
                    break;
                }
                break;
            case -1470826662:
                if (str.equals("borderTopColor")) {
                    c = 4;
                    break;
                }
                break;
            case -1308858324:
                if (str.equals("borderBottomColor")) {
                    c = 5;
                    break;
                }
                break;
            case -1228066334:
                if (str.equals(Snapshot.BORDER_TOP_LEFT_RADIUS)) {
                    c = 6;
                    break;
                }
                break;
            case -1141400650:
                if (str.equals("accessible")) {
                    c = 7;
                    break;
                }
                break;
            case -1122140597:
                if (str.equals("borderTopStartRadius")) {
                    c = '\b';
                    break;
                }
                break;
            case -867333731:
                if (str.equals("borderBottomStartRadius")) {
                    c = '\t';
                    break;
                }
                break;
            case -679581037:
                if (str.equals("hasTVPreferredFocus")) {
                    c = '\n';
                    break;
                }
                break;
            case -631506969:
                if (str.equals("nextFocusDown")) {
                    c = 11;
                    break;
                }
                break;
            case -631278772:
                if (str.equals("nextFocusLeft")) {
                    c = '\f';
                    break;
                }
                break;
            case -483490364:
                if (str.equals("borderTopEndRadius")) {
                    c = '\r';
                    break;
                }
                break;
            case -329721498:
                if (str.equals("bbWidth")) {
                    c = 14;
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = 15;
                    break;
                }
                break;
            case -252105751:
                if (str.equals("removeClippedSubviews")) {
                    c = 16;
                    break;
                }
                break;
            case -242276144:
                if (str.equals("borderLeftColor")) {
                    c = 17;
                    break;
                }
                break;
            case -223134121:
                if (str.equals("borderStartEndRadius")) {
                    c = 18;
                    break;
                }
                break;
            case -148030058:
                if (str.equals("borderBottomEndRadius")) {
                    c = 19;
                    break;
                }
                break;
            case -109689771:
                if (str.equals("nativeForegroundAndroid")) {
                    c = 20;
                    break;
                }
                break;
            case -27894242:
                if (str.equals("borderStartStartRadius")) {
                    c = 21;
                    break;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    c = 22;
                    break;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    c = 23;
                    break;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    c = 24;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 25;
                    break;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    c = 26;
                    break;
                }
                break;
            case 306963138:
                if (str.equals("borderBlockStartColor")) {
                    c = 27;
                    break;
                }
                break;
            case 333432965:
                if (str.equals(Snapshot.BORDER_TOP_RIGHT_RADIUS)) {
                    c = 28;
                    break;
                }
                break;
            case 503397728:
                if (str.equals("nextFocusForward")) {
                    c = 29;
                    break;
                }
                break;
            case 581268560:
                if (str.equals(Snapshot.BORDER_BOTTOM_LEFT_RADIUS)) {
                    c = 30;
                    break;
                }
                break;
            case 588239831:
                if (str.equals(Snapshot.BORDER_BOTTOM_RIGHT_RADIUS)) {
                    c = 31;
                    break;
                }
                break;
            case 660795168:
                if (str.equals("nextFocusUp")) {
                    c = ' ';
                    break;
                }
                break;
            case 684610594:
                if (str.equals("borderBlockColor")) {
                    c = '!';
                    break;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    c = '\"';
                    break;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    c = '#';
                    break;
                }
                break;
            case 762983977:
                if (str.equals("borderBlockEndColor")) {
                    c = '$';
                    break;
                }
                break;
            case 910681861:
                if (str.equals("borderEndStartRadius")) {
                    c = '%';
                    break;
                }
                break;
            case 926871597:
                if (str.equals("hitSlop")) {
                    c = '&';
                    break;
                }
                break;
            case 1220735892:
                if (str.equals("borderEndColor")) {
                    c = '\'';
                    break;
                }
                break;
            case 1349188574:
                if (str.equals(Snapshot.BORDER_RADIUS)) {
                    c = '(';
                    break;
                }
                break;
            case 1629011506:
                if (str.equals("focusable")) {
                    c = ')';
                    break;
                }
                break;
            case 1667773924:
                if (str.equals("needsOffscreenAlphaCompositing")) {
                    c = '*';
                    break;
                }
                break;
            case 1735382270:
                if (str.equals("borderEndEndRadius")) {
                    c = '+';
                    break;
                }
                break;
            case 1747724810:
                if (str.equals("nativeBackgroundAndroid")) {
                    c = ',';
                    break;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    c = '-';
                    break;
                }
                break;
            case 1910855543:
                if (str.equals("nextFocusRight")) {
                    c = FilenameUtils.EXTENSION_SEPARATOR;
                    break;
                }
                break;
            case 2119889261:
                if (str.equals("borderStartColor")) {
                    c = IOUtils.DIR_SEPARATOR_UNIX;
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC9025Gx1) baseViewManager).setBbHeight(view, new DynamicFromObject(obj));
                break;
            case 1:
                ((InterfaceC9025Gx1) baseViewManager).setBorderRightColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 2:
                ((InterfaceC9025Gx1) baseViewManager).setBackfaceVisibility(view, obj != null ? (String) obj : null);
                break;
            case 3:
                InterfaceC9025Gx1 interfaceC9025Gx1 = (InterfaceC9025Gx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9025Gx1.setVbHeight(view, f);
                break;
            case 4:
                ((InterfaceC9025Gx1) baseViewManager).setBorderTopColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 5:
                ((InterfaceC9025Gx1) baseViewManager).setBorderBottomColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 6:
                ((InterfaceC9025Gx1) baseViewManager).setBorderTopLeftRadius(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((InterfaceC9025Gx1) baseViewManager).setAccessible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\b':
                ((InterfaceC9025Gx1) baseViewManager).setBorderTopStartRadius(view, new DynamicFromObject(obj));
                break;
            case '\t':
                ((InterfaceC9025Gx1) baseViewManager).setBorderBottomStartRadius(view, new DynamicFromObject(obj));
                break;
            case '\n':
                ((InterfaceC9025Gx1) baseViewManager).setHasTVPreferredFocus(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 11:
                ((InterfaceC9025Gx1) baseViewManager).setNextFocusDown(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '\f':
                ((InterfaceC9025Gx1) baseViewManager).setNextFocusLeft(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '\r':
                ((InterfaceC9025Gx1) baseViewManager).setBorderTopEndRadius(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((InterfaceC9025Gx1) baseViewManager).setBbWidth(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((InterfaceC9025Gx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 16:
                ((InterfaceC9025Gx1) baseViewManager).setRemoveClippedSubviews(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 17:
                ((InterfaceC9025Gx1) baseViewManager).setBorderLeftColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 18:
                ((InterfaceC9025Gx1) baseViewManager).setBorderStartEndRadius(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((InterfaceC9025Gx1) baseViewManager).setBorderBottomEndRadius(view, new DynamicFromObject(obj));
                break;
            case 20:
                ((InterfaceC9025Gx1) baseViewManager).setNativeForegroundAndroid(view, (ReadableMap) obj);
                break;
            case 21:
                ((InterfaceC9025Gx1) baseViewManager).setBorderStartStartRadius(view, new DynamicFromObject(obj));
                break;
            case 22:
                InterfaceC9025Gx1 interfaceC9025Gx12 = (InterfaceC9025Gx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9025Gx12.setMinX(view, f);
                break;
            case 23:
                InterfaceC9025Gx1 interfaceC9025Gx13 = (InterfaceC9025Gx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9025Gx13.setMinY(view, f);
                break;
            case 24:
                ((InterfaceC9025Gx1) baseViewManager).setAlign(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((InterfaceC9025Gx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 26:
                InterfaceC9025Gx1 interfaceC9025Gx14 = (InterfaceC9025Gx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9025Gx14.setVbWidth(view, f);
                break;
            case 27:
                ((InterfaceC9025Gx1) baseViewManager).setBorderBlockStartColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 28:
                ((InterfaceC9025Gx1) baseViewManager).setBorderTopRightRadius(view, new DynamicFromObject(obj));
                break;
            case 29:
                ((InterfaceC9025Gx1) baseViewManager).setNextFocusForward(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 30:
                ((InterfaceC9025Gx1) baseViewManager).setBorderBottomLeftRadius(view, new DynamicFromObject(obj));
                break;
            case 31:
                ((InterfaceC9025Gx1) baseViewManager).setBorderBottomRightRadius(view, new DynamicFromObject(obj));
                break;
            case ' ':
                ((InterfaceC9025Gx1) baseViewManager).setNextFocusUp(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '!':
                ((InterfaceC9025Gx1) baseViewManager).setBorderBlockColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case '\"':
                ((InterfaceC9025Gx1) baseViewManager).setBorderColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case '#':
                ((InterfaceC9025Gx1) baseViewManager).setBorderStyle(view, obj != null ? (String) obj : null);
                break;
            case '$':
                ((InterfaceC9025Gx1) baseViewManager).setBorderBlockEndColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case '%':
                ((InterfaceC9025Gx1) baseViewManager).setBorderEndStartRadius(view, new DynamicFromObject(obj));
                break;
            case '&':
                ((InterfaceC9025Gx1) baseViewManager).setHitSlop(view, new DynamicFromObject(obj));
                break;
            case '\'':
                ((InterfaceC9025Gx1) baseViewManager).setBorderEndColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                ((InterfaceC9025Gx1) baseViewManager).setBorderRadius(view, new DynamicFromObject(obj));
                break;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                ((InterfaceC9025Gx1) baseViewManager).setFocusable(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '*':
                ((InterfaceC9025Gx1) baseViewManager).setNeedsOffscreenAlphaCompositing(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '+':
                ((InterfaceC9025Gx1) baseViewManager).setBorderEndEndRadius(view, new DynamicFromObject(obj));
                break;
            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                ((InterfaceC9025Gx1) baseViewManager).setNativeBackgroundAndroid(view, (ReadableMap) obj);
                break;
            case SDK_INIT_API_VALUE:
                ((InterfaceC9025Gx1) baseViewManager).setMeetOrSlice(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case AD_START_EVENT_VALUE:
                ((InterfaceC9025Gx1) baseViewManager).setNextFocusRight(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case AD_CLICK_EVENT_VALUE:
                ((InterfaceC9025Gx1) baseViewManager).setBorderStartColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: M0 */
    private final void m32108M0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1567958285:
                if (str.equals("vbHeight")) {
                    c = 0;
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c = 1;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 2;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 3;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 4;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 5;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 6;
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = 7;
                    break;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    c = '\b';
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = '\t';
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = '\n';
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = 11;
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = '\f';
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = '\r';
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 14;
                    break;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    c = 15;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 16;
                    break;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    c = 17;
                    break;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    c = 18;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 19;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 20;
                    break;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    c = 21;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 22;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 23;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 24;
                    break;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    c = 25;
                    break;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    c = 26;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = 27;
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = 28;
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = 29;
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = 30;
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = 31;
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = ' ';
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = '!';
                    break;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    c = '\"';
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = '#';
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                InterfaceC9079Hx1 interfaceC9079Hx1 = (InterfaceC9079Hx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9079Hx1.setVbHeight(view, f);
                break;
            case 1:
                ((InterfaceC9079Hx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 3:
                ((InterfaceC9079Hx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((InterfaceC9079Hx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 5:
                ((InterfaceC9079Hx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC9079Hx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((InterfaceC9079Hx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case '\b':
                ((InterfaceC9079Hx1) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case '\t':
                ((InterfaceC9079Hx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case '\n':
                ((InterfaceC9079Hx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                ((InterfaceC9079Hx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case '\f':
                ((InterfaceC9079Hx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\r':
                InterfaceC9079Hx1 interfaceC9079Hx12 = (InterfaceC9079Hx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9079Hx12.setStrokeDashoffset(view, f);
                break;
            case 14:
                ((InterfaceC9079Hx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((InterfaceC9079Hx1) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 16:
                ((InterfaceC9079Hx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 17:
                InterfaceC9079Hx1 interfaceC9079Hx13 = (InterfaceC9079Hx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9079Hx13.setMinX(view, f);
                break;
            case 18:
                InterfaceC9079Hx1 interfaceC9079Hx14 = (InterfaceC9079Hx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9079Hx14.setMinY(view, f);
                break;
            case 19:
                ((InterfaceC9079Hx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 20:
                InterfaceC9079Hx1 interfaceC9079Hx15 = (InterfaceC9079Hx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9079Hx15.setStrokeMiterlimit(view, f);
                break;
            case 21:
                ((InterfaceC9079Hx1) baseViewManager).setAlign(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((InterfaceC9079Hx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 23:
                ((InterfaceC9079Hx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 24:
                ((InterfaceC9079Hx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 25:
                InterfaceC9079Hx1 interfaceC9079Hx16 = (InterfaceC9079Hx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9079Hx16.setVbWidth(view, f);
                break;
            case 26:
                ((InterfaceC9079Hx1) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 27:
                ((InterfaceC9079Hx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 28:
                ((InterfaceC9079Hx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((InterfaceC9079Hx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 30:
                ((InterfaceC9079Hx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 31:
                ((InterfaceC9079Hx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case ' ':
                ((InterfaceC9079Hx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '!':
                ((InterfaceC9079Hx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\"':
                ((InterfaceC9079Hx1) baseViewManager).setMeetOrSlice(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '#':
                ((InterfaceC9079Hx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N0 */
    private final void m32109N0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1603134955:
                if (str.equals("lengthAdjust")) {
                    c = 0;
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c = 1;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 2;
                    break;
                }
                break;
            case -1171891896:
                if (str.equals("alignmentBaseline")) {
                    c = 3;
                    break;
                }
                break;
            case -1139902161:
                if (str.equals("verticalAlign")) {
                    c = 4;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 5;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 6;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 7;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = '\b';
                    break;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    c = '\t';
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = '\n';
                    break;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    c = 11;
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = '\f';
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = '\r';
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = 14;
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = 15;
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = 16;
                    break;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    c = 17;
                    break;
                }
                break;
            case TPAT_ERROR_VALUE:
                if (str.equals("y")) {
                    c = 18;
                    break;
                }
                break;
            case 3220:
                if (str.equals("dx")) {
                    c = 19;
                    break;
                }
                break;
            case 3221:
                if (str.equals("dy")) {
                    c = 20;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 21;
                    break;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    c = 22;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 23;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 24;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 25;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 26;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 27;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 28;
                    break;
                }
                break;
            case 275888445:
                if (str.equals("baselineShift")) {
                    c = 29;
                    break;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    c = 30;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = 31;
                    break;
                }
                break;
            case 778043962:
                if (str.equals("inlineSize")) {
                    c = ' ';
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = '!';
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = '\"';
                    break;
                }
                break;
            case 951530617:
                if (str.equals("content")) {
                    c = '#';
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = '$';
                    break;
                }
                break;
            case 1637488243:
                if (str.equals("textLength")) {
                    c = '%';
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = '&';
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = '\'';
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = '(';
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = ')';
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC9133Ix1) baseViewManager).setLengthAdjust(view, obj != null ? (String) obj : null);
                break;
            case 1:
                ((InterfaceC9133Ix1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 3:
                ((InterfaceC9133Ix1) baseViewManager).setAlignmentBaseline(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((InterfaceC9133Ix1) baseViewManager).setVerticalAlign(view, new DynamicFromObject(obj));
                break;
            case 5:
                ((InterfaceC9133Ix1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 6:
                ((InterfaceC9133Ix1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 7:
                ((InterfaceC9133Ix1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case '\b':
                ((InterfaceC9133Ix1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case '\t':
                ((InterfaceC9133Ix1) baseViewManager).setRotate(view, new DynamicFromObject(obj));
                break;
            case '\n':
                ((InterfaceC9133Ix1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 11:
                ((InterfaceC9133Ix1) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case '\f':
                ((InterfaceC9133Ix1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case '\r':
                ((InterfaceC9133Ix1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 14:
                ((InterfaceC9133Ix1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((InterfaceC9133Ix1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 16:
                InterfaceC9133Ix1 interfaceC9133Ix1 = (InterfaceC9133Ix1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9133Ix1.setStrokeDashoffset(view, f);
                break;
            case 17:
                ((InterfaceC9133Ix1) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((InterfaceC9133Ix1) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((InterfaceC9133Ix1) baseViewManager).setDx(view, new DynamicFromObject(obj));
                break;
            case 20:
                ((InterfaceC9133Ix1) baseViewManager).setDy(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((InterfaceC9133Ix1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((InterfaceC9133Ix1) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((InterfaceC9133Ix1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((InterfaceC9133Ix1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 25:
                InterfaceC9133Ix1 interfaceC9133Ix12 = (InterfaceC9133Ix1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9133Ix12.setStrokeMiterlimit(view, f);
                break;
            case 26:
                ((InterfaceC9133Ix1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 27:
                ((InterfaceC9133Ix1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((InterfaceC9133Ix1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((InterfaceC9133Ix1) baseViewManager).setBaselineShift(view, new DynamicFromObject(obj));
                break;
            case 30:
                ((InterfaceC9133Ix1) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 31:
                ((InterfaceC9133Ix1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case ' ':
                ((InterfaceC9133Ix1) baseViewManager).setInlineSize(view, new DynamicFromObject(obj));
                break;
            case '!':
                ((InterfaceC9133Ix1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case '\"':
                ((InterfaceC9133Ix1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '#':
                ((InterfaceC9133Ix1) baseViewManager).setContent(view, obj != null ? (String) obj : null);
                break;
            case '$':
                ((InterfaceC9133Ix1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '%':
                ((InterfaceC9133Ix1) baseViewManager).setTextLength(view, new DynamicFromObject(obj));
                break;
            case '&':
                ((InterfaceC9133Ix1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case '\'':
                ((InterfaceC9133Ix1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                ((InterfaceC9133Ix1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                ((InterfaceC9133Ix1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O0 */
    private final void m32110O0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1603134955:
                if (str.equals("lengthAdjust")) {
                    c = 0;
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c = 1;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 2;
                    break;
                }
                break;
            case -1171891896:
                if (str.equals("alignmentBaseline")) {
                    c = 3;
                    break;
                }
                break;
            case -1139902161:
                if (str.equals("verticalAlign")) {
                    c = 4;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 5;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 6;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 7;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = '\b';
                    break;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    c = '\t';
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = '\n';
                    break;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    c = 11;
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = '\f';
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = '\r';
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = 14;
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = 15;
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = 16;
                    break;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    c = 17;
                    break;
                }
                break;
            case TPAT_ERROR_VALUE:
                if (str.equals("y")) {
                    c = 18;
                    break;
                }
                break;
            case 3220:
                if (str.equals("dx")) {
                    c = 19;
                    break;
                }
                break;
            case 3221:
                if (str.equals("dy")) {
                    c = 20;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 21;
                    break;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    c = 22;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 23;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 24;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 25;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 26;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 27;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 28;
                    break;
                }
                break;
            case 275888445:
                if (str.equals("baselineShift")) {
                    c = 29;
                    break;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    c = 30;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = 31;
                    break;
                }
                break;
            case 778043962:
                if (str.equals("inlineSize")) {
                    c = ' ';
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = '!';
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = '\"';
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = '#';
                    break;
                }
                break;
            case 1637488243:
                if (str.equals("textLength")) {
                    c = '$';
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = '%';
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = '&';
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = '\'';
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = '(';
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC9187Jx1) baseViewManager).setLengthAdjust(view, obj != null ? (String) obj : null);
                break;
            case 1:
                ((InterfaceC9187Jx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 3:
                ((InterfaceC9187Jx1) baseViewManager).setAlignmentBaseline(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((InterfaceC9187Jx1) baseViewManager).setVerticalAlign(view, new DynamicFromObject(obj));
                break;
            case 5:
                ((InterfaceC9187Jx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 6:
                ((InterfaceC9187Jx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 7:
                ((InterfaceC9187Jx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case '\b':
                ((InterfaceC9187Jx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case '\t':
                ((InterfaceC9187Jx1) baseViewManager).setRotate(view, new DynamicFromObject(obj));
                break;
            case '\n':
                ((InterfaceC9187Jx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 11:
                ((InterfaceC9187Jx1) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case '\f':
                ((InterfaceC9187Jx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case '\r':
                ((InterfaceC9187Jx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 14:
                ((InterfaceC9187Jx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((InterfaceC9187Jx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 16:
                InterfaceC9187Jx1 interfaceC9187Jx1 = (InterfaceC9187Jx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9187Jx1.setStrokeDashoffset(view, f);
                break;
            case 17:
                ((InterfaceC9187Jx1) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((InterfaceC9187Jx1) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((InterfaceC9187Jx1) baseViewManager).setDx(view, new DynamicFromObject(obj));
                break;
            case 20:
                ((InterfaceC9187Jx1) baseViewManager).setDy(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((InterfaceC9187Jx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((InterfaceC9187Jx1) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((InterfaceC9187Jx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((InterfaceC9187Jx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 25:
                InterfaceC9187Jx1 interfaceC9187Jx12 = (InterfaceC9187Jx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9187Jx12.setStrokeMiterlimit(view, f);
                break;
            case 26:
                ((InterfaceC9187Jx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 27:
                ((InterfaceC9187Jx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((InterfaceC9187Jx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((InterfaceC9187Jx1) baseViewManager).setBaselineShift(view, new DynamicFromObject(obj));
                break;
            case 30:
                ((InterfaceC9187Jx1) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 31:
                ((InterfaceC9187Jx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case ' ':
                ((InterfaceC9187Jx1) baseViewManager).setInlineSize(view, new DynamicFromObject(obj));
                break;
            case '!':
                ((InterfaceC9187Jx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case '\"':
                ((InterfaceC9187Jx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '#':
                ((InterfaceC9187Jx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '$':
                ((InterfaceC9187Jx1) baseViewManager).setTextLength(view, new DynamicFromObject(obj));
                break;
            case '%':
                ((InterfaceC9187Jx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case '&':
                ((InterfaceC9187Jx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '\'':
                ((InterfaceC9187Jx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                ((InterfaceC9187Jx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P0 */
    private final void m32111P0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2012158909:
                if (str.equals("spacing")) {
                    c = 0;
                    break;
                }
                break;
            case -1993948267:
                if (str.equals("startOffset")) {
                    c = 1;
                    break;
                }
                break;
            case -1603134955:
                if (str.equals("lengthAdjust")) {
                    c = 2;
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c = 3;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 4;
                    break;
                }
                break;
            case -1171891896:
                if (str.equals("alignmentBaseline")) {
                    c = 5;
                    break;
                }
                break;
            case -1139902161:
                if (str.equals("verticalAlign")) {
                    c = 6;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 7;
                    break;
                }
                break;
            case -1077554975:
                if (str.equals("method")) {
                    c = '\b';
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = '\t';
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = '\n';
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 11;
                    break;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    c = '\f';
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = '\r';
                    break;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    c = 14;
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = 15;
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = 16;
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = 17;
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = 18;
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = 19;
                    break;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    c = 20;
                    break;
                }
                break;
            case TPAT_ERROR_VALUE:
                if (str.equals("y")) {
                    c = 21;
                    break;
                }
                break;
            case 3220:
                if (str.equals("dx")) {
                    c = 22;
                    break;
                }
                break;
            case 3221:
                if (str.equals("dy")) {
                    c = 23;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 24;
                    break;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    c = 25;
                    break;
                }
                break;
            case 3211051:
                if (str.equals("href")) {
                    c = 26;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 27;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 28;
                    break;
                }
                break;
            case 3530071:
                if (str.equals("side")) {
                    c = 29;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 30;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 31;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = ' ';
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = '!';
                    break;
                }
                break;
            case 275888445:
                if (str.equals("baselineShift")) {
                    c = '\"';
                    break;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    c = '#';
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = '$';
                    break;
                }
                break;
            case 778043962:
                if (str.equals("inlineSize")) {
                    c = '%';
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = '&';
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = '\'';
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = '(';
                    break;
                }
                break;
            case 1054434908:
                if (str.equals("midLine")) {
                    c = ')';
                    break;
                }
                break;
            case 1637488243:
                if (str.equals("textLength")) {
                    c = '*';
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = '+';
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = ',';
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = '-';
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = FilenameUtils.EXTENSION_SEPARATOR;
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC9241Kx1) baseViewManager).setSpacing(view, obj != null ? (String) obj : null);
                break;
            case 1:
                ((InterfaceC9241Kx1) baseViewManager).setStartOffset(view, new DynamicFromObject(obj));
                break;
            case 2:
                ((InterfaceC9241Kx1) baseViewManager).setLengthAdjust(view, obj != null ? (String) obj : null);
                break;
            case 3:
                ((InterfaceC9241Kx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 4:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 5:
                ((InterfaceC9241Kx1) baseViewManager).setAlignmentBaseline(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC9241Kx1) baseViewManager).setVerticalAlign(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((InterfaceC9241Kx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case '\b':
                ((InterfaceC9241Kx1) baseViewManager).setMethod(view, obj != null ? (String) obj : null);
                break;
            case '\t':
                ((InterfaceC9241Kx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case '\n':
                ((InterfaceC9241Kx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((InterfaceC9241Kx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case '\f':
                ((InterfaceC9241Kx1) baseViewManager).setRotate(view, new DynamicFromObject(obj));
                break;
            case '\r':
                ((InterfaceC9241Kx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((InterfaceC9241Kx1) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((InterfaceC9241Kx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 16:
                ((InterfaceC9241Kx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 17:
                ((InterfaceC9241Kx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 18:
                ((InterfaceC9241Kx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 19:
                InterfaceC9241Kx1 interfaceC9241Kx1 = (InterfaceC9241Kx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9241Kx1.setStrokeDashoffset(view, f);
                break;
            case 20:
                ((InterfaceC9241Kx1) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((InterfaceC9241Kx1) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((InterfaceC9241Kx1) baseViewManager).setDx(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((InterfaceC9241Kx1) baseViewManager).setDy(view, new DynamicFromObject(obj));
                break;
            case 24:
                ((InterfaceC9241Kx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 25:
                ((InterfaceC9241Kx1) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 26:
                ((InterfaceC9241Kx1) baseViewManager).setHref(view, obj != null ? (String) obj : null);
                break;
            case 27:
                ((InterfaceC9241Kx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 28:
                ((InterfaceC9241Kx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((InterfaceC9241Kx1) baseViewManager).setSide(view, obj != null ? (String) obj : null);
                break;
            case 30:
                InterfaceC9241Kx1 interfaceC9241Kx12 = (InterfaceC9241Kx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9241Kx12.setStrokeMiterlimit(view, f);
                break;
            case 31:
                ((InterfaceC9241Kx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case ' ':
                ((InterfaceC9241Kx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '!':
                ((InterfaceC9241Kx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case '\"':
                ((InterfaceC9241Kx1) baseViewManager).setBaselineShift(view, new DynamicFromObject(obj));
                break;
            case '#':
                ((InterfaceC9241Kx1) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case '$':
                ((InterfaceC9241Kx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case '%':
                ((InterfaceC9241Kx1) baseViewManager).setInlineSize(view, new DynamicFromObject(obj));
                break;
            case '&':
                ((InterfaceC9241Kx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case '\'':
                ((InterfaceC9241Kx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                ((InterfaceC9241Kx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                ((InterfaceC9241Kx1) baseViewManager).setMidLine(view, obj != null ? (String) obj : null);
                break;
            case '*':
                ((InterfaceC9241Kx1) baseViewManager).setTextLength(view, new DynamicFromObject(obj));
                break;
            case '+':
                ((InterfaceC9241Kx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                ((InterfaceC9241Kx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case SDK_INIT_API_VALUE:
                ((InterfaceC9241Kx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case AD_START_EVENT_VALUE:
                ((InterfaceC9241Kx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q0 */
    private final void m32112Q0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    c = 0;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 1;
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c = 2;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 3;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 4;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 5;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 6;
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = 7;
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = '\b';
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = '\t';
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = '\n';
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = 11;
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = '\f';
                    break;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    c = '\r';
                    break;
                }
                break;
            case TPAT_ERROR_VALUE:
                if (str.equals("y")) {
                    c = 14;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 15;
                    break;
                }
                break;
            case 3211051:
                if (str.equals("href")) {
                    c = 16;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 17;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 18;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 19;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 20;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 21;
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    c = 22;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 23;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = 24;
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = 25;
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = 26;
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = 27;
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = 28;
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = 29;
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = 30;
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = 31;
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC9295Lx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((InterfaceC9295Lx1) baseViewManager).setHeight(view, new DynamicFromObject(obj));
                break;
            case 3:
                ((InterfaceC9295Lx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((InterfaceC9295Lx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 5:
                ((InterfaceC9295Lx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC9295Lx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((InterfaceC9295Lx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case '\b':
                ((InterfaceC9295Lx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case '\t':
                ((InterfaceC9295Lx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\n':
                ((InterfaceC9295Lx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((InterfaceC9295Lx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\f':
                InterfaceC9295Lx1 interfaceC9295Lx1 = (InterfaceC9295Lx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9295Lx1.setStrokeDashoffset(view, f);
                break;
            case '\r':
                ((InterfaceC9295Lx1) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((InterfaceC9295Lx1) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((InterfaceC9295Lx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 16:
                ((InterfaceC9295Lx1) baseViewManager).setHref(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((InterfaceC9295Lx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 18:
                ((InterfaceC9295Lx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 19:
                InterfaceC9295Lx1 interfaceC9295Lx12 = (InterfaceC9295Lx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC9295Lx12.setStrokeMiterlimit(view, f);
                break;
            case 20:
                ((InterfaceC9295Lx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 21:
                ((InterfaceC9295Lx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 22:
                ((InterfaceC9295Lx1) baseViewManager).setWidth(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((InterfaceC9295Lx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((InterfaceC9295Lx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 25:
                ((InterfaceC9295Lx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 26:
                ((InterfaceC9295Lx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 27:
                ((InterfaceC9295Lx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((InterfaceC9295Lx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((InterfaceC9295Lx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 30:
                ((InterfaceC9295Lx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 31:
                ((InterfaceC9295Lx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* renamed from: R0 */
    private final void m32113R0(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener;
        onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        switch (str) {
            case "blurAmount":
                ((BA1) onLayoutChangeListener).setBlurAmount(view, obj == null ? 10.0d : ((Double) obj).doubleValue());
                break;
            case "thumbColor":
                ((BA1) onLayoutChangeListener).setThumbColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "blurRounds":
                ((BA1) onLayoutChangeListener).setBlurRounds(view, obj != null ? ((Double) obj).intValue() : 5);
                break;
            case "trackColorOn":
                ((BA1) onLayoutChangeListener).setTrackColorOn(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "value":
                ((BA1) onLayoutChangeListener).setValue(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "disabled":
                ((BA1) onLayoutChangeListener).setDisabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "trackColorOff":
                ((BA1) onLayoutChangeListener).setTrackColorOff(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* renamed from: S0 */
    private final void m32114S0(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener;
        onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        switch (str) {
            case "blurAmount":
                ((GA1) onLayoutChangeListener).setBlurAmount(view, obj == null ? 10.0d : ((Double) obj).doubleValue());
                break;
            case "blurRounds":
                ((GA1) onLayoutChangeListener).setBlurRounds(view, obj == null ? 5 : ((Double) obj).intValue());
                break;
            case "blurType":
                ((GA1) onLayoutChangeListener).setBlurType(view, (String) obj);
                break;
            case "reducedTransparencyFallbackColor":
                ((GA1) onLayoutChangeListener).setReducedTransparencyFallbackColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "ignoreSafeArea":
                ((GA1) onLayoutChangeListener).setIgnoreSafeArea(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* renamed from: T0 */
    private final void m32115T0(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener;
        onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        switch (str) {
            case "glassTintColor":
                ((ZA1) onLayoutChangeListener).setGlassTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "glassOpacity":
                ((ZA1) onLayoutChangeListener).setGlassOpacity(view, obj == null ? 1.0d : ((Double) obj).doubleValue());
                break;
            case "reducedTransparencyFallbackColor":
                ((ZA1) onLayoutChangeListener).setReducedTransparencyFallbackColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "isInteractive":
                ((ZA1) onLayoutChangeListener).setIsInteractive(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "ignoreSafeArea":
                ((ZA1) onLayoutChangeListener).setIgnoreSafeArea(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "glassType":
                ((ZA1) onLayoutChangeListener).setGlassType(view, (String) obj);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1170:0x0f76, code lost:
    
        if (r28.equals("pointerEvents") == false) goto L965;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1229:0x1228, code lost:
    
        if (r28.equals("width") == false) goto L1219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1279:0x12d5, code lost:
    
        if (r28.equals("width") == false) goto L1263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1327:0x13ad, code lost:
    
        if (r28.equals("nodes") == false) goto L1316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1381:0x143b, code lost:
    
        if (r28.equals("stdDeviationY") == false) goto L1355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1434:0x1528, code lost:
    
        if (r28.equals("width") == false) goto L1421;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1512:0x15e0, code lost:
    
        if (r28.equals("operator1") == false) goto L1469;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1577:0x1729, code lost:
    
        if (r28.equals("width") == false) goto L1562;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1634:0x17f2, code lost:
    
        if (r28.equals("width") == false) goto L1615;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1858:0x19c4, code lost:
    
        if (r28.equals("strokeDashoffset") == false) goto L1672;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0198, code lost:
    
        if (r28.equals("name") == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005b, code lost:
    
        if (r28.equals("blurType") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0465, code lost:
    
        if (r28.equals("strokeDashoffset") == false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:688:0x081b, code lost:
    
        if (r28.equals("fillOpacity") == false) goto L469;
     */
    /* JADX WARN: Code restructure failed: missing block: B:919:0x0bcc, code lost:
    
        if (r28.equals("fillOpacity") == false) goto L731;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo9R(android.view.View r27, java.lang.String r28, java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 8884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11842kx1.mo9R(android.view.View, java.lang.String, java.lang.Object):void");
    }

    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: Y */
    public void mo6D(View view, String str, ReadableArray readableArray) {
        switch (this.f51279c) {
            case 26:
                str.getClass();
                if (str.equals("setNativeValue")) {
                    ((BA1) ((BaseViewManager) this.f1b)).setNativeValue(view, readableArray.getBoolean(0));
                    break;
                }
                break;
            default:
                super.mo6D(view, str, readableArray);
                break;
        }
    }
}
