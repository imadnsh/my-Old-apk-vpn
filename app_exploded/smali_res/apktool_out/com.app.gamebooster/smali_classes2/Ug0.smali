.class public final LUg0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;LyF;)V
    .locals 0

    iput-object p1, p0, LUg0;->g:Ljava/lang/String;

    iput-object p2, p0, LUg0;->h:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LUg0;

    iget-object v1, p0, LUg0;->g:Ljava/lang/String;

    iget-object v2, p0, LUg0;->h:Ljava/lang/String;

    invoke-direct {v0, v1, v2, p2}, LUg0;-><init>(Ljava/lang/String;Ljava/lang/String;LyF;)V

    iput-object p1, v0, LUg0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lbr1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LUg0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LUg0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LUg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LUg0;->f:Ljava/lang/Object;

    check-cast p1, Lbr1;

    invoke-virtual {p1}, Lbr1;->c()LI31;

    move-result-object v0

    sget-object v1, LVg0;->g:LZq1;

    invoke-virtual {p1, v1}, Lbr1;->b(LZq1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Set;

    if-nez p1, :cond_0

    sget-object p1, Ly00;->a:Ly00;

    :cond_0
    iget-object v2, p0, LUg0;->g:Ljava/lang/String;

    invoke-static {p1, v2}, LlS1;->u0(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, LI31;->h(LZq1;Ljava/lang/Object;)V

    sget-object p1, LVg0;->d:LOg0;

    invoke-static {p1, v2}, LOg0;->a(LOg0;Ljava/lang/String;)LZq1;

    move-result-object p1

    iget-object v1, p0, LUg0;->h:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, LI31;->h(LZq1;Ljava/lang/Object;)V

    invoke-virtual {v0}, Lbr1;->d()LI31;

    move-result-object p1

    return-object p1
.end method
