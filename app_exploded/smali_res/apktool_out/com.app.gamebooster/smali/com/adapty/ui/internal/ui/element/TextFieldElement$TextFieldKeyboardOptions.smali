.class public final Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;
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
    name = "TextFieldKeyboardOptions"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u0001B/\u0008\u0000\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;",
        "",
        "keyboardType",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;",
        "contentType",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;",
        "autoCapitalization",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;",
        "submitButton",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;",
        "(Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;)V",
        "getAutoCapitalization$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;",
        "getContentType$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;",
        "getKeyboardType$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;",
        "getSubmitButton$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;",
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
.field private final autoCapitalization:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

.field private final contentType:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

.field private final keyboardType:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

.field private final submitButton:Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->keyboardType:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->contentType:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->autoCapitalization:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->submitButton:Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    return-void
.end method


# virtual methods
.method public final getAutoCapitalization$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->autoCapitalization:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    return-object v0
.end method

.method public final getContentType$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->contentType:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object v0
.end method

.method public final getKeyboardType$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->keyboardType:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object v0
.end method

.method public final getSubmitButton$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;->submitButton:Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    return-object v0
.end method
