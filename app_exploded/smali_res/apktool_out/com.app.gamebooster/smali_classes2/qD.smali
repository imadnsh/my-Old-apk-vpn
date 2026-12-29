.class public final LqD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;
.implements Ldp0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LqD$a;
    }
.end annotation


# instance fields
.field public final a:LpD;

.field public final b:Ldo0;

.field public final c:Lip0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LqD$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LqD$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LpD;Ldo0;Lip0;)V
    .locals 1

    const-string v0, "_configModelStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_paramsBackendService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LqD;->a:LpD;

    iput-object p2, p0, LqD;->b:Ldo0;

    iput-object p3, p0, LqD;->c:Lip0;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LqD;->a:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    new-instance v1, LrD;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p0, v2}, LrD;-><init>(Ljava/lang/String;LqD;LyF;)V

    const/4 v0, 0x1

    invoke-static {v1, v0}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final c(LT01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LT01;->c:Ljava/lang/String;

    const-string p2, "appId"

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LqD;->a()V

    return-void
.end method

.method public final h(LQ01;Ljava/lang/String;)V
    .locals 1

    check-cast p1, LoD;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "tag"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "NORMAL"

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LqD;->a()V

    return-void
.end method

.method public final start()V
    .locals 1

    iget-object v0, p0, LqD;->a:LpD;

    invoke-virtual {v0, p0}, LmV1;->e(Ldp0;)V

    invoke-virtual {p0}, LqD;->a()V

    return-void
.end method
