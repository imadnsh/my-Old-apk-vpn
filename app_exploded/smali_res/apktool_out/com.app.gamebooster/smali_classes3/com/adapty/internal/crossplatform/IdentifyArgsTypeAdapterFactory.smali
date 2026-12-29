.class public final Lcom/adapty/internal/crossplatform/IdentifyArgsTypeAdapterFactory;
.super Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory<",
        "Lcom/adapty/internal/crossplatform/IdentifyArgs;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J;\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ5\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/IdentifyArgsTypeAdapterFactory;",
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;",
        "Lcom/adapty/internal/crossplatform/IdentifyArgs;",
        "<init>",
        "()V",
        "LHC0;",
        "out",
        "value",
        "Lpf2;",
        "delegateAdapter",
        "LPB0;",
        "elementAdapter",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/internal/crossplatform/IdentifyArgs;Lpf2;Lpf2;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;Lpf2;Lpf2;)Lcom/adapty/internal/crossplatform/IdentifyArgs;",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    const-class v0, Lcom/adapty/internal/crossplatform/IdentifyArgs;

    invoke-direct {p0, v0}, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public read(LpC0;Lpf2;Lpf2;)Lcom/adapty/internal/crossplatform/IdentifyArgs;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            "Lpf2;",
            "Lpf2;",
            ")",
            "Lcom/adapty/internal/crossplatform/IdentifyArgs;"
        }
    .end annotation

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "elementAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p3, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object p1

    .line 3
    const-string p3, "parameters"

    invoke-static {p1, p3}, Lcom/adapty/internal/crossplatform/UtilsKt;->removeNode(LgC0;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object p3

    .line 4
    iget-object p3, p3, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 5
    check-cast p3, LPB0;

    .line 6
    instance-of v0, p3, LgC0;

    if-eqz v0, :cond_0

    .line 7
    check-cast p3, LgC0;

    const-string v0, "obfuscated_account_id"

    invoke-static {p3, v0}, Lcom/adapty/internal/crossplatform/UtilsKt;->removeNode(LgC0;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object p3

    .line 8
    const-string v0, "gp_obfuscated_account_id"

    invoke-static {p3, v0}, Lkotlin/Pair;->a(Lkotlin/Pair;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object p3

    invoke-static {p1, p3}, Lcom/adapty/internal/crossplatform/UtilsKt;->addNodeIfNotEmpty(LgC0;Lkotlin/Pair;)V

    .line 9
    :cond_0
    invoke-virtual {p2, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/crossplatform/IdentifyArgs;

    return-object p1
.end method

.method public bridge synthetic read(LpC0;Lpf2;Lpf2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/IdentifyArgsTypeAdapterFactory;->read(LpC0;Lpf2;Lpf2;)Lcom/adapty/internal/crossplatform/IdentifyArgs;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/internal/crossplatform/IdentifyArgs;Lpf2;Lpf2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "Lcom/adapty/internal/crossplatform/IdentifyArgs;",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "elementAdapter"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p3, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;Lpf2;Lpf2;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/internal/crossplatform/IdentifyArgs;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/IdentifyArgsTypeAdapterFactory;->write(LHC0;Lcom/adapty/internal/crossplatform/IdentifyArgs;Lpf2;Lpf2;)V

    return-void
.end method
