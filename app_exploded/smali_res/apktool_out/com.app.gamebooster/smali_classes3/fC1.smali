.class public LfC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LeC1;


# static fields
.field public static final x:LYv2;


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public c:I

.field public d:LS92;

.field public e:Z

.field public f:Z

.field public g:Ljava/util/ArrayList;

.field public h:LfC1;

.field public i:LUy1;

.field public j:Z

.field public k:I

.field public l:LfC1;

.field public m:Ljava/util/ArrayList;

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public final r:LOX1;

.field public final s:[F

.field public final t:[Z

.field public final u:Lcom/facebook/yoga/YogaNodeJNIBase;

.field public v:Ljava/lang/Integer;

.field public w:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LbD1;->a:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LYv2;

    sput-object v0, LfC1;->x:LYv2;

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LfC1;->f:Z

    const/4 v0, 0x0

    iput v0, p0, LfC1;->k:I

    const/16 v0, 0x9

    new-array v1, v0, [F

    iput-object v1, p0, LfC1;->s:[F

    new-array v0, v0, [Z

    iput-object v0, p0, LfC1;->t:[Z

    new-instance v0, LOX1;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, LOX1;-><init>(F)V

    iput-object v0, p0, LfC1;->r:LOX1;

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Ldw2;->a:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJx;

    invoke-virtual {v0}, LJx;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/yoga/YogaNodeJNIBase;

    if-nez v0, :cond_0

    new-instance v0, Lcw2;

    sget-object v2, LfC1;->x:LYv2;

    iget-wide v3, v2, LYv2;->a:J

    invoke-static {v3, v4}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeNewWithConfigJNI(J)J

    move-result-wide v3

    invoke-direct {v0, v3, v4}, Lcom/facebook/yoga/YogaNodeJNIBase;-><init>(J)V

    iput-object v2, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->b:LYv2;

    :cond_0
    iput-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    const/high16 v0, 0x7fc00000    # Float.NaN

    invoke-static {v1, v0}, Ljava/util/Arrays;->fill([FF)V

    return-void

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 4

    iget-object v0, p0, LfC1;->h:LfC1;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    const-string v3, "Must remove from no opt parent first"

    invoke-static {v0, v3}, LR81;->l(ZLjava/lang/String;)V

    iget-object v0, p0, LfC1;->l:LfC1;

    if-nez v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    const-string v3, "Must remove from native parent first"

    invoke-static {v0, v3}, LR81;->l(ZLjava/lang/String;)V

    iget-object v0, p0, LfC1;->m:Ljava/util/ArrayList;

    if-nez v0, :cond_2

    move v0, v1

    goto :goto_2

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_2
    if-nez v0, :cond_3

    move v1, v2

    :cond_3
    const-string v0, "Must remove all native children first"

    invoke-static {v1, v0}, LR81;->l(ZLjava/lang/String;)V

    iput-boolean p1, p0, LfC1;->j:Z

    return-void
.end method

.method public final B(I)V
    .locals 2

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetJustifyContentJNI(JI)V

    return-void
.end method

.method public final C(FI)V
    .locals 2

    invoke-static {p2}, Lt92;->a(I)I

    move-result p2

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p2}, LLz;->A(I)I

    move-result p2

    invoke-static {v0, v1, p2, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetMarginJNI(JIF)V

    return-void
.end method

.method public final D(Law2;)V
    .locals 2

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iput-object p1, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->d:Law2;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    const/4 p1, 0x1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeSetHasMeasureFuncJNI(JZ)V

    return-void
.end method

.method public final E(I)V
    .locals 3

    invoke-virtual {p0}, LfC1;->n()LZ51;

    move-result-object v0

    sget-object v1, LZ51;->a:LZ51;

    if-eq v0, v1, :cond_1

    iget-object v0, p0, LfC1;->h:LfC1;

    :goto_0
    if-eqz v0, :cond_1

    iget v1, v0, LfC1;->k:I

    add-int/2addr v1, p1

    iput v1, v0, LfC1;->k:I

    invoke-virtual {v0}, LfC1;->n()LZ51;

    move-result-object v1

    sget-object v2, LZ51;->a:LZ51;

    if-ne v1, v2, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, v0, LfC1;->h:LfC1;

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public final F()V
    .locals 6

    const/4 v0, 0x0

    :goto_0
    const/16 v1, 0x8

    if-gt v0, v1, :cond_6

    iget-object v2, p0, LfC1;->r:LOX1;

    iget-object v3, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-object v4, p0, LfC1;->s:[F

    if-eqz v0, :cond_3

    const/4 v5, 0x2

    if-eq v0, v5, :cond_3

    const/4 v5, 0x4

    if-eq v0, v5, :cond_3

    const/4 v5, 0x5

    if-ne v0, v5, :cond_0

    goto :goto_2

    :cond_0
    const/4 v5, 0x1

    if-eq v0, v5, :cond_2

    const/4 v5, 0x3

    if-ne v0, v5, :cond_1

    goto :goto_1

    :cond_1
    aget v1, v4, v0

    invoke-static {v1}, Lbp2;->c(F)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-static {v0}, Lt92;->a(I)I

    move-result v1

    iget-object v2, v2, LOX1;->b:[F

    aget v2, v2, v0

    iget-wide v3, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    invoke-static {v3, v4, v1, v2}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPaddingJNI(JIF)V

    goto/16 :goto_3

    :cond_2
    :goto_1
    aget v5, v4, v0

    invoke-static {v5}, Lbp2;->c(F)Z

    move-result v5

    if-eqz v5, :cond_4

    const/4 v5, 0x7

    aget v5, v4, v5

    invoke-static {v5}, Lbp2;->c(F)Z

    move-result v5

    if-eqz v5, :cond_4

    aget v1, v4, v1

    invoke-static {v1}, Lbp2;->c(F)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-static {v0}, Lt92;->a(I)I

    move-result v1

    iget-object v2, v2, LOX1;->b:[F

    aget v2, v2, v0

    iget-wide v3, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    invoke-static {v3, v4, v1, v2}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPaddingJNI(JIF)V

    goto :goto_3

    :cond_3
    :goto_2
    aget v5, v4, v0

    invoke-static {v5}, Lbp2;->c(F)Z

    move-result v5

    if-eqz v5, :cond_4

    const/4 v5, 0x6

    aget v5, v4, v5

    invoke-static {v5}, Lbp2;->c(F)Z

    move-result v5

    if-eqz v5, :cond_4

    aget v1, v4, v1

    invoke-static {v1}, Lbp2;->c(F)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-static {v0}, Lt92;->a(I)I

    move-result v1

    iget-object v2, v2, LOX1;->b:[F

    aget v2, v2, v0

    iget-wide v3, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    invoke-static {v3, v4, v1, v2}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPaddingJNI(JIF)V

    goto :goto_3

    :cond_4
    iget-object v1, p0, LfC1;->t:[Z

    aget-boolean v1, v1, v0

    if-eqz v1, :cond_5

    invoke-static {v0}, Lt92;->a(I)I

    move-result v1

    aget v2, v4, v0

    iget-wide v3, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    invoke-static {v3, v4, v1, v2}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPaddingPercentJNI(JIF)V

    goto :goto_3

    :cond_5
    invoke-static {v0}, Lt92;->a(I)I

    move-result v1

    aget v2, v4, v0

    iget-wide v3, v3, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    invoke-static {v3, v4, v1, v2}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetPaddingJNI(JIF)V

    :goto_3
    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_0

    :cond_6
    return-void
.end method

.method public final G(LiC1;)V
    .locals 7

    sget-object v0, LYn2;->a:Ljava/util/HashMap;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, LYn2;->d(Ljava/lang/Class;)LWn2;

    move-result-object v0

    invoke-virtual {p1}, LiC1;->d()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    const-string v3, "name"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v0, LWn2;->a:Ljava/util/Map;

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llo2;

    if-eqz v2, :cond_0

    iget-object v3, v2, Llo2;->a:Ljava/lang/String;

    iget-object v4, v2, Llo2;->d:Ljava/lang/Integer;

    const/4 v5, 0x0

    if-nez v4, :cond_1

    :try_start_0
    sget-object v4, Llo2;->g:Lfo2;

    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Ljava/lang/Object;

    iget-object v6, p0, LfC1;->d:LS92;

    invoke-static {v6}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v2, v6, v1}, Llo2;->a(Landroid/content/Context;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    aput-object v1, v4, v5

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    sget-object v6, Llo2;->h:Lfo2;

    invoke-virtual {v6}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Ljava/lang/Object;

    aput-object v4, v6, v5

    iget-object v4, p0, LfC1;->d:LS92;

    invoke-static {v4}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v2, v4, v1}, Llo2;->a(Landroid/content/Context;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v4, 0x1

    aput-object v1, v6, v4

    move-object v4, v6

    :goto_1
    iget-object v1, v2, Llo2;->c:Ljava/lang/reflect/Method;

    invoke-virtual {v1, p0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x0

    invoke-static {v4, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :goto_2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Error while updating prop "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-class v1, Lcom/facebook/react/uimanager/ViewManager;

    invoke-static {v1, v0, p1}, Lv50;->f(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v1, "Error while updating property \'"

    const-string v2, "\' in shadow node of type: "

    invoke-static {v1, v3, v2}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LfC1;->b:Ljava/lang/String;

    invoke-static {v2}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_2
    return-void
.end method

.method public a(LS92;)V
    .locals 0

    iput-object p1, p0, LfC1;->d:LS92;

    return-void
.end method

.method public b(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public c(FI)V
    .locals 1

    iget-object v0, p0, LfC1;->s:[F

    aput p1, v0, p2

    iget-object p1, p0, LfC1;->t:[Z

    const/4 v0, 0x0

    aput-boolean v0, p1, p2

    invoke-virtual {p0}, LfC1;->F()V

    return-void
.end method

.method public d()Ljava/util/ArrayList;
    .locals 1

    instance-of v0, p0, LAC1;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    iget-object v0, p0, LfC1;->g:Ljava/util/ArrayList;

    return-object v0
.end method

.method public e()Z
    .locals 1

    instance-of v0, p0, LzB1;

    return v0
.end method

.method public f(LO61;)V
    .locals 0

    return-void
.end method

.method public bridge synthetic h(LeC1;I)V
    .locals 0

    check-cast p1, LfC1;

    invoke-virtual {p0, p1, p2}, LfC1;->i(LfC1;I)V

    return-void
.end method

.method public i(LfC1;I)V
    .locals 4

    iget-object v0, p0, LfC1;->g:Ljava/util/ArrayList;

    const/4 v1, 0x4

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, LfC1;->g:Ljava/util/ArrayList;

    :cond_0
    iget-object v0, p0, LfC1;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    iput-object p0, p1, LfC1;->h:LfC1;

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v0, :cond_4

    invoke-virtual {p0}, LfC1;->s()Z

    move-result v2

    if-nez v2, :cond_4

    iget-object v2, p1, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v2, :cond_3

    iget-object v3, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->a:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-nez v3, :cond_2

    iget-object v3, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->c:Ljava/util/ArrayList;

    if-nez v3, :cond_1

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v3, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->c:Ljava/util/ArrayList;

    :cond_1
    iget-object v1, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->c:Ljava/util/ArrayList;

    invoke-virtual {v1, p2, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    iput-object v0, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->a:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    iget-wide v2, v2, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1, v2, v3, p2}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeInsertChildJNI(JJI)V

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Child already has a parent, it must be removed first."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p2, Ljava/lang/RuntimeException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot add a child that doesn\'t have a YogaNode to a parent without a measure function! (Trying to add a \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LfC1;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\' to a \'"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LfC1;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\')"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_4
    :goto_0
    invoke-virtual {p0}, LfC1;->t()V

    invoke-virtual {p1}, LfC1;->q()I

    move-result p1

    iget p2, p0, LfC1;->k:I

    add-int/2addr p2, p1

    iput p2, p0, LfC1;->k:I

    invoke-virtual {p0, p1}, LfC1;->E(I)V

    return-void
.end method

.method public final j(FF)V
    .locals 9

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-object v4, v4, Lcom/facebook/yoga/YogaNodeJNIBase;->c:Ljava/util/ArrayList;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    new-array v3, v3, [Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    move-object v8, v1

    check-cast v8, [Lcom/facebook/yoga/YogaNodeJNIBase;

    array-length v1, v8

    new-array v7, v1, [J

    :goto_2
    array-length v1, v8

    if-ge v2, v1, :cond_2

    aget-object v1, v8, v2

    iget-wide v3, v1, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    aput-wide v3, v7, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_2
    iget-wide v3, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    move v5, p1

    move v6, p2

    invoke-static/range {v3 .. v8}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeCalculateLayoutJNI(JFF[J[Lcom/facebook/yoga/YogaNodeJNIBase;)V

    return-void
.end method

.method public final k()V
    .locals 2

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeMarkDirtyJNI(J)V

    return-void

    :cond_0
    iget-object v0, p0, LfC1;->h:LfC1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LfC1;->k()V

    :cond_1
    return-void
.end method

.method public final l(I)LfC1;
    .locals 3

    iget-object v0, p0, LfC1;->g:Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LfC1;

    return-object p1

    :cond_0
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    const-string v1, "Index "

    const-string v2, " out of bounds: node has no children"

    invoke-static {p1, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final m()I
    .locals 1

    iget-object v0, p0, LfC1;->g:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public final n()LZ51;
    .locals 1

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-nez v0, :cond_2

    iget-boolean v0, p0, LfC1;->j:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p0, LEC1;

    if-eqz v0, :cond_1

    sget-object v0, LZ51;->b:LZ51;

    return-object v0

    :cond_1
    sget-object v0, LZ51;->a:LZ51;

    return-object v0

    :cond_2
    :goto_0
    sget-object v0, LZ51;->c:LZ51;

    return-object v0
.end method

.method public final o(LfC1;)I
    .locals 3

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-virtual {p0}, LfC1;->m()I

    move-result v2

    if-ge v0, v2, :cond_1

    invoke-virtual {p0, v0}, LfC1;->l(I)LfC1;

    move-result-object v2

    if-ne p1, v2, :cond_0

    return v1

    :cond_0
    invoke-virtual {v2}, LfC1;->q()I

    move-result v2

    add-int/2addr v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Child "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p1, p1, LfC1;->a:I

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " was not a child of "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p0, LfC1;->a:I

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final p(I)F
    .locals 1

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-static {p1}, Lt92;->a(I)I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/facebook/yoga/YogaNodeJNIBase;->c(I)F

    move-result p1

    return p1
.end method

.method public final q()I
    .locals 3

    invoke-virtual {p0}, LfC1;->n()LZ51;

    move-result-object v0

    sget-object v1, LZ51;->c:LZ51;

    if-ne v0, v1, :cond_0

    iget v0, p0, LfC1;->k:I

    return v0

    :cond_0
    sget-object v1, LZ51;->b:LZ51;

    const/4 v2, 0x1

    if-ne v0, v1, :cond_1

    iget v0, p0, LfC1;->k:I

    add-int/2addr v0, v2

    return v0

    :cond_1
    return v2
.end method

.method public final r()Z
    .locals 1

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/yoga/YogaNodeJNIBase;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public s()Z
    .locals 1

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-object v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->d:Law2;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public t()V
    .locals 1

    iget-boolean v0, p0, LfC1;->f:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LfC1;->f:Z

    iget-object v0, p0, LfC1;->h:LfC1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LfC1;->t()V

    :cond_1
    :goto_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "["

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LfC1;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LfC1;->a:I

    const-string v2, "]"

    invoke-static {v1, v2, v0}, LLz;->g(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u(Lei2;)V
    .locals 0

    return-void
.end method

.method public final v(I)LfC1;
    .locals 3

    iget-object v0, p0, LfC1;->g:Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LfC1;

    const/4 v1, 0x0

    iput-object v1, v0, LfC1;->h:LfC1;

    iget-object v1, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v1, :cond_0

    invoke-virtual {p0}, LfC1;->s()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v1, p1}, Lcom/facebook/yoga/YogaNodeJNIBase;->i(I)V

    :cond_0
    invoke-virtual {p0}, LfC1;->t()V

    invoke-virtual {v0}, LfC1;->q()I

    move-result p1

    iget v1, p0, LfC1;->k:I

    sub-int/2addr v1, p1

    iput v1, p0, LfC1;->k:I

    neg-int p1, p1

    invoke-virtual {p0, p1}, LfC1;->E(I)V

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    const-string v1, "Index "

    const-string v2, " out of bounds: node has no children"

    invoke-static {p1, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final w(I)V
    .locals 2

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetAlignContentJNI(JI)V

    return-void
.end method

.method public final x(I)V
    .locals 2

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetAlignItemsJNI(JI)V

    return-void
.end method

.method public final y(I)V
    .locals 2

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetAlignSelfJNI(JI)V

    return-void
.end method

.method public final z(I)V
    .locals 2

    iget-object v0, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, v0, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetFlexDirectionJNI(JI)V

    return-void
.end method
