.class public final Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/TextFieldElement;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Placeholder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u00002\u00020\u0001B!\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\u0008R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;",
        "",
        "stringId",
        "Lcom/adapty/ui/internal/text/StringId;",
        "attributes",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "onOverflow",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
        "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;)V",
        "getAttributes$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "getOnOverflow$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
        "getStringId$adapty_ui_release",
        "()Lcom/adapty/ui/internal/text/StringId;",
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
.field public static final $stable:I = 0x8


# instance fields
.field private final attributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

.field private final onOverflow:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

.field private final stringId:Lcom/adapty/ui/internal/text/StringId;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;)V
    .locals 1

    const-string v0, "stringId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->stringId:Lcom/adapty/ui/internal/text/StringId;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->attributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->onOverflow:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    return-void
.end method


# virtual methods
.method public final getAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->attributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    return-object v0
.end method

.method public final getOnOverflow$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->onOverflow:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    return-object v0
.end method

.method public final getStringId$adapty_ui_release()Lcom/adapty/ui/internal/text/StringId;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->stringId:Lcom/adapty/ui/internal/text/StringId;

    return-object v0
.end method
