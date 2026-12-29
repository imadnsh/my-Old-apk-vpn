.class public final LCW;
.super Lqh2;
.source "SourceFile"


# instance fields
.field public d:I

.field public final synthetic e:LAW;


# direct methods
.method public constructor <init>(LAW;)V
    .locals 0

    iput-object p1, p0, LCW;->e:LAW;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final f0(Landroid/view/View;FF)V
    .locals 5

    const-string p2, "releasedChild"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LCW;->e:LAW;

    iget-object p2, p1, LAW;->d:LAW$b;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    iget p2, p2, LAW$b;->b:I

    iget-boolean v0, p1, LAW;->c:Z

    if-nez v0, :cond_5

    iget-object v0, p1, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v0, v0, LAW$b;->f:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    iget v0, p0, LCW;->d:I

    iget-object v3, p1, LAW;->d:LAW$b;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget v3, v3, LAW$b;->j:I

    if-gt v0, v3, :cond_0

    iget-object v0, p1, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v0, v0, LAW$b;->h:I

    int-to-float v0, v0

    cmpl-float p3, p3, v0

    if-lez p3, :cond_5

    :cond_0
    iget-object p2, p1, LAW;->d:LAW$b;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    iget p2, p2, LAW$b;->i:I

    iput-boolean v2, p1, LAW;->c:Z

    iget-object p3, p1, LAW;->a:LBW;

    if-eqz p3, :cond_5

    check-cast p3, Lzt0;

    iget-object p3, p3, Lzt0;->a:Lst0;

    iget-object v0, p3, Lst0;->s:LZr2;

    if-eqz v0, :cond_1

    iget-object v0, v0, LZr2;->b:LVr2;

    iget-object v3, v0, LVr2;->d:LEm0;

    iget-object v0, v0, LVr2;->a:LYs0;

    check-cast v3, LRl0;

    new-instance v4, LPl0;

    invoke-direct {v4, v0}, LPl0;-><init>(LYs0;)V

    invoke-virtual {v3, v4}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :cond_1
    new-instance v0, Lyt0;

    invoke-direct {v0, p3, v1}, Lyt0;-><init>(Lst0;LyF;)V

    invoke-static {v0, v2}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    goto :goto_0

    :cond_2
    iget v0, p0, LCW;->d:I

    iget-object v3, p1, LAW;->d:LAW$b;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget v3, v3, LAW$b;->j:I

    if-lt v0, v3, :cond_3

    iget-object v0, p1, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v0, v0, LAW$b;->h:I

    int-to-float v0, v0

    cmpg-float p3, p3, v0

    if-gez p3, :cond_5

    :cond_3
    iget-object p2, p1, LAW;->d:LAW$b;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    iget p2, p2, LAW$b;->i:I

    iput-boolean v2, p1, LAW;->c:Z

    iget-object p3, p1, LAW;->a:LBW;

    if-eqz p3, :cond_5

    check-cast p3, Lzt0;

    iget-object p3, p3, Lzt0;->a:Lst0;

    iget-object v0, p3, Lst0;->s:LZr2;

    if-eqz v0, :cond_4

    iget-object v0, v0, LZr2;->b:LVr2;

    iget-object v3, v0, LVr2;->d:LEm0;

    iget-object v0, v0, LVr2;->a:LYs0;

    check-cast v3, LRl0;

    new-instance v4, LPl0;

    invoke-direct {v4, v0}, LPl0;-><init>(LYs0;)V

    invoke-virtual {v3, v4}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :cond_4
    new-instance v0, Lyt0;

    invoke-direct {v0, p3, v1}, Lyt0;-><init>(Lst0;LyF;)V

    invoke-static {v0, v2}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :cond_5
    :goto_0
    iget-object p3, p1, LAW;->b:LDn2;

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, p1, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v0, v0, LAW$b;->d:I

    invoke-virtual {p3, v0, p2}, LDn2;->p(II)Z

    move-result p2

    if-eqz p2, :cond_6

    sget-object p2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p1}, Landroid/view/View;->postInvalidateOnAnimation()V

    :cond_6
    return-void
.end method

.method public final r(ILandroid/view/View;)I
    .locals 0

    const-string p1, "child"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LCW;->e:LAW;

    iget-object p1, p1, LAW;->d:LAW$b;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget p1, p1, LAW$b;->d:I

    return p1
.end method

.method public final s(ILandroid/view/View;)I
    .locals 2

    const-string v0, "child"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LCW;->e:LAW;

    iget-object v0, p2, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-boolean v0, v0, LAW$b;->g:Z

    if-eqz v0, :cond_0

    iget-object p1, p2, LAW;->d:LAW$b;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget p1, p1, LAW$b;->b:I

    return p1

    :cond_0
    iput p1, p0, LCW;->d:I

    iget-object v0, p2, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v0, v0, LAW$b;->f:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    iget-object v0, p2, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v0, v0, LAW$b;->c:I

    if-lt p1, v0, :cond_1

    iget-object v0, p2, LAW;->a:LBW;

    if-eqz v0, :cond_1

    check-cast v0, Lzt0;

    iget-object v0, v0, Lzt0;->a:Lst0;

    iput-boolean v1, v0, Lst0;->p:Z

    :cond_1
    iget-object v0, p2, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v0, v0, LAW$b;->b:I

    if-ge p1, v0, :cond_4

    iget-object p1, p2, LAW;->d:LAW$b;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget p1, p1, LAW$b;->b:I

    return p1

    :cond_2
    iget-object v0, p2, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v0, v0, LAW$b;->c:I

    if-gt p1, v0, :cond_3

    iget-object v0, p2, LAW;->a:LBW;

    if-eqz v0, :cond_3

    check-cast v0, Lzt0;

    iget-object v0, v0, Lzt0;->a:Lst0;

    iput-boolean v1, v0, Lst0;->p:Z

    :cond_3
    iget-object v0, p2, LAW;->d:LAW$b;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v0, v0, LAW$b;->b:I

    if-le p1, v0, :cond_4

    iget-object p1, p2, LAW;->d:LAW$b;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget p1, p1, LAW$b;->b:I

    :cond_4
    return p1
.end method

.method public final u0(ILandroid/view/View;)Z
    .locals 0

    const-string p1, "child"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method
