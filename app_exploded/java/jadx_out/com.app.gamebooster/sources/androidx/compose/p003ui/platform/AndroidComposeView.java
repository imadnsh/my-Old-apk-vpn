package androidx.compose.p003ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.lifecycle.DefaultLifecycleObserver;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.utils.C5668j;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.IOUtils;
import p000.A91;
import p000.AJ1;
import p000.AR1;
import p000.AbstractC0175Ce;
import p000.AbstractC0492HP;
import p000.AbstractC0677K8;
import p000.AbstractC0766LQ;
import p000.AbstractC0804Lz;
import p000.AbstractC10188ap2;
import p000.AbstractC10216az0;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC10674do1;
import p000.AbstractC11000fo1;
import p000.AbstractC11039g11;
import p000.AbstractC11621je0;
import p000.AbstractC11715k91;
import p000.AbstractC11831kt2;
import p000.AbstractC12586pY0;
import p000.AbstractC13145sw0;
import p000.AbstractC13220tP0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC13935xn2;
import p000.AbstractC13963xx0;
import p000.AbstractC14007yB2;
import p000.AbstractC1530X4;
import p000.AbstractC1676ZI;
import p000.AbstractC1972bl;
import p000.AbstractC6740i8;
import p000.AbstractC7626li;
import p000.AbstractC9028Gz0;
import p000.AbstractC9173Jq1;
import p000.AbstractC9277Lo1;
import p000.AbstractC9462Pa0;
import p000.AbstractC9793Vc1;
import p000.BJ1;
import p000.Bn2;
import p000.C0208D8;
import p000.C0238Db;
import p000.C0272E8;
import p000.C0337F9;
import p000.C0472H8;
import p000.C0495HS;
import p000.C0602J8;
import p000.C0789Ll;
import p000.C10251bA2;
import p000.C1028PQ;
import p000.C10443cO0;
import p000.C10517cq1;
import p000.C10607dO0;
import p000.C1081QC;
import p000.C10987fk0;
import p000.C11313hk0;
import p000.C11403iE1;
import p000.C11528j11;
import p000.C11603jX0;
import p000.C11612jb0;
import p000.C11729kE1;
import p000.C11766kX0;
import p000.C11802kk0;
import p000.C1181Rh;
import p000.C12092mX0;
import p000.C12093mX1;
import p000.C12256nX1;
import p000.C12515p31;
import p000.C1253Sp;
import p000.C12678q31;
import p000.C12891rN1;
import p000.C13069sV0;
import p000.C13123so2;
import p000.C13132sr2;
import p000.C1320Ts;
import p000.C13286to2;
import p000.C13316ty2;
import p000.C1336U7;
import p000.C13429ui0;
import p000.C13646w00;
import p000.C13663w52;
import p000.C13697wJ0;
import p000.C14022yJ0;
import p000.C1488WR;
import p000.C1705Zk;
import p000.C1732a8;
import p000.C1980bt;
import p000.C2039cl;
import p000.C6413d8;
import p000.C6429dO;
import p000.C6495eR;
import p000.C6505eZ;
import p000.C6539f3;
import p000.C6574fb;
import p000.C6608g8;
import p000.C6674h8;
import p000.C6734i3;
import p000.C7656m8;
import p000.C7684ma;
import p000.C7719n8;
import p000.C7818oa;
import p000.C7870p8;
import p000.C7886pO;
import p000.C7899pa;
import p000.C7945qE;
import p000.C7954qN;
import p000.C7968qb;
import p000.C8005r8;
import p000.C8014rH;
import p000.C8024rR;
import p000.C8082s8;
import p000.C8112sc;
import p000.C8120sk;
import p000.C8151t8;
import p000.C8217u8;
import p000.C8249ue;
import p000.C8283v8;
import p000.C8380wd;
import p000.C8397wu;
import p000.C8543z2;
import p000.C8806Cw0;
import p000.C8808Cx0;
import p000.C9030Ha0;
import p000.C9076Hw0;
import p000.C9130Iw0;
import p000.C9184Jw0;
import p000.C9267Lj1;
import p000.C9292Lw0;
import p000.C9321Mj1;
import p000.C9433Ol1;
import p000.C9558Qu0;
import p000.C9786Va0;
import p000.C9873Wp1;
import p000.C9894Xa0;
import p000.E31;
import p000.En2;
import p000.EnumC10270bJ0;
import p000.EnumC10797eb0;
import p000.EnumC11684jz0;
import p000.EnumC13208tJ0;
import p000.FB1;
import p000.G92;
import p000.HL1;
import p000.HN0;
import p000.I92;
import p000.IF1;
import p000.IK1;
import p000.InterfaceC0481HG;
import p000.InterfaceC10204av0;
import p000.InterfaceC10280bO0;
import p000.InterfaceC11668jt2;
import p000.InterfaceC12777qi0;
import p000.InterfaceC13044sI1;
import p000.InterfaceC13122so1;
import p000.InterfaceC13254te0;
import p000.InterfaceC13400uX1;
import p000.InterfaceC13432uj0;
import p000.InterfaceC13449uo2;
import p000.InterfaceC14185zJ1;
import p000.InterfaceC1639Yk;
import p000.InterfaceC1916at;
import p000.InterfaceC2015cR;
import p000.InterfaceC7607lR;
import p000.InterfaceC7855ou;
import p000.InterfaceC8655Ab0;
import p000.InterfaceC8943Fj1;
import p000.InterfaceC9033Hb0;
import p000.InterfaceC9159Jj1;
import p000.InterfaceC9238Kw0;
import p000.InterfaceC9423Og1;
import p000.InterfaceC9570Ra0;
import p000.InterfaceC9657Sp1;
import p000.InterfaceC9678Ta0;
import p000.InterfaceC9711Tp1;
import p000.InterfaceC9927Xp1;
import p000.JP1;
import p000.KP1;
import p000.Kv2;
import p000.LV1;
import p000.O31;
import p000.O82;
import p000.PH1;
import p000.Q82;
import p000.QM0;
import p000.QP1;
import p000.Qn2;
import p000.RQ1;
import p000.RunnableC0399G6;
import p000.RunnableC1464W3;
import p000.RunnableC7441j;
import p000.RunnableC7451j8;
import p000.RunnableC7579l;
import p000.RunnableC9886Ww0;
import p000.SP1;
import p000.ST0;
import p000.ScrollCaptureCallbackC0947OB;
import p000.T41;
import p000.TA1;
import p000.TP1;
import p000.Ti2;
import p000.UP1;
import p000.VW0;
import p000.VW1;
import p000.ViewOnAttachStateChangeListenerC0141C8;
import p000.ViewOnAttachStateChangeListenerC1210S8;
import p000.ViewOnDragListenerC7657m9;
import p000.WX0;
import p000.X31;
import p000.X81;
import p000.XD0;
import p000.XN0;
import p000.XW0;
import p000.Y51;
import p000.YE1;
import p000.Yo2;
import p000.Z11;
import p000.Z32;
import p000.ZT0;
import p000.Zo2;

@Metadata(m32049d1 = {"\u0000ª\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b:\u0005À\u0002\u001cÁ\u0002J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\u00142\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00140\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\f¢\u0006\u0004\b\"\u0010#R*\u0010-\u001a\u0004\u0018\u00010$8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u00103\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R$\u0010;\u001a\u0004\u0018\u0001048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010B\u001a\u00020<2\u0006\u0010=\u001a\u00020<8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR+\u0010K\u001a\u00020C2\u0006\u0010D\u001a\u00020C8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010Q\u001a\u00020L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR*\u0010Y\u001a\u00020R2\u0006\u0010=\u001a\u00020R8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001a\u0010_\u001a\u00020Z8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010e\u001a\u00020`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0017\u0010k\u001a\u00020f8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR \u0010r\u001a\u00020l8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\bm\u0010n\u0012\u0004\bq\u0010,\u001a\u0004\bo\u0010pR \u0010x\u001a\b\u0012\u0004\u0012\u00020l0s8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001a\u0010~\u001a\u00020y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u001f\u0010\u0084\u0001\u001a\u00020\u007f8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R \u0010\u008a\u0001\u001a\u00030\u0085\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0098\u0001\u001a\u00030\u0093\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R \u0010\u009e\u0001\u001a\u00030\u0099\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R \u0010¤\u0001\u001a\u00030\u009f\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R3\u0010«\u0001\u001a\u00030¥\u00012\u0007\u0010D\u001a\u00030¥\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b¦\u0001\u0010F\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R\"\u0010±\u0001\u001a\u0005\u0018\u00010¬\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R \u0010·\u0001\u001a\u00030²\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R \u0010½\u0001\u001a\u00030¸\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R \u0010Ã\u0001\u001a\u00030¾\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R1\u0010Ì\u0001\u001a\u00030Ä\u00018V@\u0016X\u0096\u000e¢\u0006\u001f\n\u0006\bÅ\u0001\u0010Æ\u0001\u0012\u0005\bË\u0001\u0010,\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R/\u0010Ò\u0001\u001a\u00020\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0006\bÍ\u0001\u0010¦\u0001\u0012\u0005\bÑ\u0001\u0010,\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0005\bÐ\u0001\u0010\u0016R5\u0010Ø\u0001\u001a\u0004\u0018\u00010\u001c2\b\u0010D\u001a\u0004\u0018\u00010\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0005\bÓ\u0001\u0010F\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R\"\u0010Ü\u0001\u001a\u0004\u0018\u00010\u001c8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Õ\u0001R'\u0010ã\u0001\u001a\u00030Ý\u00018\u0016X\u0097\u0004¢\u0006\u0017\n\u0006\bÞ\u0001\u0010ß\u0001\u0012\u0005\bâ\u0001\u0010,\u001a\u0006\bà\u0001\u0010á\u0001R \u0010é\u0001\u001a\u00030ä\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R'\u0010ð\u0001\u001a\u00030ê\u00018\u0016X\u0097\u0004¢\u0006\u0017\n\u0006\bë\u0001\u0010ì\u0001\u0012\u0005\bï\u0001\u0010,\u001a\u0006\bí\u0001\u0010î\u0001R3\u0010÷\u0001\u001a\u00030ñ\u00012\u0007\u0010D\u001a\u00030ñ\u00018V@RX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\bò\u0001\u0010F\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R3\u0010þ\u0001\u001a\u00030ø\u00012\u0007\u0010D\u001a\u00030ø\u00018V@RX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\bù\u0001\u0010F\u001a\u0006\bú\u0001\u0010û\u0001\"\u0006\bü\u0001\u0010ý\u0001R \u0010\u0084\u0002\u001a\u00030ÿ\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R \u0010\u008a\u0002\u001a\u00030\u0085\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R \u0010\u0090\u0002\u001a\u00030\u008b\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008c\u0002\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002R \u0010\u0096\u0002\u001a\u00030\u0091\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0092\u0002\u0010\u0093\u0002\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0017\u0010\u0099\u0002\u001a\u00020!8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0018\u0010\u009d\u0002\u001a\u00030\u009a\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R*\u0010\u009e\u0002\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009e\u0002\u0010\u009f\u0002\u001a\u0006\b \u0002\u0010¡\u0002\"\u0005\b¢\u0002\u0010\u001aR\u001a\u0010¦\u0002\u001a\u0005\u0018\u00010£\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¤\u0002\u0010¥\u0002R\u001a\u0010ª\u0002\u001a\u0005\u0018\u00010§\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¨\u0002\u0010©\u0002R\u0018\u0010®\u0002\u001a\u00030«\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b¬\u0002\u0010\u00ad\u0002R\u0017\u0010°\u0002\u001a\u00020\u00128VX\u0096\u0004¢\u0006\b\u001a\u0006\b¯\u0002\u0010Ï\u0001R\u0018\u0010²\u0002\u001a\u00030Ä\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b±\u0002\u0010È\u0001R\u0018\u0010¶\u0002\u001a\u00030³\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b´\u0002\u0010µ\u0002R\u0018\u0010º\u0002\u001a\u00030·\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¸\u0002\u0010¹\u0002R\u0018\u0010¼\u0002\u001a\u00030Ä\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b»\u0002\u0010È\u0001R\u0019\u0010¿\u0002\u001a\u0004\u0018\u00010\u00008VX\u0096\u0004¢\u0006\b\u001a\u0006\b½\u0002\u0010¾\u0002¨\u0006Â\u0002"}, m32050d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/ViewGroup;", "LJj1;", "Lso1;", "", "LXW0;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "LOg1;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "LRa0;", "", "getImportantForAutofill", "()I", "LiE1;", "getEmbeddedViewFocusRect", "()LiE1;", "", "intervalMillis", "LTi2;", "setAccessibilityEventBatchIntervalMillis", "(J)V", "LzJ1;", "handler", "setUncaughtExceptionHandler", "(LzJ1;)V", "Lkotlin/Function1;", "Lm8;", "callback", "setOnViewTreeOwnersAvailable", "(Lkotlin/jvm/functions/Function1;)V", "accessibilityId", "Landroid/view/View;", "findViewByAccessibilityIdTraversal", "(I)Landroid/view/View;", "LQu0;", "c", "LQu0;", "getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui", "()LQu0;", "setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui", "(LQu0;)V", "getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations", "()V", "primaryDirectionalMotionAxisOverride", "LwJ0;", "d", "LwJ0;", "getSharedDrawScope", "()LwJ0;", "sharedDrawScope", "LbO0;", "e", "LbO0;", "getFrameEndScheduler$ui", "()LbO0;", "setFrameEndScheduler$ui", "(LbO0;)V", "frameEndScheduler", "LsI1;", "value", "g", "LsI1;", "getRetainedValuesStore", "()LsI1;", "retainedValuesStore", "LcR;", "<set-?>", "j", "LV31;", "getDensity", "()LcR;", "setDensity", "(LcR;)V", "density", "LTa0;", "m", "LTa0;", "getFocusOwner", "()LTa0;", "focusOwner", "LHG;", "n", "LHG;", "getCoroutineContext", "()LHG;", "setCoroutineContext", "(LHG;)V", "coroutineContext", "Lm9;", "o", "Lm9;", "getDragAndDropManager", "()Lm9;", "dragAndDropManager", "LBn2;", AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, "LBn2;", "getViewConfiguration", "()LBn2;", "viewConfiguration", "LWw0;", "s", "LWw0;", "getInsetsListener", "()LWw0;", "insetsListener", "Landroidx/compose/ui/node/LayoutNode;", "t", "Landroidx/compose/ui/node/LayoutNode;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "getRoot$annotations", "root", "Lp31;", "u", "Lp31;", "getLayoutNodes", "()Lp31;", "layoutNodes", "LkE1;", "v", "LkE1;", "getRectManager", "()LkE1;", "rectManager", "LAJ1;", "w", "LAJ1;", "getRootForTest", "()LAJ1;", "rootForTest", "LTP1;", "x", "LTP1;", "getSemanticsOwner", "()LTP1;", "semanticsOwner", "LS8;", "z", "LS8;", "getContentCaptureManager$ui", "()LS8;", "setContentCaptureManager$ui", "(LS8;)V", "contentCaptureManager", "LU7;", "A", "LU7;", "getAccessibilityManager", "()LU7;", "accessibilityManager", "Lqi0;", "B", "Lqi0;", "getGraphicsContext", "()Lqi0;", "graphicsContext", "Lcl;", "C", "Lcl;", "getAutofillTree", "()Lcl;", "autofillTree", "Landroid/content/res/Configuration;", "J", "getConfiguration", "()Landroid/content/res/Configuration;", "setConfiguration", "(Landroid/content/res/Configuration;)V", C5668j.f41191c, "La8;", "L", "La8;", "get_autofillManager$ui", "()La8;", "_autofillManager", "Lh8;", "N", "Lh8;", "getClipboardManager", "()Lh8;", "clipboardManager", "Lg8;", "O", "Lg8;", "getClipboard", "()Lg8;", "clipboard", "LMj1;", "P", "LMj1;", "getSnapshotObserver", "()LMj1;", "snapshotObserver", "", "Q", "Z", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "(Z)V", "getShowLayoutBounds$annotations", "showLayoutBounds", "d0", "getLastMatrixRecalculationAnimationTime$ui", "()J", "setLastMatrixRecalculationAnimationTime$ui", "getLastMatrixRecalculationAnimationTime$ui$annotations", "lastMatrixRecalculationAnimationTime", "g0", "get_viewTreeOwners", "()Lm8;", "set_viewTreeOwners", "(Lm8;)V", "_viewTreeOwners", "h0", "Ld02;", "getViewTreeOwners", "viewTreeOwners", "LO82;", "k0", "LO82;", "getTextInputService", "()LO82;", "getTextInputService$annotations", "textInputService", "LuX1;", "m0", "LuX1;", "getSoftwareKeyboardController", "()LuX1;", "softwareKeyboardController", "LAb0;", "n0", "LAb0;", "getFontLoader", "()LAb0;", "getFontLoader$annotations", "fontLoader", "LHb0;", "o0", "getFontFamilyResolver", "()LHb0;", "setFontFamilyResolver", "(LHb0;)V", "fontFamilyResolver", "LbJ0;", "p0", "getLayoutDirection", "()LbJ0;", "setLayoutDirection", "(LbJ0;)V", "layoutDirection", "Luj0;", "q0", "Luj0;", "getHapticFeedBack", "()Luj0;", "hapticFeedBack", "Lj11;", "s0", "Lj11;", "getModifierLocalManager", "()Lj11;", "modifierLocalManager", "LG92;", "t0", "LG92;", "getTextToolbar", "()LG92;", "textToolbar", "LTp1;", "J0", "LTp1;", "getPointerIconService", "()LTp1;", "pointerIconService", "getView", "()Landroid/view/View;", AdaptyUiEventListener.VIEW, "Ljt2;", "getWindowInfo", "()Ljt2;", "windowInfo", "uncaughtExceptionHandler", "LzJ1;", "getUncaughtExceptionHandler$ui", "()LzJ1;", "setUncaughtExceptionHandler$ui", "LYk;", "getAutofill", "()LYk;", "autofill", "Lbl;", "getAutofillManager", "()Lbl;", "autofillManager", "LDb;", "getAndroidViewsHandler$ui", "()LDb;", "androidViewsHandler", "getMeasureIteration", "measureIteration", "getHasPendingMeasureOrLayout", "hasPendingMeasureOrLayout", "Ldo1;", "getPlacementScope", "()Ldo1;", "placementScope", "LKw0;", "getInputModeManager", "()LKw0;", "inputModeManager", "getScrollCaptureInProgress$ui", "scrollCaptureInProgress", "getOutOfFrameExecutor", "()Landroidx/compose/ui/platform/AndroidComposeView;", "outOfFrameExecutor", "az0", "l8", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidComposeView extends ViewGroup implements InterfaceC9159Jj1, InterfaceC13122so1, AJ1, XW0, DefaultLifecycleObserver, InterfaceC9423Og1, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, InterfaceC9570Ra0 {

    /* renamed from: K0 */
    public static Class f20689K0;

    /* renamed from: L0 */
    public static Method f20690L0;

    /* renamed from: M0 */
    public static Method f20691M0;

    /* renamed from: N0 */
    public static final E31 f20692N0 = new E31();

    /* renamed from: O0 */
    public static RunnableC0399G6 f20693O0;

    /* renamed from: P0 */
    public static Method f20694P0;

    /* renamed from: A, reason: from kotlin metadata */
    public final C1336U7 accessibilityManager;

    /* renamed from: A0 */
    public final RunnableC1464W3 f20696A0;

    /* renamed from: B */
    public final C0337F9 f20697B;

    /* renamed from: B0 */
    public final RunnableC7451j8 f20698B0;

    /* renamed from: C, reason: from kotlin metadata */
    public final C2039cl autofillTree;

    /* renamed from: C0 */
    public boolean f20700C0;

    /* renamed from: D */
    public final E31 f20701D;

    /* renamed from: D0 */
    public final C1253Sp f20702D0;

    /* renamed from: E */
    public E31 f20703E;

    /* renamed from: E0 */
    public final C8217u8 f20704E0;

    /* renamed from: F */
    public boolean f20705F;

    /* renamed from: F0 */
    public final InterfaceC1916at f20706F0;

    /* renamed from: G */
    public boolean f20707G;

    /* renamed from: G0 */
    public boolean f20708G0;

    /* renamed from: H */
    public final C6429dO f20709H;

    /* renamed from: H0 */
    public final C13316ty2 f20710H0;

    /* renamed from: I */
    public final C8112sc f20711I;

    /* renamed from: I0 */
    public View f20712I0;

    /* renamed from: J */
    public final C9433Ol1 f20713J;

    /* renamed from: J0 */
    public final C8082s8 f20714J0;

    /* renamed from: K */
    public final C1320Ts f20715K;

    /* renamed from: L, reason: from kotlin metadata */
    public final C1732a8 _autofillManager;

    /* renamed from: M */
    public boolean f20717M;

    /* renamed from: N, reason: from kotlin metadata */
    public final C6674h8 clipboardManager;

    /* renamed from: O, reason: from kotlin metadata */
    public final C6608g8 clipboard;

    /* renamed from: P, reason: from kotlin metadata */
    public final C9321Mj1 snapshotObserver;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean showLayoutBounds;

    /* renamed from: R */
    public C0238Db f20722R;

    /* renamed from: S */
    public C7945qE f20723S;

    /* renamed from: T */
    public boolean f20724T;

    /* renamed from: U */
    public final C11766kX0 f20725U;

    /* renamed from: V */
    public long f20726V;

    /* renamed from: W */
    public final int[] f20727W;

    /* renamed from: a */
    public long f20728a;

    /* renamed from: a0 */
    public final float[] f20729a0;

    /* renamed from: b */
    public final boolean f20730b;

    /* renamed from: b0 */
    public final float[] f20731b0;

    /* renamed from: c, reason: from kotlin metadata */
    public C9558Qu0 primaryDirectionalMotionAxisOverride;

    /* renamed from: c0 */
    public final float[] f20733c0;

    /* renamed from: d, reason: from kotlin metadata */
    public final C13697wJ0 sharedDrawScope;

    /* renamed from: d0, reason: from kotlin metadata */
    public long lastMatrixRecalculationAnimationTime;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC10280bO0 frameEndScheduler;

    /* renamed from: e0 */
    public boolean f20737e0;

    /* renamed from: f */
    public C10443cO0 f20738f;

    /* renamed from: f0 */
    public long f20739f0;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC13044sI1 retainedValuesStore;

    /* renamed from: g0 */
    public final C9433Ol1 f20741g0;

    /* renamed from: h */
    public final C1181Rh f20742h;

    /* renamed from: h0 */
    public final C8024rR f20743h0;

    /* renamed from: i */
    public final RunnableC7451j8 f20744i;

    /* renamed from: i0 */
    public Function1 f20745i0;

    /* renamed from: j */
    public final C9433Ol1 f20746j;

    /* renamed from: j0 */
    public final Q82 f20747j0;

    /* renamed from: k */
    public final View f20748k;

    /* renamed from: k0, reason: from kotlin metadata */
    public final O82 textInputService;

    /* renamed from: l */
    public final boolean f20750l;

    /* renamed from: l0 */
    public final AtomicReference f20751l0;

    /* renamed from: m */
    public final C9786Va0 f20752m;

    /* renamed from: m0 */
    public final C1028PQ f20753m0;

    /* renamed from: n, reason: from kotlin metadata */
    public InterfaceC0481HG coroutineContext;

    /* renamed from: n0 */
    public final X81 f20755n0;

    /* renamed from: o, reason: from kotlin metadata */
    public final ViewOnDragListenerC7657m9 dragAndDropManager;

    /* renamed from: o0 */
    public final C9433Ol1 f20757o0;

    /* renamed from: p */
    public final QM0 f20758p;

    /* renamed from: p0 */
    public final C9433Ol1 f20759p0;

    /* renamed from: q */
    public final C8397wu f20760q;

    /* renamed from: q0 */
    public final C7886pO f20761q0;

    /* renamed from: r */
    public final C7968qb f20762r;

    /* renamed from: r0 */
    public final C9292Lw0 f20763r0;

    /* renamed from: s, reason: from kotlin metadata */
    public final RunnableC9886Ww0 insetsListener;

    /* renamed from: s0, reason: from kotlin metadata */
    public final C11528j11 modifierLocalManager;

    /* renamed from: t, reason: from kotlin metadata */
    public final LayoutNode root;

    /* renamed from: t0 */
    public final C6574fb f20767t0;

    /* renamed from: u, reason: from kotlin metadata */
    public final C12515p31 layoutNodes;

    /* renamed from: u0 */
    public MotionEvent f20769u0;

    /* renamed from: v, reason: from kotlin metadata */
    public final C11729kE1 rectManager;

    /* renamed from: v0 */
    public long f20771v0;

    /* renamed from: w */
    public final AndroidComposeView f20772w;

    /* renamed from: w0 */
    public final PH1 f20773w0;

    /* renamed from: x, reason: from kotlin metadata */
    public final TP1 semanticsOwner;

    /* renamed from: x0 */
    public final E31 f20775x0;

    /* renamed from: y */
    public final ViewOnAttachStateChangeListenerC0141C8 f20776y;

    /* renamed from: y0 */
    public float f20777y0;

    /* renamed from: z, reason: from kotlin metadata */
    public ViewOnAttachStateChangeListenerC1210S8 contentCaptureManager;

    /* renamed from: z0 */
    public float f20779z0;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidComposeView(Context context, InterfaceC0481HG interfaceC0481HG) {
        super(context);
        C1980bt c1980bt;
        this.f20728a = 9205357640488583168L;
        int i = 1;
        this.f20730b = true;
        this.sharedDrawScope = new C13697wJ0();
        this.retainedValuesStore = TA1.f14522d;
        this.f20742h = new C1181Rh();
        int i2 = 0;
        this.f20744i = new RunnableC7451j8(this, i2);
        C6495eR m33273a = AbstractC12586pY0.m33273a(context);
        C6505eZ c6505eZ = C6505eZ.f44224h;
        this.f20746j = new C9433Ol1(m33273a, c6505eZ);
        int i3 = Build.VERSION.SDK_INT;
        boolean z = i3 >= 35;
        this.f20750l = z;
        C13646w00 c13646w00 = new C13646w00();
        this.f20752m = new C9786Va0(this, this);
        this.coroutineContext = interfaceC0481HG;
        this.dragAndDropManager = new ViewOnDragListenerC7657m9();
        this.f20758p = new QM0();
        this.f20760q = new C8397wu();
        this.f20762r = new C7968qb(ViewConfiguration.get(context));
        this.insetsListener = new RunnableC9886Ww0();
        LayoutNode layoutNode = new LayoutNode(3);
        layoutNode.m9490f0(BJ1.f972c);
        layoutNode.m9486c0(getDensity());
        layoutNode.m9494h0(getViewConfiguration());
        layoutNode.m9492g0(new C8283v8(this).then(((C9786Va0) getFocusOwner()).f16343e).then(getDragAndDropManager().f52154c));
        this.root = layoutNode;
        C12515p31 c12515p31 = AbstractC13963xx0.f60838a;
        this.layoutNodes = new C12515p31();
        m36443getLayoutNodes();
        this.rectManager = new C11729kE1();
        this.f20772w = this;
        this.semanticsOwner = new TP1(getRoot(), c13646w00, m36443getLayoutNodes());
        ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C8 = new ViewOnAttachStateChangeListenerC0141C8(this);
        this.f20776y = viewOnAttachStateChangeListenerC0141C8;
        this.contentCaptureManager = new ViewOnAttachStateChangeListenerC1210S8(this, new C7870p8(0, this, AbstractC0677K8.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, 0));
        C1336U7 c1336u7 = new C1336U7();
        Object systemService = context.getSystemService("accessibility");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = c1336u7;
        this.f20697B = new C0337F9(this);
        this.autofillTree = new C2039cl();
        this.f20701D = new E31();
        this.f20709H = new C6429dO(1);
        LayoutNode root = getRoot();
        C8112sc c8112sc = new C8112sc();
        c8112sc.f57088b = root;
        c8112sc.f57089c = new C11313hk0((C8806Cw0) root.f20651G.f55489d);
        c8112sc.f57090d = new C13132sr2(24);
        c8112sc.f57091e = new C11802kk0();
        this.f20711I = c8112sc;
        this.f20713J = AbstractC11621je0.m31648I(new Configuration(context.getResources().getConfiguration()));
        this.f20715K = new C1320Ts(this, getAutofillTree());
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw AbstractC0804Lz.m4600q("Autofill service could not be located.");
        }
        this._autofillManager = new C1732a8(new T41(autofillManager, 22), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.clipboardManager = new C6674h8(context);
        this.clipboard = new C6608g8(getClipboardManager());
        this.snapshotObserver = new C9321Mj1(new C7719n8(this, 2));
        this.f20725U = new C11766kX0(getRoot());
        long j = Integer.MAX_VALUE;
        this.f20726V = (j & 4294967295L) | (j << 32);
        this.f20727W = new int[]{0, 0};
        float[] m7635a = VW0.m7635a();
        this.f20729a0 = m7635a;
        this.f20731b0 = VW0.m7635a();
        this.f20733c0 = VW0.m7635a();
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.f20739f0 = 9187343241974906880L;
        this.f20741g0 = AbstractC11621je0.m31648I(null);
        this.f20743h0 = AbstractC11621je0.m31691t(new C8217u8(this, i));
        Q82 q82 = new Q82(getView(), this);
        this.f20747j0 = q82;
        this.textInputService = new O82(q82);
        this.f20751l0 = new AtomicReference(null);
        this.f20753m0 = new C1028PQ(getTextInputService());
        this.f20755n0 = new X81(11);
        this.f20757o0 = new C9433Ol1(AbstractC9028Gz0.m2851I(context), c6505eZ);
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = AbstractC9462Pa0.f11662a;
        EnumC10270bJ0 enumC10270bJ0 = layoutDirection != 0 ? layoutDirection != 1 ? null : EnumC10270bJ0.f21743b : EnumC10270bJ0.f21742a;
        this.f20759p0 = AbstractC11621je0.m31648I(enumC10270bJ0 == null ? EnumC10270bJ0.f21742a : enumC10270bJ0);
        this.f20761q0 = new C7886pO(this, i);
        this.f20763r0 = new C9292Lw0(isInTouchMode() ? 1 : 2, new C7719n8(this, i2));
        C11528j11 c11528j11 = new C11528j11();
        new X31(new C0789Ll[16]);
        new X31(new FB1[16]);
        new X31(new LayoutNode[16]);
        new X31(new FB1[16]);
        this.modifierLocalManager = c11528j11;
        C6574fb c6574fb = new C6574fb();
        new C7684ma(c6574fb, i);
        I92[] i92Arr = I92.f6218a;
        this.f20767t0 = c6574fb;
        this.f20773w0 = new PH1(7);
        this.f20775x0 = new E31();
        this.f20696A0 = new RunnableC1464W3(this, 4);
        this.f20698B0 = new RunnableC7451j8(this, i);
        this.f20702D0 = new C1253Sp(context, new C7719n8(this, i));
        this.f20704E0 = new C8217u8(this, i2);
        if (i3 < 29) {
            C10251bA2 c10251bA2 = new C10251bA2();
            c10251bA2.f21691a = m7635a;
            c10251bA2.f21692b = new int[2];
            c1980bt = c10251bA2;
        } else {
            c1980bt = new C1980bt();
        }
        this.f20706F0 = c1980bt;
        addOnAttachStateChangeListener(this.contentCaptureManager);
        setWillNotDraw(false);
        setFocusable(true);
        C0602J8.f6848a.m3744a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        AbstractC13935xn2.m35857q(this, viewOnAttachStateChangeListenerC0141C8);
        setOnDragListener(getDragAndDropManager());
        getRoot().m9485c(this);
        if (i3 >= 29) {
            C0272E8.f3156a.m1792a(this);
        }
        if (z) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(2131362251, Boolean.TRUE);
            this.f20748k = view;
            addView(view, -1);
        }
        this.f20710H0 = i3 >= 31 ? new C13316ty2(26) : null;
        this.f20714J0 = new C8082s8(this);
    }

    /* renamed from: b */
    public static final void m9513b(AndroidComposeView androidComposeView, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int m32578d;
        ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C8 = androidComposeView.f20776y;
        if (AbstractC10379bz0.m10859k(str, viewOnAttachStateChangeListenerC0141C8.f1618E)) {
            int m32578d2 = viewOnAttachStateChangeListenerC0141C8.f1616C.m32578d(i);
            if (m32578d2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, m32578d2);
                return;
            }
            return;
        }
        if (!AbstractC10379bz0.m10859k(str, viewOnAttachStateChangeListenerC0141C8.f1619F) || (m32578d = viewOnAttachStateChangeListenerC0141C8.f1617D.m32578d(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, m32578d);
    }

    /* renamed from: f */
    public static void m9517f(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).m9544v();
            } else if (childAt instanceof ViewGroup) {
                m9517f((ViewGroup) childAt);
            }
        }
    }

    /* renamed from: g */
    public static long m9518g(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return (0 << 32) | size;
        }
        if (mode == 0) {
            return (0 << 32) | Integer.MAX_VALUE;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return j | (j << 32);
    }

    @InterfaceC7607lR
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m36440getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @InterfaceC7607lR
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C7656m8 get_viewTreeOwners() {
        return (C7656m8) this.f20741g0.getValue();
    }

    /* renamed from: h */
    public static View m9519h(int i, View view) {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (AbstractC10379bz0.m10859k(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View m9519h = m9519h(i, viewGroup.getChildAt(i2));
                    if (m9519h != null) {
                        return m9519h;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: k */
    public static void m9520k(LayoutNode layoutNode) {
        layoutNode.m9465F();
        X31 m9461B = layoutNode.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i = m9461B.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            m9520k((LayoutNode) objArr[i2]);
        }
    }

    /* renamed from: m */
    public static boolean m9521m(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !Z11.f18958a.m8791a(motionEvent, i));
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private void setDensity(InterfaceC2015cR interfaceC2015cR) {
        this.f20746j.setValue(interfaceC2015cR);
    }

    private void setFontFamilyResolver(InterfaceC9033Hb0 interfaceC9033Hb0) {
        this.f20757o0.setValue(interfaceC9033Hb0);
    }

    private void setLayoutDirection(EnumC10270bJ0 enumC10270bJ0) {
        this.f20759p0.setValue(enumC10270bJ0);
    }

    private final void set_viewTreeOwners(C7656m8 c7656m8) {
        this.f20741g0.setValue(c7656m8);
    }

    /* renamed from: A */
    public final void m9522A() {
        if (this.f20737e0) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (currentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = currentAnimationTimeMillis;
            InterfaceC1916at interfaceC1916at = this.f20706F0;
            float[] fArr = this.f20731b0;
            interfaceC1916at.mo10475u(this, fArr);
            AbstractC14007yB2.m36005I(fArr, this.f20733c0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f20727W;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            float f3 = iArr[0];
            float f4 = f2 - iArr[1];
            this.f20739f0 = (Float.floatToRawIntBits(f - f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L);
        }
    }

    /* renamed from: B */
    public final void m9523B(MotionEvent motionEvent) {
        this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
        InterfaceC1916at interfaceC1916at = this.f20706F0;
        float[] fArr = this.f20731b0;
        interfaceC1916at.mo10475u(this, fArr);
        AbstractC14007yB2.m36005I(fArr, this.f20733c0);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long m7636b = VW0.m7636b((Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (m7636b >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (m7636b & 4294967295L));
        this.f20739f0 = (Float.floatToRawIntBits(rawX) << 32) | (Float.floatToRawIntBits(rawY) & 4294967295L);
    }

    /* renamed from: C */
    public final boolean m9524C() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, null);
    }

    /* renamed from: D */
    public final void m9525D(LayoutNode layoutNode) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (layoutNode != null) {
            while (layoutNode != null && layoutNode.m9505s() == EnumC13208tJ0.f57651a) {
                if (!this.f20724T) {
                    LayoutNode m9509w = layoutNode.m9509w();
                    if (m9509w == null) {
                        break;
                    }
                    long j = ((C8806Cw0) m9509w.f20651G.f55489d).f44412d;
                    if (C7945qE.m33511f(j) && C7945qE.m33510e(j)) {
                        break;
                    }
                }
                layoutNode = layoutNode.m9509w();
            }
            if (layoutNode == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* renamed from: E */
    public final long m9526E(long j) {
        m9522A();
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.f20739f0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.f20739f0 & 4294967295L));
        return VW0.m7636b((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), this.f20733c0);
    }

    /* renamed from: F */
    public final int m9527F(MotionEvent motionEvent) {
        Object obj;
        if (this.f20708G0) {
            this.f20708G0 = false;
            int metaState = motionEvent.getMetaState();
            this.f20758p.getClass();
            AbstractC11831kt2.f51203a.setValue(new C10517cq1(metaState));
        }
        C6429dO c6429dO = this.f20709H;
        C9076Hw0 m28812c = c6429dO.m28812c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        C8112sc c8112sc = this.f20711I;
        if (m28812c == null) {
            if (!c8112sc.f57087a) {
                ((ST0) ((C13132sr2) c8112sc.f57090d).f57279b).m6719a();
                ((C11313hk0) c8112sc.f57089c).m30120c();
            }
            return 0;
        }
        List list = (List) m28812c.f6090b;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                obj = list.get(size);
                if (((C9873Wp1) obj).f17204e && (actionMasked == 0 || actionMasked == 5)) {
                    break;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        obj = null;
        C9873Wp1 c9873Wp1 = (C9873Wp1) obj;
        if (c9873Wp1 != null) {
            this.f20728a = c9873Wp1.f17203d;
        }
        int m34273d = c8112sc.m34273d(m28812c, this, m9536n(motionEvent));
        m28812c.f6091c = null;
        if ((actionMasked != 0 && actionMasked != 5) || (m34273d & 1) != 0) {
            return m34273d;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        ((SparseBooleanArray) c6429dO.f43326e).delete(pointerId);
        ((SparseLongArray) c6429dO.f43325d).delete(pointerId);
        return m34273d;
    }

    /* renamed from: G */
    public final void m9528G(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int i2 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i2 = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            i2 = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (i2 >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((i2 < 0 || i5 < i2) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            float f = pointerCoords.x;
            long m9539q = m9539q((Float.floatToRawIntBits(pointerCoords.y) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (m9539q >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (m9539q & 4294967295L));
            i5++;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        C9076Hw0 m28812c = this.f20709H.m28812c(obtain, this);
        AbstractC10379bz0.m10862n(m28812c);
        this.f20711I.m34273d(m28812c, this, true);
        obtain.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9529H(kotlin.jvm.functions.Function2 r6, p000.AbstractC0017AF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p000.C8349w8
            if (r0 == 0) goto L13
            r0 = r7
            w8 r0 = (p000.C8349w8) r0
            int r1 = r0.f59546h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59546h = r1
            goto L18
        L13:
            w8 r0 = new w8
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f59544f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f59546h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2b:
            p000.AbstractC13426uh0.m34954S(r7)
            goto L49
        L2f:
            p000.AbstractC13426uh0.m34954S(r7)
            n8 r7 = new n8
            r2 = 3
            r7.<init>(r5, r2)
            r0.f59546h = r3
            BR1 r2 = new BR1
            r3 = 0
            java.util.concurrent.atomic.AtomicReference r4 = r5.f20751l0
            r2.<init>(r7, r4, r6, r3)
            java.lang.Object r6 = p000.AbstractC1676ZI.m8934m(r2, r0)
            if (r6 != r1) goto L49
            return
        L49:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p003ui.platform.AndroidComposeView.m9529H(kotlin.jvm.functions.Function2, AF):void");
    }

    /* renamed from: I */
    public final void m9530I(Configuration configuration) {
        Configuration configuration2 = getConfiguration();
        if (AbstractC10379bz0.m10859k(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(AbstractC12586pY0.m33273a(getContext()));
        }
        if ((configuration2.diff(configuration) & (-1342235264)) != 0) {
            this.f20758p.getClass();
        }
        int i = Build.VERSION.SDK_INT;
        if ((i >= 31 ? configuration2.fontWeightAdjustment : 0) != (i >= 31 ? configuration.fontWeightAdjustment : 0)) {
            setFontFamilyResolver(AbstractC9028Gz0.m2851I(getContext()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9531J() {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p003ui.platform.AndroidComposeView.m9531J():void");
    }

    /* renamed from: K */
    public final void m9532K(float f) {
        if (this.f20750l) {
            if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if (Float.isNaN(this.f20777y0) || f > this.f20777y0) {
                    this.f20777y0 = f;
                    return;
                }
                return;
            }
            if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if (Float.isNaN(this.f20779z0) || f < this.f20779z0) {
                    this.f20779z0 = f;
                }
            }
        }
    }

    @Override // p000.InterfaceC9570Ra0
    /* renamed from: a */
    public final void mo6436a(C11612jb0 c11612jb0, C11612jb0 c11612jb02) {
        C7954qN c7954qN;
        C7954qN c7954qN2;
        if (c11612jb0 != null) {
            C11612jb0 c11612jb03 = c11612jb0;
            if (!c11612jb03.getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
            }
            AbstractC11039g11 node = c11612jb03.getNode();
            LayoutNode m3494s0 = IK1.m3494s0(c11612jb0);
            LinkedHashSet linkedHashSet = null;
            ArrayList arrayList = null;
            while (m3494s0 != null) {
                if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 2097152) != 0) {
                    while (node != null) {
                        if ((node.getKindSet$ui() & 2097152) != 0) {
                            AbstractC11039g11 abstractC11039g11 = node;
                            X31 x31 = null;
                            while (abstractC11039g11 != null) {
                                if (abstractC11039g11 instanceof InterfaceC10204av0) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC11039g11);
                                } else if ((abstractC11039g11.getKindSet$ui() & 2097152) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                    int i = 0;
                                    for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                        if ((abstractC11039g112.getKindSet$ui() & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                abstractC11039g11 = abstractC11039g112;
                                            } else {
                                                if (x31 == null) {
                                                    x31 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC11039g11 != null) {
                                                    x31.m8107b(abstractC11039g11);
                                                    abstractC11039g11 = null;
                                                }
                                                x31.m8107b(abstractC11039g112);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC11039g11 = IK1.m3465M(x31);
                            }
                        }
                        node = node.getParent$ui();
                    }
                }
                m3494s0 = m3494s0.m9509w();
                node = (m3494s0 == null || (c7954qN2 = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN2.f55491f;
            }
            if (arrayList == null) {
                return;
            }
            if (c11612jb02 != null) {
                if (!c11612jb02.getNode().isAttached()) {
                    AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
                }
                AbstractC11039g11 node2 = c11612jb02.getNode();
                LayoutNode m3494s02 = IK1.m3494s0(c11612jb02);
                LinkedHashSet linkedHashSet2 = null;
                while (m3494s02 != null) {
                    if ((((AbstractC11039g11) m3494s02.f20651G.f55492g).getAggregateChildKindSet$ui() & 2097152) != 0) {
                        while (node2 != null) {
                            if ((node2.getKindSet$ui() & 2097152) != 0) {
                                AbstractC11039g11 abstractC11039g113 = node2;
                                X31 x312 = null;
                                while (abstractC11039g113 != null) {
                                    if (abstractC11039g113 instanceof InterfaceC10204av0) {
                                        if (linkedHashSet2 == null) {
                                            linkedHashSet2 = new LinkedHashSet();
                                        }
                                        linkedHashSet2.add(abstractC11039g113);
                                    } else if ((abstractC11039g113.getKindSet$ui() & 2097152) != 0 && (abstractC11039g113 instanceof AbstractC0766LQ)) {
                                        int i2 = 0;
                                        for (AbstractC11039g11 abstractC11039g114 = ((AbstractC0766LQ) abstractC11039g113).f8682b; abstractC11039g114 != null; abstractC11039g114 = abstractC11039g114.getChild$ui()) {
                                            if ((abstractC11039g114.getKindSet$ui() & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC11039g113 = abstractC11039g114;
                                                } else {
                                                    if (x312 == null) {
                                                        x312 = new X31(new AbstractC11039g11[16]);
                                                    }
                                                    if (abstractC11039g113 != null) {
                                                        x312.m8107b(abstractC11039g113);
                                                        abstractC11039g113 = null;
                                                    }
                                                    x312.m8107b(abstractC11039g114);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC11039g113 = IK1.m3465M(x312);
                                }
                            }
                            node2 = node2.getParent$ui();
                        }
                    }
                    m3494s02 = m3494s02.m9509w();
                    node2 = (m3494s02 == null || (c7954qN = m3494s02.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                }
                linkedHashSet = linkedHashSet2;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                InterfaceC10204av0 interfaceC10204av0 = (InterfaceC10204av0) arrayList.get(i3);
                if (!(linkedHashSet != null ? linkedHashSet.contains(interfaceC10204av0) : false)) {
                    interfaceC10204av0.mo10483g0();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        C11612jb0 c11612jb0 = ((C9786Va0) getFocusOwner()).f16341c;
        if (!c11612jb0.isAttached()) {
            return;
        }
        if (!c11612jb0.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitSubtreeIf called on an unattached node");
        }
        X31 x31 = new X31(new AbstractC11039g11[16]);
        AbstractC11039g11 child$ui = c11612jb0.getNode().getChild$ui();
        if (child$ui == null) {
            IK1.m3463K(x31, c11612jb0.getNode());
        } else {
            x31.m8107b(child$ui);
        }
        while (true) {
            int i3 = x31.f17380c;
            if (i3 == 0) {
                return;
            }
            AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) x31.m8116l(i3 - 1);
            if ((abstractC11039g11.getAggregateChildKindSet$ui() & 1024) != 0) {
                for (AbstractC11039g11 abstractC11039g112 = abstractC11039g11; abstractC11039g112 != null && abstractC11039g112.isAttached(); abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                    if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                        AbstractC11039g11 abstractC11039g113 = abstractC11039g112;
                        X31 x312 = null;
                        while (abstractC11039g113 != null) {
                            int i4 = 0;
                            if (abstractC11039g113 instanceof C11612jb0) {
                                C11612jb0 c11612jb02 = (C11612jb0) abstractC11039g113;
                                if (c11612jb02.isAttached() && c11612jb02.m31629t0().f17740a) {
                                    super.addFocusables(arrayList, i, i2);
                                    C11612jb0 c11612jb03 = ((C9786Va0) getFocusOwner()).f16341c;
                                    if (c11612jb03.isAttached()) {
                                        if (!c11612jb03.getNode().isAttached()) {
                                            AbstractC13145sw0.m34491b("visitSubtreeIf called on an unattached node");
                                        }
                                        X31 x313 = new X31(new AbstractC11039g11[16]);
                                        AbstractC11039g11 child$ui2 = c11612jb03.getNode().getChild$ui();
                                        if (child$ui2 == null) {
                                            IK1.m3463K(x313, c11612jb03.getNode());
                                        } else {
                                            x313.m8107b(child$ui2);
                                        }
                                        while (true) {
                                            int i5 = x313.f17380c;
                                            if (i5 == 0) {
                                                break;
                                            }
                                            AbstractC11039g11 abstractC11039g114 = (AbstractC11039g11) x313.m8116l(i5 - 1);
                                            if ((abstractC11039g114.getAggregateChildKindSet$ui() & 1024) != 0) {
                                                for (AbstractC11039g11 abstractC11039g115 = abstractC11039g114; abstractC11039g115 != null && abstractC11039g115.isAttached(); abstractC11039g115 = abstractC11039g115.getChild$ui()) {
                                                    if ((abstractC11039g115.getKindSet$ui() & 1024) != 0) {
                                                        AbstractC11039g11 abstractC11039g116 = abstractC11039g115;
                                                        X31 x314 = null;
                                                        while (abstractC11039g116 != null) {
                                                            if (abstractC11039g116 instanceof C11612jb0) {
                                                                C11612jb0 c11612jb04 = (C11612jb0) abstractC11039g116;
                                                                if (c11612jb04.isAttached()) {
                                                                    C9894Xa0 m31629t0 = c11612jb04.m31629t0();
                                                                    if (c11612jb04.isAttached() && !c11612jb04.f50130a && m31629t0.f17740a) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((abstractC11039g116.getKindSet$ui() & 1024) != 0 && (abstractC11039g116 instanceof AbstractC0766LQ)) {
                                                                int i6 = 0;
                                                                for (AbstractC11039g11 abstractC11039g117 = ((AbstractC0766LQ) abstractC11039g116).f8682b; abstractC11039g117 != null; abstractC11039g117 = abstractC11039g117.getChild$ui()) {
                                                                    if ((abstractC11039g117.getKindSet$ui() & 1024) != 0) {
                                                                        i6++;
                                                                        if (i6 == 1) {
                                                                            abstractC11039g116 = abstractC11039g117;
                                                                        } else {
                                                                            if (x314 == null) {
                                                                                x314 = new X31(new AbstractC11039g11[16]);
                                                                            }
                                                                            if (abstractC11039g116 != null) {
                                                                                x314.m8107b(abstractC11039g116);
                                                                                abstractC11039g116 = null;
                                                                            }
                                                                            x314.m8107b(abstractC11039g117);
                                                                        }
                                                                    }
                                                                }
                                                                if (i6 == 1) {
                                                                }
                                                            }
                                                            abstractC11039g116 = IK1.m3465M(x314);
                                                        }
                                                    }
                                                }
                                            }
                                            IK1.m3463K(x313, abstractC11039g114);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((abstractC11039g113.getKindSet$ui() & 1024) != 0 && (abstractC11039g113 instanceof AbstractC0766LQ)) {
                                for (AbstractC11039g11 abstractC11039g118 = ((AbstractC0766LQ) abstractC11039g113).f8682b; abstractC11039g118 != null; abstractC11039g118 = abstractC11039g118.getChild$ui()) {
                                    if ((abstractC11039g118.getKindSet$ui() & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC11039g113 = abstractC11039g118;
                                        } else {
                                            if (x312 == null) {
                                                x312 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC11039g113 != null) {
                                                x312.m8107b(abstractC11039g113);
                                                abstractC11039g113 = null;
                                            }
                                            x312.m8107b(abstractC11039g118);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC11039g113 = IK1.m3465M(x312);
                        }
                    }
                }
            }
            IK1.m3463K(x31, abstractC11039g11);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        KP1 m9511y;
        Function1 function1;
        Function1 function12;
        C1732a8 c1732a8 = this._autofillManager;
        if (c1732a8 != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
                LayoutNode layoutNode = (LayoutNode) c1732a8.f19828b.f14692c.m35548b(keyAt);
                if (layoutNode != null && (m9511y = layoutNode.m9511y()) != null) {
                    O31 o31 = m9511y.f7900a;
                    Object m5135g = o31.m5135g(JP1.f7111g);
                    if (m5135g == null) {
                        m5135g = null;
                    }
                    C8543z2 c8543z2 = (C8543z2) m5135g;
                    if (c8543z2 != null && (function12 = (Function1) c8543z2.f61603b) != null) {
                    }
                    Object m5135g2 = o31.m5135g(JP1.f7112h);
                    C8543z2 c8543z22 = (C8543z2) (m5135g2 != null ? m5135g2 : null);
                    if (c8543z22 != null && (function1 = (Function1) c8543z22.f61603b) != null) {
                    }
                }
            }
        }
        C1320Ts c1320Ts = this.f20715K;
        if (c1320Ts != null) {
            C2039cl c2039cl = (C2039cl) c1320Ts.f15039c;
            if (c2039cl.f22755a.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int keyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(keyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (c2039cl.f22755a.get(Integer.valueOf(keyAt2)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new A91("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new A91("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new A91("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.f20776y.m1030m(i, this.f20728a, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.f20776y.m1030m(i, this.f20728a, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            m9520k(getRoot());
        }
        m9540r(true);
        VW1.m7650j().mo3869m();
        this.f20705F = true;
        C8397wu c8397wu = this.f20760q;
        C6413d8 c6413d8 = c8397wu.f60008a;
        Canvas canvas2 = c6413d8.f43164a;
        c6413d8.f43164a = canvas;
        getRoot().m9497j(c6413d8, null);
        c8397wu.f60008a.f43164a = canvas2;
        E31 e31 = this.f20701D;
        if (e31.m1776i()) {
            int i = e31.f3112b;
            for (int i2 = 0; i2 < i; i2++) {
                ((C13429ui0) ((InterfaceC8943Fj1) e31.m1773f(i2))).m34987f();
            }
        }
        int i3 = Qn2.f12690a;
        e31.m1771d();
        this.f20705F = false;
        E31 e312 = this.f20703E;
        if (e312 != null) {
            e31.m1769b(e312);
            e312.m1771d();
        }
        if (this.f20750l) {
            AbstractC0175Ce.m1271a(this, this.f20777y0);
            View view = this.f20748k;
            if (view == null) {
                AbstractC10379bz0.m10851d0("frameRateCategoryView");
                throw null;
            }
            AbstractC0175Ce.m1271a(view, this.f20779z0);
            if (!Float.isNaN(this.f20779z0)) {
                view.invalidate();
                drawChild(canvas, view, getDrawingTime());
            }
            this.f20777y0 = Float.NaN;
            this.f20779z0 = Float.NaN;
        }
        getRectManager().m31893a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:641:0x0482, code lost:
    
        if ((r2 / r3) >= 5.0f) goto L246;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v86 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r43) {
        /*
            Method dump skipped, instructions count: 2134
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p003ui.platform.AndroidComposeView.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0150, code lost:
    
        if (m9537o(r24) == false) goto L68;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p003ui.platform.AndroidComposeView.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((C9786Va0) getFocusOwner()).m7676d(keyEvent, new C6539f3(1, this, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f20758p.getClass();
        AbstractC11831kt2.f51203a.setValue(new C10517cq1(metaState));
        return ((C9786Va0) getFocusOwner()).m7676d(keyEvent, C1081QC.f12300H) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C7954qN c7954qN;
        if (isFocused()) {
            C9786Va0 c9786Va0 = (C9786Va0) getFocusOwner();
            if (c9786Va0.f16342d.f12539e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                C11612jb0 m10515k = AbstractC10216az0.m10515k(c9786Va0.f16341c);
                if (m10515k != null) {
                    if (!m10515k.getNode().isAttached()) {
                        AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
                    }
                    AbstractC11039g11 node = m10515k.getNode();
                    LayoutNode m3494s0 = IK1.m3494s0(m10515k);
                    while (m3494s0 != null) {
                        if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 131072) != 0) {
                            while (node != null) {
                                if ((node.getKindSet$ui() & 131072) != 0) {
                                    AbstractC11039g11 abstractC11039g11 = node;
                                    X31 x31 = null;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 131072) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                            int i = 0;
                                            for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                                if ((abstractC11039g112.getKindSet$ui() & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        abstractC11039g11 = abstractC11039g112;
                                                    } else {
                                                        if (x31 == null) {
                                                            x31 = new X31(new AbstractC11039g11[16]);
                                                        }
                                                        if (abstractC11039g11 != null) {
                                                            x31.m8107b(abstractC11039g11);
                                                            abstractC11039g11 = null;
                                                        }
                                                        x31.m8107b(abstractC11039g112);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        abstractC11039g11 = IK1.m3465M(x31);
                                    }
                                }
                                node = node.getParent$ui();
                            }
                        }
                        m3494s0 = m3494s0.m9509w();
                        node = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            C0208D8.f2454a.m1468a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object c8120sk;
        C11612jb0 m7678f;
        if (this.f20700C0) {
            RunnableC7451j8 runnableC7451j8 = this.f20698B0;
            removeCallbacks(runnableC7451j8);
            MotionEvent motionEvent2 = this.f20769u0;
            AbstractC10379bz0.m10862n(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f20700C0 = false;
            } else {
                runnableC7451j8.run();
            }
        }
        if (!m9521m(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || m9537o(motionEvent))) {
            int m9534j = m9534j(motionEvent);
            if ((m9534j & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (c8120sk = view.getTag(2131361929)) == null) {
                    c8120sk = new C8120sk(1);
                }
                if (c8120sk.equals(new C8120sk(1)) && (m7678f = ((C9786Va0) getFocusOwner()).m7678f()) != null) {
                    AbstractC11715k91 m3493r0 = IK1.m3493r0(m7678f);
                    if (!AbstractC13263th0.m34729v(m3493r0).mo8546C(m3493r0, true).m30266a((Float.floatToRawIntBits(motionEvent.getX()) << 32) | (Float.floatToRawIntBits(motionEvent.getY()) & 4294967295L))) {
                        ((C9786Va0) getFocusOwner()).m7674b(8, false, true);
                    }
                }
            }
            if ((m9534j & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int accessibilityId) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return m9519h(accessibilityId, this);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this, Integer.valueOf(accessibilityId));
            if (invoke instanceof View) {
                return (View) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        C11403iE1 m5651a;
        if (view == null || this.f20725U.f50932c) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        AbstractC10379bz0.m10863o(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        View findNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (findNextFocus == null || !AbstractC0677K8.m4034k(this, findNextFocus)) {
            findNextFocus = null;
        }
        if (view == this) {
            C11612jb0 m10515k = AbstractC10216az0.m10515k(((C9786Va0) getFocusOwner()).f16341c);
            m5651a = m10515k != null ? AbstractC10216az0.m10517m(m10515k) : null;
            if (m5651a == null) {
                m5651a = AbstractC9462Pa0.m5651a(view, this);
            }
        } else {
            m5651a = AbstractC9462Pa0.m5651a(view, this);
        }
        C9030Ha0 m5654d = AbstractC9462Pa0.m5654d(i);
        int i2 = m5654d != null ? m5654d.f5857a : 6;
        YE1 ye1 = new YE1();
        if (((C9786Va0) getFocusOwner()).m7677e(i2, m5651a, new C8005r8(ye1, 0)) == null) {
            return view;
        }
        Object obj = ye1.f18428a;
        if (obj == null) {
            if (findNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (findNextFocus == null || i2 == 1 || i2 == 2 || Y51.m8400G(AbstractC10216az0.m10517m((C11612jb0) obj), AbstractC9462Pa0.m5651a(findNextFocus, this), m5651a, i2)) {
            return this;
        }
        return findNextFocus;
    }

    public final C0238Db getAndroidViewsHandler$ui() {
        if (this.f20722R == null) {
            C0238Db c0238Db = new C0238Db(getContext());
            this.f20722R = c0238Db;
            addView(c0238Db, -1);
            requestLayout();
        }
        C0238Db c0238Db2 = this.f20722R;
        AbstractC10379bz0.m10862n(c0238Db2);
        return c0238Db2;
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC1639Yk getAutofill() {
        return this.f20715K;
    }

    @Override // p000.InterfaceC9159Jj1
    public AbstractC1972bl getAutofillManager() {
        return this._autofillManager;
    }

    @Override // p000.InterfaceC9159Jj1
    public C2039cl getAutofillTree() {
        return this.autofillTree;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.f20713J.getValue();
    }

    /* renamed from: getContentCaptureManager$ui, reason: from getter */
    public final ViewOnAttachStateChangeListenerC1210S8 getContentCaptureManager() {
        return this.contentCaptureManager;
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC0481HG getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC2015cR getDensity() {
        return (InterfaceC2015cR) this.f20746j.getValue();
    }

    @Override // p000.InterfaceC13122so1
    public C11403iE1 getEmbeddedViewFocusRect() {
        if (isFocused()) {
            C11612jb0 m10515k = AbstractC10216az0.m10515k(((C9786Va0) getFocusOwner()).f16341c);
            if (m10515k != null) {
                return AbstractC10216az0.m10517m(m10515k);
            }
            return null;
        }
        View findFocus = findFocus();
        if (findFocus != null) {
            return AbstractC9462Pa0.m5651a(findFocus, this);
        }
        return null;
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC9678Ta0 getFocusOwner() {
        return this.f20752m;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        C11403iE1 embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.f47005a);
            rect.top = Math.round(embeddedViewFocusRect.f47006b);
            rect.right = Math.round(embeddedViewFocusRect.f47007c);
            rect.bottom = Math.round(embeddedViewFocusRect.f47008d);
            return;
        }
        if (AbstractC10379bz0.m10859k(((C9786Va0) getFocusOwner()).m7677e(6, null, C6734i3.f46801k), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC9033Hb0 getFontFamilyResolver() {
        return (InterfaceC9033Hb0) this.f20757o0.getValue();
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC8655Ab0 getFontLoader() {
        return this.f20755n0;
    }

    /* renamed from: getFrameEndScheduler$ui, reason: from getter */
    public final InterfaceC10280bO0 getFrameEndScheduler() {
        return this.frameEndScheduler;
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC12777qi0 getGraphicsContext() {
        return this.f20697B;
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC13432uj0 getHapticFeedBack() {
        return this.f20761q0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f20725U.f50931b.m3161J() || !this.f20742h.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC9238Kw0 getInputModeManager() {
        return this.f20763r0;
    }

    public final RunnableC9886Ww0 getInsetsListener() {
        return this.insetsListener;
    }

    /* renamed from: getLastMatrixRecalculationAnimationTime$ui, reason: from getter */
    public final long getLastMatrixRecalculationAnimationTime() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // android.view.View, android.view.ViewParent, p000.InterfaceC9159Jj1
    public EnumC10270bJ0 getLayoutDirection() {
        return (EnumC10270bJ0) this.f20759p0.getValue();
    }

    public long getMeasureIteration() {
        C11766kX0 c11766kX0 = this.f20725U;
        if (!c11766kX0.f50932c) {
            AbstractC13145sw0.m34490a("measureIteration should be only used during the measure/layout pass");
        }
        return c11766kX0.f50936g;
    }

    public C11528j11 getModifierLocalManager() {
        return this.modifierLocalManager;
    }

    @Override // p000.InterfaceC9159Jj1
    public AbstractC10674do1 getPlacementScope() {
        int i = AbstractC11000fo1.f45212b;
        return new ZT0(this, 1);
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC9711Tp1 getPointerIconService() {
        return this.f20714J0;
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name and from getter */
    public final C9558Qu0 getPrimaryDirectionalMotionAxisOverride() {
        return this.primaryDirectionalMotionAxisOverride;
    }

    @Override // p000.InterfaceC9159Jj1
    public C11729kE1 getRectManager() {
        return this.rectManager;
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC13044sI1 getRetainedValuesStore() {
        return this.retainedValuesStore;
    }

    @Override // p000.InterfaceC9159Jj1
    public LayoutNode getRoot() {
        return this.root;
    }

    public AJ1 getRootForTest() {
        return this.f20772w;
    }

    public final boolean getScrollCaptureInProgress$ui() {
        C13316ty2 c13316ty2;
        if (Build.VERSION.SDK_INT < 31 || (c13316ty2 = this.f20710H0) == null) {
            return false;
        }
        return ((Boolean) ((C9433Ol1) c13316ty2.f58126a).getValue()).booleanValue();
    }

    @Override // p000.InterfaceC9159Jj1
    public TP1 getSemanticsOwner() {
        return this.semanticsOwner;
    }

    @Override // p000.InterfaceC9159Jj1
    public C13697wJ0 getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    @Override // p000.InterfaceC9159Jj1
    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? C8249ue.f58570a.m34935a(this) : this.showLayoutBounds;
    }

    @Override // p000.InterfaceC9159Jj1
    public C9321Mj1 getSnapshotObserver() {
        return this.snapshotObserver;
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC13400uX1 getSoftwareKeyboardController() {
        return this.f20753m0;
    }

    @Override // p000.InterfaceC9159Jj1
    public O82 getTextInputService() {
        return this.textInputService;
    }

    @Override // p000.InterfaceC9159Jj1
    public G92 getTextToolbar() {
        return this.f20767t0;
    }

    public final InterfaceC14185zJ1 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public View getView() {
        return this;
    }

    @Override // p000.InterfaceC9159Jj1
    public Bn2 getViewConfiguration() {
        return this.f20762r;
    }

    public final C7656m8 getViewTreeOwners() {
        return (C7656m8) this.f20743h0.getValue();
    }

    @Override // p000.InterfaceC9159Jj1
    public InterfaceC11668jt2 getWindowInfo() {
        return this.f20758p;
    }

    /* renamed from: get_autofillManager$ui, reason: from getter */
    public final C1732a8 get_autofillManager() {
        return this._autofillManager;
    }

    /* renamed from: i */
    public final void m9533i(LayoutNode layoutNode, boolean z) {
        this.f20725U.m31993f(layoutNode, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00be A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f5, B:44:0x00fb, B:46:0x0101, B:48:0x0107, B:49:0x010d, B:51:0x0111, B:52:0x0115, B:57:0x0128, B:59:0x012c, B:60:0x0133, B:66:0x0144, B:67:0x0152, B:69:0x015a, B:70:0x015d, B:76:0x0164), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f5, B:44:0x00fb, B:46:0x0101, B:48:0x0107, B:49:0x010d, B:51:0x0111, B:52:0x0115, B:57:0x0128, B:59:0x012c, B:60:0x0133, B:66:0x0144, B:67:0x0152, B:69:0x015a, B:70:0x015d, B:76:0x0164), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0107 A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f5, B:44:0x00fb, B:46:0x0101, B:48:0x0107, B:49:0x010d, B:51:0x0111, B:52:0x0115, B:57:0x0128, B:59:0x012c, B:60:0x0133, B:66:0x0144, B:67:0x0152, B:69:0x015a, B:70:0x015d, B:76:0x0164), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111 A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f5, B:44:0x00fb, B:46:0x0101, B:48:0x0107, B:49:0x010d, B:51:0x0111, B:52:0x0115, B:57:0x0128, B:59:0x012c, B:60:0x0133, B:66:0x0144, B:67:0x0152, B:69:0x015a, B:70:0x015d, B:76:0x0164), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f5, B:44:0x00fb, B:46:0x0101, B:48:0x0107, B:49:0x010d, B:51:0x0111, B:52:0x0115, B:57:0x0128, B:59:0x012c, B:60:0x0133, B:66:0x0144, B:67:0x0152, B:69:0x015a, B:70:0x015d, B:76:0x0164), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0144 A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f5, B:44:0x00fb, B:46:0x0101, B:48:0x0107, B:49:0x010d, B:51:0x0111, B:52:0x0115, B:57:0x0128, B:59:0x012c, B:60:0x0133, B:66:0x0144, B:67:0x0152, B:69:0x015a, B:70:0x015d, B:76:0x0164), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015a A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f5, B:44:0x00fb, B:46:0x0101, B:48:0x0107, B:49:0x010d, B:51:0x0111, B:52:0x0115, B:57:0x0128, B:59:0x012c, B:60:0x0133, B:66:0x0144, B:67:0x0152, B:69:0x015a, B:70:0x015d, B:76:0x0164), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015d A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f5, B:44:0x00fb, B:46:0x0101, B:48:0x0107, B:49:0x010d, B:51:0x0111, B:52:0x0115, B:57:0x0128, B:59:0x012c, B:60:0x0133, B:66:0x0144, B:67:0x0152, B:69:0x015a, B:70:0x015d, B:76:0x0164), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x004e A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:90:0x0034, B:92:0x003e, B:97:0x004e, B:100:0x007d, B:102:0x0081, B:13:0x0093, B:21:0x00a6, B:23:0x00ac, B:103:0x0056, B:109:0x0062, B:112:0x006a), top: B:89:0x0034 }] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m9534j(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p003ui.platform.AndroidComposeView.m9534j(android.view.MotionEvent):int");
    }

    /* renamed from: l */
    public final void m9535l(LayoutNode layoutNode) {
        this.f20725U.m32001p(layoutNode, false);
        X31 m9461B = layoutNode.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i = m9461B.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            m9535l((LayoutNode) objArr[i2]);
        }
    }

    /* renamed from: n */
    public final boolean m9536n(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= x && x <= ((float) getWidth()) && UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= y && y <= ((float) getHeight());
    }

    /* renamed from: o */
    public final boolean m9537o(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f20769u0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC13044sI1 interfaceC13044sI1;
        HN0 lifecycle;
        Object obj;
        super.onAttachedToWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            setShowLayoutBounds(AbstractC10216az0.m10520p());
        }
        this.insetsListener.onViewAttachedToWindow(this);
        if (i > 28) {
            if (f20693O0 == null) {
                RunnableC0399G6 runnableC0399G6 = new RunnableC0399G6(r2);
                f20693O0 = runnableC0399G6;
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                try {
                    if (f20689K0 == null) {
                        f20689K0 = Class.forName("android.os.SystemProperties");
                    }
                    if (f20691M0 == null) {
                        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                        Class cls = f20689K0;
                        f20691M0 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                    }
                    Method method = f20691M0;
                    if (method != null) {
                        method.invoke(null, runnableC0399G6);
                    }
                } catch (Throwable unused) {
                }
                StrictMode.setVmPolicy(vmPolicy);
            }
            E31 e31 = f20692N0;
            synchronized (e31) {
                e31.m1768a(this);
            }
        }
        this.f20758p.f12425a.setValue(Boolean.valueOf(hasWindowFocus()));
        this.f20758p.getClass();
        this.f20758p.getClass();
        m9535l(getRoot());
        m9520k(getRoot());
        getSnapshotObserver().f9584a.m32752d();
        C1320Ts c1320Ts = this.f20715K;
        if (c1320Ts != null) {
            C1705Zk c1705Zk = C1705Zk.f19552a;
            c1705Zk.getClass();
            ((AutofillManager) c1320Ts.f15040d).registerCallback(c1705Zk);
        }
        XN0 m8695b = Yo2.m8695b(this);
        HL1 m9067b = Zo2.m9067b(this);
        InterfaceC13449uo2 m10472a = AbstractC10188ap2.m10472a(this);
        InterfaceC10280bO0 interfaceC10280bO0 = this.frameEndScheduler;
        if (m8695b == null || m10472a == null || interfaceC10280bO0 == null) {
            interfaceC13044sI1 = null;
        } else {
            C13286to2 viewModelStore = m10472a.getViewModelStore();
            C13123so2 c13123so2 = new C13123so2();
            C8014rH c8014rH = C8014rH.f56040b;
            AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
            AbstractC10379bz0.m10865q(c8014rH, HandleInvocationsFromAdViewer.KEY_EXTRAS);
            RQ1 rq1 = new RQ1(viewModelStore, c13123so2, c8014rH);
            XD0 mo3768b = IF1.f6249a.mo3768b(C10607dO0.class);
            String mo8167h = mo3768b.mo8167h();
            if (mo8167h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            C10607dO0 c10607dO0 = (C10607dO0) rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), mo3768b);
            Object parent = getParent();
            AbstractC10379bz0.m10863o(parent, "null cannot be cast to non-null type android.view.View");
            int id = ((View) parent).getId();
            C12515p31 c12515p31 = c10607dO0.f43329a;
            Object m35548b = c12515p31.m35548b(id);
            if (m35548b == null) {
                m35548b = new E31(1);
                c12515p31.m33137i(id, m35548b);
            }
            E31 e312 = (E31) m35548b;
            Object[] objArr = e312.f3111a;
            int i2 = e312.f3112b;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj = null;
                    break;
                }
                obj = objArr[i3];
                if (!((C10443cO0) obj).f22478c) {
                    break;
                } else {
                    i3++;
                }
            }
            C10443cO0 c10443cO0 = (C10443cO0) obj;
            if (c10443cO0 == null) {
                c10443cO0 = new C10443cO0();
                e312.m1768a(c10443cO0);
            }
            c10443cO0.f22478c = true;
            this.f20738f = c10443cO0;
            interfaceC13044sI1 = c10443cO0.f22477b;
        }
        if (interfaceC13044sI1 == null) {
            interfaceC13044sI1 = TA1.f14522d;
        }
        this.retainedValuesStore = interfaceC13044sI1;
        C7656m8 viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (m8695b != null && m9067b != null && (m8695b != viewTreeOwners.f52140a || m9067b != viewTreeOwners.f52141b || m10472a != viewTreeOwners.f52142c))) {
            if (m8695b == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (m9067b == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.f52140a.getLifecycle()) != null) {
                lifecycle.mo3079b(this);
            }
            m8695b.getLifecycle().mo3078a(this);
            C7656m8 c7656m8 = new C7656m8(m8695b, m9067b, m10472a);
            set_viewTreeOwners(c7656m8);
            Function1 function1 = this.f20745i0;
            if (function1 != null) {
                function1.invoke(c7656m8);
            }
            this.f20745i0 = null;
        }
        this.f20763r0.f9028a.setValue(new C9184Jw0(isInTouchMode() ? 1 : 2));
        C7656m8 viewTreeOwners2 = getViewTreeOwners();
        HN0 lifecycle2 = viewTreeOwners2 != null ? viewTreeOwners2.f52140a.getLifecycle() : null;
        if (lifecycle2 == null) {
            throw AbstractC0804Lz.m4600q("No lifecycle owner exists");
        }
        lifecycle2.mo3078a(this);
        lifecycle2.mo3078a(this.contentCaptureManager);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            C0472H8.f5486a.m2978b(this);
        }
        C1732a8 c1732a8 = this._autofillManager;
        if (c1732a8 != null) {
            ((C9786Va0) getFocusOwner()).f16345g.m1768a(c1732a8);
            getSemanticsOwner().f14693d.m1768a(c1732a8);
        }
        ((C9786Va0) getFocusOwner()).f16345g.m1768a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        AR1 ar1 = (AR1) this.f20751l0.get();
        C7818oa c7818oa = (C7818oa) (ar1 != null ? ar1.f221b : null);
        if (c7818oa == null) {
            return this.f20747j0.f12265d;
        }
        AR1 ar12 = (AR1) c7818oa.f54063d.get();
        C9130Iw0 c9130Iw0 = (C9130Iw0) (ar12 != null ? ar12.f221b : null);
        return c9130Iw0 != null && (c9130Iw0.f6721e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m9530I(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0056  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r15) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p003ui.platform.AndroidComposeView.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        QP1 qp1;
        String m34641a;
        TranslationRequestValue forText;
        ViewTranslationRequest build;
        ViewOnAttachStateChangeListenerC1210S8 viewOnAttachStateChangeListenerC1210S8 = this.contentCaptureManager;
        viewOnAttachStateChangeListenerC1210S8.getClass();
        for (long j : jArr) {
            SP1 sp1 = (SP1) viewOnAttachStateChangeListenerC1210S8.m6652d().m35548b((int) j);
            if (sp1 != null && (qp1 = sp1.f13869a) != null) {
                AbstractC6740i8.m30243r();
                ViewTranslationRequest.Builder m30237l = AbstractC6740i8.m30237l(viewOnAttachStateChangeListenerC1210S8.f13680a.getAutofillId(), qp1.f12462g);
                Object m5135g = qp1.f12459d.f7900a.m5135g(UP1.f15394B);
                if (m5135g == null) {
                    m5135g = null;
                }
                List list = (List) m5135g;
                if (list != null && (m34641a = AbstractC13220tP0.m34641a(list, IOUtils.LINE_SEPARATOR_UNIX, null, 62)) != null) {
                    forText = TranslationRequestValue.forText(new C8380wd(m34641a));
                    m30237l.setValue("android:text", forText);
                    build = m30237l.build();
                    consumer.accept(build);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.insetsListener.onViewDetachedFromWindow(this);
        if (this.f20750l) {
            View view = this.f20748k;
            if (view == null) {
                AbstractC10379bz0.m10851d0("frameRateCategoryView");
                throw null;
            }
            removeView(view);
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            E31 e31 = f20692N0;
            synchronized (e31) {
                e31.m1777j(this);
            }
        }
        C12256nX1 c12256nX1 = getSnapshotObserver().f9584a;
        WX0 wx0 = c12256nX1.f53291h;
        if (wx0 != null) {
            wx0.m7959g();
        }
        c12256nX1.m32749a();
        this.f20758p.getClass();
        C7656m8 viewTreeOwners = getViewTreeOwners();
        HN0 lifecycle = viewTreeOwners != null ? viewTreeOwners.f52140a.getLifecycle() : null;
        if (lifecycle == null) {
            throw AbstractC0804Lz.m4600q("No lifecycle owner exists");
        }
        lifecycle.mo3079b(this.contentCaptureManager);
        lifecycle.mo3079b(this);
        C1320Ts c1320Ts = this.f20715K;
        if (c1320Ts != null) {
            C1705Zk c1705Zk = C1705Zk.f19552a;
            c1705Zk.getClass();
            ((AutofillManager) c1320Ts.f15040d).unregisterCallback(c1705Zk);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        C10443cO0 c10443cO0 = this.f20738f;
        if (c10443cO0 != null) {
            c10443cO0.f22478c = false;
        }
        this.f20738f = null;
        if (i >= 31) {
            C0472H8.f5486a.m2977a(this);
        }
        C1732a8 c1732a8 = this._autofillManager;
        if (c1732a8 != null) {
            getSemanticsOwner().f14693d.m1777j(c1732a8);
            ((C9786Va0) getFocusOwner()).f16345g.m1777j(c1732a8);
        }
        C11729kE1 rectManager = getRectManager();
        RunnableC7441j runnableC7441j = rectManager.f50706g;
        if (runnableC7441j != null) {
            AbstractC1530X4.f17387a.removeCallbacks(runnableC7441j);
            rectManager.f50706g = null;
        }
        ((C9786Va0) getFocusOwner()).f16345g.m1777j(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        C9786Va0 c9786Va0 = (C9786Va0) getFocusOwner();
        AbstractC13426uh0.m34969l(c9786Va0.f16341c, true);
        if (c9786Va0.m7678f() != null) {
            C11612jb0 m7678f = c9786Va0.m7678f();
            c9786Va0.m7681i(null);
            if (m7678f != null) {
                m7678f.m31628s0(EnumC10797eb0.f44250a, EnumC10797eb0.f44252c);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.lastMatrixRecalculationAnimationTime = 0L;
        m9531J();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        m9530I(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.lastMatrixRecalculationAnimationTime = 0L;
        this.f20725U.m31995j(this.f20704E0);
        this.f20723S = null;
        m9531J();
        if (this.f20722R != null) {
            getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        C11766kX0 c11766kX0 = this.f20725U;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m9535l(getRoot());
            }
            long m9518g = m9518g(i);
            long m9518g2 = m9518g(i2);
            long m8441z = Y51.m8441z((int) (m9518g >>> 32), (int) (m9518g & 4294967295L), (int) (m9518g2 >>> 32), (int) (4294967295L & m9518g2));
            C7945qE c7945qE = this.f20723S;
            if (c7945qE == null) {
                this.f20723S = new C7945qE(m8441z);
                this.f20724T = false;
            } else if (!C7945qE.m33507b(c7945qE.f55405a, m8441z)) {
                this.f20724T = true;
            }
            c11766kX0.m32002q(m8441z);
            c11766kX0.m31997l();
            setMeasuredDimension(getRoot().m9512z(), getRoot().m9502p());
            if (this.f20722R != null) {
                getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().m9512z(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().m9502p(), 1073741824));
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure != null) {
            C1732a8 c1732a8 = this._autofillManager;
            if (c1732a8 != null) {
                LayoutNode layoutNode = c1732a8.f19828b.f14690a;
                AutofillId autofillId = c1732a8.f19833g;
                String str = c1732a8.f19831e;
                C11729kE1 c11729kE1 = c1732a8.f19830d;
                IK1.m3486k0(viewStructure, layoutNode, autofillId, str, c11729kE1);
                Object[] objArr = AbstractC9793Vc1.f16371a;
                E31 e31 = new E31(2);
                e31.m1768a(layoutNode);
                e31.m1768a(viewStructure);
                while (e31.m1776i()) {
                    Object m1778k = e31.m1778k(e31.f3112b - 1);
                    AbstractC10379bz0.m10863o(m1778k, "null cannot be cast to non-null type android.view.ViewStructure");
                    ViewStructure viewStructure2 = (ViewStructure) m1778k;
                    Object m1778k2 = e31.m1778k(e31.f3112b - 1);
                    AbstractC10379bz0.m10863o(m1778k2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
                    List<LayoutNode> childrenInfo = ((LayoutNode) m1778k2).getChildrenInfo();
                    int size = childrenInfo.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        LayoutNode layoutNode2 = childrenInfo.get(i2);
                        if (!layoutNode2.f20662R && layoutNode2.m9469J() && layoutNode2.m9470K()) {
                            KP1 m9511y = layoutNode2.m9511y();
                            if (m9511y != null) {
                                O31 o31 = m9511y.f7900a;
                                if (o31.m5130b(JP1.f7111g) || o31.m5130b(JP1.f7112h) || o31.m5130b(UP1.f15425q) || o31.m5130b(UP1.f15426r)) {
                                    ViewStructure newChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    IK1.m3486k0(newChild, layoutNode2, autofillId, str, c11729kE1);
                                    e31.m1768a(layoutNode2);
                                    e31.m1768a(newChild);
                                }
                            }
                            e31.m1768a(layoutNode2);
                            e31.m1768a(viewStructure2);
                        }
                    }
                }
            }
            C1320Ts c1320Ts = this.f20715K;
            if (c1320Ts != null) {
                C2039cl c2039cl = (C2039cl) c1320Ts.f15039c;
                LinkedHashMap linkedHashMap = c2039cl.f22755a;
                LinkedHashMap linkedHashMap2 = c2039cl.f22755a;
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                int addChildCount = viewStructure.addChildCount(linkedHashMap2.size());
                Iterator it = linkedHashMap2.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int intValue = ((Number) entry.getKey()).intValue();
                    if (entry.getValue() != null) {
                        throw new ClassCastException();
                    }
                    ViewStructure newChild2 = viewStructure.newChild(addChildCount);
                    newChild2.setAutofillId((AutofillId) c1320Ts.f15041e, intValue);
                    newChild2.setId(intValue, ((AndroidComposeView) c1320Ts.f15038b).getContext().getPackageName(), null, null);
                    newChild2.setAutofillType(1);
                    throw null;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        InterfaceC9657Sp1 interfaceC9657Sp1;
        int toolType = motionEvent.getToolType(i);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (interfaceC9657Sp1 = ((C8082s8) getPointerIconService()).f56716a) == null)) {
            return super.onResolvePointerIcon(motionEvent, i);
        }
        Context context = getContext();
        return interfaceC9657Sp1 instanceof C7899pa ? PointerIcon.getSystemIcon(context, ((C7899pa) interfaceC9657Sp1).f54911b) : PointerIcon.getSystemIcon(context, 1000);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(XN0 xn0) {
        InterfaceC7855ou interfaceC7855ou;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(AbstractC10216az0.m10520p());
        }
        C10443cO0 c10443cO0 = this.f20738f;
        if (c10443cO0 != null) {
            InterfaceC10280bO0 interfaceC10280bO0 = this.frameEndScheduler;
            AbstractC10379bz0.m10862n(interfaceC10280bO0);
            C13316ty2 c13316ty2 = c10443cO0.f22476a;
            C13069sV0 c13069sV0 = (C13069sV0) c13316ty2.f58126a;
            if (!c13069sV0.f57031a || c13069sV0.f57033c) {
                return;
            }
            try {
                interfaceC7855ou = ((Kv2) interfaceC10280bO0).f8280a.mo2228s(new C7684ma(c10443cO0, 18));
            } catch (CancellationException unused) {
                C13069sV0 c13069sV02 = (C13069sV0) c13316ty2.f58126a;
                if (!c13069sV02.f57032b) {
                    if (c13069sV02.f57033c) {
                        AbstractC9173Jq1.m3913a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    c13069sV02.m34261c();
                    c13069sV02.f57033c = true;
                }
                interfaceC7855ou = null;
            }
            InterfaceC7855ou interfaceC7855ou2 = c10443cO0.f22479d;
            if (interfaceC7855ou2 != null) {
                interfaceC7855ou2.cancel();
            }
            c10443cO0.f22479d = interfaceC7855ou;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.f20730b) {
            int[] iArr = AbstractC9462Pa0.f11662a;
            EnumC10270bJ0 enumC10270bJ0 = i != 0 ? i != 1 ? null : EnumC10270bJ0.f21743b : EnumC10270bJ0.f21742a;
            if (enumC10270bJ0 == null) {
                enumC10270bJ0 = EnumC10270bJ0.f21742a;
            }
            setLayoutDirection(enumC10270bJ0);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        C13316ty2 c13316ty2;
        if (Build.VERSION.SDK_INT < 31 || (c13316ty2 = this.f20710H0) == null) {
            return;
        }
        TP1 semanticsOwner = getSemanticsOwner();
        InterfaceC0481HG coroutineContext = getCoroutineContext();
        X31 x31 = new X31(new C12891rN1[16]);
        LV1.m4396n0(semanticsOwner.m6998a(), 0, new C1488WR(1, x31, X31.class, C5626m.f40476l, "add(Ljava/lang/Object;)Z", 8, 1));
        AbstractC7626li.m32274L0(x31.f17378a, AbstractC0492HP.m3132p(C9267Lj1.f8859w, C9267Lj1.f8860x), 0, x31.f17380c);
        int i = x31.f17380c;
        C12891rN1 c12891rN1 = (C12891rN1) (i == 0 ? null : x31.f17378a[i - 1]);
        if (c12891rN1 == null) {
            return;
        }
        C8808Cx0 c8808Cx0 = c12891rN1.f56103c;
        ScrollCaptureCallbackC0947OB scrollCaptureCallbackC0947OB = new ScrollCaptureCallbackC0947OB(c12891rN1.f56101a, c8808Cx0, AbstractC1676ZI.m8923b(coroutineContext), c13316ty2, this);
        AbstractC11715k91 abstractC11715k91 = c12891rN1.f56104d;
        C11403iE1 mo8546C = AbstractC13263th0.m34729v(abstractC11715k91).mo8546C(abstractC11715k91, true);
        long m1425a = c8808Cx0.m1425a();
        ScrollCaptureTarget m4534o = AbstractC9277Lo1.m4534o(this, AbstractC10369bv2.m10773L(IK1.m3496u0(mo8546C)), new Point((int) (m1425a >> 32), (int) (m1425a & 4294967295L)), scrollCaptureCallbackC0947OB);
        m4534o.setScrollBounds(AbstractC10369bv2.m10773L(c8808Cx0));
        consumer.accept(m4534o);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m9531J();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(XN0 xn0) {
        C10443cO0 c10443cO0 = this.f20738f;
        if (c10443cO0 != null) {
            C13069sV0 c13069sV0 = (C13069sV0) c10443cO0.f22476a.f58126a;
            if (c13069sV0.f57031a && !c13069sV0.f57033c) {
                InterfaceC7855ou interfaceC7855ou = c10443cO0.f22479d;
                if (interfaceC7855ou != null) {
                    interfaceC7855ou.cancel();
                }
                c10443cO0.f22479d = null;
                return;
            }
            if (c13069sV0.f57032b) {
                return;
            }
            if (!c13069sV0.f57033c) {
                AbstractC9173Jq1.m3913a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!((O31) c13069sV0.f57034d).m5137i()) {
                AbstractC9173Jq1.m3913a("Attempted to start retaining exited values with pending exited values");
            }
            c13069sV0.f57033c = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        this.f20763r0.f9028a.setValue(new C9184Jw0(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ViewOnAttachStateChangeListenerC1210S8 viewOnAttachStateChangeListenerC1210S8 = this.contentCaptureManager;
        viewOnAttachStateChangeListenerC1210S8.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (AbstractC10379bz0.m10859k(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            C10987fk0.m29533F(viewOnAttachStateChangeListenerC1210S8, longSparseArray);
        } else {
            viewOnAttachStateChangeListenerC1210S8.f13680a.post(new RunnableC7579l(7, viewOnAttachStateChangeListenerC1210S8, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean m10520p;
        this.f20758p.f12425a.setValue(Boolean.valueOf(z));
        this.f20708G0 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (m10520p = AbstractC10216az0.m10520p())) {
            return;
        }
        setShowLayoutBounds(m10520p);
        m9520k(getRoot());
    }

    /* renamed from: p */
    public final void m9538p(float[] fArr) {
        m9522A();
        VW0.m7639e(fArr, this.f20731b0);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.f20739f0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.f20739f0 & 4294967295L));
        float[] fArr2 = this.f20729a0;
        VW0.m7638d(fArr2);
        VW0.m7640f(fArr2, intBitsToFloat, intBitsToFloat2);
        AbstractC0677K8.m4024d0(fArr, fArr2);
    }

    /* renamed from: q */
    public final long m9539q(long j) {
        m9522A();
        long m7636b = VW0.m7636b(j, this.f20731b0);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.f20739f0 >> 32)) + Float.intBitsToFloat((int) (m7636b >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.f20739f0 & 4294967295L)) + Float.intBitsToFloat((int) (m7636b & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: r */
    public final void m9540r(boolean z) {
        C8217u8 c8217u8;
        C11766kX0 c11766kX0 = this.f20725U;
        if (c11766kX0.f50931b.m3161J() || ((X31) c11766kX0.f50934e.f21691a).f17380c != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    c8217u8 = this.f20704E0;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                c8217u8 = null;
            }
            if (c11766kX0.m31995j(c8217u8)) {
                requestLayout();
            }
            c11766kX0.m31990a(false);
            if (this.f20707G) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.f20707G = false;
            }
            Trace.endSection();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (!isFocused()) {
            C9030Ha0 m5654d = AbstractC9462Pa0.m5654d(i);
            int i2 = m5654d != null ? m5654d.f5857a : 7;
            Boolean m7677e = ((C9786Va0) getFocusOwner()).m7677e(i2, rect != null ? AbstractC10369bv2.m10775N(rect) : null, new C8151t8(i2, 0));
            Boolean bool = Boolean.TRUE;
            if (!AbstractC10379bz0.m10859k(m7677e, bool)) {
                if (!AbstractC10379bz0.m10859k(((C9786Va0) getFocusOwner()).m7677e(i2, null, new C8151t8(i2, 1)), bool)) {
                    if (!hasFocus()) {
                        return false;
                    }
                    if (i2 == 1 || i2 == 2) {
                        return ((C9786Va0) getFocusOwner()).m7680h(i2);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: s */
    public final void m9541s(LayoutNode layoutNode, long j) {
        C11766kX0 c11766kX0 = this.f20725U;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            c11766kX0.m31996k(layoutNode, j);
            if (!c11766kX0.f50931b.m3161J()) {
                c11766kX0.m31990a(false);
                if (this.f20707G) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.f20707G = false;
                }
            }
            getRectManager().m31893a();
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long intervalMillis) {
        this.f20776y.f1632h = intervalMillis;
    }

    public final void setConfiguration(Configuration configuration) {
        this.f20713J.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(ViewOnAttachStateChangeListenerC1210S8 viewOnAttachStateChangeListenerC1210S8) {
        this.contentCaptureManager = viewOnAttachStateChangeListenerC1210S8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public void setCoroutineContext(InterfaceC0481HG interfaceC0481HG) {
        this.coroutineContext = interfaceC0481HG;
        AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) getRoot().f20651G.f55492g;
        if (abstractC11039g11 instanceof Z32) {
            ((Z32) abstractC11039g11).m8801t0();
        }
        if (!abstractC11039g11.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitSubtreeIf called on an unattached node");
        }
        X31 x31 = new X31(new AbstractC11039g11[16]);
        AbstractC11039g11 child$ui = abstractC11039g11.getNode().getChild$ui();
        if (child$ui == null) {
            IK1.m3463K(x31, abstractC11039g11.getNode());
        } else {
            x31.m8107b(child$ui);
        }
        while (true) {
            int i = x31.f17380c;
            if (i == 0) {
                return;
            }
            AbstractC11039g11 abstractC11039g112 = (AbstractC11039g11) x31.m8116l(i - 1);
            if ((abstractC11039g112.getAggregateChildKindSet$ui() & 16) != 0) {
                for (AbstractC11039g11 abstractC11039g113 = abstractC11039g112; abstractC11039g113 != null && abstractC11039g113.isAttached(); abstractC11039g113 = abstractC11039g113.getChild$ui()) {
                    if ((abstractC11039g113.getKindSet$ui() & 16) != 0) {
                        AbstractC0766LQ abstractC0766LQ = abstractC11039g113;
                        ?? r5 = 0;
                        while (abstractC0766LQ != 0) {
                            if (abstractC0766LQ instanceof InterfaceC9927Xp1) {
                                InterfaceC9927Xp1 interfaceC9927Xp1 = (InterfaceC9927Xp1) abstractC0766LQ;
                                if (interfaceC9927Xp1 instanceof Z32) {
                                    ((Z32) interfaceC9927Xp1).m8801t0();
                                }
                            } else if ((abstractC0766LQ.getKindSet$ui() & 16) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                AbstractC11039g11 abstractC11039g114 = abstractC0766LQ.f8682b;
                                int i2 = 0;
                                abstractC0766LQ = abstractC0766LQ;
                                r5 = r5;
                                while (abstractC11039g114 != null) {
                                    if ((abstractC11039g114.getKindSet$ui() & 16) != 0) {
                                        i2++;
                                        r5 = r5;
                                        if (i2 == 1) {
                                            abstractC0766LQ = abstractC11039g114;
                                        } else {
                                            if (r5 == 0) {
                                                r5 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC0766LQ != 0) {
                                                r5.m8107b(abstractC0766LQ);
                                                abstractC0766LQ = 0;
                                            }
                                            r5.m8107b(abstractC11039g114);
                                        }
                                    }
                                    abstractC11039g114 = abstractC11039g114.getChild$ui();
                                    abstractC0766LQ = abstractC0766LQ;
                                    r5 = r5;
                                }
                                if (i2 == 1) {
                                }
                            }
                            abstractC0766LQ = IK1.m3465M(r5);
                        }
                    }
                }
            }
            IK1.m3463K(x31, abstractC11039g112);
        }
    }

    public final void setFrameEndScheduler$ui(InterfaceC10280bO0 interfaceC10280bO0) {
        this.frameEndScheduler = interfaceC10280bO0;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.lastMatrixRecalculationAnimationTime = j;
    }

    public final void setOnViewTreeOwnersAvailable(Function1 callback) {
        C7656m8 viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            callback.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f20745i0 = callback;
    }

    /* renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m36442setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(C9558Qu0 c9558Qu0) {
        this.primaryDirectionalMotionAxisOverride = c9558Qu0;
    }

    @Override // p000.InterfaceC9159Jj1
    public void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
    }

    public void setUncaughtExceptionHandler(InterfaceC14185zJ1 handler) {
        this.f20725U.getClass();
    }

    public final void setUncaughtExceptionHandler$ui(InterfaceC14185zJ1 interfaceC14185zJ1) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: t */
    public final boolean m9542t(int i) {
        if (i == 7 || i == 8) {
            return false;
        }
        Integer m5653c = AbstractC9462Pa0.m5653c(i);
        if (m5653c == null) {
            throw AbstractC0804Lz.m4600q("Invalid focus direction");
        }
        int intValue = m5653c.intValue();
        C11612jb0 m7678f = ((C9786Va0) getFocusOwner()).m7678f();
        if (m7678f == null) {
            throw new IllegalStateException("findNextViewInEmbeddedView called when owner does not have anything focused.");
        }
        Integer m5653c2 = AbstractC9462Pa0.m5653c(i);
        if (m5653c2 == null) {
            throw AbstractC0804Lz.m4600q("Invalid focus direction");
        }
        int intValue2 = m5653c2.intValue();
        En2 en2 = IK1.m3494s0(m7678f).f20678p;
        View interopView = en2 != null ? en2.getInteropView() : null;
        View findFocus = findFocus();
        FocusFinder focusFinder = FocusFinder.getInstance();
        View rootView = getRootView();
        AbstractC10379bz0.m10863o(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        View findNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, findFocus, intValue2);
        if (findNextFocus == null || interopView == null || !AbstractC0677K8.m4034k(interopView, findNextFocus)) {
            findNextFocus = null;
        }
        if (findNextFocus != null) {
            return AbstractC9462Pa0.m5652b(findNextFocus, Integer.valueOf(intValue), null);
        }
        return false;
    }

    /* renamed from: u */
    public final void m9543u(InterfaceC8943Fj1 interfaceC8943Fj1, boolean z) {
        E31 e31 = this.f20701D;
        if (!z) {
            if (this.f20705F) {
                return;
            }
            e31.m1777j(interfaceC8943Fj1);
            E31 e312 = this.f20703E;
            if (e312 != null) {
                e312.m1777j(interfaceC8943Fj1);
                return;
            }
            return;
        }
        if (!this.f20705F) {
            e31.m1768a(interfaceC8943Fj1);
            return;
        }
        E31 e313 = this.f20703E;
        if (e313 == null) {
            e313 = new E31();
            this.f20703E = e313;
        }
        e313.m1768a(interfaceC8943Fj1);
    }

    /* renamed from: v */
    public final void m9544v() {
        if (this.f20717M) {
            C12256nX1 c12256nX1 = getSnapshotObserver().f9584a;
            synchronized (c12256nX1.f53290g) {
                try {
                    X31 x31 = c12256nX1.f53289f;
                    int i = x31.f17380c;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        C12093mX1 c12093mX1 = (C12093mX1) x31.f17378a[i3];
                        c12093mX1.m32496d();
                        if (!c12093mX1.f52543f.m5138j()) {
                            i2++;
                        } else if (i2 > 0) {
                            Object[] objArr = x31.f17378a;
                            objArr[i3 - i2] = objArr[i3];
                        }
                    }
                    int i4 = i - i2;
                    Arrays.fill(x31.f17378a, i4, i, (Object) null);
                    x31.f17380c = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f20717M = false;
        }
        C0238Db c0238Db = this.f20722R;
        if (c0238Db != null) {
            m9517f(c0238Db);
        }
        C1732a8 c1732a8 = this._autofillManager;
        if (c1732a8 != null) {
            C12678q31 c12678q31 = c1732a8.f19834h;
            if (c12678q31.f55284d == 0 && c1732a8.f19835i) {
                ((AutofillManager) c1732a8.f19827a.f14375b).commit();
                c1732a8.f19835i = false;
            }
            if (c12678q31.f55284d != 0) {
                c1732a8.f19835i = true;
            }
        }
        while (this.f20775x0.m1776i() && this.f20775x0.m1773f(0) != null) {
            int i5 = this.f20775x0.f3112b;
            for (int i6 = 0; i6 < i5; i6++) {
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) this.f20775x0.m1773f(i6);
                E31 e31 = this.f20775x0;
                if (i6 < 0 || i6 >= e31.f3112b) {
                    e31.m1781n(i6);
                    throw null;
                }
                Object[] objArr2 = e31.f3111a;
                Object obj = objArr2[i6];
                objArr2[i6] = null;
                if (interfaceC13254te0 != null) {
                    interfaceC13254te0.invoke();
                }
            }
            this.f20775x0.m1779l(0, i5);
        }
    }

    /* renamed from: w */
    public final void m9545w(LayoutNode layoutNode) {
        ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C8 = this.f20776y;
        viewOnAttachStateChangeListenerC0141C8.f1649y = true;
        if (viewOnAttachStateChangeListenerC0141C8.m1038v()) {
            viewOnAttachStateChangeListenerC0141C8.m1039w(layoutNode);
        }
        ViewOnAttachStateChangeListenerC1210S8 viewOnAttachStateChangeListenerC1210S8 = this.contentCaptureManager;
        viewOnAttachStateChangeListenerC1210S8.f13686g = true;
        if (viewOnAttachStateChangeListenerC1210S8.m6653e()) {
            viewOnAttachStateChangeListenerC1210S8.f13687h.mo30060l(Ti2.f14964a);
        }
    }

    /* renamed from: x */
    public final void m9546x(LayoutNode layoutNode, boolean z, boolean z2, boolean z3) {
        LayoutNode m9509w;
        LayoutNode m9509w2;
        C11766kX0 c11766kX0 = this.f20725U;
        if (!z) {
            if (c11766kX0.m32001p(layoutNode, z2) && z3) {
                m9525D(layoutNode);
                return;
            }
            return;
        }
        C0495HS c0495hs = c11766kX0.f50931b;
        LayoutNode layoutNode2 = layoutNode.f20671i;
        C14022yJ0 c14022yJ0 = layoutNode.f20652H;
        if (layoutNode2 == null) {
            AbstractC13145sw0.m34491b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int ordinal = c14022yJ0.f61009d.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2 && ordinal != 3) {
                if (ordinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!c14022yJ0.f61010e || z2) {
                    c14022yJ0.f61010e = true;
                    c14022yJ0.f61021p.f52531t = true;
                    if (layoutNode.f20662R) {
                        return;
                    }
                    if ((AbstractC10379bz0.m10859k(layoutNode.m9471L(), Boolean.TRUE) || C11766kX0.m31988h(layoutNode)) && ((m9509w = layoutNode.m9509w()) == null || !m9509w.f20652H.f61010e)) {
                        c0495hs.m3182k(layoutNode, EnumC11684jz0.f50513a);
                    } else if ((layoutNode.m9470K() || C11766kX0.m31989i(layoutNode)) && ((m9509w2 = layoutNode.m9509w()) == null || !m9509w2.m9504r())) {
                        c0495hs.m3182k(layoutNode, EnumC11684jz0.f50515c);
                    }
                    if (c11766kX0.f50933d || !z3) {
                        return;
                    }
                    m9525D(layoutNode);
                    return;
                }
                return;
            }
        }
        c11766kX0.f50937h.m8107b(new C11603jX0(layoutNode, true, z2));
    }

    /* renamed from: y */
    public final void m9547y(LayoutNode layoutNode, boolean z, boolean z2) {
        C14022yJ0 c14022yJ0 = layoutNode.f20652H;
        C11766kX0 c11766kX0 = this.f20725U;
        if (!z) {
            c11766kX0.getClass();
            int ordinal = c14022yJ0.f61009d.ordinal();
            if (ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3) {
                return;
            }
            if (ordinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            LayoutNode m9509w = layoutNode.m9509w();
            boolean z3 = m9509w == null || m9509w.m9470K();
            if (!z2) {
                if (layoutNode.m9504r()) {
                    return;
                }
                if (layoutNode.m9503q() && layoutNode.m9470K() == z3 && layoutNode.m9470K() == c14022yJ0.f61021p.f52530s) {
                    return;
                }
            }
            C12092mX0 c12092mX0 = c14022yJ0.f61021p;
            c12092mX0.f52532u = true;
            c12092mX0.f52533v = true;
            if (!layoutNode.f20662R && c12092mX0.f52530s && z3) {
                if ((m9509w == null || !m9509w.m9503q()) && (m9509w == null || !m9509w.m9504r())) {
                    c11766kX0.f50931b.m3182k(layoutNode, EnumC11684jz0.f50516d);
                }
                if (c11766kX0.f50933d) {
                    return;
                }
                m9525D(null);
                return;
            }
            return;
        }
        C0495HS c0495hs = c11766kX0.f50931b;
        int ordinal2 = c14022yJ0.f61009d.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 == 1) {
                return;
            }
            if (ordinal2 != 2) {
                if (ordinal2 == 3) {
                    return;
                }
                if (ordinal2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if ((c14022yJ0.f61010e || c14022yJ0.f61011f) && !z2) {
            return;
        }
        c14022yJ0.f61011f = true;
        c14022yJ0.f61012g = true;
        C12092mX0 c12092mX02 = c14022yJ0.f61021p;
        c12092mX02.f52532u = true;
        c12092mX02.f52533v = true;
        if (layoutNode.f20662R) {
            return;
        }
        LayoutNode m9509w2 = layoutNode.m9509w();
        if (AbstractC10379bz0.m10859k(layoutNode.m9471L(), Boolean.TRUE) && ((m9509w2 == null || !m9509w2.f20652H.f61010e) && (m9509w2 == null || !m9509w2.f20652H.f61011f))) {
            c0495hs.m3182k(layoutNode, EnumC11684jz0.f50514b);
        } else if (layoutNode.m9470K() && ((m9509w2 == null || !m9509w2.m9503q()) && (m9509w2 == null || !m9509w2.m9504r()))) {
            c0495hs.m3182k(layoutNode, EnumC11684jz0.f50516d);
        }
        if (c11766kX0.f50933d) {
            return;
        }
        m9525D(null);
    }

    /* renamed from: z */
    public final void m9548z() {
        ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C8 = this.f20776y;
        viewOnAttachStateChangeListenerC0141C8.f1649y = true;
        if (viewOnAttachStateChangeListenerC0141C8.m1038v() && !viewOnAttachStateChangeListenerC0141C8.f1623J) {
            viewOnAttachStateChangeListenerC0141C8.f1623J = true;
            viewOnAttachStateChangeListenerC0141C8.f1634j.post(viewOnAttachStateChangeListenerC0141C8.f1625L);
        }
        ViewOnAttachStateChangeListenerC1210S8 viewOnAttachStateChangeListenerC1210S8 = this.contentCaptureManager;
        viewOnAttachStateChangeListenerC1210S8.f13686g = true;
        if (!viewOnAttachStateChangeListenerC1210S8.m6653e() || viewOnAttachStateChangeListenerC1210S8.f13693n) {
            return;
        }
        viewOnAttachStateChangeListenerC1210S8.f13693n = true;
        viewOnAttachStateChangeListenerC1210S8.f13688i.post(viewOnAttachStateChangeListenerC1210S8.f13694o);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        AbstractC10379bz0.m10862n(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // p000.InterfaceC9159Jj1
    public C1336U7 getAccessibilityManager() {
        return this.accessibilityManager;
    }

    @Override // p000.InterfaceC9159Jj1
    public C6608g8 getClipboard() {
        return this.clipboard;
    }

    @Override // p000.InterfaceC9159Jj1
    public C6674h8 getClipboardManager() {
        return this.clipboardManager;
    }

    @Override // p000.InterfaceC9159Jj1
    public ViewOnDragListenerC7657m9 getDragAndDropManager() {
        return this.dragAndDropManager;
    }

    /* renamed from: getLayoutNodes, reason: from getter and merged with bridge method [inline-methods] */
    public C12515p31 m36443getLayoutNodes() {
        return this.layoutNodes;
    }

    @Override // p000.InterfaceC9159Jj1
    public AndroidComposeView getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = i;
        generateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, generateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
