.class public final Lsr2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/chromium/support_lib_boundary/WebMessageListenerBoundaryInterface;
.implements Lcom/adjust/sdk/OnPurchaseVerificationFinishedListener;
.implements Lcom/adjust/sdk/InstallReferrerReadListener;
.implements LHZ0;
.implements LPc1;
.implements LC50;
.implements Lvd1;
.implements LEO;
.implements Lax;
.implements LVe0;
.implements LE4;
.implements LfZ0;
.implements Lexpo/modules/kotlin/jni/JNIFunctionBody;
.implements LNw2;
.implements LAS;
.implements LlI0;
.implements Ljn2;
.implements LW01;


# static fields
.field public static final c:Lsr2;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lsr2;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lsr2;-><init>(I)V

    sput-object v0, Lsr2;->c:Lsr2;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, Lsr2;->a:I

    sparse-switch p1, :sswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    .line 2
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, LST0;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, LST0;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lsr2;->b:Ljava/lang/Object;

    return-void

    .line 4
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lsr2;->b:Ljava/lang/Object;

    return-void

    .line 6
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/16 v0, 0xa

    invoke-direct {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, Lsr2;->b:Ljava/lang/Object;

    return-void

    .line 8
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    invoke-static {}, LcT0;->values()[LcT0;

    move-result-object p1

    array-length p1, p1

    new-array p1, p1, [Ljava/lang/Float;

    iput-object p1, p0, Lsr2;->b:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x8 -> :sswitch_3
        0x11 -> :sswitch_2
        0x13 -> :sswitch_1
        0x18 -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lsr2;->a:I

    iput-object p1, p0, Lsr2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static Q(III)Lsr2;
    .locals 2

    new-instance v0, Lsr2;

    const/4 v1, 0x0

    invoke-static {p0, p1, v1, p2}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZI)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    move-result-object p0

    const/4 p1, 0x2

    invoke-direct {v0, p0, p1}, Lsr2;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method

.method public static W(Lsr2;I)LRL0;
    .locals 10

    iget-object p0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast p0, LxM0;

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    :goto_0
    move-object v2, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    invoke-static {v1}, LeM;->c0(LOW1;)LOW1;

    move-result-object v3

    :try_start_0
    iget-object v0, p0, LxM0;->f:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoM0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iget-object v4, p0, LxM0;->p:LSL0;

    iget-wide v6, v0, LoM0;->j:J

    iget-boolean v8, p0, LxM0;->d:Z

    new-instance v9, LSB0;

    invoke-direct {v9, p1, v0}, LSB0;-><init>(ILoM0;)V

    move v5, p1

    invoke-virtual/range {v4 .. v9}, LSL0;->a(IJZLkotlin/jvm/functions/Function1;)LRL0;

    move-result-object p0

    return-object p0

    :catchall_0
    move-exception v0

    move-object p0, v0

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p0
.end method


# virtual methods
.method public A(I)I
    .locals 2

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LUL;

    iget v1, v0, LUL;->a:I

    add-int/lit8 v1, v1, -0x1

    if-gt p1, v1, :cond_0

    return p1

    :cond_0
    iget v1, v0, LUL;->b:I

    add-int/lit8 v1, v1, -0x1

    if-gt p1, v1, :cond_1

    add-int/lit8 p1, p1, -0x1

    return p1

    :cond_1
    iget v0, v0, LUL;->c:I

    add-int/lit8 v1, v0, 0x1

    if-gt p1, v1, :cond_2

    add-int/lit8 p1, p1, -0x2

    return p1

    :cond_2
    return v0
.end method

.method public B(Lo41;Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LgD1;

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object p1

    const-string v1, "version"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    instance-of p1, p2, [I

    if-eqz p1, :cond_2

    check-cast p2, [I

    iput-object p2, v0, LgD1;->a:[I

    return-void

    :cond_0
    const-string v1, "multifileClassName"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    instance-of p1, p2, Ljava/lang/String;

    if-eqz p1, :cond_1

    check-cast p2, Ljava/lang/String;

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    iput-object p2, v0, LgD1;->b:Ljava/lang/String;

    :cond_2
    return-void
.end method

.method public C(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LOs;

    iget-object p1, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast p1, LX81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public D()LVe0;
    .locals 0

    return-object p0
.end method

.method public E(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LOs;

    iget-object p1, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast p1, LX81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public F(LtI0;)LVe0;
    .locals 1

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public G(LTs;)LV01;
    .locals 4

    new-instance v0, Lzi;

    iget-object v1, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v1, Landroid/content/res/Resources;

    const-class v2, Landroid/net/Uri;

    const-class v3, Landroid/content/res/AssetFileDescriptor;

    invoke-virtual {p1, v2, v3}, LTs;->Q(Ljava/lang/Class;Ljava/lang/Class;)LV01;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lzi;-><init>(Landroid/content/res/Resources;LV01;)V

    return-object v0
.end method

.method public H()I
    .locals 2

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/l;

    iget v1, v0, Landroidx/recyclerview/widget/l;->o:I

    invoke-virtual {v0}, Landroidx/recyclerview/widget/l;->D()I

    move-result v0

    sub-int/2addr v1, v0

    return v1
.end method

.method public I()S
    .locals 2

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/InputStream;

    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    int-to-short v0, v0

    return v0

    :cond_0
    new-instance v0, Lcom/bumptech/glide/load/resource/bitmap/DefaultImageHeaderParser$Reader$EndOfFileException;

    invoke-direct {v0}, Lcom/bumptech/glide/load/resource/bitmap/DefaultImageHeaderParser$Reader$EndOfFileException;-><init>()V

    throw v0
.end method

.method public J(Lkx;)LZw;
    .locals 3

    const-string v0, "classId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LXj1;

    iget-object v1, p1, Lkx;->a:LRc0;

    invoke-static {v0, v1}, LCg2;->g0(LXj1;LRc0;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUj1;

    instance-of v2, v1, Lzr;

    if-eqz v2, :cond_0

    check-cast v1, Lzr;

    iget-object v1, v1, Lzr;->j:LTs;

    invoke-virtual {v1, p1}, LTs;->J(Lkx;)LZw;

    move-result-object v1

    if-eqz v1, :cond_0

    return-object v1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public K(Lo41;)LVe0;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public L(I)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/l;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/l;->u(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public M(Landroid/view/View;)I
    .locals 2

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, LAE1;

    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, LAE1;

    iget-object p1, p1, LAE1;->b:Landroid/graphics/Rect;

    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    add-int/2addr v1, p1

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v1, p1

    return v1
.end method

.method public N(I)I
    .locals 2

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LUL;

    iget v1, v0, LUL;->a:I

    if-ge p1, v1, :cond_0

    return p1

    :cond_0
    iget v1, v0, LUL;->b:I

    if-ge p1, v1, :cond_1

    add-int/lit8 p1, p1, 0x1

    return p1

    :cond_1
    iget v0, v0, LUL;->c:I

    if-gt p1, v0, :cond_2

    add-int/lit8 p1, p1, 0x2

    return p1

    :cond_2
    add-int/lit8 v0, v0, 0x2

    return v0
.end method

.method public O()LVe0;
    .locals 0

    return-object p0
.end method

.method public P()Landroid/content/SharedPreferences;
    .locals 3

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/SharedPreferences;

    if-nez v0, :cond_0

    sget-object v0, La61;->h:Landroid/content/Context;

    const-string v1, "io.invertase.firebase"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/SharedPreferences;

    return-object v0
.end method

.method public R(Landroid/graphics/Bitmap;)V
    .locals 0

    return-void
.end method

.method public S(Lp50;Lzq0;)Landroidx/media3/common/Metadata;
    .locals 8

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/ParsableByteArray;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move v3, v1

    :goto_0
    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    const/16 v5, 0xa

    invoke-interface {p1, v1, v4, v5}, Lp50;->d(I[BI)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt24()I

    move-result v4

    const v6, 0x494433

    if-eq v4, v6, :cond_0

    goto :goto_2

    :cond_0
    const/4 v4, 0x3

    invoke-virtual {v0, v4}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readSynchSafeInt()I

    move-result v4

    add-int/lit8 v6, v4, 0xa

    if-nez v2, :cond_1

    new-array v2, v6, [B

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v7

    invoke-static {v7, v1, v2, v1, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-interface {p1, v5, v2, v4}, Lp50;->d(I[BI)V

    new-instance v4, LBq0;

    invoke-direct {v4, p2}, LBq0;-><init>(Lzq0;)V

    invoke-virtual {v4, v6, v2}, LBq0;->c(I[B)Landroidx/media3/common/Metadata;

    move-result-object v2

    goto :goto_1

    :cond_1
    invoke-interface {p1, v4}, Lp50;->f(I)V

    :goto_1
    add-int/2addr v3, v6

    goto :goto_0

    :catch_0
    :goto_2
    invoke-interface {p1}, Lp50;->b()V

    invoke-interface {p1, v3}, Lp50;->f(I)V

    return-object v2
.end method

.method public T(LHw0;Landroidx/compose/ui/platform/AndroidComposeView;)LiV1;
    .locals 38

    move-object/from16 v0, p1

    move-object/from16 v1, p0

    iget-object v2, v1, Lsr2;->b:Ljava/lang/Object;

    check-cast v2, LST0;

    new-instance v3, LST0;

    iget-object v4, v0, LHw0;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v3, v5}, LST0;-><init>(I)V

    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v5, :cond_2

    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LWp1;

    iget-wide v9, v8, LWp1;->a:J

    invoke-virtual {v2, v9, v10}, LST0;->b(J)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LVp1;

    if-nez v11, :cond_0

    iget-wide v11, v8, LWp1;->b:J

    iget-wide v13, v8, LWp1;->d:J

    move/from16 v16, v7

    move-wide/from16 v26, v11

    move-wide/from16 v28, v13

    const/16 v30, 0x0

    move-object/from16 v11, p2

    goto :goto_1

    :cond_0
    iget-wide v12, v11, LVp1;->a:J

    iget-boolean v14, v11, LVp1;->c:Z

    move/from16 v16, v7

    iget-wide v6, v11, LVp1;->b:J

    move-object/from16 v11, p2

    invoke-virtual {v11, v6, v7}, Landroidx/compose/ui/platform/AndroidComposeView;->E(J)J

    move-result-wide v6

    move-wide/from16 v28, v6

    move-wide/from16 v26, v12

    move/from16 v30, v14

    :goto_1
    iget-wide v6, v8, LWp1;->a:J

    new-instance v17, LUp1;

    iget-wide v12, v8, LWp1;->b:J

    move-object v14, v4

    move/from16 v37, v5

    iget-wide v4, v8, LWp1;->d:J

    iget-boolean v15, v8, LWp1;->e:Z

    iget v1, v8, LWp1;->f:F

    move/from16 v25, v1

    iget v1, v8, LWp1;->g:I

    move/from16 v31, v1

    iget-object v1, v8, LWp1;->i:Ljava/util/ArrayList;

    move-wide/from16 v22, v4

    iget-wide v4, v8, LWp1;->j:J

    move-wide/from16 v33, v4

    iget-wide v4, v8, LWp1;->k:J

    move-object/from16 v32, v1

    move-wide/from16 v35, v4

    move-wide/from16 v18, v6

    move-wide/from16 v20, v12

    move/from16 v24, v15

    invoke-direct/range {v17 .. v36}, LUp1;-><init>(JJJZFJJZILjava/util/ArrayList;JJ)V

    move-object/from16 v1, v17

    move-wide/from16 v4, v18

    invoke-virtual {v3, v4, v5, v1}, LST0;->e(JLjava/lang/Object;)V

    iget-boolean v1, v8, LWp1;->e:Z

    if-eqz v1, :cond_1

    new-instance v17, LVp1;

    iget-wide v4, v8, LWp1;->b:J

    iget-wide v6, v8, LWp1;->c:J

    move/from16 v22, v1

    move-wide/from16 v18, v4

    move-wide/from16 v20, v6

    invoke-direct/range {v17 .. v22}, LVp1;-><init>(JJZ)V

    move-object/from16 v1, v17

    invoke-virtual {v2, v9, v10, v1}, LST0;->e(JLjava/lang/Object;)V

    goto :goto_2

    :cond_1
    invoke-virtual {v2, v9, v10}, LST0;->f(J)V

    :goto_2
    add-int/lit8 v7, v16, 0x1

    move-object/from16 v1, p0

    move-object v4, v14

    move/from16 v5, v37

    goto/16 :goto_0

    :cond_2
    new-instance v1, LiV1;

    invoke-direct {v1, v3, v0}, LiV1;-><init>(LST0;LHw0;)V

    return-object v1
.end method

.method public U(Ljava/lang/String;LkC0;)LOB0;
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOB0;

    return-object p1
.end method

.method public V(ILandroid/content/Context;)Landroid/graphics/RectF;
    .locals 17

    move/from16 v0, p1

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    iget-object v3, v1, Lsr2;->b:Ljava/lang/Object;

    check-cast v3, [Ljava/lang/Float;

    const-string v4, "context"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v5, 0xa

    const/4 v6, 0x5

    const/4 v7, 0x3

    const/16 v8, 0x9

    const/4 v9, 0x2

    const/4 v10, 0x6

    const/4 v11, 0x1

    const/16 v12, 0x8

    const/16 v13, 0xb

    const/4 v14, 0x7

    const/4 v15, 0x0

    const/16 v16, 0x4

    const/4 v4, 0x0

    if-eqz v0, :cond_26

    if-ne v0, v11, :cond_25

    const-string v0, "com.facebook.react.modules.i18nmanager.I18nUtil"

    invoke-virtual {v2, v0, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v2, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles"

    invoke-interface {v0, v2, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_12

    new-instance v0, Landroid/graphics/RectF;

    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v10

    if-eqz v2, :cond_0

    :goto_0
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_1

    :cond_0
    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v9

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v14

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v4

    if-eqz v2, :cond_3

    goto :goto_0

    :cond_3
    move v2, v15

    :goto_1
    sget-object v9, LcT0;->a:LwN;

    aget-object v8, v3, v8

    if-eqz v8, :cond_4

    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    move-result v7

    goto :goto_3

    :cond_4
    sget-object v8, LcT0;->a:LwN;

    aget-object v7, v3, v7

    if-eqz v7, :cond_5

    :goto_2
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v7

    goto :goto_3

    :cond_5
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v13

    if-eqz v7, :cond_6

    goto :goto_2

    :cond_6
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v12

    if-eqz v7, :cond_7

    goto :goto_2

    :cond_7
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v4

    if-eqz v7, :cond_8

    goto :goto_2

    :cond_8
    move v7, v15

    :goto_3
    sget-object v8, LcT0;->a:LwN;

    aget-object v6, v3, v6

    if-eqz v6, :cond_9

    :goto_4
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    move-result v6

    goto :goto_5

    :cond_9
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v11

    if-eqz v6, :cond_a

    goto :goto_4

    :cond_a
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v14

    if-eqz v6, :cond_b

    goto :goto_4

    :cond_b
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v4

    if-eqz v6, :cond_c

    goto :goto_4

    :cond_c
    move v6, v15

    :goto_5
    sget-object v8, LcT0;->a:LwN;

    aget-object v5, v3, v5

    if-eqz v5, :cond_d

    :goto_6
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v15

    goto :goto_7

    :cond_d
    sget-object v5, LcT0;->a:LwN;

    aget-object v5, v3, v16

    if-eqz v5, :cond_e

    goto :goto_6

    :cond_e
    sget-object v5, LcT0;->a:LwN;

    aget-object v5, v3, v13

    if-eqz v5, :cond_f

    goto :goto_6

    :cond_f
    sget-object v5, LcT0;->a:LwN;

    aget-object v5, v3, v12

    if-eqz v5, :cond_10

    goto :goto_6

    :cond_10
    sget-object v5, LcT0;->a:LwN;

    aget-object v3, v3, v4

    if-eqz v3, :cond_11

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v15

    :cond_11
    :goto_7
    invoke-direct {v0, v2, v7, v6, v15}, Landroid/graphics/RectF;-><init>(FFFF)V

    return-object v0

    :cond_12
    new-instance v0, Landroid/graphics/RectF;

    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v10

    if-eqz v2, :cond_13

    :goto_8
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_9

    :cond_13
    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v11

    if-eqz v2, :cond_14

    goto :goto_8

    :cond_14
    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v14

    if-eqz v2, :cond_15

    goto :goto_8

    :cond_15
    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v4

    if-eqz v2, :cond_16

    goto :goto_8

    :cond_16
    move v2, v15

    :goto_9
    sget-object v10, LcT0;->a:LwN;

    aget-object v8, v3, v8

    if-eqz v8, :cond_17

    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    move-result v7

    goto :goto_b

    :cond_17
    sget-object v8, LcT0;->a:LwN;

    aget-object v7, v3, v7

    if-eqz v7, :cond_18

    :goto_a
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v7

    goto :goto_b

    :cond_18
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v13

    if-eqz v7, :cond_19

    goto :goto_a

    :cond_19
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v12

    if-eqz v7, :cond_1a

    goto :goto_a

    :cond_1a
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v4

    if-eqz v7, :cond_1b

    goto :goto_a

    :cond_1b
    move v7, v15

    :goto_b
    sget-object v8, LcT0;->a:LwN;

    aget-object v6, v3, v6

    if-eqz v6, :cond_1c

    :goto_c
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    move-result v6

    goto :goto_d

    :cond_1c
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v9

    if-eqz v6, :cond_1d

    goto :goto_c

    :cond_1d
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v14

    if-eqz v6, :cond_1e

    goto :goto_c

    :cond_1e
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v4

    if-eqz v6, :cond_1f

    goto :goto_c

    :cond_1f
    move v6, v15

    :goto_d
    sget-object v8, LcT0;->a:LwN;

    aget-object v5, v3, v5

    if-eqz v5, :cond_20

    :goto_e
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v15

    goto :goto_f

    :cond_20
    sget-object v5, LcT0;->a:LwN;

    aget-object v5, v3, v16

    if-eqz v5, :cond_21

    goto :goto_e

    :cond_21
    sget-object v5, LcT0;->a:LwN;

    aget-object v5, v3, v13

    if-eqz v5, :cond_22

    goto :goto_e

    :cond_22
    sget-object v5, LcT0;->a:LwN;

    aget-object v5, v3, v12

    if-eqz v5, :cond_23

    goto :goto_e

    :cond_23
    sget-object v5, LcT0;->a:LwN;

    aget-object v3, v3, v4

    if-eqz v3, :cond_24

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v15

    :cond_24
    :goto_f
    invoke-direct {v0, v2, v7, v6, v15}, Landroid/graphics/RectF;-><init>(FFFF)V

    return-object v0

    :cond_25
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "Expected resolved layout direction"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_26
    new-instance v0, Landroid/graphics/RectF;

    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v6

    if-eqz v2, :cond_27

    :goto_10
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    goto :goto_11

    :cond_27
    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v11

    if-eqz v2, :cond_28

    goto :goto_10

    :cond_28
    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v14

    if-eqz v2, :cond_29

    goto :goto_10

    :cond_29
    sget-object v2, LcT0;->a:LwN;

    aget-object v2, v3, v4

    if-eqz v2, :cond_2a

    goto :goto_10

    :cond_2a
    move v2, v15

    :goto_11
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v8

    if-eqz v6, :cond_2b

    :goto_12
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    move-result v6

    goto :goto_13

    :cond_2b
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v7

    if-eqz v6, :cond_2c

    goto :goto_12

    :cond_2c
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v13

    if-eqz v6, :cond_2d

    goto :goto_12

    :cond_2d
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v12

    if-eqz v6, :cond_2e

    goto :goto_12

    :cond_2e
    sget-object v6, LcT0;->a:LwN;

    aget-object v6, v3, v4

    if-eqz v6, :cond_2f

    goto :goto_12

    :cond_2f
    move v6, v15

    :goto_13
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v10

    if-eqz v7, :cond_30

    :goto_14
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v7

    goto :goto_15

    :cond_30
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v9

    if-eqz v7, :cond_31

    goto :goto_14

    :cond_31
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v14

    if-eqz v7, :cond_32

    goto :goto_14

    :cond_32
    sget-object v7, LcT0;->a:LwN;

    aget-object v7, v3, v4

    if-eqz v7, :cond_33

    goto :goto_14

    :cond_33
    move v7, v15

    :goto_15
    sget-object v8, LcT0;->a:LwN;

    aget-object v5, v3, v5

    if-eqz v5, :cond_34

    :goto_16
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v15

    goto :goto_17

    :cond_34
    sget-object v5, LcT0;->a:LwN;

    aget-object v5, v3, v16

    if-eqz v5, :cond_35

    goto :goto_16

    :cond_35
    sget-object v5, LcT0;->a:LwN;

    aget-object v5, v3, v13

    if-eqz v5, :cond_36

    goto :goto_16

    :cond_36
    sget-object v5, LcT0;->a:LwN;

    aget-object v5, v3, v12

    if-eqz v5, :cond_37

    goto :goto_16

    :cond_37
    sget-object v5, LcT0;->a:LwN;

    aget-object v3, v3, v4

    if-eqz v3, :cond_38

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v15

    :cond_38
    :goto_17
    invoke-direct {v0, v2, v6, v7, v15}, Landroid/graphics/RectF;-><init>(FFFF)V

    return-object v0
.end method

.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public a(Ljava/lang/String;)V
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "@ PassiveMeasurementsService::startPassiveLocationUpdates():onFailed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void
.end method

.method public b(Ljava/util/List;)LVe0;
    .locals 0

    return-object p0
.end method

.method public build()LWe0;
    .locals 1

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LH10;

    return-object v0
.end method

.method public c(LpZ0;Z)V
    .locals 9

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Lof;

    invoke-virtual {p1}, LpZ0;->k()LpZ0;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v1, p1, :cond_0

    move v4, v3

    goto :goto_0

    :cond_0
    move v4, v2

    :goto_0
    if-eqz v4, :cond_1

    move-object p1, v1

    :cond_1
    iget-object v5, v0, Lof;->M:[Lnf;

    if-eqz v5, :cond_2

    array-length v6, v5

    goto :goto_1

    :cond_2
    move v6, v2

    :goto_1
    if-ge v2, v6, :cond_4

    aget-object v7, v5, v2

    if-eqz v7, :cond_3

    iget-object v8, v7, Lnf;->h:LpZ0;

    if-ne v8, p1, :cond_3

    goto :goto_2

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_4
    const/4 v7, 0x0

    :goto_2
    if-eqz v7, :cond_6

    if-eqz v4, :cond_5

    iget p1, v7, Lnf;->a:I

    invoke-virtual {v0, p1, v7, v1}, Lof;->r(ILnf;LpZ0;)V

    invoke-virtual {v0, v7, v3}, Lof;->t(Lnf;Z)V

    return-void

    :cond_5
    invoke-virtual {v0, v7, p2}, Lof;->t(Lnf;Z)V

    :cond_6
    return-void
.end method

.method public d(I)LVe0;
    .locals 1

    const-string v0, "kind"

    invoke-static {p1, v0}, LxM;->r(ILjava/lang/String;)V

    return-object p0
.end method

.method public e(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LOs;

    iget-object p1, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast p1, LX81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public f()LVe0;
    .locals 0

    return-object p0
.end method

.method public g(Landroid/view/View;)I
    .locals 2

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, LAE1;

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, LAE1;

    iget-object p1, p1, LAE1;->b:Landroid/graphics/Rect;

    iget p1, p1, Landroid/graphics/Rect;->top:I

    sub-int/2addr v1, p1

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    sub-int/2addr v1, p1

    return v1
.end method

.method public get()Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lsr2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    sget v1, LrM1;->d:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, LrM1;

    const-string v3, "com.google.android.datatransport.events"

    invoke-direct {v2, v0, v3, v1}, LrM1;-><init>(Landroid/content/Context;Ljava/lang/String;I)V

    return-object v2

    :pswitch_0
    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LF4;

    iget-object v0, v0, LF4;->a:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    new-instance v1, LTh1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, LQc1;

    const/16 v3, 0x9

    invoke-direct {v2, v3}, LQc1;-><init>(I)V

    new-instance v3, LqH;

    invoke-direct {v3, v0, v1, v2}, LqH;-><init>(Landroid/content/Context;LBy;LBy;)V

    return-object v3

    nop

    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_0
    .end packed-switch
.end method

.method public getSupportedFeatures()[Ljava/lang/String;
    .locals 2

    const-string v0, "WEB_MESSAGE_LISTENER"

    const-string v1, "WEB_MESSAGE_ARRAY_BUFFER"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public h(LUd;)LVe0;
    .locals 1

    const-string v0, "additionalAnnotations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public i()I
    .locals 2

    invoke-virtual {p0}, Lsr2;->I()S

    move-result v0

    shl-int/lit8 v0, v0, 0x8

    invoke-virtual {p0}, Lsr2;->I()S

    move-result v1

    or-int/2addr v0, v1

    return v0
.end method

.method public invoke([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast p1, Lw11;

    iget-object p1, p1, Lw11;->b:Lq11;

    iget-object p1, p1, Lq11;->a:Ljava/lang/String;

    return-object p1
.end method

.method public j()I
    .locals 1

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/l;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/l;->G()I

    move-result v0

    return v0
.end method

.method public k(LJR;)LVe0;
    .locals 1

    const-string v0, "visibility"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public l()LVe0;
    .locals 0

    return-object p0
.end method

.method public m(Lo41;Lnx;)V
    .locals 0

    return-void
.end method

.method public n(Landroid/location/Location;)V
    .locals 7

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;

    const/4 v1, 0x1

    if-eqz p1, :cond_3

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "@ PassiveMeasurementsService: Passive location received with accuracy: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/location/Location;->getAccuracy()F

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v2, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->k:Landroid/location/Location;

    if-eqz v2, :cond_0

    sget-object v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->w:Ljava/lang/Integer;

    if-eqz v3, :cond_0

    sget-object v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->x:Ljava/lang/Integer;

    if-eqz v3, :cond_0

    invoke-virtual {v2, p1}, Landroid/location/Location;->distanceTo(Landroid/location/Location;)F

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "@ PassiveMeasurementsService: Distance: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    sget-object v3, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->w:Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    int-to-float v3, v3

    cmpg-float v2, v2, v3

    if-gez v2, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget-object v4, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->l:Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    sub-long/2addr v2, v4

    sget-object v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->x:Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    int-to-long v4, v4

    cmp-long v2, v2, v4

    if-gez v2, :cond_0

    const-string p1, "@ PassiveMeasurementsService: Skip test on same location by interval"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_0
    iput-object p1, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->k:Landroid/location/Location;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->l:Ljava/lang/Long;

    const-string v2, "state"

    const-string v3, "PMS_NL"

    invoke-static {v2, v3}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v2}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    sget v2, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->F:I

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LSw2;->T(Landroid/content/Context;)I

    move-result v3

    sub-int/2addr v2, v3

    if-lez v2, :cond_1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-wide v5, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->o:J

    sub-long/2addr v3, v5

    long-to-double v3, v3

    const-wide v5, 0x414b774000000000L    # 3600000.0

    div-double/2addr v3, v5

    int-to-double v5, v2

    div-double/2addr v5, v3

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    sput-object v2, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->s:Ljava/lang/Double;

    :cond_1
    iget-object v2, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    iput-object p1, v2, Lux2;->e:Landroid/location/Location;

    invoke-static {p1}, LSx2;->a(Landroid/location/Location;)J

    move-result-wide v3

    iput-wide v3, v2, Lux2;->f:J

    iget-object p1, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Landroid/os/Message;

    invoke-direct {v2}, Landroid/os/Message;-><init>()V

    iput v1, v2, Landroid/os/Message;->what:I

    const/4 v1, 0x2

    iput v1, v2, Landroid/os/Message;->arg1:I

    iget-object p1, p1, Lux2;->a:LL6;

    invoke-virtual {p1, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    iget-object p1, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    iget-object p1, p1, Lux2;->a:LL6;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    iget-object p1, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d:Ljava/lang/Thread;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    :cond_2
    new-instance p1, Ljava/lang/Thread;

    new-instance v1, Ldm1;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Ldm1;-><init>(Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;I)V

    invoke-direct {p1, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object p1, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d:Ljava/lang/Thread;

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    iget-object p1, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d:Ljava/lang/Thread;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    const/4 p1, 0x0

    iput-object p1, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->d:Ljava/lang/Thread;

    goto :goto_0

    :cond_3
    sget-boolean p1, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->D:Z

    if-eqz p1, :cond_4

    iget-object p1, v0, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->e:Lux2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Landroid/os/Message;

    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    iput v1, v0, Landroid/os/Message;->what:I

    iput v1, v0, Landroid/os/Message;->arg1:I

    iget-object p1, p1, Lux2;->a:LL6;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    :cond_4
    :goto_0
    return-void
.end method

.method public o(Lo41;)LmI0;
    .locals 1

    invoke-virtual {p1}, Lo41;->b()Ljava/lang/String;

    move-result-object p1

    const-string v0, "data"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "filePartClassNames"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "strings"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, LfD1;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LfD1;-><init>(Lsr2;I)V

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1

    :cond_2
    :goto_0
    new-instance p1, LfD1;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LfD1;-><init>(Lsr2;I)V

    return-object p1
.end method

.method public onActivityResult(Ljava/lang/Object;)V
    .locals 4

    check-cast p1, LD4;

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->F:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljd0;

    const-string v2, "FragmentManager"

    if-nez v1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "No IntentSenders were started for "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget-object v3, v1, Ljd0;->a:Ljava/lang/String;

    iget v1, v1, Ljd0;->b:I

    iget-object v0, v0, Landroidx/fragment/app/x;->c:Landroidx/fragment/app/B;

    invoke-virtual {v0, v3}, Landroidx/fragment/app/B;->c(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Intent Sender result delivered for unknown Fragment "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    iget v2, p1, LD4;->a:I

    iget-object p1, p1, LD4;->b:Landroid/content/Intent;

    invoke-virtual {v0, v1, v2, p1}, Landroidx/fragment/app/o;->onActivityResult(IILandroid/content/Intent;)V

    return-void
.end method

.method public onFail(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/OnGooglePlayInstallReferrerReadListener;

    invoke-interface {v0, p1}, Lcom/adjust/sdk/OnGooglePlayInstallReferrerReadListener;->onFail(Ljava/lang/String;)V

    return-void
.end method

.method public onInstallReferrerRead(Lcom/adjust/sdk/ReferrerDetails;Ljava/lang/String;)V
    .locals 1

    iget-object p2, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast p2, Lcom/adjust/sdk/OnGooglePlayInstallReferrerReadListener;

    new-instance v0, Lcom/adjust/sdk/GooglePlayInstallReferrerDetails;

    invoke-direct {v0, p1}, Lcom/adjust/sdk/GooglePlayInstallReferrerDetails;-><init>(Lcom/adjust/sdk/ReferrerDetails;)V

    invoke-interface {p2, v0}, Lcom/adjust/sdk/OnGooglePlayInstallReferrerReadListener;->onInstallReferrerRead(Lcom/adjust/sdk/GooglePlayInstallReferrerDetails;)V

    return-void
.end method

.method public onPostMessage(Landroid/webkit/WebView;Ljava/lang/reflect/InvocationHandler;Landroid/net/Uri;ZLjava/lang/reflect/InvocationHandler;)V
    .locals 7

    const-class v0, Lorg/chromium/support_lib_boundary/WebMessageBoundaryInterface;

    invoke-static {v0, p2}, LLV1;->k(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/chromium/support_lib_boundary/WebMessageBoundaryInterface;

    invoke-interface {p2}, Lorg/chromium/support_lib_boundary/WebMessageBoundaryInterface;->getPorts()[Ljava/lang/reflect/InvocationHandler;

    move-result-object v0

    array-length v1, v0

    new-array v1, v1, [LQU1;

    const/4 v2, 0x0

    :goto_0
    array-length v3, v0

    if-ge v2, v3, :cond_0

    new-instance v3, LQU1;

    aget-object v4, v0, v2

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const-class v5, Lorg/chromium/support_lib_boundary/WebMessagePortBoundaryInterface;

    invoke-static {v5, v4}, LLV1;->k(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lorg/chromium/support_lib_boundary/WebMessagePortBoundaryInterface;

    iput-object v4, v3, LQU1;->a:Ljava/lang/Object;

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    sget-object v0, LRr2;->d:LEe;

    invoke-virtual {v0}, LFe;->b()Z

    move-result v0

    if-eqz v0, :cond_3

    const-class v0, Lorg/chromium/support_lib_boundary/WebMessagePayloadBoundaryInterface;

    invoke-interface {p2}, Lorg/chromium/support_lib_boundary/WebMessageBoundaryInterface;->getMessagePayload()Ljava/lang/reflect/InvocationHandler;

    move-result-object p2

    invoke-static {v0, p2}, LLV1;->k(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/chromium/support_lib_boundary/WebMessagePayloadBoundaryInterface;

    invoke-interface {p2}, Lorg/chromium/support_lib_boundary/WebMessagePayloadBoundaryInterface;->getType()I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 p2, 0x0

    move-object v3, p2

    goto :goto_2

    :cond_1
    new-instance v0, Lrr2;

    invoke-interface {p2}, Lorg/chromium/support_lib_boundary/WebMessagePayloadBoundaryInterface;->getAsArrayBuffer()[B

    move-result-object p2

    invoke-direct {v0, p2}, Lrr2;-><init>([B)V

    :goto_1
    move-object v3, v0

    goto :goto_2

    :cond_2
    new-instance v0, Lrr2;

    invoke-interface {p2}, Lorg/chromium/support_lib_boundary/WebMessagePayloadBoundaryInterface;->getAsString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2}, Lrr2;-><init>(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    new-instance v0, Lrr2;

    invoke-interface {p2}, Lorg/chromium/support_lib_boundary/WebMessageBoundaryInterface;->getData()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2}, Lrr2;-><init>(Ljava/lang/String;)V

    goto :goto_1

    :goto_2
    if-eqz v3, :cond_4

    const-class p2, Lorg/chromium/support_lib_boundary/JsReplyProxyBoundaryInterface;

    invoke-static {p2, p5}, LLV1;->k(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/chromium/support_lib_boundary/JsReplyProxyBoundaryInterface;

    new-instance p5, Lnr;

    const/4 v0, 0x4

    invoke-direct {p5, p2, v0}, Lnr;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p2, p5}, Lorg/chromium/support_lib_boundary/IsomorphicObjectBoundaryInterface;->getOrCreatePeer(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    move-result-object p2

    move-object v6, p2

    check-cast v6, LzA0;

    iget-object p2, p0, Lsr2;->b:Ljava/lang/Object;

    move-object v1, p2

    check-cast v1, LLr2;

    move-object v2, p1

    move-object v4, p3

    move v5, p4

    invoke-interface/range {v1 .. v6}, LLr2;->onPostMessage(Landroid/webkit/WebView;Lrr2;Landroid/net/Uri;ZLyA0;)V

    :cond_4
    return-void
.end method

.method public onResume()V
    .locals 1

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v0, v0, Lcom/facebook/react/runtime/ReactHostImpl;->w:Lcom/facebook/react/runtime/ReactHostInspectorTarget;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostInspectorTarget;->sendDebuggerResumeCommand()V

    :cond_0
    return-void
.end method

.method public onVerificationFinished(Lcom/adjust/sdk/AdjustPurchaseVerificationResult;)V
    .locals 5

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Callback;

    if-eqz v0, :cond_3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    if-nez p1, :cond_0

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getVerificationStatus()Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    if-eqz v2, :cond_1

    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getVerificationStatus()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_1
    move-object v2, v3

    :goto_0
    const-string v4, "verificationStatus"

    invoke-interface {v1, v4, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getCode()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    const-string v4, "code"

    invoke-interface {v1, v4, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getMessage()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {p1}, Lcom/adjust/sdk/AdjustPurchaseVerificationResult;->getMessage()Ljava/lang/String;

    move-result-object v3

    :cond_2
    const-string p1, "message"

    invoke-interface {v1, p1, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    :cond_3
    return-void
.end method

.method public p(LN01;)LVe0;
    .locals 0

    return-object p0
.end method

.method public q(Lo41;Lkx;Lo41;)V
    .locals 0

    return-void
.end method

.method public r()LVe0;
    .locals 0

    return-object p0
.end method

.method public s()LVe0;
    .locals 0

    return-object p0
.end method

.method public skip(J)J
    .locals 8

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/InputStream;

    const-wide/16 v1, 0x0

    cmp-long v3, p1, v1

    if-gez v3, :cond_0

    return-wide v1

    :cond_0
    move-wide v3, p1

    :goto_0
    cmp-long v5, v3, v1

    if-lez v5, :cond_3

    invoke-virtual {v0, v3, v4}, Ljava/io/InputStream;->skip(J)J

    move-result-wide v5

    cmp-long v7, v5, v1

    if-lez v7, :cond_1

    :goto_1
    sub-long/2addr v3, v5

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    move-result v5

    const/4 v6, -0x1

    if-ne v5, v6, :cond_2

    goto :goto_2

    :cond_2
    const-wide/16 v5, 0x1

    goto :goto_1

    :cond_3
    :goto_2
    sub-long/2addr p1, v3

    return-wide p1
.end method

.method public t(LlM;)LVe0;
    .locals 1

    const-string v0, "owner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public u(Lkx;Lo41;)LlI0;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public v(I[B)I
    .locals 4

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    const/4 v2, -0x1

    if-ge v0, p1, :cond_0

    iget-object v1, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v1, Ljava/io/InputStream;

    sub-int v3, p1, v0

    invoke-virtual {v1, p2, v0, v3}, Ljava/io/InputStream;->read([BII)I

    move-result v1

    if-eq v1, v2, :cond_0

    add-int/2addr v0, v1

    goto :goto_0

    :cond_0
    if-nez v0, :cond_2

    if-eq v1, v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Lcom/bumptech/glide/load/resource/bitmap/DefaultImageHeaderParser$Reader$EndOfFileException;

    invoke-direct {p1}, Lcom/bumptech/glide/load/resource/bitmap/DefaultImageHeaderParser$Reader$EndOfFileException;-><init>()V

    throw p1

    :cond_2
    :goto_1
    return v0
.end method

.method public w()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/reflect/Type;

    instance-of v1, v0, Ljava/lang/reflect/ParameterizedType;

    const-string v2, "Invalid EnumMap type: "

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, Ljava/lang/reflect/ParameterizedType;

    invoke-interface {v1}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v1

    const/4 v3, 0x0

    aget-object v1, v1, v3

    instance-of v3, v1, Ljava/lang/Class;

    if-eqz v3, :cond_0

    new-instance v0, Ljava/util/EnumMap;

    check-cast v1, Ljava/lang/Class;

    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    return-object v0

    :cond_0
    new-instance v1, Lcom/google/gson/JsonIOException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    new-instance v1, Lcom/google/gson/JsonIOException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public x(LpZ0;)Z
    .locals 2

    iget-object v0, p0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Lof;

    invoke-virtual {p1}, LpZ0;->k()LpZ0;

    move-result-object v1

    if-ne p1, v1, :cond_0

    iget-boolean v1, v0, Lof;->G:Z

    if-eqz v1, :cond_0

    iget-object v1, v0, Lof;->l:Landroid/view/Window;

    invoke-virtual {v1}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-boolean v0, v0, Lof;->R:Z

    if-nez v0, :cond_0

    const/16 v0, 0x6c

    invoke-interface {v1, v0, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public y(LhK0;)LVe0;
    .locals 0

    return-object p0
.end method

.method public z()LVe0;
    .locals 0

    return-object p0
.end method
