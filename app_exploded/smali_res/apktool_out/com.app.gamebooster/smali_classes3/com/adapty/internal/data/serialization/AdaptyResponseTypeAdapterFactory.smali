.class public final Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TYPE:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lqf2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002BE\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012.\u0010\u0008\u001a*\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00070\u0005\u00a2\u0006\u0004\u0008\t\u0010\nB\u001f\u0008\u0016\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\t\u0010\rJ3\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\"\u0004\u0008\u0001\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0003H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00028\u00002\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J;\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u00072\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010 R<\u0010\u0008\u001a*\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00070\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010!\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;",
        "TYPE",
        "Lqf2;",
        "LRg2;",
        "typeToken",
        "Lkotlin/Function3;",
        "LTi0;",
        "Lpf2;",
        "createTypeAdapter",
        "<init>",
        "(LRg2;LHe0;)V",
        "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;",
        "responseDataExtractor",
        "(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V",
        "T",
        "gson",
        "type",
        "create",
        "(LTi0;LRg2;)Lpf2;",
        "LHC0;",
        "out",
        "value",
        "delegateAdapter",
        "LTi2;",
        "write",
        "(LHC0;Ljava/lang/Object;Lpf2;)V",
        "LpC0;",
        "in",
        "LPB0;",
        "elementAdapter",
        "read",
        "(LpC0;Lpf2;Lpf2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)Ljava/lang/Object;",
        "LRg2;",
        "LHe0;",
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


# instance fields
.field private final createTypeAdapter:LHe0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LHe0;"
        }
    .end annotation
.end field

.field private final typeToken:LRg2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRg2<",
            "TTYPE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRg2;LHe0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRg2<",
            "TTYPE;>;",
            "LHe0;",
            ")V"
        }
    .end annotation

    const-string v0, "typeToken"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "createTypeAdapter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;->typeToken:LRg2;

    .line 3
    iput-object p2, p0, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;->createTypeAdapter:LHe0;

    return-void
.end method

.method public constructor <init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRg2<",
            "TTYPE;>;",
            "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;",
            ")V"
        }
    .end annotation

    const-string v0, "typeToken"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "responseDataExtractor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory$1;

    invoke-direct {v0, p2}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory$1;-><init>(Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    invoke-direct {p0, p1, v0}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;LHe0;)V

    return-void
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

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;->typeToken:LRg2;

    invoke-virtual {p2}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object p2

    invoke-virtual {v1, p2}, LRg2;->isAssignableFrom(Ljava/lang/reflect/Type;)Z

    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p2, :cond_0

    return-object v0

    :cond_0
    iget-object p2, p0, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;->createTypeAdapter:LHe0;

    iget-object v0, p0, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;->typeToken:LRg2;

    invoke-interface {p2, v0, p1, p0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.data.serialization.AdaptyResponseTypeAdapterFactory.create>"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lpf2;

    return-object p1

    :catchall_0
    return-object v0
.end method

.method public final read(LpC0;Lpf2;Lpf2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            "Lpf2;",
            "Lpf2;",
            "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;",
            ")TTYPE;"
        }
    .end annotation

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "elementAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "responseDataExtractor"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    const-string p3, "jsonElement"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p4, p1}, Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;->extract(LPB0;)LPB0;

    move-result-object p3

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, p3

    :goto_0
    invoke-virtual {p2, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final write(LHC0;Ljava/lang/Object;Lpf2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "TTYPE;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method
