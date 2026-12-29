.class public abstract Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;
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
        "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008 \u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J;\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u00002\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\nH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J5\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\nH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J3\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\n\"\u0004\u0008\u0001\u0010\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0018H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;",
        "TYPE",
        "Lqf2;",
        "Ljava/lang/Class;",
        "clazz",
        "<init>",
        "(Ljava/lang/Class;)V",
        "LHC0;",
        "out",
        "value",
        "Lpf2;",
        "delegateAdapter",
        "LPB0;",
        "elementAdapter",
        "LTi2;",
        "write",
        "(LHC0;Ljava/lang/Object;Lpf2;Lpf2;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;Lpf2;Lpf2;)Ljava/lang/Object;",
        "T",
        "LTi0;",
        "gson",
        "LRg2;",
        "type",
        "create",
        "(LTi0;LRg2;)Lpf2;",
        "Ljava/lang/Class;",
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
.field private final clazz:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TTYPE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TTYPE;>;)V"
        }
    .end annotation

    const-string v0, "clazz"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;->clazz:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public create(LTi0;LRg2;)Lpf2;
    .locals 1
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

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;->clazz:Ljava/lang/Class;

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p2, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;->clazz:Ljava/lang/Class;

    invoke-static {p2}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object p2

    invoke-virtual {p1, p0, p2}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object p2

    const-class v0, LPB0;

    invoke-virtual {p1, v0}, LTi0;->g(Ljava/lang/Class;)Lpf2;

    move-result-object p1

    new-instance v0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;

    invoke-direct {v0, p0, p2, p1}, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;-><init>(Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;Lpf2;Lpf2;)V

    invoke-virtual {v0}, Lpf2;->nullSafe()Lpf2;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.BaseTypeAdapterFactory.create>"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public read(LpC0;Lpf2;Lpf2;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            "Lpf2;",
            "Lpf2;",
            ")TTYPE;"
        }
    .end annotation

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "elementAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Ljava/lang/Object;Lpf2;Lpf2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "TTYPE;",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "delegateAdapter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "elementAdapter"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method
