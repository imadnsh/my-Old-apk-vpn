.class public final LaM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZL0;


# instance fields
.field public final synthetic a:LXk1;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(LXk1;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LaM0;->a:LXk1;

    iput-boolean p2, p0, LaM0;->b:Z

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 2

    iget-object v0, p0, LaM0;->a:LXk1;

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v1

    iget v1, v1, LKk1;->f:I

    neg-int v1, v1

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v0

    iget v0, v0, LKk1;->d:I

    add-int/2addr v1, v0

    return v1
.end method

.method public final b()F
    .locals 2

    iget-object v0, p0, LaM0;->a:LXk1;

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v1

    invoke-virtual {v0}, LXk1;->m()I

    move-result v0

    invoke-static {v1, v0}, LZk1;->a(LKk1;I)J

    move-result-wide v0

    long-to-float v0, v0

    return v0
.end method

.method public final c()Lpz;
    .locals 3

    iget-boolean v0, p0, LaM0;->b:Z

    const/4 v1, 0x1

    iget-object v2, p0, LaM0;->a:LXk1;

    if-eqz v0, :cond_0

    new-instance v0, Lpz;

    invoke-virtual {v2}, LXk1;->m()I

    move-result v2

    invoke-direct {v0, v2, v1}, Lpz;-><init>(II)V

    return-object v0

    :cond_0
    new-instance v0, Lpz;

    invoke-virtual {v2}, LXk1;->m()I

    move-result v2

    invoke-direct {v0, v1, v2}, Lpz;-><init>(II)V

    return-object v0
.end method

.method public final d()I
    .locals 4

    iget-object v0, p0, LaM0;->a:LXk1;

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v1

    iget-object v1, v1, LKk1;->e:LFg1;

    sget-object v2, LFg1;->a:LFg1;

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v0

    invoke-virtual {v0}, LKk1;->e()J

    move-result-wide v0

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    :goto_0
    long-to-int v0, v0

    return v0

    :cond_0
    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v0

    invoke-virtual {v0}, LKk1;->e()J

    move-result-wide v0

    const/16 v2, 0x20

    shr-long/2addr v0, v2

    goto :goto_0
.end method

.method public final e()F
    .locals 2

    iget-object v0, p0, LaM0;->a:LXk1;

    invoke-static {v0}, LyB2;->p(LXk1;)J

    move-result-wide v0

    long-to-float v0, v0

    return v0
.end method

.method public final f(ILfM0;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LaM0;->a:LXk1;

    invoke-static {v0, p1, p2}, LXk1;->t(LXk1;ILAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
