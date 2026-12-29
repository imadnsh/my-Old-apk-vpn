.class public interface abstract LX22;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract I()I
.end method

.method public f(I[BI)LO22;
    .locals 6

    invoke-static {}, Lns0;->n()Lis0;

    move-result-object p1

    new-instance v5, LWX0;

    const/16 v0, 0x16

    invoke-direct {v5, p1, v0}, LWX0;-><init>(Ljava/lang/Object;I)V

    const/4 v2, 0x0

    sget-object v4, LW22;->c:LW22;

    move-object v0, p0

    move-object v1, p2

    move v3, p3

    invoke-interface/range {v0 .. v5}, LX22;->r([BIILW22;Landroidx/media3/common/util/Consumer;)V

    new-instance p2, LVH;

    invoke-virtual {p1}, Lis0;->g()LgG1;

    move-result-object p1

    invoke-direct {p2, p1}, LVH;-><init>(LgG1;)V

    return-object p2
.end method

.method public abstract r([BIILW22;Landroidx/media3/common/util/Consumer;)V
.end method

.method public reset()V
    .locals 0

    return-void
.end method
