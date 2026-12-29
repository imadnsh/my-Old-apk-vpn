.class public final LXt2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final w:Ljava/util/WeakHashMap;


# instance fields
.field public final a:LHb;

.field public final b:LHb;

.field public final c:LHb;

.field public final d:LHb;

.field public final e:LHb;

.field public final f:LHb;

.field public final g:LHb;

.field public final h:LHb;

.field public final i:LHb;

.field public final j:LFl2;

.field public final k:LOl1;

.field public final l:LSi2;

.field public final m:LFl2;

.field public final n:LFl2;

.field public final o:LFl2;

.field public final p:LFl2;

.field public final q:LFl2;

.field public final r:LFl2;

.field public final s:LFl2;

.field public final t:Z

.field public u:I

.field public final v:LXw0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    sput-object v0, LXt2;->w:Ljava/util/WeakHashMap;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 16

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const-string v1, "captionBar"

    const/4 v2, 0x4

    invoke-static {v2, v1}, Lyj1;->c(ILjava/lang/String;)LHb;

    move-result-object v1

    iput-object v1, v0, LXt2;->a:LHb;

    const-string v3, "displayCutout"

    const/16 v4, 0x80

    invoke-static {v4, v3}, Lyj1;->c(ILjava/lang/String;)LHb;

    move-result-object v3

    iput-object v3, v0, LXt2;->b:LHb;

    const-string v5, "ime"

    const/16 v6, 0x8

    invoke-static {v6, v5}, Lyj1;->c(ILjava/lang/String;)LHb;

    move-result-object v5

    iput-object v5, v0, LXt2;->c:LHb;

    const-string v7, "mandatorySystemGestures"

    const/16 v8, 0x20

    invoke-static {v8, v7}, Lyj1;->c(ILjava/lang/String;)LHb;

    move-result-object v7

    iput-object v7, v0, LXt2;->d:LHb;

    const-string v9, "navigationBars"

    const/4 v10, 0x2

    invoke-static {v10, v9}, Lyj1;->c(ILjava/lang/String;)LHb;

    move-result-object v9

    iput-object v9, v0, LXt2;->e:LHb;

    const-string v11, "statusBars"

    const/4 v12, 0x1

    invoke-static {v12, v11}, Lyj1;->c(ILjava/lang/String;)LHb;

    move-result-object v11

    iput-object v11, v0, LXt2;->f:LHb;

    const-string v13, "systemBars"

    const/16 v14, 0x207

    invoke-static {v14, v13}, Lyj1;->c(ILjava/lang/String;)LHb;

    move-result-object v13

    iput-object v13, v0, LXt2;->g:LHb;

    const-string v15, "systemGestures"

    const/16 v8, 0x10

    invoke-static {v8, v15}, Lyj1;->c(ILjava/lang/String;)LHb;

    move-result-object v15

    iput-object v15, v0, LXt2;->h:LHb;

    const-string v8, "tappableElement"

    const/16 v6, 0x40

    invoke-static {v6, v8}, Lyj1;->c(ILjava/lang/String;)LHb;

    move-result-object v8

    iput-object v8, v0, LXt2;->i:LHb;

    new-instance v4, LFl2;

    new-instance v6, Lax0;

    const/4 v14, 0x0

    invoke-direct {v6, v14, v14, v14, v14}, Lax0;-><init>(IIII)V

    const-string v14, "waterfall"

    invoke-direct {v4, v6, v14}, LFl2;-><init>(Lax0;Ljava/lang/String;)V

    iput-object v4, v0, LXt2;->j:LFl2;

    const/4 v6, 0x0

    invoke-static {v6}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v14

    iput-object v14, v0, LXt2;->k:LOl1;

    new-instance v14, LSi2;

    invoke-direct {v14, v13, v5}, LSi2;-><init>(Llt2;Llt2;)V

    new-instance v6, LSi2;

    invoke-direct {v6, v14, v3}, LSi2;-><init>(Llt2;Llt2;)V

    new-instance v14, LSi2;

    invoke-direct {v14, v8, v7}, LSi2;-><init>(Llt2;Llt2;)V

    new-instance v12, LSi2;

    invoke-direct {v12, v14, v15}, LSi2;-><init>(Llt2;Llt2;)V

    new-instance v14, LSi2;

    invoke-direct {v14, v12, v4}, LSi2;-><init>(Llt2;Llt2;)V

    new-instance v4, LSi2;

    invoke-direct {v4, v6, v14}, LSi2;-><init>(Llt2;Llt2;)V

    iput-object v4, v0, LXt2;->l:LSi2;

    const-string v4, "captionBarIgnoringVisibility"

    invoke-static {v2, v4}, Lyj1;->e(ILjava/lang/String;)LFl2;

    move-result-object v4

    iput-object v4, v0, LXt2;->m:LFl2;

    const-string v4, "navigationBarsIgnoringVisibility"

    invoke-static {v10, v4}, Lyj1;->e(ILjava/lang/String;)LFl2;

    move-result-object v4

    iput-object v4, v0, LXt2;->n:LFl2;

    const-string v4, "statusBarsIgnoringVisibility"

    const/4 v6, 0x1

    invoke-static {v6, v4}, Lyj1;->e(ILjava/lang/String;)LFl2;

    move-result-object v4

    iput-object v4, v0, LXt2;->o:LFl2;

    const-string v4, "systemBarsIgnoringVisibility"

    const/16 v6, 0x207

    invoke-static {v6, v4}, Lyj1;->e(ILjava/lang/String;)LFl2;

    move-result-object v4

    iput-object v4, v0, LXt2;->p:LFl2;

    const-string v4, "tappableElementIgnoringVisibility"

    const/16 v6, 0x40

    invoke-static {v6, v4}, Lyj1;->e(ILjava/lang/String;)LFl2;

    move-result-object v4

    iput-object v4, v0, LXt2;->q:LFl2;

    new-instance v4, LFl2;

    new-instance v6, Lax0;

    const/4 v12, 0x0

    invoke-direct {v6, v12, v12, v12, v12}, Lax0;-><init>(IIII)V

    const-string v14, "imeAnimationTarget"

    invoke-direct {v4, v6, v14}, LFl2;-><init>(Lax0;Ljava/lang/String;)V

    iput-object v4, v0, LXt2;->r:LFl2;

    new-instance v4, LFl2;

    new-instance v6, Lax0;

    invoke-direct {v6, v12, v12, v12, v12}, Lax0;-><init>(IIII)V

    const-string v14, "imeAnimationSource"

    invoke-direct {v4, v6, v14}, LFl2;-><init>(Lax0;Ljava/lang/String;)V

    iput-object v4, v0, LXt2;->s:LFl2;

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    instance-of v6, v4, Landroid/view/View;

    if-eqz v6, :cond_0

    check-cast v4, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_1

    const v6, 0x7f0a0124

    invoke-virtual {v4, v6}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v4

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    :goto_1
    instance-of v6, v4, Ljava/lang/Boolean;

    if-eqz v6, :cond_2

    move-object v6, v4

    check-cast v6, Ljava/lang/Boolean;

    goto :goto_2

    :cond_2
    const/4 v6, 0x0

    :goto_2
    if-eqz v6, :cond_3

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    goto :goto_3

    :cond_3
    move v14, v12

    :goto_3
    iput-boolean v14, v0, LXt2;->t:Z

    new-instance v4, LXw0;

    invoke-direct {v4, v0}, LXw0;-><init>(LXt2;)V

    iput-object v4, v0, LXt2;->v:LXw0;

    sget-object v4, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static/range {p1 .. p1}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object v4

    if-eqz v4, :cond_4

    iget-object v4, v4, LQt2;->a:LMt2;

    invoke-virtual {v4, v2}, LMt2;->q(I)Z

    move-result v2

    invoke-virtual {v1, v2}, LHb;->f(Z)V

    const/16 v1, 0x80

    invoke-virtual {v4, v1}, LMt2;->q(I)Z

    move-result v1

    invoke-virtual {v3, v1}, LHb;->f(Z)V

    const/16 v1, 0x8

    invoke-virtual {v4, v1}, LMt2;->q(I)Z

    move-result v1

    invoke-virtual {v5, v1}, LHb;->f(Z)V

    const/16 v1, 0x20

    invoke-virtual {v4, v1}, LMt2;->q(I)Z

    move-result v1

    invoke-virtual {v7, v1}, LHb;->f(Z)V

    invoke-virtual {v4, v10}, LMt2;->q(I)Z

    move-result v1

    invoke-virtual {v9, v1}, LHb;->f(Z)V

    const/4 v6, 0x1

    invoke-virtual {v4, v6}, LMt2;->q(I)Z

    move-result v1

    invoke-virtual {v11, v1}, LHb;->f(Z)V

    const/16 v6, 0x207

    invoke-virtual {v4, v6}, LMt2;->q(I)Z

    move-result v1

    invoke-virtual {v13, v1}, LHb;->f(Z)V

    const/16 v1, 0x10

    invoke-virtual {v4, v1}, LMt2;->q(I)Z

    move-result v1

    invoke-virtual {v15, v1}, LHb;->f(Z)V

    const/16 v6, 0x40

    invoke-virtual {v4, v6}, LMt2;->q(I)Z

    move-result v1

    invoke-virtual {v8, v1}, LHb;->f(Z)V

    :cond_4
    return-void
.end method

.method public static b(LXt2;LQt2;)V
    .locals 5

    iget-object v0, p0, LXt2;->a:LHb;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, LHb;->g(LQt2;I)V

    iget-object v0, p0, LXt2;->c:LHb;

    invoke-virtual {v0, p1, v1}, LHb;->g(LQt2;I)V

    iget-object v0, p0, LXt2;->b:LHb;

    invoke-virtual {v0, p1, v1}, LHb;->g(LQt2;I)V

    iget-object v0, p0, LXt2;->e:LHb;

    invoke-virtual {v0, p1, v1}, LHb;->g(LQt2;I)V

    iget-object v0, p0, LXt2;->f:LHb;

    invoke-virtual {v0, p1, v1}, LHb;->g(LQt2;I)V

    iget-object v0, p0, LXt2;->g:LHb;

    invoke-virtual {v0, p1, v1}, LHb;->g(LQt2;I)V

    iget-object v0, p0, LXt2;->h:LHb;

    invoke-virtual {v0, p1, v1}, LHb;->g(LQt2;I)V

    iget-object v0, p0, LXt2;->i:LHb;

    invoke-virtual {v0, p1, v1}, LHb;->g(LQt2;I)V

    iget-object v0, p0, LXt2;->d:LHb;

    invoke-virtual {v0, p1, v1}, LHb;->g(LQt2;I)V

    iget-object v0, p0, LXt2;->m:LFl2;

    const/4 v2, 0x4

    iget-object v3, p1, LQt2;->a:LMt2;

    invoke-virtual {v3, v2}, LMt2;->h(I)LSw0;

    move-result-object v2

    invoke-static {v2}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v2

    invoke-virtual {v0, v2}, LFl2;->f(Lax0;)V

    iget-object v0, p0, LXt2;->n:LFl2;

    iget-object v2, p1, LQt2;->a:LMt2;

    const/4 v3, 0x2

    invoke-virtual {v2, v3}, LMt2;->h(I)LSw0;

    move-result-object v2

    invoke-static {v2}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v2

    invoke-virtual {v0, v2}, LFl2;->f(Lax0;)V

    iget-object v0, p0, LXt2;->o:LFl2;

    iget-object v2, p1, LQt2;->a:LMt2;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LMt2;->h(I)LSw0;

    move-result-object v2

    invoke-static {v2}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v2

    invoke-virtual {v0, v2}, LFl2;->f(Lax0;)V

    iget-object v0, p0, LXt2;->p:LFl2;

    const/16 v2, 0x207

    iget-object v4, p1, LQt2;->a:LMt2;

    invoke-virtual {v4, v2}, LMt2;->h(I)LSw0;

    move-result-object v2

    invoke-static {v2}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v2

    invoke-virtual {v0, v2}, LFl2;->f(Lax0;)V

    iget-object v0, p0, LXt2;->q:LFl2;

    const/16 v2, 0x40

    iget-object v4, p1, LQt2;->a:LMt2;

    invoke-virtual {v4, v2}, LMt2;->h(I)LSw0;

    move-result-object v2

    invoke-static {v2}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v2

    invoke-virtual {v0, v2}, LFl2;->f(Lax0;)V

    iget-object p1, p1, LQt2;->a:LMt2;

    invoke-virtual {p1}, LMt2;->f()LKU;

    move-result-object p1

    iget-object v0, p0, LXt2;->j:LFl2;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LKU;->a()LSw0;

    move-result-object v2

    goto :goto_0

    :cond_0
    sget-object v2, LSw0;->e:LSw0;

    :goto_0
    invoke-static {v2}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v2

    invoke-virtual {v0, v2}, LFl2;->f(Lax0;)V

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1f

    if-lt v2, v4, :cond_1

    iget-object p1, p1, LKU;->a:Landroid/view/DisplayCutout;

    invoke-static {p1}, Lwe;->b(Landroid/view/DisplayCutout;)Landroid/graphics/Path;

    move-result-object p1

    goto :goto_1

    :cond_1
    move-object p1, v0

    :goto_1
    if-eqz p1, :cond_2

    new-instance v0, Lia;

    invoke-direct {v0, p1}, Lia;-><init>(Landroid/graphics/Path;)V

    :cond_2
    iget-object p0, p0, LXt2;->k:LOl1;

    invoke-virtual {p0, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    sget-object p0, LVW1;->c:Ljava/lang/Object;

    monitor-enter p0

    :try_start_0
    sget-object p1, LVW1;->j:LJh0;

    iget-object p1, p1, LT31;->h:LP31;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, LP31;->h()Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne p1, v3, :cond_3

    move v1, v3

    :cond_3
    monitor-exit p0

    if-eqz v1, :cond_4

    invoke-static {}, LVW1;->a()V

    :cond_4
    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method


# virtual methods
.method public final a(Landroid/view/View;)V
    .locals 2

    iget v0, p0, LXt2;->u:I

    if-nez v0, :cond_1

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    iget-object v0, p0, LXt2;->v:LXw0;

    invoke-static {p1, v0}, Lpn2;->m(Landroid/view/View;LLd1;)V

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    invoke-static {p1, v0}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    :cond_1
    iget p1, p0, LXt2;->u:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LXt2;->u:I

    return-void
.end method
