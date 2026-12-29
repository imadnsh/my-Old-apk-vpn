.class public final LVd2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lnf2;

.field public final b:LOl1;

.field public final synthetic c:Lde2;


# direct methods
.method public constructor <init>(Lde2;Lnf2;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVd2;->c:Lde2;

    iput-object p2, p0, LVd2;->a:Lnf2;

    const/4 p1, 0x0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LVd2;->b:LOl1;

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LUd2;
    .locals 8

    iget-object v0, p0, LVd2;->b:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUd2;

    iget-object v2, p0, LVd2;->c:Lde2;

    if-nez v1, :cond_0

    new-instance v1, LUd2;

    new-instance v3, LZd2;

    invoke-virtual {v2}, Lde2;->c()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {p2, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2}, Lde2;->c()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {p2, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iget-object v6, p0, LVd2;->a:Lnf2;

    iget-object v7, v6, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {v7, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lpd;

    invoke-virtual {v5}, Lpd;->d()V

    invoke-direct {v3, v2, v4, v5, v6}, LZd2;-><init>(Lde2;Ljava/lang/Object;Lpd;Lmf2;)V

    invoke-direct {v1, p0, v3, p1, p2}, LUd2;-><init>(LVd2;LZd2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, v2, Lde2;->i:LlX1;

    invoke-virtual {v0, v3}, LlX1;->add(Ljava/lang/Object;)Z

    :cond_0
    check-cast p2, LEI0;

    iput-object p2, v1, LUd2;->c:LEI0;

    iput-object p1, v1, LUd2;->b:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v2}, Lde2;->f()LXd2;

    move-result-object p1

    invoke-virtual {v1, p1}, LUd2;->b(LXd2;)V

    return-object v1
.end method
