.class public final Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;
.super Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Horizontal"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;",
        "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;",
        "align",
        "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;",
        "(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)V",
        "getAlign",
        "()Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;",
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
.field private final align:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)V
    .locals 1

    const-string v0, "align"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;->align:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    return-void
.end method


# virtual methods
.method public final getAlign()Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;->align:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    return-object v0
.end method
