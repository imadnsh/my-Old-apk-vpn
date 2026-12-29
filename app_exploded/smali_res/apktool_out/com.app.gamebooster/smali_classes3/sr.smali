.class public final Lsr;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LId;


# instance fields
.field public final a:LhI0;

.field public final b:LRc0;

.field public final c:Ljava/util/Map;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LhI0;LRc0;Ljava/util/Map;)V
    .locals 1

    const-string v0, "builtIns"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fqName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsr;->a:LhI0;

    iput-object p2, p0, Lsr;->b:LRc0;

    iput-object p3, p0, Lsr;->c:Ljava/util/Map;

    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, Li2;

    const/4 p3, 0x4

    invoke-direct {p2, p0, p3}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lsr;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lsr;->c:Ljava/util/Map;

    return-object v0
.end method

.method public final b()LRc0;
    .locals 1

    iget-object v0, p0, Lsr;->b:LRc0;

    return-object v0
.end method

.method public final getSource()LIX1;
    .locals 1

    sget-object v0, LIX1;->j9:Ltd1;

    return-object v0
.end method

.method public final getType()LtI0;
    .locals 2

    iget-object v0, p0, Lsr;->d:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "getValue(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LtI0;

    return-object v0
.end method
