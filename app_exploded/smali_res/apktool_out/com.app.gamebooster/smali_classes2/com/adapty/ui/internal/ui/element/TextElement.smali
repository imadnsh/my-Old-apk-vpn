.class public final Lcom/adapty/ui/internal/ui/element/TextElement;
.super Lcom/adapty/ui/internal/ui/element/BaseTextElement;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u00002\u00020\u0001B=\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ1\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00162\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u001f\u001a\u0004\u0008 \u0010!\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/TextElement;",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement;",
        "Lcom/adapty/ui/internal/text/StringId;",
        "stringId",
        "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
        "textAlign",
        "",
        "maxLines",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
        "onOverflow",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "attributes",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lh11;",
        "modifier",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Lcom/adapty/ui/internal/text/StringId;",
        "getStringId$adapty_ui_release",
        "()Lcom/adapty/ui/internal/text/StringId;",
        "Ljava/lang/Integer;",
        "getMaxLines$adapty_ui_release",
        "()Ljava/lang/Integer;",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
        "getOnOverflow$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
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
.field private final maxLines:Ljava/lang/Integer;

.field private final onOverflow:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

.field private final stringId:Lcom/adapty/ui/internal/text/StringId;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1

    const-string v0, "stringId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "textAlign"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p2, p5, p6}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;-><init>(Lcom/adapty/ui/internal/ui/attributes/TextAlign;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextElement;->stringId:Lcom/adapty/ui/internal/text/StringId;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextElement;->maxLines:Ljava/lang/Integer;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/TextElement;->onOverflow:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    return-void
.end method


# virtual methods
.method public final getMaxLines$adapty_ui_release()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextElement;->maxLines:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getOnOverflow$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextElement;->onOverflow:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    return-object v0
.end method

.method public final getStringId$adapty_ui_release()Lcom/adapty/ui/internal/text/StringId;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextElement;->stringId:Lcom/adapty/ui/internal/text/StringId;

    return-object v0
.end method

.method public toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    const-string v0, "dispatch"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;

    invoke-direct {v0, p0, p2, p1}, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/TextElement;Lh11;Lkotlin/jvm/functions/Function1;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, 0xaf308b6

    invoke-direct {p1, v0, p2, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method
