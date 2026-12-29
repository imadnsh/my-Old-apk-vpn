.class public final LeG0;
.super Lnt2;
.source "SourceFile"

# interfaces
.implements LLd1;


# instance fields
.field public final a:LcZ;

.field public final b:Landroid/view/ViewGroup;

.field public final c:LS92;

.field public final d:LfG0;

.field public final e:I

.field public f:D

.field public g:D

.field public h:Z

.field public i:Z

.field public j:I

.field public k:I

.field public l:LWm1;

.field public final m:Ljava/util/HashSet;

.field public n:Z

.field public final o:Lvb0;

.field public final p:Lwb0;


# direct methods
.method public constructor <init>(LcZ;Landroid/view/ViewGroup;LS92;LfG0;)V
    .locals 2

    const-string v0, "config"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lnt2;-><init>(I)V

    iput-object p1, p0, LeG0;->a:LcZ;

    iput-object p2, p0, LeG0;->b:Landroid/view/ViewGroup;

    iput-object p3, p0, LeG0;->c:LS92;

    iput-object p4, p0, LeG0;->d:LfG0;

    invoke-static {p1}, LLV1;->F(Landroid/view/View;)I

    move-result p4

    iput p4, p0, LeG0;->e:I

    const/4 p4, 0x0

    invoke-virtual {p0, p4}, LeG0;->c(LQt2;)D

    move-result-wide v0

    iput-wide v0, p0, LeG0;->f:D

    invoke-virtual {p0, p4}, LeG0;->c(LQt2;)D

    move-result-wide v0

    iput-wide v0, p0, LeG0;->g:D

    const/4 p4, -0x1

    iput p4, p0, LeG0;->k:I

    new-instance p4, Ljava/util/HashSet;

    invoke-direct {p4}, Ljava/util/HashSet;-><init>()V

    iput-object p4, p0, LeG0;->m:Ljava/util/HashSet;

    new-instance p4, Lvb0;

    const/4 v0, 0x1

    invoke-direct {p4, p0, v0}, Lvb0;-><init>(Ljava/lang/Object;I)V

    iput-object p4, p0, LeG0;->o:Lvb0;

    new-instance v0, Lwb0;

    invoke-direct {v0, p2, p1, p3}, Lwb0;-><init>(Landroid/view/ViewGroup;LcZ;LS92;)V

    iput-object v0, p0, LeG0;->p:Lwb0;

    invoke-virtual {p2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    invoke-virtual {p1, p4}, Landroid/view/ViewTreeObserver;->addOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    const/4 v0, 0x0

    iput-object v0, p0, LeG0;->l:LWm1;

    iget-object v0, p0, LeG0;->b:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, LeG0;->o:Lvb0;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    iget-object v0, p0, LeG0;->p:Lwb0;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lwb0;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/ViewGroup;

    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    iget-object v2, v0, Lwb0;->l:Ljava/lang/Object;

    check-cast v2, Lvb0;

    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->removeOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    invoke-virtual {v0}, Lwb0;->b()V

    :cond_0
    return-void
.end method

.method public final b()V
    .locals 13

    iget-object v0, p0, LeG0;->l:LWm1;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    iput-object v1, p0, LeG0;->l:LWm1;

    iget-object v1, p0, LeG0;->p:Lwb0;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lwb0;->c()V

    :cond_1
    iget-object v1, p0, LeG0;->a:LcZ;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v2

    new-instance v3, LIG0;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v5

    sget-object v6, LIG0;->g:LHG0;

    iget-wide v7, v0, LWm1;->a:D

    iget-wide v9, v0, LWm1;->b:D

    iget v11, v0, LWm1;->c:I

    iget v12, v0, LWm1;->d:I

    iget v4, p0, LeG0;->e:I

    invoke-direct/range {v3 .. v12}, LIG0;-><init>(IILHG0;DDII)V

    iget-object v0, p0, LeG0;->c:LS92;

    invoke-static {v0, v2, v3}, LT92;->a(LS92;ILd20;)V

    return-void
.end method

.method public final c(LQt2;)D
    .locals 4

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    iget-object v0, p0, LeG0;->b:Landroid/view/ViewGroup;

    invoke-static {v0}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object v0

    if-nez p1, :cond_0

    move-object p1, v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_1

    const/16 v2, 0x8

    iget-object p1, p1, LQt2;->a:LMt2;

    invoke-virtual {p1, v2}, LMt2;->g(I)LSw0;

    move-result-object p1

    if-eqz p1, :cond_1

    iget p1, p1, LSw0;->d:I

    goto :goto_0

    :cond_1
    move p1, v1

    :goto_0
    iget-object v2, p0, LeG0;->d:LfG0;

    iget-boolean v2, v2, LfG0;->a:Z

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    if-eqz v0, :cond_3

    const/4 v2, 0x2

    iget-object v0, v0, LQt2;->a:LMt2;

    invoke-virtual {v0, v2}, LMt2;->g(I)LSw0;

    move-result-object v0

    if-eqz v0, :cond_3

    iget v1, v0, LSw0;->d:I

    :cond_3
    :goto_1
    sub-int/2addr p1, v1

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->B(F)D

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmpg-double p1, v0, v2

    if-gez p1, :cond_4

    return-wide v2

    :cond_4
    return-wide v0
.end method

.method public final d(D)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "height"

    invoke-interface {v0, v1, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "duration"

    iget p2, p0, LeG0;->j:I

    invoke-interface {v0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    long-to-double p1, p1

    const-string v1, "timestamp"

    invoke-interface {v0, v1, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p1, "target"

    iget p2, p0, LeG0;->k:I

    invoke-interface {v0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    sget-object p1, Lbz0;->j:Ljava/lang/ref/WeakReference;

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/widget/EditText;

    goto :goto_0

    :cond_0
    move-object p1, p2

    :goto_0
    if-eqz p1, :cond_8

    invoke-virtual {p1}, Landroid/widget/TextView;->getInputType()I

    move-result p2

    and-int/lit8 p2, p2, 0xf

    invoke-virtual {p1}, Landroid/widget/TextView;->getInputType()I

    move-result v1

    and-int/lit16 v1, v1, 0xff0

    const/16 v2, 0x20

    if-ne v1, v2, :cond_1

    const-string p1, "email-address"

    :goto_1
    move-object p2, p1

    goto :goto_2

    :cond_1
    const/16 v2, 0x10

    if-ne v1, v2, :cond_2

    const-string p1, "url"

    goto :goto_1

    :cond_2
    const/16 v2, 0x90

    if-ne v1, v2, :cond_3

    const-string p1, "visible-password"

    goto :goto_1

    :cond_3
    const/4 v1, 0x2

    if-ne p2, v1, :cond_6

    invoke-virtual {p1}, Landroid/widget/TextView;->getInputType()I

    move-result p2

    and-int/lit16 p2, p2, 0x2000

    if-eqz p2, :cond_4

    invoke-virtual {p1}, Landroid/widget/TextView;->getInputType()I

    move-result p2

    and-int/lit16 p2, p2, 0x1000

    if-nez p2, :cond_4

    const-string p1, "decimal-pad"

    goto :goto_1

    :cond_4
    invoke-virtual {p1}, Landroid/widget/TextView;->getInputType()I

    move-result p1

    and-int/lit16 p1, p1, 0x1000

    if-eqz p1, :cond_5

    const-string p1, "numeric"

    goto :goto_1

    :cond_5
    const-string p1, "number-pad"

    goto :goto_1

    :cond_6
    const/4 p1, 0x3

    if-ne p2, p1, :cond_7

    const-string p1, "phone-pad"

    goto :goto_1

    :cond_7
    const-string p1, "default"

    goto :goto_1

    :cond_8
    :goto_2
    const-string p1, "type"

    invoke-interface {v0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, LeG0;->c:LS92;

    const-string p2, "light"

    if-nez p1, :cond_9

    goto :goto_3

    :cond_9
    invoke-static {p1}, LIK1;->j0(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_a

    const-string p2, "dark"

    :cond_a
    :goto_3
    const-string p1, "appearance"

    invoke-interface {v0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public final e()Z
    .locals 2

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    iget-object v0, p0, LeG0;->b:Landroid/view/ViewGroup;

    invoke-static {v0}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object v0

    if-eqz v0, :cond_0

    const/16 v1, 0x8

    iget-object v0, v0, LQt2;->a:LMt2;

    invoke-virtual {v0, v1}, LMt2;->q(I)Z

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final f(D)V
    .locals 14

    const/4 v0, 0x0

    iput v0, p0, LeG0;->j:I

    iget-object v0, p0, LeG0;->p:Lwb0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lwb0;->c()V

    :cond_0
    const-string v0, "KeyboardController::keyboardWillShow"

    invoke-virtual/range {p0 .. p2}, LeG0;->d(D)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    iget-object v2, p0, LeG0;->c:LS92;

    invoke-static {v2, v0, v1}, LT92;->b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    sget-object v0, LIG0;->g:LHG0;

    sget-object v1, LIG0;->f:LHG0;

    sget-object v3, LIG0;->h:LHG0;

    filled-new-array {v0, v1, v3}, [LHG0;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    iget-object v3, p0, LeG0;->a:LcZ;

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v7, v1

    check-cast v7, LHG0;

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v1

    new-instance v4, LIG0;

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v6

    const/4 v12, 0x0

    iget v13, p0, LeG0;->k:I

    iget v5, p0, LeG0;->e:I

    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    move-wide v8, p1

    invoke-direct/range {v4 .. v13}, LIG0;-><init>(IILHG0;DDII)V

    invoke-static {v2, v1, v4}, LT92;->a(LS92;ILd20;)V

    goto :goto_0

    :cond_1
    const-string v0, "KeyboardController::keyboardDidShow"

    invoke-virtual/range {p0 .. p2}, LeG0;->d(D)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-static {v2, v0, v1}, LT92;->b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v0

    invoke-static {v2, v0}, LT92;->c(LS92;I)V

    move-wide v8, p1

    iput-wide v8, p0, LeG0;->f:D

    return-void
.end method

.method public final g(Ljava/lang/Boolean;Ljava/lang/Double;)V
    .locals 13

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    :goto_0
    move-wide v7, v1

    goto :goto_1

    :cond_0
    invoke-virtual {p0, v0}, LeG0;->c(LQt2;)D

    move-result-wide v1

    goto :goto_0

    :goto_1
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_2

    :cond_1
    invoke-virtual {p0}, LeG0;->e()Z

    move-result p1

    :goto_2
    iput-boolean p1, p0, LeG0;->h:Z

    iput-wide v7, p0, LeG0;->g:D

    const/4 p2, 0x0

    iput-boolean p2, p0, LeG0;->i:Z

    iput p2, p0, LeG0;->j:I

    iput-object v0, p0, LeG0;->l:LWm1;

    if-nez p1, :cond_2

    const-string p1, "keyboardDidHide"

    goto :goto_3

    :cond_2
    const-string p1, "keyboardDidShow"

    :goto_3
    const-string p2, "KeyboardController::"

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v7, v8}, LeG0;->d(D)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    iget-object v0, p0, LeG0;->c:LS92;

    invoke-static {v0, p1, p2}, LT92;->b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    sget-object p1, LIG0;->g:LHG0;

    sget-object p2, LIG0;->f:LHG0;

    sget-object v1, LIG0;->h:LHG0;

    filled-new-array {p1, p2, v1}, [LHG0;

    move-result-object p1

    invoke-static {p1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    move-object v6, p2

    check-cast v6, LHG0;

    iget-object p2, p0, LeG0;->a:LcZ;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v1

    new-instance v3, LIG0;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v5

    iget-boolean p2, p0, LeG0;->h:Z

    if-nez p2, :cond_3

    const-wide/16 v9, 0x0

    goto :goto_5

    :cond_3
    const-wide/high16 v9, 0x3ff0000000000000L    # 1.0

    :goto_5
    iget v11, p0, LeG0;->j:I

    iget v12, p0, LeG0;->k:I

    iget v4, p0, LeG0;->e:I

    invoke-direct/range {v3 .. v12}, LIG0;-><init>(IILHG0;DDII)V

    invoke-static {v0, v1, v3}, LT92;->a(LS92;ILd20;)V

    goto :goto_4

    :cond_4
    return-void
.end method

.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 9

    const-string v0, "v"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LeG0;->c(LQt2;)D

    move-result-wide v0

    iget-boolean p1, p0, LeG0;->h:Z

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LeG0;->e()Z

    move-result p1

    if-eqz p1, :cond_0

    move p1, v3

    goto :goto_0

    :cond_0
    move p1, v2

    :goto_0
    iget-boolean v4, p0, LeG0;->i:Z

    if-nez v4, :cond_2

    sget-boolean v4, LGa2;->k:Z

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    move v4, v2

    goto :goto_2

    :cond_2
    :goto_1
    move v4, v3

    :goto_2
    if-eqz p1, :cond_3

    if-nez v4, :cond_3

    move p1, v3

    goto :goto_3

    :cond_3
    move p1, v2

    :goto_3
    iget-wide v5, p0, LeG0;->f:D

    cmpg-double v7, v5, v0

    if-nez v7, :cond_4

    move v7, v3

    goto :goto_4

    :cond_4
    move v7, v2

    :goto_4
    const-string v8, "message"

    if-eqz p1, :cond_5

    if-nez v7, :cond_5

    sget-boolean p1, LgG0;->a:Z

    if-nez p1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v2, "onApplyWindowInsets: "

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v2, " -> "

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0, v1}, LeG0;->f(D)V

    return-object p2

    :cond_5
    invoke-virtual {p0, p2}, LeG0;->c(LQt2;)D

    move-result-wide v0

    iget-wide v5, p0, LeG0;->g:D

    cmpg-double p1, v5, v0

    if-nez p1, :cond_6

    goto :goto_5

    :cond_6
    if-nez v4, :cond_8

    iget-boolean p1, p0, LeG0;->n:Z

    if-nez p1, :cond_8

    sget-boolean p1, LgG0;->a:Z

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v4, "detected desynchronized state - force updating it: "

    invoke-direct {p1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    const-wide/16 v4, 0x0

    cmpl-double v0, v0, v4

    if-lez v0, :cond_7

    move v2, v3

    :cond_7
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, LeG0;->g(Ljava/lang/Boolean;Ljava/lang/Double;)V

    :cond_8
    :goto_5
    return-object p2
.end method

.method public final onEnd(Lut2;)V
    .locals 4

    invoke-static {p1}, Lvt2;->e(Lut2;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, LeG0;->n:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LeG0;->i:Z

    iget-object v0, p1, Lut2;->a:Ltt2;

    invoke-virtual {v0}, Ltt2;->b()J

    move-result-wide v0

    long-to-int v0, v0

    iput v0, p0, LeG0;->j:I

    new-instance v1, LYN;

    const/16 v2, 0x17

    invoke-direct {v1, v2, p0, p1}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, -0x1

    if-ne v0, p1, :cond_1

    iget-object p1, p0, LeG0;->b:Landroid/view/ViewGroup;

    sget-wide v2, LLh2;->a:J

    invoke-virtual {p1, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_1
    invoke-virtual {v1}, LYN;->run()V

    :cond_2
    :goto_0
    return-void
.end method

.method public final onPrepare(Lut2;)V
    .locals 1

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Lnt2;->onPrepare(Lut2;)V

    invoke-static {p1}, Lvt2;->e(Lut2;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-boolean p1, p0, LeG0;->n:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    iput-boolean p1, p0, LeG0;->i:Z

    :cond_1
    :goto_0
    return-void
.end method

.method public final onProgress(LQt2;Ljava/util/List;)LQt2;
    .locals 12

    const-string v1, "message"

    const-string v0, "insets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LQt2;->a:LMt2;

    const-string v2, "runningAnimations"

    invoke-static {p2, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Ljava/lang/Iterable;

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lut2;

    invoke-static {v3}, Lvt2;->e(Lut2;)Z

    move-result v4

    if-eqz v4, :cond_0

    iget-object v4, p0, LeG0;->m:Ljava/util/HashSet;

    invoke-virtual {v4, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    const/4 p2, 0x0

    if-nez v2, :cond_2

    const/4 v2, 0x1

    goto :goto_1

    :cond_2
    move v2, p2

    :goto_1
    iget-boolean v3, p0, LeG0;->n:Z

    if-nez v3, :cond_8

    if-eqz v2, :cond_3

    goto/16 :goto_7

    :cond_3
    iget-object v2, p0, LeG0;->d:LfG0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v3, 0x8

    invoke-virtual {v0, v3}, LMt2;->g(I)LSw0;

    move-result-object v3

    const-string v4, "getInsets(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v5, 0x207

    invoke-virtual {v0, v5}, LMt2;->g(I)LSw0;

    move-result-object v0

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v2, v2, LfG0;->a:Z

    if-eqz v2, :cond_4

    sget-object v0, LSw0;->e:LSw0;

    :cond_4
    iget v2, v3, LSw0;->a:I

    iget v4, v0, LSw0;->a:I

    sub-int/2addr v2, v4

    iget v4, v3, LSw0;->b:I

    iget v5, v0, LSw0;->b:I

    sub-int/2addr v4, v5

    iget v5, v3, LSw0;->c:I

    iget v6, v0, LSw0;->c:I

    sub-int/2addr v5, v6

    iget v3, v3, LSw0;->d:I

    iget v0, v0, LSw0;->d:I

    sub-int/2addr v3, v0

    invoke-static {v2, v4, v5, v3}, LSw0;->c(IIII)LSw0;

    move-result-object v0

    iget v2, v0, LSw0;->a:I

    invoke-static {v2, p2}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget v3, v0, LSw0;->b:I

    invoke-static {v3, p2}, Ljava/lang/Math;->max(II)I

    move-result v3

    iget v4, v0, LSw0;->c:I

    invoke-static {v4, p2}, Ljava/lang/Math;->max(II)I

    move-result v4

    iget v0, v0, LSw0;->d:I

    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-static {v2, v3, v4, p2}, LSw0;->c(IIII)LSw0;

    move-result-object p2

    iget v0, p2, LSw0;->d:I

    iget p2, p2, LSw0;->b:I

    sub-int/2addr v0, p2

    int-to-float p2, v0

    invoke-static {p2}, LsC2;->B(F)D

    move-result-wide v6

    const-wide/16 v2, 0x0

    :try_start_0
    iget-wide v4, p0, LeG0;->f:D

    div-double v4, v6, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_6

    invoke-static {v4, v5}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/ArithmeticException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_5

    goto :goto_2

    :cond_5
    move-wide v2, v4

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_3

    :cond_6
    :goto_2
    move-wide v8, v2

    goto :goto_4

    :goto_3
    sget-boolean v4, LgG0;->a:Z

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Caught arithmetic exception during `progress` calculation: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_2

    :goto_4
    sget-boolean v0, LgG0;->a:Z

    sget-boolean v0, LGa2;->k:Z

    iget v2, p0, LeG0;->k:I

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "DiffY: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string p2, " "

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8, v9}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LeG0;->b()V

    iget-boolean p2, p0, LeG0;->i:Z

    if-eqz p2, :cond_8

    sget-boolean p2, LGa2;->k:Z

    if-eqz p2, :cond_7

    sget-object p2, LIG0;->i:LHG0;

    :goto_5
    move-object v5, p2

    goto :goto_6

    :cond_7
    sget-object p2, LIG0;->f:LHG0;

    goto :goto_5

    :goto_6
    iget-object p2, p0, LeG0;->a:LcZ;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v0

    new-instance v2, LIG0;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v4

    iget v10, p0, LeG0;->j:I

    iget v11, p0, LeG0;->k:I

    iget v3, p0, LeG0;->e:I

    invoke-direct/range {v2 .. v11}, LIG0;-><init>(IILHG0;DDII)V

    iget-object p2, p0, LeG0;->c:LS92;

    invoke-static {p2, v0, v2}, LT92;->a(LS92;ILd20;)V

    :cond_8
    :goto_7
    return-object p1
.end method

.method public final onStart(Lut2;Lmt2;)Lmt2;
    .locals 10

    invoke-static {p1}, Lvt2;->e(Lut2;)Z

    move-result v0

    if-eqz v0, :cond_9

    iget-boolean v0, p0, LeG0;->n:Z

    if-eqz v0, :cond_0

    goto/16 :goto_6

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LeG0;->l:LWm1;

    invoke-virtual {p0}, LeG0;->e()Z

    move-result v1

    iput-boolean v1, p0, LeG0;->h:Z

    iget-object v1, p1, Lut2;->a:Ltt2;

    invoke-virtual {v1}, Ltt2;->b()J

    move-result-wide v1

    long-to-int v1, v1

    iput v1, p0, LeG0;->j:I

    invoke-virtual {p0, v0}, LeG0;->c(LQt2;)D

    move-result-wide v3

    iget-boolean v0, p0, LeG0;->h:Z

    if-eqz v0, :cond_1

    iput-wide v3, p0, LeG0;->f:D

    :cond_1
    const-wide/16 v1, 0x0

    cmpg-double v5, v3, v1

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    iget-wide v8, p0, LeG0;->g:D

    cmpg-double v5, v8, v3

    if-nez v5, :cond_3

    :goto_0
    move v5, v6

    goto :goto_1

    :cond_3
    move v5, v7

    :goto_1
    if-eqz v0, :cond_5

    iget-wide v8, p0, LeG0;->g:D

    cmpg-double v8, v8, v1

    if-nez v8, :cond_4

    goto :goto_2

    :cond_4
    move v6, v7

    :cond_5
    :goto_2
    if-eqz v5, :cond_6

    if-eqz v6, :cond_6

    sget-boolean v5, LgG0;->a:Z

    if-eqz v5, :cond_6

    invoke-virtual {p0, v3, v4}, LeG0;->f(D)V

    iget-object v0, p0, LeG0;->m:Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-object p2

    :cond_6
    if-nez v0, :cond_7

    const-string p1, "keyboardWillHide"

    goto :goto_3

    :cond_7
    const-string p1, "keyboardWillShow"

    :goto_3
    const-string v0, "KeyboardController::"

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v3, v4}, LeG0;->d(D)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    iget-object v5, p0, LeG0;->c:LS92;

    invoke-static {v5, p1, v0}, LT92;->b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    sget-boolean p1, LgG0;->a:Z

    iget p1, p0, LeG0;->k:I

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v5, "HEIGHT:: "

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v5, " TAG:: "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-wide v0, v1

    new-instance v2, LWm1;

    iget-boolean p1, p0, LeG0;->h:Z

    if-nez p1, :cond_8

    :goto_4
    move-wide v5, v0

    goto :goto_5

    :cond_8
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    goto :goto_4

    :goto_5
    iget v7, p0, LeG0;->j:I

    iget v8, p0, LeG0;->k:I

    invoke-direct/range {v2 .. v8}, LWm1;-><init>(DDII)V

    iput-object v2, p0, LeG0;->l:LWm1;

    :cond_9
    :goto_6
    return-object p2
.end method
