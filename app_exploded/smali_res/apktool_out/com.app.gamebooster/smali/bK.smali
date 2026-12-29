.class public final LbK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lb02;


# direct methods
.method public constructor <init>(Lb02;LyF;)V
    .locals 0

    iput-object p1, p0, LbK;->g:Lb02;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LbK;

    iget-object v1, p0, LbK;->g:Lb02;

    invoke-direct {v0, v1, p2}, LbK;-><init>(Lb02;LyF;)V

    iput-object p1, v0, LbK;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lb02;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LbK;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LbK;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LbK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LbK;->f:Ljava/lang/Object;

    check-cast p1, Lb02;

    instance-of v0, p1, LtJ;

    if-eqz v0, :cond_0

    iget p1, p1, Lb02;->a:I

    iget-object v0, p0, LbK;->g:Lb02;

    iget v0, v0, Lb02;->a:I

    if-gt p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
