.class public final Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpf2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "com/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Ljava/lang/Object;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Ljava/lang/Object;",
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
.field final synthetic $delegateAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $elementAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory<",
            "TTYPE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;Lpf2;Lpf2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory<",
            "TTYPE;>;",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;->$delegateAdapter:Lpf2;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            ")TTYPE;"
        }
    .end annotation

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;->$delegateAdapter:Lpf2;

    const-string v2, "delegateAdapter"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    const-string v3, "elementAdapter"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p1, v1, v2}, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;->read(LpC0;Lpf2;Lpf2;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "TTYPE;)V"
        }
    .end annotation

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;->this$0:Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;->$delegateAdapter:Lpf2;

    const-string v2, "delegateAdapter"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    const-string v3, "elementAdapter"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p1, p2, v1, v2}, Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;->write(LHC0;Ljava/lang/Object;Lpf2;Lpf2;)V

    return-void
.end method
