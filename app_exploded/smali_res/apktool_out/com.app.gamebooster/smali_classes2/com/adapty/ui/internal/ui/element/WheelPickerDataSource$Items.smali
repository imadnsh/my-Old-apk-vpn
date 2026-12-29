.class public final Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;
.super Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Items"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u0013\u0012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u0013\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0003H\u0010\u00a2\u0006\u0002\u0008\nR\u0017\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;",
        "items",
        "",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;",
        "(Ljava/util/List;)V",
        "getItems",
        "()Ljava/util/List;",
        "generateItems",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
        "generateItems$adapty_ui_release",
        "Item",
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
.field private final items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;",
            ">;)V"
        }
    .end annotation

    const-string v0, "items"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;->items:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public generateItems$adapty_ui_release()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;->items:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;

    new-instance v3, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;->getValue()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;->getStringId()Lcom/adapty/ui/internal/text/StringId;

    move-result-object v2

    invoke-direct {v3, v4, v5, v2}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;-><init>(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/ui/internal/text/StringId;)V

    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public final getItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;->items:Ljava/util/List;

    return-object v0
.end method
