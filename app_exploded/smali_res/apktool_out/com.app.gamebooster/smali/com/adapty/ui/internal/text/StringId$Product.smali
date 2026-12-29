.class public final Lcom/adapty/ui/internal/text/StringId$Product;
.super Lcom/adapty/ui/internal/text/StringId;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/StringId;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Product"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/StringId$Product;",
        "Lcom/adapty/ui/internal/text/StringId;",
        "productIdSource",
        "Lcom/adapty/ui/internal/utils/StringSource;",
        "suffix",
        "",
        "(Lcom/adapty/ui/internal/utils/StringSource;Ljava/lang/String;)V",
        "getProductIdSource$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/StringSource;",
        "getSuffix$adapty_ui_release",
        "()Ljava/lang/String;",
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
.field private final productIdSource:Lcom/adapty/ui/internal/utils/StringSource;

.field private final suffix:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/lang/String;)V
    .locals 1

    const-string v0, "productIdSource"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/StringId;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/text/StringId$Product;->productIdSource:Lcom/adapty/ui/internal/utils/StringSource;

    iput-object p2, p0, Lcom/adapty/ui/internal/text/StringId$Product;->suffix:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final getProductIdSource$adapty_ui_release()Lcom/adapty/ui/internal/utils/StringSource;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/StringId$Product;->productIdSource:Lcom/adapty/ui/internal/utils/StringSource;

    return-object v0
.end method

.method public final getSuffix$adapty_ui_release()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/StringId$Product;->suffix:Ljava/lang/String;

    return-object v0
.end method
