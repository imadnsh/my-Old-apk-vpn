.class public final LlU0;
.super Lvf;
.source "SourceFile"


# static fields
.field public static final q:LhU0;


# instance fields
.field public final d:LkU0;

.field public final e:LkU0;

.field public f:LMU0;

.field public g:I

.field public final h:LIU0;

.field public i:Ljava/lang/String;

.field public j:I

.field public k:Z

.field public l:Z

.field public m:Z

.field public final n:Ljava/util/HashSet;

.field public final o:Ljava/util/HashSet;

.field public p:LQU0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LhU0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LlU0;->q:LhU0;

    return-void
.end method

.method public constructor <init>(LS92;)V
    .locals 10

    invoke-direct {p0, p1}, Lvf;-><init>(Landroid/content/Context;)V

    new-instance p1, LkU0;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LkU0;-><init>(LlU0;I)V

    iput-object p1, p0, LlU0;->d:LkU0;

    new-instance p1, LkU0;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LkU0;-><init>(LlU0;I)V

    iput-object p1, p0, LlU0;->e:LkU0;

    const/4 p1, 0x0

    iput p1, p0, LlU0;->g:I

    new-instance v0, LIU0;

    invoke-direct {v0}, LIU0;-><init>()V

    iput-object v0, p0, LlU0;->h:LIU0;

    iput-boolean p1, p0, LlU0;->k:Z

    iput-boolean p1, p0, LlU0;->l:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, LlU0;->m:Z

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    iput-object v2, p0, LlU0;->n:Ljava/util/HashSet;

    new-instance v3, Ljava/util/HashSet;

    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    iput-object v3, p0, LlU0;->o:Ljava/util/HashSet;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    sget-object v4, LQv1;->a:[I

    const/4 v5, 0x0

    const v6, 0x7f040379

    invoke-virtual {v3, v5, v4, v6, p1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v3

    const/4 v4, 0x4

    invoke-virtual {v3, v4, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    iput-boolean v4, p0, LlU0;->m:Z

    const/16 v4, 0x10

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    const/16 v6, 0xb

    invoke-virtual {v3, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v7

    const/16 v8, 0x15

    invoke-virtual {v3, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v9

    if-eqz v5, :cond_1

    if-nez v7, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-eqz v5, :cond_2

    invoke-virtual {v3, v4, p1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {p0, v4}, LlU0;->setAnimation(I)V

    goto :goto_1

    :cond_2
    if-eqz v7, :cond_3

    invoke-virtual {v3, v6}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_4

    invoke-virtual {p0, v4}, LlU0;->setAnimation(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    if-eqz v9, :cond_4

    invoke-virtual {v3, v8}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_4

    invoke-virtual {p0, v4}, LlU0;->setAnimationFromUrl(Ljava/lang/String;)V

    :cond_4
    :goto_1
    const/16 v4, 0xa

    invoke-virtual {v3, v4, p1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    invoke-virtual {p0, v4}, LlU0;->setFallbackResource(I)V

    const/4 v4, 0x3

    invoke-virtual {v3, v4, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    if-eqz v4, :cond_5

    iput-boolean v1, p0, LlU0;->l:Z

    :cond_5
    const/16 v4, 0xe

    invoke-virtual {v3, v4, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    const/4 v5, -0x1

    if-eqz v4, :cond_6

    iget-object v4, v0, LIU0;->b:LSU0;

    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    :cond_6
    const/16 v4, 0x13

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-virtual {v3, v4, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v4

    invoke-virtual {p0, v4}, LlU0;->setRepeatMode(I)V

    :cond_7
    const/16 v4, 0x12

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-virtual {v3, v4, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v4

    invoke-virtual {p0, v4}, LlU0;->setRepeatCount(I)V

    :cond_8
    const/16 v4, 0x14

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_9

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-virtual {v3, v4, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v4

    invoke-virtual {p0, v4}, LlU0;->setSpeed(F)V

    :cond_9
    const/4 v4, 0x6

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-virtual {v3, v4, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    invoke-virtual {p0, v4}, LlU0;->setClipToCompositionBounds(Z)V

    :cond_a
    const/4 v4, 0x5

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_b

    invoke-virtual {v3, v4, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    invoke-virtual {p0, v4}, LlU0;->setClipTextToBoundingBox(Z)V

    :cond_b
    const/16 v4, 0x8

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, LlU0;->setDefaultFontFileExtension(Ljava/lang/String;)V

    :cond_c
    const/16 v4, 0xd

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, LlU0;->setImageAssetsFolder(Ljava/lang/String;)V

    const/16 v4, 0xf

    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    const/4 v7, 0x0

    invoke-virtual {v3, v4, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v4

    if-eqz v6, :cond_d

    sget-object v6, LjU0;->b:LjU0;

    invoke-virtual {v2, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_d
    invoke-virtual {v0, v4}, LIU0;->w(F)V

    const/16 v2, 0x9

    invoke-virtual {v3, v2, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    invoke-virtual {p0, v2}, LlU0;->d(Z)V

    invoke-virtual {v3, p1, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    invoke-virtual {p0, v2}, LlU0;->setApplyingOpacityToLayersEnabled(Z)V

    invoke-virtual {v3, v1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    invoke-virtual {p0, v1}, LlU0;->setApplyingShadowToLayersEnabled(Z)V

    const/4 v1, 0x7

    invoke-virtual {v3, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-virtual {v3, v1, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v1, v2}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object v1

    new-instance v2, LwU1;

    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v1

    invoke-direct {v2, v1}, LwU1;-><init>(I)V

    new-instance v1, LXF0;

    const-string v4, "**"

    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4}, LXF0;-><init>([Ljava/lang/String;)V

    new-instance v4, LHw0;

    invoke-direct {v4, v2}, LHw0;-><init>(LwU1;)V

    sget-object v2, LNU0;->I:Landroid/graphics/ColorFilter;

    invoke-virtual {v0, v1, v2, v4}, LIU0;->a(LXF0;Ljava/lang/Object;LHw0;)V

    :cond_e
    const/16 v0, 0x11

    invoke-virtual {v3, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_10

    invoke-virtual {v3, v0, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    invoke-static {}, LOG1;->values()[LOG1;

    move-result-object v1

    array-length v1, v1

    if-lt v0, v1, :cond_f

    move v0, p1

    :cond_f
    invoke-static {}, LOG1;->values()[LOG1;

    move-result-object v1

    aget-object v0, v1, v0

    invoke-virtual {p0, v0}, LlU0;->setRenderMode(LOG1;)V

    :cond_10
    const/4 v0, 0x2

    invoke-virtual {v3, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_12

    invoke-virtual {v3, v0, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    invoke-static {}, LOG1;->values()[LOG1;

    move-result-object v1

    array-length v1, v1

    if-lt v0, v1, :cond_11

    move v0, p1

    :cond_11
    invoke-static {}, LNi;->values()[LNi;

    move-result-object v1

    aget-object v0, v1, v0

    invoke-virtual {p0, v0}, LlU0;->setAsyncUpdates(LNi;)V

    :cond_12
    const/16 v0, 0xc

    invoke-virtual {v3, v0, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    invoke-virtual {p0, v0}, LlU0;->setIgnoreDisabledSystemAnimations(Z)V

    const/16 v0, 0x16

    invoke-virtual {v3, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_13

    invoke-virtual {v3, v0, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    invoke-virtual {p0, p1}, LlU0;->setUseCompositionFrameRate(Z)V

    :cond_13
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method private setCompositionTask(LQU0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQU0;",
            ")V"
        }
    .end annotation

    iget-object v0, p1, LQU0;->d:LOU0;

    iget-object v1, p0, LlU0;->h:LIU0;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    if-ne v1, v2, :cond_0

    iget-object v1, v1, LIU0;->a:LuU0;

    iget-object v0, v0, LOU0;->a:LuU0;

    if-ne v1, v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LlU0;->n:Ljava/util/HashSet;

    sget-object v1, LjU0;->a:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0}, LIU0;->d()V

    invoke-virtual {p0}, LlU0;->b()V

    iget-object v0, p0, LlU0;->d:LkU0;

    invoke-virtual {p1, v0}, LQU0;->b(LMU0;)V

    iget-object v0, p0, LlU0;->e:LkU0;

    invoke-virtual {p1, v0}, LQU0;->a(LMU0;)V

    iput-object p1, p0, LlU0;->p:LQU0;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 3

    iget-object v0, p0, LlU0;->p:LQU0;

    if-eqz v0, :cond_0

    iget-object v1, p0, LlU0;->d:LkU0;

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, LQU0;->a:Ljava/util/LinkedHashSet;

    invoke-interface {v2, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v0

    iget-object v1, p0, LlU0;->p:LQU0;

    iget-object v0, p0, LlU0;->e:LkU0;

    monitor-enter v1

    :try_start_1
    iget-object v2, v1, LQU0;->b:Ljava/util/LinkedHashSet;

    invoke-interface {v2, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catchall_1
    move-exception v1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v1

    :cond_0
    return-void
.end method

.method public final d(Z)V
    .locals 3

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v1, v0, LIU0;->n:LK71;

    iget-object v1, v1, LK71;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashSet;

    sget-object v2, LJU0;->a:LJU0;

    if-eqz p1, :cond_0

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result p1

    goto :goto_0

    :cond_0
    invoke-virtual {v1, v2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    move-result p1

    :goto_0
    iget-object v1, v0, LIU0;->a:LuU0;

    if-eqz v1, :cond_1

    if-eqz p1, :cond_1

    invoke-virtual {v0}, LIU0;->c()V

    :cond_1
    return-void
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, LlU0;->n:Ljava/util/HashSet;

    sget-object v1, LjU0;->f:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0}, LIU0;->m()V

    return-void
.end method

.method public final f(Ljava/io/InputStream;Ljava/lang/String;)V
    .locals 3

    new-instance v0, Ld9;

    const/4 v1, 0x7

    invoke-direct {v0, v1, p1, p2}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, LPP;

    const/16 v2, 0x1a

    invoke-direct {v1, p1, v2}, LPP;-><init>(Ljava/lang/Object;I)V

    invoke-static {p2, v0, v1}, LzU0;->a(Ljava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/Runnable;)LQU0;

    move-result-object p1

    invoke-direct {p0, p1}, LlU0;->setCompositionTask(LQU0;)V

    return-void
.end method

.method public final g(Ljava/util/zip/ZipInputStream;Ljava/lang/String;)V
    .locals 3

    new-instance v0, Ld9;

    const/16 v1, 0x8

    invoke-direct {v0, v1, p1, p2}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, LPP;

    const/16 v2, 0x1b

    invoke-direct {v1, p1, v2}, LPP;-><init>(Ljava/lang/Object;I)V

    invoke-static {p2, v0, v1}, LzU0;->a(Ljava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/Runnable;)LQU0;

    move-result-object p1

    invoke-direct {p0, p1}, LlU0;->setCompositionTask(LQU0;)V

    return-void
.end method

.method public getAsyncUpdates()LNi;
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->N:LNi;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    sget-object v0, LNi;->a:LNi;

    return-object v0
.end method

.method public getAsyncUpdatesEnabled()Z
    .locals 2

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->N:LNi;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, LNi;->a:LNi;

    :goto_0
    sget-object v1, LNi;->b:LNi;

    if-ne v0, v1, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public getClipTextToBoundingBox()Z
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-boolean v0, v0, LIU0;->w:Z

    return v0
.end method

.method public getClipToCompositionBounds()Z
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-boolean v0, v0, LIU0;->p:Z

    return v0
.end method

.method public getComposition()LuU0;
    .locals 2

    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iget-object v1, p0, LlU0;->h:LIU0;

    if-ne v0, v1, :cond_0

    iget-object v0, v1, LIU0;->a:LuU0;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getDuration()J
    .locals 2

    invoke-virtual {p0}, LlU0;->getComposition()LuU0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LuU0;->b()F

    move-result v0

    float-to-long v0, v0

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getFrame()I
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    iget v0, v0, LSU0;->h:F

    float-to-int v0, v0

    return v0
.end method

.method public getImageAssetsFolder()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->h:Ljava/lang/String;

    return-object v0
.end method

.method public getMaintainOriginalImageBounds()Z
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-boolean v0, v0, LIU0;->o:Z

    return v0
.end method

.method public getMaxFrame()F
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    invoke-virtual {v0}, LSU0;->b()F

    move-result v0

    return v0
.end method

.method public getMinFrame()F
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    invoke-virtual {v0}, LSU0;->c()F

    move-result v0

    return v0
.end method

.method public getPerformanceTracker()LYm1;
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->a:LuU0;

    if-eqz v0, :cond_0

    iget-object v0, v0, LuU0;->a:LYm1;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getProgress()F
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    invoke-virtual {v0}, LSU0;->a()F

    move-result v0

    return v0
.end method

.method public getRenderMode()LOG1;
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-boolean v0, v0, LIU0;->y:Z

    if-eqz v0, :cond_0

    sget-object v0, LOG1;->c:LOG1;

    return-object v0

    :cond_0
    sget-object v0, LOG1;->b:LOG1;

    return-object v0
.end method

.method public getRepeatCount()I
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getRepeatCount()I

    move-result v0

    return v0
.end method

.method public getRepeatMode()I
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getRepeatMode()I

    move-result v0

    return v0
.end method

.method public getSpeed()F
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    iget v0, v0, LSU0;->d:F

    return v0
.end method

.method public final h(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, LwU0;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, p2, v2}, LwU0;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)V

    const/4 p1, 0x0

    invoke-static {p2, v1, p1}, LzU0;->a(Ljava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/Runnable;)LQU0;

    move-result-object p1

    invoke-direct {p0, p1}, LlU0;->setCompositionTask(LQU0;)V

    return-void
.end method

.method public final invalidate()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->invalidate()V

    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v1, v0, LIU0;

    if-eqz v1, :cond_1

    check-cast v0, LIU0;

    iget-boolean v0, v0, LIU0;->y:Z

    sget-object v1, LOG1;->c:LOG1;

    if-eqz v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_0
    sget-object v0, LOG1;->b:LOG1;

    :goto_0
    if-ne v0, v1, :cond_1

    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0}, LIU0;->invalidateSelf()V

    :cond_1
    return-void
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iget-object v1, p0, LlU0;->h:LIU0;

    if-ne v0, v1, :cond_0

    invoke-super {p0, v1}, Landroid/view/View;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_0

    iget-boolean v0, p0, LlU0;->l:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0}, LIU0;->m()V

    :cond_0
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 3

    instance-of v0, p1, LiU0;

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void

    :cond_0
    check-cast p1, LiU0;

    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    move-result-object v0

    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    iget-object v0, p1, LiU0;->a:Ljava/lang/String;

    iput-object v0, p0, LlU0;->i:Ljava/lang/String;

    iget-object v0, p0, LlU0;->n:Ljava/util/HashSet;

    sget-object v1, LjU0;->a:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, p0, LlU0;->i:Ljava/lang/String;

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, p0, LlU0;->i:Ljava/lang/String;

    invoke-virtual {p0, v2}, LlU0;->setAnimation(Ljava/lang/String;)V

    :cond_1
    iget v2, p1, LiU0;->b:I

    iput v2, p0, LlU0;->j:I

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    iget v1, p0, LlU0;->j:I

    if-eqz v1, :cond_2

    invoke-virtual {p0, v1}, LlU0;->setAnimation(I)V

    :cond_2
    sget-object v1, LjU0;->b:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    iget v1, p1, LiU0;->c:F

    iget-object v2, p0, LlU0;->h:LIU0;

    invoke-virtual {v2, v1}, LIU0;->w(F)V

    :cond_3
    sget-object v1, LjU0;->f:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    iget-boolean v1, p1, LiU0;->d:Z

    if-eqz v1, :cond_4

    invoke-virtual {p0}, LlU0;->e()V

    :cond_4
    sget-object v1, LjU0;->e:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    iget-object v1, p1, LiU0;->e:Ljava/lang/String;

    invoke-virtual {p0, v1}, LlU0;->setImageAssetsFolder(Ljava/lang/String;)V

    :cond_5
    sget-object v1, LjU0;->c:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    iget v1, p1, LiU0;->f:I

    invoke-virtual {p0, v1}, LlU0;->setRepeatMode(I)V

    :cond_6
    sget-object v1, LjU0;->d:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    iget p1, p1, LiU0;->g:I

    invoke-virtual {p0, p1}, LlU0;->setRepeatCount(I)V

    :cond_7
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 5

    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    new-instance v1, LiU0;

    invoke-direct {v1, v0}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V

    iget-object v0, p0, LlU0;->i:Ljava/lang/String;

    iput-object v0, v1, LiU0;->a:Ljava/lang/String;

    iget v0, p0, LlU0;->j:I

    iput v0, v1, LiU0;->b:I

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v2, v0, LIU0;->b:LSU0;

    iget-object v3, v0, LIU0;->b:LSU0;

    invoke-virtual {v2}, LSU0;->a()F

    move-result v2

    iput v2, v1, LiU0;->c:F

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-boolean v2, v3, LSU0;->m:Z

    goto :goto_1

    :cond_0
    iget v2, v0, LIU0;->R:I

    const/4 v4, 0x2

    if-eq v2, v4, :cond_2

    const/4 v4, 0x3

    if-ne v2, v4, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v2, 0x1

    :goto_1
    iput-boolean v2, v1, LiU0;->d:Z

    iget-object v0, v0, LIU0;->h:Ljava/lang/String;

    iput-object v0, v1, LiU0;->e:Ljava/lang/String;

    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->getRepeatMode()I

    move-result v0

    iput v0, v1, LiU0;->f:I

    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->getRepeatCount()I

    move-result v0

    iput v0, v1, LiU0;->g:I

    return-object v1
.end method

.method public setAnimation(I)V
    .locals 5

    .line 1
    iput p1, p0, LlU0;->j:I

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LlU0;->i:Ljava/lang/String;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    new-instance v0, LQU0;

    new-instance v1, LFq0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, p1, v2}, LFq0;-><init>(Ljava/lang/Object;II)V

    invoke-direct {v0, v1, v2}, LQU0;-><init>(Ljava/util/concurrent/Callable;Z)V

    goto :goto_0

    .line 5
    :cond_0
    iget-boolean v1, p0, LlU0;->m:Z

    if-eqz v1, :cond_1

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 7
    invoke-static {p1, v1}, LzU0;->k(ILandroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    .line 8
    new-instance v3, Ljava/lang/ref/WeakReference;

    invoke-direct {v3, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    .line 10
    new-instance v4, LyU0;

    invoke-direct {v4, v3, v1, p1, v2}, LyU0;-><init>(Ljava/lang/ref/WeakReference;Landroid/content/Context;ILjava/lang/String;)V

    invoke-static {v2, v4, v0}, LzU0;->a(Ljava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/Runnable;)LQU0;

    move-result-object v0

    goto :goto_0

    .line 11
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, LzU0;->a:Ljava/util/HashMap;

    .line 12
    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 13
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    .line 14
    new-instance v3, LyU0;

    invoke-direct {v3, v2, v1, p1, v0}, LyU0;-><init>(Ljava/lang/ref/WeakReference;Landroid/content/Context;ILjava/lang/String;)V

    invoke-static {v0, v3, v0}, LzU0;->a(Ljava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/Runnable;)LQU0;

    move-result-object v0

    .line 15
    :goto_0
    invoke-direct {p0, v0}, LlU0;->setCompositionTask(LQU0;)V

    return-void
.end method

.method public setAnimation(Ljava/lang/String;)V
    .locals 5

    .line 16
    iput-object p1, p0, LlU0;->i:Ljava/lang/String;

    const/4 v0, 0x0

    .line 17
    iput v0, p0, LlU0;->j:I

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    .line 19
    new-instance v0, LQU0;

    new-instance v2, Ld9;

    const/4 v3, 0x6

    invoke-direct {v2, v3, p0, p1}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v0, v2, v1}, LQU0;-><init>(Ljava/util/concurrent/Callable;Z)V

    goto :goto_0

    .line 20
    :cond_0
    iget-boolean v0, p0, LlU0;->m:Z

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v3, LzU0;->a:Ljava/util/HashMap;

    .line 22
    const-string v3, "asset_"

    .line 23
    invoke-static {v3, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 24
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 25
    new-instance v4, LwU0;

    invoke-direct {v4, v0, p1, v3, v1}, LwU0;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v3, v4, v2}, LzU0;->a(Ljava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/Runnable;)LQU0;

    move-result-object v0

    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v3, LzU0;->a:Ljava/util/HashMap;

    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 28
    new-instance v3, LwU0;

    invoke-direct {v3, v0, p1, v2, v1}, LwU0;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v2, v3, v2}, LzU0;->a(Ljava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/Runnable;)LQU0;

    move-result-object v0

    .line 29
    :goto_0
    invoke-direct {p0, v0}, LlU0;->setCompositionTask(LQU0;)V

    return-void
.end method

.method public setAnimationFromJson(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    const/4 p1, 0x0

    invoke-virtual {p0, v0, p1}, LlU0;->f(Ljava/io/InputStream;Ljava/lang/String;)V

    return-void
.end method

.method public setAnimationFromUrl(Ljava/lang/String;)V
    .locals 5

    iget-boolean v0, p0, LlU0;->m:Z

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v3, LzU0;->a:Ljava/util/HashMap;

    const-string v3, "url_"

    invoke-static {v3, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, LwU0;

    invoke-direct {v4, v0, p1, v3, v1}, LwU0;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v3, v4, v2}, LzU0;->a(Ljava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/Runnable;)LQU0;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v3, LwU0;

    invoke-direct {v3, v0, p1, v2, v1}, LwU0;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v2, v3, v2}, LzU0;->a(Ljava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/Runnable;)LQU0;

    move-result-object p1

    :goto_0
    invoke-direct {p0, p1}, LlU0;->setCompositionTask(LQU0;)V

    return-void
.end method

.method public setApplyingOpacityToLayersEnabled(Z)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-boolean p1, v0, LIU0;->u:Z

    return-void
.end method

.method public setApplyingShadowToLayersEnabled(Z)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-boolean p1, v0, LIU0;->v:Z

    return-void
.end method

.method public setAsyncUpdates(LNi;)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-object p1, v0, LIU0;->N:LNi;

    return-void
.end method

.method public setCacheComposition(Z)V
    .locals 0

    iput-boolean p1, p0, LlU0;->m:Z

    return-void
.end method

.method public setClipTextToBoundingBox(Z)V
    .locals 2

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-boolean v1, v0, LIU0;->w:Z

    if-eq p1, v1, :cond_0

    iput-boolean p1, v0, LIU0;->w:Z

    invoke-virtual {v0}, LIU0;->invalidateSelf()V

    :cond_0
    return-void
.end method

.method public setClipToCompositionBounds(Z)V
    .locals 2

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-boolean v1, v0, LIU0;->p:Z

    if-eq p1, v1, :cond_1

    iput-boolean p1, v0, LIU0;->p:Z

    iget-object v1, v0, LIU0;->q:LMC;

    if-eqz v1, :cond_0

    iput-boolean p1, v1, LMC;->L:Z

    :cond_0
    invoke-virtual {v0}, LIU0;->invalidateSelf()V

    :cond_1
    return-void
.end method

.method public setComposition(LuU0;)V
    .locals 9

    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    const/4 v1, 0x1

    iput-boolean v1, p0, LlU0;->k:Z

    iget-object v2, v0, LIU0;->f:Ljava/util/ArrayList;

    iget-object v3, v0, LIU0;->b:LSU0;

    iget-object v4, v0, LIU0;->a:LuU0;

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-ne v4, p1, :cond_0

    move v1, v6

    goto/16 :goto_3

    :cond_0
    iput-boolean v1, v0, LIU0;->M:Z

    invoke-virtual {v0}, LIU0;->d()V

    iput-object p1, v0, LIU0;->a:LuU0;

    invoke-virtual {v0}, LIU0;->c()V

    iget-object v4, v3, LSU0;->l:LuU0;

    if-nez v4, :cond_1

    move v4, v1

    goto :goto_0

    :cond_1
    move v4, v6

    :goto_0
    iput-object p1, v3, LSU0;->l:LuU0;

    if-eqz v4, :cond_2

    iget v4, v3, LSU0;->j:F

    iget v7, p1, LuU0;->l:F

    invoke-static {v4, v7}, Ljava/lang/Math;->max(FF)F

    move-result v4

    iget v7, v3, LSU0;->k:F

    iget v8, p1, LuU0;->m:F

    invoke-static {v7, v8}, Ljava/lang/Math;->min(FF)F

    move-result v7

    invoke-virtual {v3, v4, v7}, LSU0;->i(FF)V

    goto :goto_1

    :cond_2
    iget v4, p1, LuU0;->l:F

    float-to-int v4, v4

    int-to-float v4, v4

    iget v7, p1, LuU0;->m:F

    float-to-int v7, v7

    int-to-float v7, v7

    invoke-virtual {v3, v4, v7}, LSU0;->i(FF)V

    :goto_1
    iget v4, v3, LSU0;->h:F

    const/4 v7, 0x0

    iput v7, v3, LSU0;->h:F

    iput v7, v3, LSU0;->g:F

    float-to-int v4, v4

    int-to-float v4, v4

    invoke-virtual {v3, v4}, LSU0;->h(F)V

    invoke-virtual {v3}, LSU0;->f()V

    invoke-virtual {v3}, LSU0;->getAnimatedFraction()F

    move-result v3

    invoke-virtual {v0, v3}, LIU0;->w(F)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LHU0;

    if-eqz v4, :cond_3

    invoke-interface {v4}, LHU0;->run()V

    :cond_3
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iget-boolean v2, v0, LIU0;->s:Z

    iget-object v3, p1, LuU0;->a:LYm1;

    iput-boolean v2, v3, LYm1;->a:Z

    invoke-virtual {v0}, LIU0;->e()V

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v2

    instance-of v3, v2, Landroid/widget/ImageView;

    if-eqz v3, :cond_5

    check-cast v2, Landroid/widget/ImageView;

    invoke-virtual {v2, v5}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_5
    :goto_3
    iget-boolean v2, p0, LlU0;->l:Z

    if-eqz v2, :cond_6

    invoke-virtual {v0}, LIU0;->m()V

    :cond_6
    iput-boolean v6, p0, LlU0;->k:Z

    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    if-ne v2, v0, :cond_7

    if-nez v1, :cond_7

    goto :goto_5

    :cond_7
    if-nez v1, :cond_8

    invoke-virtual {v0}, LIU0;->j()Z

    move-result v1

    invoke-virtual {p0, v5}, LlU0;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0, v0}, LlU0;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    if-eqz v1, :cond_8

    invoke-virtual {v0}, LIU0;->o()V

    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    invoke-virtual {p0, p0, v0}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    iget-object v0, p0, LlU0;->o:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LnU0;

    iget-object v1, v1, LnU0;->a:LlU0;

    invoke-static {v1, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->b(LlU0;LuU0;)V

    goto :goto_4

    :cond_9
    :goto_5
    return-void
.end method

.method public setDefaultFontFileExtension(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-object p1, v0, LIU0;->k:Ljava/lang/String;

    invoke-virtual {v0}, LIU0;->i()LXx2;

    move-result-object v0

    if-eqz v0, :cond_0

    iput-object p1, v0, LXx2;->f:Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public setFailureListener(LMU0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LMU0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LlU0;->f:LMU0;

    return-void
.end method

.method public setFallbackResource(I)V
    .locals 0

    iput p1, p0, LlU0;->g:I

    return-void
.end method

.method public setFontAssetDelegate(LCb0;)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-object p1, v0, LIU0;->l:LCb0;

    iget-object v0, v0, LIU0;->i:LXx2;

    if-eqz v0, :cond_0

    iput-object p1, v0, LXx2;->e:Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public setFontMap(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/graphics/Typeface;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v1, v0, LIU0;->j:Ljava/util/Map;

    if-ne p1, v1, :cond_0

    return-void

    :cond_0
    iput-object p1, v0, LIU0;->j:Ljava/util/Map;

    invoke-virtual {v0}, LIU0;->invalidateSelf()V

    return-void
.end method

.method public setFrame(I)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0, p1}, LIU0;->p(I)V

    return-void
.end method

.method public setIgnoreDisabledSystemAnimations(Z)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-boolean p1, v0, LIU0;->d:Z

    return-void
.end method

.method public setImageAssetDelegate(LWq0;)V
    .locals 0

    iget-object p1, p0, LlU0;->h:LIU0;

    iget-object p1, p1, LIU0;->g:LHS;

    return-void
.end method

.method public setImageAssetsFolder(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-object p1, v0, LIU0;->h:Ljava/lang/String;

    return-void
.end method

.method public setImageBitmap(Landroid/graphics/Bitmap;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LlU0;->j:I

    const/4 v0, 0x0

    iput-object v0, p0, LlU0;->i:Ljava/lang/String;

    invoke-virtual {p0}, LlU0;->b()V

    invoke-super {p0, p1}, Lvf;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LlU0;->j:I

    const/4 v0, 0x0

    iput-object v0, p0, LlU0;->i:Ljava/lang/String;

    invoke-virtual {p0}, LlU0;->b()V

    invoke-super {p0, p1}, Lvf;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setImageResource(I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LlU0;->j:I

    const/4 v0, 0x0

    iput-object v0, p0, LlU0;->i:Ljava/lang/String;

    invoke-virtual {p0}, LlU0;->b()V

    invoke-super {p0, p1}, Lvf;->setImageResource(I)V

    return-void
.end method

.method public setMaintainOriginalImageBounds(Z)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-boolean p1, v0, LIU0;->o:Z

    return-void
.end method

.method public setMaxFrame(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0, p1}, LIU0;->q(I)V

    return-void
.end method

.method public setMaxFrame(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0, p1}, LIU0;->r(Ljava/lang/String;)V

    return-void
.end method

.method public setMaxProgress(F)V
    .locals 4

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v1, v0, LIU0;->a:LuU0;

    if-nez v1, :cond_0

    iget-object v1, v0, LIU0;->f:Ljava/util/ArrayList;

    new-instance v2, LFU0;

    const/4 v3, 0x0

    invoke-direct {v2, v0, p1, v3}, LFU0;-><init>(LIU0;FI)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    iget-object v0, v0, LIU0;->b:LSU0;

    iget v2, v1, LuU0;->l:F

    iget v1, v1, LuU0;->m:F

    invoke-static {v2, v1, p1}, Lz01;->f(FFF)F

    move-result p1

    iget v1, v0, LSU0;->j:F

    invoke-virtual {v0, v1, p1}, LSU0;->i(FF)V

    return-void
.end method

.method public setMinAndMaxFrame(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0, p1}, LIU0;->t(Ljava/lang/String;)V

    return-void
.end method

.method public setMinFrame(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0, p1}, LIU0;->u(I)V

    return-void
.end method

.method public setMinFrame(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0, p1}, LIU0;->v(Ljava/lang/String;)V

    return-void
.end method

.method public setMinProgress(F)V
    .locals 4

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v1, v0, LIU0;->a:LuU0;

    if-nez v1, :cond_0

    iget-object v1, v0, LIU0;->f:Ljava/util/ArrayList;

    new-instance v2, LFU0;

    const/4 v3, 0x1

    invoke-direct {v2, v0, p1, v3}, LFU0;-><init>(LIU0;FI)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    iget v2, v1, LuU0;->l:F

    iget v1, v1, LuU0;->m:F

    invoke-static {v2, v1, p1}, Lz01;->f(FFF)F

    move-result p1

    float-to-int p1, p1

    invoke-virtual {v0, p1}, LIU0;->u(I)V

    return-void
.end method

.method public setOutlineMasksAndMattes(Z)V
    .locals 2

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-boolean v1, v0, LIU0;->t:Z

    if-ne v1, p1, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean p1, v0, LIU0;->t:Z

    iget-object v0, v0, LIU0;->q:LMC;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, LMC;->q(Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method public setPerformanceTrackingEnabled(Z)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-boolean p1, v0, LIU0;->s:Z

    iget-object v0, v0, LIU0;->a:LuU0;

    if-eqz v0, :cond_0

    iget-object v0, v0, LuU0;->a:LYm1;

    iput-boolean p1, v0, LYm1;->a:Z

    :cond_0
    return-void
.end method

.method public setProgress(F)V
    .locals 2

    iget-object v0, p0, LlU0;->n:Ljava/util/HashSet;

    sget-object v1, LjU0;->b:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LlU0;->h:LIU0;

    invoke-virtual {v0, p1}, LIU0;->w(F)V

    return-void
.end method

.method public setRenderMode(LOG1;)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-object p1, v0, LIU0;->x:LOG1;

    invoke-virtual {v0}, LIU0;->e()V

    return-void
.end method

.method public setRepeatCount(I)V
    .locals 2

    iget-object v0, p0, LlU0;->n:Ljava/util/HashSet;

    sget-object v1, LjU0;->d:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    return-void
.end method

.method public setRepeatMode(I)V
    .locals 2

    iget-object v0, p0, LlU0;->n:Ljava/util/HashSet;

    sget-object v1, LjU0;->c:LjU0;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    invoke-virtual {v0, p1}, LSU0;->setRepeatMode(I)V

    return-void
.end method

.method public setSafeMode(Z)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-boolean p1, v0, LIU0;->e:Z

    return-void
.end method

.method public setSpeed(F)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    iput p1, v0, LSU0;->d:F

    return-void
.end method

.method public setTextDelegate(Lx72;)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iput-object p1, v0, LIU0;->m:Lx72;

    return-void
.end method

.method public setUseCompositionFrameRate(Z)V
    .locals 1

    iget-object v0, p0, LlU0;->h:LIU0;

    iget-object v0, v0, LIU0;->b:LSU0;

    iput-boolean p1, v0, LSU0;->n:Z

    return-void
.end method

.method public final unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    iget-boolean v0, p0, LlU0;->k:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LlU0;->h:LIU0;

    if-ne p1, v0, :cond_0

    invoke-virtual {v0}, LIU0;->j()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, p0, LlU0;->l:Z

    invoke-virtual {v0}, LIU0;->l()V

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, LlU0;->k:Z

    if-nez v0, :cond_1

    instance-of v0, p1, LIU0;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, LIU0;

    invoke-virtual {v0}, LIU0;->j()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, LIU0;->l()V

    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method
