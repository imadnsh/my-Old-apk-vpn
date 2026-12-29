.class public final LUd2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld02;


# instance fields
.field public final a:LZd2;

.field public b:Lkotlin/jvm/functions/Function1;

.field public c:LEI0;

.field public final synthetic d:LVd2;


# direct methods
.method public constructor <init>(LVd2;LZd2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUd2;->d:LVd2;

    iput-object p2, p0, LUd2;->a:LZd2;

    iput-object p3, p0, LUd2;->b:Lkotlin/jvm/functions/Function1;

    check-cast p4, LEI0;

    iput-object p4, p0, LUd2;->c:LEI0;

    return-void
.end method


# virtual methods
.method public final b(LXd2;)V
    .locals 4

    iget-object v0, p0, LUd2;->c:LEI0;

    invoke-interface {p1}, LXd2;->a()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LUd2;->d:LVd2;

    iget-object v1, v1, LVd2;->c:Lde2;

    invoke-virtual {v1}, Lde2;->g()Z

    move-result v1

    iget-object v2, p0, LUd2;->a:LZd2;

    if-eqz v1, :cond_0

    iget-object v1, p0, LUd2;->c:LEI0;

    invoke-interface {p1}, LXd2;->c()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iget-object v3, p0, LUd2;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lf80;

    invoke-virtual {v2, v1, v0, p1}, LZd2;->f(Ljava/lang/Object;Ljava/lang/Object;Lf80;)V

    return-void

    :cond_0
    iget-object v1, p0, LUd2;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lf80;

    invoke-virtual {v2, v0, p1}, LZd2;->g(Ljava/lang/Object;Lf80;)V

    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LUd2;->d:LVd2;

    iget-object v0, v0, LVd2;->c:Lde2;

    invoke-virtual {v0}, Lde2;->f()LXd2;

    move-result-object v0

    invoke-virtual {p0, v0}, LUd2;->b(LXd2;)V

    iget-object v0, p0, LUd2;->a:LZd2;

    iget-object v0, v0, LZd2;->h:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
