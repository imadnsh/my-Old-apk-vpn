package com.facebook.react.fabric.mounting.mountitems;

import android.os.Trace;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.ironsource.C3597R5;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC13263th0;
import p000.AbstractC13498v50;
import p000.AbstractC1676ZI;
import p000.GD0;
import p000.InterfaceC13159t02;

@Metadata(m32049d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001e¨\u0006$"}, m32050d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;", "Lcom/facebook/react/fabric/mounting/mountitems/BatchMountItem;", "", "surfaceId", "", "intBuffer", "", "", "objBuffer", "commitNumber", "<init>", "(I[I[Ljava/lang/Object;I)V", "", "reason", "LTi2;", "beginMarkers", "(Ljava/lang/String;)V", "endMarkers", "()V", "Lcom/facebook/react/fabric/mounting/MountingManager;", "mountingManager", "execute", "(Lcom/facebook/react/fabric/mounting/MountingManager;)V", "getSurfaceId", "()I", "", "isBatchEmpty", "()Z", "toString", "()Ljava/lang/String;", "I", "[I", "[Ljava/lang/Object;", "intBufferLen", "objBufferLen", "Companion", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IntBufferBatchMountItem implements BatchMountItem {
    public static final int INSTRUCTION_CREATE = 2;
    public static final int INSTRUCTION_DELETE = 4;
    public static final int INSTRUCTION_FLAG_MULTIPLE = 1;
    public static final int INSTRUCTION_INSERT = 8;
    public static final int INSTRUCTION_REMOVE = 16;
    public static final int INSTRUCTION_UPDATE_EVENT_EMITTER = 256;
    public static final int INSTRUCTION_UPDATE_LAYOUT = 128;
    public static final int INSTRUCTION_UPDATE_OVERFLOW_INSET = 1024;
    public static final int INSTRUCTION_UPDATE_PADDING = 512;
    public static final int INSTRUCTION_UPDATE_PROPS = 32;
    public static final int INSTRUCTION_UPDATE_STATE = 64;
    private final int commitNumber;
    private final int[] intBuffer;
    private final int intBufferLen;
    private final Object[] objBuffer;
    private final int objBufferLen;
    private final int surfaceId;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "IntBufferBatchMountItem";

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\tH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m32050d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "INSTRUCTION_FLAG_MULTIPLE", "", "INSTRUCTION_CREATE", "INSTRUCTION_DELETE", "INSTRUCTION_INSERT", "INSTRUCTION_REMOVE", "INSTRUCTION_UPDATE_PROPS", "INSTRUCTION_UPDATE_STATE", "INSTRUCTION_UPDATE_LAYOUT", "INSTRUCTION_UPDATE_EVENT_EMITTER", "INSTRUCTION_UPDATE_PADDING", "INSTRUCTION_UPDATE_OVERFLOW_INSET", "nameForInstructionString", "type", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String nameForInstructionString(int type) {
            return type != 2 ? type != 4 ? type != 8 ? type != 16 ? type != 32 ? type != 64 ? type != 128 ? type != 256 ? type != 512 ? type != 1024 ? "UNKNOWN" : "UPDATE_OVERFLOW_INSET" : "UPDATE_PADDING" : "UPDATE_EVENT_EMITTER" : "UPDATE_LAYOUT" : "UPDATE_STATE" : "UPDATE_PROPS" : "REMOVE" : "INSERT" : "DELETE" : "CREATE";
        }

        public final String getTAG() {
            return IntBufferBatchMountItem.TAG;
        }

        private Companion() {
        }
    }

    public IntBufferBatchMountItem(int i, int[] iArr, Object[] objArr, int i2) {
        AbstractC10379bz0.m10865q(iArr, "intBuffer");
        AbstractC10379bz0.m10865q(objArr, "objBuffer");
        this.surfaceId = i;
        this.intBuffer = iArr;
        this.objBuffer = objArr;
        this.commitNumber = i2;
        this.intBufferLen = iArr.length;
        this.objBufferLen = objArr.length;
    }

    private final void beginMarkers(String reason) {
        AbstractC11621je0.m31682i("IntBufferBatchMountItem::" + reason);
        int i = this.commitNumber;
        if (i > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START, null, i);
        }
    }

    private final void endMarkers() {
        int i = this.commitNumber;
        if (i > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END, null, i);
        }
        Trace.endSection();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) {
        int i;
        ReadableMap readableMap;
        boolean z;
        int i2;
        int i3;
        int i4;
        AbstractC10379bz0.m10865q(mountingManager, "mountingManager");
        SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(this.surfaceId);
        if (surfaceManager == null) {
            AbstractC13498v50.m35064j(TAG, "Skipping batch of MountItems; no SurfaceMountingManager found for [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (surfaceManager.isStopped()) {
            AbstractC13498v50.m35064j(TAG, "Skipping batch of MountItems; was stopped [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (AbstractC1676ZI.m8940s()) {
            AbstractC13498v50.m35055a(Integer.valueOf(this.surfaceId), TAG, "Executing IntBufferBatchMountItem on surface [%d]");
        }
        beginMarkers("mountViews");
        int i5 = 0;
        int i6 = 0;
        while (i5 < this.intBufferLen) {
            int[] iArr = this.intBuffer;
            int i7 = i5 + 1;
            int i8 = iArr[i5];
            int i9 = i8 & (-2);
            if ((i8 & 1) != 0) {
                int i10 = iArr[i7];
                i7 = i5 + 2;
                i = i10;
            } else {
                i = 1;
            }
            String[] strArr = {"numInstructions", String.valueOf(i)};
            String str = "IntBufferBatchMountItem::mountInstructions::" + INSTANCE.nameForInstructionString(i9);
            AbstractC10379bz0.m10865q(str, "sectionName");
            StringBuilder sb = new StringBuilder();
            String str2 = strArr[0];
            String str3 = strArr[1];
            sb.append(str2);
            sb.append(C3597R5.f29677U);
            sb.append(str3);
            String sb2 = sb.toString();
            AbstractC10379bz0.m10864p(sb2, "toString(...)");
            AbstractC13263th0.m34717h(str + C5626m.f40461ad + sb2);
            int i11 = i6;
            for (int i12 = 0; i12 < i; i12++) {
                if (i9 == 2) {
                    int i13 = i11 + 1;
                    String str4 = (String) this.objBuffer[i11];
                    if (str4 == null) {
                        str4 = "";
                    }
                    String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str4);
                    int[] iArr2 = this.intBuffer;
                    int i14 = iArr2[i7];
                    Object[] objArr = this.objBuffer;
                    ReadableMap readableMap2 = (ReadableMap) objArr[i13];
                    int i15 = i11 + 3;
                    InterfaceC13159t02 interfaceC13159t02 = (InterfaceC13159t02) objArr[i11 + 2];
                    i11 += 4;
                    EventEmitterWrapper eventEmitterWrapper = (EventEmitterWrapper) objArr[i15];
                    int i16 = i7 + 2;
                    if (iArr2[i7 + 1] == 1) {
                        readableMap = readableMap2;
                        z = true;
                    } else {
                        readableMap = readableMap2;
                        z = false;
                    }
                    surfaceManager.createView(fabricComponentName, i14, readableMap, interfaceC13159t02, eventEmitterWrapper, z);
                    i7 = i16;
                } else if (i9 == 4) {
                    surfaceManager.deleteView(this.intBuffer[i7]);
                    i7++;
                } else if (i9 == 8) {
                    int[] iArr3 = this.intBuffer;
                    int i17 = iArr3[i7];
                    int i18 = i7 + 2;
                    int i19 = iArr3[i7 + 1];
                    i7 += 3;
                    surfaceManager.addViewAt(i19, i17, iArr3[i18]);
                } else if (i9 != 16) {
                    if (i9 == 32) {
                        i2 = i7 + 1;
                        i3 = i11 + 1;
                        surfaceManager.updateProps(this.intBuffer[i7], (ReadableMap) this.objBuffer[i11]);
                    } else if (i9 == 64) {
                        i2 = i7 + 1;
                        i3 = i11 + 1;
                        surfaceManager.updateState(this.intBuffer[i7], (InterfaceC13159t02) this.objBuffer[i11]);
                    } else if (i9 == 128) {
                        int[] iArr4 = this.intBuffer;
                        surfaceManager.updateLayout(iArr4[i7], iArr4[i7 + 1], iArr4[i7 + 2], iArr4[i7 + 3], iArr4[i7 + 4], iArr4[i7 + 5], iArr4[i7 + 6], iArr4[i7 + 7]);
                        i7 += 8;
                    } else if (i9 != 256) {
                        if (i9 == 512) {
                            int[] iArr5 = this.intBuffer;
                            i4 = i7 + 5;
                            surfaceManager.updatePadding(iArr5[i7], iArr5[i7 + 1], iArr5[i7 + 2], iArr5[i7 + 3], iArr5[i7 + 4]);
                        } else {
                            if (i9 != 1024) {
                                throw new IllegalArgumentException(GD0.m2524f(i9, "Invalid type argument to IntBufferBatchMountItem: ", i7, " at index: "));
                            }
                            int[] iArr6 = this.intBuffer;
                            i4 = i7 + 5;
                            surfaceManager.updateOverflowInset(iArr6[i7], iArr6[i7 + 1], iArr6[i7 + 2], iArr6[i7 + 3], iArr6[i7 + 4]);
                        }
                        i7 = i4;
                    } else {
                        int i20 = i11 + 1;
                        EventEmitterWrapper eventEmitterWrapper2 = (EventEmitterWrapper) this.objBuffer[i11];
                        if (eventEmitterWrapper2 != null) {
                            surfaceManager.updateEventEmitter(this.intBuffer[i7], eventEmitterWrapper2);
                            i11 = i20;
                            i7++;
                        } else {
                            i11 = i20;
                        }
                    }
                    i7 = i2;
                    i11 = i3;
                } else {
                    int[] iArr7 = this.intBuffer;
                    int i21 = iArr7[i7];
                    int i22 = i7 + 2;
                    int i23 = iArr7[i7 + 1];
                    i7 += 3;
                    surfaceManager.removeViewAt(i21, i23, iArr7[i22]);
                }
            }
            Trace.endSection();
            i5 = i7;
            i6 = i11;
        }
        endMarkers();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.surfaceId;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.BatchMountItem
    public boolean isBatchEmpty() {
        return this.intBufferLen == 0;
    }

    public String toString() {
        int i;
        int i2;
        int i3;
        int i4;
        try {
            StringBuilder sb = new StringBuilder();
            int i5 = 1;
            sb.append(String.format(Locale.ROOT, "IntBufferBatchMountItem [surface:%d]:\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.surfaceId)}, 1)));
            int i6 = 0;
            int i7 = 0;
            while (i6 < this.intBufferLen) {
                int[] iArr = this.intBuffer;
                int i8 = i6 + 1;
                int i9 = iArr[i6];
                int i10 = i9 & (-2);
                if ((i9 & i5) != 0) {
                    int i11 = i6 + 2;
                    i = iArr[i8];
                    i8 = i11;
                } else {
                    i = i5;
                }
                i6 = i8;
                int i12 = 0;
                while (i12 < i) {
                    if (i10 == 2) {
                        i2 = i5;
                        String str = (String) this.objBuffer[i7];
                        if (str == null) {
                            str = "";
                        }
                        String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str);
                        i7 += 4;
                        Locale locale = Locale.ROOT;
                        int i13 = i6 + 1;
                        Integer valueOf = Integer.valueOf(this.intBuffer[i6]);
                        i6 += 2;
                        sb.append(String.format(locale, "CREATE [%d] - layoutable:%d - %s\n", Arrays.copyOf(new Object[]{valueOf, Integer.valueOf(this.intBuffer[i13]), fabricComponentName}, 3)));
                    } else if (i10 != 4) {
                        if (i10 == 8) {
                            Locale locale2 = Locale.ROOT;
                            Integer valueOf2 = Integer.valueOf(this.intBuffer[i6]);
                            int i14 = i6 + 2;
                            Integer valueOf3 = Integer.valueOf(this.intBuffer[i6 + 1]);
                            i6 += 3;
                            sb.append(String.format(locale2, "INSERT [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{valueOf2, valueOf3, Integer.valueOf(this.intBuffer[i14])}, 3)));
                        } else if (i10 != 16) {
                            String str2 = "<hidden>";
                            if (i10 == 32) {
                                i3 = i7 + 1;
                                Object obj = this.objBuffer[i7];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (obj == null || (str2 = obj.toString()) == null)) {
                                    str2 = "<null>";
                                }
                                i4 = i6 + 1;
                                sb.append(String.format(Locale.ROOT, "UPDATE PROPS [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i6]), str2}, 2)));
                            } else if (i10 == 64) {
                                i3 = i7 + 1;
                                InterfaceC13159t02 interfaceC13159t02 = (InterfaceC13159t02) this.objBuffer[i7];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (interfaceC13159t02 == null || (str2 = interfaceC13159t02.toString()) == null)) {
                                    str2 = "<null>";
                                }
                                i4 = i6 + 1;
                                sb.append(String.format(Locale.ROOT, "UPDATE STATE [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i6]), str2}, 2)));
                            } else if (i10 == 128) {
                                Locale locale3 = Locale.ROOT;
                                Integer valueOf4 = Integer.valueOf(this.intBuffer[i6]);
                                Integer valueOf5 = Integer.valueOf(this.intBuffer[i6 + 1]);
                                Integer valueOf6 = Integer.valueOf(this.intBuffer[i6 + 2]);
                                Integer valueOf7 = Integer.valueOf(this.intBuffer[i6 + 3]);
                                Integer valueOf8 = Integer.valueOf(this.intBuffer[i6 + 4]);
                                Integer valueOf9 = Integer.valueOf(this.intBuffer[i6 + 5]);
                                int i15 = i6 + 7;
                                Integer valueOf10 = Integer.valueOf(this.intBuffer[i6 + 6]);
                                i6 += 8;
                                sb.append(String.format(locale3, "UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection:%d\n", Arrays.copyOf(new Object[]{valueOf4, valueOf5, valueOf6, valueOf7, valueOf8, valueOf9, valueOf10, Integer.valueOf(this.intBuffer[i15])}, 8)));
                            } else if (i10 == 256) {
                                i7++;
                                sb.append(String.format(Locale.ROOT, "UPDATE EVENTEMITTER [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i6])}, 1)));
                                i6++;
                            } else if (i10 == 512) {
                                Locale locale4 = Locale.ROOT;
                                Integer valueOf11 = Integer.valueOf(this.intBuffer[i6]);
                                Integer valueOf12 = Integer.valueOf(this.intBuffer[i6 + 1]);
                                Integer valueOf13 = Integer.valueOf(this.intBuffer[i6 + 2]);
                                int i16 = i6 + 4;
                                Integer valueOf14 = Integer.valueOf(this.intBuffer[i6 + 3]);
                                i6 += 5;
                                sb.append(String.format(locale4, "UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", Arrays.copyOf(new Object[]{valueOf11, valueOf12, valueOf13, valueOf14, Integer.valueOf(this.intBuffer[i16])}, 5)));
                            } else {
                                if (i10 != 1024) {
                                    AbstractC13498v50.m35062h(TAG, "String so far: " + ((Object) sb));
                                    throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i10 + " at index: " + i6);
                                }
                                Locale locale5 = Locale.ROOT;
                                Integer valueOf15 = Integer.valueOf(this.intBuffer[i6]);
                                Integer valueOf16 = Integer.valueOf(this.intBuffer[i6 + 1]);
                                Integer valueOf17 = Integer.valueOf(this.intBuffer[i6 + 2]);
                                int i17 = i6 + 4;
                                Integer valueOf18 = Integer.valueOf(this.intBuffer[i6 + 3]);
                                i6 += 5;
                                sb.append(String.format(locale5, "UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n", Arrays.copyOf(new Object[]{valueOf15, valueOf16, valueOf17, valueOf18, Integer.valueOf(this.intBuffer[i17])}, 5)));
                            }
                            i7 = i3;
                            i6 = i4;
                        } else {
                            Locale locale6 = Locale.ROOT;
                            Integer valueOf19 = Integer.valueOf(this.intBuffer[i6]);
                            int i18 = i6 + 2;
                            Integer valueOf20 = Integer.valueOf(this.intBuffer[i6 + 1]);
                            i6 += 3;
                            sb.append(String.format(locale6, "REMOVE [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{valueOf19, valueOf20, Integer.valueOf(this.intBuffer[i18])}, 3)));
                        }
                        i2 = 1;
                    } else {
                        i2 = 1;
                        sb.append(String.format(Locale.ROOT, "DELETE [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i6])}, 1)));
                        i6++;
                    }
                    i12++;
                    i5 = i2;
                }
            }
            String sb2 = sb.toString();
            AbstractC10379bz0.m10864p(sb2, "toString(...)");
            return sb2;
        } catch (Exception e) {
            AbstractC13498v50.m35063i(TAG, "Caught exception trying to print", e);
            StringBuilder sb3 = new StringBuilder();
            for (int i19 = 0; i19 < this.intBufferLen; i19++) {
                sb3.append(this.intBuffer[i19]);
                sb3.append(", ");
            }
            AbstractC13498v50.m35062h(TAG, sb3.toString());
            for (int i20 = 0; i20 < this.objBufferLen; i20++) {
                String str3 = TAG;
                Object obj2 = this.objBuffer[i20];
                AbstractC13498v50.m35062h(str3, obj2 != null ? String.valueOf(obj2) : "null");
            }
            return "";
        }
    }
}
