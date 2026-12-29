.class public final synthetic LpU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:LlU0;


# direct methods
.method public synthetic constructor <init>(ZIILlU0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LpU0;->a:Z

    iput p2, p0, LpU0;->b:I

    iput p3, p0, LpU0;->c:I

    iput-object p4, p0, LpU0;->d:LlU0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, LpU0;->d:LlU0;

    iget-object v1, v0, LlU0;->h:LIU0;

    iget-boolean v2, p0, LpU0;->a:Z

    if-eqz v2, :cond_1

    iget v3, p0, LpU0;->b:I

    iget v4, p0, LpU0;->c:I

    const/4 v5, 0x0

    if-le v3, v4, :cond_0

    invoke-virtual {v1, v4, v3}, LIU0;->s(II)V

    invoke-virtual {v0}, LlU0;->getSpeed()F

    move-result v3

    cmpl-float v3, v3, v5

    if-lez v3, :cond_5

    iget-object v3, v1, LIU0;->b:LSU0;

    iget v4, v3, LSU0;->d:F

    neg-float v4, v4

    iput v4, v3, LSU0;->d:F

    goto :goto_1

    :cond_0
    invoke-virtual {v1, v3, v4}, LIU0;->s(II)V

    invoke-virtual {v0}, LlU0;->getSpeed()F

    move-result v3

    cmpg-float v3, v3, v5

    if-gez v3, :cond_5

    iget-object v3, v1, LIU0;->b:LSU0;

    iget v4, v3, LSU0;->d:F

    neg-float v4, v4

    iput v4, v3, LSU0;->d:F

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, LlU0;->getComposition()LuU0;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    iget v3, v3, LuU0;->l:F

    float-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_0

    :cond_2
    move-object v3, v4

    :goto_0
    invoke-virtual {v0}, LlU0;->getComposition()LuU0;

    move-result-object v5

    if-eqz v5, :cond_3

    iget v4, v5, LuU0;->m:F

    float-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    :cond_3
    invoke-virtual {v0}, LlU0;->getMinFrame()F

    move-result v5

    float-to-int v5, v5

    invoke-virtual {v0}, LlU0;->getMaxFrame()F

    move-result v6

    float-to-int v6, v6

    if-eqz v3, :cond_5

    if-eqz v4, :cond_5

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v7

    if-ne v5, v7, :cond_4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-eq v6, v5, :cond_5

    :cond_4
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-virtual {v1, v3, v4}, LIU0;->s(II)V

    :cond_5
    :goto_1
    sget-object v3, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v3

    if-eqz v3, :cond_7

    if-eqz v2, :cond_6

    invoke-virtual {v0}, LlU0;->e()V

    return-void

    :cond_6
    iget-object v0, v0, LlU0;->n:Ljava/util/HashSet;

    sget-object v2, LjU0;->f:LjU0;

    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1}, LIU0;->o()V

    return-void

    :cond_7
    new-instance v1, LqU0;

    invoke-direct {v1, v0, v2}, LqU0;-><init>(LlU0;Z)V

    invoke-virtual {v0, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method
