.class public final Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory;
.super Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory<",
        "Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 \u00132\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J;\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ5\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory;",
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;",
        "Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;",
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
        "(LHC0;Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;Lpf2;Lpf2;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;Lpf2;Lpf2;)Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;",
        "Companion",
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


# static fields
.field private static final Companion:Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory$Companion;

.field public static final KEY:Ljava/lang/String; = "key"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final KEY_VALUES:Ljava/lang/String; = "key_values"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final VALUE:Ljava/lang/String; = "value"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory;->Companion:Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const-class v0, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;

    invoke-direct {p0, v0}, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public read(LpC0;Lpf2;Lpf2;)Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            "Lpf2;",
            "Lpf2;",
            ")",
            "Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;"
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

    const/4 p3, 0x0

    .line 3
    :try_start_0
    const-string v0, "key_values"

    invoke-virtual {p1, v0}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LPB0;->j()LgC0;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    move-object v0, p3

    goto :goto_1

    .line 4
    :goto_0
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    .line 5
    :goto_1
    instance-of v1, v0, LiI1;

    if-eqz v1, :cond_1

    move-object v0, p3

    .line 6
    :cond_1
    check-cast v0, LgC0;

    if-nez v0, :cond_2

    goto :goto_3

    .line 7
    :cond_2
    iget-object v0, v0, LgC0;->a:LRO0;

    invoke-virtual {v0}, LRO0;->entrySet()Ljava/util/Set;

    move-result-object v0

    .line 8
    invoke-static {v0}, Ltz;->R0(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    if-eqz v0, :cond_6

    .line 9
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_3

    goto :goto_3

    .line 10
    :cond_3
    :try_start_1
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LPB0;

    invoke-virtual {v0}, LPB0;->k()LlC0;

    move-result-object v0

    invoke-virtual {v0}, LlC0;->n()Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    .line 11
    :goto_2
    instance-of v2, v0, LiI1;

    if-eqz v2, :cond_4

    move-object v0, p3

    .line 12
    :cond_4
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_5

    :goto_3
    return-object p3

    .line 13
    :cond_5
    const-string p3, "key"

    invoke-virtual {p1, p3, v1}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    const-string p3, "value"

    invoke-virtual {p1, p3, v0}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    :cond_6
    invoke-virtual {p2, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;

    return-object p1
.end method

.method public bridge synthetic read(LpC0;Lpf2;Lpf2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory;->read(LpC0;Lpf2;Lpf2;)Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;Lpf2;Lpf2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;",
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
    check-cast p2, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory;->write(LHC0;Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;Lpf2;Lpf2;)V

    return-void
.end method
