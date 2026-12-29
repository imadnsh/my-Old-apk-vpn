.class public final Lcom/adapty/ui/internal/ui/element/WheelPickerItem;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
        "",
        "value",
        "label",
        "",
        "stringId",
        "Lcom/adapty/ui/internal/text/StringId;",
        "(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/ui/internal/text/StringId;)V",
        "getLabel",
        "()Ljava/lang/String;",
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
.field private final label:Ljava/lang/String;

.field private final stringId:Lcom/adapty/ui/internal/text/StringId;

.field private final value:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/ui/internal/text/StringId;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "label"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->value:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->label:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->stringId:Lcom/adapty/ui/internal/text/StringId;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/ui/internal/text/StringId;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;-><init>(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/ui/internal/text/StringId;)V

    return-void
.end method


# virtual methods
.method public final getLabel()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->label:Ljava/lang/String;

    return-object v0
.end method

.method public final getStringId()Lcom/adapty/ui/internal/text/StringId;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->stringId:Lcom/adapty/ui/internal/text/StringId;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->value:Ljava/lang/Object;

    return-object v0
.end method
