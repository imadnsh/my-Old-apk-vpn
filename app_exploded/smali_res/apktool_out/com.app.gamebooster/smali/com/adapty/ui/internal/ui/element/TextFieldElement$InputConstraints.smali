.class public final Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;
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
    name = "InputConstraints"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u0001B\u001d\u0008\u0000\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;",
        "",
        "LcG1;",
        "regex",
        "",
        "maxLength",
        "<init>",
        "(LcG1;Ljava/lang/Integer;)V",
        "LcG1;",
        "getRegex$adapty_ui_release",
        "()LcG1;",
        "Ljava/lang/Integer;",
        "getMaxLength$adapty_ui_release",
        "()Ljava/lang/Integer;",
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
.field private final maxLength:Ljava/lang/Integer;

.field private final regex:LcG1;


# direct methods
.method public constructor <init>(LcG1;Ljava/lang/Integer;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;->regex:LcG1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;->maxLength:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public final getMaxLength$adapty_ui_release()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;->maxLength:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getRegex$adapty_ui_release()LcG1;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;->regex:LcG1;

    return-object v0
.end method
