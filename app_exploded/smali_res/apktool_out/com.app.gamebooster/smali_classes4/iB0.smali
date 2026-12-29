.class public final LiB0;
.super LdB0;
.source "SourceFile"


# instance fields
.field public final e:LnB0;

.field public final f:LjB0;

.field public final g:Lqw;

.field public final h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LnB0;LjB0;Lqw;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, LzR0;-><init>()V

    iput-object p1, p0, LiB0;->e:LnB0;

    iput-object p2, p0, LiB0;->f:LjB0;

    iput-object p3, p0, LiB0;->g:Lqw;

    iput-object p4, p0, LiB0;->h:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final j(Ljava/lang/Throwable;)V
    .locals 6

    iget-object p1, p0, LiB0;->g:Lqw;

    invoke-static {p1}, LnB0;->W(LzR0;)Lqw;

    move-result-object v0

    iget-object v1, p0, LiB0;->e:LnB0;

    iget-object v2, p0, LiB0;->f:LjB0;

    iget-object v3, p0, LiB0;->h:Ljava/lang/Object;

    if-eqz v0, :cond_0

    invoke-virtual {v1, v2, v0, v3}, LnB0;->f0(LjB0;Lqw;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v2, LjB0;->a:Ln91;

    new-instance v4, LZO0;

    const/4 v5, 0x2

    invoke-direct {v4, v5}, LZO0;-><init>(I)V

    invoke-virtual {v0, v4, v5}, LzR0;->c(LzR0;I)Z

    invoke-static {p1}, LnB0;->W(LzR0;)Lqw;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {v1, v2, p1, v3}, LnB0;->f0(LjB0;Lqw;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-virtual {v1, v2, v3}, LnB0;->B(LjB0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, p1}, LnB0;->p(Ljava/lang/Object;)V

    return-void
.end method
