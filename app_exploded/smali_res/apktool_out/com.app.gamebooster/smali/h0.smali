.class public final Lh0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lj0;


# direct methods
.method public constructor <init>(Lj0;LyF;)V
    .locals 0

    iput-object p1, p0, Lh0;->f:Lj0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, Lh0;

    iget-object v0, p0, Lh0;->f:Lj0;

    invoke-direct {p1, v0, p2}, Lh0;-><init>(Lj0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lh0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lh0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lh0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lh0;->f:Lj0;

    iget-object v0, p1, Lj0;->o:Lil0;

    if-nez v0, :cond_1

    new-instance v0, Lil0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p1, Lj0;->c:Ls31;

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Lg11;->getCoroutineScope()LSG;

    move-result-object v2

    new-instance v3, LT;

    const/4 v4, 0x0

    invoke-direct {v3, v1, v0, v4}, LT;-><init>(Ls31;Lil0;LyF;)V

    const/4 v1, 0x3

    invoke-static {v2, v4, v4, v3, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_0
    iput-object v0, p1, Lj0;->o:Lil0;

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
