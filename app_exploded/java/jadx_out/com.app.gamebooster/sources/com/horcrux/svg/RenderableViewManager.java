package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.Path;
import android.net.Uri;
import android.view.View;
import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.horcrux.svg.RenderableView;
import com.horcrux.svg.VirtualViewManager;
import com.horcrux.svg.events.SvgLoadEvent;
import com.horcrux.svg.events.SvgOnLayoutEvent;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import p000.AbstractC0492HP;
import p000.AbstractC10369bv2;
import p000.AbstractC13186t92;
import p000.AbstractC13498v50;
import p000.AbstractC6490eM;
import p000.AbstractC8323vk;
import p000.C0094BQ;
import p000.C11842kx1;
import p000.C12464om1;
import p000.C12534p92;
import p000.C7720n9;
import p000.C9063Hp1;
import p000.C9381Nm1;
import p000.CK1;
import p000.EnumC12860r92;
import p000.InterfaceC11353hx1;
import p000.InterfaceC11516ix1;
import p000.InterfaceC11679jx1;
import p000.InterfaceC12005lx1;
import p000.InterfaceC12168mx1;
import p000.InterfaceC12331nx1;
import p000.InterfaceC12497ox1;
import p000.InterfaceC12660px1;
import p000.InterfaceC12823qx1;
import p000.InterfaceC12986rx1;
import p000.InterfaceC13149sx1;
import p000.InterfaceC13312tx1;
import p000.InterfaceC13475ux1;
import p000.InterfaceC13638vx1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13801wx1;
import p000.InterfaceC13964xx1;
import p000.InterfaceC14126yx1;
import p000.InterfaceC14288zx1;
import p000.InterfaceC8755Bx1;
import p000.InterfaceC8809Cx1;
import p000.InterfaceC8863Dx1;
import p000.InterfaceC8917Ex1;
import p000.InterfaceC8971Fx1;
import p000.InterfaceC9079Hx1;
import p000.InterfaceC9133Ix1;
import p000.InterfaceC9187Jx1;
import p000.InterfaceC9241Kx1;
import p000.InterfaceC9295Lx1;
import p000.K70;
import p000.L70;
import p000.M70;
import p000.N70;
import p000.O70;
import p000.P70;
import p000.RG1;
import p000.RH1;
import p000.S50;
import p000.T50;
import p000.U50;
import p000.V50;
import p000.W50;
import p000.X50;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
class RenderableViewManager<T extends RenderableView> extends VirtualViewManager<T> {

    public static class CircleViewManager extends RenderableViewManager<C3121a> implements InterfaceC11353hx1 {
        public static final String REACT_CLASS = "RNSVGCircle";

        public CircleViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGCircle);
            ((VirtualViewManager) this).mDelegate = new C7720n9(this, 27);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((CircleViewManager) view, str);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((CircleViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((CircleViewManager) view, num);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((CircleViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((CircleViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((CircleViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((CircleViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((CircleViewManager) view, str);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((CircleViewManager) view, str);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((CircleViewManager) view, str);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((CircleViewManager) view, str);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((CircleViewManager) view, str);
        }

        @Override // p000.InterfaceC11353hx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((CircleViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((CircleViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((CircleViewManager) view, f);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((CircleViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((CircleViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((CircleViewManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((CircleViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((CircleViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((CircleViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((CircleViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((CircleViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((CircleViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((CircleViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((CircleViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((CircleViewManager) view, i);
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "cx")
        public void setCx(C3121a c3121a, Dynamic dynamic) {
            c3121a.getClass();
            c3121a.f27494a = CK1.m1160b(dynamic);
            c3121a.invalidate();
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = "cy")
        public void setCy(C3121a c3121a, Dynamic dynamic) {
            c3121a.getClass();
            c3121a.f27495b = CK1.m1160b(dynamic);
            c3121a.invalidate();
        }

        @Override // p000.InterfaceC11353hx1
        @InterfaceC13680wB1(name = AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ)
        public void setR(C3121a c3121a, Dynamic dynamic) {
            c3121a.getClass();
            c3121a.f27496c = CK1.m1160b(dynamic);
            c3121a.invalidate();
        }
    }

    public static class ClipPathViewManager extends GroupViewManagerAbstract<C3123b> implements InterfaceC11516ix1 {
        public static final String REACT_CLASS = "RNSVGClipPath";

        public ClipPathViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGClipPath);
            ((VirtualViewManager) this).mDelegate = new C7720n9(this, 28);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((ClipPathViewManager) view, str);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((ClipPathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((ClipPathViewManager) view, num);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((ClipPathViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((ClipPathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((ClipPathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((ClipPathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((ClipPathViewManager) view, str);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((ClipPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((ClipPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((ClipPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((ClipPathViewManager) view, str);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((ClipPathViewManager) view, str);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((ClipPathViewManager) view, str);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((ClipPathViewManager) view, str);
        }

        @Override // p000.InterfaceC11516ix1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((ClipPathViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((ClipPathViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((ClipPathViewManager) view, f);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((ClipPathViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((ClipPathViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((ClipPathViewManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((ClipPathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((ClipPathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((ClipPathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((ClipPathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((ClipPathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((ClipPathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((ClipPathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((ClipPathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC11516ix1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((ClipPathViewManager) view, i);
        }
    }

    public static class DefsViewManager extends VirtualViewManager<C0094BQ> implements InterfaceC11679jx1 {
        public static final String REACT_CLASS = "RNSVGDefs";

        public DefsViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGDefs);
            ((VirtualViewManager) this).mDelegate = new C7720n9(this, 29);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((DefsViewManager) view, str);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((DefsViewManager) view, i);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((DefsViewManager) view, str);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((DefsViewManager) view, str);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((DefsViewManager) view, str);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((DefsViewManager) view, str);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((DefsViewManager) view, str);
        }

        @Override // p000.InterfaceC11679jx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((DefsViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((DefsViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((DefsViewManager) view, f);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((DefsViewManager) view, str);
        }

        @Override // p000.InterfaceC11679jx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((DefsViewManager) view, z);
        }
    }

    public static class EllipseViewManager extends RenderableViewManager<C3125c> implements InterfaceC12005lx1 {
        public static final String REACT_CLASS = "RNSVGEllipse";

        public EllipseViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGEllipse);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 0);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((EllipseViewManager) view, str);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((EllipseViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((EllipseViewManager) view, num);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((EllipseViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((EllipseViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((EllipseViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((EllipseViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((EllipseViewManager) view, str);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((EllipseViewManager) view, str);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((EllipseViewManager) view, str);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((EllipseViewManager) view, str);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((EllipseViewManager) view, str);
        }

        @Override // p000.InterfaceC12005lx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((EllipseViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((EllipseViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((EllipseViewManager) view, f);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((EllipseViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((EllipseViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((EllipseViewManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((EllipseViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((EllipseViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((EllipseViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((EllipseViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((EllipseViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((EllipseViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((EllipseViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((EllipseViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((EllipseViewManager) view, i);
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "cx")
        public void setCx(C3125c c3125c, Dynamic dynamic) {
            c3125c.getClass();
            c3125c.f27503a = CK1.m1160b(dynamic);
            c3125c.invalidate();
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "cy")
        public void setCy(C3125c c3125c, Dynamic dynamic) {
            c3125c.getClass();
            c3125c.f27504b = CK1.m1160b(dynamic);
            c3125c.invalidate();
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "rx")
        public void setRx(C3125c c3125c, Dynamic dynamic) {
            c3125c.getClass();
            c3125c.f27505c = CK1.m1160b(dynamic);
            c3125c.invalidate();
        }

        @Override // p000.InterfaceC12005lx1
        @InterfaceC13680wB1(name = "ry")
        public void setRy(C3125c c3125c, Dynamic dynamic) {
            c3125c.getClass();
            c3125c.f27506d = CK1.m1160b(dynamic);
            c3125c.invalidate();
        }
    }

    public static class FeBlendManager extends FilterPrimitiveManager<S50> implements InterfaceC12168mx1 {
        public static final String REACT_CLASS = "RNSVGFeBlend";

        public FeBlendManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeBlend);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 1);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC12168mx1
        @InterfaceC13680wB1(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((FeBlendManager) view, dynamic);
        }

        @Override // p000.InterfaceC12168mx1
        @InterfaceC13680wB1(name = "in1")
        public void setIn1(S50 s50, String str) {
            s50.f13634c = str;
            s50.invalidate();
        }

        @Override // p000.InterfaceC12168mx1
        @InterfaceC13680wB1(name = "in2")
        public void setIn2(S50 s50, String str) {
            s50.f13635d = str;
            s50.invalidate();
        }

        @Override // p000.InterfaceC12168mx1
        @InterfaceC13680wB1(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((FeBlendManager) view, str);
        }

        @Override // p000.InterfaceC12168mx1
        @InterfaceC13680wB1(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((FeBlendManager) view, dynamic);
        }

        @Override // p000.InterfaceC12168mx1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((FeBlendManager) view, dynamic);
        }

        @Override // p000.InterfaceC12168mx1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((FeBlendManager) view, dynamic);
        }

        @Override // p000.InterfaceC12168mx1
        @InterfaceC13680wB1(name = C5126m4.a.f35779t)
        public void setMode(S50 s50, String str) {
            s50.getClass();
            HashMap hashMap = M70.f9183c;
            if (!hashMap.containsKey(str)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unknown String Value: ", str));
            }
            s50.f13636e = (M70) hashMap.get(str);
            s50.invalidate();
        }
    }

    public static class FeColorMatrixManager extends FilterPrimitiveManager<T50> implements InterfaceC12331nx1 {
        public static final String REACT_CLASS = "RNSVGFeColorMatrix";

        public FeColorMatrixManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeColorMatrix);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 2);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC12331nx1
        @InterfaceC13680wB1(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((FeColorMatrixManager) view, dynamic);
        }

        @Override // p000.InterfaceC12331nx1
        @InterfaceC13680wB1(name = "in1")
        public void setIn1(T50 t50, String str) {
            t50.f14392c = str;
            t50.invalidate();
        }

        @Override // p000.InterfaceC12331nx1
        @InterfaceC13680wB1(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((FeColorMatrixManager) view, str);
        }

        @Override // p000.InterfaceC12331nx1
        @InterfaceC13680wB1(name = AdaptyCustomAssetTypeAdapterFactory.VALUES)
        public void setValues(T50 t50, ReadableArray readableArray) {
            t50.f14394e = readableArray;
            t50.invalidate();
        }

        @Override // p000.InterfaceC12331nx1
        @InterfaceC13680wB1(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((FeColorMatrixManager) view, dynamic);
        }

        @Override // p000.InterfaceC12331nx1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((FeColorMatrixManager) view, dynamic);
        }

        @Override // p000.InterfaceC12331nx1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((FeColorMatrixManager) view, dynamic);
        }

        @Override // p000.InterfaceC12331nx1
        @InterfaceC13680wB1(name = "type")
        public void setType(T50 t50, String str) {
            t50.getClass();
            HashMap hashMap = N70.f9921b;
            if (!hashMap.containsKey(str)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unknown String Value: ", str));
            }
            t50.f14393d = (N70) hashMap.get(str);
            t50.invalidate();
        }
    }

    public static class FeCompositeManager extends FilterPrimitiveManager<U50> implements InterfaceC12497ox1 {
        public static final String REACT_CLASS = "RNSVGFeComposite";

        public FeCompositeManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeComposite);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 3);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((FeCompositeManager) view, dynamic);
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "in1")
        public void setIn1(U50 u50, String str) {
            u50.f15172c = str;
            u50.invalidate();
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "in2")
        public void setIn2(U50 u50, String str) {
            u50.f15173d = str;
            u50.invalidate();
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((FeCompositeManager) view, str);
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((FeCompositeManager) view, dynamic);
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((FeCompositeManager) view, dynamic);
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((FeCompositeManager) view, dynamic);
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "k1")
        public void setK1(U50 u50, float f) {
            u50.getClass();
            u50.f15174e = f;
            u50.invalidate();
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "k2")
        public void setK2(U50 u50, float f) {
            u50.getClass();
            u50.f15175f = f;
            u50.invalidate();
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "k3")
        public void setK3(U50 u50, float f) {
            u50.getClass();
            u50.f15176g = f;
            u50.invalidate();
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "k4")
        public void setK4(U50 u50, float f) {
            u50.getClass();
            u50.f15177h = f;
            u50.invalidate();
        }

        @Override // p000.InterfaceC12497ox1
        @InterfaceC13680wB1(name = "operator1")
        public void setOperator1(U50 u50, String str) {
            u50.getClass();
            HashMap hashMap = O70.f10674c;
            if (!hashMap.containsKey(str)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unknown String Value: ", str));
            }
            u50.f15178i = (O70) hashMap.get(str);
            u50.invalidate();
        }
    }

    public static class FeFloodManager extends FilterPrimitiveManager<C3127d> implements InterfaceC12660px1 {
        public static final String REACT_CLASS = "RNSVGFeFlood";

        public FeFloodManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeFlood);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 4);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC12660px1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "floodOpacity")
        public void setFloodOpacity(C3127d c3127d, float f) {
            c3127d.f27510d = f;
            c3127d.invalidate();
        }

        @Override // p000.InterfaceC12660px1
        @InterfaceC13680wB1(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((FeFloodManager) view, dynamic);
        }

        @Override // p000.InterfaceC12660px1
        @InterfaceC13680wB1(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((FeFloodManager) view, str);
        }

        @Override // p000.InterfaceC12660px1
        @InterfaceC13680wB1(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((FeFloodManager) view, dynamic);
        }

        @Override // p000.InterfaceC12660px1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((FeFloodManager) view, dynamic);
        }

        @Override // p000.InterfaceC12660px1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((FeFloodManager) view, dynamic);
        }

        @Override // p000.InterfaceC12660px1
        @InterfaceC13680wB1(name = "floodColor")
        public void setFloodColor(C3127d c3127d, Dynamic dynamic) {
            if (dynamic != null) {
                c3127d.getClass();
                if (!dynamic.isNull()) {
                    if (dynamic.getType().equals(ReadableType.Map)) {
                        c3127d.m16833l(dynamic.asMap());
                        return;
                    }
                    ReadableType type = dynamic.getType();
                    int i = 0;
                    if (type.equals(ReadableType.Number)) {
                        c3127d.f27509c = JavaOnlyArray.m16149of(0, Integer.valueOf(dynamic.asInt()));
                    } else if (type.equals(ReadableType.Array)) {
                        c3127d.f27509c = dynamic.asArray();
                    } else {
                        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                        javaOnlyArray.pushInt(0);
                        Matcher matcher = C3127d.f27508e.matcher(dynamic.asString());
                        while (matcher.find()) {
                            double parseDouble = Double.parseDouble(matcher.group());
                            int i2 = i + 1;
                            if (i < 3) {
                                parseDouble /= 255.0d;
                            }
                            javaOnlyArray.pushDouble(parseDouble);
                            i = i2;
                        }
                        c3127d.f27509c = javaOnlyArray;
                    }
                    c3127d.invalidate();
                    return;
                }
            }
            c3127d.f27509c = null;
            c3127d.invalidate();
        }

        public void setFloodColor(C3127d c3127d, ReadableMap readableMap) {
            c3127d.m16833l(readableMap);
        }
    }

    public static class FeGaussianBlurManager extends FilterPrimitiveManager<V50> implements InterfaceC12823qx1 {
        public static final String REACT_CLASS = "RNSVGFeGaussianBlur";

        public FeGaussianBlurManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeGaussianBlur);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 5);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC12823qx1
        @InterfaceC13680wB1(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((FeGaussianBlurManager) view, dynamic);
        }

        @Override // p000.InterfaceC12823qx1
        @InterfaceC13680wB1(name = "in1")
        public void setIn1(V50 v50, String str) {
            v50.f16026c = str;
            v50.invalidate();
        }

        @Override // p000.InterfaceC12823qx1
        @InterfaceC13680wB1(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((FeGaussianBlurManager) view, str);
        }

        @Override // p000.InterfaceC12823qx1
        @InterfaceC13680wB1(name = "stdDeviationX")
        public void setStdDeviationX(V50 v50, float f) {
            v50.f16027d = f;
            v50.invalidate();
        }

        @Override // p000.InterfaceC12823qx1
        @InterfaceC13680wB1(name = "stdDeviationY")
        public void setStdDeviationY(V50 v50, float f) {
            v50.f16028e = f;
            v50.invalidate();
        }

        @Override // p000.InterfaceC12823qx1
        @InterfaceC13680wB1(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((FeGaussianBlurManager) view, dynamic);
        }

        @Override // p000.InterfaceC12823qx1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((FeGaussianBlurManager) view, dynamic);
        }

        @Override // p000.InterfaceC12823qx1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((FeGaussianBlurManager) view, dynamic);
        }

        @Override // p000.InterfaceC12823qx1
        @InterfaceC13680wB1(name = AdaptyCustomAssetTypeAdapterFactory.VALUES)
        public void setEdgeMode(V50 v50, String str) {
            v50.getClass();
            HashMap hashMap = L70.f8441b;
            if (!hashMap.containsKey(str)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unknown 'edgeMode' Value: ", str));
            }
            v50.invalidate();
        }
    }

    public static class FeMergeManager extends FilterPrimitiveManager<W50> implements InterfaceC12986rx1 {
        public static final String REACT_CLASS = "RNSVGFeMerge";

        public FeMergeManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeMerge);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 6);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC12986rx1
        @InterfaceC13680wB1(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((FeMergeManager) view, dynamic);
        }

        @Override // p000.InterfaceC12986rx1
        @InterfaceC13680wB1(name = "nodes")
        public void setNodes(W50 w50, ReadableArray readableArray) {
            w50.f16695c = readableArray;
            w50.invalidate();
        }

        @Override // p000.InterfaceC12986rx1
        @InterfaceC13680wB1(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((FeMergeManager) view, str);
        }

        @Override // p000.InterfaceC12986rx1
        @InterfaceC13680wB1(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((FeMergeManager) view, dynamic);
        }

        @Override // p000.InterfaceC12986rx1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((FeMergeManager) view, dynamic);
        }

        @Override // p000.InterfaceC12986rx1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((FeMergeManager) view, dynamic);
        }
    }

    public static class FeOffsetManager extends FilterPrimitiveManager<X50> implements InterfaceC13149sx1 {
        public static final String REACT_CLASS = "RNSVGFeOffset";

        public FeOffsetManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeOffset);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 7);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC13149sx1
        @InterfaceC13680wB1(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((FeOffsetManager) view, dynamic);
        }

        @Override // p000.InterfaceC13149sx1
        @InterfaceC13680wB1(name = "in1")
        public void setIn1(X50 x50, String str) {
            x50.f17396c = str;
            x50.invalidate();
        }

        @Override // p000.InterfaceC13149sx1
        @InterfaceC13680wB1(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((FeOffsetManager) view, str);
        }

        @Override // p000.InterfaceC13149sx1
        @InterfaceC13680wB1(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((FeOffsetManager) view, dynamic);
        }

        @Override // p000.InterfaceC13149sx1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((FeOffsetManager) view, dynamic);
        }

        @Override // p000.InterfaceC13149sx1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((FeOffsetManager) view, dynamic);
        }

        @Override // p000.InterfaceC13149sx1
        @InterfaceC13680wB1(name = "dx")
        public void setDx(X50 x50, Dynamic dynamic) {
            x50.getClass();
            x50.f17397d = CK1.m1160b(dynamic);
            x50.invalidate();
        }

        @Override // p000.InterfaceC13149sx1
        @InterfaceC13680wB1(name = "dy")
        public void setDy(X50 x50, Dynamic dynamic) {
            x50.getClass();
            x50.f17398e = CK1.m1160b(dynamic);
            x50.invalidate();
        }
    }

    public static class FilterManager extends VirtualViewManager<C3128e> implements InterfaceC13312tx1 {
        public static final String REACT_CLASS = "RNSVGFilter";

        public FilterManager() {
            super(VirtualViewManager.SVGClass.RNSVGFilter);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 8);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC13312tx1
        @InterfaceC13680wB1(name = "height")
        public void setHeight(C3128e c3128e, Dynamic dynamic) {
            c3128e.f27514d.setHeight(dynamic);
            c3128e.invalidate();
        }

        @Override // p000.InterfaceC13312tx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((FilterManager) view, str);
        }

        @Override // p000.InterfaceC13312tx1
        @InterfaceC13680wB1(name = "width")
        public void setWidth(C3128e c3128e, Dynamic dynamic) {
            c3128e.f27514d.setWidth(dynamic);
            c3128e.invalidate();
        }

        @Override // p000.InterfaceC13312tx1
        @InterfaceC13680wB1(name = "x")
        public void setX(C3128e c3128e, Dynamic dynamic) {
            c3128e.f27514d.setX(dynamic);
            c3128e.invalidate();
        }

        @Override // p000.InterfaceC13312tx1
        @InterfaceC13680wB1(name = "y")
        public void setY(C3128e c3128e, Dynamic dynamic) {
            c3128e.f27514d.setY(dynamic);
            c3128e.invalidate();
        }

        @Override // p000.InterfaceC13312tx1
        @InterfaceC13680wB1(name = "filterUnits")
        public void setFilterUnits(C3128e c3128e, String str) {
            c3128e.getClass();
            c3128e.f27512b = P70.m5541a(str);
            c3128e.invalidate();
        }

        @Override // p000.InterfaceC13312tx1
        @InterfaceC13680wB1(name = "primitiveUnits")
        public void setPrimitiveUnits(C3128e c3128e, String str) {
            c3128e.getClass();
            c3128e.f27513c = P70.m5541a(str);
            c3128e.invalidate();
        }
    }

    public static class FilterPrimitiveManager<T extends K70> extends VirtualViewManager<T> {
        public FilterPrimitiveManager(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @InterfaceC13680wB1(name = "height")
        public void setHeight(T t, Dynamic dynamic) {
            t.f7666b.setHeight(dynamic);
            t.invalidate();
        }

        @InterfaceC13680wB1(name = "result")
        public void setResult(T t, String str) {
            t.f7665a = str;
            t.invalidate();
        }

        @InterfaceC13680wB1(name = "width")
        public void setWidth(T t, Dynamic dynamic) {
            t.f7666b.setWidth(dynamic);
            t.invalidate();
        }

        @InterfaceC13680wB1(name = "x")
        public void setX(T t, Dynamic dynamic) {
            t.f7666b.setX(dynamic);
            t.invalidate();
        }

        @InterfaceC13680wB1(name = "y")
        public void setY(T t, Dynamic dynamic) {
            t.f7666b.setY(dynamic);
            t.invalidate();
        }
    }

    public static class ForeignObjectManager extends GroupViewManagerAbstract<C3129f> implements InterfaceC13475ux1 {
        public static final String REACT_CLASS = "RNSVGForeignObject";

        public ForeignObjectManager() {
            super(VirtualViewManager.SVGClass.RNSVGForeignObject);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 9);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((ForeignObjectManager) view, str);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((ForeignObjectManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((ForeignObjectManager) view, num);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((ForeignObjectManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((ForeignObjectManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((ForeignObjectManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((ForeignObjectManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((ForeignObjectManager) view, str);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((ForeignObjectManager) view, dynamic);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((ForeignObjectManager) view, dynamic);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((ForeignObjectManager) view, dynamic);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((ForeignObjectManager) view, str);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((ForeignObjectManager) view, str);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((ForeignObjectManager) view, str);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((ForeignObjectManager) view, str);
        }

        @Override // p000.InterfaceC13475ux1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((ForeignObjectManager) view, readableArray);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((ForeignObjectManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((ForeignObjectManager) view, f);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((ForeignObjectManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((ForeignObjectManager) view, readableArray);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((ForeignObjectManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((ForeignObjectManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((ForeignObjectManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((ForeignObjectManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((ForeignObjectManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((ForeignObjectManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((ForeignObjectManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((ForeignObjectManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((ForeignObjectManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((ForeignObjectManager) view, i);
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "height")
        public void setHeight(C3129f c3129f, Dynamic dynamic) {
            c3129f.getClass();
            c3129f.f27520i = CK1.m1160b(dynamic);
            c3129f.invalidate();
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "width")
        public void setWidth(C3129f c3129f, Dynamic dynamic) {
            c3129f.getClass();
            c3129f.f27519h = CK1.m1160b(dynamic);
            c3129f.invalidate();
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "x")
        public void setX(C3129f c3129f, Dynamic dynamic) {
            c3129f.getClass();
            c3129f.f27517f = CK1.m1160b(dynamic);
            c3129f.invalidate();
        }

        @Override // p000.InterfaceC13475ux1
        @InterfaceC13680wB1(name = "y")
        public void setY(C3129f c3129f, Dynamic dynamic) {
            c3129f.getClass();
            c3129f.f27518g = CK1.m1160b(dynamic);
            c3129f.invalidate();
        }
    }

    public static class GroupViewManager extends GroupViewManagerAbstract<C3130g> implements InterfaceC13638vx1 {
        public static final String REACT_CLASS = "RNSVGGroup";

        public GroupViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGGroup);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 10);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((GroupViewManager) view, str);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((GroupViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((GroupViewManager) view, num);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((GroupViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((GroupViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((GroupViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((GroupViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((GroupViewManager) view, str);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((GroupViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((GroupViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((GroupViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((GroupViewManager) view, str);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((GroupViewManager) view, str);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((GroupViewManager) view, str);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((GroupViewManager) view, str);
        }

        @Override // p000.InterfaceC13638vx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((GroupViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((GroupViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((GroupViewManager) view, f);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((GroupViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((GroupViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((GroupViewManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((GroupViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((GroupViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((GroupViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((GroupViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((GroupViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((GroupViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((GroupViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((GroupViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13638vx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((GroupViewManager) view, i);
        }
    }

    public static class GroupViewManagerAbstract<U extends C3130g> extends RenderableViewManager<U> {
        public GroupViewManagerAbstract(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @InterfaceC13680wB1(name = "font")
        public void setFont(U u, Dynamic dynamic) {
            u.getClass();
            if (dynamic.getType() == ReadableType.Map) {
                u.f27522a = dynamic.asMap();
            } else {
                u.f27522a = null;
            }
            u.invalidate();
        }

        @InterfaceC13680wB1(name = "fontSize")
        public void setFontSize(U u, Dynamic dynamic) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            int i = RG1.f13005a[dynamic.getType().ordinal()];
            if (i == 1) {
                javaOnlyMap.putDouble("fontSize", dynamic.asDouble());
            } else if (i != 2) {
                return;
            } else {
                javaOnlyMap.putString("fontSize", dynamic.asString());
            }
            u.f27522a = javaOnlyMap;
            u.invalidate();
        }

        @InterfaceC13680wB1(name = "fontWeight")
        public void setFontWeight(U u, Dynamic dynamic) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            int i = RG1.f13005a[dynamic.getType().ordinal()];
            if (i == 1) {
                javaOnlyMap.putDouble("fontWeight", dynamic.asDouble());
            } else if (i != 2) {
                return;
            } else {
                javaOnlyMap.putString("fontWeight", dynamic.asString());
            }
            u.f27522a = javaOnlyMap;
            u.invalidate();
        }
    }

    public static class ImageViewManager extends RenderableViewManager<C3132i> implements InterfaceC13801wx1 {
        public static final String REACT_CLASS = "RNSVGImage";

        public ImageViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGImage);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 11);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
        public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
            HashMap hashMap = new HashMap();
            hashMap.put(SvgLoadEvent.EVENT_NAME, AbstractC10369bv2.m10765B("registrationName", "onLoad"));
            return hashMap;
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "align")
        public void setAlign(C3132i c3132i, String str) {
            c3132i.f27535h = str;
            c3132i.invalidate();
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((ImageViewManager) view, str);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((ImageViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((ImageViewManager) view, num);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((ImageViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((ImageViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((ImageViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((ImageViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((ImageViewManager) view, str);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((ImageViewManager) view, str);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((ImageViewManager) view, str);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((ImageViewManager) view, str);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((ImageViewManager) view, str);
        }

        @Override // p000.InterfaceC13801wx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((ImageViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "meetOrSlice")
        public void setMeetOrSlice(C3132i c3132i, int i) {
            c3132i.f27536i = i;
            c3132i.invalidate();
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((ImageViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((ImageViewManager) view, f);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((ImageViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((ImageViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((ImageViewManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((ImageViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((ImageViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((ImageViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((ImageViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((ImageViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((ImageViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((ImageViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((ImageViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((ImageViewManager) view, i);
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "height")
        public void setHeight(C3132i c3132i, Dynamic dynamic) {
            c3132i.getClass();
            c3132i.f27531d = CK1.m1160b(dynamic);
            c3132i.invalidate();
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(customType = "ImageSource", name = "src")
        public void setSrc(C3132i c3132i, ReadableMap readableMap) {
            c3132i.getClass();
            if (readableMap != null) {
                String string = readableMap.getString("uri");
                c3132i.f27532e = string;
                if (string == null || string.isEmpty()) {
                    return;
                }
                if (readableMap.hasKey("width") && readableMap.hasKey("height")) {
                    c3132i.f27533f = readableMap.getInt("width");
                    c3132i.f27534g = readableMap.getInt("height");
                } else {
                    c3132i.f27533f = 0;
                    c3132i.f27534g = 0;
                }
                if (Uri.parse(c3132i.f27532e).getScheme() == null) {
                    RH1 rh1 = RH1.f13019a;
                    RH1.m6322b(c3132i.mContext, c3132i.f27532e);
                }
            }
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "width")
        public void setWidth(C3132i c3132i, Dynamic dynamic) {
            c3132i.getClass();
            c3132i.f27530c = CK1.m1160b(dynamic);
            c3132i.invalidate();
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "x")
        public void setX(C3132i c3132i, Dynamic dynamic) {
            c3132i.getClass();
            c3132i.f27528a = CK1.m1160b(dynamic);
            c3132i.invalidate();
        }

        @Override // p000.InterfaceC13801wx1
        @InterfaceC13680wB1(name = "y")
        public void setY(C3132i c3132i, Dynamic dynamic) {
            c3132i.getClass();
            c3132i.f27529b = CK1.m1160b(dynamic);
            c3132i.invalidate();
        }
    }

    public static class LineViewManager extends RenderableViewManager<C3133j> implements InterfaceC13964xx1 {
        public static final String REACT_CLASS = "RNSVGLine";

        public LineViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGLine);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 12);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((LineViewManager) view, str);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((LineViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((LineViewManager) view, num);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((LineViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((LineViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((LineViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((LineViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((LineViewManager) view, str);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((LineViewManager) view, str);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((LineViewManager) view, str);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((LineViewManager) view, str);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((LineViewManager) view, str);
        }

        @Override // p000.InterfaceC13964xx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((LineViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((LineViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((LineViewManager) view, f);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((LineViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((LineViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((LineViewManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((LineViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((LineViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((LineViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((LineViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((LineViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((LineViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((LineViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((LineViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((LineViewManager) view, i);
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "x1")
        public void setX1(C3133j c3133j, Dynamic dynamic) {
            c3133j.getClass();
            c3133j.f27538a = CK1.m1160b(dynamic);
            c3133j.invalidate();
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "x2")
        public void setX2(C3133j c3133j, Dynamic dynamic) {
            c3133j.getClass();
            c3133j.f27540c = CK1.m1160b(dynamic);
            c3133j.invalidate();
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "y1")
        public void setY1(C3133j c3133j, Dynamic dynamic) {
            c3133j.getClass();
            c3133j.f27539b = CK1.m1160b(dynamic);
            c3133j.invalidate();
        }

        @Override // p000.InterfaceC13964xx1
        @InterfaceC13680wB1(name = "y2")
        public void setY2(C3133j c3133j, Dynamic dynamic) {
            c3133j.getClass();
            c3133j.f27541d = CK1.m1160b(dynamic);
            c3133j.invalidate();
        }
    }

    public static class LinearGradientManager extends VirtualViewManager<C3134k> implements InterfaceC14126yx1 {
        public static final String REACT_CLASS = "RNSVGLinearGradient";

        public LinearGradientManager() {
            super(VirtualViewManager.SVGClass.RNSVGLinearGradient);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 13);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((LinearGradientManager) view, str);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((LinearGradientManager) view, i);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((LinearGradientManager) view, str);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "gradient")
        public void setGradient(C3134k c3134k, ReadableArray readableArray) {
            c3134k.f27547e = readableArray;
            c3134k.invalidate();
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "gradientTransform")
        public void setGradientTransform(C3134k c3134k, ReadableArray readableArray) {
            if (readableArray != null) {
                float[] fArr = C3134k.f27542h;
                int m29087s0 = AbstractC6490eM.m29087s0(readableArray, fArr, c3134k.mScale);
                if (m29087s0 == 6) {
                    if (c3134k.f27549g == null) {
                        c3134k.f27549g = new Matrix();
                    }
                    c3134k.f27549g.setValues(fArr);
                } else if (m29087s0 != -1) {
                    AbstractC13498v50.m35073s("ReactNative", "RNSVG: Transform matrices must be of size 6");
                }
            } else {
                c3134k.f27549g = null;
            }
            c3134k.invalidate();
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "gradientUnits")
        public void setGradientUnits(C3134k c3134k, int i) {
            if (i == 0) {
                c3134k.f27548f = 1;
            } else if (i == 1) {
                c3134k.f27548f = 2;
            }
            c3134k.invalidate();
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((LinearGradientManager) view, str);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((LinearGradientManager) view, str);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((LinearGradientManager) view, str);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((LinearGradientManager) view, str);
        }

        @Override // p000.InterfaceC14126yx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((LinearGradientManager) view, readableArray);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((LinearGradientManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((LinearGradientManager) view, f);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((LinearGradientManager) view, str);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((LinearGradientManager) view, z);
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "x1")
        public void setX1(C3134k c3134k, Dynamic dynamic) {
            c3134k.getClass();
            c3134k.f27543a = CK1.m1160b(dynamic);
            c3134k.invalidate();
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "x2")
        public void setX2(C3134k c3134k, Dynamic dynamic) {
            c3134k.getClass();
            c3134k.f27545c = CK1.m1160b(dynamic);
            c3134k.invalidate();
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "y1")
        public void setY1(C3134k c3134k, Dynamic dynamic) {
            c3134k.getClass();
            c3134k.f27544b = CK1.m1160b(dynamic);
            c3134k.invalidate();
        }

        @Override // p000.InterfaceC14126yx1
        @InterfaceC13680wB1(name = "y2")
        public void setY2(C3134k c3134k, Dynamic dynamic) {
            c3134k.getClass();
            c3134k.f27546d = CK1.m1160b(dynamic);
            c3134k.invalidate();
        }
    }

    public static class MarkerManager extends GroupViewManagerAbstract<C3135l> implements InterfaceC14288zx1 {
        public static final String REACT_CLASS = "RNSVGMarker";

        public MarkerManager() {
            super(VirtualViewManager.SVGClass.RNSVGMarker);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 14);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "align")
        public void setAlign(C3135l c3135l, String str) {
            c3135l.f27560p = str;
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((MarkerManager) view, str);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((MarkerManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((MarkerManager) view, num);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((MarkerManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((MarkerManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((MarkerManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((MarkerManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((MarkerManager) view, str);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((MarkerManager) view, dynamic);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((MarkerManager) view, dynamic);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((MarkerManager) view, dynamic);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((MarkerManager) view, str);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((MarkerManager) view, str);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((MarkerManager) view, str);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "markerUnits")
        public void setMarkerUnits(C3135l c3135l, String str) {
            c3135l.f27554j = str;
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((MarkerManager) view, str);
        }

        @Override // p000.InterfaceC14288zx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((MarkerManager) view, readableArray);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "meetOrSlice")
        public void setMeetOrSlice(C3135l c3135l, int i) {
            c3135l.f27561q = i;
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "minX")
        public void setMinX(C3135l c3135l, float f) {
            c3135l.f27556l = f;
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "minY")
        public void setMinY(C3135l c3135l, float f) {
            c3135l.f27557m = f;
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((MarkerManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((MarkerManager) view, f);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "orient")
        public void setOrient(C3135l c3135l, String str) {
            c3135l.f27555k = str;
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((MarkerManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((MarkerManager) view, readableArray);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((MarkerManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((MarkerManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((MarkerManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((MarkerManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((MarkerManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((MarkerManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((MarkerManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((MarkerManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((MarkerManager) view, dynamic);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "vbHeight")
        public void setVbHeight(C3135l c3135l, float f) {
            c3135l.f27559o = f;
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "vbWidth")
        public void setVbWidth(C3135l c3135l, float f) {
            c3135l.f27558n = f;
            c3135l.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((MarkerManager) view, i);
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "markerHeight")
        public void setMarkerHeight(C3135l c3135l, Dynamic dynamic) {
            c3135l.getClass();
            c3135l.f27553i = CK1.m1160b(dynamic);
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "markerWidth")
        public void setMarkerWidth(C3135l c3135l, Dynamic dynamic) {
            c3135l.getClass();
            c3135l.f27552h = CK1.m1160b(dynamic);
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "refX")
        public void setRefX(C3135l c3135l, Dynamic dynamic) {
            c3135l.getClass();
            c3135l.f27550f = CK1.m1160b(dynamic);
            c3135l.invalidate();
        }

        @Override // p000.InterfaceC14288zx1
        @InterfaceC13680wB1(name = "refY")
        public void setRefY(C3135l c3135l, Dynamic dynamic) {
            c3135l.getClass();
            c3135l.f27551g = CK1.m1160b(dynamic);
            c3135l.invalidate();
        }
    }

    public static class MaskManager extends GroupViewManagerAbstract<C3136m> implements InterfaceC8755Bx1 {
        public static final String REACT_CLASS = "RNSVGMask";

        public MaskManager() {
            super(VirtualViewManager.SVGClass.RNSVGMask);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 15);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((MaskManager) view, str);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((MaskManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((MaskManager) view, num);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((MaskManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((MaskManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((MaskManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((MaskManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((MaskManager) view, str);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((MaskManager) view, dynamic);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((MaskManager) view, dynamic);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((MaskManager) view, dynamic);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((MaskManager) view, str);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((MaskManager) view, str);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((MaskManager) view, str);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((MaskManager) view, str);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "maskContentUnits")
        public void setMaskContentUnits(C3136m c3136m, int i) {
            c3136m.invalidate();
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "maskType")
        public void setMaskType(C3136m c3136m, int i) {
            if (i == 0) {
                c3136m.f27568k = 1;
            } else if (i == 1) {
                c3136m.f27568k = 2;
            }
            c3136m.invalidate();
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "maskUnits")
        public void setMaskUnits(C3136m c3136m, int i) {
            if (i == 0) {
                c3136m.f27567j = 1;
            } else if (i == 1) {
                c3136m.f27567j = 2;
            }
            c3136m.invalidate();
        }

        @Override // p000.InterfaceC8755Bx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((MaskManager) view, readableArray);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((MaskManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((MaskManager) view, f);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((MaskManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((MaskManager) view, readableArray);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((MaskManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((MaskManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((MaskManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((MaskManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((MaskManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((MaskManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((MaskManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((MaskManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((MaskManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((MaskManager) view, i);
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "height")
        public void setHeight(C3136m c3136m, Dynamic dynamic) {
            c3136m.getClass();
            c3136m.f27566i = CK1.m1160b(dynamic);
            c3136m.invalidate();
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "width")
        public void setWidth(C3136m c3136m, Dynamic dynamic) {
            c3136m.getClass();
            c3136m.f27565h = CK1.m1160b(dynamic);
            c3136m.invalidate();
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "x")
        public void setX(C3136m c3136m, Dynamic dynamic) {
            c3136m.getClass();
            c3136m.f27563f = CK1.m1160b(dynamic);
            c3136m.invalidate();
        }

        @Override // p000.InterfaceC8755Bx1
        @InterfaceC13680wB1(name = "y")
        public void setY(C3136m c3136m, Dynamic dynamic) {
            c3136m.getClass();
            c3136m.f27564g = CK1.m1160b(dynamic);
            c3136m.invalidate();
        }
    }

    public static class PathViewManager extends RenderableViewManager<C9381Nm1> implements InterfaceC8809Cx1 {
        public static final String REACT_CLASS = "RNSVGPath";

        public PathViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGPath);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 16);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((PathViewManager) view, str);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((PathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((PathViewManager) view, num);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((PathViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((PathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((PathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((PathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((PathViewManager) view, str);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((PathViewManager) view, str);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((PathViewManager) view, str);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((PathViewManager) view, str);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((PathViewManager) view, str);
        }

        @Override // p000.InterfaceC8809Cx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((PathViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((PathViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((PathViewManager) view, f);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((PathViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((PathViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((PathViewManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((PathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((PathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((PathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((PathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((PathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((PathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((PathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((PathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((PathViewManager) view, i);
        }

        @Override // p000.InterfaceC8809Cx1
        @InterfaceC13680wB1(name = "d")
        public void setD(C9381Nm1 c9381Nm1, String str) {
            c9381Nm1.getClass();
            AbstractC0492HP.f5759s = new ArrayList();
            Path path = new Path();
            AbstractC0492HP.f5758r = path;
            if (str != null) {
                AbstractC0492HP.f5756p = str.length();
                AbstractC0492HP.f5757q = str;
                AbstractC0492HP.f5755o = 0;
                AbstractC0492HP.f5760t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                AbstractC0492HP.f5761u = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                AbstractC0492HP.f5762v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                AbstractC0492HP.f5763w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                AbstractC0492HP.f5764x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                AbstractC0492HP.f5765y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                AbstractC0492HP.f5766z = false;
                char c = ' ';
                while (AbstractC0492HP.f5755o < AbstractC0492HP.f5756p) {
                    AbstractC0492HP.m3114R();
                    int i = AbstractC0492HP.f5755o;
                    if (i >= AbstractC0492HP.f5756p) {
                        path = AbstractC0492HP.f5758r;
                    } else {
                        boolean z = true;
                        boolean z2 = c != ' ';
                        char charAt = AbstractC0492HP.f5757q.charAt(i);
                        if (!z2 && charAt != 'M' && charAt != 'm') {
                            throw new IllegalArgumentException(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(charAt), Integer.valueOf(AbstractC0492HP.f5755o), AbstractC0492HP.f5757q));
                        }
                        switch (charAt) {
                            case 'A':
                            case NATIVE_PLAY_ASSET_TYPE_VALUE:
                            case VM_TEMPLATE_CACHE_HIT_VALUE:
                            case DNS_OVER_HTTP_FLOW_VALUE:
                            case TEMP_PLACEMENT_BID_LOAD_VALUE:
                            case 'Q':
                            case EMBEDDED_BROWSER_FALLBACK_VALUE:
                            case EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE:
                            case DEEPLINK_OPEN_ATTEMPTED_VALUE:
                            case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
                            case 'a':
                            case 'c':
                            case 'h':
                            case 'l':
                            case 'm':
                            case 'q':
                            case INVALID_INDEX_URL_VALUE:
                            case GZIP_ENCODE_ERROR_VALUE:
                            case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                            case INVALID_ADS_ENDPOINT_VALUE:
                                AbstractC0492HP.f5755o++;
                                z = false;
                                c = charAt;
                                break;
                            default:
                                if (((charAt < '0' || charAt > '9') && charAt != '.' && charAt != '-' && charAt != '+') || !z2) {
                                    throw new IllegalArgumentException(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(charAt), Integer.valueOf(AbstractC0492HP.f5755o), AbstractC0492HP.f5757q));
                                }
                                if (c != 'Z' && c != 'z') {
                                    if (c != 'M' && c != 'm') {
                                        z = false;
                                        break;
                                    } else if (Character.isUpperCase(c)) {
                                        c = 'L';
                                        break;
                                    } else {
                                        c = 'l';
                                        break;
                                    }
                                } else {
                                    throw new IllegalArgumentException(AbstractC8323vk.m35203n("Unexpected number after 'z' (s=", AbstractC0492HP.f5757q, ")"));
                                }
                                break;
                        }
                        boolean isUpperCase = Character.isUpperCase(c);
                        switch (c) {
                            case 'A':
                                AbstractC0492HP.m3126i(AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L(), AbstractC0492HP.m3107K(), AbstractC0492HP.m3107K(), AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L());
                                break;
                            case NATIVE_PLAY_ASSET_TYPE_VALUE:
                                float m3108L = AbstractC0492HP.m3108L();
                                float m3108L2 = AbstractC0492HP.m3108L();
                                float m3108L3 = AbstractC0492HP.m3108L();
                                float m3108L4 = AbstractC0492HP.m3108L();
                                float m3108L5 = AbstractC0492HP.m3108L();
                                float m3108L6 = AbstractC0492HP.m3108L();
                                AbstractC0492HP.f5762v = m3108L3;
                                AbstractC0492HP.f5763w = m3108L4;
                                AbstractC0492HP.m3137u(m3108L, m3108L2, m3108L3, m3108L4, m3108L5, m3108L6);
                                break;
                            case VM_TEMPLATE_CACHE_HIT_VALUE:
                                AbstractC0492HP.m3102F(AbstractC0492HP.m3108L(), AbstractC0492HP.f5761u);
                                break;
                            case DNS_OVER_HTTP_FLOW_VALUE:
                                AbstractC0492HP.m3102F(AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L());
                                break;
                            case TEMP_PLACEMENT_BID_LOAD_VALUE:
                                AbstractC0492HP.m3106J(AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L());
                                break;
                            case 'Q':
                                AbstractC0492HP.m3110N(AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L());
                                break;
                            case EMBEDDED_BROWSER_FALLBACK_VALUE:
                                float m3108L7 = AbstractC0492HP.m3108L();
                                float m3108L8 = AbstractC0492HP.m3108L();
                                float m3108L9 = AbstractC0492HP.m3108L();
                                float m3108L10 = AbstractC0492HP.m3108L();
                                float f = (AbstractC0492HP.f5760t * 2.0f) - AbstractC0492HP.f5762v;
                                float f2 = (AbstractC0492HP.f5761u * 2.0f) - AbstractC0492HP.f5763w;
                                AbstractC0492HP.f5762v = m3108L7;
                                AbstractC0492HP.f5763w = m3108L8;
                                AbstractC0492HP.m3137u(f, f2, m3108L7, m3108L8, m3108L9, m3108L10);
                                break;
                            case EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE:
                                AbstractC0492HP.m3110N((AbstractC0492HP.f5760t * 2.0f) - AbstractC0492HP.f5762v, (AbstractC0492HP.f5761u * 2.0f) - AbstractC0492HP.f5763w, AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L());
                                break;
                            case DEEPLINK_OPEN_ATTEMPTED_VALUE:
                                AbstractC0492HP.m3102F(AbstractC0492HP.f5760t, AbstractC0492HP.m3108L());
                                break;
                            case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
                            case INVALID_ADS_ENDPOINT_VALUE:
                                if (AbstractC0492HP.f5766z) {
                                    AbstractC0492HP.f5760t = AbstractC0492HP.f5764x;
                                    AbstractC0492HP.f5761u = AbstractC0492HP.f5765y;
                                    AbstractC0492HP.f5766z = false;
                                    AbstractC0492HP.f5758r.close();
                                    AbstractC0492HP.f5759s.add(new C12464om1(5, new C9063Hp1[]{new C9063Hp1(AbstractC0492HP.f5760t, AbstractC0492HP.f5761u)}));
                                    break;
                                }
                                break;
                            case 'a':
                                AbstractC0492HP.m3126i(AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L(), AbstractC0492HP.m3108L(), AbstractC0492HP.m3107K(), AbstractC0492HP.m3107K(), AbstractC0492HP.m3108L() + AbstractC0492HP.f5760t, AbstractC0492HP.m3108L() + AbstractC0492HP.f5761u);
                                break;
                            case 'c':
                                float m3108L11 = AbstractC0492HP.m3108L();
                                float m3108L12 = AbstractC0492HP.m3108L();
                                float m3108L13 = AbstractC0492HP.m3108L();
                                float m3108L14 = AbstractC0492HP.m3108L();
                                float m3108L15 = AbstractC0492HP.m3108L();
                                float m3108L16 = AbstractC0492HP.m3108L();
                                float f3 = AbstractC0492HP.f5760t;
                                float f4 = m3108L11 + f3;
                                float f5 = AbstractC0492HP.f5761u;
                                float f6 = m3108L13 + f3;
                                float f7 = m3108L14 + f5;
                                AbstractC0492HP.f5762v = f6;
                                AbstractC0492HP.f5763w = f7;
                                AbstractC0492HP.m3137u(f4, m3108L12 + f5, f6, f7, m3108L15 + f3, m3108L16 + f5);
                                break;
                            case 'h':
                                AbstractC0492HP.m3102F(AbstractC0492HP.m3108L() + AbstractC0492HP.f5760t, AbstractC0492HP.f5761u + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                break;
                            case 'l':
                                AbstractC0492HP.m3102F(AbstractC0492HP.m3108L() + AbstractC0492HP.f5760t, AbstractC0492HP.m3108L() + AbstractC0492HP.f5761u);
                                break;
                            case 'm':
                                AbstractC0492HP.m3106J(AbstractC0492HP.m3108L() + AbstractC0492HP.f5760t, AbstractC0492HP.m3108L() + AbstractC0492HP.f5761u);
                                break;
                            case 'q':
                                float m3108L17 = AbstractC0492HP.m3108L();
                                float m3108L18 = AbstractC0492HP.m3108L();
                                float m3108L19 = AbstractC0492HP.m3108L();
                                float m3108L20 = AbstractC0492HP.m3108L();
                                float f8 = AbstractC0492HP.f5760t;
                                float f9 = AbstractC0492HP.f5761u;
                                AbstractC0492HP.m3110N(m3108L17 + f8, m3108L18 + f9, m3108L19 + f8, m3108L20 + f9);
                                break;
                            case INVALID_INDEX_URL_VALUE:
                                float m3108L21 = AbstractC0492HP.m3108L();
                                float m3108L22 = AbstractC0492HP.m3108L();
                                float m3108L23 = AbstractC0492HP.m3108L();
                                float m3108L24 = AbstractC0492HP.m3108L();
                                float f10 = AbstractC0492HP.f5760t;
                                float f11 = m3108L21 + f10;
                                float f12 = AbstractC0492HP.f5761u;
                                float f13 = m3108L22 + f12;
                                float f14 = (f10 * 2.0f) - AbstractC0492HP.f5762v;
                                float f15 = (f12 * 2.0f) - AbstractC0492HP.f5763w;
                                AbstractC0492HP.f5762v = f11;
                                AbstractC0492HP.f5763w = f13;
                                AbstractC0492HP.m3137u(f14, f15, f11, f13, m3108L23 + f10, m3108L24 + f12);
                                break;
                            case GZIP_ENCODE_ERROR_VALUE:
                                float m3108L25 = AbstractC0492HP.m3108L();
                                float m3108L26 = AbstractC0492HP.m3108L();
                                float f16 = AbstractC0492HP.f5760t;
                                float f17 = AbstractC0492HP.f5761u;
                                AbstractC0492HP.m3110N((f16 * 2.0f) - AbstractC0492HP.f5762v, (f17 * 2.0f) - AbstractC0492HP.f5763w, m3108L25 + f16, m3108L26 + f17);
                                break;
                            case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                                AbstractC0492HP.m3102F(AbstractC0492HP.f5760t + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC0492HP.m3108L() + AbstractC0492HP.f5761u);
                                break;
                            default:
                                throw new IllegalArgumentException(String.format("Unexpected comand '%c' (s=%s)", Character.valueOf(c), AbstractC0492HP.f5757q));
                        }
                        if (z) {
                            c = isUpperCase ? 'M' : 'm';
                        }
                    }
                }
                path = AbstractC0492HP.f5758r;
            }
            c9381Nm1.f10423a = path;
            ArrayList<C12464om1> arrayList = AbstractC0492HP.f5759s;
            c9381Nm1.elements = arrayList;
            Iterator<C12464om1> it = arrayList.iterator();
            while (it.hasNext()) {
                for (C9063Hp1 c9063Hp1 : it.next().f54267b) {
                    double d = c9063Hp1.f6001a;
                    double d2 = c9381Nm1.mScale;
                    c9063Hp1.f6001a = d * d2;
                    c9063Hp1.f6002b *= d2;
                }
            }
            c9381Nm1.invalidate();
        }
    }

    public static class PatternManager extends GroupViewManagerAbstract<C3137n> implements InterfaceC8863Dx1 {
        public static final String REACT_CLASS = "RNSVGPattern";

        public PatternManager() {
            super(VirtualViewManager.SVGClass.RNSVGPattern);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 17);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "align")
        public void setAlign(C3137n c3137n, String str) {
            c3137n.f27580p = str;
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((PatternManager) view, str);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((PatternManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((PatternManager) view, num);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((PatternManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((PatternManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((PatternManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((PatternManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((PatternManager) view, str);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((PatternManager) view, dynamic);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((PatternManager) view, dynamic);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((PatternManager) view, dynamic);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((PatternManager) view, str);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((PatternManager) view, str);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((PatternManager) view, str);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((PatternManager) view, str);
        }

        @Override // p000.InterfaceC8863Dx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((PatternManager) view, readableArray);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "meetOrSlice")
        public void setMeetOrSlice(C3137n c3137n, int i) {
            c3137n.f27581q = i;
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "minX")
        public void setMinX(C3137n c3137n, float f) {
            c3137n.f27576l = f;
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "minY")
        public void setMinY(C3137n c3137n, float f) {
            c3137n.f27577m = f;
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((PatternManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((PatternManager) view, f);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "patternContentUnits")
        public void setPatternContentUnits(C3137n c3137n, int i) {
            if (i == 0) {
                c3137n.f27575k = 1;
            } else if (i == 1) {
                c3137n.f27575k = 2;
            }
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "patternTransform")
        public void setPatternTransform(C3137n c3137n, ReadableArray readableArray) {
            if (readableArray != null) {
                float[] fArr = C3137n.f27569s;
                int m29087s0 = AbstractC6490eM.m29087s0(readableArray, fArr, c3137n.mScale);
                if (m29087s0 == 6) {
                    if (c3137n.f27582r == null) {
                        c3137n.f27582r = new Matrix();
                    }
                    c3137n.f27582r.setValues(fArr);
                } else if (m29087s0 != -1) {
                    AbstractC13498v50.m35073s("ReactNative", "RNSVG: Transform matrices must be of size 6");
                }
            } else {
                c3137n.f27582r = null;
            }
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "patternUnits")
        public void setPatternUnits(C3137n c3137n, int i) {
            if (i == 0) {
                c3137n.f27574j = 1;
            } else if (i == 1) {
                c3137n.f27574j = 2;
            }
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((PatternManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((PatternManager) view, readableArray);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((PatternManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((PatternManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((PatternManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((PatternManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((PatternManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((PatternManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((PatternManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((PatternManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((PatternManager) view, dynamic);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "vbHeight")
        public void setVbHeight(C3137n c3137n, float f) {
            c3137n.f27579o = f;
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "vbWidth")
        public void setVbWidth(C3137n c3137n, float f) {
            c3137n.f27578n = f;
            c3137n.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((PatternManager) view, i);
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "height")
        public void setHeight(C3137n c3137n, Dynamic dynamic) {
            c3137n.getClass();
            c3137n.f27573i = CK1.m1160b(dynamic);
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "width")
        public void setWidth(C3137n c3137n, Dynamic dynamic) {
            c3137n.getClass();
            c3137n.f27572h = CK1.m1160b(dynamic);
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "x")
        public void setX(C3137n c3137n, Dynamic dynamic) {
            c3137n.getClass();
            c3137n.f27570f = CK1.m1160b(dynamic);
            c3137n.invalidate();
        }

        @Override // p000.InterfaceC8863Dx1
        @InterfaceC13680wB1(name = "y")
        public void setY(C3137n c3137n, Dynamic dynamic) {
            c3137n.getClass();
            c3137n.f27571g = CK1.m1160b(dynamic);
            c3137n.invalidate();
        }
    }

    public static class RadialGradientManager extends VirtualViewManager<C3138o> implements InterfaceC8917Ex1 {
        public static final String REACT_CLASS = "RNSVGRadialGradient";

        public RadialGradientManager() {
            super(VirtualViewManager.SVGClass.RNSVGRadialGradient);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 18);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((RadialGradientManager) view, str);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((RadialGradientManager) view, i);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((RadialGradientManager) view, str);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "gradient")
        public void setGradient(C3138o c3138o, ReadableArray readableArray) {
            c3138o.f27590g = readableArray;
            c3138o.invalidate();
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "gradientTransform")
        public void setGradientTransform(C3138o c3138o, ReadableArray readableArray) {
            if (readableArray != null) {
                float[] fArr = C3138o.f27583j;
                int m29087s0 = AbstractC6490eM.m29087s0(readableArray, fArr, c3138o.mScale);
                if (m29087s0 == 6) {
                    if (c3138o.f27592i == null) {
                        c3138o.f27592i = new Matrix();
                    }
                    c3138o.f27592i.setValues(fArr);
                } else if (m29087s0 != -1) {
                    AbstractC13498v50.m35073s("ReactNative", "RNSVG: Transform matrices must be of size 6");
                }
            } else {
                c3138o.f27592i = null;
            }
            c3138o.invalidate();
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "gradientUnits")
        public void setGradientUnits(C3138o c3138o, int i) {
            if (i == 0) {
                c3138o.f27591h = 1;
            } else if (i == 1) {
                c3138o.f27591h = 2;
            }
            c3138o.invalidate();
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((RadialGradientManager) view, str);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((RadialGradientManager) view, str);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((RadialGradientManager) view, str);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((RadialGradientManager) view, str);
        }

        @Override // p000.InterfaceC8917Ex1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((RadialGradientManager) view, readableArray);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((RadialGradientManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((RadialGradientManager) view, f);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((RadialGradientManager) view, str);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((RadialGradientManager) view, z);
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "cx")
        public void setCx(C3138o c3138o, Dynamic dynamic) {
            c3138o.getClass();
            c3138o.f27588e = CK1.m1160b(dynamic);
            c3138o.invalidate();
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "cy")
        public void setCy(C3138o c3138o, Dynamic dynamic) {
            c3138o.getClass();
            c3138o.f27589f = CK1.m1160b(dynamic);
            c3138o.invalidate();
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "fx")
        public void setFx(C3138o c3138o, Dynamic dynamic) {
            c3138o.getClass();
            c3138o.f27584a = CK1.m1160b(dynamic);
            c3138o.invalidate();
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "fy")
        public void setFy(C3138o c3138o, Dynamic dynamic) {
            c3138o.getClass();
            c3138o.f27585b = CK1.m1160b(dynamic);
            c3138o.invalidate();
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "rx")
        public void setRx(C3138o c3138o, Dynamic dynamic) {
            c3138o.getClass();
            c3138o.f27586c = CK1.m1160b(dynamic);
            c3138o.invalidate();
        }

        @Override // p000.InterfaceC8917Ex1
        @InterfaceC13680wB1(name = "ry")
        public void setRy(C3138o c3138o, Dynamic dynamic) {
            c3138o.getClass();
            c3138o.f27587d = CK1.m1160b(dynamic);
            c3138o.invalidate();
        }
    }

    public static class RectViewManager extends RenderableViewManager<C3139p> implements InterfaceC8971Fx1 {
        public static final String REACT_CLASS = "RNSVGRect";

        public RectViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGRect);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 19);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((RectViewManager) view, str);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((RectViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RectViewManager) view, num);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((RectViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RectViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RectViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RectViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RectViewManager) view, str);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((RectViewManager) view, str);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((RectViewManager) view, str);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((RectViewManager) view, str);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((RectViewManager) view, str);
        }

        @Override // p000.InterfaceC8971Fx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((RectViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((RectViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((RectViewManager) view, f);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((RectViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RectViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((RectViewManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RectViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RectViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RectViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RectViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RectViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RectViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RectViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RectViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RectViewManager) view, i);
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "height")
        public void setHeight(C3139p c3139p, Dynamic dynamic) {
            c3139p.getClass();
            c3139p.f27596d = CK1.m1160b(dynamic);
            c3139p.invalidate();
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "rx")
        public void setRx(C3139p c3139p, Dynamic dynamic) {
            c3139p.getClass();
            c3139p.f27597e = CK1.m1160b(dynamic);
            c3139p.invalidate();
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "ry")
        public void setRy(C3139p c3139p, Dynamic dynamic) {
            c3139p.getClass();
            c3139p.f27598f = CK1.m1160b(dynamic);
            c3139p.invalidate();
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "width")
        public void setWidth(C3139p c3139p, Dynamic dynamic) {
            c3139p.getClass();
            c3139p.f27595c = CK1.m1160b(dynamic);
            c3139p.invalidate();
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "x")
        public void setX(C3139p c3139p, Dynamic dynamic) {
            c3139p.getClass();
            c3139p.f27593a = CK1.m1160b(dynamic);
            c3139p.invalidate();
        }

        @Override // p000.InterfaceC8971Fx1
        @InterfaceC13680wB1(name = "y")
        public void setY(C3139p c3139p, Dynamic dynamic) {
            c3139p.getClass();
            c3139p.f27594b = CK1.m1160b(dynamic);
            c3139p.invalidate();
        }
    }

    public static class SymbolManager extends GroupViewManagerAbstract<C3118X> implements InterfaceC9079Hx1 {
        public static final String REACT_CLASS = "RNSVGSymbol";

        public SymbolManager() {
            super(VirtualViewManager.SVGClass.RNSVGSymbol);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 21);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "align")
        public void setAlign(C3118X c3118x, String str) {
            c3118x.f27475j = str;
            c3118x.invalidate();
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((SymbolManager) view, str);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((SymbolManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((SymbolManager) view, num);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((SymbolManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((SymbolManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((SymbolManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((SymbolManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((SymbolManager) view, str);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((SymbolManager) view, dynamic);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((SymbolManager) view, dynamic);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((SymbolManager) view, dynamic);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((SymbolManager) view, str);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((SymbolManager) view, str);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((SymbolManager) view, str);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((SymbolManager) view, str);
        }

        @Override // p000.InterfaceC9079Hx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((SymbolManager) view, readableArray);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "meetOrSlice")
        public void setMeetOrSlice(C3118X c3118x, int i) {
            c3118x.f27476k = i;
            c3118x.invalidate();
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "minX")
        public void setMinX(C3118X c3118x, float f) {
            c3118x.f27471f = f;
            c3118x.invalidate();
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "minY")
        public void setMinY(C3118X c3118x, float f) {
            c3118x.f27472g = f;
            c3118x.invalidate();
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((SymbolManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((SymbolManager) view, f);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((SymbolManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((SymbolManager) view, readableArray);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((SymbolManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((SymbolManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((SymbolManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((SymbolManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((SymbolManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((SymbolManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((SymbolManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((SymbolManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((SymbolManager) view, dynamic);
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "vbHeight")
        public void setVbHeight(C3118X c3118x, float f) {
            c3118x.f27474i = f;
            c3118x.invalidate();
        }

        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "vbWidth")
        public void setVbWidth(C3118X c3118x, float f) {
            c3118x.f27473h = f;
            c3118x.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9079Hx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((SymbolManager) view, i);
        }
    }

    public static class TextPathViewManager extends TextViewManagerAbstract<C12534p92> implements InterfaceC9241Kx1 {
        public static final String REACT_CLASS = "RNSVGTextPath";

        public TextPathViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGTextPath);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 24);
        }

        @Override // com.horcrux.svg.RenderableViewManager.TextViewManagerAbstract, com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC9241Kx1
        public /* bridge */ /* synthetic */ void setAlignmentBaseline(View view, String str) {
            super.setAlignmentBaseline((TextPathViewManager) view, str);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "baselineShift")
        public /* bridge */ /* synthetic */ void setBaselineShift(View view, Dynamic dynamic) {
            super.setBaselineShift((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((TextPathViewManager) view, str);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((TextPathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((TextPathViewManager) view, num);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((TextPathViewManager) view, str);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "dx")
        public /* bridge */ /* synthetic */ void setDx(View view, Dynamic dynamic) {
            super.setDx((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "dy")
        public /* bridge */ /* synthetic */ void setDy(View view, Dynamic dynamic) {
            super.setDy((TextPathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((TextPathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((TextPathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((TextPathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((TextPathViewManager) view, str);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "href")
        public void setHref(C12534p92 c12534p92, String str) {
            c12534p92.f54613q = str;
            c12534p92.invalidate();
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "inlineSize")
        public /* bridge */ /* synthetic */ void setInlineSize(View view, Dynamic dynamic) {
            super.setInlineSize((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "lengthAdjust")
        public /* bridge */ /* synthetic */ void setLengthAdjust(View view, String str) {
            super.setLengthAdjust((TextPathViewManager) view, str);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((TextPathViewManager) view, str);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((TextPathViewManager) view, str);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((TextPathViewManager) view, str);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((TextPathViewManager) view, str);
        }

        @Override // p000.InterfaceC9241Kx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((TextPathViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((TextPathViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((TextPathViewManager) view, f);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((TextPathViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((TextPathViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((TextPathViewManager) view, z);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "rotate")
        public /* bridge */ /* synthetic */ void setRotate(View view, Dynamic dynamic) {
            super.setRotate((TextPathViewManager) view, dynamic);
        }

        @InterfaceC13680wB1(name = "midLine")
        public void setSharp(C12534p92 c12534p92, String str) {
            c12534p92.getClass();
            c12534p92.f54615s = AbstractC13186t92.m34604v(str);
            c12534p92.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((TextPathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((TextPathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((TextPathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((TextPathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((TextPathViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((TextPathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((TextPathViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "textLength")
        public /* bridge */ /* synthetic */ void setTextLength(View view, Dynamic dynamic) {
            super.setTextLength((TextPathViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((TextPathViewManager) view, i);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "verticalAlign")
        public /* bridge */ /* synthetic */ void setVerticalAlign(View view, Dynamic dynamic) {
            super.setVerticalAlign((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((TextPathViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9241Kx1
        public void setMidLine(C12534p92 c12534p92, String str) {
            c12534p92.getClass();
            c12534p92.f54615s = AbstractC13186t92.m34604v(str);
            c12534p92.invalidate();
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "side")
        public void setSide(C12534p92 c12534p92, String str) {
            int i;
            c12534p92.getClass();
            if (str == null) {
                throw new NullPointerException("Name is null");
            }
            if (str.equals("left")) {
                i = 1;
            } else {
                if (!str.equals("right")) {
                    throw new IllegalArgumentException("No enum constant com.horcrux.svg.TextProperties.TextPathSide.".concat(str));
                }
                i = 2;
            }
            c12534p92.f54614r = i;
            c12534p92.invalidate();
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "spacing")
        public void setSpacing(C12534p92 c12534p92, String str) {
            c12534p92.getClass();
            if (str == null) {
                throw new NullPointerException("Name is null");
            }
            if (!str.equals("auto") && !str.equals("exact")) {
                throw new IllegalArgumentException("No enum constant com.horcrux.svg.TextProperties.TextPathSpacing.".concat(str));
            }
            c12534p92.invalidate();
        }

        @Override // p000.InterfaceC9241Kx1
        @InterfaceC13680wB1(name = "startOffset")
        public void setStartOffset(C12534p92 c12534p92, Dynamic dynamic) {
            c12534p92.getClass();
            c12534p92.f54616t = CK1.m1160b(dynamic);
            c12534p92.invalidate();
        }

        @Override // com.horcrux.svg.RenderableViewManager.TextViewManagerAbstract
        @InterfaceC13680wB1(name = "method")
        public void setMethod(C12534p92 c12534p92, String str) {
            c12534p92.mo16832s(str);
        }

        public TextPathViewManager(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 24);
        }
    }

    public static class TextViewManagerAbstract<K extends C3120Z> extends GroupViewManagerAbstract<K> {
        public TextViewManagerAbstract(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        public void setAlignmentBaseline(K k, String str) {
            k.mo16832s(str);
        }

        @InterfaceC13680wB1(name = "baselineShift")
        public void setBaselineShift(K k, Dynamic dynamic) {
            k.getClass();
            k.f27485h = CK1.m1161c(dynamic);
            k.invalidate();
        }

        @InterfaceC13680wB1(name = "dx")
        public void setDx(K k, Dynamic dynamic) {
            k.getClass();
            k.f27491n = CK1.m1159a(dynamic);
            k.invalidate();
        }

        @InterfaceC13680wB1(name = "dy")
        public void setDy(K k, Dynamic dynamic) {
            k.getClass();
            k.f27492o = CK1.m1159a(dynamic);
            k.invalidate();
        }

        @InterfaceC13680wB1(name = "inlineSize")
        public void setInlineSize(K k, Dynamic dynamic) {
            k.getClass();
            k.f27483f = CK1.m1160b(dynamic);
            k.invalidate();
        }

        @InterfaceC13680wB1(name = "lengthAdjust")
        public void setLengthAdjust(K k, String str) {
            int i;
            k.getClass();
            if (str == null) {
                throw new NullPointerException("Name is null");
            }
            if (str.equals("spacing")) {
                i = 1;
            } else {
                if (!str.equals("spacingAndGlyphs")) {
                    throw new IllegalArgumentException("No enum constant com.horcrux.svg.TextProperties.TextLengthAdjust.".concat(str));
                }
                i = 2;
            }
            k.f27486i = i;
            k.invalidate();
        }

        @InterfaceC13680wB1(name = "alignmentBaseline")
        public void setMethod(K k, String str) {
            k.mo16832s(str);
        }

        @InterfaceC13680wB1(name = "rotate")
        public void setRotate(K k, Dynamic dynamic) {
            k.getClass();
            k.f27490m = CK1.m1159a(dynamic);
            k.invalidate();
        }

        @InterfaceC13680wB1(name = "textLength")
        public void setTextLength(K k, Dynamic dynamic) {
            k.getClass();
            k.f27484g = CK1.m1160b(dynamic);
            k.invalidate();
        }

        @InterfaceC13680wB1(name = "verticalAlign")
        public void setVerticalAlign(K k, Dynamic dynamic) {
            k.getClass();
            String m1161c = CK1.m1161c(dynamic);
            if (m1161c != null) {
                String trim = m1161c.trim();
                int lastIndexOf = trim.lastIndexOf(32);
                try {
                    k.f27487j = EnumC12860r92.m33771a(trim.substring(lastIndexOf));
                } catch (IllegalArgumentException unused) {
                    k.f27487j = EnumC12860r92.baseline;
                }
                try {
                    k.f27485h = trim.substring(0, lastIndexOf);
                } catch (IndexOutOfBoundsException unused2) {
                    k.f27485h = null;
                }
            } else {
                k.f27487j = EnumC12860r92.baseline;
                k.f27485h = null;
            }
            k.invalidate();
        }

        @InterfaceC13680wB1(name = "x")
        public void setX(K k, Dynamic dynamic) {
            k.getClass();
            k.f27488k = CK1.m1159a(dynamic);
            k.invalidate();
        }

        @InterfaceC13680wB1(name = "y")
        public void setY(K k, Dynamic dynamic) {
            k.getClass();
            k.f27489l = CK1.m1159a(dynamic);
            k.invalidate();
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract
        @InterfaceC13680wB1(name = "font")
        public void setFont(K k, Dynamic dynamic) {
            k.getClass();
            if (dynamic.getType() == ReadableType.Map) {
                k.f27522a = dynamic.asMap();
            } else {
                k.f27522a = null;
            }
            k.invalidate();
        }
    }

    public static class UseViewManager extends RenderableViewManager<C3122a0> implements InterfaceC9295Lx1 {
        public static final String REACT_CLASS = "RNSVGUse";

        public UseViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGUse);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 25);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((UseViewManager) view, str);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((UseViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((UseViewManager) view, num);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((UseViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((UseViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((UseViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((UseViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((UseViewManager) view, str);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "href")
        public void setHref(C3122a0 c3122a0, String str) {
            c3122a0.f27497a = str;
            c3122a0.invalidate();
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((UseViewManager) view, str);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((UseViewManager) view, str);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((UseViewManager) view, str);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((UseViewManager) view, str);
        }

        @Override // p000.InterfaceC9295Lx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((UseViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((UseViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((UseViewManager) view, f);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((UseViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((UseViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((UseViewManager) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((UseViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((UseViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((UseViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((UseViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((UseViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((UseViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((UseViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((UseViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((UseViewManager) view, i);
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "height")
        public void setHeight(C3122a0 c3122a0, Dynamic dynamic) {
            c3122a0.getClass();
            c3122a0.f27501e = CK1.m1160b(dynamic);
            c3122a0.invalidate();
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "width")
        public void setWidth(C3122a0 c3122a0, Dynamic dynamic) {
            c3122a0.getClass();
            c3122a0.f27500d = CK1.m1160b(dynamic);
            c3122a0.invalidate();
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "x")
        public void setX(C3122a0 c3122a0, Dynamic dynamic) {
            c3122a0.getClass();
            c3122a0.f27498b = CK1.m1160b(dynamic);
            c3122a0.invalidate();
        }

        @Override // p000.InterfaceC9295Lx1
        @InterfaceC13680wB1(name = "y")
        public void setY(C3122a0 c3122a0, Dynamic dynamic) {
            c3122a0.getClass();
            c3122a0.f27499c = CK1.m1160b(dynamic);
            c3122a0.invalidate();
        }
    }

    public RenderableViewManager(VirtualViewManager.SVGClass sVGClass) {
        super(sVGClass);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put(SvgOnLayoutEvent.EVENT_NAME, AbstractC10369bv2.m10765B("registrationName", "onSvgLayout"));
        return hashMap;
    }

    @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
    public void setColor(T t, Integer num) {
        t.setCurrentColor(num);
    }

    @InterfaceC13680wB1(name = "fill")
    public void setFill(T t, Dynamic dynamic) {
        t.setFill(dynamic);
    }

    @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
    public void setFillOpacity(T t, float f) {
        t.setFillOpacity(f);
    }

    @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
    public void setFillRule(T t, int i) {
        t.setFillRule(i);
    }

    @InterfaceC13680wB1(name = "filter")
    public void setFilter(T t, String str) {
        t.setFilter(str);
    }

    @InterfaceC13680wB1(name = "propList")
    public void setPropList(T t, ReadableArray readableArray) {
        t.setPropList(readableArray);
    }

    @InterfaceC13680wB1(name = "stroke")
    public void setStroke(T t, Dynamic dynamic) {
        t.setStroke(dynamic);
    }

    @InterfaceC13680wB1(name = "strokeDasharray")
    public void setStrokeDasharray(T t, Dynamic dynamic) {
        t.setStrokeDasharray(dynamic);
    }

    @InterfaceC13680wB1(name = "strokeDashoffset")
    public void setStrokeDashoffset(T t, float f) {
        t.setStrokeDashoffset(f);
    }

    @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
    public void setStrokeLinecap(T t, int i) {
        t.setStrokeLinecap(i);
    }

    @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
    public void setStrokeLinejoin(T t, int i) {
        t.setStrokeLinejoin(i);
    }

    @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
    public void setStrokeMiterlimit(T t, float f) {
        t.setStrokeMiterlimit(f);
    }

    @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
    public void setStrokeOpacity(T t, float f) {
        t.setStrokeOpacity(f);
    }

    @InterfaceC13680wB1(name = "strokeWidth")
    public void setStrokeWidth(T t, Dynamic dynamic) {
        t.setStrokeWidth(dynamic);
    }

    @InterfaceC13680wB1(name = "vectorEffect")
    public void setVectorEffect(T t, int i) {
        t.setVectorEffect(i);
    }

    public void setFill(T t, ReadableMap readableMap) {
        t.setFill(readableMap);
    }

    public void setStroke(T t, ReadableMap readableMap) {
        t.setStroke(readableMap);
    }

    public static class TSpanViewManager extends TextViewManagerAbstract<C3119Y> implements InterfaceC9133Ix1 {
        public static final String REACT_CLASS = "RNSVGTSpan";

        public TSpanViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGTSpan);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 22);
        }

        @Override // com.horcrux.svg.RenderableViewManager.TextViewManagerAbstract, com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC9133Ix1
        public /* bridge */ /* synthetic */ void setAlignmentBaseline(View view, String str) {
            super.setAlignmentBaseline((TSpanViewManager) view, str);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "baselineShift")
        public /* bridge */ /* synthetic */ void setBaselineShift(View view, Dynamic dynamic) {
            super.setBaselineShift((TSpanViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((TSpanViewManager) view, str);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((TSpanViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((TSpanViewManager) view, num);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "content")
        public void setContent(C3119Y c3119y, String str) {
            c3119y.f27478r = str;
            c3119y.invalidate();
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((TSpanViewManager) view, str);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "dx")
        public /* bridge */ /* synthetic */ void setDx(View view, Dynamic dynamic) {
            super.setDx((TSpanViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "dy")
        public /* bridge */ /* synthetic */ void setDy(View view, Dynamic dynamic) {
            super.setDy((TSpanViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((TSpanViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((TSpanViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((TSpanViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((TSpanViewManager) view, str);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((TSpanViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((TSpanViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((TSpanViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "inlineSize")
        public /* bridge */ /* synthetic */ void setInlineSize(View view, Dynamic dynamic) {
            super.setInlineSize((TSpanViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "lengthAdjust")
        public /* bridge */ /* synthetic */ void setLengthAdjust(View view, String str) {
            super.setLengthAdjust((TSpanViewManager) view, str);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((TSpanViewManager) view, str);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((TSpanViewManager) view, str);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((TSpanViewManager) view, str);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((TSpanViewManager) view, str);
        }

        @Override // p000.InterfaceC9133Ix1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((TSpanViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((TSpanViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((TSpanViewManager) view, f);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((TSpanViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((TSpanViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((TSpanViewManager) view, z);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "rotate")
        public /* bridge */ /* synthetic */ void setRotate(View view, Dynamic dynamic) {
            super.setRotate((TSpanViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((TSpanViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((TSpanViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((TSpanViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((TSpanViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((TSpanViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((TSpanViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((TSpanViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((TSpanViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "textLength")
        public /* bridge */ /* synthetic */ void setTextLength(View view, Dynamic dynamic) {
            super.setTextLength((TSpanViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((TSpanViewManager) view, i);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "verticalAlign")
        public /* bridge */ /* synthetic */ void setVerticalAlign(View view, Dynamic dynamic) {
            super.setVerticalAlign((TSpanViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((TSpanViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9133Ix1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((TSpanViewManager) view, dynamic);
        }

        public TSpanViewManager(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 22);
        }
    }

    public static class TextViewManager extends TextViewManagerAbstract<C3120Z> implements InterfaceC9187Jx1 {
        public static final String REACT_CLASS = "RNSVGText";

        public TextViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGText);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 23);
        }

        @Override // com.horcrux.svg.RenderableViewManager.TextViewManagerAbstract, com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // p000.InterfaceC9187Jx1
        public /* bridge */ /* synthetic */ void setAlignmentBaseline(View view, String str) {
            super.setAlignmentBaseline((TextViewManager) view, str);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "baselineShift")
        public /* bridge */ /* synthetic */ void setBaselineShift(View view, Dynamic dynamic) {
            super.setBaselineShift((TextViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((TextViewManager) view, str);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((TextViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((TextViewManager) view, num);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((TextViewManager) view, str);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "dx")
        public /* bridge */ /* synthetic */ void setDx(View view, Dynamic dynamic) {
            super.setDx((TextViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "dy")
        public /* bridge */ /* synthetic */ void setDy(View view, Dynamic dynamic) {
            super.setDy((TextViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((TextViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((TextViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((TextViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((TextViewManager) view, str);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((TextViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((TextViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((TextViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "inlineSize")
        public /* bridge */ /* synthetic */ void setInlineSize(View view, Dynamic dynamic) {
            super.setInlineSize((TextViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "lengthAdjust")
        public /* bridge */ /* synthetic */ void setLengthAdjust(View view, String str) {
            super.setLengthAdjust((TextViewManager) view, str);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((TextViewManager) view, str);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((TextViewManager) view, str);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((TextViewManager) view, str);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((TextViewManager) view, str);
        }

        @Override // p000.InterfaceC9187Jx1
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((TextViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "name")
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((TextViewManager) view, str);
        }

        @Override // com.facebook.react.uimanager.BaseViewManager
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((TextViewManager) view, f);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((TextViewManager) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((TextViewManager) view, readableArray);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((TextViewManager) view, z);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "rotate")
        public /* bridge */ /* synthetic */ void setRotate(View view, Dynamic dynamic) {
            super.setRotate((TextViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((TextViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((TextViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((TextViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((TextViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((TextViewManager) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((TextViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((TextViewManager) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((TextViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "textLength")
        public /* bridge */ /* synthetic */ void setTextLength(View view, Dynamic dynamic) {
            super.setTextLength((TextViewManager) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((TextViewManager) view, i);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "verticalAlign")
        public /* bridge */ /* synthetic */ void setVerticalAlign(View view, Dynamic dynamic) {
            super.setVerticalAlign((TextViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((TextViewManager) view, dynamic);
        }

        @Override // p000.InterfaceC9187Jx1
        @InterfaceC13680wB1(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((TextViewManager) view, dynamic);
        }

        public TextViewManager(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
            ((VirtualViewManager) this).mDelegate = new C11842kx1(this, 23);
        }
    }
}
