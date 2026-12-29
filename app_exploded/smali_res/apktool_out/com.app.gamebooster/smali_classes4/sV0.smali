.class public final LsV0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LsI1;


# instance fields
.field public a:Z

.field public b:Z

.field public c:Z

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LsV0;->a:Z

    .line 3
    new-instance v0, LO31;

    invoke-direct {v0}, LO31;-><init>()V

    .line 4
    iput-object v0, p0, LsV0;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lj52;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsV0;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LsV0;->b:Z

    iput-boolean v0, p0, LsV0;->c:Z

    return-void
.end method

.method public b()V
    .locals 3

    iget-boolean v0, p0, LsV0;->a:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LsV0;->a:Z

    iget-object v0, p0, LsV0;->d:Ljava/lang/Object;

    check-cast v0, Lj52;

    new-instance v1, LeA1;

    const/16 v2, 0x14

    invoke-direct {v1, p0, v2}, LeA1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public c()V
    .locals 15

    iget-object v0, p0, LsV0;->d:Ljava/lang/Object;

    check-cast v0, LO31;

    iget-object v1, v0, LO31;->c:[Ljava/lang/Object;

    iget-object v2, v0, LO31;->a:[J

    array-length v3, v2

    add-int/lit8 v3, v3, -0x2

    if-ltz v3, :cond_3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    aget-wide v6, v2, v5

    not-long v8, v6

    const/4 v10, 0x7

    shl-long/2addr v8, v10

    and-long/2addr v8, v6

    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v8, v10

    cmp-long v8, v8, v10

    if-eqz v8, :cond_2

    sub-int v8, v5, v3

    not-int v8, v8

    ushr-int/lit8 v8, v8, 0x1f

    const/16 v9, 0x8

    rsub-int/lit8 v8, v8, 0x8

    move v10, v4

    :goto_1
    if-ge v10, v8, :cond_1

    const-wide/16 v11, 0xff

    and-long/2addr v11, v6

    const-wide/16 v13, 0x80

    cmp-long v11, v11, v13

    if-gez v11, :cond_0

    shl-int/lit8 v11, v5, 0x3

    add-int/2addr v11, v10

    aget-object v11, v1, v11

    instance-of v12, v11, LE31;

    if-eqz v12, :cond_0

    const-string v12, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>"

    invoke-static {v11, v12}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, LE31;

    iget-object v12, v11, LE31;->a:[Ljava/lang/Object;

    iget v11, v11, LE31;->b:I

    move v13, v4

    :goto_2
    if-ge v13, v11, :cond_0

    aget-object v14, v12, v13

    add-int/lit8 v13, v13, 0x1

    goto :goto_2

    :cond_0
    shr-long/2addr v6, v9

    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_1
    if-ne v8, v9, :cond_3

    :cond_2
    if-eq v5, v3, :cond_3

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {v0}, LO31;->a()V

    return-void
.end method

.method public d()V
    .locals 7

    iget-object v0, p0, LsV0;->d:Ljava/lang/Object;

    check-cast v0, Lj52;

    const/4 v1, 0x0

    iput-boolean v1, p0, LsV0;->a:Z

    iget-boolean v2, p0, LsV0;->b:Z

    if-eqz v2, :cond_0

    iput-boolean v1, p0, LsV0;->b:Z

    invoke-static {v0}, Lj52;->d(Lj52;)V

    :cond_0
    iget-boolean v2, p0, LsV0;->c:Z

    if-eqz v2, :cond_2

    iput-boolean v1, p0, LsV0;->c:Z

    invoke-static {v0}, Lj52;->b(Lj52;)V

    iget-object v0, v0, Lj52;->n:LPH1;

    iget-object v2, v0, LPH1;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v1, 0x1

    if-ltz v1, :cond_1

    check-cast v3, Lt52;

    iget-object v5, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v5, LMp;

    invoke-virtual {v5}, Lo71;->getMenu()Landroid/view/Menu;

    move-result-object v5

    const-string v6, "getMenu(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v5, v1}, Landroid/view/Menu;->getItem(I)Landroid/view/MenuItem;

    move-result-object v1

    iget-object v3, v3, Lt52;->a:Lp52;

    invoke-virtual {v0, v1, v3}, LPH1;->l(Landroid/view/MenuItem;Lp52;)V

    move v1, v4

    goto :goto_0

    :cond_1
    invoke-static {}, LUv2;->p0()V

    const/4 v0, 0x0

    throw v0

    :cond_2
    return-void
.end method
