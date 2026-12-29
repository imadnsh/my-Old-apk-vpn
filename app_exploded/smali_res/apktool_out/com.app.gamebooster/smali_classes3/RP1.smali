.class public final LRP1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LKP1;

.field public final b:Lq31;


# direct methods
.method public constructor <init>(LQP1;Lwx0;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, LQP1;->d:LKP1;

    iput-object v0, p0, LRP1;->a:LKP1;

    new-instance v0, Lq31;

    const/4 v1, 0x4

    invoke-static {v1, p1}, LQP1;->j(ILQP1;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v0, v2}, Lq31;-><init>(I)V

    iput-object v0, p0, LRP1;->b:Lq31;

    invoke-static {v1, p1}, LQP1;->j(ILQP1;)Ljava/util/List;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQP1;

    iget v3, v2, LQP1;->g:I

    invoke-virtual {p2, v3}, Lwx0;->a(I)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, LRP1;->b:Lq31;

    iget v2, v2, LQP1;->g:I

    invoke-virtual {v3, v2}, Lq31;->a(I)Z

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method
