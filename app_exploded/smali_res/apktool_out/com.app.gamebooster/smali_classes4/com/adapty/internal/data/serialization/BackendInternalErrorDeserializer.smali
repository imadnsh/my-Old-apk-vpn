.class public final Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMB0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LMB0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 \u000e2\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000eB\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J-\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer;",
        "LMB0;",
        "",
        "Lcom/adapty/internal/data/models/BackendError$InternalError;",
        "<init>",
        "()V",
        "LPB0;",
        "jsonElement",
        "Ljava/lang/reflect/Type;",
        "type",
        "LLB0;",
        "context",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/util/Set;",
        "Companion",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final CODE:Ljava/lang/String; = "code"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final Companion:Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer$Companion;

.field public static final ERRORS:Ljava/lang/String; = "errors"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ERROR_CODE:Ljava/lang/String; = "error_code"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer;->Companion:Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method

.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPB0;",
            "Ljava/lang/reflect/Type;",
            "LLB0;",
            ")",
            "Ljava/util/Set<",
            "Lcom/adapty/internal/data/models/BackendError$InternalError;",
            ">;"
        }
    .end annotation

    const-string v0, "jsonElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "context"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p2, p1, LgC0;

    if-eqz p2, :cond_e

    .line 3
    :try_start_0
    move-object p2, p1

    check-cast p2, LgC0;

    const-string p3, "detail"

    invoke-virtual {p2, p3}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    .line 4
    :goto_0
    instance-of p3, p2, LiI1;

    const/4 v1, 0x0

    if-eqz p3, :cond_0

    move-object p2, v1

    .line 5
    :cond_0
    check-cast p2, LzB0;

    if-eqz p2, :cond_5

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    iget-object p2, p2, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    .line 8
    :cond_1
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    .line 9
    check-cast p3, LPB0;

    .line 10
    :try_start_1
    invoke-virtual {p3}, LPB0;->j()LgC0;

    move-result-object p3

    invoke-virtual {p3, v0}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p3

    invoke-virtual {p3}, LlC0;->n()Ljava/lang/String;

    move-result-object p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p3

    invoke-static {p3}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p3

    .line 11
    :goto_2
    instance-of v2, p3, LiI1;

    if-eqz v2, :cond_2

    move-object p3, v1

    .line 12
    :cond_2
    check-cast p3, Ljava/lang/String;

    if-eqz p3, :cond_3

    new-instance v2, Lcom/adapty/internal/data/models/BackendError$InternalError;

    invoke-direct {v2, p3}, Lcom/adapty/internal/data/models/BackendError$InternalError;-><init>(Ljava/lang/String;)V

    goto :goto_3

    :cond_3
    move-object v2, v1

    :goto_3
    if-eqz v2, :cond_1

    .line 13
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 14
    :cond_4
    invoke-static {p1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    return-object p1

    .line 15
    :cond_5
    :try_start_2
    move-object p2, p1

    check-cast p2, LgC0;

    const-string p3, "error_code"

    invoke-virtual {p2, p3}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p2

    invoke-virtual {p2}, LlC0;->n()Ljava/lang/String;

    move-result-object p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception p2

    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    .line 16
    :goto_4
    instance-of p3, p2, LiI1;

    if-eqz p3, :cond_6

    move-object p2, v1

    .line 17
    :cond_6
    check-cast p2, Ljava/lang/String;

    if-eqz p2, :cond_7

    .line 18
    new-instance p1, Lcom/adapty/internal/data/models/BackendError$InternalError;

    invoke-direct {p1, p2}, Lcom/adapty/internal/data/models/BackendError$InternalError;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    return-object p1

    .line 19
    :cond_7
    :try_start_3
    check-cast p1, LgC0;

    const-string p2, "errors"

    invoke-virtual {p1, p2}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_5

    :catchall_3
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 20
    :goto_5
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_8

    move-object p1, v1

    .line 21
    :cond_8
    check-cast p1, LzB0;

    if-nez p1, :cond_9

    goto :goto_9

    .line 22
    :cond_9
    new-instance p2, Ljava/util/LinkedHashSet;

    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 23
    iget-object p1, p1, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    .line 24
    :cond_a
    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_d

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    .line 25
    check-cast p3, LPB0;

    .line 26
    :try_start_4
    invoke-virtual {p3}, LPB0;->j()LgC0;

    move-result-object p3

    const-string v0, "code"

    invoke-virtual {p3, v0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p3

    invoke-virtual {p3}, LPB0;->n()Ljava/lang/String;

    move-result-object p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_7

    :catchall_4
    move-exception p3

    invoke-static {p3}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p3

    .line 27
    :goto_7
    instance-of v0, p3, LiI1;

    if-eqz v0, :cond_b

    move-object p3, v1

    .line 28
    :cond_b
    check-cast p3, Ljava/lang/String;

    if-eqz p3, :cond_c

    .line 29
    new-instance v0, Lcom/adapty/internal/data/models/BackendError$InternalError;

    invoke-direct {v0, p3}, Lcom/adapty/internal/data/models/BackendError$InternalError;-><init>(Ljava/lang/String;)V

    goto :goto_8

    :cond_c
    move-object v0, v1

    :goto_8
    if-eqz v0, :cond_a

    .line 30
    invoke-interface {p2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_d
    return-object p2

    .line 31
    :cond_e
    :goto_9
    sget-object p1, Ly00;->a:Ly00;

    return-object p1
.end method
