.class public abstract LYI;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LAn;

.field public static final b:LAn;

.field public static final c:LAn;

.field public static final d:LAn;

.field public static final e:LAn;

.field public static final f:LAn;

.field public static final g:Lzn;

.field public static final h:Lzn;

.field public static final i:[I

.field public static final j:[J

.field public static final k:[Ljava/lang/Object;

.field public static final l:[B

.field public static final m:[B

.field public static final n:[B

.field public static final o:[B

.field public static final p:[B

.field public static final q:[B

.field public static final r:[B

.field public static s:LTr0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LAn;

    const/high16 v1, -0x40800000    # -1.0f

    invoke-direct {v0, v1, v1}, LAn;-><init>(FF)V

    sput-object v0, LYI;->a:LAn;

    new-instance v0, LAn;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-direct {v0, v2, v1}, LAn;-><init>(FF)V

    sput-object v0, LYI;->b:LAn;

    new-instance v0, LAn;

    const/4 v3, 0x0

    invoke-direct {v0, v1, v3}, LAn;-><init>(FF)V

    sput-object v0, LYI;->c:LAn;

    new-instance v0, LAn;

    invoke-direct {v0, v2, v3}, LAn;-><init>(FF)V

    sput-object v0, LYI;->d:LAn;

    new-instance v0, LAn;

    invoke-direct {v0, v1, v2}, LAn;-><init>(FF)V

    sput-object v0, LYI;->e:LAn;

    new-instance v0, LAn;

    invoke-direct {v0, v2, v2}, LAn;-><init>(FF)V

    sput-object v0, LYI;->f:LAn;

    new-instance v0, Lzn;

    invoke-direct {v0, v1}, Lzn;-><init>(F)V

    sput-object v0, LYI;->g:Lzn;

    new-instance v0, Lzn;

    invoke-direct {v0, v2}, Lzn;-><init>(F)V

    sput-object v0, LYI;->h:Lzn;

    const/4 v0, 0x0

    new-array v1, v0, [I

    sput-object v1, LYI;->i:[I

    new-array v1, v0, [J

    sput-object v1, LYI;->j:[J

    new-array v0, v0, [Ljava/lang/Object;

    sput-object v0, LYI;->k:[Ljava/lang/Object;

    const/4 v0, 0x4

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    sput-object v1, LYI;->l:[B

    new-array v1, v0, [B

    fill-array-data v1, :array_1

    sput-object v1, LYI;->m:[B

    new-array v1, v0, [B

    fill-array-data v1, :array_2

    sput-object v1, LYI;->n:[B

    new-array v1, v0, [B

    fill-array-data v1, :array_3

    sput-object v1, LYI;->o:[B

    new-array v1, v0, [B

    fill-array-data v1, :array_4

    sput-object v1, LYI;->p:[B

    new-array v1, v0, [B

    fill-array-data v1, :array_5

    sput-object v1, LYI;->q:[B

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    sput-object v0, LYI;->r:[B

    return-void

    nop

    :array_0
    .array-data 1
        0x30t
        0x31t
        0x35t
        0x0t
    .end array-data

    :array_1
    .array-data 1
        0x30t
        0x31t
        0x30t
        0x0t
    .end array-data

    :array_2
    .array-data 1
        0x30t
        0x30t
        0x39t
        0x0t
    .end array-data

    :array_3
    .array-data 1
        0x30t
        0x30t
        0x35t
        0x0t
    .end array-data

    :array_4
    .array-data 1
        0x30t
        0x30t
        0x31t
        0x0t
    .end array-data

    :array_5
    .array-data 1
        0x30t
        0x30t
        0x31t
        0x0t
    .end array-data

    :array_6
    .array-data 1
        0x30t
        0x30t
        0x32t
        0x0t
    .end array-data
.end method

.method public static A(Ljava/util/Map;)Ljava/util/Map;
    .locals 10

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const-string v3, "top"

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2, v3, v4}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    instance-of v1, p0, Ljava/util/HashMap;

    if-nez v1, :cond_2

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1, p0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    move-object p0, v1

    :cond_2
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_4

    const-string v5, "on"

    invoke-static {v1, v5, v4}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    const-string v6, "substring(...)"

    if-eqz v5, :cond_3

    const/4 v5, 0x2

    invoke-virtual {v1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    const/4 v5, 0x1

    invoke-virtual {v1, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v8

    const-string v9, "getDefault(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v8}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "toUpperCase(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_2
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Required value was null."

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    return-object p0
.end method

.method public static B(IILvN1;FFFFIIII)LsN1;
    .locals 3

    sget-object v0, LsN1;->k:Luq1;

    invoke-virtual {v0}, Luq1;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LsN1;

    if-nez v0, :cond_0

    new-instance v0, LsN1;

    invoke-direct {v0}, Ld20;-><init>()V

    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, p0, p1, v1, v2}, Ld20;->init(IIJ)V

    iput-object p2, v0, LsN1;->i:LvN1;

    iput p3, v0, LsN1;->a:F

    iput p4, v0, LsN1;->b:F

    iput p5, v0, LsN1;->c:F

    iput p6, v0, LsN1;->d:F

    iput p7, v0, LsN1;->e:I

    iput p8, v0, LsN1;->f:I

    iput p9, v0, LsN1;->g:I

    iput p10, v0, LsN1;->h:I

    iput-wide v1, v0, LsN1;->j:J

    return-object v0
.end method

.method public static final C(Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 2

    new-instance v0, LSF0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LSF0;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    return-object v0
.end method

.method public static final D(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 2

    new-instance v0, LSF0;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, LSF0;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static E(LO22;ILandroidx/media3/common/util/Consumer;)V
    .locals 6

    invoke-interface {p0, p1}, LO22;->c(I)J

    move-result-wide v2

    invoke-interface {p0, v2, v3}, LO22;->b(J)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, LO22;->d()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    if-eq p1, v0, :cond_2

    add-int/lit8 v0, p1, 0x1

    invoke-interface {p0, v0}, LO22;->c(I)J

    move-result-wide v4

    invoke-interface {p0, p1}, LO22;->c(I)J

    move-result-wide p0

    sub-long/2addr v4, p0

    const-wide/16 p0, 0x0

    cmp-long p0, v4, p0

    if-lez p0, :cond_1

    new-instance v0, LUH;

    invoke-direct/range {v0 .. v5}, LUH;-><init>(Ljava/util/List;JJ)V

    invoke-interface {p2, v0}, Landroidx/media3/common/util/Consumer;->accept(Ljava/lang/Object;)V

    :cond_1
    :goto_0
    return-void

    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    throw p0
.end method

.method public static final F(ILXB;I)Lhl1;
    .locals 50

    move/from16 v0, p0

    sget-object v1, LP8;->b:LD02;

    move-object/from16 v2, p1

    check-cast v2, LfC;

    invoke-virtual {v2, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    sget-object v3, LP8;->c:LYC;

    invoke-virtual {v2, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/res/Resources;

    sget-object v4, LP8;->e:LD02;

    invoke-virtual {v2, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUH1;

    monitor-enter v4

    :try_start_0
    iget-object v5, v4, LUH1;->a:Lp31;

    invoke-virtual {v5, v0}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/util/TypedValue;

    const/4 v6, 0x1

    if-nez v5, :cond_0

    new-instance v5, Landroid/util/TypedValue;

    invoke-direct {v5}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v3, v0, v5, v6}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    iget-object v7, v4, LUH1;->a:Lp31;

    invoke-virtual {v7, v0}, Lp31;->d(I)I

    move-result v8

    iget-object v9, v7, Lwx0;->c:[Ljava/lang/Object;

    aget-object v10, v9, v8

    iget-object v7, v7, Lwx0;->b:[I

    aput v0, v7, v8

    aput-object v5, v9, v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_26

    :cond_0
    :goto_0
    monitor-exit v4

    iget-object v4, v5, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    const/4 v8, 0x6

    const/4 v10, 0x0

    if-eqz v4, :cond_36

    const-string v11, ".xml"

    invoke-static {v4, v11}, Lx12;->C0(Ljava/lang/CharSequence;Ljava/lang/String;)Z

    move-result v11

    if-ne v11, v6, :cond_36

    const v4, -0x699b7fa2

    invoke-virtual {v2, v4}, LfC;->Y(I)V

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    iget v4, v5, Landroid/util/TypedValue;->changingConfigurations:I

    sget-object v5, LP8;->d:LD02;

    invoke-virtual {v2, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LWr0;

    new-instance v11, LVr0;

    invoke-direct {v11, v1, v0}, LVr0;-><init>(Landroid/content/res/Resources$Theme;I)V

    iget-object v12, v5, LWr0;->a:Ljava/util/HashMap;

    invoke-virtual {v12, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/ref/WeakReference;

    if-eqz v12, :cond_1

    invoke-virtual {v12}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LUr0;

    goto :goto_1

    :cond_1
    const/4 v12, 0x0

    :goto_1
    if-nez v12, :cond_35

    invoke-virtual {v3, v0}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v0

    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v12

    :goto_2
    const/4 v13, 0x2

    if-eq v12, v13, :cond_2

    if-eq v12, v6, :cond_2

    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v12

    goto :goto_2

    :cond_2
    if-ne v12, v13, :cond_34

    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v12

    const-string v14, "vector"

    invoke-static {v12, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_33

    invoke-static {v0}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v12

    new-instance v14, Lpb;

    invoke-direct {v14, v0}, Lpb;-><init>(Landroid/content/res/XmlResourceParser;)V

    sget-object v15, LC90;->a:[I

    invoke-static {v3, v1, v12, v15}, LyB2;->P(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v15

    invoke-virtual {v15}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v9

    invoke-virtual {v14, v9}, Lpb;->b(I)V

    const-string v9, "autoMirrored"

    invoke-static {v0, v9}, LyB2;->H(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v9

    const/4 v7, 0x5

    if-nez v9, :cond_3

    move/from16 v25, v10

    goto :goto_3

    :cond_3
    invoke-virtual {v15, v7, v10}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v9

    move/from16 v25, v9

    :goto_3
    invoke-virtual {v15}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v9

    invoke-virtual {v14, v9}, Lpb;->b(I)V

    const-string v9, "viewportWidth"

    const/4 v10, 0x7

    const/4 v7, 0x0

    invoke-virtual {v14, v15, v9, v10, v7}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v20

    const-string v9, "viewportHeight"

    const/16 v10, 0x8

    invoke-virtual {v14, v15, v9, v10, v7}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v21

    cmpg-float v9, v20, v7

    if-lez v9, :cond_32

    cmpg-float v9, v21, v7

    if-lez v9, :cond_31

    const/4 v9, 0x3

    invoke-virtual {v15, v9, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v16

    invoke-virtual {v15}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v10

    invoke-virtual {v14, v10}, Lpb;->b(I)V

    invoke-virtual {v15, v13, v7}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v10

    invoke-virtual {v15}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v7

    invoke-virtual {v14, v7}, Lpb;->b(I)V

    invoke-virtual {v15, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v7

    if-eqz v7, :cond_6

    new-instance v7, Landroid/util/TypedValue;

    invoke-direct {v7}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v15, v6, v7}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    iget v7, v7, Landroid/util/TypedValue;->type:I

    if-ne v7, v13, :cond_4

    sget-wide v17, Lzz;->g:J

    :goto_4
    move-wide/from16 v22, v17

    goto :goto_5

    :cond_4
    invoke-static {v15, v0, v1}, LyB2;->A(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList;

    move-result-object v7

    invoke-virtual {v15}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v13

    invoke-virtual {v14, v13}, Lpb;->b(I)V

    if-eqz v7, :cond_5

    invoke-virtual {v7}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v7

    invoke-static {v7}, LyB2;->e(I)J

    move-result-wide v17

    goto :goto_4

    :cond_5
    sget-wide v17, Lzz;->g:J

    goto :goto_4

    :cond_6
    sget-wide v17, Lzz;->g:J

    goto :goto_4

    :goto_5
    const/4 v7, -0x1

    invoke-virtual {v15, v8, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v13

    invoke-virtual {v15}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v14, v8}, Lpb;->b(I)V

    const/16 v8, 0x9

    if-eq v13, v7, :cond_7

    if-eq v13, v9, :cond_9

    const/4 v7, 0x5

    if-eq v13, v7, :cond_7

    if-eq v13, v8, :cond_8

    packed-switch v13, :pswitch_data_0

    :cond_7
    const/16 v24, 0x5

    goto :goto_6

    :pswitch_0
    const/16 v24, 0xc

    goto :goto_6

    :pswitch_1
    const/16 v7, 0xe

    move/from16 v24, v7

    goto :goto_6

    :pswitch_2
    const/16 v24, 0xd

    goto :goto_6

    :cond_8
    move/from16 v24, v8

    goto :goto_6

    :cond_9
    move/from16 v24, v9

    :goto_6
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v7

    iget v7, v7, Landroid/util/DisplayMetrics;->density:F

    div-float v18, v16, v7

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v7

    iget v7, v7, Landroid/util/DisplayMetrics;->density:F

    div-float v19, v10, v7

    invoke-virtual {v15}, Landroid/content/res/TypedArray;->recycle()V

    new-instance v16, LSr0;

    const/16 v17, 0x0

    const/16 v26, 0x1

    invoke-direct/range {v16 .. v26}, LSr0;-><init>(Ljava/lang/String;FFFFJIZI)V

    move-object/from16 v7, v16

    const/4 v10, 0x0

    :goto_7
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v13

    if-eq v13, v6, :cond_a

    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v13

    if-ge v13, v6, :cond_b

    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v13

    if-ne v13, v9, :cond_b

    :cond_a
    move/from16 v32, v4

    goto/16 :goto_23

    :cond_b
    const-string v13, "group"

    sget-object v25, Ls00;->a:Ls00;

    const-string v15, ""

    iget-object v8, v14, Lpb;->a:Lorg/xmlpull/v1/XmlPullParser;

    move/from16 v30, v6

    iget-object v6, v14, Lpb;->c:Lty2;

    move-object/from16 v31, v0

    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v0

    move/from16 v32, v4

    const/4 v4, 0x2

    if-eq v0, v4, :cond_10

    if-eq v0, v9, :cond_c

    move/from16 v33, v9

    move/from16 v34, v10

    move/from16 v8, v30

    :goto_8
    const/16 v13, 0x9

    const/16 v27, 0x2

    const/16 v29, -0x1

    goto/16 :goto_21

    :cond_c
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    add-int/lit8 v10, v10, 0x1

    const/4 v0, 0x0

    :goto_9
    if-ge v0, v10, :cond_e

    iget-object v4, v7, LSr0;->i:Ljava/util/ArrayList;

    iget-boolean v6, v7, LSr0;->k:Z

    if-eqz v6, :cond_d

    const-string v6, "ImageVector.Builder is single use, create a new instance to create a new ImageVector"

    invoke-static {v6}, Lsw0;->b(Ljava/lang/String;)V

    :cond_d
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRr0;

    move/from16 v8, v30

    invoke-static {v8, v4}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LRr0;

    iget-object v4, v4, LRr0;->j:Ljava/util/ArrayList;

    new-instance v16, Lim2;

    iget-object v8, v6, LRr0;->a:Ljava/lang/String;

    iget v13, v6, LRr0;->b:F

    iget v15, v6, LRr0;->c:F

    iget v9, v6, LRr0;->d:F

    move/from16 v34, v0

    iget v0, v6, LRr0;->e:F

    move/from16 v21, v0

    iget v0, v6, LRr0;->f:F

    move/from16 v22, v0

    iget v0, v6, LRr0;->g:F

    move/from16 v23, v0

    iget v0, v6, LRr0;->h:F

    move/from16 v24, v0

    iget-object v0, v6, LRr0;->i:Ljava/util/List;

    iget-object v6, v6, LRr0;->j:Ljava/util/ArrayList;

    move-object/from16 v25, v0

    move-object/from16 v26, v6

    move-object/from16 v17, v8

    move/from16 v20, v9

    move/from16 v18, v13

    move/from16 v19, v15

    invoke-direct/range {v16 .. v26}, Lim2;-><init>(Ljava/lang/String;FFFFFFFLjava/util/List;Ljava/util/ArrayList;)V

    move-object/from16 v0, v16

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v34, 0x1

    const/4 v9, 0x3

    const/16 v30, 0x1

    goto :goto_9

    :cond_e
    move/from16 v33, v9

    const/4 v8, 0x1

    const/4 v10, 0x0

    const/16 v13, 0x9

    :goto_a
    const/16 v27, 0x2

    const/16 v29, -0x1

    goto/16 :goto_22

    :cond_f
    move/from16 v33, v9

    move/from16 v34, v10

    const/4 v8, 0x1

    goto/16 :goto_8

    :cond_10
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_30

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v4

    const v9, -0x624e8b7e

    if-eq v4, v9, :cond_2b

    const v9, 0x346425

    move/from16 v34, v10

    const/high16 v10, 0x3f800000    # 1.0f

    if-eq v4, v9, :cond_15

    const v6, 0x5e0f67f

    if-eq v4, v6, :cond_11

    :goto_b
    const/4 v8, 0x1

    const/16 v13, 0x9

    const/16 v27, 0x2

    const/16 v29, -0x1

    const/16 v33, 0x3

    goto/16 :goto_21

    :cond_11
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    goto :goto_b

    :cond_12
    sget-object v0, LC90;->b:[I

    invoke-static {v3, v1, v12, v0}, LyB2;->P(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v4

    invoke-virtual {v14, v4}, Lpb;->b(I)V

    const-string v4, "rotation"

    const/4 v6, 0x5

    const/4 v8, 0x0

    invoke-virtual {v14, v0, v4, v6, v8}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v18

    const/4 v4, 0x1

    invoke-virtual {v0, v4, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v19

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v4

    invoke-virtual {v14, v4}, Lpb;->b(I)V

    const/4 v4, 0x2

    invoke-virtual {v0, v4, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v20

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v4

    invoke-virtual {v14, v4}, Lpb;->b(I)V

    const-string v4, "scaleX"

    const/4 v6, 0x3

    invoke-virtual {v14, v0, v4, v6, v10}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v21

    const-string v4, "scaleY"

    const/4 v6, 0x4

    invoke-virtual {v14, v0, v4, v6, v10}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v22

    const-string v4, "translateX"

    const/4 v6, 0x6

    invoke-virtual {v14, v0, v4, v6, v8}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v23

    const-string v4, "translateY"

    const/4 v6, 0x7

    invoke-virtual {v14, v0, v4, v6, v8}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v24

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v4

    invoke-virtual {v14, v4}, Lpb;->b(I)V

    if-nez v6, :cond_13

    move-object/from16 v17, v15

    goto :goto_c

    :cond_13
    move-object/from16 v17, v6

    :goto_c
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    sget v0, Ljm2;->a:I

    iget-boolean v0, v7, LSr0;->k:Z

    if-eqz v0, :cond_14

    const-string v0, "ImageVector.Builder is single use, create a new instance to create a new ImageVector"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_14
    new-instance v16, LRr0;

    const/16 v26, 0x200

    invoke-direct/range {v16 .. v26}, LRr0;-><init>(Ljava/lang/String;FFFFFFFLjava/util/List;I)V

    move-object/from16 v0, v16

    iget-object v4, v7, LSr0;->i:Ljava/util/ArrayList;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v10, v34

    const/4 v8, 0x1

    const/16 v13, 0x9

    const/16 v27, 0x2

    const/16 v29, -0x1

    const/16 v33, 0x3

    goto/16 :goto_22

    :cond_15
    const-string v4, "path"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    goto/16 :goto_b

    :cond_16
    sget-object v0, LC90;->c:[I

    invoke-static {v3, v1, v12, v0}, LyB2;->P(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v4

    invoke-virtual {v14, v4}, Lpb;->b(I)V

    const-string v4, "pathData"

    const-string v9, "http://schemas.android.com/apk/res/android"

    invoke-interface {v8, v9, v4}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2a

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v4

    invoke-virtual {v14, v4}, Lpb;->b(I)V

    if-nez v8, :cond_17

    move-object/from16 v36, v15

    :goto_d
    const/4 v4, 0x2

    goto :goto_e

    :cond_17
    move-object/from16 v36, v8

    goto :goto_d

    :goto_e
    invoke-virtual {v0, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v4

    invoke-virtual {v14, v4}, Lpb;->b(I)V

    if-nez v8, :cond_18

    sget v4, Ljm2;->a:I

    :goto_f
    move-object/from16 v37, v25

    goto :goto_10

    :cond_18
    invoke-static {v6, v8}, Lty2;->h(Lty2;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v25

    goto :goto_f

    :goto_10
    const-string v4, "fillColor"

    iget-object v6, v14, Lpb;->a:Lorg/xmlpull/v1/XmlPullParser;

    const/4 v8, 0x1

    invoke-static {v0, v6, v1, v4, v8}, LyB2;->B(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;Ljava/lang/String;I)LH9;

    move-result-object v4

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v6

    invoke-virtual {v14, v6}, Lpb;->b(I)V

    const-string v6, "fillAlpha"

    const/16 v8, 0xc

    invoke-virtual {v14, v0, v6, v8, v10}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v40

    const-string v6, "strokeLineCap"

    iget-object v9, v14, Lpb;->a:Lorg/xmlpull/v1/XmlPullParser;

    invoke-static {v9, v6}, LyB2;->H(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_19

    const/4 v6, -0x1

    const/16 v9, 0x8

    goto :goto_11

    :cond_19
    const/4 v6, -0x1

    const/16 v9, 0x8

    invoke-virtual {v0, v9, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v13

    move v6, v13

    :goto_11
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v13

    invoke-virtual {v14, v13}, Lpb;->b(I)V

    if-eqz v6, :cond_1a

    const/4 v13, 0x1

    if-eq v6, v13, :cond_1c

    const/4 v13, 0x2

    if-eq v6, v13, :cond_1b

    :cond_1a
    const/16 v44, 0x0

    goto :goto_12

    :cond_1b
    const/16 v44, 0x2

    goto :goto_12

    :cond_1c
    const/16 v44, 0x1

    :goto_12
    const-string v6, "strokeLineJoin"

    iget-object v13, v14, Lpb;->a:Lorg/xmlpull/v1/XmlPullParser;

    invoke-static {v13, v6}, LyB2;->H(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_1d

    const/16 v13, 0x9

    const/4 v15, -0x1

    goto :goto_13

    :cond_1d
    const/4 v6, -0x1

    const/16 v13, 0x9

    invoke-virtual {v0, v13, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v15

    :goto_13
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v6

    invoke-virtual {v14, v6}, Lpb;->b(I)V

    if-eqz v15, :cond_20

    const/4 v6, 0x1

    if-eq v15, v6, :cond_1f

    const/4 v6, 0x2

    if-eq v15, v6, :cond_1e

    :goto_14
    const/16 v45, 0x0

    goto :goto_15

    :cond_1e
    move/from16 v45, v6

    goto :goto_15

    :cond_1f
    const/4 v6, 0x2

    const/16 v45, 0x1

    goto :goto_15

    :cond_20
    const/4 v6, 0x2

    goto :goto_14

    :goto_15
    const-string v15, "strokeMiterLimit"

    const/16 v6, 0xa

    const/high16 v8, 0x40800000    # 4.0f

    invoke-virtual {v14, v0, v15, v6, v8}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v46

    const-string v6, "strokeColor"

    iget-object v8, v14, Lpb;->a:Lorg/xmlpull/v1/XmlPullParser;

    const/4 v15, 0x3

    invoke-static {v0, v8, v1, v6, v15}, LyB2;->B(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;Ljava/lang/String;I)LH9;

    move-result-object v6

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v14, v8}, Lpb;->b(I)V

    const-string v8, "strokeAlpha"

    const/16 v9, 0xb

    invoke-virtual {v14, v0, v8, v9, v10}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v42

    const-string v8, "strokeWidth"

    const/4 v9, 0x4

    invoke-virtual {v14, v0, v8, v9, v10}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v43

    const-string v8, "trimPathEnd"

    const/4 v9, 0x6

    invoke-virtual {v14, v0, v8, v9, v10}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v48

    const-string v8, "trimPathOffset"

    const/4 v9, 0x7

    const/4 v10, 0x0

    invoke-virtual {v14, v0, v8, v9, v10}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v49

    const-string v8, "trimPathStart"

    const/4 v9, 0x5

    invoke-virtual {v14, v0, v8, v9, v10}, Lpb;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v47

    const-string v8, "fillType"

    iget-object v9, v14, Lpb;->a:Lorg/xmlpull/v1/XmlPullParser;

    invoke-static {v9, v8}, LyB2;->H(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_21

    const/16 v9, 0xd

    const/16 v16, 0x0

    goto :goto_16

    :cond_21
    const/4 v8, 0x0

    const/16 v9, 0xd

    invoke-virtual {v0, v9, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v16

    :goto_16
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v14, v8}, Lpb;->b(I)V

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    iget-object v0, v4, LH9;->c:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Shader;

    if-eqz v0, :cond_22

    goto :goto_17

    :cond_22
    iget v8, v4, LH9;->b:I

    if-eqz v8, :cond_24

    :goto_17
    if-eqz v0, :cond_23

    new-instance v4, LSq;

    invoke-direct {v4, v0}, LSq;-><init>(Landroid/graphics/Shader;)V

    move-object/from16 v39, v4

    goto :goto_18

    :cond_23
    new-instance v0, LAX1;

    iget v4, v4, LH9;->b:I

    invoke-static {v4}, LyB2;->e(I)J

    move-result-wide v9

    invoke-direct {v0, v9, v10}, LAX1;-><init>(J)V

    move-object/from16 v39, v0

    goto :goto_18

    :cond_24
    const/16 v39, 0x0

    :goto_18
    iget-object v0, v6, LH9;->c:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Shader;

    if-eqz v0, :cond_25

    goto :goto_19

    :cond_25
    iget v4, v6, LH9;->b:I

    if-eqz v4, :cond_27

    :goto_19
    if-eqz v0, :cond_26

    new-instance v4, LSq;

    invoke-direct {v4, v0}, LSq;-><init>(Landroid/graphics/Shader;)V

    :goto_1a
    move-object/from16 v41, v4

    goto :goto_1b

    :cond_26
    new-instance v4, LAX1;

    iget v0, v6, LH9;->b:I

    invoke-static {v0}, LyB2;->e(I)J

    move-result-wide v8

    invoke-direct {v4, v8, v9}, LAX1;-><init>(J)V

    goto :goto_1a

    :cond_27
    const/16 v41, 0x0

    :goto_1b
    if-nez v16, :cond_28

    const/16 v38, 0x0

    goto :goto_1c

    :cond_28
    const/16 v38, 0x1

    :goto_1c
    iget-boolean v0, v7, LSr0;->k:Z

    if-eqz v0, :cond_29

    const-string v0, "ImageVector.Builder is single use, create a new instance to create a new ImageVector"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_29
    iget-object v0, v7, LSr0;->i:Ljava/util/ArrayList;

    const/4 v8, 0x1

    invoke-static {v8, v0}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRr0;

    iget-object v0, v0, LRr0;->j:Ljava/util/ArrayList;

    new-instance v35, Llm2;

    invoke-direct/range {v35 .. v49}, Llm2;-><init>(Ljava/lang/String;Ljava/util/List;ILRq;FLRq;FFIIFFFF)V

    move-object/from16 v4, v35

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v33, v15

    move/from16 v10, v34

    const/4 v8, 0x1

    goto/16 :goto_a

    :cond_2a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "No path data available"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2b
    move/from16 v34, v10

    const/16 v13, 0x9

    const/16 v27, 0x2

    const/16 v29, -0x1

    const/16 v33, 0x3

    const-string v4, "clip-path"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2c

    const/4 v8, 0x1

    goto :goto_21

    :cond_2c
    sget-object v0, LC90;->d:[I

    invoke-static {v3, v1, v12, v0}, LyB2;->P(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v4

    invoke-virtual {v14, v4}, Lpb;->b(I)V

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v4

    invoke-virtual {v14, v4}, Lpb;->b(I)V

    if-nez v8, :cond_2d

    move-object/from16 v36, v15

    :goto_1d
    const/4 v8, 0x1

    goto :goto_1e

    :cond_2d
    move-object/from16 v36, v8

    goto :goto_1d

    :goto_1e
    invoke-virtual {v0, v8}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v9

    invoke-virtual {v14, v9}, Lpb;->b(I)V

    if-nez v4, :cond_2e

    sget v4, Ljm2;->a:I

    :goto_1f
    move-object/from16 v44, v25

    goto :goto_20

    :cond_2e
    invoke-static {v6, v4}, Lty2;->h(Lty2;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v25

    goto :goto_1f

    :goto_20
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    iget-boolean v0, v7, LSr0;->k:Z

    if-eqz v0, :cond_2f

    const-string v0, "ImageVector.Builder is single use, create a new instance to create a new ImageVector"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_2f
    new-instance v35, LRr0;

    const/16 v45, 0x200

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/high16 v40, 0x3f800000    # 1.0f

    const/high16 v41, 0x3f800000    # 1.0f

    const/16 v42, 0x0

    const/16 v43, 0x0

    invoke-direct/range {v35 .. v45}, LRr0;-><init>(Ljava/lang/String;FFFFFFFLjava/util/List;I)V

    move-object/from16 v0, v35

    iget-object v4, v7, LSr0;->i:Ljava/util/ArrayList;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v34, 0x1

    goto :goto_22

    :cond_30
    move/from16 v34, v10

    goto/16 :goto_b

    :goto_21
    move/from16 v10, v34

    :goto_22
    invoke-interface/range {v31 .. v31}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move v6, v8

    move v8, v13

    move-object/from16 v0, v31

    move/from16 v4, v32

    move/from16 v9, v33

    goto/16 :goto_7

    :goto_23
    iget v0, v14, Lpb;->b:I

    or-int v0, v32, v0

    new-instance v12, LUr0;

    invoke-virtual {v7}, LSr0;->b()LTr0;

    move-result-object v1

    invoke-direct {v12, v1, v0}, LUr0;-><init>(LTr0;I)V

    iget-object v0, v5, LWr0;->a:Ljava/util/HashMap;

    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, v12}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v11, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_24

    :cond_31
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15}, Landroid/content/res/TypedArray;->getPositionDescription()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "<VectorGraphic> tag requires viewportHeight > 0"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_32
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15}, Landroid/content/res/TypedArray;->getPositionDescription()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "<VectorGraphic> tag requires viewportWidth > 0"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_33
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_34
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    const-string v1, "No start tag found"

    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_35
    :goto_24
    iget-object v0, v12, LUr0;->a:LTr0;

    invoke-static {v0, v2}, LFB1;->y0(LTr0;LXB;)Landroidx/compose/ui/graphics/vector/VectorPainter;

    move-result-object v0

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    return-object v0

    :cond_36
    move v8, v6

    const v5, -0x69992078

    invoke-virtual {v2, v5}, LfC;->Y(I)V

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    invoke-virtual {v2, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    and-int/lit8 v6, p2, 0xe

    const/16 v28, 0x6

    xor-int/lit8 v6, v6, 0x6

    const/4 v9, 0x4

    if-le v6, v9, :cond_37

    invoke-virtual {v2, v0}, LfC;->d(I)Z

    move-result v6

    if-nez v6, :cond_38

    :cond_37
    and-int/lit8 v6, p2, 0x6

    if-ne v6, v9, :cond_39

    :cond_38
    move v6, v8

    goto :goto_25

    :cond_39
    const/4 v6, 0x0

    :goto_25
    or-int/2addr v5, v6

    invoke-virtual {v2, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v5

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_3a

    sget-object v1, LWB;->a:LZ81;

    if-ne v5, v1, :cond_3b

    :cond_3a
    const/4 v1, 0x0

    :try_start_1
    invoke-virtual {v3, v0, v1}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    new-instance v5, LG9;

    invoke-direct {v5, v0}, LG9;-><init>(Landroid/graphics/Bitmap;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    invoke-virtual {v2, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3b
    check-cast v5, LXq0;

    new-instance v0, Landroidx/compose/ui/graphics/painter/BitmapPainter;

    move-object v1, v5

    check-cast v1, LG9;

    iget-object v3, v1, LG9;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    iget-object v1, v1, LG9;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    int-to-long v3, v3

    const/16 v6, 0x20

    shl-long/2addr v3, v6

    int-to-long v6, v1

    const-wide v8, 0xffffffffL

    and-long/2addr v6, v8

    or-long/2addr v3, v6

    invoke-direct {v0, v5, v3, v4}, Landroidx/compose/ui/graphics/painter/BitmapPainter;-><init>(LXq0;J)V

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, LfC;->p(Z)V

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Landroidx/compose/ui/res/ResourceResolutionException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Error attempting to load resource: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :goto_26
    monitor-exit v4

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static G(Landroid/content/Context;ILsa1;)Z
    .locals 6

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p2, Lsa1;->a:Ljava/lang/String;

    new-instance v1, LRa1;

    invoke-direct {v1, p0}, LRa1;-><init>(Landroid/content/Context;)V

    iget-object v2, v1, LRa1;->b:Landroid/app/NotificationManager;

    invoke-virtual {v2}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    move-result v2

    const-string v3, "NotificationHelper"

    if-nez v2, :cond_0

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p2, "Notifications disabled \u2014 skipping notificationId="

    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v3, p0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p0, 0x0

    return p0

    :cond_0
    new-instance v2, LV91;

    invoke-direct {v2, p0, v0}, LV91;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iget p0, p2, Lsa1;->d:I

    iget-object v4, v2, LV91;->w:Landroid/app/Notification;

    iput p0, v4, Landroid/app/Notification;->icon:I

    iget-object p0, p2, Lsa1;->b:Ljava/lang/String;

    invoke-static {p0}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    iput-object p0, v2, LV91;->e:Ljava/lang/CharSequence;

    iget-object p0, p2, Lsa1;->c:Ljava/lang/String;

    invoke-static {p0}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    iput-object v4, v2, LV91;->f:Ljava/lang/CharSequence;

    new-instance v4, LT91;

    const/4 v5, 0x0

    invoke-direct {v4, v5}, LT91;-><init>(I)V

    invoke-static {p0}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    iput-object p0, v4, LT91;->f:Ljava/lang/Object;

    invoke-virtual {v2, v4}, LV91;->f(LW91;)V

    const/16 p0, 0x10

    const/4 v4, 0x1

    invoke-virtual {v2, p0, v4}, LV91;->d(IZ)V

    iget p0, p2, Lsa1;->e:I

    iput p0, v2, LV91;->j:I

    iget-object p0, p2, Lsa1;->f:Landroid/app/PendingIntent;

    iput-object p0, v2, LV91;->g:Landroid/app/PendingIntent;

    invoke-virtual {v2}, LV91;->a()Landroid/app/Notification;

    move-result-object p0

    const-string p2, "build(...)"

    invoke-static {p0, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, p1, p0}, LRa1;->a(ILandroid/app/Notification;)V

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p2, "Notification posted \u2014 id="

    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " channel="

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v3, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return v4
.end method

.method public static final H(Lcom/facebook/react/bridge/WritableArray;Ljava/lang/Object;)V
    .locals 2

    if-eqz p1, :cond_8

    instance-of v0, p1, LTi2;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, Lcom/facebook/react/bridge/ReadableArray;

    if-eqz v0, :cond_1

    check-cast p1, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/WritableArray;->pushArray(Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :cond_1
    instance-of v0, p1, Lcom/facebook/react/bridge/ReadableMap;

    if-eqz v0, :cond_2

    check-cast p1, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :cond_2
    instance-of v0, p1, Ljava/lang/String;

    if-eqz v0, :cond_3

    check-cast p1, Ljava/lang/String;

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/WritableArray;->pushString(Ljava/lang/String;)V

    return-void

    :cond_3
    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_4

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/WritableArray;->pushInt(I)V

    return-void

    :cond_4
    instance-of v0, p1, Ljava/lang/Long;

    if-eqz v0, :cond_5

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-interface {p0, v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushLong(J)V

    return-void

    :cond_5
    instance-of v0, p1, Ljava/lang/Number;

    if-eqz v0, :cond_6

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-interface {p0, v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushDouble(D)V

    return-void

    :cond_6
    instance-of v0, p1, Ljava/lang/Boolean;

    if-eqz v0, :cond_7

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/WritableArray;->pushBoolean(Z)V

    return-void

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    const-string v0, "Could not put \'"

    const-string v1, "\' to WritableArray"

    invoke-static {v0, v1, p1}, LMm1;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    :goto_0
    invoke-interface {p0}, Lcom/facebook/react/bridge/WritableArray;->pushNull()V

    return-void
.end method

.method public static final I(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_8

    instance-of v0, p2, LTi2;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p2, Lcom/facebook/react/bridge/ReadableArray;

    if-eqz v0, :cond_1

    check-cast p2, Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {p0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :cond_1
    instance-of v0, p2, Lcom/facebook/react/bridge/ReadableMap;

    if-eqz v0, :cond_2

    check-cast p2, Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {p0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void

    :cond_2
    instance-of v0, p2, Ljava/lang/String;

    if-eqz v0, :cond_3

    check-cast p2, Ljava/lang/String;

    invoke-interface {p0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_3
    instance-of v0, p2, Ljava/lang/Integer;

    if-eqz v0, :cond_4

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-interface {p0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    return-void

    :cond_4
    instance-of v0, p2, Ljava/lang/Long;

    if-eqz v0, :cond_5

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-interface {p0, p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putLong(Ljava/lang/String;J)V

    return-void

    :cond_5
    instance-of v0, p2, Ljava/lang/Number;

    if-eqz v0, :cond_6

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-interface {p0, p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-void

    :cond_6
    instance-of v0, p2, Ljava/lang/Boolean;

    if-eqz v0, :cond_7

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-interface {p0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    return-void

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    const-string p2, "Could not put \'"

    const-string v0, "\' to WritableMap"

    invoke-static {p2, v0, p1}, LMm1;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    :goto_0
    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    return-void
.end method

.method public static J(Ljava/util/Map;Ljava/util/Map;)V
    .locals 4

    if-eqz p0, :cond_3

    if-eqz p1, :cond_3

    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-static {v0}, LCg2;->b0(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-static {v2}, LCg2;->b0(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    instance-of v3, v2, Ljava/util/HashMap;

    if-nez v3, :cond_1

    new-instance v3, Ljava/util/HashMap;

    check-cast v2, Ljava/util/Map;

    invoke-direct {v3, v2}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-static {v3}, LCg2;->m(Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v2

    invoke-interface {p0, v1, v2}, Ljava/util/Map;->replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v2, v3

    :cond_1
    invoke-static {v2}, LCg2;->m(Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LCg2;->m(Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    invoke-static {v1, v0}, LYI;->J(Ljava/util/Map;Ljava/util/Map;)V

    goto :goto_0

    :cond_2
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    :goto_1
    return-void
.end method

.method public static final K(Lnu;LyF;Z)V
    .locals 2

    sget-object v0, Lnu;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Lnu;->e(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Lnu;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :goto_0
    if-eqz p2, :cond_6

    const-string p2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LDU;

    iget-object p2, p1, LDU;->e:LAF;

    iget-object p1, p1, LDU;->g:Ljava/lang/Object;

    invoke-interface {p2}, LyF;->getContext()LHG;

    move-result-object v0

    invoke-static {v0, p1}, LHP;->V(LHG;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object v1, LHP;->i:LpV;

    if-eq p1, v1, :cond_1

    invoke-static {p2, v0, p1}, LK8;->E0(LyF;LHG;Ljava/lang/Object;)LMi2;

    move-result-object v1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    :try_start_0
    invoke-interface {p2, p0}, LyF;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, LMi2;->k0()Z

    move-result p0

    if-eqz p0, :cond_2

    goto :goto_2

    :cond_2
    return-void

    :cond_3
    :goto_2
    invoke-static {v0, p1}, LHP;->O(LHG;Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p0

    if-eqz v1, :cond_4

    invoke-virtual {v1}, LMi2;->k0()Z

    move-result p2

    if-eqz p2, :cond_5

    :cond_4
    invoke-static {v0, p1}, LHP;->O(LHG;Ljava/lang/Object;)V

    :cond_5
    throw p0

    :cond_6
    invoke-interface {p1, p0}, LyF;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method

.method public static L(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 8

    invoke-static {p0}, Lqg0;->i(Landroid/graphics/Bitmap;)Landroid/graphics/Gainmap;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lqg0;->h(Landroid/graphics/Gainmap;)Landroid/graphics/Bitmap;

    move-result-object v2

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v2

    sget-object v3, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    if-ne v2, v3, :cond_2

    sget-object v2, Lqh0;->a:Landroid/graphics/ColorMatrixColorFilter;

    invoke-static {v0}, Lqg0;->h(Landroid/graphics/Gainmap;)Landroid/graphics/Bitmap;

    move-result-object v2

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v4

    if-eq v4, v3, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v4

    const/4 v5, 0x1

    if-ne v4, v3, :cond_1

    move v3, v5

    goto :goto_0

    :cond_1
    move v3, v1

    :goto_0
    const-string v4, ""

    invoke-static {v3, v4}, LH02;->n(ZLjava/lang/String;)V

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v3, v4, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    new-instance v4, Landroid/graphics/Canvas;

    invoke-direct {v4, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    new-instance v6, Landroid/graphics/Paint;

    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    sget-object v7, Lqh0;->a:Landroid/graphics/ColorMatrixColorFilter;

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    const/4 v7, 0x0

    invoke-virtual {v4, v2, v7, v7, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    const/4 v2, 0x0

    invoke-virtual {v4, v2}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    invoke-static {v3}, Lqg0;->t(Landroid/graphics/Bitmap;)Landroid/graphics/Gainmap;

    move-result-object v2

    invoke-static {v0}, Lqg0;->z(Landroid/graphics/Gainmap;)[F

    move-result-object v3

    aget v4, v3, v1

    aget v6, v3, v5

    const/4 v7, 0x2

    aget v3, v3, v7

    invoke-static {v2, v4, v6, v3}, Lqg0;->A(Landroid/graphics/Gainmap;FFF)V

    invoke-static {v0}, Lqg0;->B(Landroid/graphics/Gainmap;)[F

    move-result-object v3

    aget v4, v3, v1

    aget v6, v3, v5

    aget v3, v3, v7

    invoke-static {v2, v4, v6, v3}, Lqg0;->C(Landroid/graphics/Gainmap;FFF)V

    invoke-static {v0}, Lqg0;->D(Landroid/graphics/Gainmap;)[F

    move-result-object v3

    aget v4, v3, v1

    aget v6, v3, v5

    aget v3, v3, v7

    invoke-static {v2, v4, v6, v3}, Lqg0;->w(Landroid/graphics/Gainmap;FFF)V

    invoke-static {v0}, Lqg0;->q(Landroid/graphics/Gainmap;)[F

    move-result-object v3

    aget v4, v3, v1

    aget v6, v3, v5

    aget v3, v3, v7

    invoke-static {v2, v4, v6, v3}, Lqg0;->y(Landroid/graphics/Gainmap;FFF)V

    invoke-static {v0}, Lqg0;->x(Landroid/graphics/Gainmap;)[F

    move-result-object v3

    aget v4, v3, v1

    aget v5, v3, v5

    aget v3, v3, v7

    invoke-static {v2, v4, v5, v3}, Lqg0;->o(Landroid/graphics/Gainmap;FFF)V

    invoke-static {v0}, Lqg0;->a(Landroid/graphics/Gainmap;)F

    move-result v3

    invoke-static {v2, v3}, Lqg0;->n(Landroid/graphics/Gainmap;F)V

    invoke-static {v0}, Lqg0;->r(Landroid/graphics/Gainmap;)F

    move-result v0

    invoke-static {v2, v0}, Lqg0;->v(Landroid/graphics/Gainmap;F)V

    move-object v0, v2

    :goto_1
    invoke-static {p0, v0}, Lqg0;->m(Landroid/graphics/Bitmap;Landroid/graphics/Gainmap;)V

    :cond_2
    sget-object v0, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    invoke-virtual {p0, v0, v1}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static final M(Lh11;LhL1;Lg82;Lh82;LbG;)Lh11;
    .locals 1

    new-instance v0, Ls72;

    invoke-direct {v0, p1, p2, p3, p4}, Ls72;-><init>(LhL1;Lg82;Lh82;LbG;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static N(LO22;LW22;Landroidx/media3/common/util/Consumer;)V
    .locals 12

    iget-wide v0, p1, LW22;->b:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v0, v2

    const/4 v5, 0x0

    if-nez v4, :cond_0

    move v4, v5

    goto :goto_0

    :cond_0
    invoke-interface {p0, v0, v1}, LO22;->a(J)I

    move-result v4

    const/4 v6, -0x1

    if-ne v4, v6, :cond_1

    invoke-interface {p0}, LO22;->d()I

    move-result v4

    :cond_1
    if-lez v4, :cond_2

    add-int/lit8 v6, v4, -0x1

    invoke-interface {p0, v6}, LO22;->c(I)J

    move-result-wide v6

    cmp-long v6, v6, v0

    if-nez v6, :cond_2

    add-int/lit8 v4, v4, -0x1

    :cond_2
    :goto_0
    cmp-long v2, v0, v2

    if-eqz v2, :cond_3

    invoke-interface {p0}, LO22;->d()I

    move-result v2

    if-ge v4, v2, :cond_3

    invoke-interface {p0, v0, v1}, LO22;->b(J)Ljava/util/List;

    move-result-object v7

    invoke-interface {p0, v4}, LO22;->c(I)J

    move-result-wide v2

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_3

    iget-wide v8, p1, LW22;->b:J

    cmp-long v6, v8, v2

    if-gez v6, :cond_3

    new-instance v6, LUH;

    sub-long v10, v2, v8

    invoke-direct/range {v6 .. v11}, LUH;-><init>(Ljava/util/List;JJ)V

    invoke-interface {p2, v6}, Landroidx/media3/common/util/Consumer;->accept(Ljava/lang/Object;)V

    const/4 v2, 0x1

    goto :goto_1

    :cond_3
    move v2, v5

    :goto_1
    move v3, v4

    :goto_2
    invoke-interface {p0}, LO22;->d()I

    move-result v6

    if-ge v3, v6, :cond_4

    invoke-static {p0, v3, p2}, LYI;->E(LO22;ILandroidx/media3/common/util/Consumer;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_4
    iget-boolean p1, p1, LW22;->a:Z

    if-eqz p1, :cond_7

    if-eqz v2, :cond_5

    add-int/lit8 v4, v4, -0x1

    :cond_5
    :goto_3
    if-ge v5, v4, :cond_6

    invoke-static {p0, v5, p2}, LYI;->E(LO22;ILandroidx/media3/common/util/Consumer;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_6
    if-eqz v2, :cond_7

    new-instance v6, LUH;

    invoke-interface {p0, v0, v1}, LO22;->b(J)Ljava/util/List;

    move-result-object v7

    invoke-interface {p0, v4}, LO22;->c(I)J

    move-result-wide v8

    invoke-interface {p0, v4}, LO22;->c(I)J

    move-result-wide p0

    sub-long v10, v0, p0

    invoke-direct/range {v6 .. v11}, LUH;-><init>(Ljava/util/List;JJ)V

    invoke-interface {p2, v6}, Landroidx/media3/common/util/Consumer;->accept(Ljava/lang/Object;)V

    :cond_7
    return-void
.end method

.method public static final O(Ljava/util/Collection;LX81;)Lcom/facebook/react/bridge/WritableArray;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LX81;->d()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1}, LY81;->s(Ljava/lang/Object;LX81;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, v1}, LYI;->H(Lcom/facebook/react/bridge/WritableArray;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static final P(Lkotlin/Pair;LX81;)Lcom/facebook/react/bridge/WritableArray;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LX81;->d()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    iget-object v1, p0, Lkotlin/Pair;->a:Ljava/lang/Object;

    invoke-static {v1, p1}, LY81;->s(Ljava/lang/Object;LX81;)Ljava/lang/Object;

    move-result-object v1

    iget-object p0, p0, Lkotlin/Pair;->b:Ljava/lang/Object;

    invoke-static {p0, p1}, LY81;->s(Ljava/lang/Object;LX81;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {v0, v1}, LYI;->H(Lcom/facebook/react/bridge/WritableArray;Ljava/lang/Object;)V

    invoke-static {v0, p0}, LYI;->H(Lcom/facebook/react/bridge/WritableArray;Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final Q([DLX81;)Lcom/facebook/react/bridge/WritableArray;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LX81;->d()Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    array-length v0, p0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-wide v2, p0, v1

    invoke-interface {p1, v2, v3}, Lcom/facebook/react/bridge/WritableArray;->pushDouble(D)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p1
.end method

.method public static final R([FLX81;)Lcom/facebook/react/bridge/WritableArray;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LX81;->d()Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    array-length v0, p0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget v2, p0, v1

    float-to-double v2, v2

    invoke-interface {p1, v2, v3}, Lcom/facebook/react/bridge/WritableArray;->pushDouble(D)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p1
.end method

.method public static final S([ILX81;)Lcom/facebook/react/bridge/WritableArray;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LX81;->d()Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    array-length v0, p0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget v2, p0, v1

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/WritableArray;->pushInt(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p1
.end method

.method public static final T([Ljava/lang/Object;LX81;)Lcom/facebook/react/bridge/WritableArray;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LX81;->d()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    array-length v1, p0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, p0, v2

    invoke-static {v3, p1}, LY81;->s(Ljava/lang/Object;LX81;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v0, v3}, LYI;->H(Lcom/facebook/react/bridge/WritableArray;Ljava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static final U([ZLX81;)Lcom/facebook/react/bridge/WritableArray;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LX81;->d()Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    array-length v0, p0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-boolean v2, p0, v1

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/WritableArray;->pushBoolean(Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p1
.end method

.method public static final V(LXD1;LX81;)Lcom/facebook/react/bridge/WritableMap;
    .locals 8

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-static {v1}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-static {v1}, LCg2;->Q(LXD0;)Ljava/util/ArrayList;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LhF0;

    invoke-interface {v3}, LRD0;->getAnnotations()Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Ljava/lang/annotation/Annotation;

    instance-of v7, v7, Lexpo/modules/kotlin/records/Field;

    if-eqz v7, :cond_0

    goto :goto_1

    :cond_1
    move-object v5, v6

    :goto_1
    check-cast v5, Lexpo/modules/kotlin/records/Field;

    if-nez v5, :cond_2

    goto :goto_3

    :cond_2
    invoke-interface {v5}, Lexpo/modules/kotlin/records/Field;->key()Ljava/lang/String;

    move-result-object v4

    const-string v5, ""

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    move-object v6, v4

    :cond_3
    if-nez v6, :cond_4

    invoke-interface {v3}, LSD0;->getName()Ljava/lang/String;

    move-result-object v6

    :cond_4
    instance-of v4, v3, LNE0;

    const/4 v5, 0x1

    if-eqz v4, :cond_7

    invoke-static {v3}, LK8;->I(LqF0;)Ljava/lang/reflect/Field;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v4, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_5
    invoke-interface {v3}, LqF0;->getGetter()LaF0;

    move-result-object v4

    invoke-static {v4}, LK8;->J(LtE0;)Ljava/lang/reflect/Method;

    move-result-object v4

    if-eqz v4, :cond_6

    invoke-virtual {v4, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_6
    move-object v4, v3

    check-cast v4, LNE0;

    invoke-interface {v4}, LNE0;->getSetter()LCE0;

    move-result-object v4

    invoke-static {v4}, LK8;->J(LtE0;)Ljava/lang/reflect/Method;

    move-result-object v4

    if-eqz v4, :cond_9

    invoke-virtual {v4, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    goto :goto_2

    :cond_7
    invoke-static {v3}, LK8;->I(LqF0;)Ljava/lang/reflect/Field;

    move-result-object v4

    if-eqz v4, :cond_8

    invoke-virtual {v4, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_8
    invoke-interface {v3}, LqF0;->getGetter()LaF0;

    move-result-object v4

    invoke-static {v4}, LK8;->J(LtE0;)Ljava/lang/reflect/Method;

    move-result-object v4

    if-eqz v4, :cond_9

    invoke-virtual {v4, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_9
    :goto_2
    invoke-interface {v3, p0}, LhF0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3, p1}, LY81;->s(Ljava/lang/Object;LX81;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v0, v6, v3}, LYI;->I(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_3
    sget-object v3, LTi2;->a:LTi2;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_a
    return-object v0
.end method

.method public static final W(Landroid/os/Bundle;LX81;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3, p1}, LY81;->s(Ljava/lang/Object;LX81;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0, v2, v3}, LYI;->I(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static final X(Ljava/util/Map;LX81;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1}, LY81;->s(Ljava/lang/Object;LX81;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, v1}, LYI;->I(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static final Y(Ljava/lang/Enum;)Ljava/lang/Object;
    .locals 7

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-static {v0}, LCg2;->R(LXD0;)LtE0;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-interface {v0}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-interface {v0}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_6

    invoke-interface {v0}, LSD0;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVE0;

    check-cast v0, LYE0;

    invoke-virtual {v0}, LYE0;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    check-cast v1, LfE0;

    iget-object v1, v1, LfE0;->c:Ljava/lang/Object;

    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LcE0;

    invoke-virtual {v1}, LcE0;->a()Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LWD0;

    invoke-virtual {v5}, LWD0;->p()Lmt;

    move-result-object v6

    invoke-interface {v6}, Lkt;->I()LhK0;

    move-result-object v6

    if-eqz v6, :cond_2

    move v6, v3

    goto :goto_1

    :cond_2
    const/4 v6, 0x0

    :goto_1
    if-nez v6, :cond_1

    instance-of v5, v5, LhF0;

    if-eqz v5, :cond_1

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LhF0;

    invoke-interface {v3}, LSD0;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    goto :goto_2

    :cond_5
    const/4 v2, 0x0

    :goto_2
    const-string v0, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Enum<*>, *>"

    invoke-static {v2, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LhF0;

    invoke-interface {v2, p0}, LhF0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    const-string v1, "Enum \'"

    const-string v2, "\' cannot be used as return type (incompatible with JS)"

    invoke-static {v1, v2, p0}, LMm1;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot convert enum without the primary constructor to js value"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final Z(Ljava/util/Collection;)Ljava/util/ArrayList;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x2

    invoke-static {v2, v1}, LY81;->p(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static final a(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
    .locals 4

    check-cast p2, LfC;

    const v0, -0x3799f46e

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    const/4 v3, 0x1

    if-eq v1, v2, :cond_4

    move v1, v3

    goto :goto_3

    :cond_4
    const/4 v1, 0x0

    :goto_3
    and-int/2addr v0, v3

    invoke-virtual {p2, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p1, p0}, Luh0;->r(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    invoke-static {p2, v0}, LGz0;->q(LXB;Lh11;)V

    goto :goto_4

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    :goto_4
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_6

    new-instance v0, Lyd;

    const/4 v1, 0x1

    invoke-direct {v0, p1, p0, p3, v1}, Lyd;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final a0(Ljava/util/Map;)Ljava/util/Map;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x2

    invoke-static {v3, v1}, LY81;->p(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-static {v0}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public static b()Lk32;
    .locals 2

    new-instance v0, Lk32;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LaB0;-><init>(LZA0;)V

    return-object v0
.end method

.method public static final c(II[I)I
    .locals 3

    const-string v0, "array"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    add-int/lit8 p0, p0, -0x1

    const/4 v0, 0x0

    :goto_0
    if-gt v0, p0, :cond_2

    add-int v1, v0, p0

    ushr-int/lit8 v1, v1, 0x1

    aget v2, p2, v1

    if-ge v2, p1, :cond_0

    add-int/lit8 v0, v1, 0x1

    goto :goto_0

    :cond_0
    if-le v2, p1, :cond_1

    add-int/lit8 p0, v1, -0x1

    goto :goto_0

    :cond_1
    return v1

    :cond_2
    not-int p0, v0

    return p0
.end method

.method public static final d([JIJ)I
    .locals 4

    const-string v0, "array"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    add-int/lit8 p1, p1, -0x1

    const/4 v0, 0x0

    :goto_0
    if-gt v0, p1, :cond_2

    add-int v1, v0, p1

    ushr-int/lit8 v1, v1, 0x1

    aget-wide v2, p0, v1

    cmp-long v2, v2, p2

    if-gez v2, :cond_0

    add-int/lit8 v0, v1, 0x1

    goto :goto_0

    :cond_0
    if-lez v2, :cond_1

    add-int/lit8 p1, v1, -0x1

    goto :goto_0

    :cond_1
    return v1

    :cond_2
    not-int p0, v0

    return p0
.end method

.method public static final e(LyF;LA90;Lte0;LHe0;[Ly90;)Ljava/lang/Object;
    .locals 6

    new-instance v0, LhA;

    const/4 v1, 0x0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, LhA;-><init>(LyF;LA90;Lte0;LHe0;[Ly90;)V

    new-instance p1, LB90;

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object p2

    const/4 p3, 0x0

    invoke-direct {p1, p2, p0, p3}, LB90;-><init>(LHG;LyF;I)V

    const/4 p0, 0x1

    invoke-static {p1, p0, p1, v0}, LeM;->o0(LtM1;ZLtM1;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final f(Lpd;)Lpd;
    .locals 4

    invoke-virtual {p0}, Lpd;->c()Lpd;

    move-result-object v0

    invoke-virtual {v0}, Lpd;->b()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    invoke-virtual {p0, v2}, Lpd;->a(I)F

    move-result v3

    invoke-virtual {v0, v3, v2}, Lpd;->e(FI)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static final g()J
    .locals 2

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    move-result-wide v0

    return-wide v0
.end method

.method public static h(Ljava/io/InputStream;Landroid/graphics/BitmapFactory$Options;LjU;)Landroid/graphics/Bitmap;
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x0

    const/16 v2, 0x22

    if-ne v0, v2, :cond_6

    const/4 v3, 0x0

    if-eq v0, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    sget-object v2, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-eq v0, v2, :cond_1

    :goto_0
    move v0, v3

    goto :goto_1

    :cond_1
    sget-object v0, LGa2;->d:Lvy2;

    invoke-virtual {v0}, Lvy2;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    :goto_1
    if-eqz v0, :cond_6

    invoke-static {p2}, LYI;->v(LjU;)Z

    move-result p2

    if-eqz p2, :cond_6

    iget-object p2, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    sget-object v0, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-ne p2, v0, :cond_2

    const/4 v3, 0x1

    :cond_2
    const-string p2, ""

    invoke-static {v3, p2}, LH02;->n(ZLjava/lang/String;)V

    sget-object p2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    iput-object p2, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    :try_start_0
    invoke-static {p0, v1, p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez p0, :cond_4

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    :cond_3
    iput-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    return-object v1

    :cond_4
    :try_start_1
    invoke-static {p0}, LYI;->L(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    iput-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    return-object p2

    :catchall_0
    move-exception p2

    move-object v1, p0

    goto :goto_2

    :catchall_1
    move-exception p2

    :goto_2
    if-eqz v1, :cond_5

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    :cond_5
    sget-object p0, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    iput-object p0, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    throw p2

    :cond_6
    invoke-static {p0, v1, p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static final i(LA90;LAD1;ZLAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p3, LD90;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LD90;

    iget v1, v0, LD90;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LD90;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LD90;

    invoke-direct {v0, p3}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p3, v0, LD90;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LD90;->k:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v4, :cond_3

    if-ne v2, v3, :cond_2

    iget-boolean p2, v0, LD90;->i:Z

    iget-object p0, v0, LD90;->h:Ler;

    iget-object p1, v0, LD90;->g:LAD1;

    iget-object v2, v0, LD90;->f:LA90;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    move-object p3, p0

    move-object p0, v2

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_4

    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    iget-boolean p2, v0, LD90;->i:Z

    iget-object p0, v0, LD90;->h:Ler;

    iget-object p1, v0, LD90;->g:LAD1;

    iget-object v2, v0, LD90;->f:LA90;

    :try_start_1
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :cond_4
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    instance-of p3, p0, Lsa2;

    if-nez p3, :cond_9

    :try_start_2
    invoke-interface {p1}, LAD1;->iterator()Ler;

    move-result-object p3

    :goto_1
    iput-object p0, v0, LD90;->f:LA90;

    iput-object p1, v0, LD90;->g:LAD1;

    iput-object p3, v0, LD90;->h:Ler;

    iput-boolean p2, v0, LD90;->i:Z

    iput v4, v0, LD90;->k:I

    invoke-virtual {p3, v0}, Ler;->a(LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_5

    goto :goto_3

    :cond_5
    move-object v5, v2

    move-object v2, p0

    move-object p0, p3

    move-object p3, v5

    :goto_2
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-virtual {p0}, Ler;->c()Ljava/lang/Object;

    move-result-object p3

    iput-object v2, v0, LD90;->f:LA90;

    iput-object p1, v0, LD90;->g:LAD1;

    iput-object p0, v0, LD90;->h:Ler;

    iput-boolean p2, v0, LD90;->i:Z

    iput v3, v0, LD90;->k:I

    invoke-interface {v2, p3, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p3, v1, :cond_1

    :goto_3
    return-object v1

    :cond_6
    if-eqz p2, :cond_7

    const/4 p0, 0x0

    invoke-interface {p1, p0}, LAD1;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_7
    sget-object p0, LTi2;->a:LTi2;

    return-object p0

    :goto_4
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p3

    if-eqz p2, :cond_8

    invoke-static {p1, p0}, Laz0;->e(LAD1;Ljava/lang/Throwable;)V

    :cond_8
    throw p3

    :cond_9
    check-cast p0, Lsa2;

    iget-object p0, p0, Lsa2;->a:Ljava/lang/Throwable;

    throw p0
.end method

.method public static j(Landroid/content/Context;LpI1;I)Landroid/content/res/ColorStateList;
    .locals 2

    iget-object v0, p1, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/TypedArray;

    invoke-virtual {v0, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {v0, p0}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    invoke-virtual {p1, p2}, LpI1;->f(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    return-object p0
.end method

.method public static k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;
    .locals 1

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {v0, p0}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    return-object p0
.end method

.method public static l(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable;
    .locals 1

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {v0, p0}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    return-object p0
.end method

.method public static m(ILandroid/content/Context;)Ljava/lang/String;
    .locals 2

    if-nez p1, :cond_0

    const-string p0, ""

    return-object p0

    :cond_0
    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v0, 0x7

    if-eq p0, v0, :cond_1

    packed-switch p0, :pswitch_data_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unknown error code: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "BiometricUtils"

    invoke-static {v0, p0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    const p0, 0x7f1300ba

    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :pswitch_0
    const p0, 0x7f130105

    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :pswitch_1
    const p0, 0x7f130107

    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :pswitch_2
    const p0, 0x7f130108

    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    :pswitch_3
    const p0, 0x7f130106

    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    const p0, 0x7f130104

    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static n(Ljava/io/InputStream;)Ler0;
    .locals 12

    const-string v0, "is"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lfr0;->d:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lfr0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v0, Lfr0;->a:I

    new-array v2, v1, [B

    invoke-virtual {p0}, Ljava/io/InputStream;->markSupported()Z

    move-result v3

    if-eqz v3, :cond_0

    :try_start_0
    invoke-virtual {p0, v1}, Ljava/io/InputStream;->mark(I)V

    invoke-static {p0, v1, v2}, LR81;->P(Ljava/io/InputStream;I[B)I

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0}, Ljava/io/InputStream;->reset()V

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Ljava/io/InputStream;->reset()V

    throw v0

    :cond_0
    invoke-static {p0, v1, v2}, LR81;->P(Ljava/io/InputStream;I[B)I

    move-result v1

    :goto_0
    iget-object p0, v0, Lfr0;->b:LCO;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p0, 0x10

    const/4 v3, 0x2

    const/16 v4, 0x8

    const/16 v5, 0xc

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/16 v8, 0x14

    if-lt v1, v8, :cond_9

    sget-object v9, Lps2;->b:[B

    invoke-static {v2, v7, v9}, Lps2;->b([BI[B)Z

    move-result v10

    if-eqz v10, :cond_a

    sget-object v10, Lps2;->c:[B

    invoke-static {v2, v4, v10}, Lps2;->b([BI[B)Z

    move-result v11

    if-eqz v11, :cond_a

    if-lt v1, v8, :cond_8

    invoke-static {v2, v7, v9}, Lps2;->b([BI[B)Z

    move-result v9

    if-eqz v9, :cond_8

    invoke-static {v2, v4, v10}, Lps2;->b([BI[B)Z

    move-result v4

    if-eqz v4, :cond_8

    sget-object v4, Lps2;->d:[B

    invoke-static {v2, v5, v4}, Lps2;->b([BI[B)Z

    move-result v4

    if-eqz v4, :cond_1

    sget-object p0, LDO;->f:Ler0;

    goto/16 :goto_f

    :cond_1
    sget-object v4, Lps2;->e:[B

    invoke-static {v2, v5, v4}, Lps2;->b([BI[B)Z

    move-result v4

    if-eqz v4, :cond_2

    sget-object p0, LDO;->g:Ler0;

    goto/16 :goto_f

    :cond_2
    const/16 v4, 0x15

    if-lt v1, v4, :cond_7

    sget-object v1, Lps2;->f:[B

    invoke-static {v2, v5, v1}, Lps2;->b([BI[B)Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-static {v2, v5, v1}, Lps2;->b([BI[B)Z

    move-result v4

    aget-byte v9, v2, v8

    and-int/2addr v9, v3

    if-ne v9, v3, :cond_3

    move v3, v6

    goto :goto_1

    :cond_3
    move v3, v7

    :goto_1
    if-eqz v4, :cond_4

    if-eqz v3, :cond_4

    sget-object p0, LDO;->j:Ler0;

    goto/16 :goto_f

    :cond_4
    invoke-static {v2, v5, v1}, Lps2;->b([BI[B)Z

    move-result v1

    aget-byte v2, v2, v8

    and-int/2addr v2, p0

    if-ne v2, p0, :cond_5

    goto :goto_2

    :cond_5
    move v6, v7

    :goto_2
    if-eqz v1, :cond_6

    if-eqz v6, :cond_6

    sget-object p0, LDO;->i:Ler0;

    goto/16 :goto_f

    :cond_6
    sget-object p0, LDO;->h:Ler0;

    goto/16 :goto_f

    :cond_7
    sget-object p0, Ler0;->c:Ler0;

    goto/16 :goto_f

    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Check failed."

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_9
    sget-boolean v8, Lps2;->a:Z

    :cond_a
    sget-object v8, LCO;->b:[B

    const/4 v9, 0x3

    if-lt v1, v9, :cond_b

    invoke-static {v2, v8}, LZI;->R([B[B)Z

    move-result v8

    if-eqz v8, :cond_b

    sget-object p0, LDO;->a:Ler0;

    goto/16 :goto_f

    :cond_b
    sget-object v8, LCO;->d:[B

    if-lt v1, v4, :cond_c

    invoke-static {v2, v8}, LZI;->R([B[B)Z

    move-result v8

    if-eqz v8, :cond_c

    sget-object p0, LDO;->b:Ler0;

    goto/16 :goto_f

    :cond_c
    const/4 v8, 0x6

    if-ge v1, v8, :cond_d

    goto :goto_3

    :cond_d
    sget-object v8, LCO;->f:[B

    invoke-static {v2, v8}, LZI;->R([B[B)Z

    move-result v8

    if-nez v8, :cond_23

    sget-object v8, LCO;->g:[B

    invoke-static {v2, v8}, LZI;->R([B[B)Z

    move-result v8

    if-eqz v8, :cond_e

    goto/16 :goto_e

    :cond_e
    :goto_3
    sget-object v8, LCO;->h:[B

    array-length v10, v8

    if-ge v1, v10, :cond_f

    move v8, v7

    goto :goto_4

    :cond_f
    invoke-static {v2, v8}, LZI;->R([B[B)Z

    move-result v8

    :goto_4
    if-eqz v8, :cond_10

    sget-object p0, LDO;->d:Ler0;

    goto/16 :goto_f

    :cond_10
    sget-object v8, LCO;->j:[B

    array-length v10, v8

    if-ge v1, v10, :cond_11

    move v8, v7

    goto :goto_5

    :cond_11
    invoke-static {v2, v8}, LZI;->R([B[B)Z

    move-result v8

    :goto_5
    if-eqz v8, :cond_12

    sget-object p0, LDO;->e:Ler0;

    goto/16 :goto_f

    :cond_12
    const/4 v8, 0x4

    if-ge v1, v5, :cond_13

    goto :goto_7

    :cond_13
    array-length v10, v2

    if-ge v10, v8, :cond_14

    const/4 p0, -0x1

    goto :goto_6

    :cond_14
    aget-byte v10, v2, v7

    and-int/lit16 v10, v10, 0xff

    shl-int/lit8 v10, v10, 0x18

    aget-byte v11, v2, v6

    and-int/lit16 v11, v11, 0xff

    shl-int/lit8 p0, v11, 0x10

    or-int/2addr p0, v10

    aget-byte v3, v2, v3

    and-int/lit16 v3, v3, 0xff

    shl-int/2addr v3, v4

    or-int/2addr p0, v3

    aget-byte v3, v2, v9

    and-int/lit16 v3, v3, 0xff

    or-int/2addr p0, v3

    :goto_6
    if-ge p0, v4, :cond_15

    goto :goto_7

    :cond_15
    sget-object p0, LCO;->r:[B

    invoke-static {v2, v8, p0}, LZI;->C([BI[B)Z

    move-result p0

    if-nez p0, :cond_16

    :goto_7
    move p0, v7

    goto :goto_8

    :cond_16
    sget-object p0, LCO;->s:[B

    invoke-static {v2, v4, p0}, LZI;->C([BI[B)Z

    move-result p0

    :goto_8
    if-eqz p0, :cond_17

    sget-object p0, LDO;->n:Ler0;

    goto/16 :goto_f

    :cond_17
    if-ge v1, v5, :cond_18

    goto :goto_a

    :cond_18
    aget-byte p0, v2, v9

    if-ge p0, v4, :cond_19

    goto :goto_a

    :cond_19
    sget-object p0, LCO;->l:[B

    invoke-static {v2, v8, p0}, LZI;->C([BI[B)Z

    move-result p0

    if-nez p0, :cond_1a

    goto :goto_a

    :cond_1a
    sget-object p0, LCO;->m:[[B

    array-length v3, p0

    move v5, v7

    :goto_9
    if-ge v5, v3, :cond_1c

    aget-object v9, p0, v5

    invoke-static {v2, v4, v9}, LZI;->C([BI[B)Z

    move-result v9

    if-eqz v9, :cond_1b

    move p0, v6

    goto :goto_b

    :cond_1b
    add-int/lit8 v5, v5, 0x1

    goto :goto_9

    :cond_1c
    :goto_a
    move p0, v7

    :goto_b
    if-eqz p0, :cond_1d

    sget-object p0, LDO;->k:Ler0;

    goto :goto_f

    :cond_1d
    if-lt v1, v8, :cond_1e

    sget-object p0, LCO;->q:[B

    invoke-static {v2, p0}, LZI;->R([B[B)Z

    move-result p0

    if-eqz p0, :cond_1e

    move p0, v6

    goto :goto_c

    :cond_1e
    move p0, v7

    :goto_c
    if-eqz p0, :cond_1f

    sget-object p0, LDO;->m:Ler0;

    goto :goto_f

    :cond_1f
    sget p0, LCO;->p:I

    if-lt v1, p0, :cond_20

    sget-object p0, LCO;->n:[B

    invoke-static {v2, p0}, LZI;->R([B[B)Z

    move-result p0

    if-nez p0, :cond_21

    sget-object p0, LCO;->o:[B

    invoke-static {v2, p0}, LZI;->R([B[B)Z

    move-result p0

    if-eqz p0, :cond_20

    goto :goto_d

    :cond_20
    move v6, v7

    :cond_21
    :goto_d
    if-eqz v6, :cond_22

    sget-object p0, LDO;->l:Ler0;

    goto :goto_f

    :cond_22
    sget-object p0, Ler0;->c:Ler0;

    goto :goto_f

    :cond_23
    :goto_e
    sget-object p0, LDO;->c:Ler0;

    :goto_f
    sget-object v1, LDO;->m:Ler0;

    invoke-static {p0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_24

    iget-boolean v0, v0, Lfr0;->c:Z

    if-nez v0, :cond_24

    sget-object p0, Ler0;->c:Ler0;

    :cond_24
    sget-object v0, Ler0;->c:Ler0;

    if-eq p0, v0, :cond_25

    return-object p0

    :cond_25
    return-object v0
.end method

.method public static final o(III)I
    .locals 1

    if-lez p2, :cond_4

    if-lt p0, p1, :cond_0

    goto :goto_3

    :cond_0
    rem-int v0, p1, p2

    if-ltz v0, :cond_1

    goto :goto_0

    :cond_1
    add-int/2addr v0, p2

    :goto_0
    rem-int/2addr p0, p2

    if-ltz p0, :cond_2

    goto :goto_1

    :cond_2
    add-int/2addr p0, p2

    :goto_1
    sub-int/2addr v0, p0

    rem-int/2addr v0, p2

    if-ltz v0, :cond_3

    goto :goto_2

    :cond_3
    add-int/2addr v0, p2

    :goto_2
    sub-int/2addr p1, v0

    return p1

    :cond_4
    if-gez p2, :cond_9

    if-gt p0, p1, :cond_5

    :goto_3
    return p1

    :cond_5
    neg-int p2, p2

    rem-int/2addr p0, p2

    if-ltz p0, :cond_6

    goto :goto_4

    :cond_6
    add-int/2addr p0, p2

    :goto_4
    rem-int v0, p1, p2

    if-ltz v0, :cond_7

    goto :goto_5

    :cond_7
    add-int/2addr v0, p2

    :goto_5
    sub-int/2addr p0, v0

    rem-int/2addr p0, p2

    if-ltz p0, :cond_8

    goto :goto_6

    :cond_8
    add-int/2addr p0, p2

    :goto_6
    add-int/2addr p0, p1

    return p0

    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Step is zero."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static p(ILandroid/content/Context;)I
    .locals 3

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, LRv1;->y:[I

    invoke-virtual {p1, p0, v0}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p0

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    const/4 v1, 0x4

    invoke-virtual {p0, v1, v0}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    move-result v1

    const/4 v2, 0x2

    if-nez v1, :cond_1

    invoke-virtual {p0, v2, v0}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    move-result v1

    :cond_1
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    if-nez v1, :cond_2

    :goto_0
    const/4 p0, 0x0

    return p0

    :cond_2
    invoke-virtual {v0}, Landroid/util/TypedValue;->getComplexUnit()I

    move-result p0

    if-ne p0, v2, :cond_3

    iget p0, v0, Landroid/util/TypedValue;->data:I

    invoke-static {p0}, Landroid/util/TypedValue;->complexToFloat(I)F

    move-result p0

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0

    :cond_3
    iget p0, v0, Landroid/util/TypedValue;->data:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    invoke-static {p0, p1}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    move-result p0

    return p0
.end method

.method public static final q(LHG;Ljava/lang/Throwable;)V
    .locals 3

    instance-of v0, p1, Lkotlinx/coroutines/DispatchException;

    if-eqz v0, :cond_0

    check-cast p1, Lkotlinx/coroutines/DispatchException;

    iget-object p1, p1, Lkotlinx/coroutines/DispatchException;->a:Ljava/lang/Throwable;

    :cond_0
    :try_start_0
    sget-object v0, LLG;->a:LLG;

    invoke-interface {p0, v0}, LHG;->get(LGG;)LFG;

    move-result-object v0

    check-cast v0, LMG;

    if-eqz v0, :cond_1

    invoke-interface {v0, p0, p1}, LMG;->handleException(LHG;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_1
    invoke-static {p0, p1}, LLV1;->J(LHG;Ljava/lang/Throwable;)V

    return-void

    :goto_0
    if-ne p1, v0, :cond_2

    goto :goto_1

    :cond_2
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Exception while trying to handle coroutine exception"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v1, p1}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    move-object p1, v1

    :goto_1
    invoke-static {p0, p1}, LLV1;->J(LHG;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static final r(Lbo2;)Ljava/util/LinkedHashMap;
    .locals 4

    const-string v0, "resolver"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LIh2;->c:Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p0}, Lbo2;->x()Ljava/util/Collection;

    move-result-object p0

    invoke-direct {v1, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance p0, Lkotlin/Pair;

    const-string v2, "ViewManagerNames"

    invoke-direct {p0, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v2, Lkotlin/Pair;

    const-string v3, "LazyViewManagersEnabled"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {p0, v2}, [Lkotlin/Pair;

    move-result-object p0

    invoke-static {p0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p0

    invoke-static {v0, p0}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object p0

    return-object p0
.end method

.method public static final s(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;
    .locals 6

    const-string v0, "viewManagers"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LIh2;->c:Ljava/lang/Object;

    invoke-static {v0}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    sget-object v1, LIh2;->a:Ljava/lang/Object;

    sget-object v2, LIh2;->b:Ljava/lang/Object;

    if-eqz p1, :cond_0

    invoke-interface {p1, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_0
    if-eqz p2, :cond_1

    invoke-interface {p2, v2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/facebook/react/uimanager/ViewManager;

    invoke-virtual {v3}, Lcom/facebook/react/uimanager/ViewManager;->getName()Ljava/lang/String;

    move-result-object v4

    const-string v5, "getName(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3, p1, p2}, LYI;->t(Lcom/facebook/react/uimanager/ViewManager;Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_2

    invoke-interface {v0, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    const-string p0, "genericBubblingEventTypes"

    invoke-interface {v0, p0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p0, "genericDirectEventTypes"

    invoke-interface {v0, p0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public static final t(Lcom/facebook/react/uimanager/ViewManager;Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;
    .locals 4

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/ViewManager;->getExportedCustomBubblingEventTypeConstants()Ljava/util/Map;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-static {}, LZI;->t()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-static {}, LZI;->U()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-static {v1}, LYI;->A(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    :cond_0
    invoke-static {p1, v1}, LYI;->J(Ljava/util/Map;Ljava/util/Map;)V

    invoke-static {v1, v2}, LYI;->J(Ljava/util/Map;Ljava/util/Map;)V

    const-string p1, "bubblingEventTypes"

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/ViewManager;->getExportedCustomDirectEventTypeConstants()Ljava/util/Map;

    move-result-object p1

    invoke-virtual {p0}, Lcom/facebook/react/uimanager/ViewManager;->getName()Ljava/lang/String;

    move-result-object v1

    const-string v3, "getName(...)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_3

    invoke-static {}, LZI;->t()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {}, LZI;->U()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {p1}, LYI;->A(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    :cond_2
    invoke-static {p2, p1}, LYI;->J(Ljava/util/Map;Ljava/util/Map;)V

    invoke-static {p1, v2}, LYI;->J(Ljava/util/Map;Ljava/util/Map;)V

    const-string p2, "directEventTypes"

    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/ViewManager;->getExportedViewConstants()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_4

    const-string p2, "Constants"

    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/ViewManager;->getCommandsMap()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_5

    const-string p2, "Commands"

    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/ViewManager;->getNativeProps()Ljava/util/Map;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_6

    const-string p1, "NativeProps"

    invoke-interface {v0, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    return-object v0
.end method

.method public static u(Landroid/content/Context;)Z
    .locals 1

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    iget p0, p0, Landroid/content/res/Configuration;->fontScale:F

    const v0, 0x3fa66666    # 1.3f

    cmpl-float p0, p0, v0

    if-ltz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static v(LjU;)Z
    .locals 4

    const-string v0, "GlideBitmapFactory"

    const-string v1, "isLikelyToContainGainmap="

    const/4 v2, 0x2

    :try_start_0
    invoke-virtual {p0}, LjU;->q()Z

    move-result p0

    invoke-static {v0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v3

    if-eqz v3, :cond_0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    move-exception p0

    goto :goto_0

    :cond_0
    return p0

    :goto_0
    invoke-static {v0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "isLikelyToContainGainmap failed"

    invoke-static {v0, v1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static w(Lmt;Lte0;)LHF1;
    .locals 1

    if-eqz p1, :cond_0

    new-instance v0, LHF1;

    invoke-direct {v0, p0, p1}, LHF1;-><init>(Ljava/lang/Object;Lte0;)V

    return-object v0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Argument for @NotNull parameter \'initializer\' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static x(LjW1;ILjW1;ZZZ)Ljava/util/List;
    .locals 24

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    invoke-virtual/range {p0 .. p1}, LjW1;->u(I)I

    move-result v3

    add-int v4, v1, v3

    invoke-virtual/range {p0 .. p1}, LjW1;->f(I)I

    move-result v5

    invoke-virtual {v0, v4}, LjW1;->f(I)I

    move-result v6

    sub-int v7, v6, v5

    const/4 v9, 0x1

    if-ltz v1, :cond_0

    iget-object v10, v0, LjW1;->b:[I

    invoke-virtual/range {p0 .. p1}, LjW1;->r(I)I

    move-result v11

    mul-int/lit8 v11, v11, 0x5

    add-int/2addr v11, v9

    aget v10, v10, v11

    const/high16 v11, 0xc000000

    and-int/2addr v10, v11

    if-eqz v10, :cond_0

    move v10, v9

    goto :goto_0

    :cond_0
    const/4 v10, 0x0

    :goto_0
    invoke-virtual {v2, v3}, LjW1;->w(I)V

    iget v11, v2, LjW1;->t:I

    invoke-virtual {v2, v7, v11}, LjW1;->x(II)V

    iget v11, v0, LjW1;->g:I

    if-ge v11, v4, :cond_1

    invoke-virtual {v0, v4}, LjW1;->B(I)V

    :cond_1
    iget v11, v0, LjW1;->k:I

    if-ge v11, v6, :cond_2

    invoke-virtual {v0, v6, v4}, LjW1;->C(II)V

    :cond_2
    iget-object v6, v2, LjW1;->b:[I

    iget v11, v2, LjW1;->t:I

    iget-object v12, v0, LjW1;->b:[I

    mul-int/lit8 v13, v11, 0x5

    mul-int/lit8 v14, v1, 0x5

    mul-int/lit8 v15, v4, 0x5

    invoke-static {v13, v14, v15, v12, v6}, Lli;->g0(III[I[I)V

    iget-object v12, v2, LjW1;->c:[Ljava/lang/Object;

    iget v14, v2, LjW1;->i:I

    iget-object v15, v0, LjW1;->c:[Ljava/lang/Object;

    invoke-static {v15, v5, v12, v14, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v15, v2, LjW1;->v:I

    add-int/lit8 v16, v13, 0x2

    aput v15, v6, v16

    sub-int v16, v11, v1

    add-int v8, v11, v3

    invoke-virtual {v2, v11, v6}, LjW1;->g(I[I)I

    move-result v18

    sub-int v18, v14, v18

    move/from16 v19, v9

    iget v9, v2, LjW1;->m:I

    move/from16 v20, v9

    iget v9, v2, LjW1;->l:I

    array-length v12, v12

    move/from16 v21, v10

    move/from16 v10, v20

    move/from16 v20, v13

    move v13, v11

    :goto_1
    if-ge v13, v8, :cond_6

    if-eq v13, v11, :cond_3

    mul-int/lit8 v22, v13, 0x5

    add-int/lit8 v22, v22, 0x2

    aget v23, v6, v22

    add-int v23, v23, v16

    aput v23, v6, v22

    :cond_3
    invoke-virtual {v2, v13, v6}, LjW1;->g(I[I)I

    move-result v22

    move-object/from16 v23, v6

    add-int v6, v22, v18

    if-ge v10, v13, :cond_4

    move/from16 v22, v11

    const/4 v11, 0x0

    goto :goto_2

    :cond_4
    move/from16 v22, v11

    iget v11, v2, LjW1;->k:I

    :goto_2
    invoke-static {v6, v11, v9, v12}, LjW1;->i(IIII)I

    move-result v6

    mul-int/lit8 v11, v13, 0x5

    add-int/lit8 v11, v11, 0x4

    aput v6, v23, v11

    if-ne v13, v10, :cond_5

    add-int/lit8 v10, v10, 0x1

    :cond_5
    add-int/lit8 v13, v13, 0x1

    move/from16 v11, v22

    move-object/from16 v6, v23

    goto :goto_1

    :cond_6
    move-object/from16 v23, v6

    iput v10, v2, LjW1;->m:I

    iget-object v6, v0, LjW1;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, LjW1;->p()I

    move-result v9

    invoke-static {v6, v1, v9}, LiW1;->b(Ljava/util/ArrayList;II)I

    move-result v6

    iget-object v9, v0, LjW1;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, LjW1;->p()I

    move-result v10

    invoke-static {v9, v4, v10}, LiW1;->b(Ljava/util/ArrayList;II)I

    move-result v4

    if-ge v6, v4, :cond_8

    iget-object v9, v0, LjW1;->d:Ljava/util/ArrayList;

    new-instance v10, Ljava/util/ArrayList;

    sub-int v11, v4, v6

    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    move v11, v6

    :goto_3
    if-ge v11, v4, :cond_7

    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LP7;

    iget v13, v12, LP7;->a:I

    add-int v13, v13, v16

    iput v13, v12, LP7;->a:I

    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v11, v11, 0x1

    goto :goto_3

    :cond_7
    iget-object v11, v2, LjW1;->d:Ljava/util/ArrayList;

    iget v12, v2, LjW1;->t:I

    invoke-virtual {v2}, LjW1;->p()I

    move-result v13

    invoke-static {v11, v12, v13}, LiW1;->b(Ljava/util/ArrayList;II)I

    move-result v11

    iget-object v12, v2, LjW1;->d:Ljava/util/ArrayList;

    invoke-virtual {v12, v11, v10}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    invoke-virtual {v9, v6, v4}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->clear()V

    goto :goto_4

    :cond_8
    sget-object v10, Ls00;->a:Ls00;

    :goto_4
    move-object v4, v10

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_9

    iget-object v6, v0, LjW1;->e:Ljava/util/HashMap;

    iget-object v9, v2, LjW1;->e:Ljava/util/HashMap;

    if-eqz v6, :cond_9

    if-eqz v9, :cond_9

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v9, 0x0

    :goto_5
    if-ge v9, v4, :cond_9

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LP7;

    invoke-virtual {v6, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LNi0;

    add-int/lit8 v9, v9, 0x1

    goto :goto_5

    :cond_9
    iget v4, v2, LjW1;->v:I

    invoke-virtual {v2, v15}, LjW1;->O(I)LNi0;

    iget-object v4, v0, LjW1;->b:[I

    invoke-virtual {v0, v1, v4}, LjW1;->E(I[I)I

    move-result v4

    if-nez p5, :cond_a

    const/16 v17, 0x0

    goto :goto_7

    :cond_a
    if-eqz p3, :cond_e

    if-ltz v4, :cond_b

    move/from16 v17, v19

    goto :goto_6

    :cond_b
    const/16 v17, 0x0

    :goto_6
    if-eqz v17, :cond_c

    invoke-virtual {v0}, LjW1;->P()V

    iget v3, v0, LjW1;->t:I

    sub-int/2addr v4, v3

    invoke-virtual {v0, v4}, LjW1;->a(I)V

    invoke-virtual {v0}, LjW1;->P()V

    :cond_c
    iget v3, v0, LjW1;->t:I

    sub-int/2addr v1, v3

    invoke-virtual {v0, v1}, LjW1;->a(I)V

    invoke-virtual {v0}, LjW1;->H()Z

    move-result v1

    if-eqz v17, :cond_d

    invoke-virtual {v0}, LjW1;->M()V

    invoke-virtual {v0}, LjW1;->j()V

    invoke-virtual {v0}, LjW1;->M()V

    invoke-virtual {v0}, LjW1;->j()V

    :cond_d
    move/from16 v17, v1

    goto :goto_7

    :cond_e
    invoke-virtual {v0, v1, v3}, LjW1;->I(II)Z

    move-result v3

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v5, v7, v1}, LjW1;->J(III)V

    move/from16 v17, v3

    :goto_7
    if-eqz v17, :cond_f

    const-string v0, "Unexpectedly removed anchors"

    invoke-static {v0}, LgC;->a(Ljava/lang/String;)V

    :cond_f
    iget v0, v2, LjW1;->o:I

    add-int/lit8 v13, v20, 0x1

    aget v1, v23, v13

    const/high16 v3, 0x40000000    # 2.0f

    and-int/2addr v3, v1

    if-eqz v3, :cond_10

    move/from16 v9, v19

    goto :goto_8

    :cond_10
    const v3, 0x3ffffff

    and-int v9, v1, v3

    :goto_8
    add-int/2addr v0, v9

    iput v0, v2, LjW1;->o:I

    if-eqz p4, :cond_11

    iput v8, v2, LjW1;->t:I

    add-int/2addr v14, v7

    iput v14, v2, LjW1;->i:I

    :cond_11
    if-eqz v21, :cond_12

    invoke-virtual {v2, v15}, LjW1;->T(I)V

    :cond_12
    return-object v10
.end method

.method public static final varargs y([LR3;)Li31;
    .locals 3

    new-instance v0, Ljava/util/ArrayList;

    array-length v1, p0

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    array-length v1, p0

    const/4 v2, 0x0

    if-gtz v1, :cond_0

    new-array p0, v2, [Lkotlin/Pair;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Lkotlin/Pair;

    array-length v0, p0

    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Lkotlin/Pair;

    invoke-static {p0}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object p0

    new-instance v0, Li31;

    invoke-direct {v0, p0}, Li31;-><init>(Ljava/util/LinkedHashMap;)V

    return-object v0

    :cond_0
    aget-object p0, p0, v2

    const/4 p0, 0x0

    throw p0
.end method

.method public static final z(Landroid/view/ViewGroup;)Z
    .locals 5

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    const/4 v3, 0x1

    if-ge v1, v2, :cond_0

    move v2, v3

    goto :goto_1

    :cond_0
    move v2, v0

    :goto_1
    if-eqz v2, :cond_3

    add-int/lit8 v2, v1, 0x1

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_2

    const v4, 0x7f0a021d

    invoke-virtual {v1, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_1

    return v3

    :cond_1
    move v1, v2

    goto :goto_0

    :cond_2
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p0

    :cond_3
    return v0
.end method
