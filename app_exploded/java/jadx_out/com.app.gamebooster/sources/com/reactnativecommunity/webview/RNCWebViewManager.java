package com.reactnativecommunity.webview;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC12002lw1;
import p000.AbstractC13621vr2;
import p000.AbstractC6595fw;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C0305Ee;
import p000.C10861ew1;
import p000.C12088mV0;
import p000.C12657pw1;
import p000.C13146sw1;
import p000.C13309tw1;
import p000.C13472uw1;
import p000.C13750wg1;
import p000.C7720n9;
import p000.C8699Aw1;
import p000.CU1;
import p000.E12;
import p000.EnumC13543vN1;
import p000.InterfaceC12820qw1;
import p000.InterfaceC13635vw1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.Or2;
import p000.Rr2;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = RNCWebViewManager.NAME)
@Metadata(m32049d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u0006\n\u0002\b&\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u0000 ¤\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002¥\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u001d\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u001e\u0010\u001aJ!\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b!\u0010 J!\u0010#\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b%\u0010\u001aJ!\u0010&\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b&\u0010 J\u001f\u0010'\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b'\u0010\u001aJ!\u0010(\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b(\u0010 J\u001f\u0010)\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b)\u0010\u001aJ\u001f\u0010*\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b*\u0010\u001aJ\u001f\u0010+\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b+\u0010\u001aJ\u001f\u0010,\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b,\u0010\u001aJ!\u0010-\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b-\u0010 J!\u0010.\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b.\u0010 J\u001f\u0010/\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b/\u0010\u001aJ\u001f\u00100\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b0\u0010\u001aJ!\u00101\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b1\u0010 J\u001f\u00102\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b2\u0010\u001aJ\u001f\u00103\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b3\u0010\u001aJ!\u00104\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b4\u0010 J\u001f\u00105\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b5\u0010\u001aJ\u001f\u00106\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b6\u0010\u001aJ!\u00108\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u000107H\u0017¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u000107H\u0017¢\u0006\u0004\b:\u00109J\u001f\u0010;\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b;\u0010\u001aJ!\u0010<\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b<\u0010 J\u001f\u0010>\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020=H\u0017¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b@\u0010 J\u001f\u0010A\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bA\u0010\u001aJ!\u0010B\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\bB\u0010 J\u001f\u0010C\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bC\u0010\u001aJ\u001f\u0010D\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bD\u0010\u001aJ\u001f\u0010E\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bE\u0010\u001aJ\u001f\u0010F\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bF\u0010\u001aJ\u001f\u0010G\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bG\u0010\u001aJ\u001f\u0010H\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bH\u0010\u001aJ\u001f\u0010I\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bI\u0010\u001aJ!\u0010J\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\bJ\u0010$J\u001f\u0010K\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020=H\u0017¢\u0006\u0004\bK\u0010?J\u001f\u0010L\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bL\u0010\u001aJ\u001f\u0010M\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bM\u0010\u001aJ\u001f\u0010N\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\bN\u0010\u001aJ!\u0010O\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\bO\u0010 J!\u0010P\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bP\u0010 J\u001f\u0010Q\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bQ\u0010\u001aJ\u001f\u0010R\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bR\u0010\u001aJ\u001f\u0010S\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bS\u0010\u001aJ\u001f\u0010T\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bT\u0010\u001aJ\u001f\u0010U\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bU\u0010\u001aJ\u001f\u0010V\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bV\u0010\u001aJ\u001f\u0010W\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bW\u0010\u001aJ\u001f\u0010X\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bX\u0010\u001aJ\u001f\u0010Y\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bY\u0010\u001aJ!\u0010Z\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\bZ\u0010$J!\u0010[\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b[\u0010 J!\u0010\\\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\\\u0010 J!\u0010]\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b]\u00109J\u001f\u0010_\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020^H\u0016¢\u0006\u0004\b_\u0010`J\u001f\u0010a\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\ba\u0010\u001aJ\u001f\u0010b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bb\u0010\u001aJ\u001f\u0010c\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bc\u0010\u001aJ\u001f\u0010d\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bd\u0010\u001aJ\u001f\u0010e\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\be\u0010\u001aJ\u001f\u0010f\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bf\u0010\u001aJ\u001f\u0010g\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bg\u0010\u001aJ\u001f\u0010h\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bh\u0010\u001aJ!\u0010i\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bi\u0010 J\u001f\u0010j\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bj\u0010\u001aJ\u001f\u0010k\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bk\u0010\u001aJ\u001f\u0010l\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bl\u0010\u001aJ\u001f\u0010m\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bm\u0010\u001aJ\u001f\u0010n\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bn\u0010\u001aJ\u001f\u0010o\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bo\u0010\u001aJ!\u0010p\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bp\u0010 J\u001f\u0010q\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bq\u0010\u001aJ\u0017\u0010r\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010t\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\bt\u0010sJ\u0017\u0010u\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\bu\u0010sJ\u0017\u0010v\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\bv\u0010sJ\u001f\u0010x\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010w\u001a\u00020\tH\u0016¢\u0006\u0004\bx\u0010 J\u0017\u0010y\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\by\u0010sJ\u001f\u0010{\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010z\u001a\u00020\tH\u0016¢\u0006\u0004\b{\u0010 J\u001f\u0010}\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010|\u001a\u00020\tH\u0016¢\u0006\u0004\b}\u0010 J\u0017\u0010~\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b~\u0010sJ!\u0010\u0080\u0001\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u007f\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u001aJ\u0019\u0010\u0081\u0001\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0005\b\u0081\u0001\u0010sJ#\u0010\u0083\u0001\u001a\u00020\u00182\u0007\u0010\u0082\u0001\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\"\u0010\u0087\u0001\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0005\u0012\u00030\u0086\u0001\u0018\u00010\u0085\u0001H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0019\u0010\u0089\u0001\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0005\b\u0089\u0001\u0010sJ\u0019\u0010\u008a\u0001\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0005\b\u008a\u0001\u0010sJ\u001a\u0010\u008b\u0001\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008e\u0001\u001a\u00020\u00182\u0007\u0010\u008d\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u008e\u0001\u0010sJ\u0013\u0010\u008f\u0001\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0005\b\u008f\u0001\u0010\u000bJ\u0013\u0010\u0090\u0001\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0005\b\u0090\u0001\u0010\u000bJ%\u0010\u0092\u0001\u001a\u00020\u00182\u0007\u0010\u008d\u0001\u001a\u00020\u00022\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0005\b\u0092\u0001\u0010$R\u0017\u0010\u0093\u0001\u001a\u00020\t8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001d\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009b\u0001R\u001b\u0010\u009d\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0094\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0094\u0001R\u0019\u0010\u009f\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009b\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010\u0094\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u0094\u0001¨\u0006¦\u0001"}, m32050d2 = {"Lcom/reactnativecommunity/webview/RNCWebViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LAw1;", "Lvw1;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "Lpw1;", "createRNCWebViewInstance", "(LS92;)Lpw1;", "createViewInstance", "(LS92;)LAw1;", "webView", "(LS92;Lpw1;)LAw1;", AdaptyUiEventListener.VIEW, "", "value", "LTi2;", "setAllowFileAccess", "(LAw1;Z)V", "setAllowFileAccessFromFileURLs", "setAllowUniversalAccessFromFileURLs", "setAllowsFullscreenVideo", "setAllowsProtectedMedia", "setAndroidLayerType", "(LAw1;Ljava/lang/String;)V", "setApplicationNameForUserAgent", "Lcom/facebook/react/bridge/ReadableMap;", "setBasicAuthCredential", "(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V", "setCacheEnabled", "setCacheMode", "setDomStorageEnabled", "setDownloadingMessage", "setForceDarkOn", "setGeolocationEnabled", "setHasOnScroll", "setIncognito", "setInjectedJavaScript", "setInjectedJavaScriptBeforeContentLoaded", "setInjectedJavaScriptForMainFrameOnly", "setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly", "setInjectedJavaScriptObject", "setJavaScriptCanOpenWindowsAutomatically", "setJavaScriptEnabled", "setLackPermissionToDownloadMessage", "setHasOnOpenWindowEvent", "setMediaPlaybackRequiresUserAction", "Lcom/facebook/react/bridge/ReadableArray;", "setMenuItems", "(LAw1;Lcom/facebook/react/bridge/ReadableArray;)V", "setSuppressMenuItems", "setMessagingEnabled", "setMessagingModuleName", "", "setMinimumFontSize", "(LAw1;I)V", "setMixedContentMode", "setNestedScrollEnabled", "setOverScrollMode", "setSaveFormDataDisabled", "setScalesPageToFit", "setSetBuiltInZoomControls", "setSetDisplayZoomControls", "setSetSupportMultipleWindows", "setShowsHorizontalScrollIndicator", "setShowsVerticalScrollIndicator", "setNewSource", "setTextZoom", "setThirdPartyCookiesEnabled", "setWebviewDebuggingEnabled", "setPaymentRequestEnabled", "setUserAgent", "setAllowingReadAccessToURL", "setAllowsBackForwardNavigationGestures", "setAllowsInlineMediaPlayback", "setAllowsPictureInPictureMediaPlayback", "setAllowsAirPlayForMediaPlayback", "setAllowsLinkPreview", "setAutomaticallyAdjustContentInsets", "setAutomaticallyAdjustsScrollIndicatorInsets", "setAutoManageStatusBarEnabled", "setBounces", "setContentInset", "setContentInsetAdjustmentBehavior", "setContentMode", "setDataDetectorTypes", "", "setDecelerationRate", "(LAw1;D)V", "setDirectionalLockEnabled", "setEnableApplePay", "setHideKeyboardAccessoryView", "setKeyboardDisplayRequiresUserAction", "setPagingEnabled", "setPullToRefreshEnabled", "setRefreshControlLightMode", "setRemoveIosKeyboardObserver", "setIndicatorStyle", "setScrollEnabled", "setSharedCookiesEnabled", "setUseSharedProcessPool", "setLimitsNavigationsToAppBoundDomains", "setTextInteractionEnabled", "setHasOnFileDownload", "setMediaCapturePermissionGrantType", "setFraudulentWebsiteWarningEnabled", "goBack", "(LAw1;)V", "goForward", "reload", "stopLoading", "javascript", "injectJavaScript", "requestFocus", "data", "postMessage", "url", "loadUrl", "clearFormData", "includeDiskFiles", "clearCache", "clearHistory", "reactContext", "addEventEmitters", "(LS92;LAw1;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "onDropViewInstance", "setupWebChromeClient", "(Lpw1;)V", "viewWrapper", "setUserAgentString", "getDownloadingMessageOrDefault", "getLackPermissionToDownloadMessageOrDefault", "source", "loadSource", "TAG", "Ljava/lang/String;", "mDelegate", "LUn2;", "Lqw1;", "mWebViewConfig", "Lqw1;", "mAllowsFullscreenVideo", "Z", "mAllowsProtectedMedia", "mDownloadingMessage", "mLackPermissionToDownloadMessage", "mHasOnOpenWindowEvent", "mPendingSource", "Lcom/facebook/react/bridge/ReadableMap;", "mUserAgent", "mUserAgentWithApplicationName", "Companion", "sw1", "react-native-webview_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class RNCWebViewManager extends ViewGroupManager<C8699Aw1> implements InterfaceC13635vw1 {
    private static final String BLANK_URL = "about:blank";
    public static final C13146sw1 Companion = new C13146sw1();
    private static final String DEFAULT_DOWNLOADING_MESSAGE = "Downloading";
    private static final String DEFAULT_LACK_PERMISSION_TO_DOWNLOAD_MESSAGE = "Cannot download files as permission was denied. Please provide permission to write to storage, in order to download files.";
    private static final String HTML_ENCODING = "UTF-8";
    private static final String HTML_MIME_TYPE = "text/html";
    private static final String HTTP_METHOD_POST = "POST";
    public static final String NAME = "RNCWebView";
    private final String TAG;
    private boolean mAllowsFullscreenVideo;
    private boolean mAllowsProtectedMedia;
    private final Un2 mDelegate;
    private String mDownloadingMessage;
    private boolean mHasOnOpenWindowEvent;
    private String mLackPermissionToDownloadMessage;
    private ReadableMap mPendingSource;
    private String mUserAgent;
    private String mUserAgentWithApplicationName;
    private InterfaceC12820qw1 mWebViewConfig;

    public RNCWebViewManager() {
        super(null, 1, null);
        this.TAG = "RNCWebViewManager";
        this.mDelegate = new C7720n9(this, 10);
        this.mWebViewConfig = new C12088mV0(23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:73:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void createViewInstance$lambda$1(p000.C12657pw1 r6, com.reactnativecommunity.webview.RNCWebViewManager r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, long r12) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativecommunity.webview.RNCWebViewManager.createViewInstance$lambda$1(pw1, com.reactnativecommunity.webview.RNCWebViewManager, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long):void");
    }

    private final String getDownloadingMessageOrDefault() {
        String str = this.mDownloadingMessage;
        return str == null ? DEFAULT_DOWNLOADING_MESSAGE : str;
    }

    private final String getLackPermissionToDownloadMessageOrDefault() {
        String str = this.mLackPermissionToDownloadMessage;
        return str == null ? DEFAULT_LACK_PERMISSION_TO_DOWNLOAD_MESSAGE : str;
    }

    private final void loadSource(C8699Aw1 viewWrapper, ReadableMap source) {
        byte[] bArr;
        C12657pw1 webView = viewWrapper.getWebView();
        if (source != null) {
            if (source.hasKey(CreativeInfo.f40166al)) {
                String string = source.getString(CreativeInfo.f40166al);
                String string2 = source.hasKey("baseUrl") ? source.getString("baseUrl") : "";
                AbstractC10379bz0.m10862n(string);
                webView.loadDataWithBaseURL(string2, string, HTML_MIME_TYPE, "UTF-8", null);
                return;
            }
            if (source.hasKey("uri")) {
                String string3 = source.getString("uri");
                String url = webView.getUrl();
                if (url == null || !url.equals(string3)) {
                    if (source.hasKey("method") && E12.m1726m0(source.getString("method"), "POST", true)) {
                        if (source.hasKey("body")) {
                            String string4 = source.getString("body");
                            try {
                                AbstractC10379bz0.m10862n(string4);
                                Charset forName = Charset.forName("UTF-8");
                                AbstractC10379bz0.m10864p(forName, "forName(...)");
                                bArr = string4.getBytes(forName);
                                AbstractC10379bz0.m10864p(bArr, "getBytes(...)");
                            } catch (UnsupportedEncodingException unused) {
                                AbstractC10379bz0.m10862n(string4);
                                bArr = string4.getBytes(AbstractC6595fw.f45310a);
                                AbstractC10379bz0.m10864p(bArr, "getBytes(...)");
                            }
                        } else {
                            bArr = null;
                        }
                        if (bArr == null) {
                            bArr = new byte[0];
                        }
                        AbstractC10379bz0.m10862n(string3);
                        webView.postUrl(string3, bArr);
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    if (source.hasKey("headers")) {
                        ReadableArray array = source.getArray("headers");
                        AbstractC10379bz0.m10862n(array);
                        Iterator<Object> it = array.toArrayList().iterator();
                        AbstractC10379bz0.m10864p(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            AbstractC10379bz0.m10863o(next, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                            HashMap hashMap2 = (HashMap) next;
                            String str = (String) hashMap2.get("name");
                            if (str == null) {
                                str = "";
                            }
                            String str2 = (String) hashMap2.get("value");
                            if (str2 == null) {
                                str2 = "";
                            }
                            Locale locale = Locale.ENGLISH;
                            if ("user-agent".equals(AbstractC8432xM.m35723i(locale, "ENGLISH", str, locale, "toLowerCase(...)"))) {
                                webView.getSettings().setUserAgentString(str2);
                            } else {
                                hashMap.put(str, str2);
                            }
                        }
                    }
                    AbstractC10379bz0.m10862n(string3);
                    webView.loadUrl(string3, hashMap);
                    return;
                }
                return;
            }
        }
        webView.loadUrl("about:blank");
    }

    private static final void mWebViewConfig$lambda$0(WebView webView) {
    }

    private final void setUserAgentString(C8699Aw1 viewWrapper) {
        C12657pw1 webView = viewWrapper.getWebView();
        if (this.mUserAgent != null) {
            webView.getSettings().setUserAgentString(this.mUserAgent);
        } else if (this.mUserAgentWithApplicationName != null) {
            webView.getSettings().setUserAgentString(this.mUserAgentWithApplicationName);
        } else {
            webView.getSettings().setUserAgentString(WebSettings.getDefaultUserAgent(webView.getContext()));
        }
    }

    private final void setupWebChromeClient(C12657pw1 webView) {
        Activity currentActivity = webView.getThemedReactContext().f13719a.getCurrentActivity();
        if (this.mAllowsFullscreenVideo && currentActivity != null) {
            C13472uw1 c13472uw1 = new C13472uw1(webView, currentActivity, currentActivity.getRequestedOrientation());
            c13472uw1.f51965k = this.mAllowsProtectedMedia;
            c13472uw1.f51966l = this.mHasOnOpenWindowEvent;
            webView.setWebChromeClient(c13472uw1);
            return;
        }
        AbstractC12002lw1 abstractC12002lw1 = (AbstractC12002lw1) webView.getWebChromeClient();
        if (abstractC12002lw1 != null) {
            abstractC12002lw1.onHideCustomView();
        }
        C13309tw1 c13309tw1 = new C13309tw1(webView);
        c13309tw1.f51965k = this.mAllowsProtectedMedia;
        c13309tw1.f51966l = this.mHasOnOpenWindowEvent;
        webView.setWebChromeClient(c13309tw1);
    }

    public C12657pw1 createRNCWebViewInstance(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        C12657pw1 c12657pw1 = new C12657pw1(context);
        c12657pw1.f55214d = null;
        c12657pw1.f55215e = false;
        c12657pw1.f55219i = false;
        c12657pw1.f55221k = false;
        c12657pw1.f55222l = false;
        c12657pw1.f55226p = null;
        c12657pw1.f55217g = (RNCWebViewMessagingModule) ((S92) c12657pw1.getContext()).f13719a.getJSModule(RNCWebViewMessagingModule.class);
        CU1 cu1 = new CU1();
        cu1.f1940a = false;
        c12657pw1.f55223m = cu1;
        return c12657pw1;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: getDelegate, reason: from getter */
    public Un2 getMDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topLoadingStart", AbstractC10369bv2.m10765B("registrationName", "onLoadingStart"));
        exportedCustomDirectEventTypeConstants.put("topLoadingFinish", AbstractC10369bv2.m10765B("registrationName", "onLoadingFinish"));
        exportedCustomDirectEventTypeConstants.put("topLoadingError", AbstractC10369bv2.m10765B("registrationName", "onLoadingError"));
        exportedCustomDirectEventTypeConstants.put("topLoadingSubResourceError", AbstractC10369bv2.m10765B("registrationName", "onLoadingSubResourceError"));
        exportedCustomDirectEventTypeConstants.put("topMessage", AbstractC10369bv2.m10765B("registrationName", "onMessage"));
        exportedCustomDirectEventTypeConstants.put("topLoadingProgress", AbstractC10369bv2.m10765B("registrationName", "onLoadingProgress"));
        exportedCustomDirectEventTypeConstants.put("topShouldStartLoadWithRequest", AbstractC10369bv2.m10765B("registrationName", "onShouldStartLoadWithRequest"));
        C13750wg1 c13750wg1 = EnumC13543vN1.f59023a;
        EnumC13543vN1 enumC13543vN1 = EnumC13543vN1.f59026d;
        c13750wg1.getClass();
        exportedCustomDirectEventTypeConstants.put(C13750wg1.m35493g(enumC13543vN1), AbstractC10369bv2.m10765B("registrationName", "onScroll"));
        exportedCustomDirectEventTypeConstants.put("topHttpError", AbstractC10369bv2.m10765B("registrationName", "onHttpError"));
        exportedCustomDirectEventTypeConstants.put("topRenderProcessGone", AbstractC10369bv2.m10765B("registrationName", "onRenderProcessGone"));
        exportedCustomDirectEventTypeConstants.put("topCustomMenuSelection", AbstractC10369bv2.m10765B("registrationName", "onCustomMenuSelection"));
        exportedCustomDirectEventTypeConstants.put("topOpenWindow", AbstractC10369bv2.m10765B("registrationName", "onOpenWindow"));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // p000.InterfaceC13635vw1
    public void setAllowingReadAccessToURL(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setAllowsAirPlayForMediaPlayback(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setAllowsBackForwardNavigationGestures(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setAllowsInlineMediaPlayback(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setAllowsLinkPreview(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setAllowsPictureInPictureMediaPlayback(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setAutoManageStatusBarEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setAutomaticallyAdjustContentInsets(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setAutomaticallyAdjustsScrollIndicatorInsets(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setBounces(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setContentInset(C8699Aw1 view, ReadableMap value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setContentInsetAdjustmentBehavior(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setContentMode(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setDataDetectorTypes(C8699Aw1 view, ReadableArray value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setDecelerationRate(C8699Aw1 view, double value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setDirectionalLockEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setEnableApplePay(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setFraudulentWebsiteWarningEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setHasOnFileDownload(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setHideKeyboardAccessoryView(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setIndicatorStyle(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setKeyboardDisplayRequiresUserAction(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setLimitsNavigationsToAppBoundDomains(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setMediaCapturePermissionGrantType(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setPagingEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setPullToRefreshEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setRefreshControlLightMode(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setRemoveIosKeyboardObserver(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setScrollEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setSharedCookiesEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "suppressMenuItems")
    public void setSuppressMenuItems(C8699Aw1 view, ReadableArray value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setTextInteractionEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC13635vw1
    public void setUseSharedProcessPool(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 reactContext, C8699Aw1 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C12657pw1 webView = view.getWebView();
        C5503a c5503a = new C5503a();
        c5503a.f38528a = false;
        c5503a.f38529b = null;
        c5503a.f38530c = null;
        webView.setWebViewClient(c5503a);
    }

    @Override // p000.InterfaceC13635vw1
    public void clearCache(C8699Aw1 view, boolean includeDiskFiles) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().clearCache(includeDiskFiles);
    }

    @Override // p000.InterfaceC13635vw1
    public void clearFormData(C8699Aw1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().clearFormData();
    }

    @Override // p000.InterfaceC13635vw1
    public void clearHistory(C8699Aw1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().clearHistory();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C8699Aw1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        return createViewInstance(context, createRNCWebViewInstance(context));
    }

    @Override // p000.InterfaceC13635vw1
    public void goBack(C8699Aw1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().goBack();
    }

    @Override // p000.InterfaceC13635vw1
    public void goForward(C8699Aw1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().goForward();
    }

    @Override // p000.InterfaceC13635vw1
    public void injectJavaScript(C8699Aw1 view, String javascript) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(javascript, "javascript");
        view.getWebView().evaluateJavascript(javascript, null);
    }

    @Override // p000.InterfaceC13635vw1
    public void loadUrl(C8699Aw1 view, String url) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(url, "url");
        C12657pw1 webView = view.getWebView();
        webView.f55223m.f1940a = false;
        webView.loadUrl(url);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C8699Aw1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((RNCWebViewManager) view);
        ReadableMap readableMap = this.mPendingSource;
        if (readableMap != null) {
            loadSource(view, readableMap);
        }
        this.mPendingSource = null;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(C8699Aw1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C12657pw1 webView = view.getWebView();
        webView.getThemedReactContext().removeLifecycleEventListener(webView);
        webView.setWebViewClient(null);
        webView.destroy();
        webView.f55225o = null;
        super.onDropViewInstance((RNCWebViewManager) view);
    }

    @Override // p000.InterfaceC13635vw1
    public void postMessage(C8699Aw1 view, String data) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(data, "data");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", data);
            view.getWebView().evaluateJavascript("(function () {var event;var data = " + jSONObject + ";try {event = new MessageEvent('message', data);} catch (e) {event = document.createEvent('MessageEvent');event.initMessageEvent('message', true, true, data.data, data.origin, data.lastEventId, data.source);}document.dispatchEvent(event);})();", null);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p000.InterfaceC13635vw1
    public void reload(C8699Aw1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().reload();
    }

    @Override // p000.InterfaceC13635vw1
    public void requestFocus(C8699Aw1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.requestFocus();
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "allowFileAccess")
    public void setAllowFileAccess(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setAllowFileAccess(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "allowFileAccessFromFileURLs")
    public void setAllowFileAccessFromFileURLs(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setAllowFileAccessFromFileURLs(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "allowUniversalAccessFromFileURLs")
    public void setAllowUniversalAccessFromFileURLs(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setAllowUniversalAccessFromFileURLs(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "allowsFullscreenVideo")
    public void setAllowsFullscreenVideo(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.mAllowsFullscreenVideo = value;
        setupWebChromeClient(view.getWebView());
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "allowsProtectedMedia")
    public void setAllowsProtectedMedia(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.mAllowsProtectedMedia = value;
        WebChromeClient webChromeClient = view.getWebView().getWebChromeClient();
        if (webChromeClient == null || !(webChromeClient instanceof AbstractC12002lw1)) {
            return;
        }
        ((AbstractC12002lw1) webChromeClient).f51965k = value;
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "androidLayerType")
    public void setAndroidLayerType(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().setLayerType(AbstractC10379bz0.m10859k(value, "hardware") ? 2 : AbstractC10379bz0.m10859k(value, "software") ? 1 : 0, null);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "applicationNameForUserAgent")
    public void setApplicationNameForUserAgent(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value != null) {
            this.mUserAgentWithApplicationName = AbstractC8323vk.m35212w(WebSettings.getDefaultUserAgent(view.getWebView().getContext()), " ", value);
        } else {
            this.mUserAgentWithApplicationName = null;
        }
        setUserAgentString(view);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "basicAuthCredential")
    public void setBasicAuthCredential(C8699Aw1 view, ReadableMap value) {
        C10861ew1 c10861ew1;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value != null && value.hasKey(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER) && value.hasKey("password")) {
            String string = value.getString(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
            String string2 = value.getString("password");
            c10861ew1 = new C10861ew1();
            c10861ew1.f44485a = string;
            c10861ew1.f44486b = string2;
        } else {
            c10861ew1 = null;
        }
        view.getWebView().setBasicAuthCredential(c10861ew1);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "cacheEnabled")
    public void setCacheEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setCacheMode(value ? -1 : 2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "cacheMode")
    public void setCacheMode(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        WebSettings settings = view.getWebView().getSettings();
        int i = -1;
        if (value != null) {
            switch (value.hashCode()) {
                case -2059164003:
                    if (value.equals("LOAD_NO_CACHE")) {
                        i = 2;
                        break;
                    }
                    break;
                case -1215135800:
                    value.equals("LOAD_DEFAULT");
                    break;
                case -873877826:
                    if (value.equals("LOAD_CACHE_ELSE_NETWORK")) {
                        i = 1;
                        break;
                    }
                    break;
                case 1548620642:
                    if (value.equals("LOAD_CACHE_ONLY")) {
                        i = 3;
                        break;
                    }
                    break;
            }
        }
        settings.setCacheMode(i);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "domStorageEnabled")
    public void setDomStorageEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setDomStorageEnabled(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "downloadingMessage")
    public void setDownloadingMessage(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.mDownloadingMessage = value;
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "forceDarkOn")
    public void setForceDarkOn(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C12657pw1 webView = view.getWebView();
        if (Build.VERSION.SDK_INT > 28) {
            if (Or2.m5410b("FORCE_DARK")) {
                int i = value ? 2 : 0;
                WebSettings settings = webView.getSettings();
                C0305Ee c0305Ee = Rr2.f13403f;
                if (c0305Ee.mo1933a()) {
                    settings.setForceDark(i);
                } else {
                    if (!c0305Ee.mo2325b()) {
                        throw Rr2.m6480a();
                    }
                    AbstractC13621vr2.m35225a(settings).mo1249m(i);
                }
            }
            if (value && Or2.m5410b("FORCE_DARK_STRATEGY")) {
                WebSettings settings2 = webView.getSettings();
                if (!Rr2.f13404g.mo2325b()) {
                    throw Rr2.m6480a();
                }
                AbstractC13621vr2.m35225a(settings2).mo1251o();
            }
        }
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "geolocationEnabled")
    public void setGeolocationEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setGeolocationEnabled(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "hasOnOpenWindowEvent")
    public void setHasOnOpenWindowEvent(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.mHasOnOpenWindowEvent = value;
        setupWebChromeClient(view.getWebView());
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "hasOnScroll")
    public void setHasOnScroll(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().setHasScrollEvent(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "incognito")
    public void setIncognito(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value) {
            C12657pw1 webView = view.getWebView();
            CookieManager.getInstance().removeAllCookies(null);
            webView.getSettings().setCacheMode(2);
            webView.clearHistory();
            webView.clearCache(true);
            webView.clearFormData();
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setSaveFormData(false);
        }
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "injectedJavaScript")
    public void setInjectedJavaScript(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().f55211a = value;
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "injectedJavaScriptBeforeContentLoaded")
    public void setInjectedJavaScriptBeforeContentLoaded(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().f55212b = value;
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "injectedJavaScriptBeforeContentLoadedForMainFrameOnly")
    public void setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getClass();
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "injectedJavaScriptForMainFrameOnly")
    public void setInjectedJavaScriptForMainFrameOnly(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getClass();
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "injectedJavaScriptObject")
    public void setInjectedJavaScriptObject(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().setInjectedJavaScriptObject(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "javaScriptCanOpenWindowsAutomatically")
    public void setJavaScriptCanOpenWindowsAutomatically(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setJavaScriptCanOpenWindowsAutomatically(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "javaScriptEnabled")
    public void setJavaScriptEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setJavaScriptEnabled(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "lackPermissionToDownloadMessage")
    public void setLackPermissionToDownloadMessage(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.mLackPermissionToDownloadMessage = value;
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "mediaPlaybackRequiresUserAction")
    public void setMediaPlaybackRequiresUserAction(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setMediaPlaybackRequiresUserGesture(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "menuItems")
    public void setMenuItems(C8699Aw1 view, ReadableArray value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value == null) {
            view.getWebView().setMenuCustomItems(null);
            return;
        }
        C12657pw1 webView = view.getWebView();
        ArrayList<Object> arrayList = value.toArrayList();
        AbstractC10379bz0.m10863o(arrayList, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
        webView.setMenuCustomItems(arrayList);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "messagingEnabled")
    public void setMessagingEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().setMessagingEnabled(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "messagingModuleName")
    public void setMessagingModuleName(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().f55216f = value;
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "minimumFontSize")
    public void setMinimumFontSize(C8699Aw1 view, int value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setMinimumFontSize(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "mixedContentMode")
    public void setMixedContentMode(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value == null || "never".equals(value)) {
            view.getWebView().getSettings().setMixedContentMode(1);
        } else if ("always".equals(value)) {
            view.getWebView().getSettings().setMixedContentMode(0);
        } else if ("compatibility".equals(value)) {
            view.getWebView().getSettings().setMixedContentMode(2);
        }
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "nestedScrollEnabled")
    public void setNestedScrollEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().f55222l = value;
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "newSource")
    public void setNewSource(C8699Aw1 view, ReadableMap value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.mPendingSource = value;
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "overScrollMode")
    public void setOverScrollMode(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C12657pw1 webView = view.getWebView();
        int i = 0;
        if (value != null) {
            int hashCode = value.hashCode();
            if (hashCode == -1414557169) {
                value.equals("always");
            } else if (hashCode != 104712844) {
                if (hashCode == 951530617 && value.equals("content")) {
                    i = 1;
                }
            } else if (value.equals("never")) {
                i = 2;
            }
        }
        webView.setOverScrollMode(i);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "paymentRequestEnabled")
    public void setPaymentRequestEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (Or2.m5410b("PAYMENT_REQUEST")) {
            WebSettings settings = view.getWebView().getSettings();
            if (!Rr2.f13411n.mo2325b()) {
                throw Rr2.m6480a();
            }
            AbstractC13621vr2.m35225a(settings).mo1252p(value);
        }
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "saveFormDataDisabled")
    public void setSaveFormDataDisabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setSaveFormData(!value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "scalesPageToFit")
    public void setScalesPageToFit(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setLoadWithOverviewMode(value);
        view.getWebView().getSettings().setUseWideViewPort(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "setBuiltInZoomControls")
    public void setSetBuiltInZoomControls(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setBuiltInZoomControls(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "setDisplayZoomControls")
    public void setSetDisplayZoomControls(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setDisplayZoomControls(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "setSupportMultipleWindows")
    public void setSetSupportMultipleWindows(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setSupportMultipleWindows(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "showsHorizontalScrollIndicator")
    public void setShowsHorizontalScrollIndicator(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().setHorizontalScrollBarEnabled(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "showsVerticalScrollIndicator")
    public void setShowsVerticalScrollIndicator(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().setVerticalScrollBarEnabled(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "textZoom")
    public void setTextZoom(C8699Aw1 view, int value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().getSettings().setTextZoom(value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "thirdPartyCookiesEnabled")
    public void setThirdPartyCookiesEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        CookieManager.getInstance().setAcceptThirdPartyCookies(view.getWebView(), value);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "userAgent")
    public void setUserAgent(C8699Aw1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.mUserAgent = value;
        setUserAgentString(view);
    }

    @Override // p000.InterfaceC13635vw1
    @InterfaceC13680wB1(name = "webviewDebuggingEnabled")
    public void setWebviewDebuggingEnabled(C8699Aw1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        WebView.setWebContentsDebuggingEnabled(value);
    }

    @Override // p000.InterfaceC13635vw1
    public void stopLoading(C8699Aw1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.getWebView().stopLoading();
    }

    public final C8699Aw1 createViewInstance(S92 context, final C12657pw1 webView) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(webView, "webView");
        setupWebChromeClient(webView);
        context.addLifecycleEventListener(webView);
        ((C12088mV0) this.mWebViewConfig).getClass();
        mWebViewConfig$lambda$0(webView);
        WebSettings settings = webView.getSettings();
        AbstractC10379bz0.m10864p(settings, "getSettings(...)");
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.setDownloadListener(new DownloadListener() { // from class: rw1
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                RNCWebViewManager.createViewInstance$lambda$1(C12657pw1.this, this, str, str2, str3, str4, j);
            }
        });
        return new C8699Aw1(context, webView);
    }
}
