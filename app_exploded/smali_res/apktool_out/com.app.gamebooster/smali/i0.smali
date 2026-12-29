.class public final Li0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lj0;


# direct methods
.method public constructor <init>(Lj0;LyF;)V
    .locals 0

    iput-object p1, p0, Li0;->f:Lj0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, Li0;

    iget-object v0, p0, Li0;->f:Lj0;

    invoke-direct {p1, v0, p2}, Li0;-><init>(Lj0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Li0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Li0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Li0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Li0;->f:Lj0;

    iget-object v0, p1, Lj0;->o:Lil0;

    if-eqz v0, :cond_1

    new-instance v1, Ljl0;

    invoke-direct {v1, v0}, Ljl0;-><init>(Lil0;)V

    iget-object v0, p1, Lj0;->c:Ls31;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lg11;->getCoroutineScope()LSG;

    move-result-object v3

    new-instance v4, LU;

    invoke-direct {v4, v0, v1, v2}, LU;-><init>(Ls31;Ljl0;LyF;)V

    const/4 v0, 0x3

    invoke-static {v3, v2, v2, v4, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_0
    iput-object v2, p1, Lj0;->o:Lil0;

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
