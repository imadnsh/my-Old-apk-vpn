.class public final LEM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZL0;


# instance fields
.field public final synthetic a:LHK0;


# direct methods
.method public constructor <init>(LHK0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LEM0;->a:LHK0;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 2

    iget-object v0, p0, LEM0;->a:LHK0;

    invoke-virtual {v0}, LHK0;->g()LwK0;

    move-result-object v1

    iget v1, v1, LwK0;->n:I

    neg-int v1, v1

    invoke-virtual {v0}, LHK0;->g()LwK0;

    move-result-object v0

    iget v0, v0, LwK0;->r:I

    add-int/2addr v1, v0

    return v1
.end method

.method public final b()F
    .locals 3

    iget-object v0, p0, LEM0;->a:LHK0;

    iget-object v1, v0, LHK0;->d:LzK0;

    iget-object v1, v1, LzK0;->b:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    iget-object v2, v0, LHK0;->d:LzK0;

    iget-object v2, v2, LzK0;->c:LLl1;

    invoke-virtual {v2}, LLl1;->h()I

    move-result v2

    invoke-virtual {v0}, LHK0;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    mul-int/lit16 v1, v1, 0x1f4

    add-int/2addr v1, v2

    int-to-float v0, v1

    const/16 v1, 0x64

    int-to-float v1, v1

    add-float/2addr v0, v1

    return v0

    :cond_0
    mul-int/lit16 v1, v1, 0x1f4

    add-int/2addr v1, v2

    int-to-float v0, v1

    return v0
.end method

.method public final c()Lpz;
    .locals 2

    new-instance v0, Lpz;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Lpz;-><init>(II)V

    return-object v0
.end method

.method public final d()I
    .locals 4

    iget-object v0, p0, LEM0;->a:LHK0;

    invoke-virtual {v0}, LHK0;->g()LwK0;

    move-result-object v1

    iget-object v1, v1, LwK0;->q:LFg1;

    sget-object v2, LFg1;->a:LFg1;

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, LHK0;->g()LwK0;

    move-result-object v0

    invoke-virtual {v0}, LwK0;->e()J

    move-result-wide v0

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    :goto_0
    long-to-int v0, v0

    return v0

    :cond_0
    invoke-virtual {v0}, LHK0;->g()LwK0;

    move-result-object v0

    invoke-virtual {v0}, LwK0;->e()J

    move-result-wide v0

    const/16 v2, 0x20

    shr-long/2addr v0, v2

    goto :goto_0
.end method

.method public final e()F
    .locals 2

    iget-object v0, p0, LEM0;->a:LHK0;

    iget-object v1, v0, LHK0;->d:LzK0;

    iget-object v1, v1, LzK0;->b:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    iget-object v0, v0, LHK0;->d:LzK0;

    iget-object v0, v0, LzK0;->c:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    mul-int/lit16 v1, v1, 0x1f4

    add-int/2addr v1, v0

    int-to-float v0, v1

    return v0
.end method

.method public final f(ILfM0;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LEM0;->a:LHK0;

    invoke-static {v0, p1, p2}, LHK0;->i(LHK0;ILP32;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
