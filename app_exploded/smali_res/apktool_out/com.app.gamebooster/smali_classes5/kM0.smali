.class public final LkM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LEL0;


# instance fields
.field public final a:LxM0;

.field public final b:LjM0;

.field public final c:LPK0;

.field public final d:LH9;


# direct methods
.method public constructor <init>(LxM0;LjM0;LPK0;LH9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LkM0;->a:LxM0;

    iput-object p2, p0, LkM0;->b:LjM0;

    iput-object p3, p0, LkM0;->c:LPK0;

    iput-object p4, p0, LkM0;->d:LH9;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, LkM0;->b:LjM0;

    invoke-virtual {v0}, LjM0;->g0()LH9;

    move-result-object v0

    iget v0, v0, LH9;->b:I

    return v0
.end method

.method public final b(ILjava/lang/Object;LXB;I)V
    .locals 8

    move-object v6, p3

    check-cast v6, LfC;

    const v0, -0x1b900aca

    invoke-virtual {v6, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v6, p1}, LfC;->d(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    invoke-virtual {v6, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    const/16 v4, 0x20

    goto :goto_1

    :cond_1
    const/16 v4, 0x10

    :goto_1
    or-int/2addr v0, v4

    invoke-virtual {v6, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x100

    goto :goto_2

    :cond_2
    const/16 v4, 0x80

    :goto_2
    or-int/2addr v0, v4

    and-int/lit16 v4, v0, 0x93

    const/16 v5, 0x92

    if-eq v4, v5, :cond_3

    const/4 v4, 0x1

    goto :goto_3

    :cond_3
    const/4 v4, 0x0

    :goto_3
    and-int/lit8 v5, v0, 0x1

    invoke-virtual {v6, v5, v4}, LfC;->O(IZ)Z

    move-result v4

    if-eqz v4, :cond_4

    iget-object v4, p0, LkM0;->a:LxM0;

    iget-object v4, v4, LxM0;->r:LPL0;

    new-instance v5, LmJ;

    const/4 v7, 0x2

    invoke-direct {v5, p0, p1, v7}, LmJ;-><init>(LEL0;II)V

    const v7, -0x3128503e

    invoke-static {v7, v5, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    shr-int/lit8 v7, v0, 0x3

    and-int/lit8 v7, v7, 0xe

    or-int/lit16 v7, v7, 0xc00

    shl-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v7, v0

    move v3, p1

    move-object v2, p2

    invoke-static/range {v2 .. v7}, Lqh2;->c(Ljava/lang/Object;ILPL0;LwB;LXB;I)V

    goto :goto_4

    :cond_4
    invoke-virtual {v6}, LfC;->R()V

    :goto_4
    invoke-virtual {v6}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_5

    new-instance v0, Lyd;

    const/16 v5, 0x8

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, Lyd;-><init>(LEL0;ILjava/lang/Object;II)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method

.method public final c(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LkM0;->b:LjM0;

    invoke-virtual {v0, p1}, LFB1;->e0(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final d(Ljava/lang/Object;)I
    .locals 1

    iget-object v0, p0, LkM0;->d:LH9;

    invoke-virtual {v0, p1}, LH9;->k(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public final e(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LkM0;->d:LH9;

    invoke-virtual {v0, p1}, LH9;->l(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, LkM0;->b:LjM0;

    invoke-virtual {v0, p1}, LFB1;->h0(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, LkM0;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, LkM0;

    iget-object p1, p1, LkM0;->b:LjM0;

    iget-object v0, p0, LkM0;->b:LjM0;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LkM0;->b:LjM0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
