.class public final Lnp1;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# static fields
.field public static final A0:[F


# instance fields
.field public final A:Landroid/view/View;

.field public final B:Landroid/view/View;

.field public final C:Landroid/widget/TextView;

.field public final D:Landroid/widget/TextView;

.field public final E:LJa2;

.field public final F:Ljava/lang/StringBuilder;

.field public final G:Ljava/util/Formatter;

.field public final H:Landroidx/media3/common/Timeline$Period;

.field public final I:Landroidx/media3/common/Timeline$Window;

.field public final J:LoV0;

.field public final K:Landroid/graphics/drawable/Drawable;

.field public final L:Landroid/graphics/drawable/Drawable;

.field public final M:Landroid/graphics/drawable/Drawable;

.field public final N:Landroid/graphics/drawable/Drawable;

.field public final O:Landroid/graphics/drawable/Drawable;

.field public final P:Ljava/lang/String;

.field public final Q:Ljava/lang/String;

.field public final R:Ljava/lang/String;

.field public final S:Landroid/graphics/drawable/Drawable;

.field public final T:Landroid/graphics/drawable/Drawable;

.field public final U:F

.field public final V:F

.field public final W:Ljava/lang/String;

.field public final a:Lsp1;

.field public final a0:Ljava/lang/String;

.field public final b:Landroid/content/res/Resources;

.field public final b0:Landroid/graphics/drawable/Drawable;

.field public final c:Lap1;

.field public final c0:Landroid/graphics/drawable/Drawable;

.field public final d:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final d0:Ljava/lang/String;

.field public final e:Landroidx/recyclerview/widget/RecyclerView;

.field public final e0:Ljava/lang/String;

.field public final f:Lgp1;

.field public final f0:Landroid/graphics/drawable/Drawable;

.field public final g:Ldp1;

.field public final g0:Landroid/graphics/drawable/Drawable;

.field public final h:Lip1;

.field public final h0:Ljava/lang/String;

.field public final i:LZo1;

.field public final i0:Ljava/lang/String;

.field public final j:LaQ;

.field public j0:Landroidx/media3/common/Player;

.field public final k:Landroid/widget/PopupWindow;

.field public k0:Lbp1;

.field public final l:I

.field public l0:Z

.field public final m:Landroid/widget/ImageView;

.field public m0:Z

.field public final n:Landroid/widget/ImageView;

.field public n0:Z

.field public final o:Landroid/widget/ImageView;

.field public o0:Z

.field public final p:Landroid/view/View;

.field public p0:Z

.field public final q:Landroid/view/View;

.field public q0:Z

.field public final r:Landroid/widget/TextView;

.field public r0:I

.field public final s:Landroid/widget/TextView;

.field public s0:I

.field public final t:Landroid/widget/ImageView;

.field public t0:I

.field public final u:Landroid/widget/ImageView;

.field public u0:[J

.field public final v:Landroid/widget/ImageView;

.field public v0:[Z

.field public final w:Landroid/widget/ImageView;

.field public final w0:[J

.field public final x:Landroid/widget/ImageView;

.field public final x0:[Z

.field public final y:Landroid/widget/ImageView;

.field public y0:J

.field public final z:Landroid/view/View;

.field public z0:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "media3.ui"

    invoke-static {v0}, Landroidx/media3/common/MediaLibraryInfo;->registerModule(Ljava/lang/String;)V

    const/4 v0, 0x7

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, Lnp1;->A0:[F

    return-void

    :array_0
    .array-data 4
        0x3e800000    # 0.25f
        0x3f000000    # 0.5f
        0x3f400000    # 0.75f
        0x3f800000    # 1.0f
        0x3fa00000    # 1.25f
        0x3fc00000    # 1.5f
        0x40000000    # 2.0f
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 45

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-direct {v1, v2, v9, v10}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v11, 0x1

    iput-boolean v11, v1, Lnp1;->o0:Z

    const/16 v3, 0x1388

    iput v3, v1, Lnp1;->r0:I

    iput v10, v1, Lnp1;->t0:I

    const/16 v3, 0xc8

    iput v3, v1, Lnp1;->s0:I

    const/16 v3, 0x14

    const/16 v4, 0xc

    const v6, 0x7f0d015c

    const v7, 0x7f080131

    const v8, 0x7f080130

    const v12, 0x7f08012d

    const v13, 0x7f08013a

    const v14, 0x7f080132

    const v15, 0x7f08013b

    const v9, 0x7f08012c

    if-eqz v0, :cond_0

    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v5

    sget-object v11, LZv1;->c:[I

    invoke-virtual {v5, v0, v11, v10, v10}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v5

    const/4 v11, 0x6

    :try_start_0
    invoke-virtual {v5, v11, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    invoke-virtual {v5, v4, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v7

    const/16 v11, 0xb

    invoke-virtual {v5, v11, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    const/16 v11, 0xa

    invoke-virtual {v5, v11, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v12

    const/4 v11, 0x7

    invoke-virtual {v5, v11, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    const/16 v11, 0xf

    invoke-virtual {v5, v11, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v14

    invoke-virtual {v5, v3, v15}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v15

    const/16 v11, 0x9

    invoke-virtual {v5, v11, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v9

    const v4, 0x7f08012b

    const/16 v11, 0x8

    invoke-virtual {v5, v11, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    const/16 v11, 0x11

    const v3, 0x7f080134

    invoke-virtual {v5, v11, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    const/16 v11, 0x12

    const v10, 0x7f080135

    invoke-virtual {v5, v11, v10}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v10

    const/16 v11, 0x10

    move/from16 v17, v3

    const v3, 0x7f080133

    invoke-virtual {v5, v11, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    const/16 v11, 0x23

    move/from16 v18, v3

    const v3, 0x7f080139

    invoke-virtual {v5, v11, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    const/16 v11, 0x22

    move/from16 v19, v3

    const v3, 0x7f080138

    invoke-virtual {v5, v11, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    const/16 v11, 0x25

    move/from16 v20, v3

    const v3, 0x7f08013e

    invoke-virtual {v5, v11, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    const/16 v11, 0x24

    move/from16 v21, v3

    const v3, 0x7f08013d

    invoke-virtual {v5, v11, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    const/16 v11, 0x29

    move/from16 v22, v3

    const v3, 0x7f08013f

    invoke-virtual {v5, v11, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iget v11, v1, Lnp1;->r0:I

    move/from16 v23, v3

    const/16 v3, 0x20

    invoke-virtual {v5, v3, v11}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    iput v3, v1, Lnp1;->r0:I

    iget v3, v1, Lnp1;->t0:I

    const/16 v11, 0x13

    invoke-virtual {v5, v11, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    iput v3, v1, Lnp1;->t0:I

    const/16 v3, 0x1d

    const/4 v11, 0x1

    invoke-virtual {v5, v3, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    move/from16 v26, v3

    const/16 v3, 0x1a

    invoke-virtual {v5, v3, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    move/from16 v27, v3

    const/16 v3, 0x1c

    invoke-virtual {v5, v3, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    move/from16 v28, v3

    const/16 v3, 0x1b

    invoke-virtual {v5, v3, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    const/16 v11, 0x1e

    move/from16 v29, v3

    const/4 v3, 0x0

    invoke-virtual {v5, v11, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v11

    move/from16 v30, v4

    const/16 v4, 0x1f

    invoke-virtual {v5, v4, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    move/from16 v31, v4

    const/16 v4, 0x21

    invoke-virtual {v5, v4, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    iget v3, v1, Lnp1;->s0:I

    move/from16 v32, v4

    const/16 v4, 0x26

    invoke-virtual {v5, v4, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v1, v3}, Lnp1;->setTimeBarMinUpdateInterval(I)V

    const/4 v3, 0x2

    const/4 v4, 0x1

    invoke-virtual {v5, v3, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    move/from16 v35, v3

    move v4, v12

    move/from16 v33, v13

    move v3, v14

    move/from16 v13, v17

    move/from16 v12, v23

    move/from16 v17, v9

    move v14, v10

    move/from16 v9, v31

    move/from16 v10, v32

    :goto_0
    move/from16 v34, v15

    move/from16 v15, v18

    move/from16 v18, v19

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    throw v0

    :cond_0
    const v3, 0x7f08013f

    const v4, 0x7f08012b

    const v5, 0x7f080134

    const v10, 0x7f080135

    const v18, 0x7f080133

    const v19, 0x7f080139

    const v20, 0x7f080138

    const v21, 0x7f08013e

    const v22, 0x7f08013d

    move/from16 v30, v4

    move/from16 v17, v9

    move v4, v12

    move/from16 v33, v13

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/16 v26, 0x1

    const/16 v27, 0x1

    const/16 v28, 0x1

    const/16 v29, 0x1

    const/16 v35, 0x1

    move v12, v3

    move v13, v5

    move v3, v14

    move v14, v10

    const/4 v10, 0x0

    goto :goto_0

    :goto_1
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v5

    invoke-virtual {v5, v6, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    const/high16 v5, 0x40000

    invoke-virtual {v1, v5}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    new-instance v5, Lap1;

    invoke-direct {v5, v1}, Lap1;-><init>(Lnp1;)V

    iput-object v5, v1, Lnp1;->c:Lap1;

    new-instance v6, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v6}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v6, v1, Lnp1;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v6, Landroidx/media3/common/Timeline$Period;

    invoke-direct {v6}, Landroidx/media3/common/Timeline$Period;-><init>()V

    iput-object v6, v1, Lnp1;->H:Landroidx/media3/common/Timeline$Period;

    new-instance v6, Landroidx/media3/common/Timeline$Window;

    invoke-direct {v6}, Landroidx/media3/common/Timeline$Window;-><init>()V

    iput-object v6, v1, Lnp1;->I:Landroidx/media3/common/Timeline$Window;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v6, v1, Lnp1;->F:Ljava/lang/StringBuilder;

    move/from16 v19, v7

    new-instance v7, Ljava/util/Formatter;

    move/from16 v23, v8

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v8

    invoke-direct {v7, v6, v8}, Ljava/util/Formatter;-><init>(Ljava/lang/Appendable;Ljava/util/Locale;)V

    iput-object v7, v1, Lnp1;->G:Ljava/util/Formatter;

    const/4 v6, 0x0

    new-array v7, v6, [J

    iput-object v7, v1, Lnp1;->u0:[J

    new-array v7, v6, [Z

    iput-object v7, v1, Lnp1;->v0:[Z

    new-array v7, v6, [J

    iput-object v7, v1, Lnp1;->w0:[J

    new-array v7, v6, [Z

    iput-object v7, v1, Lnp1;->x0:[Z

    new-instance v6, LoV0;

    const/16 v7, 0x14

    invoke-direct {v6, v1, v7}, LoV0;-><init>(Ljava/lang/Object;I)V

    iput-object v6, v1, Lnp1;->J:LoV0;

    const v6, 0x7f0a0175

    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/TextView;

    iput-object v6, v1, Lnp1;->C:Landroid/widget/TextView;

    const v6, 0x7f0a0189

    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/TextView;

    iput-object v6, v1, Lnp1;->D:Landroid/widget/TextView;

    const v6, 0x7f0a0195

    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/ImageView;

    iput-object v6, v1, Lnp1;->w:Landroid/widget/ImageView;

    if-eqz v6, :cond_1

    invoke-virtual {v6, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_1
    const v7, 0x7f0a017b

    invoke-virtual {v1, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/ImageView;

    iput-object v7, v1, Lnp1;->x:Landroid/widget/ImageView;

    new-instance v8, Lpv;

    move-object/from16 v25, v6

    const/16 v6, 0xc

    invoke-direct {v8, v1, v6}, Lpv;-><init>(Ljava/lang/Object;I)V

    if-nez v7, :cond_2

    const/16 v6, 0x8

    goto :goto_2

    :cond_2
    const/16 v6, 0x8

    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v7, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :goto_2
    const v7, 0x7f0a0180

    invoke-virtual {v1, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/ImageView;

    iput-object v7, v1, Lnp1;->y:Landroid/widget/ImageView;

    new-instance v8, Lpv;

    const/16 v6, 0xc

    invoke-direct {v8, v1, v6}, Lpv;-><init>(Ljava/lang/Object;I)V

    if-nez v7, :cond_3

    goto :goto_3

    :cond_3
    const/16 v6, 0x8

    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v7, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :goto_3
    const v6, 0x7f0a0190

    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    iput-object v6, v1, Lnp1;->z:Landroid/view/View;

    if-eqz v6, :cond_4

    invoke-virtual {v6, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_4
    const v6, 0x7f0a0188

    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    iput-object v6, v1, Lnp1;->A:Landroid/view/View;

    if-eqz v6, :cond_5

    invoke-virtual {v6, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_5
    const v6, 0x7f0a016b

    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    iput-object v6, v1, Lnp1;->B:Landroid/view/View;

    if-eqz v6, :cond_6

    invoke-virtual {v6, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_6
    const v6, 0x7f0a018b

    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, LJa2;

    const v8, 0x7f0a018c

    invoke-virtual {v1, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v8

    if-eqz v7, :cond_7

    iput-object v7, v1, Lnp1;->E:LJa2;

    goto :goto_4

    :cond_7
    if-eqz v8, :cond_8

    new-instance v7, LYP;

    invoke-direct {v7, v2, v0}, LYP;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    invoke-virtual {v7, v6}, Landroid/view/View;->setId(I)V

    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-virtual {v7, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v8}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, v8}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v6

    invoke-virtual {v0, v8}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    invoke-virtual {v0, v7, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    iput-object v7, v1, Lnp1;->E:LJa2;

    goto :goto_4

    :cond_8
    const/4 v0, 0x0

    iput-object v0, v1, Lnp1;->E:LJa2;

    :goto_4
    iget-object v0, v1, Lnp1;->E:LJa2;

    if-eqz v0, :cond_9

    check-cast v0, LYP;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LYP;->x:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0, v5}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    :cond_9
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iput-object v0, v1, Lnp1;->b:Landroid/content/res/Resources;

    const v6, 0x7f0a0187

    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/ImageView;

    iput-object v6, v1, Lnp1;->o:Landroid/widget/ImageView;

    if-eqz v6, :cond_a

    invoke-virtual {v6, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_a
    const v6, 0x7f0a018a

    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/ImageView;

    iput-object v6, v1, Lnp1;->m:Landroid/widget/ImageView;

    if-eqz v6, :cond_b

    invoke-static {v2, v0, v3}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    invoke-virtual {v6, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v6, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_b
    const v3, 0x7f0a0181

    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/ImageView;

    iput-object v3, v1, Lnp1;->n:Landroid/widget/ImageView;

    if-eqz v3, :cond_c

    invoke-static {v2, v0, v4}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_c
    sget-object v4, LcI1;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v2}, Landroid/content/Context;->isRestricted()Z

    move-result v4

    if-eqz v4, :cond_d

    move/from16 v16, v17

    move/from16 v17, v11

    move/from16 v11, v16

    move-object/from16 v44, v3

    move-object/from16 v43, v6

    move/from16 v16, v9

    move/from16 v32, v10

    move/from16 v36, v18

    move/from16 v10, v19

    move/from16 v37, v20

    move/from16 v9, v23

    move-object/from16 v42, v25

    move/from16 v38, v26

    move/from16 v39, v27

    move/from16 v40, v28

    move/from16 v41, v29

    const/4 v3, 0x0

    move/from16 v20, v13

    move/from16 v19, v14

    move/from16 v18, v15

    move/from16 v14, v21

    move/from16 v13, v22

    move/from16 v21, v30

    move-object v15, v5

    goto :goto_5

    :cond_d
    new-instance v4, Landroid/util/TypedValue;

    invoke-direct {v4}, Landroid/util/TypedValue;-><init>()V

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v16, v3

    const/high16 v3, 0x7f090000

    move-object/from16 v24, v5

    const/4 v5, 0x0

    move-object/from16 v31, v6

    const/4 v6, 0x0

    move/from16 v32, v17

    move/from16 v17, v11

    move/from16 v11, v32

    move/from16 v32, v10

    move-object/from16 v44, v16

    move/from16 v36, v18

    move/from16 v10, v19

    move/from16 v37, v20

    move-object/from16 v42, v25

    move/from16 v38, v26

    move/from16 v39, v27

    move/from16 v40, v28

    move/from16 v41, v29

    move-object/from16 v43, v31

    move/from16 v16, v9

    move/from16 v20, v13

    move/from16 v19, v14

    move/from16 v18, v15

    move/from16 v14, v21

    move/from16 v13, v22

    move/from16 v9, v23

    move-object/from16 v15, v24

    move/from16 v21, v30

    invoke-static/range {v2 .. v8}, LcI1;->a(Landroid/content/Context;ILandroid/util/TypedValue;ILsh0;ZZ)Landroid/graphics/Typeface;

    move-result-object v3

    :goto_5
    const v4, 0x7f0a018e

    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/ImageView;

    const v5, 0x7f0a018f

    invoke-virtual {v1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    if-eqz v4, :cond_e

    move/from16 v6, v34

    invoke-static {v2, v0, v6}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iput-object v4, v1, Lnp1;->q:Landroid/view/View;

    const/4 v4, 0x0

    iput-object v4, v1, Lnp1;->s:Landroid/widget/TextView;

    goto :goto_6

    :cond_e
    const/4 v4, 0x0

    if-eqz v5, :cond_f

    invoke-virtual {v5, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    iput-object v5, v1, Lnp1;->s:Landroid/widget/TextView;

    iput-object v5, v1, Lnp1;->q:Landroid/view/View;

    goto :goto_6

    :cond_f
    iput-object v4, v1, Lnp1;->s:Landroid/widget/TextView;

    iput-object v4, v1, Lnp1;->q:Landroid/view/View;

    :goto_6
    iget-object v4, v1, Lnp1;->q:Landroid/view/View;

    if-eqz v4, :cond_10

    invoke-virtual {v4, v15}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_10
    const v4, 0x7f0a0179

    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/ImageView;

    const v5, 0x7f0a017a

    invoke-virtual {v1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    if-eqz v4, :cond_11

    move/from16 v6, v33

    invoke-static {v2, v0, v6}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    invoke-virtual {v4, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iput-object v4, v1, Lnp1;->p:Landroid/view/View;

    const/4 v4, 0x0

    iput-object v4, v1, Lnp1;->r:Landroid/widget/TextView;

    goto :goto_7

    :cond_11
    const/4 v4, 0x0

    if-eqz v5, :cond_12

    invoke-virtual {v5, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    iput-object v5, v1, Lnp1;->r:Landroid/widget/TextView;

    iput-object v5, v1, Lnp1;->p:Landroid/view/View;

    goto :goto_7

    :cond_12
    iput-object v4, v1, Lnp1;->r:Landroid/widget/TextView;

    iput-object v4, v1, Lnp1;->p:Landroid/view/View;

    :goto_7
    iget-object v3, v1, Lnp1;->p:Landroid/view/View;

    if-eqz v3, :cond_13

    invoke-virtual {v3, v15}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_13
    const v3, 0x7f0a018d

    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/ImageView;

    iput-object v3, v1, Lnp1;->t:Landroid/widget/ImageView;

    if-eqz v3, :cond_14

    invoke-virtual {v3, v15}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_14
    const v4, 0x7f0a0192

    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/ImageView;

    iput-object v4, v1, Lnp1;->u:Landroid/widget/ImageView;

    if-eqz v4, :cond_15

    invoke-virtual {v4, v15}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_15
    const v5, 0x7f0b000b

    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v5

    int-to-float v5, v5

    const/high16 v6, 0x42c80000    # 100.0f

    div-float/2addr v5, v6

    iput v5, v1, Lnp1;->U:F

    const v5, 0x7f0b000a

    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v5, v6

    iput v5, v1, Lnp1;->V:F

    const v5, 0x7f0a019a

    invoke-virtual {v1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/ImageView;

    iput-object v5, v1, Lnp1;->v:Landroid/widget/ImageView;

    if-eqz v5, :cond_16

    invoke-static {v2, v0, v12}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    const/4 v6, 0x0

    invoke-virtual {v1, v5, v6}, Lnp1;->k(Landroid/view/View;Z)V

    :cond_16
    new-instance v6, Lsp1;

    invoke-direct {v6, v1}, Lsp1;-><init>(Lnp1;)V

    iput-object v6, v1, Lnp1;->a:Lsp1;

    move/from16 v7, v35

    iput-boolean v7, v6, Lsp1;->C:Z

    const v7, 0x7f1300d3

    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v7

    const v8, 0x7f08013c

    invoke-static {v2, v0, v8}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v8

    const v12, 0x7f1300f4

    invoke-virtual {v0, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v12

    filled-new-array {v7, v12}, [Ljava/lang/String;

    move-result-object v7

    const v12, 0x7f080128

    invoke-static {v2, v0, v12}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v12

    filled-new-array {v8, v12}, [Landroid/graphics/drawable/Drawable;

    move-result-object v8

    new-instance v12, Lgp1;

    invoke-direct {v12, v1, v7, v8}, Lgp1;-><init>(Lnp1;[Ljava/lang/String;[Landroid/graphics/drawable/Drawable;)V

    iput-object v12, v1, Lnp1;->f:Lgp1;

    const v7, 0x7f0700ae

    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v7

    iput v7, v1, Lnp1;->l:I

    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v7

    const v8, 0x7f0d015e

    move-object/from16 p2, v3

    const/4 v3, 0x0

    invoke-virtual {v7, v8, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    iput-object v3, v1, Lnp1;->e:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v3, v12}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/j;)V

    new-instance v7, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    const/4 v8, 0x1

    invoke-direct {v7, v8}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    invoke-virtual {v3, v7}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/l;)V

    new-instance v7, Landroid/widget/PopupWindow;

    const/4 v12, -0x2

    invoke-direct {v7, v3, v12, v12, v8}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;IIZ)V

    iput-object v7, v1, Lnp1;->k:Landroid/widget/PopupWindow;

    sget v3, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v12, 0x17

    if-ge v3, v12, :cond_17

    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    const/4 v12, 0x0

    invoke-direct {v3, v12}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v7, v3}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_8

    :cond_17
    const/4 v12, 0x0

    :goto_8
    invoke-virtual {v7, v15}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    iput-boolean v8, v1, Lnp1;->z0:Z

    new-instance v3, LaQ;

    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-direct {v3, v7}, LaQ;-><init>(Landroid/content/res/Resources;)V

    iput-object v3, v1, Lnp1;->j:LaQ;

    invoke-static {v2, v0, v14}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->b0:Landroid/graphics/drawable/Drawable;

    invoke-static {v2, v0, v13}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->c0:Landroid/graphics/drawable/Drawable;

    const v3, 0x7f1300c8

    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lnp1;->d0:Ljava/lang/String;

    const v3, 0x7f1300c7

    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lnp1;->e0:Ljava/lang/String;

    new-instance v3, Lip1;

    invoke-direct {v3, v1}, Lip1;-><init>(Lnp1;)V

    iput-object v3, v1, Lnp1;->h:Lip1;

    new-instance v3, LZo1;

    invoke-direct {v3, v1}, LZo1;-><init>(Lnp1;)V

    iput-object v3, v1, Lnp1;->i:LZo1;

    new-instance v3, Ldp1;

    const v7, 0x7f030005

    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v7

    sget-object v8, Lnp1;->A0:[F

    invoke-direct {v3, v1, v7, v8}, Ldp1;-><init>(Lnp1;[Ljava/lang/String;[F)V

    iput-object v3, v1, Lnp1;->g:Ldp1;

    invoke-static {v2, v0, v10}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->K:Landroid/graphics/drawable/Drawable;

    invoke-static {v2, v0, v9}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->L:Landroid/graphics/drawable/Drawable;

    invoke-static {v2, v0, v11}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->f0:Landroid/graphics/drawable/Drawable;

    move/from16 v3, v21

    invoke-static {v2, v0, v3}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->g0:Landroid/graphics/drawable/Drawable;

    move/from16 v3, v20

    invoke-static {v2, v0, v3}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->M:Landroid/graphics/drawable/Drawable;

    move/from16 v10, v19

    invoke-static {v2, v0, v10}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->N:Landroid/graphics/drawable/Drawable;

    move/from16 v3, v18

    invoke-static {v2, v0, v3}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->O:Landroid/graphics/drawable/Drawable;

    move/from16 v3, v36

    invoke-static {v2, v0, v3}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    iput-object v3, v1, Lnp1;->S:Landroid/graphics/drawable/Drawable;

    move/from16 v3, v37

    invoke-static {v2, v0, v3}, Landroidx/media3/common/util/Util;->getDrawable(Landroid/content/Context;Landroid/content/res/Resources;I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    iput-object v2, v1, Lnp1;->T:Landroid/graphics/drawable/Drawable;

    const v2, 0x7f1300cc

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lnp1;->h0:Ljava/lang/String;

    const v2, 0x7f1300cb

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lnp1;->i0:Ljava/lang/String;

    const v2, 0x7f1300d6

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lnp1;->P:Ljava/lang/String;

    const v2, 0x7f1300d7

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lnp1;->Q:Ljava/lang/String;

    const v2, 0x7f1300d5

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lnp1;->R:Ljava/lang/String;

    const v2, 0x7f1300dd

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lnp1;->W:Ljava/lang/String;

    const v2, 0x7f1300dc

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Lnp1;->a0:Ljava/lang/String;

    const v0, 0x7f0a016d

    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    const/4 v8, 0x1

    invoke-virtual {v6, v0, v8}, Lsp1;->h(Landroid/view/View;Z)V

    iget-object v0, v1, Lnp1;->p:Landroid/view/View;

    move/from16 v2, v39

    invoke-virtual {v6, v0, v2}, Lsp1;->h(Landroid/view/View;Z)V

    iget-object v0, v1, Lnp1;->q:Landroid/view/View;

    move/from16 v2, v38

    invoke-virtual {v6, v0, v2}, Lsp1;->h(Landroid/view/View;Z)V

    move/from16 v0, v40

    move-object/from16 v2, v43

    invoke-virtual {v6, v2, v0}, Lsp1;->h(Landroid/view/View;Z)V

    move/from16 v0, v41

    move-object/from16 v3, v44

    invoke-virtual {v6, v3, v0}, Lsp1;->h(Landroid/view/View;Z)V

    move/from16 v11, v17

    invoke-virtual {v6, v4, v11}, Lsp1;->h(Landroid/view/View;Z)V

    move/from16 v0, v16

    move-object/from16 v2, v42

    invoke-virtual {v6, v2, v0}, Lsp1;->h(Landroid/view/View;Z)V

    move/from16 v0, v32

    invoke-virtual {v6, v5, v0}, Lsp1;->h(Landroid/view/View;Z)V

    iget v0, v1, Lnp1;->t0:I

    if-eqz v0, :cond_18

    move v10, v8

    :goto_9
    move-object/from16 v3, p2

    goto :goto_a

    :cond_18
    move v10, v12

    goto :goto_9

    :goto_a
    invoke-virtual {v6, v3, v10}, Lsp1;->h(Landroid/view/View;Z)V

    new-instance v0, LIu;

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LIu;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    return-void
.end method

.method public static a(Lnp1;)V
    .locals 6

    iget-object v0, p0, Lnp1;->i0:Ljava/lang/String;

    iget-object v1, p0, Lnp1;->g0:Landroid/graphics/drawable/Drawable;

    iget-object v2, p0, Lnp1;->h0:Ljava/lang/String;

    iget-object v3, p0, Lnp1;->f0:Landroid/graphics/drawable/Drawable;

    iget-object v4, p0, Lnp1;->k0:Lbp1;

    if-nez v4, :cond_0

    return-void

    :cond_0
    iget-boolean v4, p0, Lnp1;->l0:Z

    xor-int/lit8 v5, v4, 0x1

    iput-boolean v5, p0, Lnp1;->l0:Z

    iget-object v5, p0, Lnp1;->x:Landroid/widget/ImageView;

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    if-nez v4, :cond_2

    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v5, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v5, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v5, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :goto_0
    iget-object v4, p0, Lnp1;->y:Landroid/widget/ImageView;

    iget-boolean p0, p0, Lnp1;->l0:Z

    if-nez v4, :cond_3

    goto :goto_1

    :cond_3
    if-eqz p0, :cond_4

    invoke-virtual {v4, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v4, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_4
    invoke-virtual {v4, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v4, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :goto_1
    return-void
.end method

.method public static synthetic b(Lnp1;F)V
    .locals 0

    invoke-direct {p0, p1}, Lnp1;->setPlaybackSpeed(F)V

    return-void
.end method

.method public static c(Landroidx/media3/common/Player;Landroidx/media3/common/Timeline$Window;)Z
    .locals 8

    const/16 v0, 0x11

    invoke-interface {p0, v0}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/Player;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object p0

    invoke-virtual {p0}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v0

    const/4 v2, 0x1

    if-le v0, v2, :cond_4

    const/16 v3, 0x64

    if-le v0, v3, :cond_1

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_0
    if-ge v3, v0, :cond_3

    invoke-virtual {p0, v3, p1}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    move-result-object v4

    iget-wide v4, v4, Landroidx/media3/common/Timeline$Window;->durationUs:J

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v4, v6

    if-nez v4, :cond_2

    return v1

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    return v2

    :cond_4
    :goto_1
    return v1
.end method

.method private setPlaybackSpeed(F)V
    .locals 2

    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz v0, :cond_1

    const/16 v1, 0xd

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-interface {v0}, Landroidx/media3/common/Player;->getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroidx/media3/common/PlaybackParameters;->withSpeed(F)Landroidx/media3/common/PlaybackParameters;

    move-result-object p1

    invoke-interface {v0, p1}, Landroidx/media3/common/Player;->setPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)V

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/KeyEvent;)Z
    .locals 11

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz v1, :cond_9

    const/16 v2, 0x58

    const/16 v3, 0x57

    const/16 v4, 0x7f

    const/16 v5, 0x7e

    const/16 v6, 0x4f

    const/16 v7, 0x55

    const/16 v8, 0x59

    const/16 v9, 0x5a

    if-eq v0, v9, :cond_0

    if-eq v0, v8, :cond_0

    if-eq v0, v7, :cond_0

    if-eq v0, v6, :cond_0

    if-eq v0, v5, :cond_0

    if-eq v0, v4, :cond_0

    if-eq v0, v3, :cond_0

    if-ne v0, v2, :cond_9

    :cond_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result v10

    if-nez v10, :cond_8

    if-ne v0, v9, :cond_1

    invoke-interface {v1}, Landroidx/media3/common/Player;->getPlaybackState()I

    move-result p1

    const/4 v0, 0x4

    if-eq p1, v0, :cond_8

    const/16 p1, 0xc

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-interface {v1}, Landroidx/media3/common/Player;->seekForward()V

    goto :goto_0

    :cond_1
    if-ne v0, v8, :cond_2

    const/16 v8, 0xb

    invoke-interface {v1, v8}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-interface {v1}, Landroidx/media3/common/Player;->seekBack()V

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result p1

    if-nez p1, :cond_8

    if-eq v0, v6, :cond_7

    if-eq v0, v7, :cond_7

    if-eq v0, v3, :cond_6

    if-eq v0, v2, :cond_5

    if-eq v0, v5, :cond_4

    if-eq v0, v4, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {v1}, Landroidx/media3/common/util/Util;->handlePauseButtonAction(Landroidx/media3/common/Player;)Z

    goto :goto_0

    :cond_4
    invoke-static {v1}, Landroidx/media3/common/util/Util;->handlePlayButtonAction(Landroidx/media3/common/Player;)Z

    goto :goto_0

    :cond_5
    const/4 p1, 0x7

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-interface {v1}, Landroidx/media3/common/Player;->seekToPrevious()V

    goto :goto_0

    :cond_6
    const/16 p1, 0x9

    invoke-interface {v1, p1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-interface {v1}, Landroidx/media3/common/Player;->seekToNext()V

    goto :goto_0

    :cond_7
    iget-boolean p1, p0, Lnp1;->o0:Z

    invoke-static {v1, p1}, Landroidx/media3/common/util/Util;->handlePlayPauseButtonAction(Landroidx/media3/common/Player;Z)Z

    :cond_8
    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_9
    const/4 p1, 0x0

    return p1
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    invoke-virtual {p0, p1}, Lnp1;->d(Landroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final e(Landroidx/recyclerview/widget/j;Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lnp1;->e:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/j;)V

    invoke-virtual {p0}, Lnp1;->q()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lnp1;->z0:Z

    iget-object p1, p0, Lnp1;->k:Landroid/widget/PopupWindow;

    invoke-virtual {p1}, Landroid/widget/PopupWindow;->dismiss()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lnp1;->z0:Z

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/widget/PopupWindow;->getWidth()I

    move-result v1

    sub-int/2addr v0, v1

    iget v1, p0, Lnp1;->l:I

    sub-int/2addr v0, v1

    invoke-virtual {p1}, Landroid/widget/PopupWindow;->getHeight()I

    move-result v2

    neg-int v2, v2

    sub-int/2addr v2, v1

    invoke-virtual {p1, p2, v0, v2}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    return-void
.end method

.method public final f(Landroidx/media3/common/Tracks;I)LgG1;
    .locals 10

    const-string v0, "initialCapacity"

    const/4 v1, 0x4

    invoke-static {v1, v0}, LCg2;->y(ILjava/lang/String;)V

    new-array v0, v1, [Ljava/lang/Object;

    invoke-virtual {p1}, Landroidx/media3/common/Tracks;->getGroups()Lns0;

    move-result-object v1

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    if-ge v3, v5, :cond_5

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/media3/common/Tracks$Group;

    invoke-virtual {v5}, Landroidx/media3/common/Tracks$Group;->getType()I

    move-result v6

    if-eq v6, p2, :cond_0

    goto :goto_3

    :cond_0
    move v6, v2

    :goto_1
    iget v7, v5, Landroidx/media3/common/Tracks$Group;->length:I

    if-ge v6, v7, :cond_4

    invoke-virtual {v5, v6}, Landroidx/media3/common/Tracks$Group;->isTrackSupported(I)Z

    move-result v7

    if-nez v7, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {v5, v6}, Landroidx/media3/common/Tracks$Group;->getTrackFormat(I)Landroidx/media3/common/Format;

    move-result-object v7

    iget v8, v7, Landroidx/media3/common/Format;->selectionFlags:I

    and-int/lit8 v8, v8, 0x2

    if-eqz v8, :cond_2

    goto :goto_2

    :cond_2
    iget-object v8, p0, Lnp1;->j:LaQ;

    invoke-virtual {v8, v7}, LaQ;->c(Landroidx/media3/common/Format;)Ljava/lang/String;

    move-result-object v7

    new-instance v8, Ljp1;

    invoke-direct {v8, p1, v3, v6, v7}, Ljp1;-><init>(Landroidx/media3/common/Tracks;IILjava/lang/String;)V

    add-int/lit8 v7, v4, 0x1

    array-length v9, v0

    if-ge v9, v7, :cond_3

    array-length v9, v0

    invoke-static {v9, v7}, Les0;->e(II)I

    move-result v9

    invoke-static {v0, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    :cond_3
    aput-object v8, v0, v4

    move v4, v7

    :goto_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_4
    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_5
    invoke-static {v4, v0}, Lns0;->m(I[Ljava/lang/Object;)LgG1;

    move-result-object p1

    return-object p1
.end method

.method public final g()V
    .locals 3

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget v1, v0, Lsp1;->z:I

    const/4 v2, 0x3

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lsp1;->f()V

    iget-boolean v1, v0, Lsp1;->C:Z

    if-nez v1, :cond_1

    invoke-virtual {v0, v2}, Lsp1;->i(I)V

    return-void

    :cond_1
    iget v1, v0, Lsp1;->z:I

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    iget-object v0, v0, Lsp1;->m:Landroid/animation/AnimatorSet;

    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    return-void

    :cond_2
    iget-object v0, v0, Lsp1;->n:Landroid/animation/AnimatorSet;

    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    :cond_3
    :goto_0
    return-void
.end method

.method public getPlayer()Landroidx/media3/common/Player;
    .locals 1

    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    return-object v0
.end method

.method public getRepeatToggleModes()I
    .locals 1

    iget v0, p0, Lnp1;->t0:I

    return v0
.end method

.method public getShowShuffleButton()Z
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->u:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Lsp1;->b(Landroid/view/View;)Z

    move-result v0

    return v0
.end method

.method public getShowSubtitleButton()Z
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->w:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Lsp1;->b(Landroid/view/View;)Z

    move-result v0

    return v0
.end method

.method public getShowTimeoutMs()I
    .locals 1

    iget v0, p0, Lnp1;->r0:I

    return v0
.end method

.method public getShowVrButton()Z
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->v:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Lsp1;->b(Landroid/view/View;)Z

    move-result v0

    return v0
.end method

.method public final h()Z
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget v1, v0, Lsp1;->z:I

    if-nez v1, :cond_0

    iget-object v0, v0, Lsp1;->a:Lnp1;

    invoke-virtual {v0}, Lnp1;->i()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final i()Z
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final j()V
    .locals 0

    invoke-virtual {p0}, Lnp1;->m()V

    invoke-virtual {p0}, Lnp1;->l()V

    invoke-virtual {p0}, Lnp1;->p()V

    invoke-virtual {p0}, Lnp1;->r()V

    invoke-virtual {p0}, Lnp1;->t()V

    invoke-virtual {p0}, Lnp1;->n()V

    invoke-virtual {p0}, Lnp1;->s()V

    return-void
.end method

.method public final k(Landroid/view/View;Z)V
    .locals 0

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    if-eqz p2, :cond_1

    iget p2, p0, Lnp1;->U:F

    goto :goto_0

    :cond_1
    iget p2, p0, Lnp1;->V:F

    :goto_0
    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    return-void
.end method

.method public final l()V
    .locals 12

    invoke-virtual {p0}, Lnp1;->i()Z

    move-result v0

    if-eqz v0, :cond_9

    iget-boolean v0, p0, Lnp1;->m0:Z

    if-nez v0, :cond_0

    goto/16 :goto_4

    :cond_0
    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz v0, :cond_2

    iget-boolean v1, p0, Lnp1;->n0:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Lnp1;->I:Landroidx/media3/common/Timeline$Window;

    invoke-static {v0, v1}, Lnp1;->c(Landroidx/media3/common/Player;Landroidx/media3/common/Timeline$Window;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0xa

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x5

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v1

    :goto_0
    const/4 v2, 0x7

    invoke-interface {v0, v2}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v2

    const/16 v3, 0xb

    invoke-interface {v0, v3}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v3

    const/16 v4, 0xc

    invoke-interface {v0, v4}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v4

    const/16 v5, 0x9

    invoke-interface {v0, v5}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v0

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    move v0, v1

    move v2, v0

    move v3, v2

    move v4, v3

    :goto_1
    iget-object v5, p0, Lnp1;->b:Landroid/content/res/Resources;

    iget-object v6, p0, Lnp1;->q:Landroid/view/View;

    const-wide/16 v7, 0x3e8

    if-eqz v3, :cond_5

    iget-object v9, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz v9, :cond_3

    invoke-interface {v9}, Landroidx/media3/common/Player;->getSeekBackIncrement()J

    move-result-wide v9

    goto :goto_2

    :cond_3
    const-wide/16 v9, 0x1388

    :goto_2
    div-long/2addr v9, v7

    long-to-int v9, v9

    iget-object v10, p0, Lnp1;->s:Landroid/widget/TextView;

    if-eqz v10, :cond_4

    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    if-eqz v6, :cond_5

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    const v11, 0x7f110005

    invoke-virtual {v5, v11, v9, v10}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v9}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_5
    iget-object v9, p0, Lnp1;->p:Landroid/view/View;

    if-eqz v4, :cond_8

    iget-object v10, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz v10, :cond_6

    invoke-interface {v10}, Landroidx/media3/common/Player;->getSeekForwardIncrement()J

    move-result-wide v10

    goto :goto_3

    :cond_6
    const-wide/16 v10, 0x3a98

    :goto_3
    div-long/2addr v10, v7

    long-to-int v7, v10

    iget-object v8, p0, Lnp1;->r:Landroid/widget/TextView;

    if-eqz v8, :cond_7

    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_7
    if-eqz v9, :cond_8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v8

    const v10, 0x7f110004

    invoke-virtual {v5, v10, v7, v8}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v9, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_8
    iget-object v5, p0, Lnp1;->m:Landroid/widget/ImageView;

    invoke-virtual {p0, v5, v2}, Lnp1;->k(Landroid/view/View;Z)V

    invoke-virtual {p0, v6, v3}, Lnp1;->k(Landroid/view/View;Z)V

    invoke-virtual {p0, v9, v4}, Lnp1;->k(Landroid/view/View;Z)V

    iget-object v2, p0, Lnp1;->n:Landroid/widget/ImageView;

    invoke-virtual {p0, v2, v0}, Lnp1;->k(Landroid/view/View;Z)V

    iget-object v0, p0, Lnp1;->E:LJa2;

    if-eqz v0, :cond_9

    check-cast v0, LYP;

    invoke-virtual {v0, v1}, LYP;->setEnabled(Z)V

    :cond_9
    :goto_4
    return-void
.end method

.method public final m()V
    .locals 4

    invoke-virtual {p0}, Lnp1;->i()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-boolean v0, p0, Lnp1;->m0:Z

    if-nez v0, :cond_0

    goto :goto_3

    :cond_0
    iget-object v0, p0, Lnp1;->o:Landroid/widget/ImageView;

    if-eqz v0, :cond_5

    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    iget-boolean v2, p0, Lnp1;->o0:Z

    invoke-static {v1, v2}, Landroidx/media3/common/util/Util;->shouldShowPlayButton(Landroidx/media3/common/Player;Z)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v2, p0, Lnp1;->K:Landroid/graphics/drawable/Drawable;

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lnp1;->L:Landroid/graphics/drawable/Drawable;

    :goto_0
    if-eqz v1, :cond_2

    const v1, 0x7f1300d2

    goto :goto_1

    :cond_2
    const v1, 0x7f1300d1

    :goto_1
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v2, p0, Lnp1;->b:Landroid/content/res/Resources;

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz v1, :cond_3

    const/4 v2, 0x1

    invoke-interface {v1, v2}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    const/16 v3, 0x11

    invoke-interface {v1, v3}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/Timeline;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    const/4 v2, 0x0

    :cond_4
    :goto_2
    invoke-virtual {p0, v0, v2}, Lnp1;->k(Landroid/view/View;Z)V

    :cond_5
    :goto_3
    return-void
.end method

.method public final n()V
    .locals 8

    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-interface {v0}, Landroidx/media3/common/Player;->getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;

    move-result-object v0

    iget v0, v0, Landroidx/media3/common/PlaybackParameters;->speed:F

    const/4 v1, 0x0

    const v2, 0x7f7fffff    # Float.MAX_VALUE

    move v3, v1

    move v4, v3

    :goto_0
    iget-object v5, p0, Lnp1;->g:Ldp1;

    iget-object v6, v5, Ldp1;->j:[F

    array-length v7, v6

    if-ge v3, v7, :cond_2

    aget v5, v6, v3

    sub-float v5, v0, v5

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v5

    cmpg-float v6, v5, v2

    if-gez v6, :cond_1

    move v4, v3

    move v2, v5

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    iput v4, v5, Ldp1;->k:I

    iget-object v0, v5, Ldp1;->i:[Ljava/lang/String;

    aget-object v0, v0, v4

    iget-object v2, p0, Lnp1;->f:Lgp1;

    iget-object v3, v2, Lgp1;->j:[Ljava/lang/String;

    aput-object v0, v3, v1

    const/4 v0, 0x1

    invoke-virtual {v2, v0}, Lgp1;->a(I)Z

    move-result v3

    if-nez v3, :cond_3

    invoke-virtual {v2, v1}, Lgp1;->a(I)Z

    move-result v2

    if-eqz v2, :cond_4

    :cond_3
    move v1, v0

    :cond_4
    iget-object v0, p0, Lnp1;->z:Landroid/view/View;

    invoke-virtual {p0, v0, v1}, Lnp1;->k(Landroid/view/View;Z)V

    return-void
.end method

.method public final o()V
    .locals 15

    invoke-virtual {p0}, Lnp1;->i()Z

    move-result v0

    if-eqz v0, :cond_8

    iget-boolean v0, p0, Lnp1;->m0:Z

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz v0, :cond_1

    const/16 v1, 0x10

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-wide v1, p0, Lnp1;->y0:J

    invoke-interface {v0}, Landroidx/media3/common/Player;->getContentPosition()J

    move-result-wide v3

    add-long/2addr v3, v1

    iget-wide v1, p0, Lnp1;->y0:J

    invoke-interface {v0}, Landroidx/media3/common/Player;->getContentBufferedPosition()J

    move-result-wide v5

    add-long/2addr v5, v1

    goto :goto_0

    :cond_1
    const-wide/16 v3, 0x0

    move-wide v5, v3

    :goto_0
    iget-object v1, p0, Lnp1;->D:Landroid/widget/TextView;

    if-eqz v1, :cond_2

    iget-boolean v2, p0, Lnp1;->q0:Z

    if-nez v2, :cond_2

    iget-object v2, p0, Lnp1;->F:Ljava/lang/StringBuilder;

    iget-object v7, p0, Lnp1;->G:Ljava/util/Formatter;

    invoke-static {v2, v7, v3, v4}, Landroidx/media3/common/util/Util;->getStringForTime(Ljava/lang/StringBuilder;Ljava/util/Formatter;J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    iget-object v1, p0, Lnp1;->E:LJa2;

    if-eqz v1, :cond_3

    move-object v2, v1

    check-cast v2, LYP;

    invoke-virtual {v2, v3, v4}, LYP;->setPosition(J)V

    invoke-virtual {v2, v5, v6}, LYP;->setBufferedPosition(J)V

    :cond_3
    iget-object v2, p0, Lnp1;->J:LoV0;

    invoke-virtual {p0, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    const/4 v5, 0x1

    if-nez v0, :cond_4

    move v6, v5

    goto :goto_1

    :cond_4
    invoke-interface {v0}, Landroidx/media3/common/Player;->getPlaybackState()I

    move-result v6

    :goto_1
    const-wide/16 v7, 0x3e8

    if-eqz v0, :cond_7

    invoke-interface {v0}, Landroidx/media3/common/Player;->isPlaying()Z

    move-result v9

    if-eqz v9, :cond_7

    if-eqz v1, :cond_5

    check-cast v1, LYP;

    invoke-virtual {v1}, LYP;->getPreferredUpdateDelay()J

    move-result-wide v5

    goto :goto_2

    :cond_5
    move-wide v5, v7

    :goto_2
    rem-long/2addr v3, v7

    sub-long v3, v7, v3

    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    invoke-interface {v0}, Landroidx/media3/common/Player;->getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;

    move-result-object v0

    iget v0, v0, Landroidx/media3/common/PlaybackParameters;->speed:F

    const/4 v1, 0x0

    cmpl-float v1, v0, v1

    if-lez v1, :cond_6

    long-to-float v1, v3

    div-float/2addr v1, v0

    float-to-long v7, v1

    :cond_6
    move-wide v9, v7

    iget v0, p0, Lnp1;->s0:I

    int-to-long v11, v0

    const-wide/16 v13, 0x3e8

    invoke-static/range {v9 .. v14}, Landroidx/media3/common/util/Util;->constrainValue(JJJ)J

    move-result-wide v0

    invoke-virtual {p0, v2, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_7
    const/4 v0, 0x4

    if-eq v6, v0, :cond_8

    if-eq v6, v5, :cond_8

    invoke-virtual {p0, v2, v7, v8}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_8
    :goto_3
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, v0, Lsp1;->a:Lnp1;

    iget-object v2, v0, Lsp1;->x:LIu;

    invoke-virtual {v1, v2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    const/4 v1, 0x1

    iput-boolean v1, p0, Lnp1;->m0:Z

    invoke-virtual {p0}, Lnp1;->h()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lsp1;->g()V

    :cond_0
    invoke-virtual {p0}, Lnp1;->j()V

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, v0, Lsp1;->a:Lnp1;

    iget-object v2, v0, Lsp1;->x:LIu;

    invoke-virtual {v1, v2}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    const/4 v1, 0x0

    iput-boolean v1, p0, Lnp1;->m0:Z

    iget-object v1, p0, Lnp1;->J:LoV0;

    invoke-virtual {p0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    invoke-virtual {v0}, Lsp1;->f()V

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 1

    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    move-object p1, p0

    iget-object v0, p1, Lnp1;->a:Lsp1;

    iget-object v0, v0, Lsp1;->b:Landroid/view/View;

    if-eqz v0, :cond_0

    sub-int/2addr p4, p2

    sub-int/2addr p5, p3

    const/4 p2, 0x0

    invoke-virtual {v0, p2, p2, p4, p5}, Landroid/view/View;->layout(IIII)V

    :cond_0
    return-void
.end method

.method public final p()V
    .locals 6

    invoke-virtual {p0}, Lnp1;->i()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-boolean v0, p0, Lnp1;->m0:Z

    if-eqz v0, :cond_7

    iget-object v0, p0, Lnp1;->t:Landroid/widget/ImageView;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget v1, p0, Lnp1;->t0:I

    const/4 v2, 0x0

    if-nez v1, :cond_1

    invoke-virtual {p0, v0, v2}, Lnp1;->k(Landroid/view/View;Z)V

    return-void

    :cond_1
    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    iget-object v3, p0, Lnp1;->P:Ljava/lang/String;

    iget-object v4, p0, Lnp1;->M:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_6

    const/16 v5, 0xf

    invoke-interface {v1, v5}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x1

    invoke-virtual {p0, v0, v2}, Lnp1;->k(Landroid/view/View;Z)V

    invoke-interface {v1}, Landroidx/media3/common/Player;->getRepeatMode()I

    move-result v1

    if-eqz v1, :cond_5

    if-eq v1, v2, :cond_4

    const/4 v2, 0x2

    if-eq v1, v2, :cond_3

    goto :goto_1

    :cond_3
    iget-object v1, p0, Lnp1;->O:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v1, p0, Lnp1;->R:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void

    :cond_4
    iget-object v1, p0, Lnp1;->N:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v1, p0, Lnp1;->Q:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void

    :cond_5
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void

    :cond_6
    :goto_0
    invoke-virtual {p0, v0, v2}, Lnp1;->k(Landroid/view/View;Z)V

    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_7
    :goto_1
    return-void
.end method

.method public final q()V
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, Lnp1;->e:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0, v0}, Landroid/view/View;->measure(II)V

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    iget v2, p0, Lnp1;->l:I

    mul-int/lit8 v3, v2, 0x2

    sub-int/2addr v0, v3

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v3

    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    iget-object v3, p0, Lnp1;->k:Landroid/widget/PopupWindow;

    invoke-virtual {v3, v0}, Landroid/widget/PopupWindow;->setWidth(I)V

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    mul-int/lit8 v2, v2, 0x2

    sub-int/2addr v0, v2

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/widget/PopupWindow;->setHeight(I)V

    return-void
.end method

.method public final r()V
    .locals 6

    invoke-virtual {p0}, Lnp1;->i()Z

    move-result v0

    if-eqz v0, :cond_6

    iget-boolean v0, p0, Lnp1;->m0:Z

    if-eqz v0, :cond_6

    iget-object v0, p0, Lnp1;->u:Landroid/widget/ImageView;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    iget-object v2, p0, Lnp1;->a:Lsp1;

    invoke-virtual {v2, v0}, Lsp1;->b(Landroid/view/View;)Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    invoke-virtual {p0, v0, v3}, Lnp1;->k(Landroid/view/View;Z)V

    return-void

    :cond_1
    iget-object v2, p0, Lnp1;->a0:Ljava/lang/String;

    iget-object v4, p0, Lnp1;->T:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_5

    const/16 v5, 0xe

    invoke-interface {v1, v5}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    const/4 v3, 0x1

    invoke-virtual {p0, v0, v3}, Lnp1;->k(Landroid/view/View;Z)V

    invoke-interface {v1}, Landroidx/media3/common/Player;->getShuffleModeEnabled()Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v4, p0, Lnp1;->S:Landroid/graphics/drawable/Drawable;

    :cond_3
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-interface {v1}, Landroidx/media3/common/Player;->getShuffleModeEnabled()Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v2, p0, Lnp1;->W:Ljava/lang/String;

    :cond_4
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void

    :cond_5
    :goto_0
    invoke-virtual {p0, v0, v3}, Lnp1;->k(Landroid/view/View;Z)V

    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_6
    :goto_1
    return-void
.end method

.method public final s()V
    .locals 24

    move-object/from16 v0, p0

    iget-object v1, v0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-boolean v2, v0, Lnp1;->n0:Z

    iget-object v3, v0, Lnp1;->I:Landroidx/media3/common/Timeline$Window;

    const/4 v5, 0x1

    if-eqz v2, :cond_1

    invoke-static {v1, v3}, Lnp1;->c(Landroidx/media3/common/Player;Landroidx/media3/common/Timeline$Window;)Z

    move-result v2

    if-eqz v2, :cond_1

    move v2, v5

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, v0, Lnp1;->p0:Z

    const-wide/16 v6, 0x0

    iput-wide v6, v0, Lnp1;->y0:J

    const/16 v2, 0x11

    invoke-interface {v1, v2}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentTimeline()Landroidx/media3/common/Timeline;

    move-result-object v2

    goto :goto_1

    :cond_2
    sget-object v2, Landroidx/media3/common/Timeline;->EMPTY:Landroidx/media3/common/Timeline;

    :goto_1
    invoke-virtual {v2}, Landroidx/media3/common/Timeline;->isEmpty()Z

    move-result v8

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    if-nez v8, :cond_f

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentMediaItemIndex()I

    move-result v1

    iget-boolean v8, v0, Lnp1;->p0:Z

    if-eqz v8, :cond_3

    const/4 v11, 0x0

    goto :goto_2

    :cond_3
    move v11, v1

    :goto_2
    if-eqz v8, :cond_4

    invoke-virtual {v2}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v8

    sub-int/2addr v8, v5

    goto :goto_3

    :cond_4
    move v8, v1

    :goto_3
    move-wide v12, v6

    const/4 v14, 0x0

    :goto_4
    if-gt v11, v8, :cond_e

    move v15, v5

    move-wide/from16 v16, v6

    if-ne v11, v1, :cond_5

    invoke-static {v12, v13}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v5

    iput-wide v5, v0, Lnp1;->y0:J

    :cond_5
    invoke-virtual {v2, v11, v3}, Landroidx/media3/common/Timeline;->getWindow(ILandroidx/media3/common/Timeline$Window;)Landroidx/media3/common/Timeline$Window;

    iget-wide v5, v3, Landroidx/media3/common/Timeline$Window;->durationUs:J

    cmp-long v5, v5, v9

    if-nez v5, :cond_6

    iget-boolean v1, v0, Lnp1;->p0:Z

    xor-int/2addr v1, v15

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    goto/16 :goto_9

    :cond_6
    iget v5, v3, Landroidx/media3/common/Timeline$Window;->firstPeriodIndex:I

    :goto_5
    iget v6, v3, Landroidx/media3/common/Timeline$Window;->lastPeriodIndex:I

    if-gt v5, v6, :cond_d

    iget-object v6, v0, Lnp1;->H:Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v2, v5, v6}, Landroidx/media3/common/Timeline;->getPeriod(ILandroidx/media3/common/Timeline$Period;)Landroidx/media3/common/Timeline$Period;

    invoke-virtual {v6}, Landroidx/media3/common/Timeline$Period;->getRemovedAdGroupCount()I

    move-result v7

    move-wide/from16 v18, v9

    invoke-virtual {v6}, Landroidx/media3/common/Timeline$Period;->getAdGroupCount()I

    move-result v9

    :goto_6
    if-ge v7, v9, :cond_c

    invoke-virtual {v6, v7}, Landroidx/media3/common/Timeline$Period;->getAdGroupTimeUs(I)J

    move-result-wide v20

    const-wide/high16 v22, -0x8000000000000000L

    cmp-long v10, v20, v22

    move/from16 v22, v5

    if-nez v10, :cond_8

    iget-wide v4, v6, Landroidx/media3/common/Timeline$Period;->durationUs:J

    cmp-long v20, v4, v18

    if-nez v20, :cond_7

    goto :goto_8

    :cond_7
    move-wide/from16 v20, v4

    :cond_8
    invoke-virtual {v6}, Landroidx/media3/common/Timeline$Period;->getPositionInWindowUs()J

    move-result-wide v4

    add-long v4, v4, v20

    cmp-long v20, v4, v16

    if-ltz v20, :cond_b

    iget-object v10, v0, Lnp1;->u0:[J

    array-length v15, v10

    if-ne v14, v15, :cond_a

    array-length v15, v10

    if-nez v15, :cond_9

    const/4 v15, 0x1

    goto :goto_7

    :cond_9
    array-length v15, v10

    mul-int/lit8 v15, v15, 0x2

    :goto_7
    invoke-static {v10, v15}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v10

    iput-object v10, v0, Lnp1;->u0:[J

    iget-object v10, v0, Lnp1;->v0:[Z

    invoke-static {v10, v15}, Ljava/util/Arrays;->copyOf([ZI)[Z

    move-result-object v10

    iput-object v10, v0, Lnp1;->v0:[Z

    :cond_a
    iget-object v10, v0, Lnp1;->u0:[J

    add-long/2addr v4, v12

    invoke-static {v4, v5}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v4

    aput-wide v4, v10, v14

    iget-object v4, v0, Lnp1;->v0:[Z

    invoke-virtual {v6, v7}, Landroidx/media3/common/Timeline$Period;->hasPlayedAdGroup(I)Z

    move-result v5

    aput-boolean v5, v4, v14

    add-int/lit8 v14, v14, 0x1

    :cond_b
    :goto_8
    add-int/lit8 v7, v7, 0x1

    move/from16 v5, v22

    const/4 v15, 0x1

    goto :goto_6

    :cond_c
    move/from16 v22, v5

    add-int/lit8 v5, v22, 0x1

    move-wide/from16 v9, v18

    const/4 v15, 0x1

    goto :goto_5

    :cond_d
    move-wide/from16 v18, v9

    iget-wide v4, v3, Landroidx/media3/common/Timeline$Window;->durationUs:J

    add-long/2addr v12, v4

    add-int/lit8 v11, v11, 0x1

    move-wide/from16 v6, v16

    const/4 v5, 0x1

    goto/16 :goto_4

    :cond_e
    :goto_9
    move-wide v6, v12

    goto :goto_b

    :cond_f
    move-wide/from16 v16, v6

    move-wide/from16 v18, v9

    const/16 v2, 0x10

    invoke-interface {v1, v2}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v2

    if-eqz v2, :cond_10

    invoke-interface {v1}, Landroidx/media3/common/Player;->getContentDuration()J

    move-result-wide v1

    cmp-long v3, v1, v18

    if-eqz v3, :cond_10

    invoke-static {v1, v2}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v6

    :goto_a
    const/4 v14, 0x0

    goto :goto_b

    :cond_10
    move-wide/from16 v6, v16

    goto :goto_a

    :goto_b
    invoke-static {v6, v7}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v1

    iget-object v3, v0, Lnp1;->C:Landroid/widget/TextView;

    if-eqz v3, :cond_11

    iget-object v4, v0, Lnp1;->F:Ljava/lang/StringBuilder;

    iget-object v5, v0, Lnp1;->G:Ljava/util/Formatter;

    invoke-static {v4, v5, v1, v2}, Landroidx/media3/common/util/Util;->getStringForTime(Ljava/lang/StringBuilder;Ljava/util/Formatter;J)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_11
    iget-object v3, v0, Lnp1;->E:LJa2;

    if-eqz v3, :cond_15

    move-object v4, v3

    check-cast v4, LYP;

    invoke-virtual {v4, v1, v2}, LYP;->setDuration(J)V

    iget-object v1, v0, Lnp1;->w0:[J

    array-length v2, v1

    add-int v4, v14, v2

    iget-object v5, v0, Lnp1;->u0:[J

    array-length v6, v5

    if-le v4, v6, :cond_12

    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v5

    iput-object v5, v0, Lnp1;->u0:[J

    iget-object v5, v0, Lnp1;->v0:[Z

    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([ZI)[Z

    move-result-object v5

    iput-object v5, v0, Lnp1;->v0:[Z

    :cond_12
    iget-object v5, v0, Lnp1;->u0:[J

    const/4 v10, 0x0

    invoke-static {v1, v10, v5, v14, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, v0, Lnp1;->x0:[Z

    iget-object v5, v0, Lnp1;->v0:[Z

    invoke-static {v1, v10, v5, v14, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, v0, Lnp1;->u0:[J

    iget-object v2, v0, Lnp1;->v0:[Z

    check-cast v3, LYP;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v4, :cond_14

    if-eqz v1, :cond_13

    if-eqz v2, :cond_13

    goto :goto_c

    :cond_13
    move/from16 v21, v10

    goto :goto_d

    :cond_14
    :goto_c
    const/16 v21, 0x1

    :goto_d
    invoke-static/range {v21 .. v21}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iput v4, v3, LYP;->M:I

    iput-object v1, v3, LYP;->N:[J

    iput-object v2, v3, LYP;->O:[Z

    invoke-virtual {v3}, LYP;->e()V

    :cond_15
    invoke-virtual {v0}, Lnp1;->o()V

    return-void
.end method

.method public setAnimationEnabled(Z)V
    .locals 1

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iput-boolean p1, v0, Lsp1;->C:Z

    return-void
.end method

.method public setOnFullScreenModeChangedListener(Lbp1;)V
    .locals 5
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iput-object p1, p0, Lnp1;->k0:Lbp1;

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    const/16 v3, 0x8

    iget-object v4, p0, Lnp1;->x:Landroid/widget/ImageView;

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    if-eqz v2, :cond_2

    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_2
    invoke-virtual {v4, v3}, Landroid/view/View;->setVisibility(I)V

    :goto_1
    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    move v1, v0

    :goto_2
    iget-object p1, p0, Lnp1;->y:Landroid/widget/ImageView;

    if-nez p1, :cond_4

    return-void

    :cond_4
    if-eqz v1, :cond_5

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void

    :cond_5
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public setPlayer(Landroidx/media3/common/Player;)V
    .locals 4

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v0, v1, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    if-eqz p1, :cond_1

    invoke-interface {p1}, Landroidx/media3/common/Player;->getApplicationLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-ne v0, v1, :cond_2

    :cond_1
    move v2, v3

    :cond_2
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-ne v0, p1, :cond_3

    return-void

    :cond_3
    iget-object v1, p0, Lnp1;->c:Lap1;

    if-eqz v0, :cond_4

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->removeListener(Landroidx/media3/common/Player$Listener;)V

    :cond_4
    iput-object p1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-eqz p1, :cond_5

    invoke-interface {p1, v1}, Landroidx/media3/common/Player;->addListener(Landroidx/media3/common/Player$Listener;)V

    :cond_5
    invoke-virtual {p0}, Lnp1;->j()V

    return-void
.end method

.method public setProgressUpdateListener(Lep1;)V
    .locals 0

    return-void
.end method

.method public setRepeatToggleModes(I)V
    .locals 4

    iput p1, p0, Lnp1;->t0:I

    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_2

    const/16 v3, 0xf

    invoke-interface {v0, v3}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-interface {v0}, Landroidx/media3/common/Player;->getRepeatMode()I

    move-result v0

    if-nez p1, :cond_0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->setRepeatMode(I)V

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    if-ne p1, v2, :cond_1

    if-ne v0, v3, :cond_1

    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-interface {v0, v2}, Landroidx/media3/common/Player;->setRepeatMode(I)V

    goto :goto_0

    :cond_1
    if-ne p1, v3, :cond_2

    if-ne v0, v2, :cond_2

    iget-object v0, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-interface {v0, v3}, Landroidx/media3/common/Player;->setRepeatMode(I)V

    :cond_2
    :goto_0
    if-eqz p1, :cond_3

    move v1, v2

    :cond_3
    iget-object p1, p0, Lnp1;->a:Lsp1;

    iget-object v0, p0, Lnp1;->t:Landroid/widget/ImageView;

    invoke-virtual {p1, v0, v1}, Lsp1;->h(Landroid/view/View;Z)V

    invoke-virtual {p0}, Lnp1;->p()V

    return-void
.end method

.method public setShowFastForwardButton(Z)V
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->p:Landroid/view/View;

    invoke-virtual {v0, v1, p1}, Lsp1;->h(Landroid/view/View;Z)V

    invoke-virtual {p0}, Lnp1;->l()V

    return-void
.end method

.method public setShowMultiWindowTimeBar(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iput-boolean p1, p0, Lnp1;->n0:Z

    invoke-virtual {p0}, Lnp1;->s()V

    return-void
.end method

.method public setShowNextButton(Z)V
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->n:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, p1}, Lsp1;->h(Landroid/view/View;Z)V

    invoke-virtual {p0}, Lnp1;->l()V

    return-void
.end method

.method public setShowPlayButtonIfPlaybackIsSuppressed(Z)V
    .locals 0

    iput-boolean p1, p0, Lnp1;->o0:Z

    invoke-virtual {p0}, Lnp1;->m()V

    return-void
.end method

.method public setShowPreviousButton(Z)V
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->m:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, p1}, Lsp1;->h(Landroid/view/View;Z)V

    invoke-virtual {p0}, Lnp1;->l()V

    return-void
.end method

.method public setShowRewindButton(Z)V
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->q:Landroid/view/View;

    invoke-virtual {v0, v1, p1}, Lsp1;->h(Landroid/view/View;Z)V

    invoke-virtual {p0}, Lnp1;->l()V

    return-void
.end method

.method public setShowShuffleButton(Z)V
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->u:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, p1}, Lsp1;->h(Landroid/view/View;Z)V

    invoke-virtual {p0}, Lnp1;->r()V

    return-void
.end method

.method public setShowSubtitleButton(Z)V
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->w:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, p1}, Lsp1;->h(Landroid/view/View;Z)V

    return-void
.end method

.method public setShowTimeoutMs(I)V
    .locals 0

    iput p1, p0, Lnp1;->r0:I

    invoke-virtual {p0}, Lnp1;->h()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lnp1;->a:Lsp1;

    invoke-virtual {p1}, Lsp1;->g()V

    :cond_0
    return-void
.end method

.method public setShowVrButton(Z)V
    .locals 2

    iget-object v0, p0, Lnp1;->a:Lsp1;

    iget-object v1, p0, Lnp1;->v:Landroid/widget/ImageView;

    invoke-virtual {v0, v1, p1}, Lsp1;->h(Landroid/view/View;Z)V

    return-void
.end method

.method public setTimeBarMinUpdateInterval(I)V
    .locals 2

    const/16 v0, 0x10

    const/16 v1, 0x3e8

    invoke-static {p1, v0, v1}, Landroidx/media3/common/util/Util;->constrainValue(III)I

    move-result p1

    iput p1, p0, Lnp1;->s0:I

    return-void
.end method

.method public setVrButtonListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    iget-object v0, p0, Lnp1;->v:Landroid/widget/ImageView;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, v0, p1}, Lnp1;->k(Landroid/view/View;Z)V

    :cond_1
    return-void
.end method

.method public final t()V
    .locals 11

    iget-object v0, p0, Lnp1;->h:Lip1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, v0, Llp1;->i:Ljava/util/List;

    iget-object v2, p0, Lnp1;->i:LZo1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v1, v2, Llp1;->i:Ljava/util/List;

    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    iget-object v3, p0, Lnp1;->w:Landroid/widget/ImageView;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v1, :cond_6

    const/16 v6, 0x1e

    invoke-interface {v1, v6}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v1

    if-eqz v1, :cond_6

    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    const/16 v6, 0x1d

    invoke-interface {v1, v6}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object v1, p0, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-interface {v1}, Landroidx/media3/common/Player;->getCurrentTracks()Landroidx/media3/common/Tracks;

    move-result-object v1

    invoke-virtual {p0, v1, v5}, Lnp1;->f(Landroidx/media3/common/Tracks;I)LgG1;

    move-result-object v6

    iput-object v6, v2, Llp1;->i:Ljava/util/List;

    iget-object v7, v2, LZo1;->k:Lnp1;

    iget-object v8, v7, Lnp1;->j0:Landroidx/media3/common/Player;

    iget-object v9, v7, Lnp1;->f:Lgp1;

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/media3/common/Player;

    invoke-interface {v8}, Landroidx/media3/common/Player;->getTrackSelectionParameters()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object v8

    invoke-virtual {v6}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v6, 0x7f1300f3

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    iget-object v6, v9, Lgp1;->j:[Ljava/lang/String;

    aput-object v2, v6, v5

    goto :goto_1

    :cond_1
    invoke-virtual {v2, v8}, LZo1;->d(Landroidx/media3/common/TrackSelectionParameters;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v6, 0x7f1300f2

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    iget-object v6, v9, Lgp1;->j:[Ljava/lang/String;

    aput-object v2, v6, v5

    goto :goto_1

    :cond_2
    move v2, v4

    :goto_0
    iget v7, v6, LgG1;->d:I

    if-ge v2, v7, :cond_4

    invoke-virtual {v6, v2}, LgG1;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljp1;

    iget-object v8, v7, Ljp1;->a:Landroidx/media3/common/Tracks$Group;

    iget v10, v7, Ljp1;->b:I

    invoke-virtual {v8, v10}, Landroidx/media3/common/Tracks$Group;->isTrackSelected(I)Z

    move-result v8

    if-eqz v8, :cond_3

    iget-object v2, v7, Ljp1;->c:Ljava/lang/String;

    iget-object v6, v9, Lgp1;->j:[Ljava/lang/String;

    aput-object v2, v6, v5

    goto :goto_1

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    :goto_1
    iget-object v2, p0, Lnp1;->a:Lsp1;

    invoke-virtual {v2, v3}, Lsp1;->b(Landroid/view/View;)Z

    move-result v2

    if-eqz v2, :cond_5

    const/4 v2, 0x3

    invoke-virtual {p0, v1, v2}, Lnp1;->f(Landroidx/media3/common/Tracks;I)LgG1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lip1;->d(Ljava/util/List;)V

    goto :goto_2

    :cond_5
    sget-object v1, LgG1;->e:LgG1;

    invoke-virtual {v0, v1}, Lip1;->d(Ljava/util/List;)V

    :cond_6
    :goto_2
    invoke-virtual {v0}, Llp1;->getItemCount()I

    move-result v0

    if-lez v0, :cond_7

    move v0, v5

    goto :goto_3

    :cond_7
    move v0, v4

    :goto_3
    invoke-virtual {p0, v3, v0}, Lnp1;->k(Landroid/view/View;Z)V

    iget-object v0, p0, Lnp1;->f:Lgp1;

    invoke-virtual {v0, v5}, Lgp1;->a(I)Z

    move-result v1

    if-nez v1, :cond_8

    invoke-virtual {v0, v4}, Lgp1;->a(I)Z

    move-result v0

    if-eqz v0, :cond_9

    :cond_8
    move v4, v5

    :cond_9
    iget-object v0, p0, Lnp1;->z:Landroid/view/View;

    invoke-virtual {p0, v0, v4}, Lnp1;->k(Landroid/view/View;Z)V

    return-void
.end method
