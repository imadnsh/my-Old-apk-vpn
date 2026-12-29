.class public final Lcom/adapty/internal/crossplatform/SerializationHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J1\u0010\u000c\u001a\n \u000b*\u0004\u0018\u00018\u00008\u0000\"\u0004\u0008\u0000\u0010\u00062\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00000\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ(\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\n\u0008\u0000\u0010\u0006\u0018\u0001*\u00020\u00012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0086\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\n \u000b*\u0004\u0018\u00010\u00070\u00072\u0006\u0010\u0011\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/SerializationHelper;",
        "",
        "Lcom/adapty/internal/crossplatform/FileLocationTransformer;",
        "transformFileLocation",
        "<init>",
        "(Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V",
        "T",
        "",
        "json",
        "Ljava/lang/Class;",
        "type",
        "kotlin.jvm.PlatformType",
        "fromJson",
        "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;",
        "argument",
        "parseJsonArgument",
        "(Ljava/lang/Object;)Ljava/lang/Object;",
        "src",
        "toJson",
        "(Ljava/lang/Object;)Ljava/lang/String;",
        "Lcom/adapty/internal/crossplatform/FileLocationTransformer;",
        "LTi0;",
        "gson$delegate",
        "Lkotlin/Lazy;",
        "getGson",
        "()LTi0;",
        "gson",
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


# instance fields
.field private final gson$delegate:Lkotlin/Lazy;

.field private final transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V
    .locals 1

    const-string v0, "transformFileLocation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/SerializationHelper;->transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    new-instance p1, Lcom/adapty/internal/crossplatform/SerializationHelper$gson$2;

    invoke-direct {p1, p0}, Lcom/adapty/internal/crossplatform/SerializationHelper$gson$2;-><init>(Lcom/adapty/internal/crossplatform/SerializationHelper;)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/SerializationHelper;->gson$delegate:Lkotlin/Lazy;

    return-void
.end method

.method public static final synthetic access$getTransformFileLocation$p(Lcom/adapty/internal/crossplatform/SerializationHelper;)Lcom/adapty/internal/crossplatform/FileLocationTransformer;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/crossplatform/SerializationHelper;->transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    return-object p0
.end method

.method private final getGson()LTi0;
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/SerializationHelper;->gson$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "<get-gson>(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LTi0;

    return-object v0
.end method


# virtual methods
.method public final fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/SerializationHelper;->getGson()LTi0;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final parseJsonArgument(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    const/4 v0, 0x0

    :try_start_0
    instance-of v1, p1, Ljava/lang/String;

    if-eqz v1, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_3

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v0

    :goto_1
    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    invoke-static {}, Lbz0;->c0()V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_3
    :goto_2
    return-object v0
.end method

.method public final toJson(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    const-string v0, "src"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/SerializationHelper;->getGson()LTi0;

    move-result-object v0

    invoke-virtual {v0, p1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
