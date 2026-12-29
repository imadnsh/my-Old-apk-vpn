.class public final Lz22;
.super Ld11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz22$a;
    }
.end annotation


# static fields
.field public static final e:Lz22$a;


# instance fields
.field public final c:LLq0;

.field public final d:LpD;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lz22$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lz22$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lz22;->e:Lz22$a;

    return-void
.end method

.method public constructor <init>(Ly22;LYn0;LLq0;LpD;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "opRepo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Ld11;-><init>(Lmn0;LYn0;)V

    iput-object p3, p0, Lz22;->c:LLq0;

    iput-object p4, p0, Lz22;->d:LpD;

    return-void
.end method


# virtual methods
.method public final A(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)LSf1;
    .locals 9

    check-cast p1, Lx22;

    sget-object p2, Lz22;->e:Lz22$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lz22$a;->a(Lx22;)Lkotlin/Pair;

    move-result-object p2

    new-instance v0, Lok2;

    iget-object p3, p0, Lz22;->d:LpD;

    invoke-virtual {p3}, LmV1;->a()LQ01;

    move-result-object p3

    check-cast p3, LoD;

    invoke-virtual {p3}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v1

    iget-object p3, p0, Lz22;->c:LLq0;

    invoke-virtual {p3}, LmV1;->a()LQ01;

    move-result-object p4

    check-cast p4, LKq0;

    invoke-virtual {p4}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3}, LmV1;->a()LQ01;

    move-result-object p3

    check-cast p3, LKq0;

    invoke-virtual {p3}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lx22;->getType()LL22;

    move-result-object v5

    iget-object p3, p2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-virtual {p1}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v7

    iget-object p1, p2, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v8, p1

    check-cast v8, LK22;

    invoke-direct/range {v0 .. v8}, Lok2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL22;ZLjava/lang/String;LK22;)V

    return-object v0
.end method

.method public final i(LQ01;)LnH;
    .locals 11

    check-cast p1, Lx22;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lz22;->e:Lz22$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lz22$a;->a(Lx22;)Lkotlin/Pair;

    move-result-object v0

    new-instance v1, LnH;

    iget-object v2, p0, Lz22;->d:LpD;

    invoke-virtual {v2}, LmV1;->a()LQ01;

    move-result-object v2

    check-cast v2, LoD;

    invoke-virtual {v2}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lz22;->c:LLq0;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v4

    check-cast v4, LKq0;

    invoke-virtual {v4}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LKq0;

    invoke-virtual {v3}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lx22;->getType()LL22;

    move-result-object v6

    iget-object v7, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    invoke-virtual {p1}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v8

    iget-object p1, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v9, p1

    check-cast v9, LK22;

    move-object v10, v4

    move-object v4, v3

    move-object v3, v10

    invoke-direct/range {v1 .. v9}, LnH;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL22;ZLjava/lang/String;LK22;)V

    return-object v1
.end method

.method public final p(LQ01;)LTQ;
    .locals 4

    check-cast p1, Lx22;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LTQ;

    iget-object v1, p0, Lz22;->d:LpD;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lz22;->c:LLq0;

    invoke-virtual {v2}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LKq0;

    invoke-virtual {v3}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, LmV1;->a()LQ01;

    move-result-object v2

    check-cast v2, LKq0;

    invoke-virtual {v2}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, LQ01;->getId()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v1, v3, v2, p1}, LTQ;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method
