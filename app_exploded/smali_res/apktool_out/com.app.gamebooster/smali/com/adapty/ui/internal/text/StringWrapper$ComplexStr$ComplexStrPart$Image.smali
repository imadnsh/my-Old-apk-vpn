.class public final Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;
.super Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Image"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0010\u0008\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0008\u0002\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;",
        "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;",
        "",
        "id",
        "Lzw0;",
        "inlineContent",
        "",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "actions",
        "",
        "contentSignature",
        "<init>",
        "(Ljava/lang/String;Lzw0;Ljava/util/List;I)V",
        "Ljava/lang/String;",
        "getId",
        "()Ljava/lang/String;",
        "Lzw0;",
        "getInlineContent",
        "()Lzw0;",
        "Ljava/util/List;",
        "getActions",
        "()Ljava/util/List;",
        "I",
        "getContentSignature",
        "()I",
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
.field private final actions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final contentSignature:I

.field private final id:Ljava/lang/String;

.field private final inlineContent:Lzw0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lzw0;Ljava/util/List;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lzw0;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;I)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inlineContent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "actions"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->id:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->inlineContent:Lzw0;

    iput-object p3, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->actions:Ljava/util/List;

    iput p4, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->contentSignature:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lzw0;Ljava/util/List;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_0

    .line 2
    sget-object p3, Ls00;->a:Ls00;

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;-><init>(Ljava/lang/String;Lzw0;Ljava/util/List;I)V

    return-void
.end method


# virtual methods
.method public final getActions()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->actions:Ljava/util/List;

    return-object v0
.end method

.method public final getContentSignature()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->contentSignature:I

    return v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getInlineContent()Lzw0;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr$ComplexStrPart$Image;->inlineContent:Lzw0;

    return-object v0
.end method
