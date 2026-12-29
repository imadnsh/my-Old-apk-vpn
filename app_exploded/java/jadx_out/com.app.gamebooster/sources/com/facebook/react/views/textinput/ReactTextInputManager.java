package com.facebook.react.views.textinput;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.method.QwertyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.speedchecker.android.sdk.Models.Config.Debug;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AC1;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC12586pY0;
import p000.AbstractC13019s81;
import p000.AbstractC13498v50;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC8323vk;
import p000.AbstractC8978Ga2;
import p000.AbstractC9783Uy1;
import p000.BC1;
import p000.C11257hN0;
import p000.C11398iC1;
import p000.C12848r52;
import p000.C12994s00;
import p000.C13155sz1;
import p000.C13357uC1;
import p000.C13750wg1;
import p000.C14059yb0;
import p000.C14171zC1;
import p000.C6732i1;
import p000.EnumC0252Dp;
import p000.EnumC0452Gp;
import p000.EnumC10453cT0;
import p000.EnumC11420iN0;
import p000.EnumC13543vN1;
import p000.FB1;
import p000.FC1;
import p000.H02;
import p000.H82;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC13843xB1;
import p000.InterfaceC7607lR;
import p000.LC1;
import p000.LV1;
import p000.RH1;
import p000.S92;
import p000.Uv2;
import p000.W81;
import p000.YJ0;

@InterfaceC13840xA1(name = ReactTextInputManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0017\u0018\u0000 ¼\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002½\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J)\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\b\"\u0010#J)\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010$J\u001f\u0010'\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0017H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u001bH\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u00103\u001a\u00020,H\u0007¢\u0006\u0004\b4\u0010/J!\u00106\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b6\u00102J!\u00108\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b8\u00102J!\u0010:\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bA\u00102J\u001f\u0010C\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010B\u001a\u00020<H\u0007¢\u0006\u0004\bC\u0010?J!\u0010E\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010D\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bE\u00102J\u001f\u0010G\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010F\u001a\u00020<H\u0007¢\u0006\u0004\bG\u0010?J\u001f\u0010I\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010H\u001a\u00020<H\u0007¢\u0006\u0004\bI\u0010?J\u001f\u0010K\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010J\u001a\u00020<H\u0007¢\u0006\u0004\bK\u0010?J\u001f\u0010M\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010L\u001a\u00020,H\u0007¢\u0006\u0004\bM\u0010/J\u001f\u0010O\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010N\u001a\u00020<H\u0007¢\u0006\u0004\bO\u0010?J!\u0010Q\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bQ\u00102J!\u0010S\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bS\u0010TJ!\u0010U\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bU\u0010TJ!\u0010V\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bV\u0010TJ!\u0010W\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bW\u0010TJ\u001f\u0010Y\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010X\u001a\u00020<H\u0007¢\u0006\u0004\bY\u0010?J\u001f\u0010[\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020<H\u0007¢\u0006\u0004\b[\u0010?J\u001f\u0010]\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020<H\u0007¢\u0006\u0004\b]\u0010?J!\u0010^\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b^\u0010TJ!\u0010`\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010_\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b`\u0010TJ!\u0010b\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010a\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bb\u00102J!\u0010d\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010c\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bd\u00102J!\u0010f\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010e\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bf\u00102J\u001f\u0010h\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010g\u001a\u00020\u001bH\u0007¢\u0006\u0004\bh\u0010+J\u001f\u0010j\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010i\u001a\u00020<H\u0007¢\u0006\u0004\bj\u0010?J\u001f\u0010l\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u001bH\u0007¢\u0006\u0004\bl\u0010+J!\u0010n\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010m\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\bn\u0010TJ!\u0010p\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010o\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bp\u00102J!\u0010r\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010q\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0004\br\u0010sJ\u001f\u0010u\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010t\u001a\u00020<H\u0007¢\u0006\u0004\bu\u0010?J\u001f\u0010w\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010v\u001a\u00020<H\u0007¢\u0006\u0004\bw\u0010?J\u001f\u0010z\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010y\u001a\u00020xH\u0007¢\u0006\u0004\bz\u0010{J!\u0010}\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010|\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b}\u00102J!\u0010\u007f\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010~\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u007f\u00102J$\u0010\u0081\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0005\b\u0081\u0001\u0010;J\"\u0010\u0083\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0082\u0001\u001a\u00020<H\u0007¢\u0006\u0005\b\u0083\u0001\u0010?J$\u0010\u0085\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0085\u0001\u00102J,\u0010\u0088\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u001b2\u0007\u0010\u0087\u0001\u001a\u00020,H\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J$\u0010\u008b\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u008b\u0001\u00102J\"\u0010\u008c\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u008c\u0001\u001a\u00020<H\u0007¢\u0006\u0005\b\u008c\u0001\u0010?J\"\u0010\u008e\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u008d\u0001\u001a\u00020<H\u0007¢\u0006\u0005\b\u008e\u0001\u0010?J$\u0010\u0090\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0090\u0001\u00102J,\u0010\u0092\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u001b2\u0007\u0010\u0091\u0001\u001a\u00020,H\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0089\u0001J-\u0010\u0093\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u001b2\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J$\u0010\u0096\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0096\u0001\u00102J\u001a\u0010\u0097\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u0002H\u0014¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J$\u0010\u009b\u0001\u001a\u00020!2\u0007\u0010\u0099\u0001\u001a\u00020\t2\u0007\u0010\u009a\u0001\u001a\u00020\u0002H\u0014¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001d\u0010\u009d\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0019J>\u0010¢\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u009e\u0001\u001a\u00020\u001b2\u0007\u0010\u009f\u0001\u001a\u00020\u001b2\u0007\u0010 \u0001\u001a\u00020\u001b2\u0007\u0010¡\u0001\u001a\u00020\u001bH\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J0\u0010¨\u0001\u001a\u0004\u0018\u00010\u00172\u0006\u0010%\u001a\u00020\u00022\b\u0010¥\u0001\u001a\u00030¤\u00012\b\u0010§\u0001\u001a\u00030¦\u0001H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J.\u0010¬\u0001\u001a\u0004\u0018\u00010\u00172\u0006\u0010%\u001a\u00020\u00022\b\u0010¥\u0001\u001a\u00030¤\u00012\b\u0010«\u0001\u001a\u00030ª\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J'\u0010¬\u0001\u001a\u00030°\u00012\t\u0010®\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010¯\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0006\b¬\u0001\u0010±\u0001J \u0010A\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010²\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0004\bA\u0010+J0\u0010µ\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0014\u0010´\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00060³\u0001\"\u00020\u0006H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001R)\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u0011\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001¨\u0006¾\u0001"}, m32050d2 = {"Lcom/facebook/react/views/textinput/ReactTextInputManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lsz1;", "LYJ0;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)Lsz1;", "LUy1;", "createShadowNodeInstance", "()LUy1;", "LLC1;", "reactTextViewManagerCallback", "(LLC1;)LUy1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "", "", "getExportedCustomBubblingEventTypeConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "", "getCommandsMap", "reactEditText", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "LTi2;", "receiveCommand", "(Lsz1;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lsz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", AdaptyUiEventListener.VIEW, "extraData", "updateExtraData", "(Lsz1;Ljava/lang/Object;)V", "lineHeight", "setLineHeight", "(Lsz1;I)V", "", "fontSize", "setFontSize", "(Lsz1;F)V", "fontFamily", "setFontFamily", "(Lsz1;Ljava/lang/String;)V", "maxFontSizeMultiplier", "setMaxFontSizeMultiplier", "fontWeight", "setFontWeight", "fontStyle", "setFontStyle", "fontVariant", "setFontVariant", "(Lsz1;Lcom/facebook/react/bridge/ReadableArray;)V", "", "includepad", "setIncludeFontPadding", "(Lsz1;Z)V", "value", "setImportantForAutofill", "onSelectionChange", "setOnSelectionChange", "submitBehavior", "setSubmitBehavior", "onContentSizeChange", "setOnContentSizeChange", "onScroll", "setOnScroll", "onKeyPress", "setOnKeyPress", "letterSpacing", "setLetterSpacing", "allowFontScaling", "setAllowFontScaling", "placeholder", "setPlaceholder", C5126m4.i.f35949V, "setPlaceholderTextColor", "(Lsz1;Ljava/lang/Integer;)V", "setSelectionColor", "setSelectionHandleColor", "setCursorColor", "caretHidden", "setCaretHidden", "contextMenuHidden", "setContextMenuHidden", "selectTextOnFocus", "setSelectTextOnFocus", "setColor", "underlineColor", "setUnderlineColor", "textAlign", "setTextAlign", "textAlignVertical", "setTextAlignVertical", "resource", "setInlineImageLeft", "padding", "setInlineImagePadding", "editable", "setEditable", "numLines", "setNumLines", "maxLength", "setMaxLength", "autoComplete", "setTextContentType", "autoCorrect", "setAutoCorrect", "(Lsz1;Ljava/lang/Boolean;)V", "multiline", "setMultiline", "password", "setSecureTextEntry", "Lcom/facebook/react/bridge/Dynamic;", "autoCapitalize", "setAutoCapitalize", "(Lsz1;Lcom/facebook/react/bridge/Dynamic;)V", "keyboardType", "setKeyboardType", "returnKeyType", "setReturnKeyType", "acceptDragAndDropTypes", "setAcceptDragAndDropTypes", "disableFullscreenUI", "setDisableFullscreenUI", "returnKeyLabel", "setReturnKeyLabel", FirebaseAnalytics.Param.INDEX, Snapshot.BORDER_RADIUS, "setBorderRadius", "(Lsz1;IF)V", "borderStyle", "setBorderStyle", "showKeyboardOnFocus", "autoFocus", "setAutoFocus", "textDecorationLineString", "setTextDecorationLine", "width", "setBorderWidth", "setBorderColor", "(Lsz1;ILjava/lang/Integer;)V", "overflow", "setOverflow", "onAfterUpdateTransaction", "(Lsz1;)V", "reactContext", "editText", "addEventEmitters", "(LS92;Lsz1;)V", "getExportedViewConstants", "left", "top", "right", "bottom", "setPadding", "(Lsz1;IIII)V", "LiC1;", "props", "Lt02;", "stateWrapper", "updateState", "(Lsz1;LiC1;Lt02;)Ljava/lang/Object;", "LCV0;", "state", "getReactTextUpdate", "(Lsz1;LiC1;LCV0;)Ljava/lang/Object;", "text", "mostRecentEventCount", "LFC1;", "(Ljava/lang/String;I)LFC1;", C5126m4.a.f35779t, "", "hints", "setAutofillHints", "(Lsz1;[Ljava/lang/String;)V", "LLC1;", "getReactTextViewManagerCallback", "()LLC1;", "setReactTextViewManagerCallback", "(LLC1;)V", "Companion", "zC1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class ReactTextInputManager extends BaseViewManager<C13155sz1, YJ0> {
    private static final int AUTOCAPITALIZE_FLAGS = 28672;
    private static final int BLUR_TEXT_INPUT = 2;
    private static final int FOCUS_TEXT_INPUT = 1;
    private static final int IME_ACTION_ID = 1648;
    private static final int INPUT_TYPE_KEYBOARD_DECIMAL_PAD = 8194;
    private static final int INPUT_TYPE_KEYBOARD_NUMBERED = 12290;
    private static final int INPUT_TYPE_KEYBOARD_NUMBER_PAD = 2;
    private static final String KEYBOARD_TYPE_DECIMAL_PAD = "decimal-pad";
    private static final String KEYBOARD_TYPE_EMAIL_ADDRESS = "email-address";
    private static final String KEYBOARD_TYPE_NUMBER_PAD = "number-pad";
    private static final String KEYBOARD_TYPE_NUMERIC = "numeric";
    private static final String KEYBOARD_TYPE_PHONE_PAD = "phone-pad";
    private static final String KEYBOARD_TYPE_URI = "url";
    private static final String KEYBOARD_TYPE_VISIBLE_PASSWORD = "visible-password";
    public static final String REACT_CLASS = "AndroidTextInput";
    private static final int SET_MOST_RECENT_EVENT_COUNT = 3;
    private static final int SET_TEXT_AND_SELECTION = 4;
    private static final String TAG = "ReactTextInputManager";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private static final int UNSET = -1;
    private LC1 reactTextViewManagerCallback;
    public static final C14171zC1 Companion = new C14171zC1();
    private static final Map<String, String> REACT_PROPS_AUTOFILL_HINTS_MAP = AbstractC10949fW0.m29437j0(new Pair("birthdate-day", "birthDateDay"), new Pair("birthdate-full", "birthDateFull"), new Pair("birthdate-month", "birthDateMonth"), new Pair("birthdate-year", "birthDateYear"), new Pair("cc-csc", "creditCardSecurityCode"), new Pair("cc-exp", "creditCardExpirationDate"), new Pair("cc-exp-day", "creditCardExpirationDay"), new Pair("cc-exp-month", "creditCardExpirationMonth"), new Pair("cc-exp-year", "creditCardExpirationYear"), new Pair("cc-number", "creditCardNumber"), new Pair(Scopes.EMAIL, "emailAddress"), new Pair("gender", "gender"), new Pair("name", "personName"), new Pair("name-family", "personFamilyName"), new Pair("name-given", "personGivenName"), new Pair("name-middle", "personMiddleName"), new Pair("name-middle-initial", "personMiddleInitial"), new Pair("name-prefix", "personNamePrefix"), new Pair("name-suffix", "personNameSuffix"), new Pair("password", "password"), new Pair("password-new", "newPassword"), new Pair("postal-address", "postalAddress"), new Pair("postal-address-country", "addressCountry"), new Pair("postal-address-extended", "extendedAddress"), new Pair("postal-address-extended-postal-code", "extendedPostalCode"), new Pair("postal-address-locality", "addressLocality"), new Pair("postal-address-region", "addressRegion"), new Pair("postal-code", "postalCode"), new Pair("street-address", "streetAddress"), new Pair("sms-otp", "smsOTPCode"), new Pair("tel", "phoneNumber"), new Pair("tel-country-code", "phoneCountryCode"), new Pair("tel-national", "phoneNational"), new Pair("tel-device", "phoneNumberDevice"), new Pair(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER), new Pair("username-new", "newUsername"));
    private static final InputFilter[] EMPTY_FILTERS = new InputFilter[0];
    private static final String[] DRAWABLE_HANDLE_RESOURCES = {"mTextSelectHandleLeftRes", "mTextSelectHandleRightRes", "mTextSelectHandleRes"};
    private static final String[] DRAWABLE_HANDLE_FIELDS = {"mSelectHandleLeft", "mSelectHandleRight", "mSelectHandleCenter"};

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$2(S92 s92, C13155sz1 c13155sz1, View view, boolean z) {
        int i = s92.f13720b;
        Companion.getClass();
        EventDispatcher m4412z = LV1.m4412z(s92, c13155sz1.getId());
        if (z) {
            if (m4412z != null) {
                m4412z.mo85g(new C12848r52(i, c13155sz1.getId(), 7));
            }
        } else {
            if (m4412z != null) {
                m4412z.mo85g(new C12848r52(i, c13155sz1.getId(), 4));
            }
            if (m4412z != null) {
                m4412z.mo85g(new C14059yb0(String.valueOf(c13155sz1.getText()), i, c13155sz1.getId(), 2, false));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addEventEmitters$lambda$3(C13155sz1 c13155sz1, S92 s92, TextView textView, int i, KeyEvent keyEvent) {
        if ((i & 255) != 0 || i == 0) {
            boolean m34522e = c13155sz1.m34522e();
            boolean m34527j = c13155sz1.m34527j();
            String str = c13155sz1.f57480p;
            boolean equals = str == null ? !c13155sz1.m34522e() : str.equals("blurAndSubmit");
            if (m34527j) {
                Companion.getClass();
                EventDispatcher m4412z = LV1.m4412z(s92, c13155sz1.getId());
                if (m4412z != null) {
                    m4412z.mo85g(new C14059yb0(String.valueOf(c13155sz1.getText()), s92.f13720b, c13155sz1.getId(), 4, false));
                }
            }
            if (equals) {
                c13155sz1.m34521d();
            }
            if (!equals && !m34527j && m34522e && i != 5 && i != 7) {
                return false;
            }
        }
        return true;
    }

    private final FC1 getReactTextUpdate(String text, int mostRecentEventCount) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) text);
        return new FC1(spannableStringBuilder, mostRecentEventCount, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, 0);
    }

    private final void setAutofillHints(C13155sz1 view, String... hints) {
        view.setAutofillHints((String[]) Arrays.copyOf(hints, hints.length));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return AbstractC10949fW0.m29437j0(new Pair("focusTextInput", 1), new Pair("blurTextInput", 2));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.putAll(AbstractC10949fW0.m29437j0(new Pair("topSubmitEditing", AbstractC11112gW0.m29787f0(new Pair("phasedRegistrationNames", AbstractC10949fW0.m29437j0(new Pair("bubbled", "onSubmitEditing"), new Pair("captured", "onSubmitEditingCapture"))))), new Pair("topEndEditing", AbstractC11112gW0.m29787f0(new Pair("phasedRegistrationNames", AbstractC10949fW0.m29437j0(new Pair("bubbled", "onEndEditing"), new Pair("captured", "onEndEditingCapture"))))), new Pair("topKeyPress", AbstractC11112gW0.m29787f0(new Pair("phasedRegistrationNames", AbstractC10949fW0.m29437j0(new Pair("bubbled", "onKeyPress"), new Pair("captured", "onKeyPressCapture")))))));
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        C13750wg1 c13750wg1 = EnumC13543vN1.f59023a;
        EnumC13543vN1 enumC13543vN1 = EnumC13543vN1.f59026d;
        c13750wg1.getClass();
        exportedCustomDirectEventTypeConstants.putAll(AbstractC11112gW0.m29787f0(new Pair(C13750wg1.m35493g(enumC13543vN1), AbstractC0804Lz.m4599p("registrationName", "onScroll"))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return AbstractC11112gW0.m29787f0(new Pair("AutoCapitalizationType", AbstractC10949fW0.m29437j0(new Pair("none", 0), new Pair("characters", 4096), new Pair("words", 8192), new Pair("sentences", 16384))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    public final LC1 getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends YJ0> getShadowNodeClass() {
        return AC1.class;
    }

    @InterfaceC13680wB1(name = "acceptDragAndDropTypes")
    public final void setAcceptDragAndDropTypes(C13155sz1 view, ReadableArray acceptDragAndDropTypes) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (acceptDragAndDropTypes == null) {
            view.setDragAndDropFilter(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = acceptDragAndDropTypes.size();
        for (int i = 0; i < size; i++) {
            String string = acceptDragAndDropTypes.getString(i);
            if (string != null) {
                arrayList.add(string);
            }
        }
        view.setDragAndDropFilter(arrayList);
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "allowFontScaling")
    public final void setAllowFontScaling(C13155sz1 view, boolean allowFontScaling) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setAllowFontScaling(allowFontScaling);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC13680wB1(name = "autoCapitalize")
    public final void setAutoCapitalize(C13155sz1 view, Dynamic autoCapitalize) {
        int i;
        String asString;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(autoCapitalize, "autoCapitalize");
        if (autoCapitalize.getType() == ReadableType.Number) {
            i = autoCapitalize.asInt();
        } else {
            if (autoCapitalize.getType() == ReadableType.String && (asString = autoCapitalize.asString()) != null) {
                switch (asString.hashCode()) {
                    case 3387192:
                        if (asString.equals("none")) {
                            i = 0;
                            break;
                        }
                        break;
                    case 113318569:
                        if (asString.equals("words")) {
                            i = 8192;
                            break;
                        }
                        break;
                    case 490141296:
                        asString.equals("sentences");
                        break;
                    case 1245424234:
                        if (asString.equals("characters")) {
                            i = 4096;
                            break;
                        }
                        break;
                }
            }
            i = 16384;
        }
        Companion.getClass();
        C14171zC1.m36297c(view, AUTOCAPITALIZE_FLAGS, i);
    }

    @InterfaceC13680wB1(name = "autoCorrect")
    public final void setAutoCorrect(C13155sz1 view, Boolean autoCorrect) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C14171zC1 c14171zC1 = Companion;
        int i = AbstractC10379bz0.m10859k(autoCorrect, Boolean.TRUE) ? 32768 : AbstractC10379bz0.m10859k(autoCorrect, Boolean.FALSE) ? 524288 : 0;
        c14171zC1.getClass();
        C14171zC1.m36297c(view, 557056, i);
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "autoFocus")
    public final void setAutoFocus(C13155sz1 view, boolean autoFocus) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setAutoFocus(autoFocus);
    }

    @InterfaceC13843xB1(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(C13155sz1 view, int index, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2701j0(view, EnumC10453cT0.f22516b, color);
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(C13155sz1 view, int index, float borderRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2703k0(view, (EnumC0252Dp) EnumC0252Dp.f2944g.get(index), Float.isNaN(borderRadius) ? null : new C11257hN0(borderRadius, EnumC11420iN0.f47086a));
    }

    @InterfaceC13680wB1(name = "borderStyle")
    public final void setBorderStyle(C13155sz1 view, String borderStyle) {
        EnumC0452Gp enumC0452Gp;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (borderStyle != null) {
            EnumC0452Gp.f5279a.getClass();
            enumC0452Gp = W81.m7857l(borderStyle);
        } else {
            enumC0452Gp = null;
        }
        AbstractC8978Ga2.m2705l0(view, enumC0452Gp);
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(C13155sz1 view, int index, float width) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2707m0(view, (EnumC10453cT0) EnumC10453cT0.f22529o.get(index), Float.valueOf(width));
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "caretHidden")
    public final void setCaretHidden(C13155sz1 view, boolean caretHidden) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (view.getStagedInputType() == 32 && C14171zC1.m36296b(Companion)) {
            return;
        }
        view.setCursorVisible(!caretHidden);
    }

    @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
    public final void setColor(C13155sz1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (color != null) {
            view.setTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColor});
        AbstractC10379bz0.m10864p(obtainStyledAttributes, "obtainStyledAttributes(...)");
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(0);
        if (colorStateList != null) {
            view.setTextColor(colorStateList);
        } else {
            Context context2 = view.getContext();
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException(AbstractC8323vk.m35202m("Could not get default text color from View Context: ", context2 != null ? context2.getClass().getCanonicalName() : "null")));
        }
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "contextMenuHidden")
    public final void setContextMenuHidden(C13155sz1 view, boolean contextMenuHidden) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setContextMenuHidden(contextMenuHidden);
    }

    @InterfaceC13680wB1(customType = "Color", name = "cursorColor")
    public final void setCursorColor(C13155sz1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            Drawable textCursorDrawable = view.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                if (color != null) {
                    textCursorDrawable.setColorFilter(new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN));
                } else {
                    textCursorDrawable.clearColorFilter();
                }
                view.setTextCursorDrawable(textCursorDrawable);
                return;
            }
            return;
        }
        if (i == 28) {
            return;
        }
        try {
            Field declaredField = C13155sz1.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i2 = declaredField.getInt(view);
            if (i2 == 0) {
                return;
            }
            Drawable drawable = view.getContext().getDrawable(i2);
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            if (mutate == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (color != null) {
                mutate.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                mutate.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{mutate, mutate});
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "disableFullscreenUI")
    public final void setDisableFullscreenUI(C13155sz1 view, boolean disableFullscreenUI) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDisableFullscreenUI(disableFullscreenUI);
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "editable")
    public final void setEditable(C13155sz1 view, boolean editable) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setEnabled(editable);
    }

    @InterfaceC13680wB1(name = "fontFamily")
    public final void setFontFamily(C13155sz1 view, String fontFamily) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFontFamily(fontFamily);
    }

    @InterfaceC13680wB1(defaultFloat = 14.0f, name = "fontSize")
    public final void setFontSize(C13155sz1 view, float fontSize) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFontSize(fontSize);
    }

    @InterfaceC13680wB1(name = "fontStyle")
    public final void setFontStyle(C13155sz1 view, String fontStyle) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFontStyle(fontStyle);
    }

    @InterfaceC13680wB1(name = "fontVariant")
    public final void setFontVariant(C13155sz1 view, ReadableArray fontVariant) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFontFeatureSettings(FB1.m2167q0(fontVariant));
    }

    @InterfaceC13680wB1(name = "fontWeight")
    public final void setFontWeight(C13155sz1 view, String fontWeight) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFontWeight(fontWeight);
    }

    @InterfaceC13680wB1(name = "importantForAutofill")
    public final void setImportantForAutofill(C13155sz1 view, String value) {
        int i;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value != null) {
            int hashCode = value.hashCode();
            if (hashCode != 3521) {
                if (hashCode != 119527) {
                    if (hashCode != 1723649149) {
                        if (hashCode == 1828836387 && value.equals("yesExcludeDescendants")) {
                            i = 4;
                        }
                    } else if (value.equals("noExcludeDescendants")) {
                        i = 8;
                    }
                } else if (value.equals(Debug.UNIQUE_ID_YES_MODE)) {
                    i = 1;
                }
            } else if (value.equals(Debug.UNIQUE_ID_NO_MODE)) {
                i = 2;
            }
            setImportantForAutofill(view, i);
        }
        i = 0;
        setImportantForAutofill(view, i);
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding(C13155sz1 view, boolean includepad) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setIncludeFontPadding(includepad);
    }

    @InterfaceC13680wB1(name = "inlineImageLeft")
    public final void setInlineImageLeft(C13155sz1 view, String resource) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        view.setCompoundDrawablesWithIntrinsicBounds(RH1.m6321a(context, resource), 0, 0, 0);
    }

    @InterfaceC13680wB1(name = "inlineImagePadding")
    public final void setInlineImagePadding(C13155sz1 view, int padding) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setCompoundDrawablePadding(padding);
    }

    @InterfaceC13680wB1(name = "keyboardType")
    public final void setKeyboardType(C13155sz1 view, String keyboardType) {
        int i;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (KEYBOARD_TYPE_NUMERIC.equalsIgnoreCase(keyboardType)) {
            i = INPUT_TYPE_KEYBOARD_NUMBERED;
        } else if (KEYBOARD_TYPE_NUMBER_PAD.equalsIgnoreCase(keyboardType)) {
            i = 2;
        } else if (KEYBOARD_TYPE_DECIMAL_PAD.equalsIgnoreCase(keyboardType)) {
            i = INPUT_TYPE_KEYBOARD_DECIMAL_PAD;
        } else if (KEYBOARD_TYPE_EMAIL_ADDRESS.equalsIgnoreCase(keyboardType)) {
            if (C14171zC1.m36296b(Companion)) {
                view.setCursorVisible(false);
            }
            i = 33;
        } else {
            i = KEYBOARD_TYPE_PHONE_PAD.equalsIgnoreCase(keyboardType) ? 3 : KEYBOARD_TYPE_VISIBLE_PASSWORD.equalsIgnoreCase(keyboardType) ? 144 : "url".equalsIgnoreCase(keyboardType) ? 16 : 1;
        }
        C14171zC1 c14171zC1 = Companion;
        c14171zC1.getClass();
        C14171zC1.m36297c(view, 15, i);
        C14171zC1.m36295a(c14171zC1, view);
    }

    @InterfaceC13680wB1(defaultFloat = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, name = "letterSpacing")
    public final void setLetterSpacing(C13155sz1 view, float letterSpacing) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setLetterSpacingPt(letterSpacing);
    }

    @InterfaceC13680wB1(defaultFloat = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, name = "lineHeight")
    public final void setLineHeight(C13155sz1 view, int lineHeight) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setLineHeight(lineHeight);
    }

    @InterfaceC13680wB1(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public final void setMaxFontSizeMultiplier(C13155sz1 view, float maxFontSizeMultiplier) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setMaxFontSizeMultiplier(maxFontSizeMultiplier);
    }

    @InterfaceC13680wB1(name = "maxLength")
    public final void setMaxLength(C13155sz1 view, Integer maxLength) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        InputFilter[] filters = view.getFilters();
        InputFilter[] inputFilterArr = EMPTY_FILTERS;
        if (maxLength == null) {
            AbstractC10379bz0.m10862n(filters);
            if (filters.length != 0) {
                LinkedList linkedList = new LinkedList();
                C6732i1 m33297y = AbstractC12586pY0.m33297y(filters);
                while (m33297y.hasNext()) {
                    InputFilter inputFilter = (InputFilter) m33297y.next();
                    if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                        linkedList.add(inputFilter);
                    }
                }
                if (!linkedList.isEmpty()) {
                    filters = (InputFilter[]) linkedList.toArray(new InputFilter[0]);
                }
            }
            filters = inputFilterArr;
        } else {
            AbstractC10379bz0.m10862n(filters);
            if (filters.length == 0) {
                filters = new InputFilter[]{new InputFilter.LengthFilter(maxLength.intValue())};
            } else {
                int length = filters.length;
                boolean z = false;
                for (int i = 0; i < length; i++) {
                    if (filters[i] instanceof InputFilter.LengthFilter) {
                        filters[i] = new InputFilter.LengthFilter(maxLength.intValue());
                        z = true;
                    }
                }
                if (!z) {
                    inputFilterArr = new InputFilter[filters.length + 1];
                    System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
                    filters[filters.length] = new InputFilter.LengthFilter(maxLength.intValue());
                    filters = inputFilterArr;
                }
            }
        }
        view.setFilters(filters);
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "multiline")
    public final void setMultiline(C13155sz1 view, boolean multiline) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C14171zC1 c14171zC1 = Companion;
        int i = multiline ? 0 : 131072;
        int i2 = multiline ? 131072 : 0;
        c14171zC1.getClass();
        C14171zC1.m36297c(view, i, i2);
    }

    @InterfaceC13680wB1(defaultInt = 1, name = "numberOfLines")
    public final void setNumLines(C13155sz1 view, int numLines) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setLines(numLines);
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "onContentSizeChange")
    public final void setOnContentSizeChange(C13155sz1 view, boolean onContentSizeChange) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (onContentSizeChange) {
            view.setContentSizeWatcher(new C13357uC1(view, 0));
        } else {
            view.setContentSizeWatcher(null);
        }
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "onKeyPress")
    public final void setOnKeyPress(C13155sz1 view, boolean onKeyPress) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOnKeyPress(onKeyPress);
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "onScroll")
    public final void setOnScroll(C13155sz1 view, boolean onScroll) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (onScroll) {
            view.setScrollWatcher(new C13357uC1(view, 1));
        } else {
            view.setScrollWatcher(null);
        }
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "onSelectionChange")
    public final void setOnSelectionChange(C13155sz1 view, boolean onSelectionChange) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (onSelectionChange) {
            view.setSelectionWatcher$ReactAndroid_release(new C13357uC1(view, 2));
        } else {
            view.setSelectionWatcher$ReactAndroid_release(null);
        }
    }

    @InterfaceC13680wB1(name = "overflow")
    public final void setOverflow(C13155sz1 view, String overflow) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOverflow(overflow);
    }

    @InterfaceC13680wB1(name = "placeholder")
    public final void setPlaceholder(C13155sz1 view, String placeholder) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setPlaceholder(placeholder);
    }

    @InterfaceC13680wB1(customType = "Color", name = "placeholderTextColor")
    public final void setPlaceholderTextColor(C13155sz1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (color != null) {
            view.setHintTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorHint});
        AbstractC10379bz0.m10864p(obtainStyledAttributes, "obtainStyledAttributes(...)");
        view.setHintTextColor(obtainStyledAttributes.getColorStateList(0));
    }

    public final void setReactTextViewManagerCallback(LC1 lc1) {
        this.reactTextViewManagerCallback = lc1;
    }

    @InterfaceC13680wB1(name = "returnKeyLabel")
    public final void setReturnKeyLabel(C13155sz1 view, String returnKeyLabel) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setImeActionLabel(returnKeyLabel, IME_ACTION_ID);
    }

    @InterfaceC13680wB1(name = "returnKeyType")
    public final void setReturnKeyType(C13155sz1 view, String returnKeyType) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setReturnKeyType(returnKeyType);
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "secureTextEntry")
    public final void setSecureTextEntry(C13155sz1 view, boolean password) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C14171zC1 c14171zC1 = Companion;
        int i = password ? 128 : 0;
        c14171zC1.getClass();
        C14171zC1.m36297c(view, 144, i);
        C14171zC1.m36295a(c14171zC1, view);
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "selectTextOnFocus")
    public final void setSelectTextOnFocus(C13155sz1 view, boolean selectTextOnFocus) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSelectTextOnFocus(selectTextOnFocus);
    }

    @InterfaceC13680wB1(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(C13155sz1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (color != null) {
            view.setHighlightColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        view.setHighlightColor(AbstractC13019s81.m34061D(context));
    }

    @InterfaceC13680wB1(customType = "Color", name = "selectionHandleColor")
    public final void setSelectionHandleColor(C13155sz1 view, Integer color) {
        int i;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            Drawable textSelectHandle = view.getTextSelectHandle();
            Drawable mutate = textSelectHandle != null ? textSelectHandle.mutate() : null;
            if (mutate == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Drawable textSelectHandleLeft = view.getTextSelectHandleLeft();
            Drawable mutate2 = textSelectHandleLeft != null ? textSelectHandleLeft.mutate() : null;
            if (mutate2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Drawable textSelectHandleRight = view.getTextSelectHandleRight();
            Drawable mutate3 = textSelectHandleRight != null ? textSelectHandleRight.mutate() : null;
            if (mutate3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (color != null) {
                BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN);
                mutate.setColorFilter(blendModeColorFilter);
                mutate2.setColorFilter(blendModeColorFilter);
                mutate3.setColorFilter(blendModeColorFilter);
            } else {
                mutate.clearColorFilter();
                mutate2.clearColorFilter();
                mutate3.clearColorFilter();
            }
            view.setTextSelectHandle(mutate);
            view.setTextSelectHandleLeft(mutate2);
            view.setTextSelectHandleRight(mutate3);
            return;
        }
        if (i2 == 28) {
            return;
        }
        int length = DRAWABLE_HANDLE_RESOURCES.length;
        for (int i3 = 0; i3 < length; i3++) {
            try {
                Field declaredField = C13155sz1.class.getDeclaredField(DRAWABLE_HANDLE_RESOURCES[i3]);
                declaredField.setAccessible(true);
                i = declaredField.getInt(view);
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
            if (i == 0) {
                return;
            }
            Drawable drawable = view.getContext().getDrawable(i);
            Drawable mutate4 = drawable != null ? drawable.mutate() : null;
            if (mutate4 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (color != null) {
                mutate4.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                mutate4.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Field declaredField3 = obj.getClass().getDeclaredField(DRAWABLE_HANDLE_FIELDS[i3]);
            declaredField3.setAccessible(true);
            declaredField3.set(obj, mutate4);
        }
    }

    @InterfaceC13680wB1(name = "submitBehavior")
    public final void setSubmitBehavior(C13155sz1 view, String submitBehavior) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSubmitBehavior(submitBehavior);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r6.equals("auto") == false) goto L26;
     */
    @android.annotation.SuppressLint({"WrongConstant"})
    @p000.InterfaceC13680wB1(name = "textAlign")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlign(p000.C13155sz1 r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            java.lang.String r0 = "justify"
            boolean r0 = r0.equals(r6)
            r1 = 3
            r2 = 1
            if (r0 == 0) goto L16
            r5.setJustificationMode(r2)
            r5.setGravityHorizontal$ReactAndroid_release(r1)
            return
        L16:
            r0 = 0
            r5.setJustificationMode(r0)
            if (r6 == 0) goto L63
            int r3 = r6.hashCode()
            switch(r3) {
                case -1364013995: goto L48;
                case 3005871: goto L3f;
                case 3317767: goto L32;
                case 108511772: goto L24;
                default: goto L23;
            }
        L23:
            goto L50
        L24:
            java.lang.String r1 = "right"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L2d
            goto L50
        L2d:
            r6 = 5
            r5.setGravityHorizontal$ReactAndroid_release(r6)
            return
        L32:
            java.lang.String r2 = "left"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L3b
            goto L50
        L3b:
            r5.setGravityHorizontal$ReactAndroid_release(r1)
            return
        L3f:
            java.lang.String r1 = "auto"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L63
            goto L50
        L48:
            java.lang.String r1 = "center"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L5f
        L50:
            java.lang.String r1 = "Invalid textAlign: "
            java.lang.String r6 = r1.concat(r6)
            java.lang.String r1 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r1, r6)
            r5.setGravityHorizontal$ReactAndroid_release(r0)
            return
        L5f:
            r5.setGravityHorizontal$ReactAndroid_release(r2)
            return
        L63:
            r5.setGravityHorizontal$ReactAndroid_release(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlign(sz1, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r4.equals("auto") == false) goto L22;
     */
    @p000.InterfaceC13680wB1(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlignVertical(p000.C13155sz1 r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            r0 = 0
            if (r4 == 0) goto L54
            int r1 = r4.hashCode()
            switch(r1) {
                case -1383228885: goto L37;
                case -1364013995: goto L28;
                case 115029: goto L19;
                case 3005871: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L3f
        L10:
            java.lang.String r1 = "auto"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L54
            goto L3f
        L19:
            java.lang.String r1 = "top"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L22
            goto L3f
        L22:
            r4 = 48
            r3.setGravityVertical$ReactAndroid_release(r4)
            return
        L28:
            java.lang.String r1 = "center"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L31
            goto L3f
        L31:
            r4 = 16
            r3.setGravityVertical$ReactAndroid_release(r4)
            return
        L37:
            java.lang.String r1 = "bottom"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L4e
        L3f:
            java.lang.String r1 = "Invalid textAlignVertical: "
            java.lang.String r4 = r1.concat(r4)
            java.lang.String r1 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r1, r4)
            r3.setGravityVertical$ReactAndroid_release(r0)
            return
        L4e:
            r4 = 80
            r3.setGravityVertical$ReactAndroid_release(r4)
            return
        L54:
            r3.setGravityVertical$ReactAndroid_release(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlignVertical(sz1, java.lang.String):void");
    }

    @InterfaceC13680wB1(name = "autoComplete")
    public final void setTextContentType(C13155sz1 view, String autoComplete) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (autoComplete == null) {
            setImportantForAutofill(view, 2);
            return;
        }
        if ("off".equals(autoComplete)) {
            setImportantForAutofill(view, 2);
            return;
        }
        Map<String, String> map = REACT_PROPS_AUTOFILL_HINTS_MAP;
        if (!map.containsKey(autoComplete)) {
            AbstractC13498v50.m35073s("ReactNative", "Invalid autoComplete: ".concat(autoComplete));
            setImportantForAutofill(view, 2);
            return;
        }
        String[] strArr = new String[1];
        String str = map.get(autoComplete);
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        strArr[0] = str;
        setAutofillHints(view, strArr);
    }

    @InterfaceC13680wB1(name = "textDecorationLine")
    public final void setTextDecorationLine(C13155sz1 view, String textDecorationLineString) {
        List list;
        Collection collection;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setPaintFlags(view.getPaintFlags() & (-25));
        if (textDecorationLineString == null) {
            return;
        }
        Pattern compile = Pattern.compile(" ");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        AbstractC13814x12.m35610V0(0);
        Matcher matcher = compile.matcher(textDecorationLineString);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i = 0;
            do {
                arrayList.add(textDecorationLineString.subSequence(i, matcher.start()).toString());
                i = matcher.end();
            } while (matcher.find());
            arrayList.add(textDecorationLineString.subSequence(i, textDecorationLineString.length()).toString());
            list = arrayList;
        } else {
            list = Uv2.m7483R(textDecorationLineString.toString());
        }
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    collection = AbstractC8207tz.m34820p1(list, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        collection = C12994s00.f56619a;
        for (String str : (String[]) collection.toArray(new String[0])) {
            if (AbstractC10379bz0.m10859k(str, "underline")) {
                view.setPaintFlags(view.getPaintFlags() | 8);
            } else if (AbstractC10379bz0.m10859k(str, "line-through")) {
                view.setPaintFlags(view.getPaintFlags() | 16);
            }
        }
    }

    @InterfaceC13680wB1(customType = "Color", name = "underlineColorAndroid")
    public final void setUnderlineColor(C13155sz1 view, Integer underlineColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        if (background.getConstantState() != null) {
            try {
                Drawable mutate = background.mutate();
                if (mutate == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                background = mutate;
            } catch (NullPointerException e) {
                AbstractC13498v50.m35063i(TAG, "NullPointerException when setting underlineColorAndroid for TextInput", e);
            }
        }
        if (underlineColor == null) {
            background.clearColorFilter();
        } else {
            background.setColorFilter(underlineColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "showSoftInputOnFocus")
    public final void showKeyboardOnFocus(C13155sz1 view, boolean showKeyboardOnFocus) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setShowSoftInputOnFocus(showKeyboardOnFocus);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final S92 reactContext, final C13155sz1 editText) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(editText, "editText");
        Companion.getClass();
        editText.setEventDispatcher(LV1.m4412z(reactContext, editText.getId()));
        editText.addTextChangedListener(new BC1(reactContext, editText));
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: xC1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ReactTextInputManager.addEventEmitters$lambda$2(S92.this, editText, view, z);
            }
        });
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: yC1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean addEventEmitters$lambda$3;
                addEventEmitters$lambda$3 = ReactTextInputManager.addEventEmitters$lambda$3(editText, reactContext, textView, i, keyEvent);
                return addEventEmitters$lambda$3;
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public AbstractC9783Uy1 createShadowNodeInstance() {
        return new AC1(null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C13155sz1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        C13155sz1 c13155sz1 = new C13155sz1(context);
        c13155sz1.setInputType(c13155sz1.getInputType() & (-131073));
        c13155sz1.setReturnKeyType("done");
        c13155sz1.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return c13155sz1;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C13155sz1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((ReactTextInputManager) view);
        if (view.f57490z) {
            view.f57490z = false;
            Typeface typeface = view.getTypeface();
            int i = view.f57459C;
            int i2 = view.f57458B;
            String str = view.f57457A;
            AssetManager assets = view.getContext().getAssets();
            AbstractC10379bz0.m10864p(assets, "getAssets(...)");
            view.setTypeface(FB1.m2142M(typeface, i, i2, str, assets));
            view.setPaintFlags((view.f57459C == -1 && view.f57458B == -1 && view.f57457A == null && view.getFontFeatureSettings() == null) ? view.getPaintFlags() & (-129) : view.getPaintFlags() | 128);
        }
        if (view.getInputType() != view.f57478n) {
            int selectionStart = view.getSelectionStart();
            int selectionEnd = view.getSelectionEnd();
            view.setInputType(view.f57478n);
            view.m34523f(selectionStart, selectionEnd);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(C13155sz1 view, int left, int top, int right, int bottom) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setPadding(left, top, right, bottom);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(C13155sz1 view, Object extraData) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(extraData, "extraData");
        if (extraData instanceof FC1) {
            FC1 fc1 = (FC1) extraData;
            Spannable spannable = fc1.f4089a;
            int i = (int) fc1.f4092d;
            int i2 = (int) fc1.f4093e;
            int i3 = (int) fc1.f4094f;
            int i4 = (int) fc1.f4095g;
            int i5 = -1;
            if (i != -1 || i2 != -1 || i3 != -1 || i4 != -1) {
                if (i == -1) {
                    i = view.getPaddingLeft();
                }
                if (i2 == -1) {
                    i2 = view.getPaddingTop();
                }
                if (i3 == -1) {
                    i3 = view.getPaddingRight();
                }
                if (i4 == -1) {
                    i4 = view.getPaddingBottom();
                }
                view.setPadding(i, i2, i3, i4);
            }
            if (fc1.f4091c) {
                int i6 = H82.f5501a;
                H02.m2915N(spannable, view);
            }
            if (view.getSelectionStart() == view.getSelectionEnd()) {
                Editable text = view.getText();
                i5 = spannable.length() - ((text != null ? text.length() : 0) - view.getSelectionStart());
            }
            int i7 = i5;
            view.m34524g(fc1);
            if (fc1.f4090b >= view.f57476l) {
                view.m34523f(i5, i7);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C13155sz1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(props, "props");
        AbstractC10379bz0.m10865q(stateWrapper, "stateWrapper");
        QwertyKeyListener qwertyKeyListener = C13155sz1.f57456O;
        if (view.getStateWrapper() == null) {
            view.setPadding(0, 0, 0, 0);
        }
        view.setStateWrapper(stateWrapper);
        ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
        if (stateDataMapBuffer != null) {
            return getReactTextUpdate(view, props, stateDataMapBuffer);
        }
        return null;
    }

    private final void setImportantForAutofill(C13155sz1 view, int mode) {
        view.setImportantForAutofill(mode);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @InterfaceC7607lR
    public void receiveCommand(C13155sz1 reactEditText, int commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(reactEditText, "reactEditText");
        if (commandId == 1) {
            receiveCommand(reactEditText, "focus", args);
        } else if (commandId == 2) {
            receiveCommand(reactEditText, "blur", args);
        } else {
            if (commandId != 4) {
                return;
            }
            receiveCommand(reactEditText, "setTextAndSelection", args);
        }
    }

    public final AbstractC9783Uy1 createShadowNodeInstance(LC1 reactTextViewManagerCallback) {
        return new AC1(reactTextViewManagerCallback);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        if (r15 != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        if (r15 != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getReactTextUpdate(p000.C13155sz1 r13, p000.C11398iC1 r14, p000.CV0 r15) {
        /*
            r12 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r13, r0)
            java.lang.String r0 = "props"
            p000.AbstractC10379bz0.m10865q(r14, r0)
            java.lang.String r0 = "state"
            p000.AbstractC10379bz0.m10865q(r15, r0)
            int r0 = r15.getF26763c()
            if (r0 != 0) goto L17
            r13 = 0
            return r13
        L17:
            r0 = 0
            CV0 r1 = r15.mo1214A(r0)
            r2 = 1
            CV0 r3 = r15.mo1214A(r2)
            ib r4 = p000.AbstractC10575d92.f43181a
            android.content.Context r4 = r13.getContext()
            java.lang.String r5 = "getContext(...)"
            p000.AbstractC10379bz0.m10864p(r4, r5)
            LC1 r5 = r12.reactTextViewManagerCallback
            android.text.Spannable r7 = p000.AbstractC10575d92.m28778g(r4, r1, r5)
            r4 = 2
            java.lang.String r3 = r3.getString(r4)
            if (r3 == 0) goto L49
            java.lang.String r5 = "balanced"
            boolean r5 = r3.equals(r5)
            if (r5 != 0) goto L4d
            java.lang.String r4 = "simple"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L4b
        L49:
            r10 = r2
            goto L4e
        L4b:
            r10 = r0
            goto L4e
        L4d:
            r10 = r4
        L4e:
            int r3 = r13.getJustificationMode()
            r4 = 3
            int r8 = r15.getInt(r4)
            boolean r15 = p000.AbstractC10575d92.m28782k(r1)
            int r13 = r13.getGravityHorizontal$ReactAndroid_release()
            java.lang.String r1 = "textAlign"
            boolean r5 = r14.m30255c(r1)
            java.lang.String r6 = "justify"
            if (r5 != 0) goto L6b
            r9 = r13
            goto Laf
        L6b:
            java.lang.String r13 = r14.m30254b()
            boolean r5 = r6.equals(r13)
            if (r5 == 0) goto L77
        L75:
            r9 = r4
            goto Laf
        L77:
            if (r13 == 0) goto Lae
            java.lang.String r5 = "auto"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L82
            goto Lae
        L82:
            java.lang.String r5 = "left"
            boolean r5 = r5.equals(r13)
            r9 = 5
            if (r5 == 0) goto L8e
            if (r15 == 0) goto L75
            goto Laf
        L8e:
            java.lang.String r5 = "right"
            boolean r5 = r5.equals(r13)
            if (r5 == 0) goto L99
            if (r15 == 0) goto Laf
            goto L75
        L99:
            java.lang.String r15 = "center"
            boolean r15 = r15.equals(r13)
            if (r15 == 0) goto La3
            r9 = r2
            goto Laf
        La3:
            java.lang.String r15 = "Invalid textAlign: "
            java.lang.String r13 = r15.concat(r13)
            java.lang.String r15 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r15, r13)
        Lae:
            r9 = r0
        Laf:
            boolean r13 = r14.m30255c(r1)
            if (r13 != 0) goto Lb7
            r11 = r3
            goto Lc4
        Lb7:
            java.lang.String r13 = r14.m30254b()
            boolean r13 = r6.equals(r13)
            if (r13 == 0) goto Lc3
            r11 = r2
            goto Lc4
        Lc3:
            r11 = r0
        Lc4:
            FC1 r6 = new FC1
            r6.<init>(r7, r8, r9, r10, r11)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.getReactTextUpdate(sz1, iC1, CV0):java.lang.Object");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C13155sz1 reactEditText, String commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(reactEditText, "reactEditText");
        AbstractC10379bz0.m10865q(commandId, "commandId");
        switch (commandId.hashCode()) {
            case -1699362314:
                if (!commandId.equals("blurTextInput")) {
                    return;
                }
                break;
            case 3027047:
                if (!commandId.equals("blur")) {
                    return;
                }
                break;
            case 97604824:
                if (!commandId.equals("focus")) {
                    return;
                }
                reactEditText.m34526i();
                return;
            case 1427010500:
                if (commandId.equals("setTextAndSelection")) {
                    if (args != null) {
                        int i = args.getInt(0);
                        if (i == -1) {
                            return;
                        }
                        int i2 = args.getInt(2);
                        int i3 = args.getInt(3);
                        if (i3 == -1) {
                            i3 = i2;
                        }
                        if (!args.isNull(1)) {
                            FC1 reactTextUpdate = getReactTextUpdate(args.getString(1), i);
                            AbstractC10379bz0.m10865q(reactTextUpdate, "reactTextUpdate");
                            reactEditText.f57473i = true;
                            reactEditText.m34524g(reactTextUpdate);
                            reactEditText.f57473i = false;
                        }
                        if (i >= reactEditText.f57476l) {
                            reactEditText.m34523f(i2, i3);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                return;
            case 1690703013:
                if (!commandId.equals("focusTextInput")) {
                    return;
                }
                reactEditText.m34526i();
                return;
            default:
                return;
        }
        reactEditText.m34521d();
    }
}
