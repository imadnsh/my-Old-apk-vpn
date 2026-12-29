.class public final LJY1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final p:LnY;

.field public static final q:LnY;

.field public static final r:LnY;

.field public static final s:LnY;

.field public static final t:LnY;

.field public static final u:LnY;


# instance fields
.field public a:F

.field public b:F

.field public c:Z

.field public final d:LeT1;

.field public final e:LK8;

.field public f:Z

.field public g:F

.field public h:F

.field public i:J

.field public j:F

.field public final k:Ljava/util/ArrayList;

.field public final l:Ljava/util/ArrayList;

.field public m:LKY1;

.field public n:F

.field public o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LnY;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LnY;-><init>(I)V

    sput-object v0, LJY1;->p:LnY;

    new-instance v0, LnY;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LnY;-><init>(I)V

    sput-object v0, LJY1;->q:LnY;

    new-instance v0, LnY;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LnY;-><init>(I)V

    sput-object v0, LJY1;->r:LnY;

    new-instance v0, LnY;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LnY;-><init>(I)V

    sput-object v0, LJY1;->s:LnY;

    new-instance v0, LnY;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LnY;-><init>(I)V

    sput-object v0, LJY1;->t:LnY;

    new-instance v0, LnY;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LnY;-><init>(I)V

    sput-object v0, LJY1;->u:LnY;

    return-void
.end method

.method public constructor <init>(LHh;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, LJY1;-><init>(LHh;I)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LJY1;->m:LKY1;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 3
    iput p1, p0, LJY1;->n:F

    .line 4
    iput-boolean v0, p0, LJY1;->o:Z

    return-void
.end method

.method public constructor <init>(LHh;I)V
    .locals 2

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x0

    .line 6
    iput p2, p0, LJY1;->a:F

    const p2, 0x7f7fffff    # Float.MAX_VALUE

    .line 7
    iput p2, p0, LJY1;->b:F

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, LJY1;->c:Z

    .line 9
    iput-boolean v0, p0, LJY1;->f:Z

    .line 10
    iput p2, p0, LJY1;->g:F

    const p2, -0x800001

    .line 11
    iput p2, p0, LJY1;->h:F

    const-wide/16 v0, 0x0

    .line 12
    iput-wide v0, p0, LJY1;->i:J

    .line 13
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LJY1;->k:Ljava/util/ArrayList;

    .line 14
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LJY1;->l:Ljava/util/ArrayList;

    const/4 p2, 0x0

    .line 15
    iput-object p2, p0, LJY1;->d:LeT1;

    .line 16
    new-instance p2, LoY;

    invoke-direct {p2, p1}, LoY;-><init>(LHh;)V

    iput-object p2, p0, LJY1;->e:LK8;

    const/high16 p1, 0x3f800000    # 1.0f

    .line 17
    iput p1, p0, LJY1;->j:F

    return-void
.end method

.method public constructor <init>(LeT1;LK8;)V
    .locals 4

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 19
    iput v0, p0, LJY1;->a:F

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 20
    iput v0, p0, LJY1;->b:F

    const/4 v1, 0x0

    .line 21
    iput-boolean v1, p0, LJY1;->c:Z

    .line 22
    iput-boolean v1, p0, LJY1;->f:Z

    .line 23
    iput v0, p0, LJY1;->g:F

    const v2, -0x800001

    .line 24
    iput v2, p0, LJY1;->h:F

    const-wide/16 v2, 0x0

    .line 25
    iput-wide v2, p0, LJY1;->i:J

    .line 26
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, LJY1;->k:Ljava/util/ArrayList;

    .line 27
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, LJY1;->l:Ljava/util/ArrayList;

    .line 28
    iput-object p1, p0, LJY1;->d:LeT1;

    .line 29
    iput-object p2, p0, LJY1;->e:LK8;

    .line 30
    sget-object p1, LJY1;->r:LnY;

    if-eq p2, p1, :cond_4

    sget-object p1, LJY1;->s:LnY;

    if-eq p2, p1, :cond_4

    sget-object p1, LJY1;->t:LnY;

    if-ne p2, p1, :cond_0

    goto :goto_1

    .line 31
    :cond_0
    sget-object p1, LJY1;->u:LnY;

    if-ne p2, p1, :cond_1

    const/high16 p1, 0x3b800000    # 0.00390625f

    .line 32
    iput p1, p0, LJY1;->j:F

    goto :goto_2

    .line 33
    :cond_1
    sget-object p1, LJY1;->p:LnY;

    if-eq p2, p1, :cond_3

    sget-object p1, LJY1;->q:LnY;

    if-ne p2, p1, :cond_2

    goto :goto_0

    :cond_2
    const/high16 p1, 0x3f800000    # 1.0f

    .line 34
    iput p1, p0, LJY1;->j:F

    goto :goto_2

    :cond_3
    :goto_0
    const p1, 0x3b03126f    # 0.002f

    .line 35
    iput p1, p0, LJY1;->j:F

    goto :goto_2

    :cond_4
    :goto_1
    const p1, 0x3dcccccd    # 0.1f

    .line 36
    iput p1, p0, LJY1;->j:F

    :goto_2
    const/4 p1, 0x0

    .line 37
    iput-object p1, p0, LJY1;->m:LKY1;

    .line 38
    iput v0, p0, LJY1;->n:F

    .line 39
    iput-boolean v1, p0, LJY1;->o:Z

    return-void
.end method

.method public static d()Lbd;
    .locals 5

    sget-object v0, Lbd;->i:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v1, Lbd;

    new-instance v2, Lgz2;

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, Lgz2;-><init>(IB)V

    invoke-direct {v1, v2}, Lbd;-><init>(Lgz2;)V

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :cond_0
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lbd;

    return-object v0
.end method


# virtual methods
.method public final a(F)V
    .locals 3

    iget-boolean v0, p0, LJY1;->f:Z

    if-eqz v0, :cond_0

    iput p1, p0, LJY1;->n:F

    return-void

    :cond_0
    iget-object v0, p0, LJY1;->m:LKY1;

    if-nez v0, :cond_1

    new-instance v0, LKY1;

    invoke-direct {v0, p1}, LKY1;-><init>(F)V

    iput-object v0, p0, LJY1;->m:LKY1;

    :cond_1
    iget-object v0, p0, LJY1;->m:LKY1;

    float-to-double v1, p1

    iput-wide v1, v0, LKY1;->i:D

    invoke-virtual {p0}, LJY1;->g()V

    return-void
.end method

.method public final b()V
    .locals 5

    invoke-static {}, LJY1;->d()Lbd;

    move-result-object v0

    invoke-virtual {v0}, Lbd;->a()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, LJY1;->f:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LJY1;->c(Z)V

    :cond_0
    iget v0, p0, LJY1;->n:F

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    cmpl-float v2, v0, v1

    if-eqz v2, :cond_2

    iget-object v2, p0, LJY1;->m:LKY1;

    if-nez v2, :cond_1

    new-instance v2, LKY1;

    invoke-direct {v2, v0}, LKY1;-><init>(F)V

    iput-object v2, p0, LJY1;->m:LKY1;

    goto :goto_0

    :cond_1
    float-to-double v3, v0

    iput-wide v3, v2, LKY1;->i:D

    :goto_0
    iput v1, p0, LJY1;->n:F

    :cond_2
    return-void

    :cond_3
    new-instance v0, Landroid/util/AndroidRuntimeException;

    const-string v1, "Animations may only be canceled from the same thread as the animation handler"

    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c(Z)V
    .locals 13

    const/4 v0, 0x0

    iput-boolean v0, p0, LJY1;->f:Z

    invoke-static {}, LJY1;->d()Lbd;

    move-result-object v1

    iget-object v2, v1, Lbd;->a:LcU1;

    invoke-virtual {v2, p0}, LcU1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v1, Lbd;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v3

    const/4 v4, 0x1

    if-ltz v3, :cond_0

    const/4 v5, 0x0

    invoke-virtual {v2, v3, v5}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    iput-boolean v4, v1, Lbd;->f:Z

    :cond_0
    const-wide/16 v1, 0x0

    iput-wide v1, p0, LJY1;->i:J

    iput-boolean v0, p0, LJY1;->c:Z

    :goto_0
    iget-object v1, p0, LJY1;->k:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v0, v2, :cond_9

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_8

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LhG0;

    iget v2, p0, LJY1;->b:F

    iget v3, v1, LhG0;->a:I

    iget-object v1, v1, LhG0;->b:Ljava/lang/Object;

    packed-switch v3, :pswitch_data_0

    check-cast v1, LWd2;

    iget-object v3, v1, LWd2;->h:Lle2;

    if-nez p1, :cond_8

    const/high16 v5, 0x3f800000    # 1.0f

    cmpg-float v2, v2, v5

    sget-object v5, LqP1;->c:LqP1;

    const/4 v6, 0x0

    if-gez v2, :cond_2

    iget-wide v7, v3, Lce2;->z:J

    invoke-virtual {v3, v6}, Lle2;->P(I)Lce2;

    move-result-object v2

    iget-object v6, v2, Lce2;->t:Lce2;

    const/4 v9, 0x0

    iput-object v9, v2, Lce2;->t:Lce2;

    iget-wide v9, v1, LWd2;->a:J

    const-wide/16 v11, -0x1

    invoke-virtual {v3, v11, v12, v9, v10}, Lle2;->F(JJ)V

    invoke-virtual {v3, v7, v8, v11, v12}, Lle2;->F(JJ)V

    iput-wide v7, v1, LWd2;->a:J

    iget-object v1, v1, LWd2;->g:Ljava/lang/Runnable;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    :cond_1
    iget-object v1, v3, Lce2;->v:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    if-eqz v6, :cond_8

    const/4 v1, 0x1

    invoke-virtual {v6, v6, v5, v1}, Lce2;->y(Lce2;LqP1;Z)V

    goto/16 :goto_1

    :cond_2
    invoke-virtual {v3, v3, v5, v6}, Lce2;->y(Lce2;LqP1;Z)V

    goto :goto_1

    :pswitch_0
    check-cast v1, LjG0;

    iget-object v2, v1, LjG0;->f:Ljava/lang/Object;

    check-cast v2, LJY1;

    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const/4 v2, 0x0

    iput-object v2, v1, LjG0;->f:Ljava/lang/Object;

    :cond_3
    iget-object v2, v1, LjG0;->b:Ljava/lang/Object;

    check-cast v2, Lxt2;

    if-nez v2, :cond_4

    iget-object v1, v1, LjG0;->c:Ljava/lang/Object;

    check-cast v1, Landroid/os/CancellationSignal;

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Landroid/os/CancellationSignal;->cancel()V

    goto :goto_1

    :cond_4
    iget-object v3, v2, Lxt2;->a:LQ22;

    invoke-virtual {v2}, Lxt2;->b()LSw0;

    move-result-object v5

    iget v5, v5, LSw0;->d:I

    iget-object v6, v3, LQ22;->a:Ljava/lang/Object;

    check-cast v6, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v6}, LwX1;->g(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    move-result-object v6

    invoke-static {v6}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v6

    iget v6, v6, LSw0;->d:I

    iget-object v7, v3, LQ22;->a:Ljava/lang/Object;

    check-cast v7, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v7}, Lwt2;->e(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    move-result-object v7

    invoke-static {v7}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v7

    iget v7, v7, LSw0;->d:I

    const/4 v8, 0x1

    if-ne v5, v6, :cond_5

    invoke-virtual {v2, v8}, Lxt2;->a(Z)V

    goto :goto_1

    :cond_5
    if-ne v5, v7, :cond_6

    const/4 v1, 0x0

    invoke-virtual {v2, v1}, Lxt2;->a(Z)V

    goto :goto_1

    :cond_6
    iget-object v3, v3, LQ22;->a:Ljava/lang/Object;

    check-cast v3, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v3}, LwX1;->b(Landroid/view/WindowInsetsAnimationController;)F

    move-result v3

    const v5, 0x3e19999a    # 0.15f

    cmpl-float v3, v3, v5

    if-ltz v3, :cond_7

    iget-boolean v1, v1, LjG0;->a:Z

    xor-int/2addr v1, v8

    invoke-virtual {v2, v1}, Lxt2;->a(Z)V

    goto :goto_1

    :cond_7
    iget-boolean v1, v1, LjG0;->a:Z

    invoke-virtual {v2, v1}, Lxt2;->a(Z)V

    :cond_8
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_0

    :cond_9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result p1

    sub-int/2addr p1, v4

    :goto_2
    if-ltz p1, :cond_b

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_a

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_a
    add-int/lit8 p1, p1, -0x1

    goto :goto_2

    :cond_b
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e(F)V
    .locals 7

    iget-object v0, p0, LJY1;->e:LK8;

    iget-object v1, p0, LJY1;->d:LeT1;

    invoke-virtual {v0, v1, p1}, LK8;->u0(LeT1;F)V

    const/4 p1, 0x0

    :goto_0
    iget-object v0, p0, LJY1;->l:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge p1, v1, :cond_1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LWd2;

    iget v1, p0, LJY1;->b:F

    iget-object v2, v0, LWd2;->h:Lle2;

    iget-wide v3, v2, Lce2;->z:J

    const-wide/16 v5, 0x1

    add-long/2addr v3, v5

    float-to-double v5, v1

    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    move-result-wide v5

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    const-wide/16 v5, -0x1

    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    iget-wide v5, v0, LWd2;->a:J

    invoke-virtual {v2, v3, v4, v5, v6}, Lle2;->F(JJ)V

    iput-wide v3, v0, LWd2;->a:J

    :cond_0
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    :goto_1
    if-ltz p1, :cond_3

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_2
    add-int/lit8 p1, p1, -0x1

    goto :goto_1

    :cond_3
    return-void
.end method

.method public final f()V
    .locals 4

    iget-object v0, p0, LJY1;->m:LKY1;

    iget-wide v0, v0, LKY1;->b:D

    const-wide/16 v2, 0x0

    cmpl-double v0, v0, v2

    if-lez v0, :cond_2

    invoke-static {}, LJY1;->d()Lbd;

    move-result-object v0

    invoke-virtual {v0}, Lbd;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, LJY1;->f:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LJY1;->o:Z

    :cond_0
    return-void

    :cond_1
    new-instance v0, Landroid/util/AndroidRuntimeException;

    const-string v1, "Animations may only be started on the same thread as the animation handler"

    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Spring animations can only come to an end when there is damping"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final g()V
    .locals 6

    iget-object v0, p0, LJY1;->m:LKY1;

    if-eqz v0, :cond_8

    iget-wide v1, v0, LKY1;->i:D

    double-to-float v1, v1

    float-to-double v1, v1

    iget v3, p0, LJY1;->g:F

    float-to-double v3, v3

    cmpl-double v3, v1, v3

    if-gtz v3, :cond_7

    iget v3, p0, LJY1;->h:F

    float-to-double v3, v3

    cmpg-double v1, v1, v3

    if-ltz v1, :cond_6

    iget v1, p0, LJY1;->j:F

    const/high16 v2, 0x3f400000    # 0.75f

    mul-float/2addr v1, v2

    float-to-double v1, v1

    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    move-result-wide v1

    iput-wide v1, v0, LKY1;->d:D

    const-wide v3, 0x404f400000000000L    # 62.5

    mul-double/2addr v1, v3

    iput-wide v1, v0, LKY1;->e:D

    invoke-static {}, LJY1;->d()Lbd;

    move-result-object v0

    invoke-virtual {v0}, Lbd;->a()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-boolean v0, p0, LJY1;->f:Z

    if-nez v0, :cond_4

    if-nez v0, :cond_4

    const/4 v0, 0x1

    iput-boolean v0, p0, LJY1;->f:Z

    iget-boolean v0, p0, LJY1;->c:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LJY1;->e:LK8;

    iget-object v1, p0, LJY1;->d:LeT1;

    invoke-virtual {v0, v1}, LK8;->P(LeT1;)F

    move-result v0

    iput v0, p0, LJY1;->b:F

    :cond_0
    iget v0, p0, LJY1;->b:F

    iget v1, p0, LJY1;->g:F

    cmpl-float v1, v0, v1

    if-gtz v1, :cond_3

    iget v1, p0, LJY1;->h:F

    cmpg-float v0, v0, v1

    if-ltz v0, :cond_3

    invoke-static {}, LJY1;->d()Lbd;

    move-result-object v0

    iget-object v1, v0, Lbd;->b:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-nez v2, :cond_2

    iget-object v2, v0, Lbd;->e:Lgz2;

    iget-object v3, v0, Lbd;->d:Lk5;

    iget-object v2, v2, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, Landroid/view/Choreographer;

    new-instance v4, Lad;

    const/4 v5, 0x0

    invoke-direct {v4, v3, v5}, Lad;-><init>(Ljava/lang/Runnable;I)V

    invoke-virtual {v2, v4}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x21

    if-lt v2, v3, :cond_2

    invoke-static {}, LR2;->a()F

    move-result v2

    iput v2, v0, Lbd;->g:F

    iget-object v2, v0, Lbd;->h:LQz0;

    if-nez v2, :cond_1

    new-instance v2, LQz0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v0, v2, LQz0;->b:Ljava/lang/Object;

    iput-object v2, v0, Lbd;->h:LQz0;

    :cond_1
    iget-object v0, v0, Lbd;->h:LQz0;

    iget-object v2, v0, LQz0;->a:Ljava/lang/Object;

    check-cast v2, LZc;

    if-nez v2, :cond_2

    new-instance v2, LZc;

    invoke-direct {v2, v0}, LZc;-><init>(LQz0;)V

    iput-object v2, v0, LQz0;->a:Ljava/lang/Object;

    invoke-static {v2}, LR2;->D(LZc;)Z

    :cond_2
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Starting value need to be in between min value and max value"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    return-void

    :cond_5
    new-instance v0, Landroid/util/AndroidRuntimeException;

    const-string v1, "Animations may only be started on the same thread as the animation handler"

    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Final position of the spring cannot be less than the min value."

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Final position of the spring cannot be greater than the max value."

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Incomplete SpringAnimation: Either final position or a spring force needs to be set."

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
