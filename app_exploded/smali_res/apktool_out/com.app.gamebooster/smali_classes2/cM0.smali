.class final LcM0;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LcM0;",
        "Ll11;",
        "LgM0;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Lte0;

.field public final b:LZL0;

.field public final c:LFg1;

.field public final d:Z


# direct methods
.method public constructor <init>(Lte0;LZL0;LFg1;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LcM0;->a:Lte0;

    iput-object p2, p0, LcM0;->b:LZL0;

    iput-object p3, p0, LcM0;->c:LFg1;

    iput-boolean p4, p0, LcM0;->d:Z

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 5

    new-instance v0, LgM0;

    iget-object v1, p0, LcM0;->c:LFg1;

    iget-boolean v2, p0, LcM0;->d:Z

    iget-object v3, p0, LcM0;->a:Lte0;

    iget-object v4, p0, LcM0;->b:LZL0;

    invoke-direct {v0, v3, v4, v1, v2}, LgM0;-><init>(Lte0;LZL0;LFg1;Z)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LcM0;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, LcM0;

    iget-object v1, p1, LcM0;->a:Lte0;

    iget-object v2, p0, LcM0;->a:Lte0;

    if-eq v2, v1, :cond_2

    goto :goto_0

    :cond_2
    iget-object v1, p0, LcM0;->b:LZL0;

    iget-object v2, p1, LcM0;->b:LZL0;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    iget-object v1, p0, LcM0;->c:LFg1;

    iget-object v2, p1, LcM0;->c:LFg1;

    if-eq v1, v2, :cond_4

    goto :goto_0

    :cond_4
    iget-boolean v1, p0, LcM0;->d:Z

    iget-boolean p1, p1, LcM0;->d:Z

    if-eq v1, p1, :cond_5

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_5
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LcM0;->a:Lte0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LcM0;->b:LZL0;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LcM0;->c:LFg1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v2, p0, LcM0;->d:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    return-void
.end method

.method public final update(Lg11;)V
    .locals 2

    check-cast p1, LgM0;

    iget-object v0, p0, LcM0;->a:Lte0;

    iput-object v0, p1, LgM0;->a:Lte0;

    iget-object v0, p0, LcM0;->b:LZL0;

    iput-object v0, p1, LgM0;->b:LZL0;

    iget-object v0, p1, LgM0;->c:LFg1;

    iget-object v1, p0, LcM0;->c:LFg1;

    if-eq v0, v1, :cond_0

    iput-object v1, p1, LgM0;->c:LFg1;

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_0
    iget-boolean v0, p1, LgM0;->d:Z

    iget-boolean v1, p0, LcM0;->d:Z

    if-ne v0, v1, :cond_1

    return-void

    :cond_1
    iput-boolean v1, p1, LgM0;->d:Z

    invoke-virtual {p1}, LgM0;->r0()V

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->H()V

    return-void
.end method
