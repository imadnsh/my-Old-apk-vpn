.class public final Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0000\u0018\u00002\u00020\u0001B4\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0002\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\t\u0010\nR \u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00f8\u0001\u0000\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u000b\u001a\u0004\u0008\u000e\u0010\rR\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\u000b\u001a\u0004\u0008\u000f\u0010\r\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;",
        "",
        "Ld02;",
        "Lzz;",
        "color",
        "",
        "blurRadius",
        "Lcom/adapty/ui/internal/ui/attributes/DpOffset;",
        "offset",
        "<init>",
        "(Ld02;Ld02;Ld02;)V",
        "Ld02;",
        "getColor",
        "()Ld02;",
        "getBlurRadius",
        "getOffset",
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
.field private final blurRadius:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field private final color:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field private final offset:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ld02;Ld02;Ld02;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            "Ld02;",
            "Ld02;",
            ")V"
        }
    .end annotation

    const-string v0, "color"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "blurRadius"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "offset"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;->color:Ld02;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;->blurRadius:Ld02;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;->offset:Ld02;

    return-void
.end method


# virtual methods
.method public final getBlurRadius()Ld02;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ld02;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;->blurRadius:Ld02;

    return-object v0
.end method

.method public final getColor()Ld02;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ld02;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;->color:Ld02;

    return-object v0
.end method

.method public final getOffset()Ld02;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ld02;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;->offset:Ld02;

    return-object v0
.end method
