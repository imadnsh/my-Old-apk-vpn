.class public final Lcom/adapty/internal/crossplatform/AdaptyAttributionSourceSerializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LsC0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LsC0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyAttributionSourceSerializer;",
        "LsC0;",
        "Lcom/adapty/models/AdaptyAttributionSource;",
        "<init>",
        "()V",
        "src",
        "Ljava/lang/reflect/Type;",
        "typeOfSrc",
        "LrC0;",
        "context",
        "LPB0;",
        "serialize",
        "(Lcom/adapty/models/AdaptyAttributionSource;Ljava/lang/reflect/Type;LrC0;)LPB0;",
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
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public serialize(Lcom/adapty/models/AdaptyAttributionSource;Ljava/lang/reflect/Type;LrC0;)LPB0;
    .locals 1

    const-string v0, "src"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfSrc"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/adapty/models/AdaptyAttributionSource;->getValue()Ljava/lang/String;

    move-result-object p1

    check-cast p3, LGU1;

    invoke-virtual {p3, p1}, LGU1;->c(Ljava/lang/Object;)LPB0;

    move-result-object p1

    const-string p2, "context.serialize(src.value)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Ljava/lang/reflect/Type;LrC0;)LPB0;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/models/AdaptyAttributionSource;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyAttributionSourceSerializer;->serialize(Lcom/adapty/models/AdaptyAttributionSource;Ljava/lang/reflect/Type;LrC0;)LPB0;

    move-result-object p1

    return-object p1
.end method
