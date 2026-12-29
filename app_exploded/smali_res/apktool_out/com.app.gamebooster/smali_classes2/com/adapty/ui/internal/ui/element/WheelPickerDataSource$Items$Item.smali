.class public final Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Item"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0005R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;",
        "",
        "value",
        "stringId",
        "Lcom/adapty/ui/internal/text/StringId;",
        "(Ljava/lang/Object;Lcom/adapty/ui/internal/text/StringId;)V",
        "getStringId",
        "()Lcom/adapty/ui/internal/text/StringId;",
        "getValue",
        "()Ljava/lang/Object;",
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


# instance fields
.field private final stringId:Lcom/adapty/ui/internal/text/StringId;

.field private final value:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/StringId;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;->value:Ljava/lang/Object;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;->stringId:Lcom/adapty/ui/internal/text/StringId;

    return-void
.end method


# virtual methods
.method public final getStringId()Lcom/adapty/ui/internal/text/StringId;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;->stringId:Lcom/adapty/ui/internal/text/StringId;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;->value:Ljava/lang/Object;

    return-object v0
.end method
