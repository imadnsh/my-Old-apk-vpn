.class public final Lcom/adapty/ui/internal/ui/element/OffsetProvider;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/OffsetProvider;",
        "",
        "Ld02;",
        "Lcom/adapty/ui/internal/ui/attributes/DpOffset;",
        "offset",
        "",
        "active",
        "<init>",
        "(Ld02;Z)V",
        "Ld02;",
        "getOffset",
        "()Ld02;",
        "Z",
        "getActive",
        "()Z",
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
.field private final active:Z

.field private final offset:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ld02;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            "Z)V"
        }
    .end annotation

    const-string v0, "offset"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/OffsetProvider;->offset:Ld02;

    .line 3
    iput-boolean p2, p0, Lcom/adapty/ui/internal/ui/element/OffsetProvider;->active:Z

    return-void
.end method

.method public synthetic constructor <init>(Ld02;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x1

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/OffsetProvider;-><init>(Ld02;Z)V

    return-void
.end method


# virtual methods
.method public final getActive()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/OffsetProvider;->active:Z

    return v0
.end method

.method public final getOffset()Ld02;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ld02;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OffsetProvider;->offset:Ld02;

    return-object v0
.end method
