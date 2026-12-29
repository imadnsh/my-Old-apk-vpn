.class public final LlP1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:LHu0;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Lte0;


# direct methods
.method public constructor <init>(LHu0;ZZLte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlP1;->a:LHu0;

    iput-boolean p2, p0, LlP1;->b:Z

    iput-boolean p3, p0, LlP1;->c:Z

    iput-object p4, p0, LlP1;->d:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Lh11;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    check-cast p2, LfC;

    const p1, -0x5af0b3b9

    invoke-virtual {p2, p1}, LfC;->Y(I)V

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    sget-object p3, LWB;->a:LZ81;

    if-ne p1, p3, :cond_0

    invoke-static {p2}, Lvk;->d(LfC;)Lt31;

    move-result-object p1

    :cond_0
    move-object v2, p1

    check-cast v2, Ls31;

    sget-object p1, Le11;->a:Le11;

    iget-object p3, p0, LlP1;->a:LHu0;

    invoke-static {p1, v2, p3}, LJu0;->a(Lh11;LSx0;LHu0;)Lh11;

    move-result-object p1

    new-instance v0, LkP1;

    iget-boolean v4, p0, LlP1;->c:Z

    iget-object v5, p0, LlP1;->d:Lte0;

    iget-boolean v1, p0, LlP1;->b:Z

    const/4 v3, 0x0

    invoke-direct/range {v0 .. v5}, LkP1;-><init>(ZLs31;LNu0;ZLte0;)V

    invoke-interface {p1, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object p1
.end method
