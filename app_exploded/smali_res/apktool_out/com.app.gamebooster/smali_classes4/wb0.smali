.class public final Lwb0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public final i:Ljava/lang/Object;

.field public final j:Ljava/lang/Object;

.field public final k:Ljava/lang/Object;

.field public final l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Lnz0;Ljava/util/concurrent/Executor;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serviceIntent"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "executor"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p2, p0, Lwb0;->b:Ljava/lang/Object;

    .line 14
    iput-object p4, p0, Lwb0;->c:Ljava/lang/Object;

    .line 15
    iput-object p5, p0, Lwb0;->d:Ljava/lang/Object;

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lwb0;->e:Ljava/lang/Object;

    .line 17
    new-instance p2, LM21;

    invoke-direct {p2, p0}, LM21;-><init>(Lwb0;)V

    iput-object p2, p0, Lwb0;->h:Ljava/lang/Object;

    .line 18
    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p5, 0x0

    invoke-direct {p2, p5}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, Lwb0;->i:Ljava/lang/Object;

    .line 19
    new-instance p2, LN21;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, LN21;-><init>(Ljava/lang/Object;I)V

    iput-object p2, p0, Lwb0;->j:Ljava/lang/Object;

    .line 20
    new-instance v0, LK21;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LK21;-><init>(Lwb0;I)V

    iput-object v0, p0, Lwb0;->k:Ljava/lang/Object;

    .line 21
    new-instance v0, LK21;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LK21;-><init>(Lwb0;I)V

    iput-object v0, p0, Lwb0;->l:Ljava/lang/Object;

    .line 22
    iget-object p4, p4, Lnz0;->d:Ljava/util/LinkedHashMap;

    .line 23
    invoke-virtual {p4}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object p4

    .line 24
    check-cast p4, Ljava/util/Collection;

    .line 25
    new-array p5, p5, [Ljava/lang/String;

    invoke-interface {p4, p5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p4

    const-string p5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"

    invoke-static {p4, p5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    check-cast p4, [Ljava/lang/String;

    new-instance p5, LL21;

    invoke-direct {p5, p0, p4}, LL21;-><init>(Lwb0;[Ljava/lang/String;)V

    .line 27
    iput-object p5, p0, Lwb0;->f:Ljava/lang/Object;

    const/4 p4, 0x1

    .line 28
    invoke-virtual {p1, p3, p2, p4}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup;LcZ;LS92;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lwb0;->b:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Lwb0;->c:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, Lwb0;->d:Ljava/lang/Object;

    .line 5
    invoke-static {p2}, LLV1;->F(Landroid/view/View;)I

    move-result p2

    iput p2, p0, Lwb0;->a:I

    .line 6
    sget-object p2, LH02;->d:Ltb0;

    iput-object p2, p0, Lwb0;->f:Ljava/lang/Object;

    .line 7
    new-instance p2, LIu;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, LIu;-><init>(Ljava/lang/Object;I)V

    iput-object p2, p0, Lwb0;->i:Ljava/lang/Object;

    .line 8
    new-instance p2, Lk0;

    const/16 p3, 0x12

    invoke-direct {p2, p0, p3}, Lk0;-><init>(Ljava/lang/Object;I)V

    iput-object p2, p0, Lwb0;->j:Ljava/lang/Object;

    .line 9
    new-instance p2, Lub0;

    invoke-direct {p2, p0}, Lub0;-><init>(Lwb0;)V

    iput-object p2, p0, Lwb0;->k:Ljava/lang/Object;

    .line 10
    new-instance p2, Lvb0;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, Lvb0;-><init>(Ljava/lang/Object;I)V

    iput-object p2, p0, Lwb0;->l:Ljava/lang/Object;

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewTreeObserver;->addOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    return-void
.end method


# virtual methods
.method public a(Ltb0;)V
    .locals 6

    iget-object v0, p0, Lwb0;->c:Ljava/lang/Object;

    check-cast v0, LcZ;

    iget-object v1, p0, Lwb0;->f:Ljava/lang/Object;

    check-cast v1, Ltb0;

    invoke-virtual {p1, v1}, Ltb0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iput-object p1, p0, Lwb0;->f:Ljava/lang/Object;

    iget-object v1, p0, Lwb0;->d:Ljava/lang/Object;

    check-cast v1, LS92;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v2

    new-instance v3, Lsb0;

    iget v4, p0, Lwb0;->a:I

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    const/4 v5, 0x0

    invoke-direct {v3, v4, v0, v5, p1}, Lsb0;-><init>(IIILjava/lang/Object;)V

    invoke-static {v1, v2, v3}, LT92;->a(LS92;ILd20;)V

    :cond_0
    return-void
.end method

.method public b()V
    .locals 5

    iget-object v0, p0, Lwb0;->e:Ljava/lang/Object;

    check-cast v0, Landroid/widget/EditText;

    iget-object v1, p0, Lwb0;->g:Ljava/lang/Object;

    check-cast v1, LgZ;

    iget-object v2, p0, Lwb0;->h:Ljava/lang/Object;

    check-cast v2, LfG;

    const/4 v3, 0x0

    iput-object v3, p0, Lwb0;->e:Ljava/lang/Object;

    iput-object v3, p0, Lwb0;->g:Ljava/lang/Object;

    iput-object v3, p0, Lwb0;->h:Ljava/lang/Object;

    if-eqz v0, :cond_0

    iget-object v3, p0, Lwb0;->i:Ljava/lang/Object;

    check-cast v3, LIu;

    invoke-virtual {v0, v3}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    :cond_0
    if-eqz v0, :cond_1

    if-eqz v1, :cond_1

    new-instance v3, LYN;

    const/16 v4, 0x9

    invoke-direct {v3, v4, v0, v1}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_1
    if-eqz v2, :cond_2

    invoke-virtual {v2}, LfG;->invoke()Ljava/lang/Object;

    :cond_2
    return-void
.end method

.method public c()V
    .locals 21

    move-object/from16 v1, p0

    iget-object v0, v1, Lwb0;->e:Ljava/lang/Object;

    check-cast v0, Landroid/widget/EditText;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v2, 0x2

    new-array v2, v2, [I

    invoke-virtual {v0, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    const/4 v3, 0x0

    aget v4, v2, v3

    const/4 v5, 0x1

    aget v2, v2, v5

    new-instance v6, Ltb0;

    invoke-virtual {v0}, Landroid/view/View;->getX()F

    move-result v7

    invoke-static {v7}, LsC2;->B(F)D

    move-result-wide v7

    invoke-virtual {v0}, Landroid/view/View;->getY()F

    move-result v9

    invoke-static {v9}, LsC2;->B(F)D

    move-result-wide v9

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v11

    int-to-float v11, v11

    invoke-static {v11}, LsC2;->B(F)D

    move-result-wide v11

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v13

    int-to-float v13, v13

    invoke-static {v13}, LsC2;->B(F)D

    move-result-wide v13

    int-to-float v4, v4

    invoke-static {v4}, LsC2;->B(F)D

    move-result-wide v15

    int-to-float v2, v2

    invoke-static {v2}, LsC2;->B(F)D

    move-result-wide v17

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v19

    :goto_0
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v2, v0, Landroid/view/View;

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    check-cast v0, Landroid/view/View;

    move-object v2, v0

    goto :goto_1

    :cond_1
    move-object v2, v4

    :goto_1
    if-eqz v2, :cond_8

    instance-of v0, v2, LKB1;

    if-eqz v0, :cond_2

    move-object v0, v2

    check-cast v0, LKB1;

    invoke-virtual {v0}, LKB1;->getScrollEnabled()Z

    move-result v0

    goto :goto_5

    :cond_2
    sget-object v0, LhB1;->a:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Class;

    if-eqz v0, :cond_7

    invoke-virtual {v0, v2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v0

    if-ne v0, v5, :cond_7

    sget-object v0, LhB1;->b:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Method;

    if-eqz v0, :cond_4

    :try_start_0
    invoke-virtual {v0, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const-string v3, "null cannot be cast to non-null type kotlin.Boolean"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Boolean;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_2
    instance-of v3, v0, LiI1;

    if-eqz v3, :cond_3

    move-object v0, v4

    :cond_3
    check-cast v0, Ljava/lang/Boolean;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_5

    :cond_4
    sget-object v0, LhB1;->c:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Field;

    if-eqz v0, :cond_6

    :try_start_1
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_3
    instance-of v3, v0, LiI1;

    if-eqz v3, :cond_5

    goto :goto_4

    :cond_5
    move-object v4, v0

    :goto_4
    check-cast v4, Ljava/lang/Boolean;

    :cond_6
    if-eqz v4, :cond_7

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_5

    :cond_7
    const/4 v0, 0x0

    :goto_5
    if-eqz v0, :cond_8

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v0

    :goto_6
    move/from16 v20, v0

    goto :goto_7

    :cond_8
    move-object v0, v2

    const/4 v3, 0x0

    goto/16 :goto_0

    :cond_9
    const/4 v0, -0x1

    goto :goto_6

    :goto_7
    invoke-direct/range {v6 .. v20}, Ltb0;-><init>(DDDDDDII)V

    invoke-virtual {v1, v6}, Lwb0;->a(Ltb0;)V

    return-void
.end method
