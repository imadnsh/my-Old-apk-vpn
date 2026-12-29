.class public final LQe1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:LJe1;

.field public final synthetic g:LtT0$a;


# direct methods
.method public constructor <init>(LJe1;LtT0$a;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJe1;",
            "LtT0$a;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LQe1;->f:LJe1;

    iput-object p2, p0, LQe1;->g:LtT0$a;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LQe1;

    iget-object v1, p0, LQe1;->f:LJe1;

    iget-object v2, p0, LQe1;->g:LtT0$a;

    invoke-direct {v0, v1, v2, p1}, LQe1;-><init>(LJe1;LtT0$a;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LQe1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LQe1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LQe1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LQe1;->f:LJe1;

    iget-object p1, p1, LJe1;->x:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtT0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "context"

    iget-object v1, p0, LQe1;->g:LtT0$a;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LtT0;->c:LYn0;

    new-instance v2, LoT0;

    iget-object v3, v1, LtT0$a;->a:Ljava/lang/String;

    iget-object v4, v1, LtT0$a;->b:Ljava/lang/String;

    const/16 v7, 0x8

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v2 .. v8}, LoT0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {p1, v2}, LH02;->u(LYn0;LSf1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
