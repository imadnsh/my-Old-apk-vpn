.class public final LYB;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LfC;

.field public b:Lqv;

.field public c:Z

.field public final d:LHx0;

.field public e:Z

.field public f:I

.field public g:I

.field public final h:Ljava/util/ArrayList;

.field public i:I

.field public j:I

.field public k:I

.field public l:I


# direct methods
.method public constructor <init>(LfC;Lqv;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYB;->a:LfC;

    iput-object p2, p0, LYB;->b:Lqv;

    new-instance p1, LHx0;

    invoke-direct {p1}, LHx0;-><init>()V

    iput-object p1, p0, LYB;->d:LHx0;

    const/4 p1, 0x1

    iput-boolean p1, p0, LYB;->e:Z

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LYB;->h:Ljava/util/ArrayList;

    const/4 p1, -0x1

    iput p1, p0, LYB;->i:I

    iput p1, p0, LYB;->j:I

    iput p1, p0, LYB;->k:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    invoke-virtual {p0}, LYB;->c()V

    iget-object v0, p0, LYB;->h:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    return-void

    :cond_0
    iget v0, p0, LYB;->g:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LYB;->g:I

    return-void
.end method

.method public final b()V
    .locals 7

    iget v0, p0, LYB;->g:I

    const/4 v1, 0x0

    if-lez v0, :cond_0

    iget-object v2, p0, LYB;->b:Lqv;

    iget-object v2, v2, Lqv;->f:Ljg1;

    sget-object v3, LQf1;->d:LQf1;

    invoke-virtual {v2, v3}, Ljg1;->a0(LS80;)V

    iget-object v3, v2, Ljg1;->h:[I

    iget v4, v2, Ljg1;->i:I

    iget-object v5, v2, Ljg1;->f:[LS80;

    iget v2, v2, Ljg1;->g:I

    add-int/lit8 v2, v2, -0x1

    aget-object v2, v5, v2

    iget v2, v2, LS80;->b:I

    sub-int/2addr v4, v2

    aput v0, v3, v4

    iput v1, p0, LYB;->g:I

    :cond_0
    iget-object v0, p0, LYB;->h:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    iget-object v2, p0, LYB;->b:Lqv;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    new-array v4, v3, [Ljava/lang/Object;

    move v5, v1

    :goto_0
    if-ge v5, v3, :cond_1

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    aput-object v6, v4, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    iget-object v2, v2, Lqv;->f:Ljg1;

    sget-object v3, Lpf1;->d:Lpf1;

    invoke-virtual {v2, v3}, Ljg1;->a0(LS80;)V

    invoke-static {v2, v1, v4}, LGz0;->Y(Ljg1;ILjava/lang/Object;)V

    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    :cond_3
    return-void
.end method

.method public final c()V
    .locals 8

    iget v0, p0, LYB;->l:I

    if-lez v0, :cond_1

    iget v1, p0, LYB;->i:I

    const/4 v2, -0x1

    if-ltz v1, :cond_0

    invoke-virtual {p0}, LYB;->b()V

    iget-object v3, p0, LYB;->b:Lqv;

    iget-object v3, v3, Lqv;->f:Ljg1;

    sget-object v4, LEf1;->d:LEf1;

    invoke-virtual {v3, v4}, Ljg1;->a0(LS80;)V

    iget v4, v3, Ljg1;->i:I

    iget-object v5, v3, Ljg1;->f:[LS80;

    iget v6, v3, Ljg1;->g:I

    add-int/lit8 v6, v6, -0x1

    aget-object v5, v5, v6

    iget v5, v5, LS80;->b:I

    sub-int/2addr v4, v5

    iget-object v3, v3, Ljg1;->h:[I

    aput v1, v3, v4

    add-int/lit8 v4, v4, 0x1

    aput v0, v3, v4

    iput v2, p0, LYB;->i:I

    goto :goto_0

    :cond_0
    iget v1, p0, LYB;->k:I

    iget v3, p0, LYB;->j:I

    invoke-virtual {p0}, LYB;->b()V

    iget-object v4, p0, LYB;->b:Lqv;

    iget-object v4, v4, Lqv;->f:Ljg1;

    sget-object v5, LAf1;->d:LAf1;

    invoke-virtual {v4, v5}, Ljg1;->a0(LS80;)V

    iget v5, v4, Ljg1;->i:I

    iget-object v6, v4, Ljg1;->f:[LS80;

    iget v7, v4, Ljg1;->g:I

    add-int/lit8 v7, v7, -0x1

    aget-object v6, v6, v7

    iget v6, v6, LS80;->b:I

    sub-int/2addr v5, v6

    iget-object v4, v4, Ljg1;->h:[I

    add-int/lit8 v6, v5, 0x1

    aput v1, v4, v6

    aput v3, v4, v5

    add-int/lit8 v5, v5, 0x2

    aput v0, v4, v5

    iput v2, p0, LYB;->j:I

    iput v2, p0, LYB;->k:I

    :goto_0
    const/4 v0, 0x0

    iput v0, p0, LYB;->l:I

    :cond_1
    return-void
.end method

.method public final d(Z)V
    .locals 5

    iget-object v0, p0, LYB;->a:LfC;

    if-eqz p1, :cond_0

    iget-object p1, v0, LfC;->G:LfW1;

    iget p1, p1, LfW1;->i:I

    goto :goto_0

    :cond_0
    iget-object p1, v0, LfC;->G:LfW1;

    iget p1, p1, LfW1;->g:I

    :goto_0
    iget v0, p0, LYB;->f:I

    sub-int v0, p1, v0

    if-ltz v0, :cond_1

    goto :goto_1

    :cond_1
    const-string v1, "Tried to seek backward"

    invoke-static {v1}, LgC;->a(Ljava/lang/String;)V

    :goto_1
    if-lez v0, :cond_2

    iget-object v1, p0, LYB;->b:Lqv;

    iget-object v1, v1, Lqv;->f:Ljg1;

    sget-object v2, Lif1;->d:Lif1;

    invoke-virtual {v1, v2}, Ljg1;->a0(LS80;)V

    iget-object v2, v1, Ljg1;->h:[I

    iget v3, v1, Ljg1;->i:I

    iget-object v4, v1, Ljg1;->f:[LS80;

    iget v1, v1, Ljg1;->g:I

    add-int/lit8 v1, v1, -0x1

    aget-object v1, v4, v1

    iget v1, v1, LS80;->b:I

    sub-int/2addr v3, v1

    aput v0, v2, v3

    iput p1, p0, LYB;->f:I

    :cond_2
    return-void
.end method

.method public final e(II)V
    .locals 2

    if-lez p2, :cond_3

    if-ltz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid remove index "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LgC;->a(Ljava/lang/String;)V

    :cond_1
    iget v0, p0, LYB;->i:I

    if-ne v0, p1, :cond_2

    iget p1, p0, LYB;->l:I

    add-int/2addr p1, p2

    iput p1, p0, LYB;->l:I

    return-void

    :cond_2
    invoke-virtual {p0}, LYB;->c()V

    iput p1, p0, LYB;->i:I

    iput p2, p0, LYB;->l:I

    :cond_3
    return-void
.end method
