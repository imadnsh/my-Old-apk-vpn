package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.ComponentActivity;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC0397G4;
import p000.AbstractC0810M4;
import p000.AbstractC10188ap2;
import p000.AbstractC10379bz0;
import p000.AbstractC10920fH1;
import p000.AbstractC1206S4;
import p000.AbstractC12937rh0;
import p000.AbstractC13019s81;
import p000.AbstractC13263th0;
import p000.AbstractC8161tH;
import p000.C10966fd0;
import p000.C11077gE1;
import p000.C11697k31;
import p000.C12797qo2;
import p000.C13077sZ0;
import p000.C13091se0;
import p000.C13240tZ0;
import p000.C13286to2;
import p000.C1600YA;
import p000.C1735aB;
import p000.C1999cB;
import p000.C6479eB;
import p000.C6552fG;
import p000.C6743iB;
import p000.C7454jB;
import p000.C7458jF;
import p000.C9329Mn1;
import p000.C9741Ud1;
import p000.Cg2;
import p000.EL1;
import p000.EN0;
import p000.FL1;
import p000.FN0;
import p000.FragmentC11246hH1;
import p000.GL1;
import p000.HL1;
import p000.HN0;
import p000.InterfaceC0082BE;
import p000.InterfaceC0268E4;
import p000.InterfaceC10011Zd1;
import p000.InterfaceC10970fe1;
import p000.InterfaceC11133ge1;
import p000.InterfaceC12439oe1;
import p000.InterfaceC1269T4;
import p000.InterfaceC12914rZ0;
import p000.InterfaceC12960ro2;
import p000.InterfaceC13254te0;
import p000.InterfaceC13449uo2;
import p000.InterfaceC13921xj0;
import p000.InterfaceC7607lR;
import p000.InterfaceC9795Vd1;
import p000.InterfaceC9903Xd1;
import p000.InterfaceExecutorC6547fB;
import p000.JZ0;
import p000.NN0;
import p000.PN0;
import p000.RunnableC1471WA;
import p000.ViewTreeObserverOnDrawListenerC6612gB;
import p000.XN0;
import p000.Yo2;
import p000.Z21;
import p000.ZN0;
import p000.Zo2;

@Metadata(m32049d1 = {"\u0000ä\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 Ó\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\u00022\u00020\t2\u00020\n2\u00020\u00022\u00020\u000b2\u00020\f2\u00020\u00022\u00020\r2\u00020\u0002:\nÔ\u0001Õ\u0001Ö\u0001\u009b\u0001×\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001a\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001a\u0010\u001eJ#\u0010\u001a\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\u001a\u0010!J#\u0010\"\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0012H\u0017¢\u0006\u0004\b#\u0010\u000fJ\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b+\u0010*J)\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020/2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020/2\u0006\u0010,\u001a\u00020\u00182\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00182\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010<\u001a\u00020\u00122\u0006\u0010;\u001a\u00020:2\u0006\u0010>\u001a\u00020\u0003H\u0016¢\u0006\u0004\b<\u0010?J'\u0010<\u001a\u00020\u00122\u0006\u0010;\u001a\u00020:2\u0006\u0010>\u001a\u00020\u00032\u0006\u0010A\u001a\u00020@H\u0017¢\u0006\u0004\b<\u0010BJ\u0017\u0010C\u001a\u00020\u00122\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\bC\u0010=J\u000f\u0010D\u001a\u00020\u0012H\u0016¢\u0006\u0004\bD\u0010\u000fJ\u000f\u0010E\u001a\u00020\u0012H\u0017¢\u0006\u0004\bE\u0010\u000fJ\u001f\u0010I\u001a\u00020\u00122\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u0018H\u0017¢\u0006\u0004\bI\u0010JJ)\u0010I\u001a\u00020\u00122\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u00182\b\u0010K\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\bI\u0010LJA\u0010R\u001a\u00020\u00122\u0006\u0010G\u001a\u00020M2\u0006\u0010H\u001a\u00020\u00182\b\u0010N\u001a\u0004\u0018\u00010F2\u0006\u0010O\u001a\u00020\u00182\u0006\u0010P\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020\u0018H\u0017¢\u0006\u0004\bR\u0010SJK\u0010R\u001a\u00020\u00122\u0006\u0010G\u001a\u00020M2\u0006\u0010H\u001a\u00020\u00182\b\u0010N\u001a\u0004\u0018\u00010F2\u0006\u0010O\u001a\u00020\u00182\u0006\u0010P\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020\u00182\b\u0010K\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\bR\u0010TJ)\u0010W\u001a\u00020\u00122\u0006\u0010H\u001a\u00020\u00182\u0006\u0010U\u001a\u00020\u00182\b\u0010V\u001a\u0004\u0018\u00010FH\u0015¢\u0006\u0004\bW\u0010XJ-\u0010^\u001a\u00020\u00122\u0006\u0010H\u001a\u00020\u00182\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y2\u0006\u0010]\u001a\u00020\\H\u0017¢\u0006\u0004\b^\u0010_JI\u0010i\u001a\b\u0012\u0004\u0012\u00028\u00000h\"\u0004\b\u0000\u0010`\"\u0004\b\u0001\u0010a2\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010b2\u0006\u0010e\u001a\u00020d2\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00010f¢\u0006\u0004\bi\u0010jJA\u0010i\u001a\b\u0012\u0004\u0012\u00028\u00000h\"\u0004\b\u0000\u0010`\"\u0004\b\u0001\u0010a2\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010b2\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00010f¢\u0006\u0004\bi\u0010kJ\u0017\u0010n\u001a\u00020\u00122\u0006\u0010m\u001a\u00020lH\u0017¢\u0006\u0004\bn\u0010oJ\u001b\u0010q\u001a\u00020\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020l0p¢\u0006\u0004\bq\u0010rJ\u001b\u0010s\u001a\u00020\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020l0p¢\u0006\u0004\bs\u0010rJ\u0017\u0010u\u001a\u00020\u00122\u0006\u0010t\u001a\u00020\u0018H\u0017¢\u0006\u0004\bu\u0010\u001bJ\u001b\u0010v\u001a\u00020\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00180p¢\u0006\u0004\bv\u0010rJ\u001b\u0010w\u001a\u00020\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00180p¢\u0006\u0004\bw\u0010rJ\u0017\u0010x\u001a\u00020\u00122\u0006\u0010G\u001a\u00020FH\u0015¢\u0006\u0004\bx\u0010yJ\u001b\u0010z\u001a\u00020\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020F0p¢\u0006\u0004\bz\u0010rJ\u001b\u0010{\u001a\u00020\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020F0p¢\u0006\u0004\b{\u0010rJ\u0017\u0010}\u001a\u00020\u00122\u0006\u0010|\u001a\u00020/H\u0017¢\u0006\u0004\b}\u0010~J\u001f\u0010}\u001a\u00020\u00122\u0006\u0010|\u001a\u00020/2\u0006\u0010m\u001a\u00020lH\u0017¢\u0006\u0004\b}\u0010\u007fJ\u001e\u0010\u0081\u0001\u001a\u00020\u00122\r\u0010(\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010p¢\u0006\u0005\b\u0081\u0001\u0010rJ\u001e\u0010\u0082\u0001\u001a\u00020\u00122\r\u0010(\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010p¢\u0006\u0005\b\u0082\u0001\u0010rJ\u001a\u0010\u0084\u0001\u001a\u00020\u00122\u0007\u0010\u0083\u0001\u001a\u00020/H\u0017¢\u0006\u0005\b\u0084\u0001\u0010~J\"\u0010\u0084\u0001\u001a\u00020\u00122\u0007\u0010\u0083\u0001\u001a\u00020/2\u0006\u0010m\u001a\u00020lH\u0017¢\u0006\u0005\b\u0084\u0001\u0010\u007fJ\u001e\u0010\u0086\u0001\u001a\u00020\u00122\r\u0010(\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010p¢\u0006\u0005\b\u0086\u0001\u0010rJ\u001e\u0010\u0087\u0001\u001a\u00020\u00122\r\u0010(\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010p¢\u0006\u0005\b\u0087\u0001\u0010rJ\u0011\u0010\u0088\u0001\u001a\u00020\u0012H\u0015¢\u0006\u0005\b\u0088\u0001\u0010\u000fJ\u0019\u0010\u008a\u0001\u001a\u00020\u00122\u0007\u0010(\u001a\u00030\u0089\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0019\u0010\u008c\u0001\u001a\u00020\u00122\u0007\u0010(\u001a\u00030\u0089\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008b\u0001J\u0011\u0010\u008d\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u000fR\u0018\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001f\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u0012\u0005\b\u0097\u0001\u0010\u000fR\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R!\u0010£\u0001\u001a\u00030\u009e\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0018\u0010¤\u0001\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b¤\u0001\u0010`R\u0018\u0010¦\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010¨\u0001\u001a\u00020d8\u0006¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R$\u0010\u00ad\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020l0p0¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R$\u0010¯\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180p0¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010®\u0001R$\u0010°\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0p0¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010®\u0001R%\u0010±\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010p0¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010®\u0001R%\u0010²\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0085\u00010p0¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010®\u0001R\u001f\u0010³\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010®\u0001R\u0019\u0010´\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010¶\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010µ\u0001R!\u0010»\u0001\u001a\u00030·\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0001\u0010 \u0001\u001a\u0006\b¹\u0001\u0010º\u0001R(\u0010Á\u0001\u001a\u00030¼\u00018FX\u0086\u0084\u0002¢\u0006\u0017\n\u0006\b½\u0001\u0010 \u0001\u0012\u0005\bÀ\u0001\u0010\u000f\u001a\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00028WX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010\u0016R\u0018\u0010Ç\u0001\u001a\u00030Ä\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0018\u0010Ê\u0001\u001a\u00030\u0098\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010É\u0001R\u0018\u0010Î\u0001\u001a\u00030Ë\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\bÌ\u0001\u0010Í\u0001R\u0015\u0010Ò\u0001\u001a\u00030Ï\u00018F¢\u0006\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001¨\u0006Ø\u0001"}, m32050d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/core/app/ComponentActivity;", "", "LXN0;", "Luo2;", "Lxj0;", "LHL1;", "LVd1;", "LT4;", "LXd1;", "Loe1;", "Lfe1;", "Lge1;", "LrZ0;", "<init>", "()V", "Landroid/os/Bundle;", "outState", "LTi2;", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onRetainNonConfigurationInstance", "()Ljava/lang/Object;", "onRetainCustomNonConfigurationInstance", "", "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", AdaptyUiEventListener.VIEW, "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "initializeViewTreeOwners", "Landroid/content/Context;", "peekAvailableContext", "()Landroid/content/Context;", "LZd1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnContextAvailableListener", "(LZd1;)V", "removeOnContextAvailableListener", "featureId", "Landroid/view/Menu;", "menu", "", "onPreparePanel", "(ILandroid/view/View;Landroid/view/Menu;)Z", "onCreatePanelMenu", "(ILandroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onMenuItemSelected", "(ILandroid/view/MenuItem;)Z", "onPanelClosed", "(ILandroid/view/Menu;)V", "LJZ0;", IronSourceConstants.EVENTS_PROVIDER, "addMenuProvider", "(LJZ0;)V", "owner", "(LJZ0;LXN0;)V", "LFN0;", "state", "(LJZ0;LXN0;LFN0;)V", "removeMenuProvider", "invalidateMenu", "onBackPressed", "Landroid/content/Intent;", "intent", "requestCode", "startActivityForResult", "(Landroid/content/Intent;I)V", "options", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "Landroid/content/IntentSender;", "fillInIntent", "flagsMask", "flagsValues", "extraFlags", "startIntentSenderForResult", "(Landroid/content/IntentSender;ILandroid/content/Intent;III)V", "(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V", C5126m4.f.f35844f, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "I", "O", "LG4;", "contract", "LS4;", "registry", "LE4;", "callback", "LM4;", "registerForActivityResult", "(LG4;LS4;LE4;)LM4;", "(LG4;LE4;)LM4;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "LBE;", "addOnConfigurationChangedListener", "(LBE;)V", "removeOnConfigurationChangedListener", "level", "onTrimMemory", "addOnTrimMemoryListener", "removeOnTrimMemoryListener", "onNewIntent", "(Landroid/content/Intent;)V", "addOnNewIntentListener", "removeOnNewIntentListener", "isInMultiWindowMode", "onMultiWindowModeChanged", "(Z)V", "(ZLandroid/content/res/Configuration;)V", "LZ21;", "addOnMultiWindowModeChangedListener", "removeOnMultiWindowModeChangedListener", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "LMn1;", "addOnPictureInPictureModeChangedListener", "removeOnPictureInPictureModeChangedListener", "onUserLeaveHint", "Ljava/lang/Runnable;", "addOnUserLeaveHintListener", "(Ljava/lang/Runnable;)V", "removeOnUserLeaveHintListener", "reportFullyDrawn", "LjF;", "contextAwareHelper", "LjF;", "LtZ0;", "menuHostHelper", "LtZ0;", "LFL1;", "savedStateRegistryController", "LFL1;", "getSavedStateRegistryController$annotations", "Lto2;", "_viewModelStore", "Lto2;", "LfB;", "reportFullyDrawnExecutor", "LfB;", "Lse0;", "fullyDrawnReporter$delegate", "Lkotlin/Lazy;", "getFullyDrawnReporter", "()Lse0;", "fullyDrawnReporter", "contentLayoutId", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextLocalRequestCode", "Ljava/util/concurrent/atomic/AtomicInteger;", "activityResultRegistry", "LS4;", "getActivityResultRegistry", "()LS4;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onConfigurationChangedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onTrimMemoryListeners", "onNewIntentListeners", "onMultiWindowModeChangedListeners", "onPictureInPictureModeChangedListeners", "onUserLeaveHintListeners", "dispatchingOnMultiWindowModeChanged", "Z", "dispatchingOnPictureInPictureModeChanged", "Lro2;", "defaultViewModelProviderFactory$delegate", "getDefaultViewModelProviderFactory", "()Lro2;", "defaultViewModelProviderFactory", "LUd1;", "onBackPressedDispatcher$delegate", "getOnBackPressedDispatcher", "()LUd1;", "getOnBackPressedDispatcher$annotations", "onBackPressedDispatcher", "getLastCustomNonConfigurationInstance", "lastCustomNonConfigurationInstance", "LHN0;", "getLifecycle", "()LHN0;", "lifecycle", "getViewModelStore", "()Lto2;", "viewModelStore", "LtH;", "getDefaultViewModelCreationExtras", "()LtH;", "defaultViewModelCreationExtras", "LEL1;", "getSavedStateRegistry", "()LEL1;", "savedStateRegistry", "Companion", "bB", "cB", "eB", "gB", "activity_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements InterfaceC13449uo2, InterfaceC13921xj0, HL1, InterfaceC9795Vd1, InterfaceC1269T4, InterfaceC9903Xd1, InterfaceC12439oe1, InterfaceC10970fe1, InterfaceC11133ge1, InterfaceC12914rZ0 {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final C1999cB Companion = new C1999cB();

    /* renamed from: a */
    public static final /* synthetic */ int f20382a = 0;
    private C13286to2 _viewModelStore;
    private final AbstractC1206S4 activityResultRegistry;
    private int contentLayoutId;
    private final C7458jF contextAwareHelper;

    /* renamed from: defaultViewModelProviderFactory$delegate, reason: from kotlin metadata */
    private final Lazy defaultViewModelProviderFactory;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;

    /* renamed from: fullyDrawnReporter$delegate, reason: from kotlin metadata */
    private final Lazy fullyDrawnReporter;
    private final C13240tZ0 menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;

    /* renamed from: onBackPressedDispatcher$delegate, reason: from kotlin metadata */
    private final Lazy onBackPressedDispatcher;
    private final CopyOnWriteArrayList<InterfaceC0082BE> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC0082BE> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC0082BE> onNewIntentListeners;
    private final CopyOnWriteArrayList<InterfaceC0082BE> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC0082BE> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final InterfaceExecutorC6547fB reportFullyDrawnExecutor;
    private final FL1 savedStateRegistryController;

    public ComponentActivity() {
        this.contextAwareHelper = new C7458jF();
        this.menuHostHelper = new C13240tZ0(new RunnableC1471WA(this, 0));
        GL1 gl1 = new GL1(this, new C6552fG(this, 29));
        this.savedStateRegistryController = new FL1(gl1);
        this.reportFullyDrawnExecutor = new ViewTreeObserverOnDrawListenerC6612gB(this);
        this.fullyDrawnReporter = AbstractC13019s81.m34078U(new C7454jB(this, 2));
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new C6743iB(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        final int i = 0;
        getLifecycle().mo3078a(new PN0(this) { // from class: XA

            /* renamed from: b */
            public final /* synthetic */ ComponentActivity f17491b;

            {
                this.f17491b = this;
            }

            @Override // p000.PN0
            public final void onStateChanged(XN0 xn0, EN0 en0) {
                Window window;
                View peekDecorView;
                int i2 = i;
                ComponentActivity componentActivity = this.f17491b;
                switch (i2) {
                    case 0:
                        int i3 = ComponentActivity.f20382a;
                        if (en0 == EN0.ON_STOP && (window = componentActivity.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                            peekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        ComponentActivity.m9370c(componentActivity, xn0, en0);
                        break;
                }
            }
        });
        final int i2 = 1;
        getLifecycle().mo3078a(new PN0(this) { // from class: XA

            /* renamed from: b */
            public final /* synthetic */ ComponentActivity f17491b;

            {
                this.f17491b = this;
            }

            @Override // p000.PN0
            public final void onStateChanged(XN0 xn0, EN0 en0) {
                Window window;
                View peekDecorView;
                int i22 = i2;
                ComponentActivity componentActivity = this.f17491b;
                switch (i22) {
                    case 0:
                        int i3 = ComponentActivity.f20382a;
                        if (en0 == EN0.ON_STOP && (window = componentActivity.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                            peekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        ComponentActivity.m9370c(componentActivity, xn0, en0);
                        break;
                }
            }
        });
        getLifecycle().mo3078a(new C11077gE1(this, i2));
        gl1.m2559c();
        AbstractC12937rh0.m33926t(this);
        getSavedStateRegistry().m1859c(ACTIVITY_RESULT_TAG, new C1600YA(this, 0));
        addOnContextAvailableListener(new InterfaceC10011Zd1() { // from class: ZA
            @Override // p000.InterfaceC10011Zd1
            /* renamed from: a */
            public final void mo6071a(ComponentActivity componentActivity) {
                ComponentActivity.m9369b(ComponentActivity.this, componentActivity);
            }
        });
        this.defaultViewModelProviderFactory = AbstractC13019s81.m34078U(new C7454jB(this, 0));
        this.onBackPressedDispatcher = AbstractC13019s81.m34078U(new C7454jB(this, 3));
    }

    public static final void access$ensureViewModelStore(ComponentActivity componentActivity) {
        if (componentActivity._viewModelStore == null) {
            C6479eB c6479eB = (C6479eB) componentActivity.getLastNonConfigurationInstance();
            if (c6479eB != null) {
                componentActivity._viewModelStore = c6479eB.f43880b;
            }
            if (componentActivity._viewModelStore == null) {
                componentActivity._viewModelStore = new C13286to2();
            }
        }
    }

    /* renamed from: b */
    public static void m9369b(ComponentActivity componentActivity, Context context) {
        AbstractC10379bz0.m10865q(context, "it");
        Bundle m1857a = componentActivity.getSavedStateRegistry().m1857a(ACTIVITY_RESULT_TAG);
        if (m1857a != null) {
            AbstractC1206S4 abstractC1206S4 = componentActivity.activityResultRegistry;
            LinkedHashMap linkedHashMap = abstractC1206S4.f13614b;
            LinkedHashMap linkedHashMap2 = abstractC1206S4.f13613a;
            Bundle bundle = abstractC1206S4.f13619g;
            ArrayList<Integer> integerArrayList = m1857a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = m1857a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = m1857a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                abstractC1206S4.f13616d.addAll(stringArrayList2);
            }
            Bundle bundle2 = m1857a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = stringArrayList.get(i);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        Cg2.m1334m(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i);
                AbstractC10379bz0.m10864p(num2, "rcs[i]");
                int intValue = num2.intValue();
                String str2 = stringArrayList.get(i);
                AbstractC10379bz0.m10864p(str2, "keys[i]");
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(intValue), str3);
                abstractC1206S4.f13614b.put(str3, Integer.valueOf(intValue));
            }
        }
    }

    /* renamed from: c */
    public static void m9370c(ComponentActivity componentActivity, XN0 xn0, EN0 en0) {
        if (en0 == EN0.ON_DESTROY) {
            componentActivity.contextAwareHelper.f49891b = null;
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.getViewModelStore().m34757a();
            }
            ViewTreeObserverOnDrawListenerC6612gB viewTreeObserverOnDrawListenerC6612gB = (ViewTreeObserverOnDrawListenerC6612gB) componentActivity.reportFullyDrawnExecutor;
            ComponentActivity componentActivity2 = viewTreeObserverOnDrawListenerC6612gB.f45415d;
            componentActivity2.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC6612gB);
            componentActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC6612gB);
        }
    }

    /* renamed from: d */
    public static Bundle m9371d(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        AbstractC1206S4 abstractC1206S4 = componentActivity.activityResultRegistry;
        abstractC1206S4.getClass();
        LinkedHashMap linkedHashMap = abstractC1206S4.f13614b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(abstractC1206S4.f13616d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(abstractC1206S4.f13619g));
        return bundle;
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m9372xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        super.startActivityForResult(p1, p2);
    }

    /* renamed from: safedk_Activity_startActivityForResult_9f44e908bf9d747fc527dbfa22dc7b4d */
    public static void m9373x9bfbf4f3(Activity p0, Intent p1, int p2, Bundle p3) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V");
        if (p1 == null) {
            return;
        }
        super.startActivityForResult(p1, p2, p3);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams params) {
        initializeViewTreeOwners();
        InterfaceExecutorC6547fB interfaceExecutorC6547fB = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "window.decorView");
        ((ViewTreeObserverOnDrawListenerC6612gB) interfaceExecutorC6547fB).m29741a(decorView);
        super.addContentView(view, params);
    }

    @Override // p000.InterfaceC12914rZ0
    public void addMenuProvider(JZ0 provider) {
        AbstractC10379bz0.m10865q(provider, IronSourceConstants.EVENTS_PROVIDER);
        C13240tZ0 c13240tZ0 = this.menuHostHelper;
        c13240tZ0.f57806b.add(provider);
        c13240tZ0.f57805a.run();
    }

    @Override // p000.InterfaceC9903Xd1
    public final void addOnConfigurationChangedListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onConfigurationChangedListeners.add(listener);
    }

    public final void addOnContextAvailableListener(InterfaceC10011Zd1 listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C7458jF c7458jF = this.contextAwareHelper;
        c7458jF.getClass();
        ComponentActivity componentActivity = c7458jF.f49891b;
        if (componentActivity != null) {
            listener.mo6071a(componentActivity);
        }
        c7458jF.f49890a.add(listener);
    }

    @Override // p000.InterfaceC10970fe1
    public final void addOnMultiWindowModeChangedListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    public final void addOnNewIntentListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onNewIntentListeners.add(listener);
    }

    @Override // p000.InterfaceC11133ge1
    public final void addOnPictureInPictureModeChangedListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // p000.InterfaceC12439oe1
    public final void addOnTrimMemoryListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onTrimMemoryListeners.add(listener);
    }

    public final void addOnUserLeaveHintListener(Runnable listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onUserLeaveHintListeners.add(listener);
    }

    @Override // p000.InterfaceC1269T4
    public final AbstractC1206S4 getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // p000.InterfaceC13921xj0
    public AbstractC8161tH getDefaultViewModelCreationExtras() {
        C11697k31 c11697k31 = new C11697k31(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = c11697k31.f57637a;
        if (application != null) {
            Application application2 = getApplication();
            AbstractC10379bz0.m10864p(application2, "application");
            linkedHashMap.put(C12797qo2.f55781d, application2);
        }
        linkedHashMap.put(AbstractC12937rh0.f56334j, this);
        linkedHashMap.put(AbstractC12937rh0.f56335k, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(AbstractC12937rh0.f56336l, extras);
        }
        return c11697k31;
    }

    @Override // p000.InterfaceC13921xj0
    public InterfaceC12960ro2 getDefaultViewModelProviderFactory() {
        return (InterfaceC12960ro2) this.defaultViewModelProviderFactory.getValue();
    }

    public C13091se0 getFullyDrawnReporter() {
        return (C13091se0) this.fullyDrawnReporter.getValue();
    }

    @InterfaceC7607lR
    public Object getLastCustomNonConfigurationInstance() {
        C6479eB c6479eB = (C6479eB) getLastNonConfigurationInstance();
        if (c6479eB != null) {
            return c6479eB.f43879a;
        }
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, p000.XN0
    public HN0 getLifecycle() {
        return super.getLifecycle();
    }

    @Override // p000.InterfaceC9795Vd1
    public final C9741Ud1 getOnBackPressedDispatcher() {
        return (C9741Ud1) this.onBackPressedDispatcher.getValue();
    }

    @Override // p000.HL1
    public final EL1 getSavedStateRegistry() {
        return this.savedStateRegistryController.f4171b;
    }

    @Override // p000.InterfaceC13449uo2
    public C13286to2 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this._viewModelStore == null) {
            C6479eB c6479eB = (C6479eB) getLastNonConfigurationInstance();
            if (c6479eB != null) {
                this._viewModelStore = c6479eB.f43880b;
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new C13286to2();
            }
        }
        C13286to2 c13286to2 = this._viewModelStore;
        AbstractC10379bz0.m10862n(c13286to2);
        return c13286to2;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "window.decorView");
        Yo2.m8700g(decorView, this);
        View decorView2 = getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView2, "window.decorView");
        AbstractC10188ap2.m10473b(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView3, "window.decorView");
        Zo2.m9068c(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView4, "window.decorView");
        decorView4.setTag(2131362653, this);
        View decorView5 = getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView5, "window.decorView");
        decorView5.setTag(2131362462, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    @InterfaceC7607lR
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (this.activityResultRegistry.m6633a(requestCode, resultCode, data)) {
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.app.Activity
    @InterfaceC7607lR
    public void onBackPressed() {
        getOnBackPressedDispatcher().m7372d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        AbstractC10379bz0.m10865q(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<InterfaceC0082BE> it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.m2255a(bundle);
        C7458jF c7458jF = this.contextAwareHelper;
        c7458jF.getClass();
        c7458jF.f49891b = this;
        Iterator it = c7458jF.f49890a.iterator();
        while (it.hasNext()) {
            ((InterfaceC10011Zd1) it.next()).mo6071a(this);
        }
        super.onCreate(bundle);
        int i = FragmentC11246hH1.f46206b;
        AbstractC10920fH1.m29417b(this);
        int i2 = this.contentLayoutId;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int featureId, Menu menu) {
        AbstractC10379bz0.m10865q(menu, "menu");
        if (featureId != 0) {
            return true;
        }
        super.onCreatePanelMenu(featureId, menu);
        C13240tZ0 c13240tZ0 = this.menuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = c13240tZ0.f57806b.iterator();
        while (it.hasNext()) {
            ((C10966fd0) ((JZ0) it.next())).f45081a.m9883k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int featureId, MenuItem item) {
        AbstractC10379bz0.m10865q(item, "item");
        if (super.onMenuItemSelected(featureId, item)) {
            return true;
        }
        if (featureId == 0) {
            return this.menuHostHelper.m34652a(item);
        }
        return false;
    }

    @Override // android.app.Activity
    @InterfaceC7607lR
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<InterfaceC0082BE> it = this.onMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new Z21(isInMultiWindowMode));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        AbstractC10379bz0.m10865q(intent, "intent");
        super.onNewIntent(intent);
        Iterator<InterfaceC0082BE> it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int featureId, Menu menu) {
        AbstractC10379bz0.m10865q(menu, "menu");
        Iterator it = this.menuHostHelper.f57806b.iterator();
        while (it.hasNext()) {
            ((C10966fd0) ((JZ0) it.next())).f45081a.m9889q(menu);
        }
        super.onPanelClosed(featureId, menu);
    }

    @Override // android.app.Activity
    @InterfaceC7607lR
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<InterfaceC0082BE> it = this.onPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C9329Mn1(isInPictureInPictureMode));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int featureId, View view, Menu menu) {
        AbstractC10379bz0.m10865q(menu, "menu");
        if (featureId != 0) {
            return true;
        }
        super.onPreparePanel(featureId, view, menu);
        Iterator it = this.menuHostHelper.f57806b.iterator();
        while (it.hasNext()) {
            ((C10966fd0) ((JZ0) it.next())).f45081a.m9892t(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    @InterfaceC7607lR
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        AbstractC10379bz0.m10865q(permissions, "permissions");
        AbstractC10379bz0.m10865q(grantResults, "grantResults");
        if (this.activityResultRegistry.m6633a(requestCode, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @InterfaceC7607lR
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C6479eB c6479eB;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        C13286to2 c13286to2 = this._viewModelStore;
        if (c13286to2 == null && (c6479eB = (C6479eB) getLastNonConfigurationInstance()) != null) {
            c13286to2 = c6479eB.f43880b;
        }
        if (c13286to2 == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        C6479eB c6479eB2 = new C6479eB();
        c6479eB2.f43879a = onRetainCustomNonConfigurationInstance;
        c6479eB2.f43880b = c13286to2;
        return c6479eB2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        AbstractC10379bz0.m10865q(outState, "outState");
        if (getLifecycle() instanceof ZN0) {
            HN0 lifecycle = getLifecycle();
            AbstractC10379bz0.m10863o(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((ZN0) lifecycle).m8955g(FN0.f4190c);
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.m2256b(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        Iterator<InterfaceC0082BE> it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(level));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.f49891b;
    }

    public final <I, O> AbstractC0810M4 registerForActivityResult(AbstractC0397G4 contract, AbstractC1206S4 registry, InterfaceC0268E4 callback) {
        AbstractC10379bz0.m10865q(contract, "contract");
        AbstractC10379bz0.m10865q(registry, "registry");
        AbstractC10379bz0.m10865q(callback, "callback");
        return registry.m6636d("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, contract, callback);
    }

    @Override // p000.InterfaceC12914rZ0
    public void removeMenuProvider(JZ0 provider) {
        AbstractC10379bz0.m10865q(provider, IronSourceConstants.EVENTS_PROVIDER);
        this.menuHostHelper.m34653b(provider);
    }

    @Override // p000.InterfaceC9903Xd1
    public final void removeOnConfigurationChangedListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onConfigurationChangedListeners.remove(listener);
    }

    public final void removeOnContextAvailableListener(InterfaceC10011Zd1 listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C7458jF c7458jF = this.contextAwareHelper;
        c7458jF.getClass();
        c7458jF.f49890a.remove(listener);
    }

    @Override // p000.InterfaceC10970fe1
    public final void removeOnMultiWindowModeChangedListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    public final void removeOnNewIntentListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onNewIntentListeners.remove(listener);
    }

    @Override // p000.InterfaceC11133ge1
    public final void removeOnPictureInPictureModeChangedListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    @Override // p000.InterfaceC12439oe1
    public final void removeOnTrimMemoryListener(InterfaceC0082BE listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onTrimMemoryListeners.remove(listener);
    }

    public final void removeOnUserLeaveHintListener(Runnable listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onUserLeaveHintListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (AbstractC13263th0.m34686F()) {
                AbstractC13263th0.m34717h("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            C13091se0 fullyDrawnReporter = getFullyDrawnReporter();
            synchronized (fullyDrawnReporter.f57114b) {
                try {
                    fullyDrawnReporter.f57115c = true;
                    Iterator it = fullyDrawnReporter.f57116d.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC13254te0) it.next()).invoke();
                    }
                    fullyDrawnReporter.f57116d.clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int layoutResID) {
        initializeViewTreeOwners();
        InterfaceExecutorC6547fB interfaceExecutorC6547fB = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "window.decorView");
        ((ViewTreeObserverOnDrawListenerC6612gB) interfaceExecutorC6547fB).m29741a(decorView);
        super.setContentView(layoutResID);
    }

    @Override // android.app.Activity
    @InterfaceC7607lR
    public void startActivityForResult(Intent intent, int requestCode) {
        AbstractC10379bz0.m10865q(intent, "intent");
        m9372xcc933c3a(this, intent, requestCode);
    }

    @Override // android.app.Activity
    @InterfaceC7607lR
    public void startIntentSenderForResult(IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws IntentSender.SendIntentException {
        AbstractC10379bz0.m10865q(intent, "intent");
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags);
    }

    @Override // android.app.Activity
    @InterfaceC7607lR
    public void startActivityForResult(Intent intent, int requestCode, Bundle options) {
        AbstractC10379bz0.m10865q(intent, "intent");
        m9373x9bfbf4f3(this, intent, requestCode, options);
    }

    @Override // android.app.Activity
    @InterfaceC7607lR
    public void startIntentSenderForResult(IntentSender intent, int requestCode, Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, Bundle options) throws IntentSender.SendIntentException {
        AbstractC10379bz0.m10865q(intent, "intent");
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags, options);
    }

    public final <I, O> AbstractC0810M4 registerForActivityResult(AbstractC0397G4 contract, InterfaceC0268E4 callback) {
        AbstractC10379bz0.m10865q(contract, "contract");
        AbstractC10379bz0.m10865q(callback, "callback");
        return registerForActivityResult(contract, this.activityResultRegistry, callback);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode, Configuration newConfig) {
        AbstractC10379bz0.m10865q(newConfig, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(isInMultiWindowMode, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<InterfaceC0082BE> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new Z21(isInMultiWindowMode));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, Configuration newConfig) {
        AbstractC10379bz0.m10865q(newConfig, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<InterfaceC0082BE> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new C9329Mn1(isInPictureInPictureMode));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        InterfaceExecutorC6547fB interfaceExecutorC6547fB = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "window.decorView");
        ((ViewTreeObserverOnDrawListenerC6612gB) interfaceExecutorC6547fB).m29741a(decorView);
        super.setContentView(view);
    }

    public void addMenuProvider(JZ0 provider, XN0 owner) {
        AbstractC10379bz0.m10865q(provider, IronSourceConstants.EVENTS_PROVIDER);
        AbstractC10379bz0.m10865q(owner, "owner");
        C13240tZ0 c13240tZ0 = this.menuHostHelper;
        c13240tZ0.f57806b.add(provider);
        c13240tZ0.f57805a.run();
        HN0 lifecycle = owner.getLifecycle();
        HashMap hashMap = c13240tZ0.f57807c;
        C13077sZ0 c13077sZ0 = (C13077sZ0) hashMap.remove(provider);
        if (c13077sZ0 != null) {
            c13077sZ0.f57056a.mo3079b(c13077sZ0.f57057b);
            c13077sZ0.f57057b = null;
        }
        hashMap.put(provider, new C13077sZ0(lifecycle, new C1735aB(1, c13240tZ0, provider)));
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        initializeViewTreeOwners();
        InterfaceExecutorC6547fB interfaceExecutorC6547fB = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        AbstractC10379bz0.m10864p(decorView, "window.decorView");
        ((ViewTreeObserverOnDrawListenerC6612gB) interfaceExecutorC6547fB).m29741a(decorView);
        super.setContentView(view, params);
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(JZ0 provider, XN0 owner, FN0 state) {
        AbstractC10379bz0.m10865q(provider, IronSourceConstants.EVENTS_PROVIDER);
        AbstractC10379bz0.m10865q(owner, "owner");
        AbstractC10379bz0.m10865q(state, "state");
        C13240tZ0 c13240tZ0 = this.menuHostHelper;
        c13240tZ0.getClass();
        HN0 lifecycle = owner.getLifecycle();
        HashMap hashMap = c13240tZ0.f57807c;
        C13077sZ0 c13077sZ0 = (C13077sZ0) hashMap.remove(provider);
        if (c13077sZ0 != null) {
            c13077sZ0.f57056a.mo3079b(c13077sZ0.f57057b);
            c13077sZ0.f57057b = null;
        }
        hashMap.put(provider, new C13077sZ0(lifecycle, new NN0(c13240tZ0, state, provider, 1)));
    }

    public ComponentActivity(int i) {
        this();
        this.contentLayoutId = 0;
    }
}
