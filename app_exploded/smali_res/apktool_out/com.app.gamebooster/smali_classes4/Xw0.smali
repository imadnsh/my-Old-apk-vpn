.class public final LXw0;
.super Lnt2;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements LLd1;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final a:LXt2;

.field public b:Z

.field public c:Z

.field public d:LQt2;


# direct methods
.method public constructor <init>(LXt2;)V
    .locals 1

    iget-boolean v0, p1, LXt2;->t:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-direct {p0, v0}, Lnt2;-><init>(I)V

    iput-object p1, p0, LXw0;->a:LXt2;

    return-void
.end method


# virtual methods
.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 5

    iput-object p2, p0, LXw0;->d:LQt2;

    iget-object v0, p0, LXw0;->a:LXt2;

    iget-object v1, v0, LXt2;->r:LFl2;

    iget-object v2, p2, LQt2;->a:LMt2;

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, LMt2;->g(I)LSw0;

    move-result-object v4

    invoke-static {v4}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v4

    invoke-virtual {v1, v4}, LFl2;->f(Lax0;)V

    iget-boolean v1, p0, LXw0;->b:Z

    if-eqz v1, :cond_0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-ne v1, v2, :cond_1

    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    iget-boolean p1, p0, LXw0;->c:Z

    if-nez p1, :cond_1

    iget-object p1, v0, LXt2;->s:LFl2;

    invoke-virtual {v2, v3}, LMt2;->g(I)LSw0;

    move-result-object v1

    invoke-static {v1}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v1

    invoke-virtual {p1, v1}, LFl2;->f(Lax0;)V

    invoke-static {v0, p2}, LXt2;->b(LXt2;LQt2;)V

    :cond_1
    :goto_0
    iget-boolean p1, v0, LXt2;->t:Z

    if-eqz p1, :cond_2

    sget-object p1, LQt2;->b:LQt2;

    return-object p1

    :cond_2
    return-object p2
.end method

.method public final onEnd(Lut2;)V
    .locals 5

    const/4 v0, 0x0

    iput-boolean v0, p0, LXw0;->b:Z

    iput-boolean v0, p0, LXw0;->c:Z

    iget-object v0, p0, LXw0;->d:LQt2;

    iget-object p1, p1, Lut2;->a:Ltt2;

    invoke-virtual {p1}, Ltt2;->b()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long p1, v1, v3

    if-lez p1, :cond_0

    if-eqz v0, :cond_0

    iget-object p1, v0, LQt2;->a:LMt2;

    iget-object v1, p0, LXw0;->a:LXt2;

    iget-object v2, v1, LXt2;->s:LFl2;

    const/16 v3, 0x8

    invoke-virtual {p1, v3}, LMt2;->g(I)LSw0;

    move-result-object v4

    invoke-static {v4}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v4

    invoke-virtual {v2, v4}, LFl2;->f(Lax0;)V

    iget-object v2, v1, LXt2;->r:LFl2;

    invoke-virtual {p1, v3}, LMt2;->g(I)LSw0;

    move-result-object p1

    invoke-static {p1}, Ldu2;->h(LSw0;)Lax0;

    move-result-object p1

    invoke-virtual {v2, p1}, LFl2;->f(Lax0;)V

    invoke-static {v1, v0}, LXt2;->b(LXt2;LQt2;)V

    :cond_0
    const/4 p1, 0x0

    iput-object p1, p0, LXw0;->d:LQt2;

    return-void
.end method

.method public final onPrepare(Lut2;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LXw0;->b:Z

    iput-boolean v0, p0, LXw0;->c:Z

    invoke-super {p0, p1}, Lnt2;->onPrepare(Lut2;)V

    return-void
.end method

.method public final onProgress(LQt2;Ljava/util/List;)LQt2;
    .locals 0

    iget-object p2, p0, LXw0;->a:LXt2;

    invoke-static {p2, p1}, LXt2;->b(LXt2;LQt2;)V

    iget-boolean p2, p2, LXt2;->t:Z

    if-eqz p2, :cond_0

    sget-object p1, LQt2;->b:LQt2;

    :cond_0
    return-object p1
.end method

.method public final onStart(Lut2;Lmt2;)Lmt2;
    .locals 0

    const/4 p1, 0x0

    iput-boolean p1, p0, LXw0;->b:Z

    return-object p2
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public final run()V
    .locals 5

    iget-boolean v0, p0, LXw0;->b:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LXw0;->b:Z

    iput-boolean v0, p0, LXw0;->c:Z

    iget-object v0, p0, LXw0;->d:LQt2;

    if-eqz v0, :cond_0

    iget-object v1, p0, LXw0;->a:LXt2;

    iget-object v2, v1, LXt2;->s:LFl2;

    const/16 v3, 0x8

    iget-object v4, v0, LQt2;->a:LMt2;

    invoke-virtual {v4, v3}, LMt2;->g(I)LSw0;

    move-result-object v3

    invoke-static {v3}, Ldu2;->h(LSw0;)Lax0;

    move-result-object v3

    invoke-virtual {v2, v3}, LFl2;->f(Lax0;)V

    invoke-static {v1, v0}, LXt2;->b(LXt2;LQt2;)V

    const/4 v0, 0x0

    iput-object v0, p0, LXw0;->d:LQt2;

    :cond_0
    return-void
.end method
