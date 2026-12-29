.class public final LgC0;
.super LPB0;
.source "SourceFile"


# instance fields
.field public final a:LRO0;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LRO0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LRO0;-><init>(Z)V

    iput-object v0, p0, LgC0;->a:LRO0;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-eq p1, p0, :cond_1

    instance-of v0, p1, LgC0;

    if-eqz v0, :cond_0

    check-cast p1, LgC0;

    iget-object p1, p1, LgC0;->a:LRO0;

    iget-object v0, p0, LgC0;->a:LRO0;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LgC0;->a:LRO0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final o(Ljava/lang/String;LPB0;)V
    .locals 1

    if-nez p2, :cond_0

    sget-object p2, LcC0;->a:LcC0;

    :cond_0
    iget-object v0, p0, LgC0;->a:LRO0;

    invoke-virtual {v0, p1, p2}, LRO0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final q(Ljava/lang/Number;Ljava/lang/String;)V
    .locals 1

    new-instance v0, LlC0;

    invoke-direct {v0, p1}, LlC0;-><init>(Ljava/lang/Number;)V

    invoke-virtual {p0, p2, v0}, LgC0;->o(Ljava/lang/String;LPB0;)V

    return-void
.end method

.method public final r(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 1

    new-instance v0, LlC0;

    invoke-direct {v0, p2}, LlC0;-><init>(Ljava/lang/Boolean;)V

    invoke-virtual {p0, p1, v0}, LgC0;->o(Ljava/lang/String;LPB0;)V

    return-void
.end method

.method public final s(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    if-nez p2, :cond_0

    sget-object p2, LcC0;->a:LcC0;

    goto :goto_0

    :cond_0
    new-instance v0, LlC0;

    invoke-direct {v0, p2}, LlC0;-><init>(Ljava/lang/String;)V

    move-object p2, v0

    :goto_0
    invoke-virtual {p0, p1, p2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    return-void
.end method

.method public final t(Ljava/lang/String;)LPB0;
    .locals 1

    iget-object v0, p0, LgC0;->a:LRO0;

    invoke-virtual {v0, p1}, LRO0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    return-object p1
.end method

.method public final u(Ljava/lang/String;)LzB0;
    .locals 1

    iget-object v0, p0, LgC0;->a:LRO0;

    invoke-virtual {v0, p1}, LRO0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LzB0;

    return-object p1
.end method

.method public final v(Ljava/lang/String;)LgC0;
    .locals 1

    iget-object v0, p0, LgC0;->a:LRO0;

    invoke-virtual {v0, p1}, LRO0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LgC0;

    return-object p1
.end method

.method public final w(Ljava/lang/String;)LlC0;
    .locals 1

    iget-object v0, p0, LgC0;->a:LRO0;

    invoke-virtual {v0, p1}, LRO0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LlC0;

    return-object p1
.end method

.method public final x(Ljava/lang/String;)LPB0;
    .locals 1

    iget-object v0, p0, LgC0;->a:LRO0;

    invoke-virtual {v0, p1}, LRO0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    return-object p1
.end method
