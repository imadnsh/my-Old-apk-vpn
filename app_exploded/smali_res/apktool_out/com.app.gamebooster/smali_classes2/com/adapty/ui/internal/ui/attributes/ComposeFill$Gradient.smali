.class public final Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;
.super Lcom/adapty/ui/internal/ui/attributes/ComposeFill;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/attributes/ComposeFill;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Gradient"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;",
        "Lcom/adapty/ui/internal/ui/attributes/ComposeFill;",
        "LRq;",
        "shader",
        "<init>",
        "(LRq;)V",
        "LRq;",
        "getShader",
        "()LRq;",
        "adapty-ui_release"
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
.field public static final $stable:I


# instance fields
.field private final shader:LRq;


# direct methods
.method public constructor <init>(LRq;)V
    .locals 1

    const-string v0, "shader"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;->shader:LRq;

    return-void
.end method


# virtual methods
.method public final getShader()LRq;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;->shader:LRq;

    return-object v0
.end method
