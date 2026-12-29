package com.adapty.internal.crossplatform;

import android.app.Activity;
import android.content.Context;
import com.adapty.Adapty;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.WebPaywallArgs;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiBridgeError;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiFlowView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiOnboardingView;
import com.adapty.internal.crossplatform.p005ui.CrossplatformUiHelper;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.listeners.OnInstallationDetailsListener;
import com.adapty.listeners.OnProfileUpdatedListener;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyInstallationDetails;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.AdaptyResult;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.C1334U5;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001a\u0010\r\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0017\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010%J'\u0010'\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b'\u0010#J'\u0010(\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b(\u0010#J'\u0010)\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b)\u0010#J'\u0010*\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b*\u0010#J'\u0010+\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b+\u0010#J'\u0010,\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b,\u0010#J'\u0010-\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b-\u0010#J'\u0010.\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b.\u0010#J'\u0010/\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b/\u0010#J\u001d\u00100\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b2\u00101J'\u00103\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b3\u0010#J'\u00104\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b4\u0010#J'\u00105\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b5\u0010#J'\u00106\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b6\u0010#J\u001d\u00107\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b7\u00101J'\u00108\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b8\u0010#J'\u00109\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b9\u0010#J'\u0010:\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b:\u0010#J\u001d\u0010;\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b;\u00101J\u001d\u0010<\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b<\u00101J\u001d\u0010=\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b=\u00101J\u000f\u0010>\u001a\u00020\u0016H\u0002¢\u0006\u0004\b>\u0010%J'\u0010?\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b?\u0010#J'\u0010@\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b@\u0010#J'\u0010A\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bA\u0010#J'\u0010B\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bB\u0010#J'\u0010C\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bC\u0010#J'\u0010D\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bD\u0010#J'\u0010E\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bE\u0010#J'\u0010F\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bF\u0010#J'\u0010G\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bG\u0010#J'\u0010H\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bH\u0010#J'\u0010I\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bI\u0010#J1\u0010K\u001a\u0004\u0018\u00010J2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bK\u0010LJ\u001d\u0010M\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bM\u00101J'\u0010N\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bN\u0010#J'\u0010O\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\bO\u0010#J\u001d\u0010Q\u001a\u00020\u000b2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00010PH\u0002¢\u0006\u0004\bQ\u0010RJ\u0019\u0010U\u001a\u00020\u000b2\b\u0010T\u001a\u0004\u0018\u00010SH\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u000bH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010W\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020\u0001H\u0002¢\u0006\u0004\bW\u0010ZJ\u0017\u0010[\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\b[\u0010VJ#\u0010^\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\\H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\u000bH\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020\u000b2\u0006\u0010d\u001a\u00020cH\u0002¢\u0006\u0004\be\u0010fJ\u001b\u0010g\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bg\u0010bJ\u001f\u0010j\u001a\n i*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010h\u001a\u00020\u0001H\u0002¢\u0006\u0004\bj\u0010ZJ\u000f\u0010k\u001a\u00020\u000bH\u0002¢\u0006\u0004\bk\u0010XJ\u001f\u0010l\u001a\n i*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bl\u0010VJ3\u0010l\u001a\n i*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010n\u001a\u00020m2\u0006\u0010`\u001a\u00020\u000b2\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bl\u0010pJ3\u0010l\u001a\n i*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010n\u001a\u00020q2\u0006\u0010`\u001a\u00020\u000b2\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bl\u0010rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010sR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010uR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010vR+\u0010\r\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n8\u0006¢\u0006\f\n\u0004\b\r\u0010w\u001a\u0004\bx\u0010yR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010zR,\u0010|\u001a\u00020{2\u0006\u0010Y\u001a\u00020{8\u0006@FX\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyCallHandler;", "", "Landroid/content/Context;", "appContext", "Lcom/adapty/internal/crossplatform/SerializationHelper;", "serializationHelper", "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;", "uiHelper", "Lcom/adapty/internal/crossplatform/UrlHandler;", "urlHandler", "", "", "Lcom/adapty/internal/crossplatform/EventCallback;", "onNewEvent", "Lcom/adapty/internal/crossplatform/FileLocationTransformer;", "transformFileLocation", "<init>", "(Landroid/content/Context;Lcom/adapty/internal/crossplatform/SerializationHelper;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/UrlHandler;Ljava/util/Map;Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V", "argument", "methodName", "Lcom/adapty/internal/crossplatform/ResultCallback;", "onResult", "LTi2;", "onMethodCall", "(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "parseJsonArgument$crossplatform_release", "(Ljava/lang/Object;)Ljava/lang/Object;", "parseJsonArgument", "url", "Lcom/adapty/models/AdaptyWebPresentation;", "presentation", "handleOpenUrl", "(Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V", "handleActivate", "(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V", "handleProfileUpdates", "()V", "handleInstallationDetailsUpdates", "handleIdentify", "handleSetLogLevel", "handleLogShowFlow", "handleGetFlow", "handleGetFlowForDefaultAudience", "handleGetPaywallProducts", "handleGetOnboarding", "handleGetOnboardingForDefaultAudience", "handleMakePurchase", "handleRestorePurchases", "(Lcom/adapty/internal/crossplatform/ResultCallback;)V", "handleGetProfile", "handleSetIntegrationId", "handleUpdateAttribution", "handleUpdateProfile", "handleReportTransaction", "handleGetCurrentInstallationStatus", "handleSetFallback", "handleOpenWebPaywall", "handleCreateWebPaywallUrl", "handleLogout", "handleIsActivated", "handleGetSdkVersion", "handleUiEvents", "handleCreateFlowView", "handlePresentFlowView", "handleDismissFlowView", "handleCreateOnboardingView", "handlePresentOnboardingView", "handleDismissOnboardingView", "handleFlowViewDidAnswerPermission", "handleObserverPurchaseDidStart", "handleObserverPurchaseDidFinish", "handleObserverRestoreDidStart", "handleObserverRestoreDidFinish", "Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;", "parseObserverModeArgs", "(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;", "handleAdaptyUiRequestAppReview", "handleAdaptyUiOpenUrl", "handleShowDialog", "Lcom/adapty/utils/AdaptyResult;", "adaptyResult", "(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;", "Lcom/adapty/errors/AdaptyError;", "error", "emptyResultOrError", "(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;", "success", "()Ljava/lang/String;", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "adaptyError", "", "originalError", "callParameterError", "(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;", "message", "unsupportedMethodError", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;", "bridgeError", "uiBridgeError", "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)Ljava/lang/String;", "methodNotFoundError", "src", "kotlin.jvm.PlatformType", "toSuccessJson", "successJson", "toErrorJson", "Lcom/adapty/errors/AdaptyErrorCode;", BackendInternalErrorDeserializer.CODE, "detail", "(Lcom/adapty/errors/AdaptyErrorCode;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "Lcom/adapty/internal/crossplatform/SerializationHelper;", "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;", "Lcom/adapty/internal/crossplatform/UrlHandler;", "Ljava/util/Map;", "getOnNewEvent", "()Ljava/util/Map;", "Lcom/adapty/internal/crossplatform/FileLocationTransformer;", "Lcom/adapty/internal/crossplatform/ActivityProvider;", "activity", "Lcom/adapty/internal/crossplatform/ActivityProvider;", "getActivity", "()Lcom/adapty/internal/crossplatform/ActivityProvider;", "setActivity", "(Lcom/adapty/internal/crossplatform/ActivityProvider;)V", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyCallHandler {

    @Deprecated
    public static final String ACTIVATE = "activate";

    @Deprecated
    public static final String ADAPTY_UI_CREATE_FLOW_VIEW = "adapty_ui_create_flow_view";

    @Deprecated
    public static final String ADAPTY_UI_CREATE_ONBOARDING_VIEW = "adapty_ui_create_onboarding_view";

    @Deprecated
    public static final String ADAPTY_UI_DISMISS_FLOW_VIEW = "adapty_ui_dismiss_flow_view";

    @Deprecated
    public static final String ADAPTY_UI_DISMISS_ONBOARDING_VIEW = "adapty_ui_dismiss_onboarding_view";

    @Deprecated
    public static final String ADAPTY_UI_OPEN_URL = "adapty_ui_open_url";

    @Deprecated
    public static final String ADAPTY_UI_PRESENT_FLOW_VIEW = "adapty_ui_present_flow_view";

    @Deprecated
    public static final String ADAPTY_UI_PRESENT_ONBOARDING_VIEW = "adapty_ui_present_onboarding_view";

    @Deprecated
    public static final String ADAPTY_UI_REQUEST_APP_REVIEW = "adapty_ui_request_app_review";

    @Deprecated
    public static final String ADAPTY_UI_SHOW_DIALOG = "adapty_ui_show_dialog";

    @Deprecated
    public static final String CREATE_WEB_PAYWALL_URL = "create_web_paywall_url";
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String DID_LOAD_LATEST_PROFILE = "did_load_latest_profile";

    @Deprecated
    public static final String FLOW_VIEW_DID_ANSWER_PERMISSION = "flow_view_did_answer_permission";

    @Deprecated
    public static final String GET_CURRENT_INSTALLATION_STATUS = "get_current_installation_status";

    @Deprecated
    public static final String GET_FLOW = "get_flow";

    @Deprecated
    public static final String GET_FLOW_FOR_DEFAULT_AUDIENCE = "get_flow_for_default_audience";

    @Deprecated
    public static final String GET_ONBOARDING = "get_onboarding";

    @Deprecated
    public static final String GET_ONBOARDING_FOR_DEFAULT_AUDIENCE = "get_onboarding_for_default_audience";

    @Deprecated
    public static final String GET_PAYWALL_PRODUCTS = "get_paywall_products";

    @Deprecated
    public static final String GET_PROFILE = "get_profile";

    @Deprecated
    public static final String GET_SDK_VERSION = "get_sdk_version";

    @Deprecated
    public static final String IDENTIFY = "identify";

    @Deprecated
    public static final String IS_ACTIVATED = "is_activated";

    @Deprecated
    public static final String LOGOUT = "logout";

    @Deprecated
    public static final String LOG_SHOW_FLOW = "log_show_flow";

    @Deprecated
    public static final String MAKE_PURCHASE = "make_purchase";

    @Deprecated
    public static final String OBSERVER_PURCHASE_DID_FINISH = "observer_purchase_did_finish";

    @Deprecated
    public static final String OBSERVER_PURCHASE_DID_START = "observer_purchase_did_start";

    @Deprecated
    public static final String OBSERVER_RESTORE_DID_FINISH = "observer_restore_did_finish";

    @Deprecated
    public static final String OBSERVER_RESTORE_DID_START = "observer_restore_did_start";

    @Deprecated
    public static final String ON_INSTALLATION_DETAILS_FAIL = "on_installation_details_fail";

    @Deprecated
    public static final String ON_INSTALLATION_DETAILS_SUCCESS = "on_installation_details_success";

    @Deprecated
    public static final String OPEN_WEB_PAYWALL = "open_web_paywall";

    @Deprecated
    public static final String REPORT_TRANSACTION = "report_transaction";

    @Deprecated
    public static final String RESTORE_PURCHASES = "restore_purchases";

    @Deprecated
    public static final String SET_FALLBACK = "set_fallback";

    @Deprecated
    public static final String SET_INTEGRATION_ID = "set_integration_identifiers";

    @Deprecated
    public static final String SET_LOG_LEVEL = "set_log_level";

    @Deprecated
    public static final String SUCCESSFUL_EMPTY_RESPONSE = "{\"success\":true}";

    @Deprecated
    public static final String UPDATE_ATTRIBUTION = "update_attribution_data";

    @Deprecated
    public static final String UPDATE_PROFILE = "update_profile";
    private ActivityProvider activity;
    private final Context appContext;
    private final Map<String, EventCallback<String>> onNewEvent;
    private final SerializationHelper serializationHelper;
    private final FileLocationTransformer transformFileLocation;
    private final CrossplatformUiHelper uiHelper;
    private final UrlHandler urlHandler;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b)\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006-"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyCallHandler$Companion;", "", "()V", "ACTIVATE", "", "ADAPTY_UI_CREATE_FLOW_VIEW", "ADAPTY_UI_CREATE_ONBOARDING_VIEW", "ADAPTY_UI_DISMISS_FLOW_VIEW", "ADAPTY_UI_DISMISS_ONBOARDING_VIEW", "ADAPTY_UI_OPEN_URL", "ADAPTY_UI_PRESENT_FLOW_VIEW", "ADAPTY_UI_PRESENT_ONBOARDING_VIEW", "ADAPTY_UI_REQUEST_APP_REVIEW", "ADAPTY_UI_SHOW_DIALOG", "CREATE_WEB_PAYWALL_URL", "DID_LOAD_LATEST_PROFILE", "FLOW_VIEW_DID_ANSWER_PERMISSION", "GET_CURRENT_INSTALLATION_STATUS", "GET_FLOW", "GET_FLOW_FOR_DEFAULT_AUDIENCE", "GET_ONBOARDING", "GET_ONBOARDING_FOR_DEFAULT_AUDIENCE", "GET_PAYWALL_PRODUCTS", "GET_PROFILE", "GET_SDK_VERSION", "IDENTIFY", "IS_ACTIVATED", "LOGOUT", "LOG_SHOW_FLOW", "MAKE_PURCHASE", "OBSERVER_PURCHASE_DID_FINISH", "OBSERVER_PURCHASE_DID_START", "OBSERVER_RESTORE_DID_FINISH", "OBSERVER_RESTORE_DID_START", "ON_INSTALLATION_DETAILS_FAIL", "ON_INSTALLATION_DETAILS_SUCCESS", "OPEN_WEB_PAYWALL", "REPORT_TRANSACTION", "RESTORE_PURCHASES", "SET_FALLBACK", "SET_INTEGRATION_ID", "SET_LOG_LEVEL", "SUCCESSFUL_EMPTY_RESPONSE", "UPDATE_ATTRIBUTION", "UPDATE_PROFILE", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AdaptyCallHandler(Context context, SerializationHelper serializationHelper, CrossplatformUiHelper crossplatformUiHelper, UrlHandler urlHandler, Map<String, EventCallback<String>> map, FileLocationTransformer fileLocationTransformer) {
        AbstractC10379bz0.m10865q(context, "appContext");
        AbstractC10379bz0.m10865q(serializationHelper, "serializationHelper");
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "uiHelper");
        AbstractC10379bz0.m10865q(urlHandler, "urlHandler");
        AbstractC10379bz0.m10865q(map, "onNewEvent");
        AbstractC10379bz0.m10865q(fileLocationTransformer, "transformFileLocation");
        this.appContext = context;
        this.serializationHelper = serializationHelper;
        this.uiHelper = crossplatformUiHelper;
        this.urlHandler = urlHandler;
        this.onNewEvent = map;
        this.transformFileLocation = fileLocationTransformer;
        this.activity = ActivityProvider.INSTANCE.getEmpty();
    }

    private final String adaptyError(AdaptyError error) {
        String errorJson = toErrorJson(error);
        AbstractC10379bz0.m10864p(errorJson, "toErrorJson(error)");
        return errorJson;
    }

    private final String adaptyResult(AdaptyResult<? extends Object> adaptyResult) {
        if (adaptyResult instanceof AdaptyResult.Success) {
            return success(((AdaptyResult.Success) adaptyResult).getValue());
        }
        if (adaptyResult instanceof AdaptyResult.Error) {
            return adaptyError(((AdaptyResult.Error) adaptyResult).getError());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String callParameterError(String methodName, Throwable originalError) {
        String message;
        if (originalError == null || (message = originalError.getLocalizedMessage()) == null) {
            message = originalError != null ? originalError.getMessage() : null;
        }
        String errorJson = toErrorJson(AdaptyErrorCode.DECODING_FAILED, "Error while parsing parameter", AbstractC9327Mm1.m4812s("Method: ", methodName, ", OriginalError: ", message));
        AbstractC10379bz0.m10864p(errorJson, "toErrorJson(AdaptyErrorC…_FAILED, message, detail)");
        return errorJson;
    }

    public static /* synthetic */ String callParameterError$default(AdaptyCallHandler adaptyCallHandler, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        return adaptyCallHandler.callParameterError(str, th);
    }

    private final String emptyResultOrError(AdaptyError error) {
        return error == null ? success() : adaptyError(error);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleActivate(java.lang.Object r6, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r7) {
        /*
            r5 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r5)
            r1 = 0
            boolean r2 = r6 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r6 = r1
        Ld:
            if (r6 == 0) goto L20
            int r2 = r6.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r6 = r1
        L17:
            if (r6 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.ActivateArgs> r2 = com.adapty.internal.crossplatform.ActivateArgs.class
            java.lang.Object r6 = r0.fromJson(r6, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r6 = r1
        L21:
            com.adapty.internal.crossplatform.ActivateArgs r6 = (com.adapty.internal.crossplatform.ActivateArgs) r6
            if (r6 != 0) goto L30
            java.lang.String r6 = "activate"
            r0 = 2
            java.lang.String r6 = callParameterError$default(r5, r6, r1, r0, r1)
            r7.invoke(r6)
            return
        L30:
            com.adapty.internal.crossplatform.CrossplatformConfig r6 = r6.getConfiguration()
            java.lang.String r0 = r6.getCrossPlatformSdkName()
            if (r0 == 0) goto L61
            int r0 = r0.length()
            if (r0 != 0) goto L41
            goto L61
        L41:
            java.lang.String r0 = r6.getCrossPlatformSdkVersion()
            if (r0 == 0) goto L61
            int r0 = r0.length()
            if (r0 != 0) goto L4e
            goto L61
        L4e:
            com.adapty.internal.crossplatform.CrossplatformHelper$Companion r0 = com.adapty.internal.crossplatform.CrossplatformHelper.INSTANCE
            com.adapty.internal.crossplatform.MetaInfo$Companion r2 = com.adapty.internal.crossplatform.MetaInfo.INSTANCE
            java.lang.String r3 = r6.getCrossPlatformSdkName()
            java.lang.String r4 = r6.getCrossPlatformSdkVersion()
            com.adapty.internal.crossplatform.MetaInfo r2 = r2.from(r3, r4)
            r0.setMeta$crossplatform_release(r2)
        L61:
            com.adapty.utils.AdaptyLogLevel r0 = r6.getLogLevel()
            if (r0 == 0) goto L6a
            com.adapty.Adapty.setLogLevel(r0)
        L6a:
            com.adapty.internal.crossplatform.ui.CrossplatformUiHelper r0 = r5.uiHelper
            com.adapty.models.AdaptyConfig r2 = r6.getBaseConfig()
            boolean r2 = r2.getObserverMode()
            r0.setObserverMode(r2)
            android.content.Context r0 = r5.appContext
            com.adapty.models.AdaptyConfig r2 = r6.getBaseConfig()
            com.adapty.Adapty.activate(r0, r2)
            boolean r0 = r6 instanceof com.adapty.internal.crossplatform.CrossplatformConfigWithUi
            if (r0 == 0) goto L87
            r1 = r6
            com.adapty.internal.crossplatform.CrossplatformConfigWithUi r1 = (com.adapty.internal.crossplatform.CrossplatformConfigWithUi) r1
        L87:
            if (r1 == 0) goto L92
            com.adapty.ui.AdaptyUI$MediaCacheConfiguration r6 = r1.getMediaCache()
            if (r6 == 0) goto L92
            com.adapty.p007ui.AdaptyUI.configureMediaCache(r6)
        L92:
            r5.handleProfileUpdates()
            r5.handleInstallationDetailsUpdates()
            r5.handleUiEvents()
            java.lang.String r6 = r5.success()
            r7.invoke(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleActivate(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleAdaptyUiOpenUrl(java.lang.Object r4, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r5) {
        /*
            r3 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r3)
            r1 = 0
            boolean r2 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L20
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r4 = r1
        L17:
            if (r4 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.OpenUrlArgs> r2 = com.adapty.internal.crossplatform.OpenUrlArgs.class
            java.lang.Object r4 = r0.fromJson(r4, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r4 = r1
        L21:
            com.adapty.internal.crossplatform.OpenUrlArgs r4 = (com.adapty.internal.crossplatform.OpenUrlArgs) r4
            if (r4 == 0) goto L4b
            java.lang.String r0 = r4.getUrl()
            int r0 = r0.length()
            if (r0 <= 0) goto L30
            goto L31
        L30:
            r4 = r1
        L31:
            if (r4 != 0) goto L34
            goto L4b
        L34:
            java.lang.String r0 = r4.getUrl()
            com.adapty.models.AdaptyWebPresentation r4 = r4.getOpenIn()
            if (r4 != 0) goto L40
            com.adapty.models.AdaptyWebPresentation r4 = com.adapty.models.AdaptyWebPresentation.ExternalBrowser
        L40:
            r3.handleOpenUrl(r0, r4)
            java.lang.String r4 = r3.success()
            r5.invoke(r4)
            return
        L4b:
            java.lang.String r4 = "adapty_ui_open_url"
            r0 = 2
            java.lang.String r4 = callParameterError$default(r3, r4, r1, r0, r1)
            r5.invoke(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleAdaptyUiOpenUrl(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    private final void handleAdaptyUiRequestAppReview(ResultCallback<String> onResult) {
        Activity invoke = this.activity.invoke();
        if (invoke != null) {
            new AdaptyFlowDefaultEventListener().onShowAppRate(invoke);
        }
        onResult.invoke(success());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleCreateFlowView(java.lang.Object r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r4 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r4)
            r1 = 0
            boolean r2 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L20
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r5 = r1
        L17:
            if (r5 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.ui.CreateFlowViewArgs> r2 = com.adapty.internal.crossplatform.p005ui.CreateFlowViewArgs.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r5 = r1
        L21:
            com.adapty.internal.crossplatform.ui.CreateFlowViewArgs r5 = (com.adapty.internal.crossplatform.p005ui.CreateFlowViewArgs) r5
            if (r5 != 0) goto L30
            java.lang.String r5 = "adapty_ui_create_flow_view"
            r0 = 2
            java.lang.String r5 = callParameterError$default(r4, r5, r1, r0, r1)
            r6.invoke(r5)
            return
        L30:
            com.adapty.internal.crossplatform.ui.CrossplatformUiHelper r0 = r4.uiHelper
            W5 r1 = new W5
            r2 = 6
            r1.<init>(r6, r4, r2)
            W5 r2 = new W5
            r3 = 7
            r2.<init>(r6, r4, r3)
            r0.handleCreateFlowView(r5, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleCreateFlowView(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreateFlowView$lambda$53(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyUiFlowView adaptyUiFlowView) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyUiFlowView, AdaptyUiEventListener.VIEW);
        resultCallback.invoke(adaptyCallHandler.success(adaptyUiFlowView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreateFlowView$lambda$54(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyError, "error");
        resultCallback.invoke(adaptyCallHandler.adaptyError(adaptyError));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleCreateOnboardingView(java.lang.Object r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r4 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r4)
            r1 = 0
            boolean r2 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L20
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r5 = r1
        L17:
            if (r5 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.ui.CreateOnboardingViewArgs> r2 = com.adapty.internal.crossplatform.p005ui.CreateOnboardingViewArgs.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r5 = r1
        L21:
            com.adapty.internal.crossplatform.ui.CreateOnboardingViewArgs r5 = (com.adapty.internal.crossplatform.p005ui.CreateOnboardingViewArgs) r5
            if (r5 != 0) goto L30
            java.lang.String r5 = "adapty_ui_create_onboarding_view"
            r0 = 2
            java.lang.String r5 = callParameterError$default(r4, r5, r1, r0, r1)
            r6.invoke(r5)
            return
        L30:
            com.adapty.internal.crossplatform.ui.CrossplatformUiHelper r0 = r4.uiHelper
            W5 r1 = new W5
            r2 = 0
            r1.<init>(r6, r4, r2)
            W5 r2 = new W5
            r3 = 1
            r2.<init>(r6, r4, r3)
            r0.handleCreateOnboardingView(r5, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleCreateOnboardingView(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreateOnboardingView$lambda$62(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyUiOnboardingView adaptyUiOnboardingView) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyUiOnboardingView, AdaptyUiEventListener.VIEW);
        resultCallback.invoke(adaptyCallHandler.success(adaptyUiOnboardingView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreateOnboardingView$lambda$63(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyError, "error");
        resultCallback.invoke(adaptyCallHandler.adaptyError(adaptyError));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleCreateWebPaywallUrl(java.lang.Object r4, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r5) {
        /*
            r3 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r3)
            r1 = 0
            boolean r2 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L20
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r4 = r1
        L17:
            if (r4 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.WebPaywallArgs> r2 = com.adapty.internal.crossplatform.WebPaywallArgs.class
            java.lang.Object r4 = r0.fromJson(r4, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r4 = r1
        L21:
            com.adapty.internal.crossplatform.WebPaywallArgs r4 = (com.adapty.internal.crossplatform.WebPaywallArgs) r4
            if (r4 != 0) goto L30
            java.lang.String r4 = "create_web_paywall_url"
            r0 = 2
            java.lang.String r4 = callParameterError$default(r3, r4, r1, r0, r1)
            r5.invoke(r4)
            return
        L30:
            boolean r0 = r4 instanceof com.adapty.internal.crossplatform.WebPaywallArgs.Paywall
            if (r0 == 0) goto L45
            com.adapty.internal.crossplatform.WebPaywallArgs$Paywall r4 = (com.adapty.internal.crossplatform.WebPaywallArgs.Paywall) r4
            com.adapty.models.AdaptyFlowPaywall r4 = r4.getValue()
            U5 r0 = new U5
            r1 = 12
            r0.<init>(r5, r3, r1)
            com.adapty.Adapty.createWebPaywallUrl(r4, r0)
            goto L59
        L45:
            boolean r0 = r4 instanceof com.adapty.internal.crossplatform.WebPaywallArgs.Product
            if (r0 == 0) goto L59
            com.adapty.internal.crossplatform.WebPaywallArgs$Product r4 = (com.adapty.internal.crossplatform.WebPaywallArgs.Product) r4
            com.adapty.models.AdaptyPaywallProduct r4 = r4.getValue()
            U5 r0 = new U5
            r1 = 18
            r0.<init>(r5, r3, r1)
            com.adapty.Adapty.createWebPaywallUrl(r4, r0)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleCreateWebPaywallUrl(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreateWebPaywallUrl$lambda$49(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult.map(AdaptyCallHandler$handleCreateWebPaywallUrl$1$1.INSTANCE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreateWebPaywallUrl$lambda$50(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult.map(AdaptyCallHandler$handleCreateWebPaywallUrl$2$1.INSTANCE)));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleDismissFlowView(java.lang.Object r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r4 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r4)
            r1 = 0
            boolean r2 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L20
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r5 = r1
        L17:
            if (r5 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.ui.DismissViewArgs> r2 = com.adapty.internal.crossplatform.p005ui.DismissViewArgs.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r5 = r1
        L21:
            com.adapty.internal.crossplatform.ui.DismissViewArgs r5 = (com.adapty.internal.crossplatform.p005ui.DismissViewArgs) r5
            if (r5 != 0) goto L30
            java.lang.String r5 = "adapty_ui_dismiss_flow_view"
            r0 = 2
            java.lang.String r5 = callParameterError$default(r4, r5, r1, r0, r1)
            r6.invoke(r5)
            return
        L30:
            com.adapty.internal.crossplatform.ui.CrossplatformUiHelper r0 = r4.uiHelper
            java.lang.String r5 = r5.getId()
            W5 r1 = new W5
            r2 = 2
            r1.<init>(r6, r4, r2)
            W5 r2 = new W5
            r3 = 3
            r2.<init>(r6, r4, r3)
            r0.handleDismissView(r5, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleDismissFlowView(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDismissFlowView$lambda$59(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, Ti2 ti2) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(ti2, "it");
        resultCallback.invoke(adaptyCallHandler.success());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDismissFlowView$lambda$60(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyUiBridgeError adaptyUiBridgeError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyUiBridgeError, "error");
        resultCallback.invoke(adaptyCallHandler.uiBridgeError(adaptyUiBridgeError));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleDismissOnboardingView(java.lang.Object r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r4 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r4)
            r1 = 0
            boolean r2 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L20
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r5 = r1
        L17:
            if (r5 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.ui.DismissViewArgs> r2 = com.adapty.internal.crossplatform.p005ui.DismissViewArgs.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r5 = r1
        L21:
            com.adapty.internal.crossplatform.ui.DismissViewArgs r5 = (com.adapty.internal.crossplatform.p005ui.DismissViewArgs) r5
            if (r5 != 0) goto L30
            java.lang.String r5 = "adapty_ui_dismiss_onboarding_view"
            r0 = 2
            java.lang.String r5 = callParameterError$default(r4, r5, r1, r0, r1)
            r6.invoke(r5)
            return
        L30:
            com.adapty.internal.crossplatform.ui.CrossplatformUiHelper r0 = r4.uiHelper
            java.lang.String r5 = r5.getId()
            W5 r1 = new W5
            r2 = 8
            r1.<init>(r6, r4, r2)
            W5 r2 = new W5
            r3 = 9
            r2.<init>(r6, r4, r3)
            r0.handleDismissOnboardingView(r5, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleDismissOnboardingView(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDismissOnboardingView$lambda$68(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, Ti2 ti2) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(ti2, "it");
        resultCallback.invoke(adaptyCallHandler.success());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDismissOnboardingView$lambda$69(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyUiBridgeError adaptyUiBridgeError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyUiBridgeError, "error");
        resultCallback.invoke(adaptyCallHandler.uiBridgeError(adaptyUiBridgeError));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleFlowViewDidAnswerPermission(java.lang.Object r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r4 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r4)
            r1 = 0
            boolean r2 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L20
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r5 = r1
        L17:
            if (r5 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.FlowViewDidAnswerPermissionArgs> r2 = com.adapty.internal.crossplatform.FlowViewDidAnswerPermissionArgs.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r5 = r1
        L21:
            com.adapty.internal.crossplatform.FlowViewDidAnswerPermissionArgs r5 = (com.adapty.internal.crossplatform.FlowViewDidAnswerPermissionArgs) r5
            if (r5 == 0) goto L60
            java.lang.String r0 = r5.getEventId()
            if (r0 == 0) goto L3e
            int r0 = r0.length()
            if (r0 != 0) goto L32
            goto L3e
        L32:
            java.lang.String r0 = r5.getStatus()
            if (r0 == 0) goto L3e
            int r0 = r0.length()
            if (r0 != 0) goto L3f
        L3e:
            r5 = r1
        L3f:
            if (r5 == 0) goto L60
            com.adapty.internal.crossplatform.ui.CrossplatformUiHelper r0 = r4.uiHelper
            java.lang.String r1 = r5.getEventId()
            java.lang.String r2 = r5.getStatus()
            java.lang.String r3 = "granted"
            boolean r2 = p000.AbstractC10379bz0.m10859k(r2, r3)
            java.lang.String r5 = r5.getDetail()
            r0.answerPermission(r1, r2, r5)
            java.lang.String r5 = r4.success()
            r6.invoke(r5)
            return
        L60:
            java.lang.String r5 = "flow_view_did_answer_permission"
            r0 = 2
            java.lang.String r5 = callParameterError$default(r4, r5, r1, r0, r1)
            r6.invoke(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleFlowViewDidAnswerPermission(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    private final void handleGetCurrentInstallationStatus(ResultCallback<String> onResult) {
        Adapty.getCurrentInstallationStatus(new C1334U5(onResult, this, 14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetCurrentInstallationStatus$lambda$40(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleGetFlow(java.lang.Object r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r4 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r4)
            r1 = 0
            boolean r2 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L20
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r5 = r1
        L17:
            if (r5 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.GetPlacementArgs> r2 = com.adapty.internal.crossplatform.GetPlacementArgs.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r5 = r1
        L21:
            com.adapty.internal.crossplatform.GetPlacementArgs r5 = (com.adapty.internal.crossplatform.GetPlacementArgs) r5
            if (r5 == 0) goto L55
            java.lang.String r0 = r5.getPlacementId()
            if (r0 == 0) goto L31
            int r0 = r0.length()
            if (r0 != 0) goto L32
        L31:
            r5 = r1
        L32:
            if (r5 != 0) goto L35
            goto L55
        L35:
            java.lang.String r0 = r5.getPlacementId()
            com.adapty.models.AdaptyPlacementFetchPolicy r1 = r5.getFetchPolicy()
            if (r1 != 0) goto L41
            com.adapty.models.AdaptyPlacementFetchPolicy r1 = com.adapty.models.AdaptyPlacementFetchPolicy.Default
        L41:
            com.adapty.utils.TimeInterval r5 = r5.getLoadTimeout()
            if (r5 != 0) goto L4b
            com.adapty.utils.TimeInterval r5 = com.adapty.internal.utils.UtilsKt.getDEFAULT_PLACEMENT_TIMEOUT()
        L4b:
            U5 r2 = new U5
            r3 = 5
            r2.<init>(r6, r4, r3)
            com.adapty.Adapty.getFlow(r0, r1, r5, r2)
            return
        L55:
            java.lang.String r5 = "get_flow"
            r0 = 2
            java.lang.String r5 = callParameterError$default(r4, r5, r1, r0, r1)
            r6.invoke(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleGetFlow(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetFlow$lambda$11(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleGetFlowForDefaultAudience(java.lang.Object r4, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r5) {
        /*
            r3 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r3)
            r1 = 0
            boolean r2 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L20
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r4 = r1
        L17:
            if (r4 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.GetPlacementForDefaultAudienceArgs> r2 = com.adapty.internal.crossplatform.GetPlacementForDefaultAudienceArgs.class
            java.lang.Object r4 = r0.fromJson(r4, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r4 = r1
        L21:
            com.adapty.internal.crossplatform.GetPlacementForDefaultAudienceArgs r4 = (com.adapty.internal.crossplatform.GetPlacementForDefaultAudienceArgs) r4
            if (r4 == 0) goto L4c
            java.lang.String r0 = r4.getPlacementId()
            if (r0 == 0) goto L31
            int r0 = r0.length()
            if (r0 != 0) goto L32
        L31:
            r4 = r1
        L32:
            if (r4 != 0) goto L35
            goto L4c
        L35:
            java.lang.String r0 = r4.getPlacementId()
            com.adapty.models.AdaptyPlacementFetchPolicy r4 = r4.getFetchPolicy()
            if (r4 != 0) goto L41
            com.adapty.models.AdaptyPlacementFetchPolicy r4 = com.adapty.models.AdaptyPlacementFetchPolicy.Default
        L41:
            U5 r1 = new U5
            r2 = 10
            r1.<init>(r5, r3, r2)
            com.adapty.Adapty.getFlowForDefaultAudience(r0, r4, r1)
            return
        L4c:
            java.lang.String r4 = "get_flow_for_default_audience"
            r0 = 2
            java.lang.String r4 = callParameterError$default(r3, r4, r1, r0, r1)
            r5.invoke(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleGetFlowForDefaultAudience(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetFlowForDefaultAudience$lambda$14(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleGetOnboarding(java.lang.Object r6, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r7) {
        /*
            r5 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r5)
            r1 = 0
            boolean r2 = r6 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r6 = r1
        Ld:
            if (r6 == 0) goto L20
            int r2 = r6.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r6 = r1
        L17:
            if (r6 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.GetPlacementArgs> r2 = com.adapty.internal.crossplatform.GetPlacementArgs.class
            java.lang.Object r6 = r0.fromJson(r6, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r6 = r1
        L21:
            com.adapty.internal.crossplatform.GetPlacementArgs r6 = (com.adapty.internal.crossplatform.GetPlacementArgs) r6
            if (r6 == 0) goto L59
            java.lang.String r0 = r6.getPlacementId()
            if (r0 == 0) goto L31
            int r0 = r0.length()
            if (r0 != 0) goto L32
        L31:
            r6 = r1
        L32:
            if (r6 != 0) goto L35
            goto L59
        L35:
            java.lang.String r0 = r6.getPlacementId()
            java.lang.String r1 = r6.getLocale()
            com.adapty.models.AdaptyPlacementFetchPolicy r2 = r6.getFetchPolicy()
            if (r2 != 0) goto L45
            com.adapty.models.AdaptyPlacementFetchPolicy r2 = com.adapty.models.AdaptyPlacementFetchPolicy.Default
        L45:
            com.adapty.utils.TimeInterval r6 = r6.getLoadTimeout()
            if (r6 != 0) goto L4f
            com.adapty.utils.TimeInterval r6 = com.adapty.internal.utils.UtilsKt.getDEFAULT_PLACEMENT_TIMEOUT()
        L4f:
            U5 r3 = new U5
            r4 = 3
            r3.<init>(r7, r5, r4)
            com.adapty.Adapty.getOnboarding(r0, r1, r2, r6, r3)
            return
        L59:
            java.lang.String r6 = "get_onboarding"
            r0 = 2
            java.lang.String r6 = callParameterError$default(r5, r6, r1, r0, r1)
            r7.invoke(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleGetOnboarding(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetOnboarding$lambda$19(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleGetOnboardingForDefaultAudience(java.lang.Object r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r4 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r4)
            r1 = 0
            boolean r2 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L20
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r5 = r1
        L17:
            if (r5 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.GetPlacementForDefaultAudienceArgs> r2 = com.adapty.internal.crossplatform.GetPlacementForDefaultAudienceArgs.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r5 = r1
        L21:
            com.adapty.internal.crossplatform.GetPlacementForDefaultAudienceArgs r5 = (com.adapty.internal.crossplatform.GetPlacementForDefaultAudienceArgs) r5
            if (r5 == 0) goto L50
            java.lang.String r0 = r5.getPlacementId()
            if (r0 == 0) goto L31
            int r0 = r0.length()
            if (r0 != 0) goto L32
        L31:
            r5 = r1
        L32:
            if (r5 != 0) goto L35
            goto L50
        L35:
            java.lang.String r0 = r5.getPlacementId()
            java.lang.String r1 = r5.getLocale()
            com.adapty.models.AdaptyPlacementFetchPolicy r5 = r5.getFetchPolicy()
            if (r5 != 0) goto L45
            com.adapty.models.AdaptyPlacementFetchPolicy r5 = com.adapty.models.AdaptyPlacementFetchPolicy.Default
        L45:
            U5 r2 = new U5
            r3 = 15
            r2.<init>(r6, r4, r3)
            com.adapty.Adapty.getOnboardingForDefaultAudience(r0, r1, r5, r2)
            return
        L50:
            java.lang.String r5 = "get_onboarding_for_default_audience"
            r0 = 2
            java.lang.String r5 = callParameterError$default(r4, r5, r1, r0, r1)
            r6.invoke(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleGetOnboardingForDefaultAudience(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetOnboardingForDefaultAudience$lambda$22(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult));
    }

    private final void handleGetPaywallProducts(Object argument, ResultCallback<String> onResult) {
        Object obj;
        GetPaywallProductsArgs getPaywallProductsArgs;
        AdaptyFlow flow;
        String str;
        SerializationHelper serializationHelper = this.serializationHelper;
        try {
            str = argument instanceof String ? (String) argument : null;
        } catch (Throwable unused) {
        }
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                obj = serializationHelper.fromJson(str, GetPaywallProductsArgs.class);
                getPaywallProductsArgs = (GetPaywallProductsArgs) obj;
                if (getPaywallProductsArgs != null || (flow = getPaywallProductsArgs.getFlow()) == null) {
                    onResult.invoke(callParameterError$default(this, GET_PAYWALL_PRODUCTS, null, 2, null));
                } else {
                    Adapty.getPaywallProducts(flow, new C1334U5(onResult, this, 13));
                    return;
                }
            }
        }
        obj = null;
        getPaywallProductsArgs = (GetPaywallProductsArgs) obj;
        if (getPaywallProductsArgs != null) {
        }
        onResult.invoke(callParameterError$default(this, GET_PAYWALL_PRODUCTS, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetPaywallProducts$lambda$16(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult));
    }

    private final void handleGetProfile(ResultCallback<String> onResult) {
        Adapty.getProfile(new C1334U5(onResult, this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetProfile$lambda$29(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult));
    }

    private final void handleGetSdkVersion(ResultCallback<String> onResult) {
        onResult.invoke(success(LibraryGroupInternalsKt.getAdaptySdkVersion()));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleIdentify(java.lang.Object r4, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r5) {
        /*
            r3 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r3)
            r1 = 0
            boolean r2 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L20
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r4 = r1
        L17:
            if (r4 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.IdentifyArgs> r2 = com.adapty.internal.crossplatform.IdentifyArgs.class
            java.lang.Object r4 = r0.fromJson(r4, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r4 = r1
        L21:
            com.adapty.internal.crossplatform.IdentifyArgs r4 = (com.adapty.internal.crossplatform.IdentifyArgs) r4
            if (r4 != 0) goto L30
            java.lang.String r4 = "identify"
            r0 = 2
            java.lang.String r4 = callParameterError$default(r3, r4, r1, r0, r1)
            r5.invoke(r4)
            return
        L30:
            java.lang.String r0 = r4.getCustomerUserId()
            java.lang.String r4 = r4.getGpObfuscatedAccountId()
            U5 r1 = new U5
            r2 = 21
            r1.<init>(r5, r3, r2)
            com.adapty.Adapty.identify(r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleIdentify(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleIdentify$lambda$5(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(adaptyError));
    }

    private final void handleInstallationDetailsUpdates() {
        Adapty.setOnInstallationDetailsListener(new OnInstallationDetailsListener() { // from class: com.adapty.internal.crossplatform.AdaptyCallHandler$handleInstallationDetailsUpdates$1
            @Override // com.adapty.listeners.OnInstallationDetailsListener
            public void onInstallationDetailsFailure(AdaptyError error) {
                AbstractC10379bz0.m10865q(error, "error");
                Map<String, EventCallback<String>> onNewEvent = AdaptyCallHandler.this.getOnNewEvent();
                AdaptyCallHandler adaptyCallHandler = AdaptyCallHandler.this;
                Iterator<Map.Entry<String, EventCallback<String>>> it = onNewEvent.entrySet().iterator();
                while (it.hasNext()) {
                    EventCallback<String> value = it.next().getValue();
                    String json = adaptyCallHandler.serializationHelper.toJson(AbstractC10949fW0.m29437j0(new Pair("id", AdaptyCallHandler.ON_INSTALLATION_DETAILS_FAIL), new Pair("error", error)));
                    AbstractC10379bz0.m10864p(json, "serializationHelper.toJs…                        )");
                    value.invoke(AdaptyCallHandler.ON_INSTALLATION_DETAILS_FAIL, json);
                }
            }

            @Override // com.adapty.listeners.OnInstallationDetailsListener
            public void onInstallationDetailsSuccess(AdaptyInstallationDetails details) {
                AbstractC10379bz0.m10865q(details, AdaptyInstallationStatusTypeAdapterFactory.DETAILS);
                Map<String, EventCallback<String>> onNewEvent = AdaptyCallHandler.this.getOnNewEvent();
                AdaptyCallHandler adaptyCallHandler = AdaptyCallHandler.this;
                Iterator<Map.Entry<String, EventCallback<String>>> it = onNewEvent.entrySet().iterator();
                while (it.hasNext()) {
                    EventCallback<String> value = it.next().getValue();
                    String json = adaptyCallHandler.serializationHelper.toJson(AbstractC10949fW0.m29437j0(new Pair("id", AdaptyCallHandler.ON_INSTALLATION_DETAILS_SUCCESS), new Pair(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, details)));
                    AbstractC10379bz0.m10864p(json, "serializationHelper.toJs…                        )");
                    value.invoke(AdaptyCallHandler.ON_INSTALLATION_DETAILS_SUCCESS, json);
                }
            }
        });
    }

    private final void handleIsActivated(ResultCallback<String> onResult) {
        onResult.invoke(success(Boolean.valueOf(Adapty.isActivated())));
    }

    private final void handleLogShowFlow(Object argument, ResultCallback<String> onResult) {
        Object obj;
        LogShowFlowArgs logShowFlowArgs;
        AdaptyFlow flow;
        String str;
        SerializationHelper serializationHelper = this.serializationHelper;
        try {
            str = argument instanceof String ? (String) argument : null;
        } catch (Throwable unused) {
        }
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                obj = serializationHelper.fromJson(str, LogShowFlowArgs.class);
                logShowFlowArgs = (LogShowFlowArgs) obj;
                if (logShowFlowArgs != null || (flow = logShowFlowArgs.getFlow()) == null) {
                    onResult.invoke(callParameterError$default(this, LOG_SHOW_FLOW, null, 2, null));
                } else {
                    Adapty.logShowFlow(flow, new C1334U5(onResult, this, 9));
                    return;
                }
            }
        }
        obj = null;
        logShowFlowArgs = (LogShowFlowArgs) obj;
        if (logShowFlowArgs != null) {
        }
        onResult.invoke(callParameterError$default(this, LOG_SHOW_FLOW, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLogShowFlow$lambda$8(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(adaptyError));
    }

    private final void handleLogout(ResultCallback<String> onResult) {
        Adapty.logout(new C1334U5(onResult, this, 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLogout$lambda$51(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(adaptyError));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleMakePurchase(java.lang.Object r9, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r10) {
        /*
            r8 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r8)
            r1 = 0
            boolean r2 = r9 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r9 = r1
        Ld:
            if (r9 == 0) goto L20
            int r2 = r9.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r9 = r1
        L17:
            if (r9 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.MakePurchaseArgs> r2 = com.adapty.internal.crossplatform.MakePurchaseArgs.class
            java.lang.Object r9 = r0.fromJson(r9, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r9 = r1
        L21:
            com.adapty.internal.crossplatform.MakePurchaseArgs r9 = (com.adapty.internal.crossplatform.MakePurchaseArgs) r9
            if (r9 == 0) goto L30
            com.adapty.models.AdaptyPaywallProduct r0 = r9.getProduct()
            if (r0 == 0) goto L2d
            r4 = r9
            goto L2e
        L2d:
            r4 = r1
        L2e:
            if (r4 != 0) goto L33
        L30:
            r6 = r8
            r5 = r10
            goto L49
        L33:
            com.adapty.internal.crossplatform.ActivityProvider r9 = r8.activity
            android.app.Activity r3 = r9.invoke()
            if (r3 == 0) goto L47
            V5 r2 = new V5
            r7 = 1
            r6 = r8
            r5 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r3.runOnUiThread(r2)
            goto L48
        L47:
            r6 = r8
        L48:
            return
        L49:
            java.lang.String r9 = "make_purchase"
            r10 = 2
            java.lang.String r9 = callParameterError$default(r8, r9, r1, r10, r1)
            r5.invoke(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleMakePurchase(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleMakePurchase$lambda$27$lambda$26(Activity activity, MakePurchaseArgs makePurchaseArgs, ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler) {
        AbstractC10379bz0.m10865q(activity, "$activity");
        AbstractC10379bz0.m10865q(makePurchaseArgs, "$args");
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AdaptyPaywallProduct product = makePurchaseArgs.getProduct();
        AdaptyPurchaseParameters parameters = makePurchaseArgs.getParameters();
        if (parameters == null) {
            parameters = AdaptyPurchaseParameters.Empty;
        }
        Adapty.makePurchase(activity, product, parameters, new C1334U5(resultCallback, adaptyCallHandler, 17));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleMakePurchase$lambda$27$lambda$26$lambda$25(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult));
    }

    private final void handleObserverPurchaseDidFinish(Object argument, ResultCallback<String> onResult) {
        ObserverModeRequestArgs parseObserverModeArgs = parseObserverModeArgs(argument, OBSERVER_PURCHASE_DID_FINISH, onResult);
        if (parseObserverModeArgs == null) {
            return;
        }
        this.uiHelper.observerPurchaseDidFinish(parseObserverModeArgs.getEventId());
        onResult.invoke(success());
    }

    private final void handleObserverPurchaseDidStart(Object argument, ResultCallback<String> onResult) {
        ObserverModeRequestArgs parseObserverModeArgs = parseObserverModeArgs(argument, OBSERVER_PURCHASE_DID_START, onResult);
        if (parseObserverModeArgs == null) {
            return;
        }
        this.uiHelper.observerPurchaseDidStart(parseObserverModeArgs.getEventId());
        onResult.invoke(success());
    }

    private final void handleObserverRestoreDidFinish(Object argument, ResultCallback<String> onResult) {
        ObserverModeRequestArgs parseObserverModeArgs = parseObserverModeArgs(argument, OBSERVER_RESTORE_DID_FINISH, onResult);
        if (parseObserverModeArgs == null) {
            return;
        }
        this.uiHelper.observerRestoreDidFinish(parseObserverModeArgs.getEventId());
        onResult.invoke(success());
    }

    private final void handleObserverRestoreDidStart(Object argument, ResultCallback<String> onResult) {
        ObserverModeRequestArgs parseObserverModeArgs = parseObserverModeArgs(argument, OBSERVER_RESTORE_DID_START, onResult);
        if (parseObserverModeArgs == null) {
            return;
        }
        this.uiHelper.observerRestoreDidStart(parseObserverModeArgs.getEventId());
        onResult.invoke(success());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleOpenWebPaywall(java.lang.Object r9, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r10) {
        /*
            r8 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r8)
            r1 = 0
            boolean r2 = r9 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r9 = r1
        Ld:
            if (r9 == 0) goto L20
            int r2 = r9.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r9 = r1
        L17:
            if (r9 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.WebPaywallArgs> r2 = com.adapty.internal.crossplatform.WebPaywallArgs.class
            java.lang.Object r9 = r0.fromJson(r9, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r9 = r1
        L21:
            r3 = r9
            com.adapty.internal.crossplatform.WebPaywallArgs r3 = (com.adapty.internal.crossplatform.WebPaywallArgs) r3
            if (r3 != 0) goto L31
            java.lang.String r9 = "create_web_paywall_url"
            r0 = 2
            java.lang.String r9 = callParameterError$default(r8, r9, r1, r0, r1)
            r10.invoke(r9)
            return
        L31:
            com.adapty.internal.crossplatform.ActivityProvider r9 = r8.activity
            android.app.Activity r4 = r9.invoke()
            if (r4 == 0) goto L44
            V5 r2 = new V5
            r7 = 0
            r6 = r8
            r5 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r4.runOnUiThread(r2)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleOpenWebPaywall(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleOpenWebPaywall$lambda$47$lambda$46(WebPaywallArgs webPaywallArgs, Activity activity, ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler) {
        AbstractC10379bz0.m10865q(webPaywallArgs, "$args");
        AbstractC10379bz0.m10865q(activity, "$activity");
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AdaptyWebPresentation presentation = webPaywallArgs.getPresentation();
        if (presentation == null) {
            presentation = AdaptyWebPresentation.ExternalBrowser;
        }
        if (webPaywallArgs instanceof WebPaywallArgs.Paywall) {
            Adapty.openWebPaywall(activity, ((WebPaywallArgs.Paywall) webPaywallArgs).getValue(), presentation, new C1334U5(resultCallback, adaptyCallHandler, 7));
        } else if (webPaywallArgs instanceof WebPaywallArgs.Product) {
            Adapty.openWebPaywall(activity, ((WebPaywallArgs.Product) webPaywallArgs).getValue(), presentation, new C1334U5(resultCallback, adaptyCallHandler, 8));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleOpenWebPaywall$lambda$47$lambda$46$lambda$44(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(adaptyError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleOpenWebPaywall$lambda$47$lambda$46$lambda$45(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(adaptyError));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handlePresentFlowView(java.lang.Object r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r4 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r4)
            r1 = 0
            boolean r2 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L20
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r5 = r1
        L17:
            if (r5 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.ui.PresentViewArgs> r2 = com.adapty.internal.crossplatform.p005ui.PresentViewArgs.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r5 = r1
        L21:
            com.adapty.internal.crossplatform.ui.PresentViewArgs r5 = (com.adapty.internal.crossplatform.p005ui.PresentViewArgs) r5
            if (r5 != 0) goto L30
            java.lang.String r5 = "adapty_ui_present_flow_view"
            r0 = 2
            java.lang.String r5 = callParameterError$default(r4, r5, r1, r0, r1)
            r6.invoke(r5)
            return
        L30:
            com.adapty.internal.crossplatform.ui.CrossplatformUiHelper r0 = r4.uiHelper
            java.lang.String r5 = r5.getId()
            W5 r1 = new W5
            r2 = 4
            r1.<init>(r6, r4, r2)
            W5 r2 = new W5
            r3 = 5
            r2.<init>(r6, r4, r3)
            r0.handlePresentView(r5, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handlePresentFlowView(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePresentFlowView$lambda$56(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, Ti2 ti2) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(ti2, "it");
        resultCallback.invoke(adaptyCallHandler.success());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePresentFlowView$lambda$57(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyUiBridgeError adaptyUiBridgeError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyUiBridgeError, "error");
        resultCallback.invoke(adaptyCallHandler.uiBridgeError(adaptyUiBridgeError));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handlePresentOnboardingView(java.lang.Object r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r4 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r4)
            r1 = 0
            boolean r2 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L20
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r5 = r1
        L17:
            if (r5 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.ui.PresentViewArgs> r2 = com.adapty.internal.crossplatform.p005ui.PresentViewArgs.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r5 = r1
        L21:
            com.adapty.internal.crossplatform.ui.PresentViewArgs r5 = (com.adapty.internal.crossplatform.p005ui.PresentViewArgs) r5
            if (r5 != 0) goto L30
            java.lang.String r5 = "adapty_ui_present_onboarding_view"
            r0 = 2
            java.lang.String r5 = callParameterError$default(r4, r5, r1, r0, r1)
            r6.invoke(r5)
            return
        L30:
            com.adapty.internal.crossplatform.ui.CrossplatformUiHelper r0 = r4.uiHelper
            java.lang.String r5 = r5.getId()
            W5 r1 = new W5
            r2 = 10
            r1.<init>(r6, r4, r2)
            W5 r2 = new W5
            r3 = 11
            r2.<init>(r6, r4, r3)
            r0.handlePresentOnboardingView(r5, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handlePresentOnboardingView(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePresentOnboardingView$lambda$65(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, Ti2 ti2) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(ti2, "it");
        resultCallback.invoke(adaptyCallHandler.success());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePresentOnboardingView$lambda$66(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyUiBridgeError adaptyUiBridgeError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyUiBridgeError, "error");
        resultCallback.invoke(adaptyCallHandler.uiBridgeError(adaptyUiBridgeError));
    }

    private final void handleProfileUpdates() {
        Adapty.setOnProfileUpdatedListener(new OnProfileUpdatedListener() { // from class: com.adapty.internal.crossplatform.AdaptyCallHandler$handleProfileUpdates$1
            @Override // com.adapty.listeners.OnProfileUpdatedListener
            public void onProfileReceived(AdaptyProfile profile) {
                AbstractC10379bz0.m10865q(profile, "profile");
                Map<String, EventCallback<String>> onNewEvent = AdaptyCallHandler.this.getOnNewEvent();
                AdaptyCallHandler adaptyCallHandler = AdaptyCallHandler.this;
                Iterator<Map.Entry<String, EventCallback<String>>> it = onNewEvent.entrySet().iterator();
                while (it.hasNext()) {
                    EventCallback<String> value = it.next().getValue();
                    String json = adaptyCallHandler.serializationHelper.toJson(AbstractC10949fW0.m29437j0(new Pair("id", AdaptyCallHandler.DID_LOAD_LATEST_PROFILE), new Pair("profile", profile)));
                    AbstractC10379bz0.m10864p(json, "serializationHelper.toJs…                        )");
                    value.invoke(AdaptyCallHandler.DID_LOAD_LATEST_PROFILE, json);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleReportTransaction(java.lang.Object r4, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r5) {
        /*
            r3 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r3)
            r1 = 0
            boolean r2 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L20
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r4 = r1
        L17:
            if (r4 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.SetVariationIdArgs> r2 = com.adapty.internal.crossplatform.SetVariationIdArgs.class
            java.lang.Object r4 = r0.fromJson(r4, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r4 = r1
        L21:
            com.adapty.internal.crossplatform.SetVariationIdArgs r4 = (com.adapty.internal.crossplatform.SetVariationIdArgs) r4
            if (r4 == 0) goto L4c
            java.lang.String r0 = r4.getTransactionId()
            if (r0 == 0) goto L31
            int r0 = r0.length()
            if (r0 != 0) goto L32
        L31:
            r4 = r1
        L32:
            if (r4 == 0) goto L4c
            com.adapty.utils.TransactionInfo$Companion r0 = com.adapty.utils.TransactionInfo.INSTANCE
            java.lang.String r1 = r4.getTransactionId()
            com.adapty.utils.TransactionInfo r0 = r0.fromId(r1)
            java.lang.String r4 = r4.getVariationId()
            U5 r1 = new U5
            r2 = 6
            r1.<init>(r5, r3, r2)
            com.adapty.Adapty.reportTransaction(r0, r4, r1)
            return
        L4c:
            java.lang.String r4 = "report_transaction"
            r0 = 2
            java.lang.String r4 = callParameterError$default(r3, r4, r1, r0, r1)
            r5.invoke(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleReportTransaction(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleReportTransaction$lambda$39(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        AdaptyResult.Error error = adaptyResult instanceof AdaptyResult.Error ? (AdaptyResult.Error) adaptyResult : null;
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(error != null ? error.getError() : null));
    }

    private final void handleRestorePurchases(ResultCallback<String> onResult) {
        Adapty.restorePurchases(new C1334U5(onResult, this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleRestorePurchases$lambda$28(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyResult, "result");
        resultCallback.invoke(adaptyCallHandler.adaptyResult(adaptyResult));
    }

    private final void handleSetFallback(Object argument, ResultCallback<String> onResult) {
        Object obj;
        FileLocationArgs fileLocationArgs;
        String value;
        String str;
        SerializationHelper serializationHelper = this.serializationHelper;
        try {
            str = argument instanceof String ? (String) argument : null;
        } catch (Throwable unused) {
        }
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                obj = serializationHelper.fromJson(str, FileLocationArgs.class);
                fileLocationArgs = (FileLocationArgs) obj;
                if (fileLocationArgs != null || (value = fileLocationArgs.getValue()) == null) {
                    onResult.invoke(callParameterError$default(this, SET_FALLBACK, null, 2, null));
                } else {
                    Adapty.setFallback(this.transformFileLocation.invoke(value), new C1334U5(onResult, this, 1));
                    return;
                }
            }
        }
        obj = null;
        fileLocationArgs = (FileLocationArgs) obj;
        if (fileLocationArgs != null) {
        }
        onResult.invoke(callParameterError$default(this, SET_FALLBACK, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetFallback$lambda$42(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(adaptyError));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleSetIntegrationId(java.lang.Object r4, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r5) {
        /*
            r3 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r3)
            r1 = 0
            boolean r2 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L20
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r4 = r1
        L17:
            if (r4 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.SetIntegrationIdArgs> r2 = com.adapty.internal.crossplatform.SetIntegrationIdArgs.class
            java.lang.Object r4 = r0.fromJson(r4, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r4 = r1
        L21:
            com.adapty.internal.crossplatform.SetIntegrationIdArgs r4 = (com.adapty.internal.crossplatform.SetIntegrationIdArgs) r4
            if (r4 != 0) goto L30
            java.lang.String r4 = "set_integration_identifiers"
            r0 = 2
            java.lang.String r4 = callParameterError$default(r3, r4, r1, r0, r1)
            r5.invoke(r4)
            return
        L30:
            com.adapty.models.AdaptyIntegrationIdentifier r0 = new com.adapty.models.AdaptyIntegrationIdentifier
            com.adapty.models.AdaptyIntegrationIdentifier$Key r1 = new com.adapty.models.AdaptyIntegrationIdentifier$Key
            java.lang.String r2 = r4.getKey()
            r1.<init>(r2)
            java.lang.String r4 = r4.getValue()
            r0.<init>(r1, r4)
            U5 r4 = new U5
            r1 = 11
            r4.<init>(r5, r3, r1)
            com.adapty.Adapty.setIntegrationIdentifier(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleSetIntegrationId(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetIntegrationId$lambda$31(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(adaptyError));
    }

    private final void handleSetLogLevel(Object argument, ResultCallback<String> onResult) {
        Object obj;
        SetLogLevelArgs setLogLevelArgs;
        AdaptyLogLevel value;
        String str;
        SerializationHelper serializationHelper = this.serializationHelper;
        try {
            str = argument instanceof String ? (String) argument : null;
        } catch (Throwable unused) {
        }
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                obj = serializationHelper.fromJson(str, SetLogLevelArgs.class);
                setLogLevelArgs = (SetLogLevelArgs) obj;
                if (setLogLevelArgs != null || (value = setLogLevelArgs.getValue()) == null) {
                    onResult.invoke(callParameterError$default(this, SET_LOG_LEVEL, null, 2, null));
                } else {
                    Adapty.setLogLevel(value);
                    onResult.invoke(success());
                    return;
                }
            }
        }
        obj = null;
        setLogLevelArgs = (SetLogLevelArgs) obj;
        if (setLogLevelArgs != null) {
        }
        onResult.invoke(callParameterError$default(this, SET_LOG_LEVEL, null, 2, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleShowDialog(java.lang.Object r6, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r7) {
        /*
            r5 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r5)
            r1 = 0
            boolean r2 = r6 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r6 = r1
        Ld:
            if (r6 == 0) goto L20
            int r2 = r6.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r6 = r1
        L17:
            if (r6 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.ui.ShowDialogArgs> r2 = com.adapty.internal.crossplatform.p005ui.ShowDialogArgs.class
            java.lang.Object r6 = r0.fromJson(r6, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r6 = r1
        L21:
            com.adapty.internal.crossplatform.ui.ShowDialogArgs r6 = (com.adapty.internal.crossplatform.p005ui.ShowDialogArgs) r6
            if (r6 != 0) goto L30
            java.lang.String r6 = "adapty_ui_show_dialog"
            r0 = 2
            java.lang.String r6 = callParameterError$default(r5, r6, r1, r0, r1)
            r7.invoke(r6)
            return
        L30:
            com.adapty.internal.crossplatform.ui.CrossplatformUiHelper r0 = r5.uiHelper
            java.lang.String r1 = r6.getId()
            com.adapty.internal.crossplatform.ui.AdaptyUiDialogConfig r6 = r6.getConfiguration()
            U5 r2 = new U5
            r3 = 20
            r2.<init>(r7, r5, r3)
            W5 r3 = new W5
            r4 = 12
            r3.<init>(r7, r5, r4)
            r0.handleShowDialog(r1, r6, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleShowDialog(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleShowDialog$lambda$78(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, String str) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(str, "action");
        resultCallback.invoke(adaptyCallHandler.success(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleShowDialog$lambda$79(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyUiBridgeError adaptyUiBridgeError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        AbstractC10379bz0.m10865q(adaptyUiBridgeError, "error");
        resultCallback.invoke(adaptyCallHandler.uiBridgeError(adaptyUiBridgeError));
    }

    private final void handleUiEvents() {
        this.uiHelper.setUiEventsObserver(new AdaptyCallHandler$handleUiEvents$1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleUpdateAttribution(java.lang.Object r4, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r5) {
        /*
            r3 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r3)
            r1 = 0
            boolean r2 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L20
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r4 = r1
        L17:
            if (r4 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.UpdateAttributionArgs> r2 = com.adapty.internal.crossplatform.UpdateAttributionArgs.class
            java.lang.Object r4 = r0.fromJson(r4, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r4 = r1
        L21:
            com.adapty.internal.crossplatform.UpdateAttributionArgs r4 = (com.adapty.internal.crossplatform.UpdateAttributionArgs) r4
            if (r4 != 0) goto L30
            java.lang.String r4 = "update_attribution_data"
            r0 = 2
            java.lang.String r4 = callParameterError$default(r3, r4, r1, r0, r1)
            r5.invoke(r4)
            return
        L30:
            java.util.Map r0 = r4.getAttribution()
            com.adapty.models.AdaptyAttributionSource r1 = new com.adapty.models.AdaptyAttributionSource
            java.lang.String r4 = r4.getSource()
            r1.<init>(r4)
            U5 r4 = new U5
            r2 = 2
            r4.<init>(r5, r3, r2)
            com.adapty.Adapty.updateAttribution(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleUpdateAttribution(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleUpdateAttribution$lambda$33(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(adaptyError));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handleUpdateProfile(java.lang.Object r4, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r5) {
        /*
            r3 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r3)
            r1 = 0
            boolean r2 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L20
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r4 = r1
        L17:
            if (r4 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.UpdateProfileArgs> r2 = com.adapty.internal.crossplatform.UpdateProfileArgs.class
            java.lang.Object r4 = r0.fromJson(r4, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r4 = r1
        L21:
            com.adapty.internal.crossplatform.UpdateProfileArgs r4 = (com.adapty.internal.crossplatform.UpdateProfileArgs) r4
            if (r4 == 0) goto L3f
            com.adapty.models.AdaptyProfileParameters r0 = r4.getParams()
            if (r0 == 0) goto L2c
            goto L2d
        L2c:
            r4 = r1
        L2d:
            if (r4 != 0) goto L30
            goto L3f
        L30:
            com.adapty.models.AdaptyProfileParameters r4 = r4.getParams()
            U5 r0 = new U5
            r1 = 16
            r0.<init>(r5, r3, r1)
            com.adapty.Adapty.updateProfile(r4, r0)
            return
        L3f:
            java.lang.String r4 = "update_profile"
            r0 = 2
            java.lang.String r4 = callParameterError$default(r3, r4, r1, r0, r1)
            r5.invoke(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.handleUpdateProfile(java.lang.Object, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleUpdateProfile$lambda$36(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(resultCallback, "$onResult");
        AbstractC10379bz0.m10865q(adaptyCallHandler, "this$0");
        resultCallback.invoke(adaptyCallHandler.emptyResultOrError(adaptyError));
    }

    private final String methodNotFoundError(String methodName) {
        String errorJson$default = toErrorJson$default(this, AdaptyErrorCode.DECODING_FAILED, AbstractC8323vk.m35203n("Method ", methodName, " not found"), (String) null, 4, (Object) null);
        AbstractC10379bz0.m10864p(errorJson$default, "toErrorJson(AdaptyErrorC…d $methodName not found\")");
        return errorJson$default;
    }

    public static /* synthetic */ String methodNotFoundError$default(AdaptyCallHandler adaptyCallHandler, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return adaptyCallHandler.methodNotFoundError(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.adapty.internal.crossplatform.ObserverModeRequestArgs parseObserverModeArgs(java.lang.Object r4, java.lang.String r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            r3 = this;
            com.adapty.internal.crossplatform.SerializationHelper r0 = access$getSerializationHelper$p(r3)
            r1 = 0
            boolean r2 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto Lc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L20
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L20
            int r2 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r2 <= 0) goto L16
            goto L17
        L16:
            r4 = r1
        L17:
            if (r4 == 0) goto L20
            java.lang.Class<com.adapty.internal.crossplatform.ObserverModeRequestArgs> r2 = com.adapty.internal.crossplatform.ObserverModeRequestArgs.class
            java.lang.Object r4 = r0.fromJson(r4, r2)     // Catch: java.lang.Throwable -> L20
            goto L21
        L20:
            r4 = r1
        L21:
            com.adapty.internal.crossplatform.ObserverModeRequestArgs r4 = (com.adapty.internal.crossplatform.ObserverModeRequestArgs) r4
            if (r4 == 0) goto L35
            java.lang.String r0 = r4.getEventId()
            int r0 = r0.length()
            if (r0 <= 0) goto L30
            goto L31
        L30:
            r4 = r1
        L31:
            if (r4 == 0) goto L35
            r1 = r4
            goto L3d
        L35:
            r4 = 2
            java.lang.String r4 = callParameterError$default(r3, r5, r1, r4, r1)
            r6.invoke(r4)
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.parseObserverModeArgs(java.lang.Object, java.lang.String, com.adapty.internal.crossplatform.ResultCallback):com.adapty.internal.crossplatform.ObserverModeRequestArgs");
    }

    private final String success() {
        return successJson();
    }

    private final String successJson() {
        return SUCCESSFUL_EMPTY_RESPONSE;
    }

    private final String toErrorJson(AdaptyError error) {
        return this.serializationHelper.toJson(AbstractC11112gW0.m29787f0(new Pair("error", error)));
    }

    public static /* synthetic */ String toErrorJson$default(AdaptyCallHandler adaptyCallHandler, AdaptyErrorCode adaptyErrorCode, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return adaptyCallHandler.toErrorJson(adaptyErrorCode, str, str2);
    }

    private final String toSuccessJson(Object src) {
        return this.serializationHelper.toJson(AbstractC11112gW0.m29787f0(new Pair("success", src)));
    }

    private final String uiBridgeError(AdaptyUiBridgeError bridgeError) {
        String errorJson$default = toErrorJson$default(this, bridgeError.getRawCode(), bridgeError.getMessage(), (String) null, 4, (Object) null);
        AbstractC10379bz0.m10864p(errorJson$default, "toErrorJson(bridgeError.…ode, bridgeError.message)");
        return errorJson$default;
    }

    private final String unsupportedMethodError(String message) {
        String errorJson$default = toErrorJson$default(this, AdaptyErrorCode.WRONG_PARAMETER, message, (String) null, 4, (Object) null);
        AbstractC10379bz0.m10864p(errorJson$default, "toErrorJson(AdaptyErrorC…WRONG_PARAMETER, message)");
        return errorJson$default;
    }

    public final ActivityProvider getActivity() {
        return this.activity;
    }

    public final Map<String, EventCallback<String>> getOnNewEvent() {
        return this.onNewEvent;
    }

    public final void handleOpenUrl(String url, AdaptyWebPresentation presentation) {
        AbstractC10379bz0.m10865q(url, "url");
        AbstractC10379bz0.m10865q(presentation, "presentation");
        Activity invoke = this.activity.invoke();
        if (invoke != null) {
            this.urlHandler.openUrl(invoke, url, presentation);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMethodCall(java.lang.Object r4, java.lang.String r5, com.adapty.internal.crossplatform.ResultCallback<java.lang.String> r6) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCallHandler.onMethodCall(java.lang.Object, java.lang.String, com.adapty.internal.crossplatform.ResultCallback):void");
    }

    public final <T> T parseJsonArgument$crossplatform_release(Object argument) {
        SerializationHelper unused = this.serializationHelper;
        try {
            String str = argument instanceof String ? (String) argument : null;
            if (str != null) {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    AbstractC10379bz0.m10849c0();
                    throw null;
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    public final void setActivity(ActivityProvider activityProvider) {
        AbstractC10379bz0.m10865q(activityProvider, "value");
        this.activity = activityProvider;
        this.uiHelper.setActivity(activityProvider);
    }

    private final String success(Object value) {
        String successJson = toSuccessJson(value);
        AbstractC10379bz0.m10864p(successJson, "toSuccessJson(value)");
        return successJson;
    }

    public static /* synthetic */ String toErrorJson$default(AdaptyCallHandler adaptyCallHandler, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return adaptyCallHandler.toErrorJson(i, str, str2);
    }

    private final String toErrorJson(AdaptyErrorCode code, String message, String detail) {
        SerializationHelper serializationHelper = this.serializationHelper;
        LinkedHashMap m29439l0 = AbstractC10949fW0.m29439l0(new Pair(AdaptyErrorTypeAdapterFactory.ADAPTY_CODE, code), new Pair("message", message));
        if (detail != null) {
            m29439l0.put("detail", detail);
        }
        return serializationHelper.toJson(AbstractC11112gW0.m29787f0(new Pair("error", m29439l0)));
    }

    private final String toErrorJson(int code, String message, String detail) {
        SerializationHelper serializationHelper = this.serializationHelper;
        LinkedHashMap m29439l0 = AbstractC10949fW0.m29439l0(new Pair(AdaptyErrorTypeAdapterFactory.ADAPTY_CODE, Integer.valueOf(code)), new Pair("message", message));
        if (detail != null) {
            m29439l0.put("detail", detail);
        }
        return serializationHelper.toJson(AbstractC11112gW0.m29787f0(new Pair("error", m29439l0)));
    }
}
