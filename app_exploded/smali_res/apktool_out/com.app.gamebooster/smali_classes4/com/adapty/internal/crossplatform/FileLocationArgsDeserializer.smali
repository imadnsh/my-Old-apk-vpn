.class public final Lcom/adapty/internal/crossplatform/FileLocationArgsDeserializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMB0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LMB0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/FileLocationArgsDeserializer;",
        "LMB0;",
        "Lcom/adapty/internal/crossplatform/FileLocationArgs;",
        "<init>",
        "()V",
        "LPB0;",
        "json",
        "Ljava/lang/reflect/Type;",
        "typeOfT",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/crossplatform/FileLocationArgs;",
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
.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/crossplatform/FileLocationArgs;
    .locals 1

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeOfT"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p2, p1, LgC0;

    const/4 p3, 0x0

    if-eqz p2, :cond_0

    check-cast p1, LgC0;

    goto :goto_0

    :cond_0
    move-object p1, p3

    :goto_0
    if-eqz p1, :cond_7

    .line 3
    :try_start_0
    const-string p2, "asset_id"

    invoke-virtual {p1, p2}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p2

    invoke-virtual {p2}, LlC0;->n()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lez v0, :cond_1

    goto :goto_1

    :cond_1
    move-object p2, p3

    goto :goto_1

    :catchall_0
    move-exception p2

    .line 4
    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    .line 5
    :goto_1
    instance-of v0, p2, LiI1;

    if-eqz v0, :cond_2

    move-object p2, p3

    .line 6
    :cond_2
    check-cast p2, Ljava/lang/String;

    if-eqz p2, :cond_3

    .line 7
    new-instance p1, Lcom/adapty/internal/crossplatform/FileLocationArgs;

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/FileLocationArgs;-><init>(Ljava/lang/String;)V

    return-object p1

    .line 8
    :cond_3
    :try_start_1
    const-string p2, "path"

    invoke-virtual {p1, p2}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p1

    invoke-virtual {p1}, LlC0;->n()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-lez p2, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, p3

    goto :goto_2

    :catchall_1
    move-exception p1

    .line 9
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 10
    :goto_2
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_5

    move-object p1, p3

    .line 11
    :cond_5
    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_6

    goto :goto_3

    .line 12
    :cond_6
    new-instance p2, Lcom/adapty/internal/crossplatform/FileLocationArgs;

    invoke-direct {p2, p1}, Lcom/adapty/internal/crossplatform/FileLocationArgs;-><init>(Ljava/lang/String;)V

    return-object p2

    :cond_7
    :goto_3
    return-object p3
.end method

.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/FileLocationArgsDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/crossplatform/FileLocationArgs;

    move-result-object p1

    return-object p1
.end method
