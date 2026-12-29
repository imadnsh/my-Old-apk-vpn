.class public final Lcom/facebook/react/views/text/PreparedLayout;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LkV;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0008\u0001\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"
    }
    d2 = {
        "Lcom/facebook/react/views/text/PreparedLayout;",
        "",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Landroid/text/Layout;

.field public final b:I

.field public final c:F


# direct methods
.method public constructor <init>(Landroid/text/Layout;IF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/views/text/PreparedLayout;->a:Landroid/text/Layout;

    iput p2, p0, Lcom/facebook/react/views/text/PreparedLayout;->b:I

    iput p3, p0, Lcom/facebook/react/views/text/PreparedLayout;->c:F

    return-void
.end method
