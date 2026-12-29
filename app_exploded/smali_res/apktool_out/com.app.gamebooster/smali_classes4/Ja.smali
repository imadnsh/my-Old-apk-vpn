.class public final synthetic LJa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lte0;

.field public final synthetic b:Z

.field public final synthetic c:LXq0;

.field public final synthetic d:LPo;


# direct methods
.method public synthetic constructor <init>(Lte0;ZLXq0;LPo;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJa;->a:Lte0;

    iput-boolean p2, p0, LJa;->b:Z

    iput-object p3, p0, LJa;->c:LXq0;

    iput-object p4, p0, LJa;->d:LPo;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, LKE;

    check-cast p1, LwJ0;

    invoke-virtual {p1}, LwJ0;->a()V

    iget-object p1, p1, LwJ0;->a:Lvu;

    iget-object v0, p0, LJa;->a:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, LJa;->b:Z

    iget-object v1, p0, LJa;->c:LXq0;

    iget-object v2, p0, LJa;->d:LPo;

    if-eqz v0, :cond_1

    invoke-interface {p1}, LIW;->k0()J

    move-result-wide v3

    iget-object v0, p1, Lvu;->b:LHS;

    invoke-virtual {v0}, LHS;->G()J

    move-result-wide v5

    invoke-virtual {v0}, LHS;->B()Ltu;

    move-result-object v7

    invoke-interface {v7}, Ltu;->n()V

    :try_start_0
    iget-object v7, v0, LHS;->a:Ljava/lang/Object;

    check-cast v7, LQ71;

    const/high16 v8, -0x40800000    # -1.0f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual {v7, v8, v9, v3, v4}, LQ71;->y(FFJ)V

    invoke-virtual {p1, v1, v2}, Lvu;->f(LXq0;LPo;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, LHS;->B()Ltu;

    move-result-object p1

    invoke-interface {p1}, Ltu;->h()V

    invoke-virtual {v0, v5, v6}, LHS;->V(J)V

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, LHS;->B()Ltu;

    move-result-object v1

    invoke-interface {v1}, Ltu;->h()V

    invoke-virtual {v0, v5, v6}, LHS;->V(J)V

    throw p1

    :cond_1
    invoke-virtual {p1, v1, v2}, Lvu;->f(LXq0;LPo;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
