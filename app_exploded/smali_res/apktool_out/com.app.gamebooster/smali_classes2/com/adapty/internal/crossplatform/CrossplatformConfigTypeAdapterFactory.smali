.class public final Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J3\u0010\u000c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b\"\u0004\u0008\u0000\u0010\u00062\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00000\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;",
        "Lqf2;",
        "",
        "hasAdaptyUi",
        "<init>",
        "(Z)V",
        "T",
        "LTi0;",
        "gson",
        "LRg2;",
        "type",
        "Lpf2;",
        "create",
        "(LTi0;LRg2;)Lpf2;",
        "Z",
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
.field private final hasAdaptyUi:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;->hasAdaptyUi:Z

    return-void
.end method

.method public static final synthetic access$getHasAdaptyUi$p(Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;)Z
    .locals 0

    iget-boolean p0, p0, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;->hasAdaptyUi:Z

    return p0
.end method


# virtual methods
.method public create(LTi0;LRg2;)Lpf2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LTi0;",
            "LRg2<",
            "TT;>;)",
            "Lpf2;"
        }
    .end annotation

    const-string v0, "gson"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object p2

    const-class v0, Lcom/adapty/internal/crossplatform/CrossplatformConfig;

    invoke-virtual {v0, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-static {v0}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object p2

    invoke-virtual {p1, p0, p2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object p2

    const-class v0, LPB0;

    invoke-virtual {p1, v0}, LTi0;->g(Ljava/lang/Class;)Lpf2;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;

    invoke-direct {v1, p2, v0, p0, p1}, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory$create$result$1;-><init>(Lpf2;Lpf2;Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;LTi0;)V

    invoke-virtual {v1}, Lpf2;->nullSafe()Lpf2;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.CrossplatformConfigTypeAdapterFactory.create>"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
