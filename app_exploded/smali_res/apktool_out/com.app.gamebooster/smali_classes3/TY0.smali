.class public final LTY0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final a:LVY0;

.field public final b:Z

.field public final c:Lsu1;


# direct methods
.method public constructor <init>(LVY0;ZLsu1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTY0;->a:LVY0;

    iput-boolean p2, p0, LTY0;->b:Z

    iput-object p3, p0, LTY0;->c:Lsu1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LTY0;->a:LVY0;

    iget-object v1, v0, LVY0;->a:LBL0;

    iget-object v2, v1, LBL0;->c:Ljava/lang/Object;

    check-cast v2, LlM;

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->e:Ljava/lang/Object;

    check-cast v1, LBd;

    invoke-virtual {v0, v2}, LVY0;->a(LlM;)LG;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-boolean v2, p0, LTY0;->b:Z

    iget-object v3, p0, LTY0;->c:Lsu1;

    if-eqz v2, :cond_0

    invoke-interface {v1, v0, v3}, LLd;->t(LG;Lsu1;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-interface {v1, v0, v3}, LLd;->s(LG;Lsu1;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    sget-object v0, Ls00;->a:Ls00;

    :cond_2
    return-object v0
.end method
