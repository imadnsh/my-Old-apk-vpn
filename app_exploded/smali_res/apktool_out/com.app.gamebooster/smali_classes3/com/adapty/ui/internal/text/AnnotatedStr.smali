.class public final Lcom/adapty/ui/internal/text/AnnotatedStr;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/AnnotatedStr;",
        "",
        "Lwd;",
        "value",
        "",
        "",
        "Lzw0;",
        "inlineContent",
        "<init>",
        "(Lwd;Ljava/util/Map;)V",
        "Lwd;",
        "getValue",
        "()Lwd;",
        "Ljava/util/Map;",
        "getInlineContent",
        "()Ljava/util/Map;",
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
.field private final inlineContent:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lzw0;",
            ">;"
        }
    .end annotation
.end field

.field private final value:Lwd;


# direct methods
.method public constructor <init>(Lwd;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lwd;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lzw0;",
            ">;)V"
        }
    .end annotation

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inlineContent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/text/AnnotatedStr;->value:Lwd;

    iput-object p2, p0, Lcom/adapty/ui/internal/text/AnnotatedStr;->inlineContent:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final getInlineContent()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lzw0;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/text/AnnotatedStr;->inlineContent:Ljava/util/Map;

    return-object v0
.end method

.method public final getValue()Lwd;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/AnnotatedStr;->value:Lwd;

    return-object v0
.end method
